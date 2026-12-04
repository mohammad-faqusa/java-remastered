#!/usr/bin/env python3
"""Commit the finished part, move downloads to the next part, and advance."""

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
EXERCISE = re.compile(r'^coding-exercise-(\d{3})-.+')
INCOMPLETE = ('.part', '.crdownload', '.download')


def numbered_directories(parent):
    return sorted(
        path for path in parent.iterdir()
        if NUMBERED.fullmatch(path.name) and path.is_dir() and not path.is_symlink()
    )


def discover_parts():
    actual = [part for section in numbered_directories(ROOT) for part in section.iterdir()
              if (NUMBERED.fullmatch(part.name) or EXERCISE.fullmatch(part.name))
              and part.is_dir() and not part.is_symlink()]
    curriculum = ROOT / 'curriculum.json'
    if curriculum.exists():
        try:
            data = json.loads(curriculum.read_text(encoding='utf-8'))
            if not isinstance(data, dict) or data.get('version') != 1:
                raise ValueError('Unsupported curriculum format.')
            records = data['parts']
            if not isinstance(records, list):
                raise ValueError('Expected a list of curriculum parts.')
            parts = []
            for record in records:
                relative = Path(record['path'])
                if (relative.is_absolute() or len(relative.parts) != 2
                        or not NUMBERED.fullmatch(relative.parts[0])
                        or not (NUMBERED.fullmatch(relative.name) or EXERCISE.fullmatch(relative.name))):
                    raise ValueError('Invalid curriculum path.')
                parts.append(ROOT / relative)
            if len(parts) != len(set(parts)) or set(parts) != set(actual):
                raise ValueError('Curriculum paths do not match the actual course folders.')
        except (KeyError, TypeError, ValueError) as error:
            raise ValueError(f'Invalid curriculum.json: {error}') from error
    else:
        if any(EXERCISE.fullmatch(part.name) for part in actual):
            raise ValueError('curriculum.json is required to place coding exercises in course order.')
        parts = sorted(actual)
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


def save_position(parts, position, completion=None):
    state = {
        'version': 1,
        'next_index': position,
        'next_part': str(parts[position].relative_to(ROOT)) if position < len(parts) else None,
    }
    if completion is not None:
        state['completion'] = completion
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


def show_position(parts, position, completion=None):
    if position == len(parts):
        if isinstance(completion, dict) and completion.get('part') == str(parts[-1].relative_to(ROOT)):
            print(f'Course complete: all {len(parts)} parts processed. Use --set or --reset to revisit a part.')
        else:
            print(f'All {len(parts)} parts have received their resources. Run again after finishing '
                  'the final part to record its completion commit.')
    else:
        print(f'Next part (course position {position + 1:03d}, {position + 1} of {len(parts)}):')
        print(parts[position].relative_to(ROOT))


def select_position(parts, section_number, part_number):
    if not all(re.fullmatch(r'\d{1,3}', value) and 1 <= int(value) <= 999
               for value in (section_number, part_number)):
        raise ValueError('Section and part must be numbers from 1 to 999, for example --set 001 005.')
    selected_section, selected_part = int(section_number), int(part_number)
    matches = [index for index, part in enumerate(parts)
               if NUMBERED.fullmatch(part.name)
               and int(part.parent.name[:3]) == selected_section
               and int(part.name[:3]) == selected_part]
    if len(matches) != 1:
        raise ValueError(f'Expected one matching part for {selected_section:03d}/{selected_part:03d}; '
                         f'found {len(matches)}.')
    return matches[0]


def select_exercise(parts, number):
    if not re.fullmatch(r'\d{1,3}', number) or not 1 <= int(number) <= 999:
        raise ValueError('Exercise must be a number from 1 to 999.')
    matches = [index for index, part in enumerate(parts)
               if EXERCISE.fullmatch(part.name) and int(part.name.split('-')[2]) == int(number)]
    if len(matches) != 1:
        raise ValueError(f'Expected one coding exercise {int(number):03d}; found {len(matches)}.')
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


def check_conflicts(files, destination):
    # Preflight the entire batch so a known collision cannot cause a partial move.
    conflicts = [path.name for path in files if os.path.lexists(destination / path.name)]
    if conflicts:
        names = ', '.join(repr(name) for name in conflicts)
        raise ValueError(f'Destination files already exist: {names}. '
                         'Nothing moved; counter unchanged. Resolve these files and run again.')


def move_batch(files, destination):
    check_conflicts(files, destination)
    for source in files:
        target = destination / source.name
        result = subprocess.run(['mv', '--no-clobber', '--no-target-directory', '--',
                                 str(source), str(target)], capture_output=True, text=True)
        if result.returncode or os.path.lexists(source):
            detail = result.stderr.strip() or 'source was not moved (possibly a new destination conflict)'
            raise ValueError(f'Could not move {source.name!r}: {detail}. '
                             'Counter unchanged; earlier files may already be in this part.')
        print(f'Moved: {source.name!r}')


def part_title(part):
    note = part / 'note.md'
    if note.is_file():
        for line in note.read_text(encoding='utf-8').splitlines():
            heading = re.fullmatch(r'##\s+(.+?)\s*', line)
            if heading:
                return heading[1]
    return part.name.replace('-', ' ')


def git_command(*arguments, allowed_codes=(0,)):
    result = subprocess.run(['git', '-C', str(ROOT), *arguments],
                            capture_output=True, text=True)
    if result.returncode not in allowed_codes:
        detail = result.stderr.strip() or result.stdout.strip() or f'exit code {result.returncode}'
        raise ValueError(f'Git {arguments[0]} failed: {detail}. '
                         'Downloads and counter were not advanced; staged changes were preserved.')
    return result


def commit_finished_part(part, completion):
    top_level = git_command('rev-parse', '--show-toplevel').stdout.strip()
    if Path(top_level).resolve() != ROOT:
        raise ValueError('This course folder must be the Git repository root. Nothing moved.')
    if git_command('check-ignore', '--quiet', '--no-index', '--',
                   'downloads/.move-downloads-ignore-check', allowed_codes=(0, 1)).returncode:
        raise ValueError('Add /downloads/ to the repository .gitignore before running. Nothing moved.')
    if git_command('ls-files', '-z', '--', 'downloads').stdout:
        raise ValueError('Downloads are already tracked or staged. Remove them from the Git index '
                         'with git rm -r --cached -- downloads, keeping the files on disk, then retry. '
                         'Nothing moved; counter unchanged.')

    title = part_title(part)
    relative = str(part.relative_to(ROOT))
    head = git_command('rev-parse', '--verify', 'HEAD', allowed_codes=(0, 128))
    # Resume a transition already committed before a failed move. In particular,
    # do not stage partially moved next-part files under the finished part's title.
    if (isinstance(completion, dict) and completion.get('part') == relative
            and completion.get('commit') == head.stdout.strip() and head.returncode == 0):
        print(f'Completion already committed: {title}')
        return completion

    roadmap = ROOT / 'scripts' / 'study-roadmap.py'
    if roadmap.is_file():
        result = subprocess.run([sys.executable, roadmap, '--finishing', title])
        if result.returncode:
            raise ValueError('Could not render the study roadmap. Downloads and counter were not advanced.')
    git_command('add', '-A', '--', '.')
    print(f'Committing the repository for finished part: {title}', flush=True)
    result = git_command('commit', '--allow-empty', '-m', title)
    if result.stdout.strip():
        print(result.stdout.strip())
    commit = git_command('rev-parse', '--verify', 'HEAD').stdout.strip()
    return {'part': relative, 'commit': commit}


def run(args):
    parts = discover_parts()
    if args.set_exercise is not None:
        position = select_exercise(parts, args.set_exercise)
        save_position(parts, position)
        show_position(parts, position)
        return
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
    completion = json.loads(STATE.read_text(encoding='utf-8')).get('completion') if STATE.exists() else None
    show_position(parts, position, completion)
    if args.status:
        return
    finished = parts[position - 1] if position > 0 else None
    files, skipped = download_batch() if position < len(parts) else ([], [])
    for name, reason in skipped:
        print(f'Skipped: {name!r} ({reason}; stays in downloads).')
    if args.preview:
        if finished is not None:
            print(f'Would commit the finished part before moving: {part_title(finished)}')
        else:
            print('First part: no finished part to commit yet.')
        print(f'Preview: {len(files)} completed file(s); nothing moved and counter unchanged.')
        for path in files:
            suffix = ' [destination already exists]' if os.path.lexists(parts[position] / path.name) else ''
            print(f'Would move: {path.name!r}{suffix}')
        return
    if position < len(parts):
        check_conflicts(files, parts[position])
    if finished is not None:
        completion = commit_finished_part(finished, completion)
        # Persist the commit before moving so retries keep the correct finished lesson.
        save_position(parts, position, completion)
    if position == len(parts):
        print('Final part completion recorded. No more downloads to move.')
        return
    move_batch(files, parts[position])
    save_position(parts, position + 1, completion)
    print(f'Finished: {len(files)} file(s) moved, {len(skipped)} skipped. '
          'Counter advanced, including when downloads is empty.')
    show_position(parts, position + 1, completion)


def main():
    parser = argparse.ArgumentParser(
        description='Commit the finished part, move downloads to the next part, then advance even if empty.')
    commands = parser.add_mutually_exclusive_group()
    commands.add_argument('--status', action='store_true', help='show the next part without advancing')
    commands.add_argument('--preview', action='store_true', help='preview files and destination without changes')
    commands.add_argument('--set', nargs=2, metavar=('SECTION', 'LECTURE'), help='select an original lecture number, e.g. 002 013')
    commands.add_argument('--set-exercise', metavar='NUMBER', help='select an original coding exercise, e.g. 001')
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
