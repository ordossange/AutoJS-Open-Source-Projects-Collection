******

### 發行歷史

******

# v6.8.42

###### 2026/12/05

* `優化` 外掛程式圖示重新設計為透明背景的單色圖案, 在淺色與深色主題下均清晰可辨
* `優化` 離線文件同步到 AutoJs6 6.8.1 (最後一個版本): 綜述頁首增加停止維護說明; 新增從 6.7 升級到 6.8, 伴生包, 項目配置 (project.json), 調試, 調試腳本, PDF 文件, 表格, 鬧鐘, 相機, 影片與音頻等章節, 其餘頁面隨之更新
* `優化` 指向 autojs6.com 的連結改為 GitHub 上的地址 (該域名將於 2027 年 3 月到期)

# v6.8.41

###### 2026/11/04

* `優化` 離線文件補充 async/await 頁面及導覽入口, 並同步相關 API 說明

# v6.8.40

###### 2026/11/02

* `新增` API 文件: Node.js/Bun/Worker 的 ai.agent 任務控制與事件, 登記指令碼上下文和結果回傳, 以及打包應用程式的獨立授權
* `修復` 離線文件校驗器不再將 Java/Kotlin Runtime 插件的入口介面名稱 `AutoJsJvmEntry` 誤判為舊版裸產品名稱
* `優化` 3-Block Compose 設計器參考文檔: 1.9.0 起新增 "互動預覽的新能力" 一節 (對話框, 返回鍵, 暫停與恢復, 狀態欄與導航欄顏色, 主線程佔用上限), "TSX 的 UI 工程" 一節 (在 .tsx 腳本中編輯 JSX 佈局, 事件樁的寫法, 在互動預覽中運行 TSX) 與 "<compose> 容器的聯動編輯" 一節 (在畫布上直接編輯經 compose.attach 掛上的 Compose 界面, 一步新建容器); "預覽差異" 表按 AutoJs6 是否包含預覽契約 v4 分為兩欄

# v6.8.39

###### 2026/10/22

* `新增` Node.js, Bun 與 Worker 的 AI 文字生成, 串流結果, 模型目錄及持續工作階段, 支援取消與 3-Stone AI 對打包應用程式的個別授權

# v6.8.38

###### 2026/10/21

* `新增` Node.js, Bun 與 Worker 的 Flow within/scope 範圍繼承, 羅盤導航和結果投影, 以及 press/swipe/gesture/gestures 手勢重載

# v6.8.37

###### 2026/10/21

* `新增` 記憶體 (Memory), 説明腳本讀取 AutoJs6 進程記憶體診斷數據的 memory 模組: 記憶體快照, 強制回收, 已結束未回收的腳本運行時, hprof 堆轉儲 (正式版本需開啟 "允許腳本匯出 hprof") 與 LeakCanary 監視 (Documentation)
* `優化` WebSocket 補全 exitOnClose 的説明: 腳本結束時只處理該腳本自己的連接, 調用過 exitOnClose 的連接優雅關閉, 其餘連接立即斷開 (Documentation)

# v6.8.36

###### 2026/10/21

* `新增` Node.js, Bun 及 Worker 的 Flow 進階點擊, 捲動, 輸入, 清單擷取與真實事件等待, 支援監聽就緒, 快照驗證和取消 (Documentation)

# v6.8.35

###### 2026/10/21

* `新增` Node.js, Bun 及 Worker 的 flow 非同步鏈與條件/穩定性等待, 支援分支取消, 單步驟重試及宿主介面快照

# v6.8.34

###### 2026/10/21

* `優化` 文件同步: 郵件帳戶連線, 郵件操作, 附件與郵箱監聽, 支援取消及 Worker 結束清理

# v6.8.33

###### 2026/10/21

* `優化` 文件 - Node.js/Bun/Worker: EPUB 書籍讀取, 資源匯出, 搜尋及帶事件的閱讀器會話

# v6.8.32

###### 2026/10/20

* `新增` Node.js/Bun/Worker 的 speech 語音識別與模型管理介面, 支援 WAV/PCM, 聽寫與喚醒工作階段, 模型安裝/匯入, 語音合成及取消清理

# v6.8.31

###### 2026/10/20

* `新增` Node.js/Bun/Worker 的文字轉語音介面, 支援引擎與音色查詢, 朗讀, 靜音任務, 音訊檔案合成和任務事件

# v6.8.30

###### 2026/10/20

* `優化` 語音 (Speech) 模組參考: 3-Macaw Speech 插件提供的 speech 物件, 包括麥克風聽寫, 檔案與 PCM 識別, 語音活動偵測, 喚醒詞, 語音合成與模型管理, 模型目錄與許可, 背景收音與喚醒會話的臨時接管, 錯誤代碼與上限, 數碼助理, 系統語音輸入, 系統語音識別服務與 VOICE_COMMAND 入口契約, 以及 SpeechSession, SpeechWakeSession, SpeechRecognitionResult 與 SpeechModelInfo 類型
* `優化` TTS 參考: 3-Macaw Speech 引擎的語音名稱, 語言可用性與 speech.speak 的語音選擇規則; 插件參考: 提供腳本模組的插件清單

# v6.8.29

###### 2026/10/20

* `新增` Node.js/Bun/Worker 的 Java 回調代理, 子類別產生和 JAR/DEX 載入, 支援 Promise 回傳值, 父類別呼叫及執行結束清理

# v6.8.28

###### 2026/10/20

* `新增` Node.js/Bun/Worker 的 Java/Android 物件互操作, 支援公開建構函式和成員, 陣列, 精確 long 值, 明確多載及應用程式 Context 控制代碼

# v6.8.27

###### 2026/10/19

* `新增` AutoJs6 腳本的串流 Shell API, 包括 shell.spawn 與 shizuku.spawn 返回的 ShellProcess, 兼容 Auto.js Pro 的管道 Shell 及 $shell.setDefaultOptions

# v6.8.26

###### 2026/10/19

* `新增` Node.js/Bun 的 Android 物件輔助介面及 Worker 封裝, 支援 Paint, ColorStateList, 主題色和 FileProvider URI
* `新增` Node.js/Bun 的持久日曆與 IntentTask API, 支援每日, 每週, 每月, 每年, 單次, 倒數計時和廣播任務

# v6.8.25

###### 2026/10/19

* `新增` Bun 與 Node.js Worker 的裝置控制及對話框 API, 支援亮度, 音量和獨立視窗清理

# v6.8.24

###### 2026/10/19

* `新增` Bun 與 Node.js Worker 的宿主事件及通知 API, 支援獨立訂閱與通知清理

# v6.8.23

###### 2026/10/19

* `新增` Bun, Node.js 及 Worker 的宿主 Shell API, 支援串流輸入輸出, Shizuku 授權與進程清理

# v6.8.22

###### 2026/10/19

* `修復` shell/shizuku 進程介面的類型宣告與補全遺漏, 包含事件參數及管道 Shell 建構器

# v6.8.21

###### 2026/10/19

* `新增` Bun 與 Node.js Worker 的感應器取樣及訂閱 API, 支援取消和監聽器自動釋放

# v6.8.20

###### 2026/10/19

* `新增` Node.js Worker 與 Bun 的 database/sqlite API, 支援參數化查詢, 交易和資料庫持久化

# v6.8.19

###### 2026/10/19

* `新增` Bun 檔案與持久化儲存 API, 支援獨立授權的宿主檔案讀寫及 Node.js 儲存互通

# v6.8.18

###### 2026/10/19

* `新增` Bun 無障礙, 應用程式操作與剪貼簿 API 對齊 Node.js 對應介面, 支援獨立授權和打包應用程式

# v6.8.17

###### 2026/10/18

* `新增` Node.js/Bun 的 WebView 螢幕共享適配, 前景服務背景錄音及原生背景攝影機錄影, 包括 Node Worker 封裝

# v6.8.16

###### 2026/10/18

* `新增` WebView getUserMedia/MediaRecorder 串流音訊與影片, 支援等待網頁 Promise, 明確申請 Android 媒體權限及 Worker 生命週期管理

# v6.8.15

###### 2026/10/18

* `新增` Node.js/Bun: WebView 影片拍攝與前台 AAC/M4A 錄音, 支援媒體參數, 可設定選擇等待時限及臨時檔案清理

# v6.8.14

###### 2026/10/18

* `新增` Node.js/Bun: WebView 完整照片拍攝, 儲存和目錄選擇, 文件位元組讀取, blob/data 分塊下載及所選位置輸出

# v6.8.13

###### 2026/10/18

* `新增` Node.js/Bun: WebView HTTP(S) 下載, 系統檔案選擇及非同步 WebViewClient/WebChromeClient 回調, 支援原生導覽和資源規則

# v6.8.12

###### 2026/10/18

* `新增` Node.js/Bun: WebView 頁面載入與 JavaScript 回傳值, Drawer 側欄, Toolbar 導覽與選單, ViewPager 頁面及非同步原生事件

# v6.8.11

###### 2026/10/18

* `新增` Node.js/Bun 支援常用 XML 表單與佈局組件及原生 View 非同步屬性代理, 包含順序賦值, 錯誤恢復與 Worker 呼叫

# v6.8.10

###### 2026/10/18

* `新增` Node.js/Bun 支援執行所屬 View 控制代碼, 非同步 AndroidView 工廠與 XML Compose 容器掛載, 同步支援 Worker 清理及打包應用

# v6.8.9

###### 2026/10/18

* `新增` Node.js/Bun UI 與 Compose 支援原生佈局, 資料組件, 響應式狀態及視窗事件, 提供獨立授權與視窗自動清理

# v6.8.8

###### 2026/10/17

* `新增` Node.js/Bun images 支援進階濾鏡, 色彩空間轉換, 多點找色, 圓形偵測, 相似度指標及 URL 載入
* `新增` Node.js/Bun images 支援 SIFT/ORB 特徵擷取與比對, 返回場景座標和 ObjectFrame 幾何資訊, 並管理執行內的 Mat/特徵控制代碼
* `新增` Node.js/Bun images 支援 PNG 量化和壓縮, 提供品質/記憶體度量, 二進位結果及檔案描述元輸出

# v6.8.7

###### 2026/10/17

* `新增` Node.js 主執行緒與 Worker 支援 H.264 MP4 錄屏, 麥克風/播放/混合 AAC 音訊, 錄製期間並行截圖及 Worker 未儲存錄屏清理 (API / TypeScript / Ace)

# v6.8.6

###### 2026/10/17

* `修復` README 中的文件來源提交與實際封裝來源記錄不一致的問題
* `優化` Bun screenRecorder 支援 H.264 MP4 螢幕錄製, 可選麥克風/應用程式播放/混合 AAC 音軌及錄製期間擷取畫面, 包含獨立音訊授權和取消清理 (API documentation)
* `優化` Bun screenRecorder 支援無聲 H.264 MP4 螢幕錄製檔案, 獨立授權, 固定輸出尺寸, 明確完成及取消清理 (API documentation)
* `優化` Node.js Worker 支援 pinyin, pinyin4j, 控制台視窗和座標換算, 共用父執行狀態並保留原生輸出串流 (API documentation)
* `優化` 運行時 API 文件, 包含 Bun 螢幕擷取授權及 Node.js Worker 的 OpenCC/圖像模組
* `優化` Node.js 和 Bun 的 OpenCC 與圖像 API 文件, 包含非同步句柄, 像素格式, 權限和傳輸上限
* `優化` Rhino speech API 參考: 識別, 喚醒與聽寫會話, 語音活動檢測, 合成及 speech.models 模型管理
* `優化` Node.js 和 Bun 執行階段 API 指南, 涵蓋非同步拼音, 控制台, 座標換算與編輯器聲明邊界
* `優化` Installer 來源/套件名稱前綴配置, 明確指定的選項優先與三個可空重設欄位, sourceDeleteRequested 及批次共用來源保留, 需要宿主 5312+ 及插件對應能力
* `優化` 選擇器 minDepth/maxDepth/minIndexInParent/maxIndexInParent 的方法說明與離線搜尋索引
* `優化` 3-Block Compose 完整 API 參考: 節點與狀態, Modifier, 主題, 會話與懸浮窗, 組件屬性和事件, 執行緒規則, 無障礙與打包應用
* `優化` 3-Block Compose TSX: TSX 支援 `<compose.Column>`, `<compose:Text>`, 節點工廠參照, Fragment, 插槽及響應式回呼; 同一棵樹不能混用 Compose 與舊 XML 節點
* `優化` Terminal 模組參考: 3-Shell Terminal 插件的同步與異步會話, 輸出事件, npm 腳本, 權限與生命週期, 以及 TerminalSession, TerminalOpenOptions 與 TerminalError 類型
* `優化` colors 模組參考: OKLab/OKLCH 轉換, 對比度調整, 和諧色, 色階, 衍生配色, 夜間對應色, 色覺缺陷模擬, 圖像主要顏色提取, oklab 顏色檢測算法及 colors.theme 主題色控制
* `優化` 外掛程式中心圖示採用統一工作台調整後的尺寸, 位置, 明暗圖稿與圓形底色, 保留可重建原稿和參數
* `優化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項
* `優化` 3-Block Compose: XML `<compose>` 容器與 compose.attach 可在 UI 頁面或舊懸浮窗內嵌入獨立 Compose 工作階段; compose.AndroidView 可承載現有 Android View 或同步工廠傳回的 View
* `優化` 3-Block Compose 參考文件補充獨立對話框和底部面板, 包含取消規則, 懸浮視窗權限與工作階段生命週期
* `優化` 3-Block Compose V2 元件參考, 包含受控狀態, 事件, 焦點與捲動命令, 使用條件和相容性
* `優化` 裝置模組參考文件: device.getAndroidId 支援 useSystemId 布林參數, 在 Android 8.0+ 上透過 Shizuku/Root 取得執行應用所屬 Android 使用者的系統值, 權限或讀取失敗時拋出異常, 舊系統忽略此參數
* `優化` AutoJs4 執行時參考文件: AutoJs4 Runtime 插件的用途, 安裝與獨立權限, 檔案管理器 "使用 AutoJs4 執行" 對 .js / .auto 檔案及項目資料夾的入口, 日誌回傳與任務停止, 執行限制及差異反饋方式
* `優化` AutoJs4 執行時參考文件: 補充 "使用 AutoJs4 執行並對照" 的對照模式, 說明兩次執行流程, 起止行與前綴的剔除規則, 結果頁的摘要與差異標記, issue 模板複製以及 120 秒逾時
* `優化` AutoJs4 執行時參考文件: 補充 "com.stardust 兼容類" 小節, 說明 com.stardust 前綴的類名如何映射到 AutoJs6 的實現 (完整映射, 部分映射與不再提供三類), 改名映射對 importClass 全局名的影響, 以及 Class.forName 不受映射影響
* `優化` 3-Block Compose 設計器參考文檔: 插件內置可視化設計器的入口與工程檔案, 編輯頁的畫布 / 大綱 / 屬性 / 狀態 / 組件面板, 橫豎屏版面與草稿, 可識別的腳本子集與往返規則, 與 AutoJs6 編輯器的雙向交接, 匯入來源的寫回與重新匯入, 預覽狀態與互動預覽及其與實際運行的差異, TSX 工程 (經 TypeScript Engine 解析, 缺少時唯讀打開), 互動預覽中在沙盒運行 JavaScript 工程的腳本與控制台 (Android 8.0 或更高版本), UI (XML) 工程 (1.6.0 起: 原樣編輯 ui 模式腳本的 XML 佈局, 畫布由 AutoJs6 的預覽服務繪製, 事件樁與綁定值面板), 以及當前限制; 1.7.0 起 UI (XML) 工程的互動預覽由 AutoJs6 真實運行整份腳本 (Android 13 起), 新增 "在預覽中運行 UI 腳本" 小節說明條件, 停止規則, 控制台與和真實運行的差異; 1.8.0 起新增 "預覽差異" 一節 (在預覽中與在 AutoJs6 中運行行為不同的寫法) 與 "XML 文件與文件夾工程" 一節 (以字面量路徑引用的 XML 佈局檔案, 存為 / 新建 XML 文件, 文件夾工程與 project.json, zip 匯入匯出, 交給 AutoJs6 運行與匯入, 外部文檔的文件夾授權, 預覽中的工程檔案, Android 原生 XML 的編輯與檢查)
* `優化` Android XML 屬性參考: UI 原生 Android XML 佈局中每個 View 類可設定與不能設定的 android: / app: 屬性, 取值格式, 枚舉與標誌名, 起始 API 與設定方式, 以及各父佈局接受的佈局參數; 用戶界面參考補充工程資源 (res/ 目錄, 限定符目錄與 vector 矢量圖)
* `優化` [API 參考](https://supermonster003.github.io/AutoJs6-Documentation/#/documentation) 補齊 Files 與 RootAutomator 成員, 色彩結果容器, WebView 上下文和可選參數多載, 校正位元組附加與滑動參數, 同步座標縮放說明, 說明 setScaleBases 失敗時不修改或佔用基數, 以及基數 setter 的整數轉換規則
* `優化` 相簿 (Gallery) 模組參考: 3-Maple Image 插件提供的 gallery 物件, 包括選圖, 檢視器會話, 編輯與無介面轉換, 檔案由 AutoJs6 讀寫的邊界, 相片存取權限與錯誤代碼, 以及 GalleryViewSession 類型
* `優化` files.batchRename 參考: Batch Rename 插件提供的批量重新命名, 包括方案預覽與逐項排除, 執行, 復原與歷史批次, 選項與替換變數, 衝突策略, 結果物件及錯誤代碼
* `優化` plugins.tools 參考: AutoJs6 插件自我描述的工具, 包括列出工具與提供者, 同步與異步調用, 圖片 / 文件參數與輸出文件, 結果物件及錯誤

# v6.8.5

###### 2026/10/02

* `優化` AI Agent 文件 1.2.0: 本機或外部 MCP 伺服器的所選工具, 按伺服器設定風險等級, mcp 工具組預設關閉
* `優化` 同步 3-Stove Agent 按需連線文件: 外掛中心統一啟用, 官方首次安裝自動啟用並尊重停用, 同步呼叫首次連線的工作執行緒要求, 非同步查詢, status 唯讀與任務不重播
* `優化` installer / $installer 指令碼介面, 同步與非同步安裝, 工作階段事件, 來源檢查, 解除安裝與授權方式, 包含預設互動和取消語義
* `優化` installer P8: Dhizuku 授權, notification 安裝, preferred/persistent 預設模式及插件能力限制
* `優化` 明確安裝器持久預設界限: Dhizuku API 26-33, Root/system 身分與 user 0, 自動授權篩選, 本機配置回執和未確認寫入
* `優化` Installer 進階安裝選項, 擁有權與 DexOpt 觀察結果, optimizing 階段, V3 能力協商及本機簽章/黑名單界限

# v6.8.4

###### 2026/09/26

* `優化` 同步 AI Agent 1.1.0 開發版本的 script_dynamic 工具組, 每份原始碼單獨確認, 私有原始碼記錄及透過系統檔案選擇器儲存登記指令碼的流程

# v6.8.3

###### 2026/09/25

* `優化` 說明 Agent 1.0.0 的 Android 與宿主要求, 3-Stone AI 模型目錄及文字/OCR 觀察範圍, 文件內容維持 6.8.0 並使用獨立外掛發行版本
* `優化` 同步 Agent 全域工具組, 審慎模式, 預設預算與協議上限, 以及預設和單次任務的收緊規則
* `優化` 同步 Agent 偏好記憶, 逐項確認, 作用域查詢, JSON 匯入/匯出及自動注入與記憶工具的區別
* `優化` 同步 Agent 命名預設, 預設值選擇, 模型選擇, 固定上下文合併及工具, 預算, 確認, 腳本目錄和記憶作用域的收緊規則
* `優化` 同步 ai.agent 任務 API, AgentRun 生命週期, 詢問與確認, 預算, 登記指令碼結果, 三個範例及離線搜尋索引
* `優化` 同步電子書 (EPUB) 參考文檔與離線搜索索引, 覆蓋 Readium EPUB Reader 插件的 epub 全局對象, EpubBook 的元數據, 目錄, 閱讀順序, 正文提取, 封面與資源導出及全文搜索, EpubReaderSession 的事件, 控制方法與閱讀偏好, EpubLocator 位置對象及 EpubError 錯誤代碼
* `優化` 同步電子書 (EPUB) 參考文檔與離線搜索索引, 補充 Readium EPUB Reader 插件 1.1.0 的高亮與筆記 (EPUB 契約版本 2): EpubBook#annotations 與便捷層 epub.annotations, EpubReaderSession 的 highlight 事件及 EpubLocator 的攜帶位置

# v6.8.0

###### 2026/09/19

* `修復` 離線文件校驗器不再將公開 Node 橋接方法名稱 `callAutoJs` 誤判為舊版裸產品名稱
* `修復` AGP 9.1 構建時的 SDK XML v4 解析警告及 JVM 單元測試組裝任務誤觸發 APK 原生程式庫對齊檢查的問題 (共用構建外掛 1.8.3)
* `優化` 同步座標點擊 API, maxAttempts 預設 0 的無限嘗試語義, Flow 異常任務堆疊與主控台輸出及離線搜尋索引
* `優化` 同步 Flow 可選步驟, 有界循環, 鏈式候選查找與點擊, 集合穩定快照及預設值說明, 並更新離線搜尋索引
* `優化` 同步執行時本地網絡權限文件及離線搜尋索引, 說明 Android 17 / targetSdk 37 條件, 非同步授權, 重試及原生 Socket / MQTT 和插件權限邊界
* `優化` 同步 `device.pageSize` 參考文件與離線搜尋索引, 說明頁大小的位元組單位, 唯讀屬性及執行環境與原生程式庫相容性的區別
* `優化` 同步 OCR 參考文件與離線搜尋索引, 補充引擎自動選擇, 即時模式讀取, tap 重設, 單次呼叫選項及無可用插件時的行為
* `優化` 同步 MediaInfo 參考文檔與離線搜尋索引, 補充兼容 `read` 與版本化 `snapshot` 的邊界, 插件快照 v1/v2 schema 協商, 輕量 `capabilities` 以及動態 v2 track 和引擎資訊
* `優化` 同步 Pinyin 參考文件與離線搜尋索引, 補充僅當前調用生效的 `customDictionary` 自訂讀音覆蓋, 已完成的 `compare`/`compact`, 以及透過帶明確 `pinyin` capability 的 `autojs6:bridge.callAutoJs` 進行 Node.js 存取
* `優化` 同步 Image Quantization v4 參考文件與離線搜尋索引, 新增可配置的像素及工作記憶體預算, 類型化資源上限診斷, 已計入預算的峰值記憶體指標, 以及明確請求或腳本結束時的取消機制
* `優化` 使插件 versionName 與目標 AutoJs6 文件版本保持一致, 並在文件同步成功時將兩個項目各自的 build/versionCode 自動增加 1
* `優化` 更新內置 AutoJs6 6.8.0 文檔及離線搜尋索引, 補充 YOLO 物件偵測 Preview API 的精確提供方設定, 模型設定檔, 結果類型及穩定錯誤碼
* `優化` 完善內置 AI 參考文件, 涵蓋插件模型探索, 官方與精確元件選擇器, 多角色訊息歷史, 生成參數, 精確用量和串流負載, 以及完整路由範例
* `優化` 擴充內置 AI 參考文件及離線搜尋索引, 補充持久 `ai.session` Conversation API, 固定會話參數, 每輪只傳新提示詞的生命週期規則, 能力探索及明確資源釋放語義
* `優化` 擴充內置 AI 參考文件及離線搜尋索引, 補充 `structuredJson`/`responseSchema` 原生 JSON Schema 約束輸出, 持久會話固定 schema, JSON 文字回傳及失敗語義
* `優化` 擴充內置 AI 參考文件及離線搜尋索引, 補充明確 CPU/GPU/NPU backend profile, `ai.catalog` 裝置可用性及穩定不可用原因, 持久會話固定 backend, GPU 兼容性限制及禁止回退契約
* `優化` 以統一 `ai.catalog` 目標目錄直接取代全部未發佈嘅 AI 列表同設定探測 API, 補齊精確 `target` 路由, 完整回應同會話元數據, 穩定禁止回退錯誤, 並同步在線/離線資產
* `優化` 擴充內置 runtime 參考文件同離線搜尋索引, 加入用於驗證 mapping/seeds/usage/retrace metadata 匯出嘅 6 個 `loadJarWithR8` 多載及協議 1.1 `retraceR8Stack` API, 並說明來源綁定同失敗即終止嘅禁止回退語義
* `優化` 統一 README 版式與 Gradle 平台版本管理方式
* `優化` MediaInfo 參考文件與離線搜尋同步 streamNumber, countGet, infoKind 和原始檔案路徑語義
* `優化` 建置階段阻止意外引入原生相依套件, 並輸出 JSON 校驗報告
* `優化` 同步郵件 (Mail) 參考文檔與離線搜索索引, 覆蓋 Angus Mail 插件的 mail 全局對象, MailClient 的收發, 搜索, 附件, 標記, 文件夾與監聽方法, MailMessage, MailAccountOptions 與服務商預設, MailSearchQuery 及 MailError 錯誤代碼

# v6.8.2

###### 2026/09/15

* `優化` 將 compileSdk 與 targetSdk 提升到 37 (Android 17), 插件行為不受新目標版本影響

# v6.8.1

###### 2026/09/14

* `優化` 同步封裝應用程式儲存空間引導文件, 包括 requiresSharedStorage, 拒絕授權, 設定返回及桌面入口恢復
* `優化` 同步 Media 文檔與搜尋索引, 說明 Media3 音樂服務, 指令碼播放擁有權, 工作執行緒準備, 通知控制與打包應用程式權限
* `優化` 同步 Pangu 參考文件與搜尋索引, 涵蓋內置 pangu.js 10.1.0, 全域物件, 文字間距處理與間距檢查
* `優化` 同步 HTTP 的 isInsecure / insecure 請求範圍, 共用用戶端設定及憑證信任, CT, ECH 和本地網絡權限說明
* `優化` 同步 Media, Device, TTS 和 Settings 的 Android 17 後台音頻運行條件, 靜默抑制, 可見介面恢復操作與 TTS 引擎進程邊界
* `優化` 校驗發行簽署設定, 預期 APK 集合與可重現文件

# v1.0.1

###### 2026/07/25

* `優化` 將固定內容指紋基線改為根據目前文件資產自動產生內容中繼資料和清單, 使資產可直接更新
* `優化` 改為從 AutoJs6 官方 Markdown 來源產生並同步離線文件, 使線上和離線內容保持一致
* `優化` 將內置文件統一為 AutoJs6 API 參考風格, 規範目前產品名稱, JavaScript 變數宣告, 本地類型連結, 待完善章節提示和 ASCII 標點符號
* `優化` 完善離線文件瀏覽體驗, 支援按標題和全文內容搜尋並直接跳轉至相符章節

# v1.0.0

###### 2026/07/23

* `新增` 發佈獨立的 AutoJs6 6.6.4 離線文件內容插件, 支援契約版本 1 探索機制並提供單一 universal APK
* `新增` 封裝 161 個文件檔案, 本地化插件中繼資料及完整的 Apache-2.0, GPL-3.0, MIT 和 OFL-1.1 授權說明
* `優化` 加入 JVM 和 APK 門禁, 驗證規範內容指紋, 契約中繼資料, 已知失效連結基線, 單一 universal 成品, 無 `lib/*.so` 載荷和授權資產
* `優化` 記錄逐位元組文件載荷對應的 AutoJs6 來源提交和來源路徑
