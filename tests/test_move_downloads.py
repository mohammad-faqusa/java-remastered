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

    def run_mover(self, *arguments, success=True, env=None):
        result = subprocess.run(
            [str(self.root / "move-downloads.sh"), *arguments],
            # Deliberately run outside the repository, which also has spaces.
            cwd=self.sandbox,
            text=True,
            capture_output=True,
            timeout=10,
            env=env,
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
        self.assertIn("Next part (counter 001, 1 of 3):", result.stdout)
        self.assertFalse(self.state_path.exists())

        self.save_cursor(1)
        result = self.run_mover("--status")
        self.assertIn("Next part (counter 002, 2 of 3):", result.stdout)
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

        self.run_mover(success=False)

        self.assertEqual(launcher.read_bytes(), b"existing launcher\n")
        self.assertEqual(
            (self.downloads / "move-downloads.sh").read_bytes(),
            b"downloaded script\n",
        )
        self.assertEqual(self.state_path.read_bytes(), previous_state)

    def test_last_part_finishes_persistently_without_wrapping(self):
        self.save_cursor(2)
        self.write_download("last.mp4")
        self.run_mover()
        self.assert_cursor(3)
        completed_state = self.state_path.read_bytes()
        source = self.write_download("after-course.mp4")

        self.run_mover(success=None)
        self.run_mover("--status")
        self.run_mover("--preview")

        self.assertEqual(self.state_path.read_bytes(), completed_state)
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
        previous_state = self.state_path.read_bytes()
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
        self.assertEqual(self.state_path.read_bytes(), previous_state)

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


if __name__ == "__main__":
    unittest.main()
