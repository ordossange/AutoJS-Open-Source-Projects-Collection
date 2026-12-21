# Claude Code — Project Permissions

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
- Push target: push the feature branch and open a PR to `main` (`gh pr create --base main`); never push directly to `main`
- MPIN values must never appear in logs or committed files

## Database migrations
- Migrations live in `backend/src/migrations/*.sql`; the runner (`migrationRunner.service`) applies pending files in filename order on startup and records each **by filename** in `schema_migrations`.
- **Never edit a migration file that has already been committed/deployed.** Once its filename is recorded on an environment, the runner skips it — so any schema change added to that file is silently ignored on already-deployed environments ("works locally, missing on prod"). For any new schema change, always create a **new** migration file (e.g. `YYYYMMDD[b]_desc.sql`).
- **Never rename a migration file that has already run anywhere.** The runner keys on the filename, so a renamed file looks brand new and runs a second time on every environment that already applied it (this really happened: `20260615_backfill_payout_gpo_orderno.sql` → `20260615z_...` with zero content change re-ran the backfill on production). If the ordering is wrong, add a **new** migration that corrects it. `npm run migrate:check` warns about records whose file no longer exists — that warning means a rename or an out-of-repo `.sql`.
- **Never copy a `.sql` onto a server that is not committed to the repo.** `git reset --hard` does not remove untracked files, so it would run on every deploy from then on and nobody could tell where it came from.
- Make migrations idempotent/re-runnable: `CREATE TABLE IF NOT EXISTS`, `ADD COLUMN`/`ADD KEY` (runner skips already-exists errors 1050/1060/1061); use `INSERT ... ON DUPLICATE KEY` or guarded `UPDATE`/`WHERE ... IS NULL` for backfills. Note `INSERT IGNORE` does **not** update existing rows — use `UPDATE` to change an existing row.
- For time-window logic use numeric TZ offsets (`CONVERT_TZ(x,'+00:00','+08:00')`), not named zones (MariaDB tz tables may be absent). App timezone is Asia/Manila (UTC+8).

## Frontend build
- The committed `frontend/dist/` is what gets deployed. After changing `frontend/src`, run `npm run build` and commit the rebuilt `dist/` together with the source.
