# PayGPO Gateway — Mobile Agent

AutoX.js agent that runs on cloud phones (GeeLark) to execute GPO payout tasks.

## Quick Start

### 1. Install AutoX.js

Install [AutoX.js](https://github.com/kkevsekk1/AutoX) on the cloud phone via ADB or the GeeLark app store.

Grant permissions when prompted:
- Accessibility Service
- Screenshot / Screen Capture
- Storage

### 2. Configure

Open `autojs/config.js` and set:

```js
GATEWAY_BASE_URL: 'http://YOUR_SERVER_IP:3900/api',
DEVICE_CODE: '',        // leave blank to auto-detect from device.serial
CLOUD_PHONE_ID: '',     // optional: GeeLark cloud_phone_id for this device
```

`DEVICE_CODE` must match the value registered in the `devices` table (or it will be auto-created on first heartbeat).

### 3. Import Project into AutoX.js

In AutoX.js: **Projects → Import** → select the `autojs/` folder.

The load order matters — AutoX.js loads files alphabetically, so `config.js` (c) loads before `main.js` (m), which is correct.

### 4. Run

Tap **Run** on `main.js` (or set it as the project entry point).

The agent will:
1. Send a heartbeat every 10 s with battery level and device info
2. Poll for a task every 5 s
3. On task claim: report `running`, attempt `executeGpoPayout()`, upload a screenshot, report `submitted` or `manual`

### 5. Verify

Check the Admin UI → **Auto Monitor** for the device heartbeat, and **Payout Task** for task status updates.

---

## Implementing Real Payout Automation

Edit `main.js` → `executeGpoPayout(task)`. Replace the stub `throw` with:

1. Launch the GPO payout app  
   ```js
   app.launch('com.example.gpopayout');
   sleep(3000);
   ```
2. Navigate and fill fields using AutoX UI selectors  
   ```js
   id('amount_field').findOne().setText(String(task.amount));
   ```
3. Confirm and capture the result reference number
4. Return `{ success: true, ref_no: '...' }`

---

## API Endpoints Used

| Purpose | Method | Path |
|---|---|---|
| Heartbeat | POST | `/api/devices/heartbeat` |
| Claim task | POST | `/api/tasks/claim` |
| Report progress | POST | `/api/tasks/:id/progress` |
| Upload screenshot | POST | `/api/screenshots` (multipart) |
| Report received SMS | POST | `/api/devices/sms` |
| Pull queued replies | GET | `/api/devices/sms-outbox?device_code=` |
| Report reply result | POST | `/api/devices/sms-outbox/:id/result` |
| Pull switch command | GET | `/api/devices/sim-switch?device_code=` |
| Report switch result | POST | `/api/devices/sim-switch/:id/result` |

---

## GCash 短信中继(GCash内充自动回复)

采集端读取本机收到的 GCash 短信上报后端(解析余额 / 自动回复 CASHOUT 充值确认),
并把后端排队的回复用 `SmsManager` 发出去。对应后端「GCash内充」独立页与闭环记账。

### 配置(`autojs/config.js`)

```js
SMS_RELAY_ENABLED: true,
GCASH_NUMBER: '09XXXXXXXXX',   // 本机 GCash/SIM 号码；留空则自动识别，读不到需手填
SMS_POLL_INTERVAL_MS: 5000,
```

**号码自动上传**:采集端每读到一条新短信,就带上本机号码(`GCASH_NUMBER`,留空时自动从
SIM 识别)上报;后端在入库时**自动把该号建进号码列表**(`upsertNumber`),无需手动「新增号码」。
只有当号码既没配置、又读不到时,`sim_number` 为空,号码不会进列表(短信仍入收件箱)。

### 权限(关键)

AutoX.js 应用必须持有 **READ_SMS**、**SEND_SMS**(读收件箱 + 发回复),自动识别号码还需
**READ_PHONE_STATE / READ_PHONE_NUMBERS**。脚本启动时会 `runtime.requestPermissions([...])`
弹一次;若被拒或系统不弹,需在 系统设置 → 应用 → AutoX.js → 权限 里手动开启。打包成独立
APK 时,确保 APK 也声明这些权限。

### 工作方式

- 每 `SMS_POLL_INTERVAL_MS`:① 查 `content://sms/inbox` 中 `_id` 大于上次的记录 → 批量 POST
  `/api/devices/sms`(带 `sms_id` 幂等去重),游标存在 `storages('gcash_sms_relay').last_id`;
  ② GET `/api/devices/sms-outbox` 取待发回复 → `SmsManager.sendMultipartTextMessage` 发送 →
  POST `/api/devices/sms-outbox/:id/result` 回报。
- 后端 `auto_reply_enabled` 关时不会下发回复(只解析),中继照常上报收件;开启后才会有待发回复。
- 中继独立于 payout 任务运行(发短信走后台,不占用 UI)。

### 卡多宝切卡(STK「多号切换」)

采集端可执行后端下发的切卡命令,自动化「卡多宝」(系统 SIM工具箱 `com.android.stk` 承载、
卡库适配器 STK 推送的菜单)。切卡路径:卡多宝 → 多号切换 → 点 `CARD-N`(`*CARD-x`=当前在用,
共 CARD-1..16)。

- 配置:`SIM_SWITCH_ENABLED`(默认 true)、`SIM_SWITCH_POLL_MS`。
- 流程:每 `SIM_SWITCH_POLL_MS` GET `/api/devices/sim-switch` 取待执行命令 → `switchCard(slot)`
  (启动卡多宝 → 无障碍点击「多号切换」→ 点击「CARD-slot」→ 等 SIM 重载 → 读新 ICCID)→
  POST `/api/devices/sim-switch/:id/result`(带 iccid/changed)。**仅在无 payout 任务运行时执行**(切卡占用 UI)。
- 号码读不到(Smart 卡)时用 **ICCID** 认卡(`getSimSerialNumber`)。只 1 张卡时切空槽会退回原卡
  (changed=false);≥2 张卡才见 ICCID 真正变化。
- 后台触发:「GCash内充」页 → 切卡 → 选设备 + 卡槽 → 下发。

### Heartbeat payload

```json
{
  "device_code": "SERIAL123",
  "device_name": "Samsung Galaxy S21",
  "agent_version": "0.1.0",
  "battery_level": 87,
  "status": "idle",
  "metadata": { "sdk": 31, "width": 1080, "height": 2400 }
}
```

### Task claim response

```json
{ "task": { "id": 42, "task_no": "T-0042", "amount": "1000.00", ... } }
```

Task is `null` when no task is available — agent sleeps and retries.

### Progress statuses

| Status | Meaning |
|---|---|
| `running` | Agent received task and started |
| `submitted` | Payout form submitted in app |
| `manual` | Automation failed, needs human review |
| `error` | Unrecoverable agent exception |

---

---

## 打包成独立 APK

将脚本打包为独立 APK 后可直接安装到云手机，无需依赖 AutoX.js IDE。

### 前置条件

- 一台已安装 AutoX.js（kkevsekk1/AutoX）的 Android 设备或 GeeLark 云手机
- 本项目 `autojs/` 目录已传入设备

### 步骤

**1. 修改 config.js，填入生产配置**

```js
GATEWAY_BASE_URL: 'http://YOUR_SERVER_IP:3900/api',
DEVICE_CODE: 'PHONE-001',   // 每台手机填唯一编号
CLOUD_PHONE_ID: 'xxxxxxxx'
```

**2. 将 `autojs/` 目录推入设备**

```bash
adb push mobile-agent/autojs /sdcard/gpo-agent
```

**3. 在 AutoX.js 中导入项目**

AutoX.js → 项目 → 右上角菜单 → **导入项目** → 选择 `/sdcard/gpo-agent`

**4. 打包为 APK**

在项目列表长按 `gpo-agent` → **打包** → 确认以下信息：

| 字段 | 值 |
|---|---|
| 应用名称 | PayGPO Agent |
| 包名 | com.gpo.payoutagent |
| 版本号 | 0.1.0 |
| 入口文件 | main.js |

点击 **开始打包** → 等待生成（约 30–60 秒）→ APK 保存在 `/sdcard/` 下。

**5. 导出 APK**

```bash
# 查找生成的 APK
adb shell ls /sdcard/*.apk

# 拉到本地
adb pull /sdcard/GPOPayoutAgent.apk ./mobile-agent/GPOPayoutAgent.apk
```

### 批量部署到 GeeLark 云手机

APK 生成后通过 GeeLark 控制台或 ADB 批量安装：

```bash
# 通过 GeeLark ADB 端口安装（每台云手机端口不同，示例 5555）
adb connect 127.0.0.1:5555
adb install -r mobile-agent/GPOPayoutAgent.apk

# 安装后启动
adb shell am start -n com.gpo.payoutagent/.MainActivity
```

或在 GeeLark 控制台 → **应用管理** → **上传 APK** → 批量推送到设备组。

### 注意事项

- `config.js` 里的 `DEVICE_CODE` 已在打包时写死；每台手机需要打包一个独立 APK（或运行时动态读取 `device.serial`，将 `DEVICE_CODE` 留空）
- 留空 `DEVICE_CODE` 时脚本自动用 `device.serial`，同一个 APK 可以分发给多台手机
- 首次安装后需手动授予**无障碍服务**和**截图**权限

---

## Files

```
mobile-agent/
├── README.md              ← this file
└── autojs/
    ├── project.json       ← AutoX.js 打包配置
    ├── config.js          ← 每台设备的运行时配置
    └── main.js            ← 脚本入口
```
