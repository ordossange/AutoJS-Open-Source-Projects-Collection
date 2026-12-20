# Task manifests

Task behavior is declared in `autox/config/tasks/` and validated by `autox/src/core/task-manifest.js`. Execution is owned by `autox/src/core/task-engine.js`; device interaction is isolated under `autox/runtime/autojs/`.

A safe task defines:

- a known starting screen;
- bounded template or color guards;
- one target per action;
- expected transition evidence;
- a goal action or an explicit safety gate;
- tap, wait, and duration limits;
- a safe destination after success or failure.

Use `require` when a missing condition means the screen is wrong and the task must stop. Use `guard` when the step is optional. A named `gate` lets later work skip safely after a shared resource or event condition closes.

Run `npm run validate` after changing a manifest or image. Behavior tests should load the real manifest and assert visible outcomes, safety boundaries, and failure recovery.
