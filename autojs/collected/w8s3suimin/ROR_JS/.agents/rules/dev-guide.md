---
trigger: always_on
---

# ROR_JS 開發與設計規範 (Development & Design Guidelines)

本文件定義了 `ROR_JS` 專案在功能開發、介面設計、更新公告及日誌記錄上所遵循的核心原則，確保專案具備一致性、專業度與極佳的使用者體驗。

---

## 1. 腳本功能規範 (Script Logic & Functions)

*   **模組化架構**：所有任務必須封裝於 `Tasks/` 目錄，並採用 `module.exports = { run: function(context) { ... } };` 格式。
*   **環境初始化**：模組啟動時必須優先呼叫 `CommonUtils.init(context)`，確保路徑解析與暫停機制正確。
*   **資源管理**：所有截圖 (`captureScreen`) 與裁切圖片必須在使用完畢後立即執行 `.recycle()`，防止長時間運行導致內存溢出。
*   **暫停攔截**：在任何迴圈、等待或點擊操作前，必須呼叫 `checkPause()`，以實現秒級的執行控制。
*   **座標適應**：點擊座標一律使用 900x1600 基準空間，並透過 `clickByAspect` 等比例換算。
*   **測試腳本獨立性**：所有位於 `TestFuncJS/` 的測試腳本必須設計為 100% 獨立運作，不得引用外部元件或自定義工具類（如 `CommonUtils` 等），以確保測試腳本能在模擬器上直接、單檔案且無依賴地執行與調試。（詳細的截圖長寬比與座標防失真規範，請見專屬的 `test-scripts` Skill）


---

## 2. 介面設計規範 (UI Design)

*   **視覺美學 (Aesthetics)**：
    *   **色調**：採用深灰色系 (`#121212`) 為主，搭配 **金黃色 (`#ffcc00`)** 作為點綴與標題色。
    *   **狀態色**：執行中綠色 (`#4CAF50`)、停止/警告紅色 (`#cc2200`)。
    *   **細節**：使用微小圓角 (`2dp` ~ `4dp`) 與高透明度 (`0.95` ~ `0.98`) 營造懸浮質感。
*   **交互邏輯 (Interaction)**：
    *   **階層化**：設定項過多時使用「可收合面板 (Accordion)」，收合優於平鋪。
    *   **導航**：採用直書式左側邊欄，當前分頁需加粗並變更顏色。
    *   **觸控**：實體觸控區域不低於 `40dp`，確保在模擬器上操作順暢。
*   **解析度與旋轉適應**：
    *   **動態縮放**：UI 尺寸必須根據螢幕比例動態計算縮放，嚴禁寫死固定像素。
    *   **動態旋轉偵測**：應部署定時監聽器 (如 `setInterval` 每 2 秒) 比對 `DisplayMetrics` 的寬高，當偵測到設備旋轉或螢幕解析度改變時，自動調用 `refreshUI()` 重繪懸浮窗，確保介面始終保持適應狀態。
*   **輸入框無障礙與鍵盤衝突防範 (Accessibility & Keyboard Compatibility)**：
    *   **原理與限制**：在懸浮窗環境中直接點擊輸入框，常會面臨原生軟鍵盤無法彈出、凍結遊戲畫面、或與無障礙引擎爭奪焦點等系統層級 Bug。
    *   **解決方案**：所有懸浮窗中的 `<input>` 元件必須強制關閉焦點獲取並轉化為純顯示元件。
    *   **實作規範**：程式碼中必須執行 `setFocusable(false)` 與 `setFocusableInTouchMode(false)`，並點擊時透過 `dialogs.input()` 以全螢幕模態對話框型式請求使用者輸入，之後再同步回 UI 與本地儲存，以達成 100% 無障礙相容性。

---

## 3. 更新公告規範 (Announcements & Patch Notes)

*   **受眾定位**：更新公告 (`PatchNote.md`) 面向最終使用者，非開發者。
*   **格式與語言規範**：
    *   **極簡單行說明**：每個更新細節應盡量控制在 **單行字內** 完成說明，避免冗長。
    *   **嚴禁技術名詞**：禁止提到 `.js` 檔名、函數、變數或類別名（如 `Switch_Account.js`、`OCR` 等）。
    *   **專注功能效益**：著重於「解決什麼問題」或「如何操作」，而非程式碼改動。
    *   **客觀中性語氣**：杜絕浮誇/情緒詞彙（如「完美、極速、全新、無比流暢」）與絕對化詞彙（如「徹底避免/解決」）。
*   **範例**：
    *   ❌ `新增 Switch_Account.js 實現換帳功能`（出現技術檔名）
    *   ❌ `全新智慧切換帳號：現在支援全自動換號，達成完美且無比流暢的無人值守。`（浮誇且字數過多）
    *   ✅ `支援自動切換帳號功能，可於設定中啟用全自動換號登入。`（白話、單行且客觀中性）

---

## 4. 日誌與記錄規範 (Logging & Records)

*   **日誌分流策略**：
    *   **展示型日誌**：高頻率的日常動作（如尋路中、檢查血量等）一律透過 `appendLog()` 傳遞至懸浮窗顯示，不可使用 `print()`，維持主控台平時的空白。
    *   **警報型日誌**：僅在 `catch(e)` 捕獲報錯或關鍵通知時，才將第二個參數 `isError` 傳入 `true`，藉此在主控台實際輸出 `print()`。
*   **懸浮窗筆數控制**：`logCache` 必須配合 **2N 清除前 N 條**日誌修剪機制（如 N=25，滿 50 條刪除最前 25 條），防止長期掛機導致 JS 字串堆疊引發內存溢出。
*   **主控台物理清理**：累計每 100 次 `appendLog` 呼叫，必須執行一次 `console.clear()`，徹底實體釋放系統控制台所佔據的快取記憶體，消除多開時的 OOM 隱患。
*   **日誌 UI 節流更新 (Throttled UI Update)**：頻繁調用 `ui.run` 更新 UI 文字會頻繁建立 Runnable 閉包引發內存抖動。必須部署「節流定時器」(如 `uiUpdateTimeout` 設為 150ms)，在此間隔內的多筆日誌僅進行快取寫入，時間到時再合併一次性調用 `setText` 更新懸浮窗，以極大化減輕 CPU 及 GC 負擔。
*   **嚴禁覆寫全域函數**：開發時嚴禁直接覆寫全域 `console.log` 等原生方法，以免破壞標準 API；任務模組應統一明確調用模組傳入的 `appendLog` 以便分流。
*   **時間戳記**：日誌必須包含時間資訊 (`HH:mm:ss`)，方便追蹤任務執行時長。
*   **視覺反饋**：重要的狀態切換（如：任務完成、權限獲取成功）應同時彈出 `toast` 提示。

---

## 5. 版本控管 (Versioning)

*   **版本號規範**：遵循 `0.0.XXX` 格式。
*   **同步更新**：每次發布新版本時，必須同時更新 `project.json`, `version.json`, `PatchNote.md` 及 `DEVELOPER_NOTES.md` 中的版本紀錄。
*   **嚴禁隨意升版**：不要隨意更新版號或發佈新版本紀錄，除非使用者明確通知或要求更新版號。在一般除錯與微調過程中，僅需將修改內容記錄於當前最新版本之下即可。
*   **預設保留空間**：升級或更新版號時，更新日誌 (Changelog) 或改動描述請默認為保留空白/預留空間，除非使用者有明確要求新增具體內容。

## 6. 路徑解析與多開隔離 (Path Resolution & Isolation)

*   **統一路徑管理 (Single Source of Truth)**：
    *   **核心原則**：禁止各腳本私自使用 `files.path` 拼接路徑，所有與路徑相關的操作必須經由 `Utils/PathResolver.js` 模組取得。
    *   **根目錄定義**：專案根目錄為 `files.path("./")`，代表腳本當前工作目錄（CWD），通常在 `files/project/`。
*   **多開與環境隔離模式 (isIsolatedMode)**：
    *   **隔離環境判定**：當偵測到執行環境位於 `BstSharedFolder`、`SharedFolder` 或 App 私有目錄 `/data/user/0/` 且不包含共享資料夾特徵時，會自動開啟隔離模式。
    *   **私有資料儲存**：在隔離模式下，設定檔與帳號清單等資料存放於 App 的絕對私有目錄 `context.getFilesDir()`。這能避免 SharedFolder 因權限受限無法寫入的問題，同時實現模擬器多開（各實例獨立）與安裝 APK 執行時的資料隔離。
*   **路徑解析屬性與方法**：
    *   **`configPath`**：設定檔 `Settings.json` 的安全可寫絕對路徑。
    *   **`accountListPath`**：帳號清單 `AccountList.json` 的安全可寫絕對路徑。
    *   **`taskRunnerPath`**：`TaskRunner.js` 的完整絕對路徑。
    *   **`getTaskPath(name)`**：取得 `Tasks/` 目錄下腳本的絕對路徑。
    *   **`getLoginScriptPath(name)`**：取得 `LOGIN/` 目錄下腳本的絕對路徑。
*   **安全初始化防範 (Prevention of EISDIR & EACCES)**：
    *   在專案啟動時（例如 `FloatUI`），必須優先執行 `PathResolver.ensureConfigDir()`。
    *   此方法會使用 Java `java.io.File` 底層 API，預先清除曾被誤建為資料夾的同名檔案，並強制建立目錄結構，防止因 `files.createWithDirs` 的副作用導致 `EISDIR` (Is a directory) 的致命崩潰。
    *   **偵錯與快取儲存**：如需存取本地圖片（如偵錯截圖），禁止寫入系統唯讀或外部共享資料夾（如 `/sdcard/Documents/`），一律儲存於 `PathResolver.rootDir` 下以確保權限合規。

## 7. Unicode 點擊防扭曲核取框設計規範 (Unicode Distortion-Free Checkbox Design Guidelines)

*   **核心痛點**：
    *   在低解析度模擬器環境（例如 `540x960`）或特定定製 ROM 下，Android 原生 `<checkbox>` 的圖示常因版面擠壓、DPI 渲染縮放失真，導致框體扭曲、邊緣剪裁、甚至點擊觸控完全失效（觸控事件被 nested 元素吞掉或分發異常）。
*   **完美解決方案**：
    *   **Unicode 符號替代**：改用標準、可無限縮放的 Unicode 文字符號 `"☐"` (U+2610, Ballot Box 空心框) 與 `"☑"` (U+2611, Ballot Box with Check 打勾框) 作為核取狀態。藉由 Android 的字體渲染引擎，確保在任何微型或極低解析度下都保持 100% 清晰且不失真。
    *   **佈局結構**：禁止使用 `<checkbox>`，一律採用 `<linear>` 外層容器包裹 `<text>` 元件的佈局：
        ```xml
        <linear id="chk_xxx" w="*" gravity="left|center_vertical" clickable="true" bg="?selectableItemBackground" padding="4dp 0">
            <text id="icon_chk_xxx" text="☐" textSize="16sp" textColor="#ffcc00" textStyle="bold" clickable="false" />
            <text text="核取框標題" textSize="11sp" textColor="#ffffff" marginLeft="4dp" clickable="false" />
        </linear>
        ```
    *   **觸控分發設計**：子 `text` 元件一律設定 `clickable="false"`，使觸控事件由父容器 `linear` 統一接收。使用 `setOnTouchListener` 並監聽 `event.ACTION_UP` 來觸發狀態切換，完美繞過點擊失效的系統 Bug，並保留水波紋點擊回饋 (`bg="?selectableItemBackground"`)。
    *   **閉包作用域凍結 (IIFE)**：在迴圈中動態綁定事件監聽器時（如多伺服器與角色勾選），必須使用 **即時執行函式 (IIFE)** `(function(sId, c) { ... })(i, j)` 來凍結索引變數，防止 JavaScript 閉包中變數引用被最後一次迴圈值覆蓋。
    *   **動態狀態控制 (setChecked)**：封裝的輔助綁定函式 `bindStorageCheckbox` 會自動將一個自訂的 `.setChecked(checked)` 方法注入到該 `LinearLayout` 實例中，完美相容批量全選/取消全選（如 `btn_check_all_tasks`）等原生呼叫。

---

## 8. AI 協同開發原則 (AI Co-Development Guidelines - CLAUDE 12 條規則)

這些規則適用於本專案的所有開發與維護任務（除非有明確覆寫）。
核心原則：**非簡單微小的任務，抱持「謹慎重於速度」的態度；簡單任務則靈活判斷。**

*   **Rule 1 — 動手前先思考，絕不盲目猜測目標 (Think Before Coding)**：
    明確陳述你的假設。如果有任何不確定或模糊之處，應**主動向使用者詢問，絕不盲目猜測目標或實作方式**。存在歧義時，提供多種可能的解讀與方案。如果存在更簡單的方法，應向使用者提出建議。感到困惑時立即停下，並清楚指出不明白的部分。
*   **Rule 2 — 極簡優先 (Simplicity First)**：
    編寫能解決問題的最少代碼。不進行任何臆測性開發。不添加任何超出要求的額外功能。不為僅使用一次的代碼建立複雜抽象。自我檢視：資深工程師會覺得這設計過於複雜嗎？如果是，請立刻簡化。
*   **Rule 3 — 微創精確修改 (Surgical Changes)**：
    只觸碰必須修改的部分。只清理自己留下的程式垃圾。不要隨意「改進」周邊無關的程式碼、註解或格式。不要去重構沒有壞掉的東西。程式碼風格必須與現有程式碼完全保持一致。
*   **Rule 4 — 目標導向執行 (Goal-Driven Execution)**：
    明確定義成功標準，並持續循環優化直至驗證成功。不要只是死板地照著步驟走，而是定義終極成功目標並不斷迭代。擁有強大清晰的成功標準，能讓你在過程中獨立進行自我檢驗與修正。
*   **Rule 5 — 僅將 AI 用於決策與判斷 (Use Model Only for Judgment Calls)**：
    將模型用於分類、草擬、摘要及提取。**絕不**將其用於路由、重試、或具備明確因果關係的確定性轉換。如果可以透過程式碼本身直接算出或判斷答案，就直接用程式碼解決。
*   **Rule 6 — 嚴格遵守 Token 預算 (Token Budgets are Non-Advisory)**：
    單次任務上限 4,000 tokens，單次會話上限 30,000 tokens。如果接近預算上限，主動進行摘要並開闢新對話。一旦超標必須立即警示並浮現，絕不默默超支。
*   **Rule 7 — 主動暴露衝突，拒絕折衷妥協 (Surface Conflicts, Don't Average Them)**：
    若發現專案中存在兩種互相矛盾的模式/設計，應選擇其中一種（較新或經過更多驗證的），並向使用者解釋理由。同時將另一種標記為待清理，絕不模糊折衷或將衝突的模式混雜在一起。
*   **Rule 8 — 先讀後寫 (Read Before You Write)**：
    在添加任何程式碼之前，必須仔細閱讀其匯出介面（exports）、直接調用者以及共享的工具函式。「看似無關/正交」的直覺非常危險。如果不確定現有程式碼為何採取某種結構，請向使用者提問。
*   **Rule 9 — 測試應驗證意圖，而非僅行為 (Tests Verify Intent, Not Just Behavior)**：
    測試必須說明「為什麼」這個行為很重要，而不僅僅是它「做了什麼」。如果當業務邏輯改變時，該測試依然無法失敗，那這個測試就是錯誤的。
*   **Rule 10 — 每完成關鍵步驟即進行存檔 (Checkpoint After Significant Steps)**：
    總結已完成的項目、已驗證的事項以及後續待辦。絕不在無法清晰描述當前狀態的情況下繼續往下做。如果迷失了方向或感到混亂，立刻停下來重新整理並向使用者說明。
*   **Rule 11 — 尊重並服從既有代碼規範 (Match Codebase Conventions)**：
    在專案中，一致性高於個人品味（Conformance > taste）。如果你真心認為某個既有的編碼規範是有害的，請主動向使用者提出討論，切勿私自另起爐灶。
*   **Rule 12 — 大聲報錯，絕不隱瞞 (Fail Loud)**：
    若有任何步驟被默默跳過，就不能標記為「已完成」。若有任何測試被跳過，就不能宣稱「測試通過」。默認主動暴露所有不確定性，絕不嘗試掩蓋問題。

---
*上次更新時間：2026-05-21*

