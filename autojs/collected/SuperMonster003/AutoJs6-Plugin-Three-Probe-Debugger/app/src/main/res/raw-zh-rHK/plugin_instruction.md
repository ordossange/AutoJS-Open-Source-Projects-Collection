3-Probe Debugger 用於在電腦上調試手機中的 AutoJs6 腳本. VS Code, JetBrains IDE, Neovim 等支援 DAP (Debug Adapter Protocol) 的編輯器連接本插件後, 可以設定斷點, 單步執行, 查看調用堆疊與變量. 支援 JavaScript 腳本, 安裝相應插件後亦可調試 TypeScript 與 Node.js 腳本.

### 開始使用

1. 在 AutoJs6 的 "插件中心" 啓用 3-Probe Debugger.
2. 在 AutoJs6 主頁的抽屜中開啓 "調試服務". AutoJs6 經開發連線連接電腦時, 預設亦會自動開啓.
3. 使用 VS Code 時, 用 AutoJs6 VSCode 擴充功能連接手機, 在腳本中按 F5 開始調試.
4. 使用其他編輯器時, 開啓本插件, 按首頁 "連接電腦" 一欄的說明連接其中列出的地址與端口.

### 主要功能

- **斷點**: 行斷點, 條件斷點, 日誌點與異常斷點等, 亦支援 `debugger` 語句; 腳本暫停時還可以對變量或對象屬性設定數據斷點, 在值被寫入時停下.
- **單步與變量**: 單步跳過, 單步進入與單步跳出; 查看各線程的調用堆疊與變量, 修改變量值, 在調試控制台中求值.
- **開始方式**: 由電腦啓動腳本, 附加到正在運行的腳本, 或在 AutoJs6 的編輯器與文件管理器中選擇 "調試運行", 讓腳本先等待調試器附加.
- **TypeScript 與 Node.js**: TypeScript 腳本按 `.ts` 源碼設定斷點與單步; Node.js 腳本以調試模式啓動, 在 VS Code 中由其內置的 JavaScript 調試器接手.
- **連接方式**: 經數據線 (`adb forward`), AutoJs6 的開發連線或同一區域網絡連接; 經區域網絡連接時, 先在 "設定" 中把 "監聽範圍" 改為 "區域網絡 (所有網絡介面)".
- **電腦配對**: 區域網絡中的電腦首次連接時, 手機會詢問是否允許; 選擇 "允許並記住" 的電腦在 "已配對的電腦" 中管理, 可以隨時撤銷.
- **插件首頁**: 顯示調試服務的狀態, 連接地址與二維碼, 以及進行中的調試會話; 腳本暫停時, 通知中附有 "繼續" 按鈕.
- **腳本配合**: 腳本可以用 `debugging` 模組判斷自身是否正被調試, 或等待調試器附加, 見 AutoJs6 文檔的 [debugging](https://supermonster003.github.io/AutoJs6-Documentation/#/debugging) 一章.

### 運行要求

- Android 7.0 或更高版本, AutoJs6 6.8.1 或更高版本.
- 在 VS Code 中調試需要 AutoJs6 VSCode 擴充功能 1.3.0 或更高版本.
- 調試 TypeScript 腳本需要 TypeScript Engine 插件 (建議 0.7.0 或更高版本: 0.6.x 在插件啟動後的第一次編譯可能報 `Compiler process supervisor registration is not ready`, 再運行一次腳本即可); 調試 Node.js 腳本需要 Node.js Runtime 插件 2.2.0 或更高版本.
- 通知權限用於顯示電腦的連接請求與腳本暫停通知.
- 建議按插件首頁 "保持運行" 一欄的說明設定電池與自動啓動, 以免系統在背景停止調試服務.

### 常見問題

**使用 VS Code 以外的編輯器調試**

JetBrains IDE (經 LSP4IJ 插件), Neovim (nvim-dap) 等編輯器以 TCP 方式連接插件首頁列出的地址與端口即可. VS Code 擴充功能另外提供一鍵調試與自動端口轉發.

**調試器無法附加到腳本的原因**

只有在 "調試服務" 開啓之後開始運行的腳本可以附加, 之前已在運行的腳本需要重新運行. Node.js 腳本只能以調試模式啓動, AutoJs6 打包生成的應用程式不能調試.

**手機上沒有出現連接詢問時的處理**

詢問以通知彈出, 需要通知權限. 系統沒有彈出通知時 (例如 MIUI 與 HyperOS 預設不彈出新應用程式的浮動通知), 開啓插件首頁即可回答. 90 秒內不回答視為拒絕.

**調試服務開啓時腳本變慢的原因**

調試服務開啓期間新啓動的 JavaScript 腳本都處於可調試狀態, 純計算會變慢, 調用自動化 API 的腳本影響很小. 不調試時關閉 "調試服務", 之後新啓動的腳本沒有額外開銷.

調試配置, 連接方式與數據斷點的詳細說明見 AutoJs6 文檔 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) 與 [調試腳本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts).
