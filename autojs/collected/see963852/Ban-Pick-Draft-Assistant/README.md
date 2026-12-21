# 王者 BP 助手 PanPick

PanPick 是運行在 Auto.js Pro 9 的王者榮耀 Ban-Pick 輔助工具。它透過截圖識別雙方已選英雄，結合英雄勝率、克制、搭配與分路資料，提供 Top 推薦、分路推薦與陣容分析。

## 系統需求

- Android 裝置，建議橫屏使用。
- Auto.js Pro 9 或由本專案打包出的 APK。
- 必要權限：截圖、懸浮窗、儲存空間。
- 熱更新安裝 APK 時需要 `REQUEST_INSTALL_PACKAGES` 權限。

## 安裝與使用

1. 安裝 APK 或在 Auto.js Pro 9 中匯入專案。
2. 首次啟動時授權截圖與懸浮窗。
3. 進入王者榮耀 BP 畫面後點擊綠色懸浮球「啟」開始識別。
4. 使用頂部欄切換「對抗 / 打野 / 中路 / 發育 / 遊走 / TOP / 陣容 / 設定 / 退出」。
5. 「設定」可切換數據/實戰模式、精簡/詳細顯示、推薦數量、手動分路、手動 Ban、匯入 profile.json。

## 介面說明

- 懸浮球：啟動或停止識別循環，長按退出。
- 頂部導航欄：切換推薦視圖與設定。
- 推薦面板：固定顯示在左右識別區中間，寬度 2100px，超出高度時內部滾動。
- 陣容面板：顯示雙方已識別英雄，與推薦面板使用同一安全區域。

## 常見問題

- 識別失敗：確認已授權截圖、保持橫屏、模板圖片在 `detect/` 目錄。
- 推薦為空：確認已識別到英雄，或切換「數據模式」排除英雄池限制。
- 懸浮窗遮擋識別：目前推薦/陣容面板固定在 x=384、w=2100，不覆蓋左右識別區。
- 熱更新失敗：若 Hash 或簽名驗證失敗，程式會放棄更新並繼續運行。

## 專案架構

```text
王者Ban-Pick-Draft-Assistant/
├── main.js
├── project.json
├── heroes.json
├── tier.json
├── profile.json
├── src/
├── detect/
├── images/
├── build/
├── tools/
│   ├── build.py
│   ├── merge_tier.py
│   ├── weights.json
│   └── 遍歷項目打印.py
└── README.md
```

`src/` 是開發源碼；`main.js` 是 Auto.js Pro 9 實際入口，由 `tools/build.py` 合併生成。

## 模組說明

- `config.js`：路徑、識別區域、UI 尺寸、更新設定、分路常量。
- `state.js`：跨模組 runtime 狀態。
- `utils.js`：名稱正規化、座標計算、固定面板定位、通用工具。
- `profile.js`：用戶設定、英雄偏好、手動分路與 Ban 持久化。
- `data.js`：英雄資料載入、模板載入、截圖識別。
- `recommendation.js`：推薦算法、基礎分、克制分、搭配分、全局陣容搜索。
- `display.js`：懸浮窗內容渲染與視圖切換。
- `controller.js`：識別循環、設定選單、profile 匯入、熱更新。
- `windows.js`：懸浮窗 XML 建立與事件綁定。
- `name-aliases.js`：英雄名稱繁簡與模板別名映射。

## 資料格式

- `heroes.json`：英雄清單、分路、勝率、克制與搭配資料。
- `tier.json`：英雄強度分級資料。
- `profile.json`：用戶設定與英雄池，必須包含 `version: 1`、`settings`、`players`。

## 推薦算法摘要

- 基礎強度分：基於勝率、登場率與樣本置信度。
- 克制矩陣：按英雄對位資料加減分，資料不足時使用角色 baseline fallback。
- 搭配矩陣：按隊友配合資料加減分。
- 全局陣容搜索：按缺失分路建立候選池，做確定性組合搜索，無隨機性。
- 實戰模式：優先用 `profile.json` 中可玩的英雄池；數據模式使用全英雄資料。

## 開發流程

1. 修改 `src/` 下的模組。
2. 執行：

```powershell
python tools/build.py
```

3. 檢查 `main.js` 是否已更新。
4. 在 Auto.js Pro 9 或 APK 中測試。
5. 需要自動合併時執行：

```powershell
python tools/build.py --watch
```

## 熱更新部署

本專案使用 GitHub Releases 公開資產作為更新源。APK 內不硬編碼 GitHub PAT，避免 token 被反編譯外洩。

### 產生 RSA 金鑰

```bash
openssl genrsa -out private.pem 2048
openssl rsa -in private.pem -pubout -out public.pem
```

Windows 若 OpenSSL 不在 PATH，可使用 Git for Windows 內建版本：

```powershell
& "C:\Program Files\Git\usr\bin\openssl.exe" genrsa -out private.pem 2048
& "C:\Program Files\Git\usr\bin\openssl.exe" rsa -in private.pem -pubout -out public.pem
```

`private.pem` / `public.pem` 已在 `.gitignore` 中排除。將 `public.pem` 內容填入 `src/config.js` 的 `UPDATE_CONFIG.PUBLIC_KEY_PEM`，再執行：

```powershell
python tools/build.py
```

### 本地準備 Release 資產

`tools/release.py` 會讀取 `project.json` 的 `versionName` / `versionCode`，尋找 `build/` 內對應版本 APK，計算 SHA-256，使用 `private.pem` 對 `sha256:{hash}` 做 RSA-SHA256 簽名，並生成 `manifest.json`。

```powershell
python tools/release.py --prepare-only
```

私鑰預設路徑為專案根目錄 `private.pem`，可用環境變數覆寫：

```powershell
$env:PRIVATE_KEY_PATH="C:\secure\private.pem"
python tools/release.py --prepare-only
```

輸出位置：

```text
dist/release/vX.Y.Z/
├── manifest.json
├── app-vX.Y.Z.apk
└── app-vX.Y.Z.apk.sig
```

### 發佈到 GitHub Release

設定具有 repo release 權限的 token，只在本機環境變數使用，不寫入程式碼：

```powershell
$env:GITHUB_TOKEN="github_pat_xxx"
python tools/release.py
```

腳本會：

1. 建立或重用 `vX.Y.Z` Release。
2. 若同名資產已存在，先刪除再上傳。
3. 上傳 `manifest.json`、`app-vX.Y.Z.apk`、`app-vX.Y.Z.apk.sig`。

### 驗證 Release 資產

本地驗證：

```powershell
python tools/verify_update.py --manifest dist/release/v1.0.9/manifest.json --public-key public.pem
```

線上驗證：

```powershell
python tools/verify_update.py --manifest https://github.com/see963852/Ban-Pick-Draft-Assistant/releases/download/v1.0.9/manifest.json --public-key public.pem
```

驗證內容與 App 端一致：下載 APK、比對 `apkHash`、用公鑰驗證 `.sig`。

### 每次更新的標準流程

1. 修改 `src/` 下的源碼。
2. 修改 `project.json` 的 `versionName` / `versionCode`。建議 patch 更新加 0.0.1，功能更新加 minor，例如 `1.0.9 → 1.1.0`。
3. 執行 `python tools/build.py` 重新生成 `main.js`。
4. 在 Auto.js Pro 9 打包 APK，放入 `build/`，檔名需包含版本號。
5. 執行 `python tools/release.py --prepare-only`。
6. 執行 `python tools/verify_update.py --manifest dist/release/vX.Y.Z/manifest.json --public-key public.pem`。
7. 設定 `$env:GITHUB_TOKEN` 後執行 `python tools/release.py` 上傳 Release。
8. 線上再跑一次 `tools/verify_update.py` 驗證 GitHub assets。

### 計算 APK Hash

```bash
sha256sum app-v1.1.0.apk
```

manifest 使用格式：

```json
{
  "version": "1.1.0",
  "versionCode": 3,
  "apkUrl": "https://github.com/see963852/Ban-Pick-Draft-Assistant/releases/download/v1.1.0/app-v1.1.0.apk",
  "apkHash": "sha256:填入sha256",
  "apkSize": 12345678,
  "minVersion": "1.0.0"
}
```

### 簽名 APK Hash

```bash
printf "sha256:填入sha256" | openssl dgst -sha256 -sign private.pem | openssl base64 -A > app-v1.1.0.apk.sig
```

### 發佈 Release

1. 在 GitHub 建立 tag，例如 `v1.1.0`。
2. 上傳 `manifest.json`、`app-v1.1.0.apk`、`app-v1.1.0.apk.sig`。
3. 啟動舊版 App，程式會自動檢查 latest release。

若必須使用 Private Release，請建立後端代理服務代替在 APK 中放 PAT。

## GitHub 發佈檢查清單

- `python tools/build.py`
- 確認 `project.json.versionName` 與 Release 版本一致。
- Commit 並 push 到 `see963852/Ban-Pick-Draft-Assistant`。
- 打包 APK。
- 計算 Hash、簽名、建立 Release assets。

## 貢獻指南

歡迎提交 Issue 回報識別錯誤、英雄資料錯漏、UI 問題或推薦邏輯建議。修改程式時請保持 `src/` 為來源、`main.js` 由 build 腳本生成。
