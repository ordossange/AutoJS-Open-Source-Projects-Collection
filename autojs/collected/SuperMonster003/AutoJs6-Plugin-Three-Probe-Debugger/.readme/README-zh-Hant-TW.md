<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>在 VS Code, JetBrains IDE 等 DAP 用戶端中偵錯指令碼, 支援中斷點, 逐步執行, 呼叫堆疊與變數檢視</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言 (Languages)

******

目前 README.md 支援以下語言:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- 繁體中文 (台灣) [zh-Hant-TW] # 目前
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### 簡介

******

3-Probe Debugger 是 AutoJs6 的遠端偵錯外掛. 它在裝置上執行 Debug Adapter Protocol (DAP) 服務, 讓 VS Code, JetBrains IDE, Neovim 等支援 DAP 的編輯器直接偵錯裝置上的 AutoJs6 指令碼: 設定中斷點, 逐步執行, 檢視呼叫堆疊與變數, 在偵錯主控台中求值. 支援 Rhino JavaScript, TypeScript (依 Source Map 在原始程式碼上設定中斷點) 與 Node.js 指令碼.

DAP 服務在外掛自己的處理程序中執行, 透過 AutoJs6 主程式的偵錯核心控制指令碼執行, 因此任何 DAP 用戶端都能連線, 不綁定特定編輯器. AutoJs6 VSCode 擴充功能 1.3.0 起可以在電腦上按 F5 一鍵偵錯; 其他用戶端透過 ADB 連接埠轉送連線到裝置上的 DAP 連接埠 8347. Node.js 指令碼由編輯器內建的 Node 偵錯工具透過本外掛的 Inspector 中繼 (連接埠 8348) 附加.

> 需要 AutoJs6 6.8.1 (6641) 或更新版本. 偵錯 Node.js 指令碼還需要 Node.js 執行環境外掛 2.2.0 或更新版本; 在 VS Code 中偵錯需要 AutoJs6 VSCode 擴充功能 1.3.0 或更新版本. 完整用法見專案文件 [除錯指令碼](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) 與 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger).

******

### 功能亮點

******

- 中斷點: 行中斷點, `debugger` 陳述式, 條件中斷點, 叫用次數中斷點, 記錄點與例外中斷點 (全部 / 未攔截); 指令碼載入前設定的中斷點會在載入後自動校正到可中斷的行.
- 資料中斷點 (1.1.0 起): 指令碼暫停時在變數檢視中選擇物件的屬性, 陣列元素或變數 (區域, 閉包, 全域), 它被寫入後指令碼停在寫入之後的下一個陳述式, 停下的說明寫明新值與寫入所在的行; 條件中可用 `$newValue` 取得寫入的值, 叫用次數依寫入次數計算, 每個指令碼至多 32 個. 只在寫入時暫停, 只適用於在 Rhino 上執行的指令碼, 偵錯結束後不保留.
- 執行控制: 繼續, 暫停, 不進入函式 / 逐步執行 / 跳離函式與重新啟動工作階段; 一個執行緒停下時, 同一指令碼的其他執行緒預設一起暫停, 也可以只停命中的執行緒.
- 呼叫堆疊與變數: 多執行緒呼叫堆疊 (含 `threads.start` 子執行緒, 計時器與介面回呼), 區域 / 閉包 / 全域範圍的變數樹, Java 物件可以展開, 變數值可以修改.
- 求值: 監看運算式, 暫留求值, 具自動完成的偵錯主控台; 指令碼的主控台輸出會回顯到編輯器.
- 三種開始方式: 從電腦端啟動指令碼並偵錯, 附加到執行中的指令碼, 或讓指令碼啟動後先等待偵錯工具附加 (應用程式內的 "偵錯執行" 入口與指令碼模組 `debugging`).
- TypeScript 與 Node.js: TypeScript 指令碼 (需要 TypeScript Engine 外掛) 依 Source Map 在原始程式碼上設定中斷點與逐步執行; Node.js 指令碼 (需要 Node.js 執行環境外掛 2.2.0 或更新版本) 可以用偵錯模式啟動並在首行等待, 由編輯器內建的 Node 偵錯器附加.
- 子指令碼: `engines.execScript` 啟動的子指令碼預設併入同一工作階段; 支援子工作階段的用戶端 (如 VS Code) 也可以為每個子指令碼開啟獨立工作階段.
- 用戶端: AutoJs6 VSCode 擴充功能一鍵偵錯, 自動查詢連接埠並完成 ADB 轉送; JetBrains IDE 可以用 LSP4IJ 的通用 DAP 設定附加, Neovim (nvim-dap) 等通用用戶端依位址與連接埠附加.
- 手機端: 外掛首頁顯示偵錯服務是否在執行, 連線方式 (位址, 區域網路位址的 QR 碼, adb forward 指令), 開啟的工作階段與暫停的執行緒, 以及待確認的配對要求; 系統限制外掛的背景活動時提供提示與保持執行的說明. 指令碼暫停時顯示帶 "繼續" 按鈕的通知; 設定中可調整連接埠, 監聽範圍, 權杖模式, 已配對的電腦與外觀.
- 連線與配對: 經 ADB 轉送, 區域網路直連或 AutoJs6 的開發連線偵錯. 區域網路電腦首次連線時手機以通知 (螢幕關閉時全螢幕) 詢問 "允許並記住 / 僅限這次 / 拒絕", 允許並記住後憑配對金鑰識別電腦, 換了位址也不再詢問; 無人看管的測試機可以改用權杖模式.

******

### 使用方法

******

1. 從 [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) 下載 APK 並安裝. 所有 ABI 共用一個安裝套件.
2. 將 AutoJs6 升級到內部版本 6641 (6.8.1) 或更新版本, 在外掛中心啟用本外掛 (預設不啟用), 然後在 AutoJs6 的抽屜選單中開啟偵錯服務.
3. 在電腦上用 AutoJs6 VSCode 擴充功能連線裝置後按 F5 偵錯目前的指令碼; 使用其他 DAP 用戶端時, 先執行 `adb forward tcp:8347 tcp:8347`, 再讓用戶端附加到 `127.0.0.1:8347`.

> 外掛支援 Android 7.0 (API 24) 以上的裝置. 唯一的原生程式庫來自 Jetpack Compose, 已依 16 KB 記憶體分頁對齊, 因此所有 ABI 共用一個安裝套件. AutoJs6 封裝產生的應用程式無法偵錯.

******

### 連線偵錯用戶端

******

在 VS Code 中 (AutoJs6 VSCode 擴充功能 1.3.0 或更新版本) 使用偵錯器類型 `autojs6`, 沒有 launch.json 時按 F5 會直接偵錯目前的檔案:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

通用 DAP 用戶端先用 ADB 轉送連接埠, 再附加到本機位址, 例如 Neovim (nvim-dap):

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` 在裝置上以偵錯模式執行指令碼, 常用屬性有 `program`, `stopOnEntry` 與 `localRoot` / `remoteRoot`; `attach` 附加到執行中的指令碼, 用 `targetId` / `targetName` 選擇目標, `waitForTarget` 等待下一個啟動的指令碼.
- `justMyCode` (預設 `true`) 讓逐步執行不進入 AutoJs6 內建模組; `stopAllThreads` (預設 `true`) 決定命中中斷點時是否暫停全部執行緒; `uiThreadPauseTimeoutMs` (預設 `60000`, `0` 為不自動繼續) 限制介面執行緒的暫停時長.
- 通用 DAP 用戶端用 `host` 與 `port` 指定位址, 略過 VSCode 擴充功能的自動引導; DAP 連接埠 8347 預設只監聽裝置的回送位址, 需要先用 ADB 轉送.
- Node.js 指令碼由編輯器內建的 Node 偵錯工具 (VS Code 的 js-debug, WebStorm) 透過 Inspector 中繼連接埠 8348 偵錯; 通用 DAP 用戶端需要自行設定.

******

### 常見問題

******

#### 一定要使用 VS Code 嗎?

不一定. 外掛實作標準的 Debug Adapter Protocol, VS Code, JetBrains IDE (透過 LSP4IJ), Neovim (nvim-dap) 等 DAP 用戶端都能連線; VSCode 擴充功能另外提供一鍵偵錯與自動連接埠轉送.

#### 能偵錯 AutoJs6 封裝產生的應用程式嗎?

不能. 封裝的應用程式不帶偵錯核心的對外入口, 任何情況下都無法附加.

#### 開啟偵錯服務會讓指令碼變慢嗎?

偵錯服務開啟期間, 新啟動的 Rhino 指令碼帶偵錯掛鉤, 純 JavaScript 計算約慢 25% - 57%, 呼叫自動化 API 的指令碼影響很小 (實測見專案文件 [除錯指令碼](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)); 關閉偵錯服務後, 新啟動的指令碼沒有額外負擔.

#### 在介面執行緒上暫停會讓應用程式沒有回應嗎?

允許在介面回呼中暫停, 電腦端與手機通知都會提示主執行緒已暫停; 預設 60 秒後自動繼續, 可以用啟動設定的 `uiThreadPauseTimeoutMs` 調整或關閉.

#### 哪些變數不能設資料中斷點, 資料中斷點何時失效?

getter / setter 屬性 (可改為在其 setter 中設中斷點), 由 Java 實作的內建屬性 (如陣列的 `length`), 常數與唯讀屬性, 以及 Java 物件, 型別化陣列, Map / Set 的項目與 Proxy 不能監看, VS Code 對它們不顯示 "Break on Value Change". 區域變數所在的函式傳回 (函式中有巢狀函式時除外), 屬性被刪除或改成 getter / setter, 陣列縮短或物件被回收後, 資料中斷點失效; VS Code 不會將它變灰, 將指標停留在中斷點檢視中它的那一行上可看到說明. 詳見專案文件 [除錯指令碼](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### 手機上沒有出現配對詢問?

詢問以通知跳出, 螢幕關閉時點亮螢幕並全螢幕顯示. 沒有通知權限 (Android 13 以上要允許外掛傳送通知) 或系統沒有跳出通知 (MIUI / HyperOS 預設關閉新應用程式的浮動通知) 時, 開啟外掛首頁即可回答. 90 秒內未回答視為拒絕, 同一位址連續失敗 3 次會被暫時拒絕.

#### AutoJs6 被系統結束後, 偵錯服務沒有恢復?

沒有鎖定螢幕時, AutoJs6 被結束後重新啟動, 數秒內自動恢復偵錯服務. AutoJs6 在鎖定螢幕狀態或由排程工作等在背景喚起時, 偵錯服務要等下次開啟 AutoJs6 主畫面才恢復. 為減少被系統結束, 可依外掛首頁 "保持執行" 一欄的說明設定電池與自動啟動.

#### 偵錯 Node.js 指令碼時偵錯器連不上中繼?

Node.js 偵錯器經 HTTP 存取中繼連接埠 8348. 電腦設定了 HTTP 代理伺服器 (例如環境變數 `HTTP_PROXY`) 時, 經區域網路的要求可能被代理攔下並傳回 503, 此時把手機位址加入不經代理的清單 (例如 `NO_PROXY`). AutoJs6 VSCode 擴充功能 1.3.0 經本機管道連線中繼, 不受影響.

******

### 權限與安全

******

外掛在設計上盡量縮小權限範圍:

- 受保護的入口: 偵錯服務與啟用入口都受 AutoJs6 外掛權限 (`org.autojs.permission.PLUGIN`) 保護, 其他應用程式無法直接呼叫; 外掛在外掛中心預設不啟用.
- 監聽範圍: DAP 連接埠預設只監聽裝置的迴路位址, 只能經 ADB 轉送存取; 在外掛中手動開啟區域網路監聽後, 新電腦首次連線需要在手機上確認, 選擇 "允許並記住" 後憑配對金鑰識別電腦 (手機上只儲存金鑰的摘要), 已配對的電腦可以隨時撤銷; Node.js 中繼只放行本機與已獲准的電腦.
- 權杖模式: 預設關閉的 "僅驗證權杖" 模式供無人值守的測試機使用; 權杖為 256 位元隨機值, 以常數時間比較, 連續失敗會被限速.
- 記錄: 求值內容, 變數值, 指令碼原始碼, 權杖與配對金鑰不寫進一般記錄.

******

### 架構

******

偵錯由 AutoJs6 主程式與本外掛分工完成:

- 主程式偵錯核心: AutoJs6 6.8.1 起內建的偵錯核心管理中斷點, 執行緒暫停, 呼叫堆疊與變數, 透過受簽章權限保護的 Binder 契約 `debug-adapter-api` 把偵錯代理交給外掛; 主程式編輯器內的偵錯工具與遠端偵錯共用這個核心.
- 外掛: 在獨立處理程序 `:debug_adapter` 的前景服務中監聽 DAP 連接埠, 把 DAP 請求轉換為偵錯代理呼叫, 並負責配對, 權杖驗證與 Node.js Inspector 中繼.
- 連線通道: 除了標準 DAP 連接埠, DAP 訊息也可以封裝在 AutoJs6 的開發連線 (連接埠 6347 / 7347) 中透傳, 因此 VSCode 擴充功能可以不做連接埠轉送直接偵錯.
- 原生程式庫與相依性: 外掛只含 Jetpack Compose 帶來的 `libandroidx.graphics.path.so`; DAP 編解碼程式庫的選型記錄在路線圖附錄 F.

******

### 外掛介面

******

以下資訊面向 AutoJs6 主程式與外掛開發者, 主程式透過這些識別碼發現外掛並完成能力協商:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 開發路線圖

******

功能規劃, 設計決策與完成情況以可勾選清單記錄在 ROADMAP.md 中. 未勾選的項目沒有實作.

- [檢視 ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### 發行歷史

******

#### v1.1.0

_2026/12/05_

- `新增` 資料中斷點 (值改變時暫停), 用於在物件屬性, 陣列元素或變數被寫入後暫停指令碼, 可設定條件與命中次數, 不適用於 Node.js 指令碼 (入口: 編輯器變數檢視的右鍵選單, 如 VS Code 的 "Break on Value Change") (參閱 專案文件 > [除錯指令碼](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `修復` 外觀跟隨 AutoJs6, 而系統的語言或夜間模式與 AutoJs6 不同時, 開啟或返回外掛介面, 以及在設定中變更外觀後, 介面偶爾先按系統的語言與夜間模式顯示一下 (例如閃過一次黑色背景) 再變回來; 在設定中確認變更外觀後, 選擇對話方塊現在先關閉再重新整理介面, 不再在重新整理後的介面上停留約兩秒
- `修復` 在 JetBrains IDE (透過 LSP4IJ 外掛) 等基於 LSP4J 的編輯器中為每個子指令碼單獨開工作階段時, 子指令碼的工作階段可能無法開始, 出現 "uiThreadPauseTimeoutMs must be an integer" 一類的錯誤 (這類編輯器把整數參數回傳為 60000.0 這樣的小數, 現在按整數接受)
- `修復` 在編輯器中逐步執行或繼續之後, 指令碼已經再次暫停, 編輯器 (例如 JetBrains IDE) 卻偶爾仍顯示為執行中, 無法檢視變數或繼續逐步執行
- `修復` 經中繼連接埠偵錯 Node.js 指令碼時, 如果偵錯器在讀取指令碼清單的同一個連線上開始偵錯 (例如用 Java HttpClient 或 OkHttp 等會重複使用連線的網路程式庫編寫的偵錯器), 編輯器不提示偵錯器已附加, 指令碼結束之後工作階段仍要等偵錯器自行中斷連線才結束
- `修復` 外掛外觀與系統深淺色不同時 (例如系統是淺色, 外掛跟隨 AutoJs6 使用深色), 冷啟動的啟動畫面會先按系統的深淺色顯示, 開啟後再跳成外掛的外觀. 現在外掛會把外觀告訴系統, 在 Android 12 以上從安裝後的第二次啟動起, 啟動畫面直接使用外掛的外觀 (Android 11 以下的啟動畫面仍按系統深淺色). AutoJs6 的夜間模式設為跟隨系統時, 系統切換深淺色之後, 啟動畫面也會隨之改變, 不會仍按切換前的深淺色顯示
- `優化` 發行歷史頁改為按版本展開或收起: 收起時顯示日期與各類別的項目數, 展開後每個類別只標示一次, 可一次展開或收起全部, 開啟時展開最新版本; 頁面標題由 "版本記錄" 改為 "發行歷史", 副標題為外掛名稱, 設定頁 "關於" 區段與更新對話方塊中的入口也隨之改名
- `優化` 發行歷史頁中的連結顯示為可點按的連結文字, 點按後在瀏覽器中開啟, 不再顯示連結的原始寫法
- `優化` 編輯器可以指定 Node.js 指令碼等待偵錯器的時間 (啟動參數 waitForFrontendTimeoutMs, 最長 10 分鐘, 不指定時仍為 30 秒), 例如在沒有 JavaScript 偵錯器的 JetBrains IDE 中偵錯時, 有兩分鐘可用來在 Chrome 中附加 (需要支援此參數的 AutoJs6 6.8.1 或更新版本, 否則仍為 30 秒)

#### v1.0.0

_2026/12/05_

- `提示` 需要 AutoJs6 6.8.1 (6641) 或更新版本
- `提示` 外掛在外掛中心預設不啟用: 啟用後在 AutoJs6 主頁抽屜中開啟 "除錯服務", 電腦上的編輯器才能連線; 在 VS Code 中偵錯需要 AutoJs6 VSCode 擴充功能 1.3.0 或更新版本
- `新增` 偵錯配接器 (DAP) 服務, 用於在 VS Code, JetBrains IDE, Neovim 等編輯器中偵錯裝置上的 AutoJs6 指令碼 (參閱 專案文件 > [除錯指令碼](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `新增` 中斷點 (含條件中斷點, 命中次數中斷點, 記錄點與例外中斷點), 逐步執行, 暫停, 呼叫堆疊, 檢視與修改變數, 監看, 停留求值以及帶自動完成的偵錯主控台
- `新增` 三種開始方式: 從電腦啟動指令碼並偵錯, 附加到正在執行的指令碼, 或附加到經 "除錯執行" 或 debugging.waitForAttach 等待偵錯器的指令碼
- `新增` TypeScript 指令碼依來源對應在 .ts 原始碼上設定中斷點與逐步執行 (需要 TypeScript Engine 外掛, 指令碼中使用 debugging 模組需要其 0.7.1 或更新版本)
- `新增` Node.js 指令碼偵錯: 外掛經中繼連接埠 (預設 8348) 把編輯器內建的 Node.js 偵錯器接到以偵錯模式啟動的指令碼, 指令碼在第一行等待偵錯器 (需要 Node.js 執行環境外掛 2.2.0 或更新版本)
- `新增` 子指令碼偵錯: engines.execScript 等啟動的子指令碼預設併入同一偵錯工作階段, 支援子工作階段的編輯器 (如 VS Code) 也可為每個子指令碼單獨開一個工作階段
- `新增` 電腦上的檔案與手機上的指令碼依偵錯設定的 localRoot/remoteRoot 對應, 中斷點, 呼叫堆疊與輸出位置都指向電腦上的檔案; 沒有本機檔案的內建模組可在編輯器中唯讀檢視
- `新增` 三種連線方式: 經 adb forward 連線手機的本機連接埠 (預設 8347), 區域網路直連, 或經 AutoJs6 的開發連線 (VS Code 擴充功能已連線手機時不必另行轉送連接埠, 也不再另行確認)
- `新增` 區域網路連線的配對: 電腦首次連線時手機詢問 "允許並記住", "僅限這次" 或 "拒絕" (90 秒內未回答視為拒絕), 允許並記住後電腦憑配對金鑰連線, 換了位址也不再詢問
- `新增` 配對詢問以通知跳出, 螢幕關閉時點亮螢幕並全螢幕顯示 (手機鎖定時要先解鎖才能允許), 通知沒有出現時也可在外掛首頁回答
- `新增` 把監聽範圍切換到區域網路時檢查通知是否開啟, 未開啟時提供允許通知或開啟通知設定的入口
- `新增` 權杖模式, 用於無人看管的測試機: 手機上不再詢問, 偵錯設定帶上正確的權杖才能偵錯; 同一位址連續失敗 3 次會被暫時拒絕 (30 秒起, 最長 15 分鐘)
- `新增` 監聽預設只在手機的本機位址 (127.0.0.1); Node.js 中繼只放行本機與已獲准的電腦; 外掛記錄檔不記錄權杖, 配對金鑰與求值內容
- `新增` 外掛首頁顯示偵錯服務是否在執行 (沒有執行時說明該怎麼做), 連線方式 (本機位址, 區域網路位址及 QR 碼, adb forward 指令, 各編輯器的說明), 開啟的工作階段與暫停的執行緒
- `新增` "已配對的電腦" 頁面 (可撤銷) 與設定頁面 (連接埠, 監聽範圍, 權杖模式, 外觀), 以及發行歷史與更新檢查; AutoJs6 抽屜中除錯服務的 "設定" 按鈕直接開啟這裡的設定
- `新增` 指令碼暫停時顯示 "指令碼已暫停於 檔案:行" 通知, 帶 "繼續" 按鈕; UI 執行緒暫停時顯示距自動繼續的倒數
- `新增` 系統限制外掛的背景活動時 (如 HyperOS 對新安裝應用程式的預設設定), 首頁提供提示與 "應用程式資訊" 入口, "保持執行" 一欄依 HyperOS, ColorOS 等系統說明電池與自動啟動設定
- `新增` 啟動器圖示可選自適應圖示 (自動/亮色/暗色) 與透明背景圖示 (入口: 設定 > 啟動器圖示)
- `新增` 介面, 外掛中心說明與更新日誌支援 10 種語言
- `新增` 所有 ABI 共用一個安裝檔, 支援 16 KB 記憶體分頁的裝置
- `相依性` 附加 Jetpack Compose BOM 版本 2026.09.00 (外掛畫面)
- `相依性` 附加 Activity Compose 版本 1.13.0
- `相依性` 附加 AndroidX Core KTX 版本 1.18.0
- `相依性` 附加 Kotlin Serialization JSON 版本 1.11.0 (DAP 訊息編解碼)
- `相依性` 附加 Navigation Compose 版本 2.10.2 (外掛畫面之間的導覽)
- `相依性` 附加 MaterialKolor Material Color Utilities 版本 4.1.1 (主題色)
- `相依性` 附加 ZXing Core 版本 3.5.4 (區域網路位址的 QR 碼)

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-TW.md)

******

### 建置

******

本節面向希望從原始碼建置外掛的開發者.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 授權

******

專案程式碼採用 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE). 第三方元件與資料的授權見第三方聲明.

- [第三方聲明 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### 相關連結

******

- AutoJs6 專案: https://github.com/SuperMonster003/AutoJs6
- AutoJs6 VSCode 擴充功能: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
