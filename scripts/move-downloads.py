#!/usr/bin/env python3
"""Move one download batch to the saved next part, then advance the cursor."""

import argparse
import fcntl
import json
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile


ROOT = Path(__file__).resolve().parent.parent
STATE = ROOT / '.download-progress.json'
NUMBERED = re.compile(r'^(\d{3})-.+')
INCOMPLETE = ('.part', '.crdownload', '.download')


def numbered_directories(parent):
    return sorted(
        path for path in parent.iterdir()
        if NUMBERED.fullmatch(path.name) and path.is_dir() and not path.is_symlink()
    )


def discover_parts():
    parts = [part for section in numbered_directories(ROOT)
             for part in numbered_directories(section)]
    if not parts:
        raise ValueError('No numbered section/part folders found.')
    return parts


def load_position(parts):
    if not STATE.exists():
        return 0
    try:
        state = json.loads(STATE.read_text(encoding='utf-8'))
        if not isinstance(state, dict) or state.get('version') != 1:
            raise ValueError('Unsupported progress format.')
        next_part = state['next_part']
        if next_part is None:
            return len(parts)
        if not isinstance(next_part, str):
            raise ValueError('Invalid part path.')
        # The path remains authoritative if earlier folders are added or removed.
        return [str(part.relative_to(ROOT)) for part in parts].index(next_part)
    except (KeyError, ValueError, TypeError) as error:
        raise ValueError('Saved progress is invalid or its part no longer exists. '
                         'Use --set SECTION PART or --reset to choose a destination.') from error


def save_position(parts, position):
    state = {
        'version': 1,
        'next_index': position,
        'next_part': str(parts[position].relative_to(ROOT)) if position < len(parts) else None,
    }
    temporary = None
    try:
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=ROOT,
                                         prefix='.download-progress-', suffix='.tmp',
                                         delete=False) as stream:
            temporary = Path(stream.name)
            json.dump(state, stream, indent=2)
            stream.write('\n')
            stream.flush()
            os.fsync(stream.fileno())
        os.replace(temporary, STATE)
    finally:
        if temporary is not None:
            temporary.unlink(missing_ok=True)


def show_position(parts, position):
    if position == len(parts):
        print(f'Course complete: all {len(parts)} parts processed. Use --set or --reset to revisit a part.')
    else:
        print(f'Next part (counter {position + 1:03d}, {position + 1} of {len(parts)}):')
        print(parts[position].relative_to(ROOT))


def select_position(parts, section_number, part_number):
    if not all(re.fullmatch(r'\d{1,3}', value) and 1 <= int(value) <= 999
               for value in (section_number, part_number)):
        raise ValueError('Section and part must be numbers from 1 to 999, for example --set 001 005.')
    selected_section, selected_part = int(section_number), int(part_number)
    matches = [index for index, part in enumerate(parts)
               if int(part.parent.name[:3]) == selected_section
               and int(part.name[:3]) == selected_part]
    if len(matches) != 1:
        raise ValueError(f'Expected one matching part for {selected_section:03d}/{selected_part:03d}; '
                         f'found {len(matches)}.')
    return matches[0]


def download_batch():
    source = ROOT / 'downloads'
    if not source.is_dir():
        raise ValueError(f'Downloads folder does not exist: {source}')
    files = []
    skipped = []
    for path in sorted(source.iterdir()):
        if path.is_symlink() or not path.is_file():
            skipped.append((path.name, 'directory, symlink, or other non-regular file'))
        elif path.name.lower().endswith(INCOMPLETE):
            skipped.append((path.name, 'unfinished download'))
        else:
            files.append(path)
    return files, skipped


def move_batch(files, destination):
    # Preflight the entire batch so a known collision cannot cause a partial move.
    conflicts = [path.name for path in files if os.path.lexists(destination / path.name)]
    if conflicts:
        names = ', '.join(repr(name) for name in conflicts)
        raise ValueError(f'Destination files already exist: {names}. '
                         'Nothing moved; counter unchanged. Resolve these files and run again.')
    for source in files:
        target = destination / source.name
        result = subprocess.run(['mv', '--no-clobber', '--no-target-directory', '--',
                                 str(source), str(target)], capture_output=True, text=True)
        if result.returncode or os.path.lexists(source):
            detail = result.stderr.strip() or 'source was not moved (possibly a new destination conflict)'
            raise ValueError(f'Could not move {source.name!r}: {detail}. '
                             'Counter unchanged; earlier files may already be in this part.')
        print(f'Moved: {source.name!r}')


def run(args):
    parts = discover_parts()
    if args.set is not None:
        position = select_position(parts, *args.set)
        save_position(parts, position)
        show_position(parts, position)
        return
    if args.reset:
        save_position(parts, 0)
        show_position(parts, 0)
        return
    position = load_position(parts)
    show_position(parts, position)
    if args.status or position == len(parts):
        return
    files, skipped = download_batch()
    for name, reason in skipped:
        print(f'Skipped: {name!r} ({reason}; stays in downloads).')
    if args.preview:
        print(f'Preview: {len(files)} completed file(s); nothing moved and counter unchanged.')
        for path in files:
            suffix = ' [destination already exists]' if os.path.lexists(parts[position] / path.name) else ''
            print(f'Would move: {path.name!r}{suffix}')
        return
    move_batch(files, parts[position])
    save_position(parts, position + 1)
    print(f'Finished: {len(files)} file(s) moved, {len(skipped)} skipped. '
          'Counter advanced, including when downloads is empty.')
    show_position(parts, position + 1)


def main():
    parser = argparse.ArgumentParser(
        description='Move repository downloads to the saved next part, then advance even if empty.')
    commands = parser.add_mutually_exclusive_group()
    commands.add_argument('--status', action='store_true', help='show the next part without advancing')
    commands.add_argument('--preview', action='store_true', help='preview files and destination without changes')
    commands.add_argument('--set', nargs=2, metavar=('SECTION', 'PART'), help='select the next part (1 to 999), e.g. 001 005')
    commands.add_argument('--reset', action='store_true', help='set the next part back to the first part')
    args = parser.parse_args()
    try:
        with (ROOT / '.download-progress.lock').open('a') as lock:
            try:
                fcntl.flock(lock, fcntl.LOCK_EX | fcntl.LOCK_NB)
            except BlockingIOError:
                raise ValueError('Another download mover is running. Wait for it to finish.') from None
            run(args)
        return 0
    except (OSError, ValueError) as error:
        print(f'Error: {error}', file=sys.stderr)
        return 1


if __name__ == '__main__':
    sys.exit(main())
