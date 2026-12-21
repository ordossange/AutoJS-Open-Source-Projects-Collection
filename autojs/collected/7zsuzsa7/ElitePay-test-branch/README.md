# GPO Payout Gateway

Independent payout gateway prototype. This project is intentionally not connected to the existing GPO Management system yet.

## Stack

- Backend: Node.js, Express, MySQL/MariaDB
- Frontend: Vue 3, Vite
- Mobile agent: Auto.js / AutoX.js example scripts

## Project Layout

```text
backend/       Express API
frontend/      Vue admin UI
mobile-agent/  Auto.js/AutoX.js scripts
sql/           MySQL initialization SQL
```

## First Stage Features

- Device heartbeat
- Mobile device task claim
- Mobile progress/result callback
- Admin task creation
- Device and task list APIs
- Task detail and logs
- Screenshot upload to `/uploads/screenshots`
- Unified JSON responses
- Transaction-based task claim lock
- One active task per device

## Database

Create tables:

```bash
mysql -u root -p < sql/init.sql
mysql -u root -p gpo_payout_gateway < sql/20260517_cloud_phone_bindings.sql
mysql -u root -p gpo_payout_gateway < sql/20260517_task_cloud_phone_binding.sql
mysql -u root -p gpo_payout_gateway < backend/scripts/migrate-api-docs.sql
```

Tables:

- `gateway_devices`
- `gateway_payout_tasks`
- `gateway_task_logs`
- `gateway_merchants`
- `gateway_admin_users`
- `cloud_phone_bindings`

Task statuses:

```text
pending, running, submitted, success, failed, manual, cancelled
```

Device statuses:

```text
idle, running, offline, error, manual
```

## Backend

```bash
cd backend
cp .env.example .env
npm install
npm run dev
```

Default API URL:

```text
http://localhost:3900/api
```

## Frontend

```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```

Default frontend URL:

```text
http://localhost:5173
```

Domain routing in production:

- `admin.elitepay8.com` -> Admin Portal
- `merchant.elitepay8.com` -> Merchant Portal
- `docs.elitepay8.com` -> Public API Docs

## Core API

### Health

```http
GET /api/health
```

### Device Heartbeat

```http
POST /api/devices/heartbeat
Content-Type: application/json

{
  "device_code": "AUTOJS-001",
  "device_name": "Pixel 7",
  "agent_version": "0.1.0",
  "battery_level": 88,
  "status": "idle"
}
```

### Claim Task

```http
POST /api/tasks/claim
Content-Type: application/json

{
  "device_code": "AUTOJS-001"
}
```

Claiming runs inside a database transaction and locks the device and selected pending task with `FOR UPDATE`. If the device already has an active task, that task is returned instead of assigning a second task.

### Report Progress / Result

```http
POST /api/tasks/:id/progress
Content-Type: application/json

{
  "device_code": "AUTOJS-001",
  "status": "submitted",
  "message": "Submitted in payout app",
  "payload": {
    "reference_no": "REF123"
  }
}
```

### Create Payout Task

```http
POST /api/tasks
Content-Type: application/json

{
  "merchant_order_no": "ORDER-001",
  "payout_account_name": "Juan Dela Cruz",
  "payout_account_no": "09171234567",
  "payout_bank_name": "GCash",
  "amount": 1000,
  "fee": 10,
  "cloud_phone_binding_id": 1,
  "provider": "geelark",
  "cloud_phone_id": "phone-id",
  "remark": "First test payout"
}
```

### Upload Screenshot

```http
POST /api/screenshots
Content-Type: multipart/form-data

file=<image>
task_id=1
device_code=AUTOJS-001
stage=before_submit
```

## Cloud Phone Provider

The admin UI uses the generic cloud phone API so the provider can be switched later without changing the frontend.

Configure GeeLark:

```env
CLOUD_PHONE_PROVIDER=geelark
GEELARK_API_BASE=https://openapi.geelark.cn/open/v1
GEELARK_APP_ID=your-app-id
GEELARK_API_KEY=your-api-key
GEELARK_BEARER_TOKEN=your-bearer-token
```

GeeLark requests are sent as `POST` with JSON body. The provider prefers `Authorization: Bearer <token>`. If `GEELARK_BEARER_TOKEN` is empty, it falls back to GeeLark key signing with `appId`, `traceId`, `ts`, `nonce`, and `sign` headers. The provider keeps path constants in:

```text
backend/src/providers/cloud-phone/geelark.provider.js
```

The default paths are placeholders and can be corrected in one file after the official GeeLark API document is confirmed. They can also be overridden with environment variables:

```env
GEELARK_PATH_LIST_DEVICES=/phone/list
GEELARK_PATH_GET_DEVICE=/phone/detail
GEELARK_PATH_CREATE_PROFILE=/phone/profile/add
GEELARK_PATH_UPDATE_PROFILE=/phone/profile/update
GEELARK_PATH_DELETE_PROFILES=/phone/delete
GEELARK_PATH_START_DEVICE=/phone/openphone
GEELARK_PATH_STOP_DEVICE=/phone/shutdown
GEELARK_PATH_RUNNING=/phone/running
GEELARK_PATH_SUSPEND=/phone/suspend
GEELARK_PATH_SHUTDOWN=/phone/shutdown
GEELARK_PATH_ROOT_SWITCH=/phone/root/switch
GEELARK_PATH_UPLOAD_FILE=/phone/uploadFile
GEELARK_PATH_CLEAR_UPLOAD_CACHE=/phone/clearUploadCache
GEELARK_PATH_CLEAR_APP_DATA=/phone/clearAppData
GEELARK_PATH_RECOVER_PROFILE=/phone/profile/recover
GEELARK_PATH_ENABLE_ADB=/phone/adb/enable
GEELARK_PATH_GET_ADB=/phone/adb/get
GEELARK_PATH_DISABLE_ADB=/phone/adb/disable
GEELARK_PATH_SCREENSHOT=/phone/screenshot
GEELARK_PATH_ADB=/phone/adb
GEELARK_PATH_INSTALL_APK=/phone/installApp
GEELARK_PATH_UNINSTALL_APP=/phone/unInstallApp
GEELARK_PATH_LAUNCH_APP=/phone/launchApp
GEELARK_PATH_CLOSE_APP=/phone/closeApp
GEELARK_PATH_RESTART=/phone/restart
GEELARK_PATH_GET_INSTALLED_APP_LIST=/phone/getInstalledAppList
GEELARK_PATH_GROUP_LIST=/phone/group/list
GEELARK_PATH_GROUP_ADD=/phone/group/add
GEELARK_PATH_GROUP_EDIT=/phone/group/edit
GEELARK_PATH_GROUP_DELETE=/phone/group/delete
GEELARK_PATH_BATCH_UPDATE_REMARK=/phone/batchUpdate/remark
GEELARK_PATH_BATCH_UPDATE_GROUP=/phone/batchUpdate/group
GEELARK_PATH_BATCH_UPDATE_PROXY=/phone/batchUpdate/proxy
```

### Cloud Phone Center

The Cloud Phones page is now a Cloud Phone Center with tabs:

- Devices: list phones, view detail, start, suspend, shutdown, running check, restart, screenshot, root switch, ADB controls, installed apps, launch/close app, clear app data, recover profile.
- Profile Edit: update a single profile. `regionId` is intentionally not editable because GeeLark does not allow modifying it after creation.
- Create Profile: create a new profile, including `regionId`, proxy fields, and fingerprint fields.
- Groups: list, add, edit, and delete groups.
- Batch Operations: batch update remark, group, proxy, ADB enable/disable, and delete.
- Apps: install, uninstall, launch, close, clear data, and list installed apps.

Dangerous operations use browser confirmation before calling the API: delete, shutdown, recover profile, clear app data, uninstall app, and group delete. Proxy passwords are not shown in the list; proxy display is masked.

### Device Bindings

Device Bindings are a local mapping layer for future GPO payout scheduling. Open `Device Bindings` in the admin UI and click `Sync From GeeLark` to call the current provider list API and upsert rows into `cloud_phone_bindings`.

Synced fields include cloud phone ID, serial number, device name, group, SIM phone, proxy host/port/user, country, time zone, language, brand/model, and OS version. Proxy passwords are not saved as plaintext and are not returned by the API.

Editable local routing fields:

```text
business_type, gpo_account_id, bank_account_id, merchant_id, operator_user_id, status, remark
```

If a payout task has `cloud_phone_binding_id`, the claim API first looks for a binding whose `cloud_phone_id` or `serial_no` matches the claiming device code and prefers that bound task. If no binding is supplied, the original pending-task claim behavior is preserved.

### ADB Testing

The Cloud Phones page includes Enable ADB, Get ADB, and Disable ADB. `Get ADB` shows IP, port, code/password, and an `adb connect ip:port` example in the ADB result panel.

ADB code/password values are only displayed in the result panel for testing and are not saved to the database.

### API Docs

Admin users can manage markdown API docs in `API Docs` under the admin portal.

- `GET /api/admin/api-docs`
- `GET /api/admin/api-docs/:id`
- `POST /api/admin/api-docs`
- `PATCH /api/admin/api-docs/:id`
- `POST /api/admin/api-docs/:id/publish`

Public docs are served from:

- `GET /api/public/api-docs/:slug`
- `GET /api/public/api-docs/latest`

The first seeded document is a Markdown template for ElitePay API Documentation.

### Provider Response Sanitizing

All `/api/cloud-phone/*` responses are sanitized on the backend before being returned. Proxy passwords become `***`, and token/key/secret style fields are masked. There is no reveal endpoint in this first version so provider credentials are not exposed to the frontend by default.

Configure BitCloud:

```env
CLOUD_PHONE_PROVIDER=bitcloud
BIT_CLOUD_API_BASE=https://your-bit-cloud-api-base
BIT_CLOUD_API_KEY=your-api-key
```

Generic Gateway endpoints used by the frontend:

```http
GET  /api/cloud-phone/devices
GET  /api/cloud-phone/devices/:id
POST /api/cloud-phone/devices/:id/start
POST /api/cloud-phone/devices/:id/stop
POST /api/cloud-phone/devices/:id/suspend
POST /api/cloud-phone/devices/:id/shutdown
POST /api/cloud-phone/devices/:id/screenshot
POST /api/cloud-phone/devices/:id/running
POST /api/cloud-phone/devices/:id/root
POST /api/cloud-phone/devices/:id/adb/enable
POST /api/cloud-phone/devices/:id/adb/get
POST /api/cloud-phone/devices/:id/adb/disable
POST /api/cloud-phone/devices/adb/enable
POST /api/cloud-phone/devices/adb/disable
POST /api/cloud-phone/devices/:id/install-apk
POST /api/cloud-phone/devices/:id/adb
POST /api/cloud-phone/devices/:id/launch-app
POST /api/cloud-phone/devices/:id/close-app
POST /api/cloud-phone/devices/:id/restart
POST /api/cloud-phone/devices/:id/installed-apps
POST /api/cloud-phone/devices/:id/recover
POST /api/cloud-phone/devices/:id/apps/install
POST /api/cloud-phone/devices/:id/apps/uninstall
POST /api/cloud-phone/devices/:id/apps/launch
POST /api/cloud-phone/devices/:id/apps/close
POST /api/cloud-phone/devices/:id/apps/clear-data
POST /api/cloud-phone/devices/:id/apps/installed
POST /api/cloud-phone/profiles
POST /api/cloud-phone/devices/:id/profile
POST /api/cloud-phone/devices/delete
GET  /api/cloud-phone/groups
POST /api/cloud-phone/groups
POST /api/cloud-phone/groups/:id
POST /api/cloud-phone/groups/:id/delete
POST /api/cloud-phone/batch/remark
POST /api/cloud-phone/batch/group
POST /api/cloud-phone/batch/proxy
POST /api/cloud-phone/files/upload
POST /api/cloud-phone/files/clear-upload-cache
```

`launch-app` and `close-app` require:

```json
{ "packageName": "com.example.app" }
```

Legacy BitCloud-specific endpoints are still available:

```http
GET  /api/bitcloud/devices
POST /api/bitcloud/devices/:id/start
POST /api/bitcloud/devices/:id/stop
POST /api/bitcloud/devices/:id/screenshot
POST /api/bitcloud/devices/:id/install-apk
POST /api/bitcloud/devices/:id/adb
```

The frontend prioritizes `/api/cloud-phone/*`. Legacy `/api/bitcloud/*` is retained for direct BitCloud testing.

## Mobile Agent

Example script:

```text
mobile-agent/autojs/gateway-agent-example.js
```

This is only a Gateway integration skeleton. It does not perform real bank or GPO app automation yet.

## Response Format

Success:

```json
{
  "ok": true,
  "message": "ok",
  "data": {}
}
```

Failure:

```json
{
  "ok": false,
  "message": "error message",
  "data": null
}
```
