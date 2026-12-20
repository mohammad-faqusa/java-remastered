"""Synchronize checked Java roadmap entries to two explicitly configured Todoist projects.

No credentials or project IDs are stored in the repository.
"""
import json
import os
import re
import sys
from pathlib import Path
from urllib.error import HTTPError, URLError
from urllib.parse import urlencode, quote
from urllib.request import Request, build_opener, HTTPRedirectHandler

BASE = "https://api.todoist.com/api/v1"
PROJECT_NAMES = ("Java 14-Day Plan — Week 1", "Java 14-Day Plan — Week 2")
START = "<!-- study-roadmap:start -->"
END = "<!-- study-roadmap:end -->"
CHECKBOX = re.compile(r"^- \[([ xX])\] \[.*?\]\(([^)\r\n]+/note\.md)\)\s*(?:·.*)?$", re.MULTILINE)
MARKER = re.compile(r"^Roadmap path: ([^\r\n]+)$", re.MULTILINE)


def checked_paths(readme):
    if readme.count(START) != 1 or readme.count(END) != 1:
        raise ValueError("Expected exactly one roadmap block")
    before, block = readme.split(START, 1)
    if END in before or END not in block:
        raise ValueError("Invalid roadmap block")
    block = block.split(END, 1)[0]
    rows = CHECKBOX.findall(block)
    expected_rows = re.findall(r"^- \[[ xX]\] ", block, re.MULTILINE)
    if not rows or len(rows) != len(expected_rows):
        raise ValueError("Roadmap checklist format changed; refusing to synchronize")
    return {path for status, path in rows if status.lower() == "x"}


class NoRedirect(HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return None


class Todoist:
    def __init__(self, token):
        self.token = token
        self.opener = build_opener(NoRedirect())

    def request(self, endpoint, method="GET", params=None):
        url = BASE + endpoint
        if params:
            url += "?" + urlencode(params)
        request = Request(
            url,
            data=b"" if method == "POST" else None,
            headers={"Authorization": "Bearer " + self.token, "Accept": "application/json"},
            method=method,
        )
        try:
            with self.opener.open(request, timeout=30) as response:
                data = response.read()
                return json.loads(data) if data else None
        except HTTPError as error:
            # Never include headers, response bodies, or credentials in public logs.
            raise RuntimeError(f"Todoist API returned HTTP {error.code}") from None
        except (URLError, TimeoutError):
            raise RuntimeError("Todoist API request failed") from None

    def tasks(self, project_id):
        params = {"project_id": project_id, "limit": 100}
        seen_cursors = set()
        while True:
            page = self.request("/tasks", params=params)
            for task in page["results"]:
                if task.get("project_id") != project_id:
                    raise ValueError("Unexpected project in API response")
                yield task
            cursor = page["next_cursor"]
            if not cursor:
                return
            if cursor in seen_cursors:
                raise ValueError("Repeated pagination cursor")
            seen_cursors.add(cursor)
            params["cursor"] = cursor

    def close(self, task_id):
        self.request("/tasks/" + quote(task_id, safe="") + "/close", method="POST")


def synchronize(api, project_ids, completed_paths, dry_run=False):
    if len(project_ids) != 2 or len(set(project_ids)) != 2 or not all(project_ids):
        raise ValueError("Configure exactly two distinct Todoist project IDs")
    # Validate both project identities before making any modifications.
    for project_id, expected_name in zip(project_ids, PROJECT_NAMES):
        project = api.request("/projects/" + quote(project_id, safe=""))
        if project.get("id") != project_id or project.get("name") != expected_name:
            raise ValueError("Configured project does not match the Java plan")
    # Gather all pages before modifying tasks, preserving pagination consistency.
    matching_ids = set()
    for project_id in project_ids:
        for task in api.tasks(project_id):
            markers = MARKER.findall(task.get("description") or "")
            if len(markers) == 1 and markers[0] in completed_paths:
                if task.get("due", {}) and task["due"].get("is_recurring"):
                    continue
                matching_ids.add(task["id"])
    if dry_run:
        print(f"Dry run: {len(matching_ids)} matching active task(s); no changes made.")
        return len(matching_ids)
    count = 0
    for task_id in sorted(matching_ids):
        api.close(task_id)
        count += 1
    print(f"Completed {count} matching active task(s).")
    return count


def main():
    token = os.environ.get("TODOIST_API_TOKEN", "").strip()
    ids = [part.strip() for part in os.environ.get("TODOIST_PROJECT_IDS", "").split(",")]
    if not token:
        raise ValueError("Missing TODOIST_API_TOKEN GitHub Actions secret")
    readme = Path(__file__).resolve().parents[1] / "README.md"
    completed_paths = checked_paths(readme.read_text(encoding="utf-8"))
    synchronize(Todoist(token), ids, completed_paths,
                dry_run=os.environ.get("DRY_RUN", "").lower() == "true")


if __name__ == "__main__":
    try:
        main()
    except (ValueError, RuntimeError, KeyError, TypeError, OSError):
        # Fail closed; avoid logging any private task or API response data.
        print("Synchronization failed. Check secret configuration, roadmap format, and Todoist API availability.", file=sys.stderr)
        sys.exit(1)
