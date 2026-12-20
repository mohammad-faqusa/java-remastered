import unittest
from unittest.mock import Mock
from todoist_sync import checked_paths, synchronize, Todoist

README = """- [x] [Unrelated](outside/note.md)
<!-- study-roadmap:start -->
- [x] [Lecture 262](a/note.md) · 10:00
- [ ] [Lecture 263](b/note.md) · 9:37
<!-- study-roadmap:end -->
"""

class Tests(unittest.TestCase):
    def test_parse(self):
        self.assertEqual(checked_paths(README), {"a/note.md"})
        with self.assertRaises(ValueError):
            checked_paths(README.replace("a/note.md", "unexpected"))

    def test_sync_and_dry_run(self):
        api = Mock()
        api.request.side_effect = [
            {"id": "p1", "name": "Java 14-Day Plan — Week 1"},
            {"id": "p2", "name": "Java 14-Day Plan — Week 2"},
        ]
        api.tasks.side_effect = [
            [{"id": "t1", "description": "Roadmap path: a/note.md"},
             {"id": "t2", "description": "Roadmap path: b/note.md"},
             {"id": "t3", "description": "Roadmap path: a/note.md\nRoadmap path: b/note.md"}],
            [{"id": "t4", "description": "Roadmap path: outside/note.md"}]
        ]
        self.assertEqual(synchronize(api, ["p1", "p2"], {"a/note.md"}), 1)
        api.close.assert_called_once_with("t1")

    def test_no_writes_in_dry_run(self):
        api = Mock()
        api.request.side_effect = [
            {"id": "p1", "name": "Java 14-Day Plan — Week 1"},
            {"id": "p2", "name": "Java 14-Day Plan — Week 2"},
        ]
        api.tasks.side_effect = [[{"id": "t1", "description": "Roadmap path: a/note.md"}], []]
        self.assertEqual(synchronize(api, ["p1", "p2"], {"a/note.md"}, True), 1)
        api.close.assert_not_called()

    def test_pagination(self):
        api = Todoist("fake-test-token")
        api.request = Mock(side_effect=[
            {"results": [{"id": "t1", "project_id": "p1"}], "next_cursor": "next"},
            {"results": [{"id": "t2", "project_id": "p1"}], "next_cursor": None},
        ])
        self.assertEqual([t["id"] for t in api.tasks("p1")], ["t1", "t2"])

    def test_invalid_project(self):
        api = Mock()
        api.request.return_value = {"id": "p1", "name": "Unrelated"}
        with self.assertRaises(ValueError):
            synchronize(api, ["p1", "p2"], {"a/note.md"})
        api.close.assert_not_called()

if __name__ == "__main__":
    unittest.main()
