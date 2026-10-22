#!/usr/bin/env bash
# Commit the finished part, then move downloads into the next course part.
set -eu

repo_root=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd -P)
exec python3 "$repo_root/scripts/move-downloads.py" "$@"
