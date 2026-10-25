"""Integration tests for the course download mover, using temporary repos only.

Run from the repository root with:
    python3 -m unittest discover -s tests -v
"""

import fcntl
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile
import unittest


SOURCE_ROOT = Path(__file__).resolve().parents[1]


class MoveDownloadsTests(unittest.TestCase):
    def setUp(self):
        self.temporary_directory = tempfile.TemporaryDirectory(
            prefix="course mover tests "
        )
        self.addCleanup(self.temporary_directory.cleanup)
        self.sandbox = Path(self.temporary_directory.name)
        self.root = self.sandbox / "course repo"
        self.root.mkdir()
        (self.root / "scripts").mkdir()
        for relative in ("move-downloads.sh", "scripts/move-downloads.py"):
            shutil.copy2(SOURCE_ROOT / relative, self.root / relative)
        self.downloads = self.root / "downloads"
        self.downloads.mkdir()
        self.parts = [
            Path("001-first-section/001-introduction"),
            Path("001-first-section/002-next-topic"),
            Path("002-second-section/001-section-two"),
        ]
        # Create in reverse order so discovery cannot depend on filesystem order.
        for relative in reversed(self.parts):
            part = self.root / relative
            part.mkdir(parents=True, exist_ok=True)
            (part / "note.md").write_text("## Existing notes\n", encoding="utf-8")
        self.state_path = self.root / ".download-progress.json"
        (self.root / ".gitignore").write_text(
            "/downloads/\n"
            "/.download-progress.json\n"
            "/.download-progress.lock\n"
            "/.download-progress-*.tmp\n",
            encoding="utf-8",
        )
        # Isolate these repos from the user's identity, signing, and hooks config.
        self.git_environment = os.environ.copy()
        for name in (
            "GIT_DIR", "GIT_WORK_TREE", "GIT_INDEX_FILE", "GIT_COMMON_DIR",
            "GIT_AUTHOR_NAME", "GIT_AUTHOR_EMAIL", "GIT_COMMITTER_NAME",
            "GIT_COMMITTER_EMAIL", "EMAIL", "GIT_CONFIG_PARAMETERS",
            "GIT_CONFIG_COUNT",
        ):
            self.git_environment.pop(name, None)
        self.git_environment["GIT_CONFIG_GLOBAL"] = os.devnull
        self.git_environment["GIT_CONFIG_NOSYSTEM"] = "1"
        self.git("init", "--quiet")
        self.git("config", "user.name", "Course Mover Test")
        self.git("config", "user.email", "course-mover-test@example.invalid")
        self.git("config", "commit.gpgsign", "false")
        self.git("config", "core.hooksPath", ".git/hooks")
        self.git("add", "--all")
        self.git("commit", "--quiet", "-m", "Test fixture")

    def git(self, *arguments, success=True):
        result = subprocess.run(
            ["git", "-C", str(self.root), *arguments],
            cwd=self.sandbox,
            text=True,
            capture_output=True,
            timeout=10,
            env=self.git_environment,
        )
        if success:
            self.assertEqual(result.returncode, 0, result.stdout + result.stderr)
        return result

    def head(self):
        return self.git("rev-parse", "HEAD").stdout.strip()

    def committed_paths(self):
        return set(self.git("ls-tree", "-r", "--name-only", "HEAD").stdout.splitlines())

    def run_mover(self, *arguments, success=True, env=None):
        environment = self.git_environment.copy()
        if env is not None:
            environment.update(env)
        result = subprocess.run(
            [str(self.root / "move-downloads.sh"), *arguments],
            # Deliberately run outside the repository, which also has spaces.
            cwd=self.sandbox,
            text=True,
            capture_output=True,
            timeout=10,
            env=environment,
        )
        if success is True:
            self.assertEqual(result.returncode, 0, result.stdout + result.stderr)
        elif success is False:
            self.assertNotEqual(result.returncode, 0, result.stdout + result.stderr)
        return result

    def write_download(self, name="lecture.mp4", content=b"downloaded content"):
        file_path = self.downloads / name
        file_path.write_bytes(content)
        return file_path

    def read_state(self):
        return json.loads(self.state_path.read_text(encoding="utf-8"))

    def assert_cursor(self, index):
        state = self.read_state()
        expected = self.parts[index].as_posix() if index < len(self.parts) else None
        self.assertEqual(state["version"], 1)
        self.assertEqual(state["next_index"], index)
        self.assertEqual(state["next_part"], expected)

    def save_cursor(self, index):
        self.state_path.write_text(
            json.dumps(
                {
                    "version": 1,
                    "next_index": index,
                    "next_part": (
                        self.parts[index].as_posix()
                        if index < len(self.parts)
                        else None
                    ),
                }
            ),
            encoding="utf-8",
        )

    def test_wrapper_is_executable_and_works_from_unrelated_directory(self):
        wrapper = self.root / "move-downloads.sh"
        self.assertTrue(os.access(wrapper, os.X_OK))
        source = self.write_download("lecture with spaces.mp4", b"video bytes")

        self.run_mover()

        destination = self.root / self.parts[0] / source.name
        self.assertEqual(destination.read_bytes(), b"video bytes")
        self.assertFalse(source.exists())
        self.assert_cursor(1)

    def test_each_empty_run_advances_and_rolls_over_to_next_section(self):
        self.run_mover()
        self.assert_cursor(1)
        self.run_mover()
        self.assert_cursor(2)
        self.write_download("next-section.zip")
        self.run_mover()

        self.assertTrue((self.root / self.parts[2] / "next-section.zip").is_file())
        self.assert_cursor(3)

    def test_moves_complete_files_verbatim_and_skips_partial_files_dirs_and_links(self):
        completed = [
            "lecture.mp4",
            "resources.zip",
            ".captions.vtt",
            "name with spaces.pdf",
            "lecture.partial",
        ]
        unfinished = ["video.part", "video.CRDOWNLOAD", "video.DownLoad"]
        for index, name in enumerate(completed):
            self.write_download(name, f"contents {index}".encode())
        for name in unfinished:
            self.write_download(name)
        (self.downloads / "a directory").mkdir()
        external_file = self.sandbox / "linked-file.mp4"
        external_file.write_bytes(b"external file")
        (self.downloads / "linked.mp4").symlink_to(external_file)
        (self.downloads / "linked-directory").symlink_to(
            self.sandbox, target_is_directory=True
        )

        self.run_mover()

        for index, name in enumerate(completed):
            self.assertEqual(
                (self.root / self.parts[0] / name).read_bytes(),
                f"contents {index}".encode(),
            )
            self.assertFalse((self.downloads / name).exists())
        for name in unfinished:
            self.assertTrue((self.downloads / name).is_file())
        self.assertTrue((self.downloads / "a directory").is_dir())
        self.assertTrue((self.downloads / "linked.mp4").is_symlink())
        self.assertTrue((self.downloads / "linked-directory").is_symlink())
        self.assertEqual(external_file.read_bytes(), b"external file")
        self.assert_cursor(1)

    def test_status_and_preview_without_state_do_not_move_or_start_counter(self):
        source = self.write_download()

        for argument in ("--status", "--preview"):
            with self.subTest(argument=argument):
                result = self.run_mover(argument)
                self.assertIn(self.parts[0].as_posix(), result.stdout)
                self.assertTrue(source.is_file())
                self.assertFalse(self.state_path.exists())
                self.assertFalse((self.root / self.parts[0] / source.name).exists())

    def test_displayed_counter_starts_at_one_while_saved_index_stays_zero_based(self):
        result = self.run_mover("--status")
        self.assertIn("Next part (course position 001, 1 of 3):", result.stdout)
        self.assertFalse(self.state_path.exists())

        self.save_cursor(1)
        result = self.run_mover("--status")
        self.assertIn("Next part (course position 002, 2 of 3):", result.stdout)
        self.assert_cursor(1)

    def test_status_and_preview_with_state_do_not_modify_counter(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        source = self.write_download()

        for argument in ("--status", "--preview"):
            with self.subTest(argument=argument):
                result = self.run_mover(argument)
                self.assertIn(self.parts[1].as_posix(), result.stdout)
                self.assertEqual(self.state_path.read_bytes(), previous_state)
                self.assertTrue(source.is_file())
                self.assertFalse((self.root / self.parts[1] / source.name).exists())

    def test_set_accepts_unpadded_and_padded_section_and_part_numbers(self):
        source = self.write_download()
        self.run_mover("--set", "1", "002")
        self.assert_cursor(1)
        self.assertTrue(source.is_file())

        self.run_mover("--set", "002", "1")
        self.assert_cursor(2)
        self.assertTrue(source.is_file())
        self.run_mover()
        self.assertTrue((self.root / self.parts[2] / source.name).is_file())
        self.assert_cursor(3)

    def test_invalid_set_preserves_existing_cursor_and_downloads(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        source = self.write_download()

        self.run_mover("--set", "999", "001", success=False)

        self.assertEqual(self.state_path.read_bytes(), previous_state)
        self.assertTrue(source.is_file())

    def test_zero_selectors_are_rejected_without_moving_or_changing_progress(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        source = self.write_download()

        for section, part in (("0", "1"), ("001", "0"), ("000", "001"), ("1", "000")):
            with self.subTest(section=section, part=part):
                result = self.run_mover("--set", section, part, success=False)
                self.assertIn("numbers from 1 to 999", result.stderr)
                self.assertIn("--set 001 005", result.stderr)
                self.assertEqual(self.state_path.read_bytes(), previous_state)
                self.assertTrue(source.is_file())
                self.assertFalse((self.root / self.parts[1] / source.name).exists())

    def test_reset_returns_completed_course_to_first_part_without_moving_files(self):
        self.save_cursor(len(self.parts))
        source = self.write_download()

        self.run_mover("--reset")

        self.assert_cursor(0)
        self.assertTrue(source.is_file())
        self.run_mover()
        self.assertTrue((self.root / self.parts[0] / source.name).is_file())
        self.assert_cursor(1)

    def test_collision_preflights_whole_batch_and_preserves_notes(self):
        note = self.root / self.parts[0] / "note.md"
        self.write_download("a-lecture.mp4", b"video")
        self.write_download("note.md", b"downloaded note")

        self.run_mover(success=False)

        self.assertEqual(note.read_text(encoding="utf-8"), "## Existing notes\n")
        self.assertEqual((self.downloads / "note.md").read_bytes(), b"downloaded note")
        self.assertEqual((self.downloads / "a-lecture.mp4").read_bytes(), b"video")
        self.assertFalse((self.root / self.parts[0] / "a-lecture.mp4").exists())
        self.assertFalse(self.state_path.exists())

    def test_collision_preserves_launcher_and_existing_progress(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        launcher = self.root / self.parts[1] / "move-downloads.sh"
        launcher.write_bytes(b"existing launcher\n")
        self.write_download("move-downloads.sh", b"downloaded script\n")
        before_head = self.head()
        before_index = self.git("diff", "--cached", "--binary").stdout

        self.run_mover(success=False)

        self.assertEqual(launcher.read_bytes(), b"existing launcher\n")
        self.assertEqual(
            (self.downloads / "move-downloads.sh").read_bytes(),
            b"downloaded script\n",
        )
        self.assertEqual(self.state_path.read_bytes(), previous_state)
        self.assertEqual(self.head(), before_head)
        self.assertEqual(self.git("diff", "--cached", "--binary").stdout, before_index)

    def test_last_part_finishes_persistently_without_wrapping(self):
        self.save_cursor(2)
        self.write_download("last.mp4")
        self.run_mover()
        self.assert_cursor(3)
        source = self.write_download("after-course.mp4")

        self.run_mover()
        completed_state = self.state_path.read_bytes()
        completed_head = self.head()
        self.run_mover()
        self.run_mover("--status")
        self.run_mover("--preview")

        self.assertEqual(self.state_path.read_bytes(), completed_state)
        self.assertEqual(self.head(), completed_head)
        self.assertTrue(source.is_file())
        self.assertFalse((self.root / self.parts[0] / source.name).exists())

    def test_corrupt_state_is_not_silently_reset_or_used(self):
        corrupt = b"{not valid json\n"
        self.state_path.write_bytes(corrupt)
        source = self.write_download()

        self.run_mover(success=False)

        self.assertTrue(source.is_file())
        self.assertEqual(self.state_path.read_bytes(), corrupt)
        self.assertFalse((self.root / self.parts[0] / source.name).exists())

    def test_missing_saved_destination_does_not_move_or_advance(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        shutil.rmtree(self.root / self.parts[1])
        source = self.write_download()

        self.run_mover(success=False)

        self.assertTrue(source.is_file())
        self.assertEqual(self.state_path.read_bytes(), previous_state)
        self.assertFalse((self.root / self.parts[2] / source.name).exists())

    def test_saved_destination_cannot_escape_repository(self):
        self.state_path.write_text(
            json.dumps(
                {"version": 1, "next_index": 0, "next_part": "../outside"}
            ),
            encoding="utf-8",
        )
        outside = self.sandbox / "outside"
        outside.mkdir()
        previous_state = self.state_path.read_bytes()
        source = self.write_download()

        self.run_mover(success=False)

        self.assertTrue(source.is_file())
        self.assertFalse((outside / source.name).exists())
        self.assertEqual(self.state_path.read_bytes(), previous_state)

    def test_saved_part_path_is_authoritative_when_index_is_stale(self):
        self.state_path.write_text(
            json.dumps(
                {
                    "version": 1,
                    "next_index": 0,
                    "next_part": self.parts[1].as_posix(),
                }
            ),
            encoding="utf-8",
        )
        source = self.write_download()

        self.run_mover()

        self.assertTrue((self.root / self.parts[1] / source.name).is_file())
        self.assertFalse((self.root / self.parts[0] / source.name).exists())
        self.assert_cursor(2)

    def test_move_failure_does_not_advance_cursor(self):
        self.save_cursor(1)
        source = self.write_download()
        # Inject a failed move command without depending on OS permissions.
        fake_bin = self.sandbox / "fake-bin"
        fake_bin.mkdir()
        fake_mv = fake_bin / "mv"
        fake_mv.write_text("#!/bin/sh\necho 'simulated move failure' >&2\nexit 17\n")
        fake_mv.chmod(0o755)
        environment = os.environ.copy()
        environment["PATH"] = str(fake_bin) + os.pathsep + environment["PATH"]

        self.run_mover(success=False, env=environment)

        self.assertTrue(source.is_file())
        self.assertFalse((self.root / self.parts[1] / source.name).exists())
        self.assert_cursor(1)

    def test_concurrent_run_is_rejected_without_mutation(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        source = self.write_download()

        with (self.root / ".download-progress.lock").open("a") as lock:
            fcntl.flock(lock, fcntl.LOCK_EX | fcntl.LOCK_NB)
            self.run_mover(success=False)

        self.assertTrue(source.is_file())
        self.assertFalse((self.root / self.parts[1] / source.name).exists())
        self.assertEqual(self.state_path.read_bytes(), previous_state)

    def test_directory_symlinks_are_excluded_from_part_discovery(self):
        outside = self.sandbox / "outside-section"
        outside_part = outside / "001-outside-part"
        outside_part.mkdir(parents=True)
        (self.root / "001-a-linked-section").symlink_to(
            outside, target_is_directory=True
        )
        (self.root / self.parts[0].parent / "001-a-linked-part").symlink_to(
            outside_part, target_is_directory=True
        )
        source = self.write_download()

        self.run_mover()

        self.assertTrue((self.root / self.parts[0] / source.name).is_file())
        self.assertFalse((outside_part / source.name).exists())
        self.assert_cursor(1)

    def original_numbered_curriculum(self):
        numbered = [Path('001-first-section/041-introduction'),
                    Path('001-first-section/042-next-topic'),
                    Path('002-second-section/043-section-two')]
        for old, new in zip(self.parts, numbered):
            (self.root / old).rename(self.root / new)
        exercise = Path('001-first-section/coding-exercise-001-practice')
        (self.root / exercise).mkdir()
        (self.root / exercise / 'note.md').write_text('## Coding Exercise 001: Practice\n')
        self.parts = [numbered[0], numbered[1], exercise, numbered[2]]
        self.curriculum_path = self.root / 'curriculum.json'
        self.curriculum_path.write_text(json.dumps({
            'version': 1, 'parts': [{'path': str(path)} for path in self.parts]}))
        self.git('add', '-A')
        self.git('commit', '--quiet', '-m', 'Original curriculum fixture')

    def test_original_lecture_numbers_and_exercise_order_follow_html_manifest(self):
        self.original_numbered_curriculum()
        self.run_mover('--set', '001', '042')
        self.assert_cursor(1)
        self.run_mover()
        self.assert_cursor(2)
        result = self.run_mover('--status')
        self.assertIn('coding-exercise-001-practice', result.stdout)
        self.run_mover()
        self.assert_cursor(3)
        self.assertIn('043-section-two', self.run_mover('--status').stdout)
        self.run_mover('--set', '002', '043')
        self.assert_cursor(3)
        self.run_mover('--set', '002', '001', success=False)
        self.assert_cursor(3)

    def test_exercise_selector_does_not_stage_commit_or_move(self):
        self.original_numbered_curriculum()
        before = self.head()
        source = self.write_download()
        self.run_mover('--set-exercise', '1')
        self.assert_cursor(2)
        self.assertEqual(self.head(), before)
        self.assertTrue(source.is_file())
        self.assertEqual(self.git('diff', '--cached', '--name-only').stdout, '')
        self.run_mover('--set-exercise', '999', success=False)
        self.assert_cursor(2)

    def test_curriculum_missing_or_escaping_entries_fail_without_mutation(self):
        self.original_numbered_curriculum()
        source = self.write_download()
        before = self.head()
        for records in ([{'path': '../outside'}],
                        [{'path': str(self.parts[0])}],
                        [{'path': str(path)} for path in self.parts] + [{'path': str(self.parts[0])}]):
            with self.subTest(records=records):
                self.curriculum_path.write_text(json.dumps({'version': 1, 'parts': records}))
                self.run_mover(success=False)
                self.assertFalse(self.state_path.exists())
                self.assertTrue(source.is_file())
                self.assertEqual(self.head(), before)

    def test_first_run_has_no_finished_part_to_commit(self):
        note = self.root / self.parts[0] / "note.md"
        note.write_text("## 001 Introduction\nMy notes\n", encoding="utf-8")
        self.git("add", str(note.relative_to(self.root)))
        before_head = self.head()
        before_index = self.git("diff", "--cached", "--binary").stdout
        source = self.write_download()

        self.run_mover()

        self.assertEqual(self.head(), before_head)
        self.assertEqual(self.git("diff", "--cached", "--binary").stdout, before_index)
        self.assertTrue((self.root / self.parts[0] / source.name).is_file())
        self.assert_cursor(1)

    def test_commits_whole_repo_with_finished_title_before_moving_next_resources(self):
        self.save_cursor(1)
        title = "001 Hands-On: Java / What's Next?"
        finished_note = self.root / self.parts[0] / "note.md"
        finished_note.write_text(f"Introductory text\n\n## {title}\nNotes\n", encoding="utf-8")
        staged = self.root / "staged.txt"
        staged.write_text("initial stage\n", encoding="utf-8")
        self.git("add", staged.name)
        staged.write_text("later working tree contents\n", encoding="utf-8")
        untracked = self.root / "another directory" / "new file.txt"
        untracked.parent.mkdir()
        untracked.write_text("another part of the repo\n", encoding="utf-8")
        deleted_note = self.root / self.parts[2] / "note.md"
        deleted_note.unlink()
        source = self.write_download("next lesson.pdf", b"incoming file")
        destination = self.root / self.parts[1] / source.name
        marker = self.sandbox / "hook confirmed ordering"
        hook = self.root / ".git" / "hooks" / "pre-commit"
        hook.write_text(
            "#!/usr/bin/env python3\n"
            "from pathlib import Path\n"
            "import subprocess\n"
            f"assert Path({str(source)!r}).is_file()\n"
            f"assert not Path({str(destination)!r}).exists()\n"
            "paths = subprocess.check_output(['git', 'diff', '--cached', "
            "'--name-only', '-z']).decode().split('\\0')\n"
            "assert not any(path.startswith('downloads/') for path in paths)\n"
            f"Path({str(marker)!r}).write_text('passed')\n",
            encoding="utf-8",
        )
        hook.chmod(0o755)

        self.run_mover()

        self.assertEqual(self.git("log", "-1", "--format=%s").stdout.strip(), title)
        self.assertEqual(marker.read_text(encoding="utf-8"), "passed")
        committed = self.committed_paths()
        self.assertIn("staged.txt", committed)
        self.assertIn(untracked.relative_to(self.root).as_posix(), committed)
        self.assertNotIn(deleted_note.relative_to(self.root).as_posix(), committed)
        self.assertFalse(any(path.startswith("downloads/") for path in committed))
        self.assertNotIn(destination.relative_to(self.root).as_posix(), committed)
        self.assertFalse(any(path.startswith(".download-progress") for path in committed))
        self.assertEqual(
            self.git("show", "HEAD:staged.txt").stdout,
            "later working tree contents\n",
        )
        self.assertEqual(destination.read_bytes(), b"incoming file")
        self.assertFalse(source.exists())
        self.assert_cursor(2)

    def test_cross_section_transition_commits_previous_section_last_part(self):
        self.save_cursor(2)
        (self.root / self.parts[1] / "note.md").write_text(
            "## 002 Finishing Section One\n", encoding="utf-8"
        )
        (self.root / self.parts[2] / "note.md").write_text(
            "## 001 Starting Section Two\n", encoding="utf-8"
        )
        source = self.write_download()

        self.run_mover()

        self.assertEqual(
            self.git("log", "-1", "--format=%s").stdout.strip(),
            "002 Finishing Section One",
        )
        self.assertTrue((self.root / self.parts[2] / source.name).is_file())
        self.assert_cursor(3)

    def test_clean_repo_still_gets_completion_commit_and_advances(self):
        self.save_cursor(1)
        before = self.head()

        self.run_mover()

        self.assertNotEqual(self.head(), before)
        self.assertEqual(self.git("log", "-1", "--format=%s").stdout.strip(), "Existing notes")
        self.assertEqual(self.git("diff", f"{before}..HEAD", "--name-only").stdout, "")
        self.assert_cursor(2)

    def test_missing_note_title_falls_back_to_readable_finished_folder_name(self):
        self.save_cursor(1)
        (self.root / self.parts[0] / "note.md").write_text(
            "Some notes without a level-two title\n", encoding="utf-8"
        )

        self.run_mover()

        subject = self.git("log", "-1", "--format=%s").stdout.strip()
        self.assertEqual(subject.lower(), "001 introduction")
        self.assert_cursor(2)

    def test_failed_commit_hook_keeps_download_and_progress(self):
        self.save_cursor(1)
        previous_state = self.state_path.read_bytes()
        before = self.head()
        source = self.write_download()
        hook = self.root / ".git" / "hooks" / "pre-commit"
        hook.write_text("#!/bin/sh\necho 'test rejected commit' >&2\nexit 42\n", encoding="utf-8")
        hook.chmod(0o755)

        result = self.run_mover(success=False)

        self.assertIn("test rejected commit", result.stderr)
        self.assertEqual(self.head(), before)
        self.assertEqual(self.state_path.read_bytes(), previous_state)
        self.assertTrue(source.is_file())
        self.assertFalse((self.root / self.parts[1] / source.name).exists())

    def test_missing_git_identity_keeps_download_and_progress(self):
        self.save_cursor(1)
        self.git("config", "--unset", "user.name")
        self.git("config", "--unset", "user.email")
        self.git("config", "user.useConfigOnly", "true")
        previous_state = self.state_path.read_bytes()
        before = self.head()
        source = self.write_download()

        self.run_mover(success=False)

        self.assertEqual(self.head(), before)
        self.assertEqual(self.state_path.read_bytes(), previous_state)
        self.assertTrue(source.is_file())
        self.assertFalse((self.root / self.parts[1] / source.name).exists())

    def test_final_part_commits_once_without_moving_or_wrapping(self):
        self.save_cursor(len(self.parts))
        title = "001 Final Part: Ready!"
        (self.root / self.parts[-1] / "note.md").write_text(
            f"## {title}\nFinished notes\n", encoding="utf-8"
        )
        source = self.write_download("after-course.pdf")
        before = self.head()

        self.run_mover()

        finalized_head = self.head()
        self.assertNotEqual(finalized_head, before)
        self.assertEqual(self.git("log", "-1", "--format=%s").stdout.strip(), title)
        self.assertTrue(source.is_file())
        self.assert_cursor(len(self.parts))
        self.run_mover()
        self.assertEqual(self.head(), finalized_head)
        self.assertTrue(source.is_file())
        self.assertFalse((self.root / self.parts[0] / source.name).exists())

    def test_status_preview_set_and_reset_never_stage_or_commit(self):
        note = self.root / self.parts[0] / "note.md"
        note.write_text("## Unstaged note\n", encoding="utf-8")
        staged = self.root / "staged.txt"
        staged.write_text("staged contents\n", encoding="utf-8")
        self.git("add", staged.name)
        source = self.write_download()
        for arguments in (("--status",), ("--preview",), ("--set", "2", "1"), ("--reset",)):
            with self.subTest(arguments=arguments):
                self.save_cursor(1)
                before_head = self.head()
                before_index = self.git("diff", "--cached", "--binary").stdout
                before_status = self.git("status", "--porcelain=v1").stdout

                self.run_mover(*arguments)

                self.assertEqual(self.head(), before_head)
                self.assertEqual(self.git("diff", "--cached", "--binary").stdout, before_index)
                self.assertEqual(self.git("status", "--porcelain=v1").stdout, before_status)
                self.assertTrue(source.is_file())

    def test_retry_after_failed_move_does_not_duplicate_completion_commit(self):
        self.save_cursor(1)
        source = self.write_download()
        fake_bin = self.sandbox / "retry-fake-bin"
        fake_bin.mkdir()
        fake_mv = fake_bin / "mv"
        fake_mv.write_text("#!/bin/sh\nexit 17\n", encoding="utf-8")
        fake_mv.chmod(0o755)
        environment = {"PATH": str(fake_bin) + os.pathsep + os.environ["PATH"]}
        before = self.head()

        self.run_mover(success=False, env=environment)

        committed_head = self.head()
        self.assertNotEqual(committed_head, before)
        self.assert_cursor(1)
        self.assertTrue(source.is_file())
        self.run_mover()
        self.assertEqual(self.head(), committed_head)
        self.assertTrue((self.root / self.parts[1] / source.name).is_file())
        self.assert_cursor(2)

    def test_partial_move_retry_keeps_next_part_files_out_of_finished_part_commit(self):
        self.save_cursor(1)
        first = self.write_download("a-first.pdf", b"first resource")
        second = self.write_download("b-second.pdf", b"second resource")
        destination = self.root / self.parts[1]
        fake_bin = self.sandbox / "partial-move-bin"
        fake_bin.mkdir()
        first_move_marker = self.sandbox / "first move succeeded"
        real_mv = shutil.which("mv")
        self.assertIsNotNone(real_mv)
        fake_mv = fake_bin / "mv"
        fake_mv.write_text(
            "#!/usr/bin/env python3\n"
            "import os\n"
            "from pathlib import Path\n"
            "import sys\n"
            f"marker = Path({str(first_move_marker)!r})\n"
            "if marker.exists():\n"
            "    print('simulated second move failure', file=sys.stderr)\n"
            "    sys.exit(17)\n"
            "marker.write_text('first move attempted')\n"
            f"os.execv({real_mv!r}, [{real_mv!r}, *sys.argv[1:]])\n",
            encoding="utf-8",
        )
        fake_mv.chmod(0o755)
        environment = {"PATH": str(fake_bin) + os.pathsep + os.environ["PATH"]}
        before_head = self.head()

        result = self.run_mover(success=False, env=environment)

        self.assertIn("simulated second move failure", result.stderr)
        committed_head = self.head()
        self.assertNotEqual(committed_head, before_head)
        self.assertFalse(first.exists())
        self.assertEqual((destination / first.name).read_bytes(), b"first resource")
        self.assertTrue(second.is_file())
        self.assertFalse((destination / second.name).exists())
        self.assert_cursor(1)
        note = self.root / self.parts[0] / "note.md"
        note.write_text("## Existing notes\nWritten after the failed move\n", encoding="utf-8")
        new_file = self.root / "created-after-failure.txt"
        new_file.write_text("New work after the completion commit\n", encoding="utf-8")

        self.run_mover()

        self.assertEqual(self.head(), committed_head)
        self.assertEqual(self.git("diff", "--cached", "--name-only").stdout, "")
        committed = self.committed_paths()
        self.assertNotIn((self.parts[1] / first.name).as_posix(), committed)
        self.assertNotIn((self.parts[1] / second.name).as_posix(), committed)
        self.assertNotIn(new_file.name, committed)
        self.assertEqual(
            self.git("show", f"HEAD:{self.parts[0].as_posix()}/note.md").stdout,
            "## Existing notes\n",
        )
        self.assertIn("Written after the failed move", note.read_text(encoding="utf-8"))
        self.assertEqual((destination / first.name).read_bytes(), b"first resource")
        self.assertEqual((destination / second.name).read_bytes(), b"second resource")
        self.assertFalse(second.exists())
        self.assert_cursor(2)

    def test_missing_git_repo_prevents_moving_or_advancing(self):
        self.save_cursor(1)
        before_state = self.state_path.read_bytes()
        source = self.write_download()
        shutil.rmtree(self.root / ".git")

        self.run_mover(success=False)

        self.assertTrue(source.is_file())
        self.assertEqual(self.state_path.read_bytes(), before_state)
        self.assertFalse((self.root / self.parts[1] / source.name).exists())

    def test_force_staged_or_tracked_downloads_are_rejected_before_staging_repo(self):
        self.save_cursor(1)
        before_state = self.state_path.read_bytes()
        source = self.write_download()
        self.git("add", "--force", "--", "downloads/lecture.mp4")
        for tracked in (False, True):
            with self.subTest(tracked=tracked):
                if tracked:
                    self.git("commit", "--quiet", "-m", "Legacy tracked download fixture")
                before_head = self.head()
                before_index = self.git("diff", "--cached", "--binary").stdout

                result = self.run_mover(success=False)

                self.assertIn("already tracked or staged", result.stderr)
                self.assertEqual(self.head(), before_head)
                self.assertEqual(self.git("diff", "--cached", "--binary").stdout, before_index)
                self.assertEqual(self.state_path.read_bytes(), before_state)
                self.assertTrue(source.is_file())
                self.assertFalse((self.root / self.parts[1] / source.name).exists())

    def test_course_folder_inside_parent_git_repo_is_rejected(self):
        self.save_cursor(1)
        before_state = self.state_path.read_bytes()
        source = self.write_download()
        shutil.rmtree(self.root / ".git")
        subprocess.run(
            ["git", "-C", str(self.sandbox), "init", "--quiet"],
            check=True,
            capture_output=True,
            env=self.git_environment,
            timeout=10,
        )
        self.git("config", "user.name", "Parent Fixture")
        self.git("config", "user.email", "parent-fixture@example.invalid")
        self.git("config", "commit.gpgsign", "false")
        self.git("add", "--all")
        self.git("commit", "--quiet", "-m", "Parent repository fixture")
        before_head = self.head()
        note = self.root / self.parts[0] / "note.md"
        note.write_text("## Must not commit into parent\n", encoding="utf-8")

        result = self.run_mover(success=False)

        self.assertIn("repository root", result.stderr)
        self.assertEqual(self.head(), before_head)
        self.assertEqual(self.git("diff", "--cached", "--name-only").stdout, "")
        self.assertEqual(self.state_path.read_bytes(), before_state)
        self.assertTrue(source.is_file())


if __name__ == "__main__":
    unittest.main()
