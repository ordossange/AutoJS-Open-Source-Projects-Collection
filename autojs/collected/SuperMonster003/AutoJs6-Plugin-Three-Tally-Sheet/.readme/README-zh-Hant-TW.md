<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>讀取, 寫入, 轉換與編輯 XLSX / XLS / CSV / ODS 試算表檔案, 支援圖表, 範本填入與試算表轉圖片, 內建檢視器與檔案管理員入口</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言 (Languages)

******

目前 README.md 支援以下語言:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- 繁體中文 (台灣) [zh-Hant-TW] # 目前
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### 簡介

******

3-Tally Sheet 是 AutoJs6 的試算表外掛, 也是不安裝 AutoJs6 也能單獨使用的試算表工具. 它讀寫 XLSX / XLSM, XLS, CSV / TSV 與 ODS 檔案, 包含樣式, 公式, 合併儲存格, 條件式格式設定, 資料驗證, 圖片, 圖表與加密活頁簿, 還能在這些格式之間轉換, 合併, 分割與移除重複, 以範本填入資料產生報表, 或將試算表繪製成圖片; 內建的檢視器與編輯器可以直接開啟裝置上的試算表檔案.

試算表在外掛內以 Apache POI 5.5.1 處理, ODS 檔案由 SODS 1.10.1 讀寫, AutoJs6 主程式因此保持精簡. AutoJs6 指令碼透過全域模組 `xlsx` 讀寫試算表, 資料依列區塊分批傳輸, 大型檔案可以串流讀寫; 檢視器可以從 AutoJs6 檔案管理員, 其他應用程式的 "開啟方式" 或外掛首頁開啟.

> AutoJs6 指令碼的 `xlsx` 模組與檔案管理員入口需要 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本, 較舊的 AutoJs6 會在外掛中心將本外掛顯示為不相容; 檢視器, 編輯器與工具箱不依賴 AutoJs6, 可以單獨使用.

******

### 功能亮點

******

- 讀取: XLSX / XLSM, XLS, CSV / TSV 與 ODS; 傳回列陣列或以首列為鍵的物件列, 數字, 文字, 布林值, 日期與空白儲存格各自保留型別, 也可以傳回公式, 樣式與依數值格式顯示的文字.
- 寫入與樣式: 字型, 填滿, 框線, 對齊與自動換行, 數值與日期格式, 欄寬與列高, 合併儲存格, 凍結窗格, 自動篩選, 超連結, 註解與圖片.
- 公式: 寫入公式後在儲存時計算結果, 也可以整份重新計算; 讀取時預設傳回公式的計算結果.
- 條件式格式設定與資料驗證: 儲存格值, 運算式, 前 N 項, 重複值, 色階, 資料橫條與圖示集 (XLS 檔案不支援後三種); 下拉式清單, 數值, 日期, 文字長度與自訂公式驗證.
- 大型試算表: 超過 100 萬個儲存格的試算表可以改用串流讀取 (分批回呼) 與串流寫入 (列數不限).
- CSV: 自動偵測編碼 (包含 GBK / GB18030 與 UTF-16) 與分隔符號, 偵測不出時 (例如很短的檔案) 依設定頁的讀取預設編碼 (出廠為 GB18030); 預設寫出含 BOM 的 UTF-8, 用 Excel 直接開啟不會出現亂碼.
- 加密: 開啟與寫出設有密碼的 XLSX (Agile AES-256) 與 XLS (RC4) 活頁簿, 也可以為現有檔案加上或移除密碼.
- ODS (1.1.0 起): 讀寫 LibreOffice 等辦公室軟體使用的 ODS 檔案, 包含加密的檔案與其中的圖表, 較大的檔案會自動改為串流讀取; ODS 與 XLSX 的功能並非完全對應, 寫入時遺失的內容以 `ODS_LOSSY` 警告列出 (見下文 "支援的格式").
- 圖表 (1.1.0 起): 直條圖, 橫條圖, 折線圖, 圓形圖, 環圈圖, 區域圖, 散佈圖, 雷達圖與泡泡圖, 直條圖與橫條圖可以堆疊或依百分比堆疊; 指令碼可以新增, 讀取, 修改與刪除 XLSX / XLSM 與 ODS 檔案中的圖表, 串流寫入器也能新增圖表.
- 範本填入 (1.1.0 起): 在 XLSX / XLSM, XLS 或 ODS 範本中以 `{{` 與 `}}` 包住的預留位置標出要填入的位置, 傳入資料即產生報表; 支援依陣列逐列複製 (區塊內的公式隨之延伸), 巢狀迴圈, 橫向複製欄組成交叉表, 依條件保留內容, 每個項目一個工作表與圖片預留位置.
- 試算表轉圖片 (1.1.0 起): 將檔案中的工作表或範圍, 指令碼中的列陣列, 或已開啟但尚未儲存的活頁簿繪製成 PNG, JPG 或 WebP 圖片, 樣式, 合併儲存格, 圖片與圖表都依檢視器的樣子繪製; 試算表太大時會自動分頁輸出多張圖片.
- 檢視器與編輯器: 顯示樣式, 條件式格式設定, 超連結, 註解, 圖片與圖表, 凍結標題列與首欄, 雙向捲動, 多個工作表切換, 排序與搜尋, 可以將已使用範圍或選取範圍匯出為圖片 (1.1.0 起); 可以編輯值, 公式, 列與欄, 工作表, 樣式, 欄寬與列高, 連同樣式複製貼上儲存格 (公式依新位置調整), 在選取範圍上插入圖表並編輯或刪除圖表 (1.1.0 起), 支援復原與取消復原; 開啟檔案即可編輯, 右上角選單的 "唯讀模式" 可以切換為只能檢視, 左上角的側邊選單可以另存新檔, 開啟其他試算表或最近的檔案 (1.1.0 起).
- 工具箱與檔案管理員入口: 格式轉換, 合併檔案或工作表, 分割工作表, CSV 轉碼, 移除重複, 範本填入與轉為圖片七個工具 (後兩個 1.1.0 起), 耗時的工作在背景執行並在通知中顯示進度, 精靈可以提供效果相同的指令碼程式碼 (1.1.0 起); AutoJs6 檔案管理員可以直接用外掛開啟試算表, 並提供轉換 (1.1.0 起包含轉為 ODS 與轉為圖片), 合併, 分割與 CSV 轉碼工具, 未授予所有檔案存取權限時, 這些工具的結果以副本開啟.
- 設定: 工具箱的輸出資料夾, CSV 讀取與寫出的預設編碼及 BOM, 啟動器圖示, 介面語言與主題, 檢查更新.

#### 支援的格式

各格式的支援範圍如下. 範本填入接受 XLSX / XLSM, XLS 與 ODS 範本, 輸出格式取決於輸出檔案的副檔名; 轉圖片接受下表中的所有格式:

| 格式 | 指令碼讀寫 | 檢視與編輯 | 圖表 | 說明 |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | 是 | 是 | 是 | XLSM 中的巨集原樣保留, 不會執行 |
| XLS | 是 | 是 | 否 | 不支援色階, 資料橫條與圖示集; 加密方式為 RC4 |
| CSV / TSV | 是 | 是 | 否 | 只有值, 沒有樣式與公式; 自動偵測編碼與分隔符號 |
| ODS | 是 (1.1.0 起) | 是 (1.1.0 起) | 是 (1.1.0 起) | 讀寫可能有所損失, 見下方說明; 串流寫入器不支援 ODS |

ODS 檔案經轉換後在外掛內處理, 與 XLSX 的功能並非一一對應. 值, 公式, 常用樣式 (字型, 色彩, 框線, 對齊與自動換行), 合併儲存格, 欄寬與列高, 凍結窗格, 註解, 圖片與圖表可以保留; 自訂數值格式, 超連結, 資料驗證, 自動篩選, 已命名範圍, 工作表保護, 儲存格內部分文字的格式, 部分條件式格式設定與圖表細節在讀寫 ODS 時可能遺失. 指令碼寫入或儲存 ODS 時, 遺失的內容在結果的 `warnings` 中以 `ODS_LOSSY` 逐類列出; 編輯器第一次覆寫某個 ODS 檔案前會列出將要遺失的內容, 預設按鈕是 "另存新檔". 加密的 ODS 可以讀取 (LibreOffice 各版本的三種加密方式) 與寫出 (LibreOffice 可以開啟; Excel 無法開啟任何設有密碼的 ODS); 超出整份載入上限 (同一裝置 XLSX 上限的一半) 的 ODS 會自動改為串流讀取.

******

### 使用方法

******

1. 從 [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) 下載 APK 並安裝. 所有 ABI 共用一個安裝套件.
2. 從啟動器開啟外掛時, 依提示授予所有檔案存取權限, 以便檢視器與工具箱讀寫你選擇的檔案; 指令碼處理檔案不需要這項權限.
3. 如需在 AutoJs6 指令碼或檔案管理員中使用, 請將 AutoJs6 升級到 6.8.1 (內部版本號 6642) 或更新版本, 並確認外掛中心中本外掛已啟用.

> 外掛支援 Android 7.0 (API 24) 以上的裝置. 唯一的原生程式庫來自 Jetpack Compose, 已依 16 KB 記憶體分頁對齊, 因此所有 ABI 共用一個安裝套件.

******

### 相容性

******

- Android 7.0 (API 24) 以上, 所有 ABI 共用一個安裝套件 (約 6.9 MiB; 1.0.0 約 6.2 MiB, 增加的部分主要來自 ODS 引擎與圖表, 範本填入, 轉圖片功能); 檢視器, 編輯器與工具箱不依賴 AutoJs6.
- AutoJs6 指令碼與檔案管理員: 需要 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本.
- 1.1.0 新增的指令碼方法 (ODS 檔案, `xlsx.fill`, `renderImage` 與圖表方法) 同樣需要上述 AutoJs6 版本; 新版 AutoJs6 搭配本外掛 1.0.0 時, 這些方法會回報 `UNSUPPORTED` 並提示升級外掛.
- AutoJs6 封裝的應用程式: 需由 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本封裝, 執行的裝置上需安裝本外掛. 封裝時自動加入 `org.autojs.plugin.xlsx.permission.RUNTIME` 權限: Rhino 專案一律加入, Node.js 專案 (宣告了 `files` 或未限制能力) 與 Bun 專案 (宣告了 `xlsx.control`) 也會加入, 不必在 `project.json` 中手動加入.
- Node.js: 需要 Node.js Runtime 外掛 2.2.0 以上, 以 `require('autojs6:xlsx')` 載入; 專案在 `project.json` 的 `node.permissions` 中宣告 `files`, 寫入檔案另需 `files.write`, 開啟檢視器另需 `ui`.
- Bun: 需要 Bun Runtime 外掛 0.23.0 以上 (Android 13 以上), 透過 `host.xlsx` 使用; 在 Bun Runtime 的設定頁開啟 `xlsx.control`.
- 已測試的裝置: Android 7.0 模擬器 (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 與 Android 13 模擬器, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### 腳本 API

******

指令碼透過全域模組 `xlsx` (也可寫作 `$xlsx`) 使用這些功能 (完整說明見 AutoJs6 文件的 [xlsx 模組](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)):

```javascript
let rows = xlsx.read("./orders.xlsx", { sheet: "Sheet1" });
let items = xlsx.read("./orders.xlsx", { header: true, range: "A1:F200" });
console.log(rows.length, items[0].name, items[0].date instanceof Date);

xlsx.write("./report.xlsx", [
    ["Item", "Qty", "Price", "Total"],
    ["Pen", 3, 1.5, { f: "B2*C2" }],
    ["Book", 2, 12, { f: "B3*C3" }],
], { header: true, styles: { header: { font: { bold: true }, fill: "#DDEBF7" } }, columnWidths: "auto", freeze: { rows: 1 } });

let wb = xlsx.open("./report.xlsx");
wb.sheet(1).addConditionalFormat("D2:D3", { type: "cellIs", operator: "gt", value: 10, style: { font: { color: "#C00000" } } });
wb.save();
wb.close();

let big = xlsx.open("./big.xlsx", { mode: "stream" });
big.sheet(1).eachRow((batch, startRow) => console.log(startRow, batch.length), { batch: 1000 });
big.close();

xlsx.convert("./orders.xlsx", "./orders.csv", { encoding: "GBK" });
xlsx.view("./report.xlsx", { title: "Report" }).on("select", (e) => console.log(e.row, e.values));

let charts = xlsx.open("./report.xlsx");
charts.sheet(1).addChart({ type: "column", title: "Total", categories: "A2:A3", series: [{ name: "D1", values: "D2:D3" }], anchor: "F2:M18" });
charts.save();
charts.close();
xlsx.convert("./report.xlsx", "./report.ods");
xlsx.renderImage("./report.xlsx", "./report.png", { range: "A1:D3", scale: 2 });
xlsx.fill("./invoice-template.xlsx", "./invoice.xlsx", { no: "A-1", items: [{ name: "Pen", qty: 3 }, { name: "Book", qty: 2 }] });
```

- 便利層 (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt` 等) 每次呼叫自行開啟與關閉檔案; 物件層 `xlsx.open`, `xlsx.create` 與 `xlsx.createWriter` 傳回可以多次操作的活頁簿或串流寫入器, 每個指令碼最多同時開啟 16 個.
- 每個方法都有阻塞形式與傳回 Promise 的 `xxxAsync` 形式; Async 形式接受 `onProgress` 並可以 `cancel()`, 指令碼停止時主程式關閉它開啟的全部活頁簿.
- 路徑相對指令碼工作目錄解析, 由 AutoJs6 開啟後交給外掛, 因此指令碼處理檔案不需要外掛的儲存權限; 未指定輸出路徑的工具操作寫到 `/sdcard/Documents/3-Tally Sheet/`.
- `xlsx.view(pathOrRows, options)` 開啟檢視器並傳回工作階段物件, 可以監聽選取列與關閉事件, 也可以用 `update(rows)` 更新內容.
- 1.1.0 新增: `xlsx.fill(template, output, data, options)` 依範本產生檔案; `xlsx.renderImage(source, output, options)` 與 `sheet.renderImage(output, options)` 將試算表繪製成圖片, 未提供輸出路徑時傳回 `Image` 物件; `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart` 與 `writer.addChart` 處理圖表. 寫入 ODS 時, 遺失的內容在結果的 `warnings` 中以 `ODS_LOSSY` 列出.
- 失敗時擲出 `XlsxError`, 其 `code` 為穩定的錯誤碼, 例如 `PASSWORD_REQUIRED`, `WRONG_PASSWORD` 或 `LIMIT_EXCEEDED`.

******

### 常見問題

******

#### 不安裝 AutoJs6 能用嗎?

可以. 檢視器, 編輯器與工具箱都能單獨使用, 只有在指令碼中讀寫試算表時才需要 AutoJs6.

#### 能開啟多大的試算表?

整份載入 (檢視器, 編輯器與便利層) 的上限是 100 萬個儲存格, 超出時回報 `LIMIT_EXCEEDED`; 串流讀寫不受這個上限限制, 更大的檔案請用 `xlsx.open(path, { mode: "stream" })` 與 `xlsx.createWriter` 處理.

#### 巨集 (VBA) 會被執行嗎?

不會. XLSM 檔案可以讀取, 儲存與另存新檔時原樣保留巨集, 但外掛不執行也不編輯巨集.

#### ODS 檔案會遺失內容嗎?

可能會. ODS 與 XLSX 的功能並非完全對應, 自訂數值格式, 超連結, 資料驗證等內容儲存為 ODS 時會遺失, 完整清單見 "支援的格式". 編輯器第一次覆寫 ODS 檔案前會列出這些內容, 需要保留時請另存為 XLSX.

#### 轉圖片時回報 `LIMIT_EXCEEDED` 怎麼辦?

一張圖片最多 1600 萬像素, 每邊最多 16384 像素. 可以調小 `scale`, 以 `range` 只繪製需要的範圍, 或指定 `pages` 自動分頁 (最多 200 頁); 錯誤訊息會指出能容納的最大 `scale`.

#### 為什麼檔案管理員工具的結果開啟後標示為 "副本"?

外掛沒有所有檔案存取權限時, 無法直接開啟檔案管理員中的結果檔案, 因此先複製一份開啟. 副本與其他檔案一樣開啟後即可編輯, 但變更只能用側邊選單的 "另存新檔" 儲存為新檔案, 原結果不會被覆寫. 在外掛中授予所有檔案存取權限後, 結果會直接開啟, "儲存" 會寫回結果檔案本身.

******

### 權限與安全

******

外掛在設計上盡量縮小權限範圍:

- 受保護的入口: 能力服務, 檔案管理員入口服務與啟動入口都受 AutoJs6 外掛權限 (`org.autojs.permission.PLUGIN`) 保護, 其他應用程式無法直接呼叫.
- 儲存空間: 指令碼處理的檔案由 AutoJs6 開啟後以檔案描述元交給外掛; 所有檔案存取權限只用於你在外掛畫面中開啟或儲存的檔案.
- 巨集與外部內容: 不執行 VBA 巨集, 不重新整理外部連結與外部資料; 開啟檔案時檢查壓縮比例與項目大小, 防止壓縮炸彈耗盡記憶體.
- 網路: 只用於檢查更新; 1.1.0 新增的功能都在裝置上完成.

******

### 引擎與相依套件

******

試算表引擎是 Apache POI 5.5.1 (連同 XMLBeans, Apache Commons 與 aalto-xml), ODS 檔案由 SODS 1.10.1 讀寫, 全部打包在外掛 APK 中:

- 重新定位: Android 沒有 `javax.xml.stream` (StAX), 建置時用 Shadow 將 POI 相依的 StAX API 重新定位到 `io.github.supermonster003.shaded.javax.xml.stream`, 由 aalto-xml 實作; 產物 `libs/poi-shaded-5.5.1.jar` 可以由 `poi-shaded` 模組重新建置並逐位元組比對. SODS 的 StAX 參照同樣改寫為這個套件名稱, 產物 `libs/sods-shaded-1.10.1.jar` 由 `sods-shaded` 模組重新建置並比對.
- 原生程式庫: POI, SODS 及其相依套件都是純 Java, 不含原生程式庫; APK 中唯一的原生程式庫來自 Jetpack Compose.
- ODS 加密: 讀取 LibreOffice 寫出的三種加密 (AES-256-CBC 或 Blowfish 搭配 PBKDF2, 以及整包 AES-256-GCM 搭配 Argon2id), 寫出時使用 AES-256-CBC 搭配 PBKDF2; 裝置缺少某種演算法時回報 `UNSUPPORTED` 並註明演算法名稱.
- 套件大小: R8 只保留試算表用到的 POI 類別與 OOXML schema, POI 讓 release APK 增加約 2.7 MB (路線圖附錄 F 記錄了實測資料).
- 記錄與暫存檔: POI 的記錄只將 warn 以上層級轉到 Android 記錄; 串流寫入的暫存檔放在外掛快取目錄, 寫完即刪除.

******

### 外掛介面

******

以下資訊面向 AutoJs6 主程式與外掛開發者, 主程式透過這些識別碼發現外掛並完成能力協商:

```text
application id: io.github.supermonster003.autojs6.plugin.three.tally.sheet
plugin id: three-tally-sheet
engine: xlsx
variant: default
info service: org.autojs.plugin.INFO (category three-tally-sheet)
capability service: org.autojs.plugin.XLSX (category xlsx)
viewer activity: org.autojs.plugin.XLSX_VIEWER_OPEN, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6642
spreadsheet engine: Apache POI 5.5.1, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS 1.10.1, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 開發路線圖

******

功能規劃, 設計決策與完成情況以可勾選清單記錄在 ROADMAP.md 中. 未勾選的項目沒有實作.

- [檢視 ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### 發行歷史

******

#### v1.1.2

_2026/12/05_

- `修復` 外掛跟隨 AutoJs6, 而 AutoJs6 的夜間模式設為跟隨系統時, 系統切換深淺色之後的第一次冷啟動, 啟動畫面仍按切換前的深淺色顯示, 開啟後再跳成正確的外觀. 現在啟動畫面會隨系統一起改變 (Android 12 以上)
- `優化` 指向 autojs6.com 的連結改為 GitHub 上的網址 (該網域將於 2027 年 3 月到期)

#### v1.1.1

_2026/12/01_

- `修復` 外掛外觀與系統深淺色不同時 (例如系統是淺色, 外掛跟隨 AutoJs6 使用深色), 冷啟動的啟動畫面會先按系統的深淺色顯示, 開啟後再跳成外掛的外觀. 現在外掛會把外觀告訴系統, 在 Android 12 以上從安裝後的第二次啟動起, 啟動畫面直接使用外掛的外觀 (Android 11 以下的啟動畫面仍按系統深淺色)

#### v1.1.0

_2026/11/22_

- `提示` 1.1.0 新增的指令碼功能 (ods 檔案, 範本填入, 試算表轉圖片與圖表) 需要 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本; 新版 AutoJs6 搭配本外掛 1.0.0 時, 這些方法會回報 UNSUPPORTED 並提示升級外掛
- `提示` ods 與 xlsx 的功能並非完全對應: 自訂數值格式, 超連結, 資料驗證等內容儲存為 ods 時會遺失 (完整清單見 README 的 "支援的格式" 一節); 編輯器第一次覆寫 ods 檔案前會列出這些內容, 需要保留時請另存為 xlsx
- `提示` 新功能的指令碼用法見 [AutoJs6 文件的 xlsx 模組](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `新增` ods 檔案 (LibreOffice 等辦公室軟體使用的格式): 指令碼, 檢視器與編輯器都能開啟與儲存, 包含加密的檔案 (LibreOffice 各版本的加密方式) 與其中的圖表; 較大的 ods 會自動改為串流讀取, 檢視器分頁顯示; xlsx, xls, csv 等格式與 ods 之間可以互相轉換
- `新增` 圖表: 指令碼可以新增, 讀取, 修改與刪除 xlsx, xlsm 與 ods 檔案中的圖表, 共 8 種 (直條圖與橫條圖, 折線圖, 圓形圖, 環圈圖, 區域圖, 散佈圖, 雷達圖, 泡泡圖; 直條圖與橫條圖可以堆疊或依百分比堆疊), 數列可以參照其他工作表; 串流寫入器也能新增圖表; xlsx 與 ods 之間轉換時圖表會一併轉換
- `新增` 檢視器顯示工作表中的圖片與圖表 (依檔案中的資料繪製, 3D 圖表以 2D 方式繪製, 不支援的類型繪製為佔位方框), 長按圖片可以 "儲存圖片"
- `新增` 編輯器: 選取範圍後 "插入圖表" (8 種類型, 對話方塊中可以預覽), 選取圖表後可以編輯或刪除, 都能復原與取消復原; xls 與 csv 檔案不支援圖表
- `新增` 範本填入 (xlsx.fill): 在 xlsx, xlsm, xls 或 ods 範本中以 `{{` 與 `}}` 包住的預留位置標出要填入的位置, 傳入資料即產生報表; 支援依陣列逐列複製 (區塊內的公式隨之延伸), 巢狀迴圈, 橫向複製欄組成交叉表, 依條件保留或刪除內容, 每個項目產生一個工作表, 以及圖片預留位置; 缺少的值可以留白, 保留預留位置或顯示錯誤
- `新增` 試算表轉圖片 (xlsx.renderImage 與 sheet.renderImage): 將檔案中的工作表 (可以指定範圍), 指令碼中的列陣列, 或已開啟但尚未儲存的活頁簿繪製成 png, jpg 或 webp 圖片, 樣式, 合併儲存格, 圖片與圖表都依檢視器的樣子繪製; 試算表太大時可以依列數或高度自動分頁, 輸出多張圖片; 未提供輸出路徑時傳回 Image 物件, 可以交給 images 模組處理
- `新增` Node.js (Node.js Runtime 2.2.0 以上) 與 Bun (Bun Runtime 0.23.0 以上) 指令碼同樣可以使用以上新方法, 均傳回 Promise
- `新增` 檢視器側邊選單新增 "匯出為圖片": 將目前工作表的已使用範圍或選取範圍繪製成圖片, 可以選擇縮放比例, 列欄標題與圖片格式, 儲存到 Documents/3-Tally Sheet/ 或分享; 超出圖片尺寸上限時可以改為分頁
- `新增` 工具箱新增 "填入範本" 與 "轉換為圖片" 兩個精靈: 前者選擇範本與 JSON 資料檔案產生報表, 並可選擇如何處理缺少的值; 後者將工作表或其中的範圍繪製成 png, jpg 或 webp 圖片, 可以分頁, 結果頁可以預覽
- `新增` AutoJs6 檔案管理員中的試算表工具新增 "轉換為 ods" 與 "轉換為圖片" (以 2 倍縮放比例繪製已使用範圍, 一張放不下時依列分頁); 原有的轉換, 合併與分割工具也接受 ods 檔案, 工具箱的精靈也可以輸出 ods
- `新增` 工具箱的七個精靈, 檢視器的 "匯出為圖片" 與編輯器的 "插入圖表" 對話方塊提供 "指令碼程式碼": 列出效果相同的 xlsx 呼叫, 可以複製, 也可以 "在 AutoJs6 中新增指令碼"
- `新增` 檢視器開啟試算表後直接可以編輯, 不再需要先點 "編輯"; 右上角選單新增 "唯讀模式": 勾選後內容無法修改, 仍可以選取範圍, 複製, 搜尋, 凍結窗格與匯出為圖片, 未儲存的變更會保留; 無法編輯的檔案 (超過 20 MiB 或 100 萬個儲存格的檔案, 指令碼顯示的表格等) 自動以唯讀模式開啟並說明原因, csv 在記憶體允許的範圍內也都完整載入後直接可以編輯, 較大的檔案載入時顯示進度, 可以按返回鍵取消, 超出範圍時同樣以唯讀模式開啟並說明原因; 外掛有所有檔案存取權限時, 從系統 "檔案" 應用程式開啟的試算表也能直接儲存, 不再只能另存新檔
- `新增` 檢視器左上角新增側邊選單: 另存新檔, 匯出為圖片, 開啟試算表, 最近的檔案 (直接列出最近的 5 個, 也可以檢視全部, 逐一移除或清除), 首頁, 設定與結束; 在檢視器中開啟過的檔案也會記入最近的檔案, 切換檔案前有未儲存的變更時會先詢問
- `修復` xls 檔案中條件式格式設定與資料驗證的公式會錯位: 本外掛寫出的規則在 Excel 中套用到別的儲存格 (例如為 B2:B11 設定的 MOD(B2,2)=0 在 Excel 中變成了 MOD(C3,2)=0), 讀取 Excel 儲存的 xls 時含相對參照的公式變成無法辨識的文字; 現在寫入與讀取的公式都與 Excel 一致. 1.0.0 寫出的 xls 讀回的是 Excel 中實際生效的公式, 如有需要請重新設定這些規則
- `修復` 在 xls 檔案中插入或刪除欄之後再寫入儲存格, 被移動的儲存格可能在儲存後遺失 (例如插入欄後在新欄中填入資料, 右側移過去的儲存格被蓋掉), 變更被移動儲存格的類型 (例如把數字改成文字) 後儲存, 讀回的也仍是舊值; 指令碼中的插入 / 刪除欄與檢視器的編輯器都會如此
- `修復` 在 xls 檔案中使用 IFERROR, SUMIFS, COUNTIFS, IFS, CONCAT 等 Excel 2007 及之後加入的函數時, Excel 開啟後顯示 #NAME?, LibreOffice 顯示 #ADDIN?; 現在依照 Excel 的方式寫入, 現有的 xls (包括 1.0.0 寫出的) 再次儲存時也會修正. xlsx 檔案中 STDEV.S, IFS, CONCAT 等較新的函數先前缺少 Excel 要求的前置詞, Excel 開啟時會提示檔案需要修復, 現在一併補上. 讀回的公式中這些函數名稱前帶有 _xlfn. 前置詞, 與 Excel 儲存的檔案一致
- `修復` 用 clearRules 清除 xlsx 檔案中條件式格式設定或資料驗證範圍的左上部分後, 剩下範圍的規則會檢查別的儲存格 (例如 A1:A10 上的 A1>0 清除 A1:A3 後, A4 檢查的是 A1); 檢視器顯示套用到多個範圍的 xlsx 條件式格式設定時, 部分範圍也依錯誤的儲存格判斷
- `修復` xls 檔案中條件式格式設定與資料驗證的公式還有幾處會錯位: 另存為其他格式, 格式轉換, 合併與分割檔案時複製的資料驗證; 檢視器的編輯器檢查輸入時依據的資料驗證 (xlsx 中套用到多個範圍的資料驗證也是如此); 插入或刪除列或欄之後, 條件式格式設定中的範圍參照與指向其他工作表的參照 (先前會錯位或變成 #REF!). 現在都已修正
- `修復` Excel 儲存的 xls 檔案中, 條件式格式設定的填滿色彩讀不出來, 檢視器也不會顯示 (Excel 記錄填滿色彩的方式與本外掛寫入的方式不同)
- `修復` 插入或刪除列或欄之後, xls 檔案中的資料驗證先前停留在原來的儲存格上, 不會跟著移動; xlsx 檔案中資料驗證的公式不會跟著移動, 其他工作表中指向該工作表的條件式格式設定也不會更新. 現在兩種格式的條件式格式設定與資料驗證都依照 Excel 的方式移動範圍與公式
- `修復` 在條件式格式設定或資料驗證所在的工作表插入欄時, 規則中指向其他工作表的相對參照現在與 Excel 一樣隨規則一起右移 (例如 D6:D8 中的 D6>Other!B6 變為 E6:E8 中的 E6>Other!C6); 插入或刪除列以及刪除欄時, 這類參照仍指向原來的儲存格
- `修復` 在 xls 檔案的條件式格式設定, 資料驗證與定義名稱中使用 IFERROR, SUMIFS, STDEV.S 等 Excel 2007 及之後加入的函數時, Excel 先前無法計算出結果, 條件式格式設定與資料驗證因此沒有作用; 現在依照 Excel 的方式寫入, 現有的 xls 再次儲存時也會修正. xlsx 檔案的條件式格式設定與資料驗證中 STDEV.S 等較新的函數先前缺少 Excel 要求的前置詞, Excel 開啟時會提示檔案需要修復, 現在一併補上
- `修復` 以 createWriter 寫出的 xlsx 檔案 (以及部分其他程式產生的檔案) 中的文字先前無法修改: 以 xlsx.open 開啟後 set 再儲存, 讀回的仍是舊文字, 範本填入也不會取代其中的預留位置, 在檢視器的編輯器中修改後儲存也是如此; 現在都能正常修改
- `修復` Excel 會把公式指向其他工作表的條件式格式設定與資料驗證另外存放在 xlsx 檔案的擴充部分, 外掛先前讀不到這些規則: getRules 不會傳回, 檢視器不會顯示其格式, 編輯器不會依其檢查輸入, 也不提供其中的下拉式清單, 插入或刪除列或欄時不會跟著移動, clearRules 無法清除, 格式轉換, 合併與分割檔案時不會複製, 另存為 ods 時也不會列入會遺失的內容. 現在與其他規則一樣處理, 儲存時仍依照 Excel 的方式存放
- `修復` 缺少樣式部分的 ods 檔案 (例如手動撰寫或部分工具產生的最精簡 ods) 先前會讀出 0 個工作表, 被當成空白檔案; 現在可正常讀取. LibreOffice 與 Excel 儲存的 ods 不受影響
- `修復` 重新命名或刪除工作表之後, 其他工作表中指向該工作表的條件式格式設定與資料驗證先前不會更新: 重新命名後仍寫著舊的工作表名稱, 刪除後仍指向不存在的工作表; 重新命名時, 其他工作表上的圖表與僅在其他工作表內有效的名稱也不會更新, 新名稱含有空格等字元時, 該工作表本身圖表中的參照也會寫錯. 現在與 Excel 一樣, 重新命名時改為新名稱 (必要時加上引號), 刪除時改為 #REF! (圖表也是如此); 指令碼, 編輯器與範本填入都依此處理
- `修復` AutoJs6 的語言, 夜間模式或主題色與系統設定不同時, 外掛的介面開啟後會立即重新載入一次 (介面閃動一下; 指令碼用 xlsx.view 開啟的檢視器此時短暫回報為不可見, 緊接著用 xlsx.view 取代它會失敗); 現在按上次讀到的 AutoJs6 外觀直接開啟, 不再重新載入
- `優化` 發行歷史頁改為按版本展開或收起: 收起時顯示日期與各類別的項目數, 展開後每個類別只標示一次, 可一次展開或收起全部, 開啟時展開最新版本; 頁面標題由 "版本記錄" 改為 "發行歷史", 副標題為外掛名稱, 設定頁 "關於" 區段與更新對話方塊中的入口也隨之改名
- `優化` 發行歷史頁中的連結顯示為可點按的連結文字, 點按後在瀏覽器中開啟, 不再顯示連結的原始寫法
- `優化` 在工具箱的格式轉換, csv 轉碼或檔案管理員中選擇 GB18030 編碼時, 會提示一次新版 Excel 開啟不含 BOM 的 csv 會出現亂碼, 以及在 Excel 中正確開啟的方法
- `優化` 編輯器儲存後的 "已儲存, 請注意" 提示, 以及工具箱結果頁, 檢視器 "匯出為圖片" 與檔案管理員工具頁列出的注意事項, 改為依介面語言顯示 (先前列出英文原文); 指令碼取得的 warnings 仍為英文
- `相依性` 附加 SODS 版本 1.10.1 (ods 引擎, 所需的 StAX 介面經重新定位後與 Apache POI 共用)

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-TW.md)

******

### 建置

******

本節面向希望從原始碼建置外掛的開發者.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\verify_poi_shaded.py
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_fixtures.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 授權

******

專案程式碼採用 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE). 第三方元件與資料的授權見第三方聲明.

- [第三方聲明 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### 相關連結

******

- AutoJs6 專案: https://github.com/SuperMonster003/AutoJs6
