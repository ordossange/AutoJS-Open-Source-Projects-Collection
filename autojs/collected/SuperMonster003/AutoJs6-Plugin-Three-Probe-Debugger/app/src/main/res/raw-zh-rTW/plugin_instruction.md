3-Probe Debugger 用於在電腦上偵錯手機中的 AutoJs6 指令碼. VS Code, JetBrains IDE, Neovim 等支援 DAP (Debug Adapter Protocol) 的編輯器連線到本外掛後, 可以設定中斷點, 逐步執行, 檢視呼叫堆疊與變數. 支援 JavaScript 指令碼, 安裝對應外掛後也可以偵錯 TypeScript 與 Node.js 指令碼.

### 開始使用

1. 在 AutoJs6 的 "外掛中心" 啟用 3-Probe Debugger.
2. 在 AutoJs6 主頁的抽屜中開啟 "除錯服務". AutoJs6 經開發連線連上電腦時, 預設也會自動開啟.
3. 使用 VS Code 時, 用 AutoJs6 VSCode 擴充功能連線到手機, 在指令碼中按 F5 開始偵錯.
4. 使用其他編輯器時, 開啟本外掛, 依首頁 "連線電腦" 一欄的說明連線到其中列出的位址與連接埠.

### 主要功能

- **中斷點**: 行中斷點, 條件中斷點, 記錄點與例外中斷點等, 也支援 `debugger` 陳述式; 指令碼暫停時還可以對變數或物件屬性設定資料中斷點, 在值被寫入時停下.
- **逐步執行與變數**: 逐步跳過, 逐步進入與逐步跳出; 檢視各執行緒的呼叫堆疊與變數, 修改變數值, 在偵錯主控台中求值.
- **開始方式**: 由電腦啟動指令碼, 附加到執行中的指令碼, 或在 AutoJs6 的編輯器與檔案管理器中選擇 "除錯執行", 讓指令碼先等待偵錯工具附加.
- **TypeScript 與 Node.js**: TypeScript 指令碼依 `.ts` 原始碼設定中斷點與逐步執行; Node.js 指令碼以偵錯模式啟動, 在 VS Code 中由其內建的 JavaScript 偵錯工具接手.
- **連線方式**: 透過傳輸線 (`adb forward`), AutoJs6 的開發連線或同一區域網路連線; 透過區域網路連線時, 先在 "設定" 中把 "監聽範圍" 改為 "區域網路 (所有網路介面)".
- **電腦配對**: 區域網路中的電腦第一次連線時, 手機會詢問是否允許; 選擇 "允許並記住" 的電腦在 "已配對的電腦" 中管理, 可以隨時撤銷.
- **外掛首頁**: 顯示偵錯服務的狀態, 連線位址與 QR 圖碼, 以及進行中的偵錯工作階段; 指令碼暫停時, 通知中附有 "繼續" 按鈕.
- **指令碼配合**: 指令碼可以用 `debugging` 模組判斷自身是否正被偵錯, 或等待偵錯工具附加, 請見 AutoJs6 文件的 [debugging](https://supermonster003.github.io/AutoJs6-Documentation/#/debugging) 一章.

### 執行需求

- Android 7.0 或更新版本, AutoJs6 6.8.1 或更新版本.
- 在 VS Code 中偵錯需要 AutoJs6 VSCode 擴充功能 1.3.0 或更新版本.
- 偵錯 TypeScript 指令碼需要 TypeScript Engine 外掛 (建議 0.7.0 或更新版本: 0.6.x 在外掛啟動後的第一次編譯可能回報 `Compiler process supervisor registration is not ready`, 再執行一次指令碼即可); 偵錯 Node.js 指令碼需要 Node.js Runtime 外掛 2.2.0 或更新版本.
- 通知權限用於顯示電腦的連線要求與指令碼暫停通知.
- 建議依外掛首頁 "保持執行" 一欄的說明設定電池與自動啟動, 以免系統在背景停止偵錯服務.

### 常見問題

**使用 VS Code 以外的編輯器偵錯**

JetBrains IDE (透過 LSP4IJ 外掛), Neovim (nvim-dap) 等編輯器以 TCP 方式連線到外掛首頁列出的位址與連接埠即可. VS Code 擴充功能另外提供一鍵偵錯與自動連接埠轉送.

**偵錯工具無法附加到指令碼的原因**

只有在 "除錯服務" 開啟之後開始執行的指令碼可以附加, 之前已在執行的指令碼需要重新執行. Node.js 指令碼只能以偵錯模式啟動, AutoJs6 封裝產生的應用程式無法偵錯.

**手機上沒有出現連線詢問時的處理**

詢問以通知彈出, 需要通知權限. 系統沒有彈出通知時 (例如 MIUI 與 HyperOS 預設不彈出新應用程式的浮動通知), 開啟外掛首頁即可回應. 90 秒內未回應視為拒絕.

**偵錯服務開啟時指令碼變慢的原因**

偵錯服務開啟期間新啟動的 JavaScript 指令碼都處於可偵錯狀態, 純運算會變慢, 呼叫自動化 API 的指令碼影響很小. 不偵錯時關閉 "除錯服務", 之後新啟動的指令碼沒有額外負擔.

偵錯設定, 連線方式與資料中斷點的詳細說明請見 AutoJs6 文件 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) 與 [除錯指令碼](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts).
