# java-remastered
mastering java with tim

Old lesson notes and resources are stored in each matching part's `previous/`
directory. Standalone projects remain intact under `previous/workplace/`.
See the [first edition migration report](migration/first-edition-report.md) for
the mappings, shared resources, and unmatched originals retained in `first_edition/`.

Run the central script from the repository root:

```bash
./move-downloads.sh
```

When you finish a part, download the next part's resources into `downloads/`, then
run the script. It stages the whole repository with `git add -A` and commits it
using the **finished part's title** from `note.md`, without the `##` prefix. This
includes its three-digit number, capitalization, and original punctuation.
It creates a completion commit even when the repository has no changes.

Only after the commit succeeds does it move completed downloads into the saved
next part and advance the counter **even if downloads is empty**. For example,
when the saved next destination is `002/003`, it commits `002/002` before moving
resources into `002/003`. The first run at `001/001` has no finished part to commit.

`downloads/` and local progress files are ignored by Git. Previously tracked or
force-staged downloads must be removed from the index before the script will
commit. Files stay on disk when using `git rm -r --cached -- downloads`.

Sections and their nested parts are visited in numerical order, starting at
`001/001`. After a section's last part, it selects part `001` of the next section.
After finishing the final part, run the script once more to record its completion
commit. It then stops without moving any more downloads or wrapping around.

```bash
`./move-downloads.sh --status `       # Show the next destination
./move-downloads.sh --preview       # Show files and destination without changes
./move-downloads.sh --set 019 004    # Select section 019, part 004 as the next destination
./move-downloads.sh --reset         # Start again at the first part
```

The script works from any current directory when called by its path. In Ubuntu
Files, right-click the root `move-downloads.sh` and select **Run as a Program**.

Progress is saved locally in `.download-progress.json`, which Git ignores.
`--status`, `--preview`, `--set`, and `--reset` never stage, commit, or move downloads;
the first two also leave the counter unchanged. Notes do not determine progress. Use `--set`
to choose your actual starting point if you have already completed earlier parts.
Section and part selectors start at `001`; the displayed counter starts at `001`
and counts parts across all sections.

Existing destination files are never overwritten. A filename conflict or move
error stops the run and keeps the same destination. Conflicts are checked before
staging or committing. A Git failure stops before any downloads move, preserving
staged changes for review. Git uses your existing identity and normal hooks.
If a later move fails, the completion commit remains and earlier files may already
be in that part. Resolve the error and retry; while Git HEAD is still the recorded
completion commit, the retry resumes the move without staging or committing again.
Changes made after that commit remain for the next completion commit. `--set` and
`--reset` clear the completion marker.

Browser download fragments (`.part`, `.crdownload`, and `.download`), directories,
and symlinks stay in `downloads/`. **The counter still advances when only these
skipped entries remain.** Let downloads finish before running so unfinished
resources are not picked up for a later part. Archives move without extraction.

The root launcher uses Python 3 and the shared implementation in
`scripts/move-downloads.py`. Only one mover can run at a time.
