# RVC Bot

RVC Bot is an AutoX.js/Auto.js-style Android automation project for Rise of Castles. The goal is a downloadable phone-run bot where the user can choose accounts, task priorities, timings, and safety limits from settings, while the engine stays expandable for new tools later.

## Current Shape

- `main.js` starts the UI and `BotService`.
- `engine/` owns lifecycle, state, account switching, screen reading, actions, and task execution.
- `tasks/` contains independent task modules registered through `tasks/registry.js`.
- `config/default.json` stores global defaults.
- `config/accounts.json` stores account-specific settings.
- `ui/` contains the settings surface.

## Architecture Direction

The engine should stay task-driven and plugin-friendly:

1. `BotService` handles start, stop, cycles, and account iteration.
2. `TaskEngine` selects enabled tasks, runs them with timeouts/retries, and reports structured results.
3. `ScreenReader` detects game state using accessibility text, descriptions, OCR, and image templates.
4. `ActionExecutor` is the only layer that taps, swipes, types, waits, or gestures.
5. Each task extends `BaseTask` and only describes one user workflow.

This separation makes it much easier to add later modules such as event automation, resource dashboards, template calibration, scheduled farming windows, or different games/tools.

## Near-Term Roadmap

### Phase 1: Reliable MVP

- Add startup checks for accessibility, screen capture, notification permission, and game foreground state.
- Add a dry-run mode that logs planned actions without tapping.
- Add per-task cooldowns so repeated cycles do not spam the same UI.
- Add a recover-to-city routine after every task failure.
- Store logs on device for debugging.

### Phase 2: Settings And Profiles

- Replace raw JSON editing with UI controls for accounts, task toggles, priorities, retry limits, and delays.
- Add import/export of profiles.
- Add validation for account config and task config.
- Add safe defaults for each task.

### Phase 3: Screen Model

- Build a reusable screen/state catalog instead of scattered text checks.
- Add image template calibration for buildings/buttons.
- Add OCR confidence checks for resources, troop counts, timers, and march state.
- Record failed detections with screenshots.

### Phase 4: Expansion System

- Add task metadata: id, label, category, dependencies, cooldown, risk level, and config schema.
- Add a task marketplace/local plugin folder.
- Add feature flags for beta tasks.
- Add integration points for notifications, desktop sync, and analytics.

## Development Notes

- Keep tasks small and independently testable.
- Avoid placing tap coordinates directly in tasks unless there is no UI selector or template alternative.
- Keep account credentials out of git. Use `config/accounts.local.json` or another private file for sensitive variants.
- Check the game's terms of service before using automation on live accounts.
