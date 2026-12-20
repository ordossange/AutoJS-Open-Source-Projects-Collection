<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>在 VS Code, JetBrains IDE 等 DAP 客戶端中調試腳本, 支援斷點, 單步執行, 調用堆疊與變量檢視</p>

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
- 繁體中文 (香港) [zh-Hant-HK] # 目前
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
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

3-Probe Debugger 是 AutoJs6 的遠端調試插件. 它在裝置上運行 Debug Adapter Protocol (DAP) 服務, 讓 VS Code, JetBrains IDE, Neovim 等支援 DAP 的編輯器直接調試裝置上的 AutoJs6 腳本: 設定斷點, 單步執行, 檢視調用堆疊與變量, 在調試控制台中求值. 支援 Rhino JavaScript, TypeScript (按 Source Map 在原始源碼上斷點) 與 Node.js 腳本.

DAP 服務運行在插件自己的進程中, 經 AutoJs6 宿主的調試核心控制腳本執行, 因此任何 DAP 客戶端都能連接, 不綁定某一個編輯器. AutoJs6 VSCode 擴充功能 1.3.0 起可以在電腦上按 F5 一鍵調試; 其他客戶端經 ADB 端口轉發連接裝置上的 DAP 端口 8347. Node.js 腳本由編輯器自帶的 Node 調試器經本插件的 Inspector 中繼 (端口 8348) 附加.

> 需要 AutoJs6 6.8.1 (6641) 或更高版本. 調試 Node.js 腳本還需要 Node.js 運行時插件 2.2.0 或更高版本; 在 VS Code 中調試需要 AutoJs6 VSCode 擴展 1.3.0 或更高版本. 完整用法見項目文檔 [調試腳本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) 與 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger).

******

### 功能亮點

******

- 斷點: 行斷點, `debugger` 語句, 條件斷點, 命中次數斷點, 日誌點與例外斷點 (全部 / 未捕獲); 腳本載入前設定的斷點會在載入後自動校正到可斷的行.
- 數據斷點 (1.1.0 起): 腳本暫停時在變量視圖中選擇對象的屬性, 數組元素或變量 (局部, 閉包, 全局), 它被寫入後腳本停在寫入之後的一句, 停下的說明寫明新值與寫入所在的行; 條件中可用 `$newValue` 取寫入的值, 命中次數按寫入次數計算, 每個腳本至多 32 個. 只在寫入時暫停, 只適用於在 Rhino 上運行的腳本, 調試結束後不保留.
- 執行控制: 繼續, 暫停, 單步跳過 / 進入 / 跳出與重新啟動會話; 一個線程停下時, 同一腳本的其他線程預設一起暫停, 亦可只停命中的線程.
- 調用堆疊與變量: 多線程調用堆疊 (含 `threads.start` 子線程, 計時器與介面回調), 局部 / 閉包 / 全域作用域的變量樹, Java 物件可以展開, 變量值可以修改.
- 求值: 監看表達式, 懸停求值, 帶自動完成的調試控制台; 腳本的控制台輸出會回顯到編輯器.
- 三種開始方式: 從電腦端啟動腳本並調試, 附加到正在運行的腳本, 或讓腳本啟動後先等待調試器附加 (應用程式內的 "調試運行" 入口與腳本模組 `debugging`).
- TypeScript 與 Node.js: TypeScript 腳本 (需要 TypeScript Engine 插件) 按 Source Map 在原始源碼上斷點與單步; Node.js 腳本 (需要 Node.js 運行時插件 2.2.0 或更高版本) 可以以調試模式啓動並在首行等待, 由編輯器自帶的 Node 調試器附加.
- 子腳本: `engines.execScript` 啟動的子腳本預設併入同一會話; 支援子會話的客戶端 (如 VS Code) 亦可以為每個子腳本開獨立會話.
- 客戶端: AutoJs6 VSCode 擴充功能一鍵調試, 自動查詢端口並完成 ADB 轉發; JetBrains IDE 可以用 LSP4IJ 的通用 DAP 配置附加, Neovim (nvim-dap) 等通用客戶端按地址與端口附加.
- 手機端: 插件首頁顯示調試服務是否在運行, 連接方式 (地址, 區域網絡地址的二維碼, adb forward 命令), 開啓的會話與暫停的線程, 以及待確認的配對請求; 系統限制插件的背景活動時給出提示與保持運行的説明. 腳本暫停時顯示帶 "繼續" 按鈕的通知; 設定中可調整端口, 監聽範圍, 令牌模式, 已配對的電腦與外觀.
- 連接與配對: 經 ADB 轉發, 區域網絡直連或 AutoJs6 的開發連接調試. 區域網絡電腦首次連接時手機以通知 (熄屏時全屏) 詢問 "允許並記住 / 僅限今次 / 拒絕", 允許並記住後憑配對密鑰識別電腦, 換了地址也不再詢問; 無人看管的測試機可以改用令牌模式.

******

### 使用方法

******

1. 從 [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) 下載 APK 並安裝. 所有 ABI 共用一個安裝套件.
2. 把 AutoJs6 升級到內部版本 6641 (6.8.1) 或更高, 在插件中心啟用本插件 (預設不啟用), 然後在 AutoJs6 的抽屜選單中開啟調試服務.
3. 在電腦上用 AutoJs6 VSCode 擴充功能連接裝置後按 F5 調試目前腳本; 使用其他 DAP 客戶端時, 先執行 `adb forward tcp:8347 tcp:8347`, 再讓客戶端附加到 `127.0.0.1:8347`.

> 插件支援 Android 7.0 (API 24) 或以上的裝置. 唯一的原生程式庫來自 Jetpack Compose, 已按 16 KB 記憶體分頁對齊, 因此所有 ABI 共用一個安裝套件. AutoJs6 打包生成的應用程式不能被調試.

******

### 連接調試客戶端

******

在 VS Code 中 (AutoJs6 VSCode 擴展 1.3.0 或更高版本) 使用調試器類型 `autojs6`, 沒有 launch.json 時按 F5 會直接調試當前文件:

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

通用 DAP 客戶端先用 ADB 轉發端口, 再附加到本機地址, 例如 Neovim (nvim-dap):

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` 在裝置上以調試模式運行腳本, 常用屬性有 `program`, `stopOnEntry` 與 `localRoot` / `remoteRoot`; `attach` 附加到正在運行的腳本, 用 `targetId` / `targetName` 選擇目標, `waitForTarget` 等待下一個啟動的腳本.
- `justMyCode` (預設 `true`) 讓單步不進入 AutoJs6 內置模組; `stopAllThreads` (預設 `true`) 決定命中斷點時是否暫停全部線程; `uiThreadPauseTimeoutMs` (預設 `60000`, `0` 為不自動繼續) 限制介面線程的暫停時長.
- 通用 DAP 客戶端用 `host` 與 `port` 指定地址, 跳過 VSCode 擴充功能的自動引導; DAP 端口 8347 預設只監聽裝置的回環地址, 需要先用 ADB 轉發.
- Node.js 腳本由編輯器自帶的 Node 調試器 (VS Code 的 js-debug, WebStorm) 經 Inspector 中繼端口 8348 調試; 通用 DAP 客戶端需要自行配置.

******

### 常見問題

******

#### 必須使用 VS Code 嗎?

不必. 插件實現標準的 Debug Adapter Protocol, VS Code, JetBrains IDE (經 LSP4IJ), Neovim (nvim-dap) 等 DAP 客戶端都能連接; VSCode 擴充功能額外提供一鍵調試與自動端口轉發.

#### 能調試 AutoJs6 打包生成的應用程式嗎?

不能. 打包應用程式不帶調試核心的對外入口, 任何情況下都不能附加.

#### 開啟調試服務會令腳本變慢嗎?

調試服務開啓期間, 新啓動的 Rhino 腳本帶調試鈎子, 純 JavaScript 計算約慢 25% - 57%, 調用自動化 API 的腳本影響很小 (實測見項目文檔 [調試腳本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)); 關閉調試服務後, 新啓動的腳本沒有額外開銷.

#### 在介面線程上暫停會令應用程式無回應嗎?

允許在介面回調中暫停, 電腦端與手機通知都會提示主線程已暫停; 預設 60 秒後自動繼續, 可以用啟動配置的 `uiThreadPauseTimeoutMs` 調整或關閉.

#### 哪些變量不能設數據斷點, 數據斷點何時失效?

getter / setter 屬性 (可改為在其 setter 中設斷點), 由 Java 實現的內置屬性 (如數組的 `length`), 常量與只讀屬性, 以及 Java 對象, 類型化數組, Map / Set 的條目與 Proxy 不能監視, VS Code 對它們不顯示 "Break on Value Change". 局部變量所在的函數返回 (函數中有嵌套函數時除外), 屬性被刪除或改成 getter / setter, 數組縮短或對象被回收後, 數據斷點失效; VS Code 不把它變灰, 懸停在斷點視圖中它的一行上可見說明. 詳見項目文檔 [調試腳本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### 手機上沒有出現配對詢問?

詢問以通知彈出, 熄屏時亮屏並全屏顯示. 沒有通知權限 (Android 13 及以上要允許插件發送通知) 或系統沒有彈出通知 (MIUI / HyperOS 預設關閉新應用程式的懸浮通知) 時, 開啓插件首頁即可回答. 90 秒內未回答視為拒絕, 同一地址連續失敗 3 次會被暫時拒絕.

#### AutoJs6 被系統結束後, 調試服務沒有恢復?

沒有鎖屏時, AutoJs6 被結束後重新啓動, 數秒內自動恢復調試服務. AutoJs6 在鎖屏狀態或由定時任務等在背景拉起時, 調試服務要等下次開啓 AutoJs6 主介面才恢復. 為減少被系統結束, 可按插件首頁 "保持運行" 一欄的説明設定電池與自動啓動.

#### 調試 Node.js 腳本時調試器連不上中繼?

Node.js 調試器經 HTTP 訪問中繼端口 8348. 電腦設定了 HTTP 代理 (例如環境變量 `HTTP_PROXY`) 時, 經區域網絡的請求可能被代理攔下並返回 503, 此時把手機地址加入不經代理的列表 (例如 `NO_PROXY`). AutoJs6 VSCode 擴展 1.3.0 經本機管道連接中繼, 不受影響.

******

### 權限與安全

******

插件在設計上盡量收窄權限範圍:

- 受保護的入口: 調試服務與啟動入口都受 AutoJs6 插件權限 (`org.autojs.permission.PLUGIN`) 保護, 其他應用程式無法直接調用; 插件在插件中心預設不啟用.
- 監聽範圍: DAP 端口預設只監聽設備的回環地址, 只能經 ADB 轉發訪問; 在插件中手動開啓區域網絡監聽後, 新電腦首次連接需要在手機上確認, 選擇 "允許並記住" 後憑配對密鑰識別電腦 (手機上只保存密鑰的摘要), 已配對的電腦可以隨時撤銷; Node.js 中繼只放行本機與已獲准的電腦.
- 令牌模式: 預設關閉的 "僅校驗令牌" 模式供無人值守的測試機使用; 令牌為 256 位元隨機值, 按常數時間比較, 連續失敗會被限速.
- 日誌: 求值內容, 變量值, 腳本源碼, 令牌與配對密鑰不寫進普通日誌.

******

### 架構

******

調試由 AutoJs6 宿主與本插件分工完成:

- 宿主調試核心: AutoJs6 6.8.1 起內置的調試核心管理斷點, 線程暫停, 調用堆疊與變量, 經受簽名權限保護的 Binder 契約 `debug-adapter-api` 把調試代理交給插件; 宿主編輯器內的調試器與遠端調試共用這個核心.
- 插件: 在獨立進程 `:debug_adapter` 的前台服務中監聽 DAP 端口, 把 DAP 請求轉換為調試代理調用, 並負責配對, 令牌校驗與 Node.js Inspector 中繼.
- 連接通道: 除標準 DAP 端口外, DAP 訊息亦可以封裝在 AutoJs6 的開發連接 (端口 6347 / 7347) 中透傳, VSCode 擴充功能因此可以不做端口轉發直接調試.
- 原生程式庫與依賴: 插件只含 Jetpack Compose 帶來的 `libandroidx.graphics.path.so`; DAP 編解碼庫的選型記錄在路線圖附錄 F.

******

### 插件接口

******

以下資訊面向 AutoJs6 宿主與插件開發者, 宿主透過這些標識發現插件並完成能力協商:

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

功能規劃, 設計決策與完成情況以可勾選清單記錄在 ROADMAP.md 中. 未勾選的條目沒有實施.

- [查看 ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### 發行歷史

******

#### v1.1.0

_2026/12/05_

- `新增` 數據斷點 (值改變時暫停), 用於在對象屬性, 數組元素或變量被寫入後暫停腳本, 可設條件與命中次數, 不適用於 Node.js 腳本 (入口: 編輯器變量視圖的右鍵選單, 如 VS Code 的 "Break on Value Change") (參閲 項目文檔 > [調試腳本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `修復` 外觀跟隨 AutoJs6, 而系統的語言或夜間模式與 AutoJs6 不同時, 開啟或返回插件介面, 以及在設定中更改外觀後, 介面偶爾先按系統的語言與夜間模式顯示一下 (例如閃過一次黑色背景) 再變回來; 在設定中確認更改外觀後, 選擇對話框現在先關閉再刷新介面, 不再在刷新後的介面上停留約兩秒
- `修復` 在 JetBrains IDE (經 LSP4IJ 插件) 等基於 LSP4J 的編輯器中為每個子腳本單獨開會話時, 子腳本的會話可能無法開始, 報 "uiThreadPauseTimeoutMs must be an integer" 一類的錯誤 (這類編輯器把整數參數回傳為 60000.0 這樣的小數, 現在按整數接受)
- `修復` 在編輯器中單步或繼續之後, 腳本已經再次停下, 編輯器 (例如 JetBrains IDE) 卻偶爾仍顯示為運行中, 無法查看變量或繼續單步
- `修復` 經中繼端口調試 Node.js 腳本時, 如果調試器在讀取腳本列表的同一個連接上開始調試 (例如用 Java HttpClient 或 OkHttp 等會重用連接的網絡庫編寫的調試器), 編輯器不提示調試器已附加, 腳本結束之後會話仍要等調試器自己斷開才結束
- `修復` 插件外觀與系統深淺色不同時 (例如系統是淺色, 插件跟隨 AutoJs6 使用深色), 冷啟動的啟動畫面會先按系統的深淺色顯示, 開啟後再跳成插件的外觀. 現在插件會把外觀告訴系統, 在 Android 12 或以上由安裝後第二次啟動起, 啟動畫面直接使用插件的外觀 (Android 11 或以下的啟動畫面仍按系統深淺色). AutoJs6 的夜間模式設為跟隨系統時, 系統切換深淺色之後, 啟動畫面亦會隨之改變, 不會仍按切換前的深淺色顯示
- `優化` 發行歷史頁改為按版本展開或收起: 收起時顯示日期與各類別的項目數, 展開後每個類別只標示一次, 可一次展開或收起全部, 打開時展開最新版本; 頁面標題由 "版本記錄" 改為 "發行歷史", 副標題為插件名稱, 設定頁 "關於" 部分與更新對話框中的入口也隨之改名
- `優化` 發行歷史頁中的連結顯示為可點按的連結文字, 點按後在瀏覽器中打開, 不再顯示連結的原始寫法
- `優化` 編輯器可以指定 Node.js 腳本等待調試器的時長 (啟動參數 waitForFrontendTimeoutMs, 最長 10 分鐘, 不指定時仍為 30 秒), 例如在沒有 JavaScript 調試器的 JetBrains IDE 中調試時, 有兩分鐘可用來在 Chrome 中附加 (需要支援此參數的 AutoJs6 6.8.1 或更高版本, 否則仍為 30 秒)

#### v1.0.0

_2026/12/05_

- `提示` 需要 AutoJs6 6.8.1 (6641) 或更高版本
- `提示` 插件在插件中心預設不啓用: 啓用後在 AutoJs6 主頁抽屜中開啓 "調試服務", 電腦上的編輯器才能連接; 在 VS Code 中調試需要 AutoJs6 VSCode 擴展 1.3.0 或更高版本
- `新增` 調試適配器 (DAP) 服務, 用於在 VS Code, JetBrains IDE, Neovim 等編輯器中調試設備上的 AutoJs6 腳本 (參閲 項目文檔 > [調試腳本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `新增` 斷點 (含條件斷點, 命中次數斷點, 日誌點與異常斷點), 單步, 暫停, 調用棧, 查看與修改變量, 監視, 懸停求值以及帶自動補全的調試控制台
- `新增` 三種開始方式: 從電腦啓動腳本並調試, 附加到正在運行的腳本, 或附加到經 "調試運行" 或 debugging.waitForAttach 等待調試器的腳本
- `新增` TypeScript 腳本按源映射在 .ts 源碼上設置斷點與單步 (需要 TypeScript Engine 插件, 腳本中使用 debugging 模塊需要其 0.7.1 或更高版本)
- `新增` Node.js 腳本調試: 插件經中繼端口 (預設 8348) 把編輯器自帶的 Node.js 調試器接到以調試模式啓動的腳本, 腳本在第一行等待調試器 (需要 Node.js 運行時插件 2.2.0 或更高版本)
- `新增` 子腳本調試: engines.execScript 等啓動的子腳本預設併入同一調試會話, 支援子會話的編輯器 (如 VS Code) 亦可為每個子腳本單獨開一個會話
- `新增` 電腦上的文件與手機上的腳本按調試配置的 localRoot/remoteRoot 對應, 斷點, 調用棧與輸出位置都指向電腦上的文件; 沒有本地文件的內置模塊可在編輯器中唯讀查看
- `新增` 三種連接方式: 經 adb forward 連接手機的本機端口 (預設 8347), 區域網絡直連, 或經 AutoJs6 的開發連接 (VS Code 擴展已連接手機時不必另行轉發端口, 也不再另行確認)
- `新增` 區域網絡連接的配對: 電腦首次連接時手機詢問 "允許並記住", "僅限今次" 或 "拒絕" (90 秒內未回答視為拒絕), 允許並記住後電腦憑配對密鑰連接, 換了地址也不再詢問
- `新增` 配對詢問以通知彈出, 熄屏時亮屏並全屏顯示 (手機鎖定時要先解鎖才能允許), 通知沒有出現時亦可在插件首頁回答
- `新增` 把監聽範圍切換到區域網絡時檢查通知是否開啓, 未開啓時給出允許通知或開啓通知設定的入口
- `新增` 令牌模式, 用於無人看管的測試機: 手機上不再詢問, 調試配置帶上正確的令牌才能調試; 同一地址連續失敗 3 次會被暫時拒絕 (30 秒起, 最長 15 分鐘)
- `新增` 監聽預設只在手機的本機地址 (127.0.0.1); Node.js 中繼只放行本機與已獲准的電腦; 插件日誌不記錄令牌, 配對密鑰與求值內容
- `新增` 插件首頁顯示調試服務是否在運行 (沒有運行時説明該怎麼做), 連接方式 (本機地址, 區域網絡地址及二維碼, adb forward 命令, 各編輯器的説明), 開啓的會話與暫停的線程
- `新增` "已配對的電腦" 頁面 (可撤銷) 與設定頁面 (端口, 監聽範圍, 令牌模式, 外觀), 以及發行歷史與更新檢查; AutoJs6 抽屜中調試服務的 "設定" 按鈕直接開啓這裏的設定
- `新增` 腳本暫停時顯示 "腳本已暫停於 文件:行" 通知, 帶 "繼續" 按鈕; UI 線程暫停時顯示距自動繼續的倒數
- `新增` 系統限制插件的背景活動時 (如 HyperOS 對新安裝應用程式的預設設定), 首頁給出提示與 "應用程式資料" 入口, "保持運行" 一欄按 HyperOS, ColorOS 等系統説明電池與自動啓動設定
- `新增` 啓動器圖標可選自適應圖示 (自動/亮色/暗色) 與透明背景圖示 (入口: 設定 > 啓動器圖標)
- `新增` 介面, 插件中心説明與更新日誌支援 10 種語言
- `新增` 所有 ABI 共用一個安裝包, 支援 16 KB 記憶體頁的設備
- `依賴` 附加 Jetpack Compose BOM 版本 2026.09.00 (插件畫面)
- `依賴` 附加 Activity Compose 版本 1.13.0
- `依賴` 附加 AndroidX Core KTX 版本 1.18.0
- `依賴` 附加 Kotlin Serialization JSON 版本 1.11.0 (DAP 訊息編解碼)
- `依賴` 附加 Navigation Compose 版本 2.10.2 (插件畫面之間的導覽)
- `依賴` 附加 MaterialKolor Material Color Utilities 版本 4.1.1 (主題色)
- `依賴` 附加 ZXing Core 版本 3.5.4 (區域網絡地址的二維碼)

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-HK.md)

******

### 構建

******

本節面向希望從源碼構建插件的開發者.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 許可

******

項目代碼使用 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE). 第三方元件與數據的授權見第三方聲明.

- [第三方聲明 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### 相關連結

******

- AutoJs6 項目: https://github.com/SuperMonster003/AutoJs6
- AutoJs6 VSCode 擴充功能: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
