# Repository Guidelines

## Project Structure & Module Organization
- `src/` holds Auto.js scripts; `src/services/` handles Feishu messaging, media download/cleanup, and Xiaohongshu UI automation; `src/utils/` offers logging/helpers; `src/config/config.js` stores device/account defaults.
- Test harness lives in `src/test_*.js` for integration-style checks inside Auto.js; `docs/` keeps reference notes; `assets/` stores sample media; `小红书上传功能.js` is a legacy reference script.

## Build, Test, and Development Commands
- `npm install` installs Auto.js Pro typings for editor hints (no build step).
- Device runs: open `src/main.js` in Auto.js/packaged app, ensure accessibility+storage permissions, tap Run.
- Targeted checks: run `src/test_upload_integration.js`, `src/test_product_functionality.js`, or `src/test_dynamic_file_selection.js` in Auto.js.
- Desktop sanity: `node --check src/services/xhs_upload_service.js` to catch syntax issues (automation APIs only work on-device).

## Coding Style & Naming Conventions
- ES5/CommonJS with `var`, prototype methods, 4-space indent, semicolons.
- Snake_case file names for services/tests; PascalCase classes (e.g., `XhsUploadService`); camelCase functions/methods.
- Use `src/utils/logger.js` for logging; prefer `logger.info` with step context. Add `stepToast`/`toast` sparingly for user feedback.

## Testing Guidelines
- Name new checks `test_<feature>.js` alongside existing tests.
- Validate flows on a non-production device account; collect logs from `/sdcard/xhs_auto_logs/` (when enabled).
- Re-run integration scripts after selector changes (especially in `xhs_upload_service.js`) and capture screenshots when UI selectors shift.

## Commit & Pull Request Guidelines
- Commits: short, imperative, ~72 chars (e.g., `Add video publish flow`).
- PRs: describe intent, risks, device/emulator used, exact scripts run, and include screenshots/logs for UI-selector changes; link tasks/issues when available.

## Security & Configuration Tips
- Never commit real Feishu/XHS credentials; keep overrides in `src/config/config.js` or device files (e.g., `/storage/emulated/0/xhs_auto/account_name.txt`).
- Clear downloaded media/cache before publishing branches; align paths with config and `file_service` cleanup.
- When adjusting Xiaohongshu selectors, re-verify on the current app version and note assumptions in PRs.

## Automation Behavior Notes
- Tasks publish when within ~10 minutes of `publish_time`; account name comes from UI input or saved file.
- Feishu group notifications send on publish success/failure; media files are cleaned up afterward.
