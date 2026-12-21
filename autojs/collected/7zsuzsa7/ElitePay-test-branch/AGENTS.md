# Codex — Project Permissions

## Auto-approve
All of the following require no confirmation prompt:
- File reads, edits, and writes
- Bash commands (installs, builds, tests, scripts)
- Git add and git commit

## Requires explicit confirmation before executing
- `git push` — always ask before pushing to any remote
- `DROP TABLE`, `DELETE FROM` without WHERE, or other destructive DB operations
- Any command that affects systems outside this repository

## Project context
- Backend: Node.js / Express in `backend/`
- Frontend: Vue 3 in `frontend/`
- Push target: `origin main` (no test branch)
- MPIN values must never appear in logs or committed files
