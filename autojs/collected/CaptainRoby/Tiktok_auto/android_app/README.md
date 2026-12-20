# Android Control App

First-stage native Android control app for the existing FastAPI backend.

## What this version does

- Login with the existing `/auth/login` endpoint.
- Persist the login access token locally.
- Read the default backend URL and device token at build time.
- Show command-center status from `/status`.
- Start and stop tasks with `/control/start` and `/control/stop`.
- Display captured leads from `/leads`.

## Open in Android Studio

1. Open the `android_app` directory.
2. Let Android Studio sync the Gradle project.
3. Run the `app` configuration on an emulator.

## Backend URL and device token

The app auto-generates these values during Gradle sync/build:

- `BuildConfig.DEFAULT_BACKEND_BASE_URL`
- `BuildConfig.DEVICE_API_TOKEN`

Gradle reads `DEVICE_API_TOKEN` from `../server/.env` and uses it for `/device/heartbeat` and `/analyze`.
For the backend URL, Gradle prefers `backend.baseUrl` in `android_app/local.properties`, then backend URL variables in `../server/.env`, then the legacy Auto.js script at `../legacy/autojs_client/main.js`, then a detected LAN IP, then `http://10.0.2.2:8000`.

## First checks in emulator

1. Launch the backend with `python -m server.main`.
2. Start an Android emulator in Android Studio.
3. Open the app and login with an approved account.
5. Confirm the dashboard can refresh status and load leads.
6. Use `Start` and `Stop` to verify backend control endpoints respond normally.
