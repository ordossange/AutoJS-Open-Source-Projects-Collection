<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>讀取, 寫入, 轉換與編輯 XLSX / XLS / CSV / ODS 表格檔案, 支援圖表, 範本填充與表格轉圖片, 內置檢視器與檔案管理器入口</p>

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
- 繁體中文 (香港) [zh-Hant-HK] # 目前
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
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

3-Tally Sheet 是 AutoJs6 的表格插件, 也是不安裝 AutoJs6 也能單獨使用的表格工具. 它讀寫 XLSX / XLSM, XLS, CSV / TSV 與 ODS 檔案, 包括樣式, 公式, 合併儲存格, 條件格式, 數據驗證, 圖片, 圖表與加密活頁簿, 還能在這些格式之間轉換, 合併, 拆分與去除重複, 用範本填充數據產生報表, 或把表格繪製成圖片; 內置的檢視器與編輯器可以直接開啟裝置上的表格檔案.

表格在插件內用 Apache POI 5.5.1 處理, ODS 檔案由 SODS 1.10.1 讀寫, AutoJs6 宿主因此保持精簡. AutoJs6 腳本透過全域模組 `xlsx` 讀寫表格, 數據按行塊分批傳輸, 大型檔案可以串流讀寫; 檢視器可以從 AutoJs6 檔案管理器, 其他應用程式的 "開啟方式" 或插件首頁開啟.

> AutoJs6 腳本的 `xlsx` 模組與檔案管理器入口需要 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本, 較舊的 AutoJs6 會在插件中心把本插件顯示為不相容; 檢視器, 編輯器與工具箱不依賴 AutoJs6, 可以單獨使用.

******

### 功能亮點

******

- 讀取: XLSX / XLSM, XLS, CSV / TSV 與 ODS; 返回行陣列或以首行為鍵的物件行, 數字, 文字, 布林值, 日期與空儲存格各自保留類型, 也可以返回公式, 樣式與按數字格式顯示的文字.
- 寫入與樣式: 字型, 填色, 框線, 對齊與換行, 數字與日期格式, 欄寬與列高, 合併儲存格, 凍結窗格, 自動篩選, 超連結, 註解與圖片.
- 公式: 寫入公式後在儲存時計算結果, 也可以全表重新計算; 讀取時預設返回公式的計算結果.
- 條件格式與數據驗證: 儲存格值, 運算式, 前 N 項, 重複值, 色階, 資料橫條與圖示集 (XLS 檔案不支援後三種); 下拉清單, 數值, 日期, 文字長度與自訂公式驗證.
- 大型表格: 超過 100 萬個儲存格的表格可以改用串流讀取 (分批回呼) 與串流寫入 (行數不限).
- CSV: 自動識別編碼 (包括 GBK / GB18030 與 UTF-16) 與分隔符, 識別不出時 (例如很短的檔案) 按設定頁的讀取預設編碼 (出廠為 GB18030); 預設寫出帶 BOM 的 UTF-8, 用 Excel 直接開啟不會亂碼.
- 加密: 開啟與寫出設有密碼的 XLSX (Agile AES-256) 與 XLS (RC4) 活頁簿, 也可以為現有檔案加上或移除密碼.
- ODS (1.1.0 起): 讀寫 LibreOffice 等辦公軟件使用的 ODS 檔案, 包括加密的檔案與其中的圖表, 較大的檔案會自動改為串流讀取; ODS 與 XLSX 的功能不完全對應, 寫入時遺失的內容以 `ODS_LOSSY` 警告列出 (見下文 "支援的格式").
- 圖表 (1.1.0 起): 柱形圖, 條形圖, 折線圖, 圓餅圖, 圓環圖, 面積圖, 散點圖, 雷達圖與氣泡圖, 柱形圖與條形圖可以堆疊或按百分比堆疊; 腳本可以加入, 讀取, 修改與刪除 XLSX / XLSM 與 ODS 檔案中的圖表, 串流寫入器也能加入圖表.
- 範本填充 (1.1.0 起): 在 XLSX / XLSM, XLS 或 ODS 範本中用 `{{` 與 `}}` 包住的預留位置標出要填寫的位置, 傳入數據即產生報表; 支援按陣列逐行複製 (區塊內的公式隨之擴展), 嵌套迴圈, 橫向複製欄組成交叉表, 按條件保留內容, 每項一個工作表與圖片預留位置.
- 表格轉圖片 (1.1.0 起): 把檔案中的工作表或範圍, 腳本中的行陣列, 或已開啟但尚未儲存的活頁簿繪製成 PNG, JPG 或 WebP 圖片, 樣式, 合併儲存格, 圖片與圖表都按檢視器的樣子繪製; 表格太大時會自動分頁輸出多張圖片.
- 檢視器與編輯器: 顯示樣式, 條件格式, 超連結, 註解, 圖片與圖表, 凍結表頭與首欄, 雙向捲動, 多個工作表切換, 排序與搜尋, 可以把已用範圍或選取範圍匯出為圖片 (1.1.0 起); 可以編輯值, 公式, 列與欄, 工作表, 樣式, 欄寬與列高, 連同樣式複製貼上儲存格 (公式按新位置調整), 在選取範圍上插入圖表並編輯或刪除圖表 (1.1.0 起), 支援復原與重做; 開啟檔案即可編輯, 右上角選單的 "唯讀模式" 可以切換為只看不改, 左上角的側邊選單可以另存新檔, 開啟其他表格或最近檔案 (1.1.0 起).
- 工具箱與檔案管理器入口: 格式轉換, 合併檔案或工作表, 拆分工作表, CSV 轉碼, 去除重複, 範本填充與轉為圖片七個工具 (後兩個 1.1.0 起), 耗時的工作在背景執行並在通知中顯示進度, 精靈可以給出效果相同的腳本代碼 (1.1.0 起); AutoJs6 檔案管理器可以直接用插件開啟表格, 並提供轉換 (1.1.0 起包括轉為 ODS 與轉為圖片), 合併, 拆分與 CSV 轉碼工具, 未授予所有檔案存取權限時, 這些工具的結果以副本開啟.
- 設定: 工具箱的輸出資料夾, CSV 讀取與寫出的預設編碼及 BOM, 啟動器圖示, 介面語言與主題, 檢查更新.

#### 支援的格式

各格式的支援範圍如下. 範本填充接受 XLSX / XLSM, XLS 與 ODS 範本, 輸出格式按輸出檔案的副檔名決定; 轉圖片接受下表中的全部格式:

| 格式 | 腳本讀寫 | 檢視與編輯 | 圖表 | 說明 |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | 是 | 是 | 是 | XLSM 中的巨集原樣保留, 不會執行 |
| XLS | 是 | 是 | 否 | 不支援色階, 資料橫條與圖示集; 加密方式為 RC4 |
| CSV / TSV | 是 | 是 | 否 | 只有值, 沒有樣式與公式; 自動識別編碼與分隔符 |
| ODS | 是 (1.1.0 起) | 是 (1.1.0 起) | 是 (1.1.0 起) | 讀寫可能有損, 見下方說明; 串流寫入器不支援 ODS |

ODS 檔案經轉換後在插件內處理, 與 XLSX 的功能並不一一對應. 值, 公式, 常用樣式 (字型, 顏色, 框線, 對齊與換行), 合併儲存格, 欄寬與列高, 凍結窗格, 註解, 圖片與圖表可以保留; 自訂數字格式, 超連結, 數據驗證, 自動篩選, 命名範圍, 工作表保護, 儲存格內部分文字的格式, 部分條件格式與圖表細節在讀寫 ODS 時可能遺失. 腳本寫入或儲存 ODS 時, 遺失的內容在結果的 `warnings` 中以 `ODS_LOSSY` 逐類列出; 編輯器第一次覆蓋某個 ODS 檔案前會列出將要遺失的內容, 預設按鈕是 "另存新檔". 加密的 ODS 可以讀取 (LibreOffice 各版本的三種加密方式) 與寫出 (LibreOffice 能開啟; Excel 無法開啟任何設有密碼的 ODS); 超出整體載入上限 (同一裝置 XLSX 上限的一半) 的 ODS 會自動改為串流讀取.

******

### 使用方法

******

1. 從 [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) 下載 APK 並安裝. 所有 ABI 共用一個安裝套件.
2. 從啟動器開啟插件時, 按提示授予所有檔案存取權限, 以便檢視器與工具箱讀寫你選擇的檔案; 腳本處理檔案不需要這項權限.
3. 如需在 AutoJs6 腳本或檔案管理器中使用, 請將 AutoJs6 升級到 6.8.1 (內部版本號 6642) 或更新版本, 並確認插件中心中本插件已啟用.

> 插件支援 Android 7.0 (API 24) 或以上的裝置. 唯一的原生程式庫來自 Jetpack Compose, 已按 16 KB 記憶體分頁對齊, 因此所有 ABI 共用一個安裝套件.

******

### 相容性

******

- Android 7.0 (API 24) 或以上, 所有 ABI 共用一個安裝套件 (約 6.9 MiB; 1.0.0 約 6.2 MiB, 增加的部分主要來自 ODS 引擎與圖表, 範本填充, 轉圖片功能); 檢視器, 編輯器與工具箱不依賴 AutoJs6.
- AutoJs6 腳本與檔案管理器: 需要 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本.
- 1.1.0 新增的腳本方法 (ODS 檔案, `xlsx.fill`, `renderImage` 與圖表方法) 同樣需要上述 AutoJs6 版本; 新版 AutoJs6 配合本插件 1.0.0 使用時, 這些方法會報告 `UNSUPPORTED` 並提示升級插件.
- AutoJs6 打包的應用程式: 需由 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本打包, 執行的裝置上需安裝本插件. 打包時自動加入 `org.autojs.plugin.xlsx.permission.RUNTIME` 權限: Rhino 項目總會加入, Node.js 項目 (聲明了 `files` 或未限制能力) 與 Bun 項目 (聲明了 `xlsx.control`) 也會加入, 無需在 `project.json` 中手動加入.
- Node.js: 需要 Node.js Runtime 插件 2.2.0 或以上, 以 `require('autojs6:xlsx')` 載入; 項目在 `project.json` 的 `node.permissions` 中聲明 `files`, 寫入檔案另需 `files.write`, 開啟檢視器另需 `ui`.
- Bun: 需要 Bun Runtime 插件 0.23.0 或以上 (Android 13 或以上), 透過 `host.xlsx` 使用; 在 Bun Runtime 的設定頁開啟 `xlsx.control`.
- 已測試的裝置: Android 7.0 模擬器 (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 與 Android 13 模擬器, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### 腳本 API

******

腳本透過全域模組 `xlsx` (也可寫作 `$xlsx`) 使用這些功能 (完整說明見 AutoJs6 文檔的 [xlsx 模組](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)):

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

- 便捷層 (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt` 等) 每次呼叫自行開啟與關閉檔案; 物件層 `xlsx.open`, `xlsx.create` 與 `xlsx.createWriter` 返回可以多次操作的活頁簿或串流寫入器, 每個腳本最多同時開啟 16 個.
- 每個方法都有阻塞形態與返回 Promise 的 `xxxAsync` 形態; Async 形態接受 `onProgress` 並可以 `cancel()`, 腳本停止時宿主關閉它開啟的全部活頁簿.
- 路徑相對腳本工作目錄解析, 由 AutoJs6 開啟後交給插件, 因此腳本處理檔案不需要插件的儲存權限; 未指定輸出路徑的工具操作寫到 `/sdcard/Documents/3-Tally Sheet/`.
- `xlsx.view(pathOrRows, options)` 開啟檢視器並返回工作階段物件, 可以監聽選取行與關閉事件, 也可以用 `update(rows)` 更新內容.
- 1.1.0 新增: `xlsx.fill(template, output, data, options)` 按範本產生檔案; `xlsx.renderImage(source, output, options)` 與 `sheet.renderImage(output, options)` 把表格繪製成圖片, 不提供輸出路徑時返回 `Image` 物件; `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart` 與 `writer.addChart` 處理圖表. 寫入 ODS 時, 遺失的內容在結果的 `warnings` 中以 `ODS_LOSSY` 列出.
- 失敗時拋出 `XlsxError`, 其 `code` 為穩定的錯誤碼, 例如 `PASSWORD_REQUIRED`, `WRONG_PASSWORD` 或 `LIMIT_EXCEEDED`.

******

### 常見問題

******

#### 不安裝 AutoJs6 能用嗎?

可以. 檢視器, 編輯器與工具箱都能單獨使用, 只有在腳本中讀寫表格時才需要 AutoJs6.

#### 能開啟多大的表格?

整體載入 (檢視器, 編輯器與便捷層) 的上限是 100 萬個儲存格, 超出時報告 `LIMIT_EXCEEDED`; 串流讀寫不受這個上限約束, 更大的檔案請用 `xlsx.open(path, { mode: "stream" })` 與 `xlsx.createWriter` 處理.

#### 巨集 (VBA) 會被執行嗎?

不會. XLSM 檔案可以讀取, 儲存與另存時原樣保留巨集, 但插件不執行也不編輯巨集.

#### ODS 檔案會遺失內容嗎?

可能會. ODS 與 XLSX 的功能不完全對應, 自訂數字格式, 超連結, 數據驗證等內容儲存到 ODS 時會遺失, 完整清單見 "支援的格式". 編輯器第一次覆蓋 ODS 檔案前會列出這些內容, 需要保留時請另存為 XLSX.

#### 轉圖片時報告 `LIMIT_EXCEEDED` 怎麼辦?

一張圖片最多 1600 萬像素, 每邊最多 16384 像素. 可以縮小 `scale`, 用 `range` 只繪製需要的範圍, 或提供 `pages` 自動分頁 (最多 200 頁); 錯誤訊息會給出能容納的最大 `scale`.

#### 為甚麼檔案管理器工具的結果開啟後標示為 "副本"?

插件沒有所有檔案存取權限時, 無法直接開啟檔案管理器中的結果檔案, 於是複製一份開啟. 副本與其他檔案一樣開啟後即可編輯, 但改動只能用側邊選單的 "另存新檔" 儲存為新檔案, 原結果不會被改寫. 在插件中授予所有檔案存取權限後, 結果會直接開啟, "儲存" 會寫回結果檔案本身.

******

### 權限與安全

******

插件在設計上盡量收窄權限範圍:

- 受保護的入口: 能力服務, 檔案管理器入口服務與啟動入口都受 AutoJs6 插件權限 (`org.autojs.permission.PLUGIN`) 保護, 其他應用程式無法直接呼叫.
- 儲存空間: 腳本處理的檔案由 AutoJs6 開啟後以檔案描述符交給插件; 所有檔案存取權限只用於你在插件畫面中開啟或儲存的檔案.
- 巨集與外部內容: 不執行 VBA 巨集, 不重新整理外部連結與外部數據; 開啟檔案時檢查壓縮比例與項目大小, 防止壓縮炸彈耗盡記憶體.
- 網絡: 只用於檢查更新; 1.1.0 新增的功能都在裝置上完成.

******

### 引擎與依賴

******

表格引擎是 Apache POI 5.5.1 (連同 XMLBeans, Apache Commons 與 aalto-xml), ODS 檔案由 SODS 1.10.1 讀寫, 全部打包在插件 APK 中:

- 重新定位: Android 沒有 `javax.xml.stream` (StAX), 構建時用 Shadow 將 POI 依賴的 StAX API 重新定位到 `io.github.supermonster003.shaded.javax.xml.stream`, 由 aalto-xml 實作; 產物 `libs/poi-shaded-5.5.1.jar` 可以由 `poi-shaded` 模組重新構建並逐位元組比對. SODS 的 StAX 參照同樣改寫到這個套件名稱, 產物 `libs/sods-shaded-1.10.1.jar` 由 `sods-shaded` 模組重新構建並比對.
- 原生程式庫: POI, SODS 及其依賴都是純 Java, 不含原生程式庫; APK 中唯一的原生程式庫來自 Jetpack Compose.
- ODS 加密: 讀取 LibreOffice 寫出的三種加密 (AES-256-CBC 或 Blowfish 加 PBKDF2, 以及整包 AES-256-GCM 加 Argon2id), 寫出時使用 AES-256-CBC 加 PBKDF2; 裝置缺少某種演算法時報告 `UNSUPPORTED` 並註明演算法名稱.
- 套件大小: R8 只保留表格用到的 POI 類別與 OOXML schema, POI 令 release APK 增大約 2.7 MB (路線圖附錄 F 記錄了實測數據).
- 日誌與暫存檔案: POI 的日誌只將 warn 或以上級別轉到 Android 日誌; 串流寫入的暫存檔案放在插件快取目錄, 寫完即刪除.

******

### 外掛接口

******

以下資訊面向 AutoJs6 宿主與外掛開發者, 宿主透過這些標識發現外掛並完成能力協商:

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

功能規劃, 設計決策與完成情況以可勾選清單記錄在 ROADMAP.md 中. 未勾選的條目沒有實施.

- [查看 ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### 發行歷史

******

#### v1.1.2

_2026/12/05_

- `修復` 插件跟隨 AutoJs6, 而 AutoJs6 的夜間模式設為跟隨系統時, 系統切換深淺色之後的第一次冷啟動, 啟動畫面仍按切換前的深淺色顯示, 開啟後再跳成正確的外觀. 現在啟動畫面會隨系統一同改變 (Android 12 或以上)
- `優化` 指向 autojs6.com 的連結改為 GitHub 上的地址 (該域名將於 2027 年 3 月到期)

#### v1.1.1

_2026/12/01_

- `修復` 插件外觀與系統深淺色不同時 (例如系統是淺色, 插件跟隨 AutoJs6 使用深色), 冷啟動的啟動畫面會先按系統的深淺色顯示, 開啟後再跳成插件的外觀. 現在插件會把外觀告訴系統, 在 Android 12 或以上由安裝後第二次啟動起, 啟動畫面直接使用插件的外觀 (Android 11 或以下的啟動畫面仍按系統深淺色)

#### v1.1.0

_2026/11/22_

- `提示` 1.1.0 新增的腳本功能 (ods 檔案, 範本填充, 表格轉圖片與圖表) 需要 AutoJs6 6.8.1 (內部版本號 6642) 或更新版本; 新版 AutoJs6 配合本插件 1.0.0 使用時, 這些方法會報告 UNSUPPORTED 並提示升級插件
- `提示` ods 與 xlsx 的功能不完全對應: 自訂數字格式, 超連結, 數據驗證等內容儲存到 ods 時會遺失 (完整清單見 README 的 "支援的格式" 一節); 編輯器第一次覆蓋 ods 檔案前會列出這些內容, 需要保留時請另存為 xlsx
- `提示` 新功能的腳本用法見 [AutoJs6 文檔的 xlsx 模組](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `新增` ods 檔案 (LibreOffice 等辦公軟件使用的格式): 腳本, 檢視器與編輯器都能開啟與儲存, 包括加密的檔案 (LibreOffice 各版本的加密方式) 與其中的圖表; 較大的 ods 會自動改為串流讀取, 檢視器分頁顯示; xlsx, xls, csv 等格式與 ods 之間可以互相轉換
- `新增` 圖表: 腳本可以加入, 讀取, 修改與刪除 xlsx, xlsm 與 ods 檔案中的圖表, 共 8 種 (柱形圖與條形圖, 折線圖, 圓餅圖, 圓環圖, 面積圖, 散點圖, 雷達圖, 氣泡圖; 柱形圖與條形圖可以堆疊或按百分比堆疊), 數列可以參照其他工作表; 串流寫入器也能加入圖表; xlsx 與 ods 之間轉換時圖表一併轉換
- `新增` 檢視器顯示工作表中的圖片與圖表 (按檔案中的數據繪製, 3D 圖表按 2D 繪製, 不支援的類型繪製佔位框), 長按圖片可以 "儲存圖片"
- `新增` 編輯器: 選取範圍後 "插入圖表" (8 種類型, 對話框中可以預覽), 選取圖表後可以編輯或刪除, 都能復原與重做; xls 與 csv 檔案不支援圖表
- `新增` 範本填充 (xlsx.fill): 在 xlsx, xlsm, xls 或 ods 範本中用 `{{` 與 `}}` 包住的預留位置標出要填寫的位置, 傳入數據即產生報表; 支援按陣列逐列複製 (區塊內的公式隨之擴展), 嵌套迴圈, 橫向複製欄組成交叉表, 按條件保留或刪除內容, 每項產生一個工作表, 以及圖片預留位置; 缺少的值可以留空, 保留預留位置或報錯
- `新增` 表格轉圖片 (xlsx.renderImage 與 sheet.renderImage): 把檔案中的工作表 (可以指定範圍), 腳本中的列陣列, 或已開啟但尚未儲存的活頁簿繪製成 png, jpg 或 webp 圖片, 樣式, 合併儲存格, 圖片與圖表都按檢視器的樣子繪製; 表格太大時可以按列數或高度自動分頁, 輸出多張圖片; 不提供輸出路徑時返回 Image 物件, 可以交給 images 模組處理
- `新增` Node.js (Node.js Runtime 2.2.0 或以上) 與 Bun (Bun Runtime 0.23.0 或以上) 腳本同樣可以使用以上新方法, 均返回 Promise
- `新增` 檢視器側邊選單新增 "匯出為圖片": 把目前工作表的已用範圍或選取範圍繪製成圖片, 可以選擇縮放, 列欄標題與圖片格式, 儲存到 Documents/3-Tally Sheet/ 或分享; 超出圖片尺寸上限時可以改為分頁
- `新增` 工具箱新增 "填充範本" 與 "轉換為圖片" 兩個精靈: 前者選擇範本與 JSON 數據檔案產生報表, 並可選擇如何處理缺少的值; 後者把工作表或其中的範圍繪製成 png, jpg 或 webp 圖片, 可以分頁, 結果頁可以預覽
- `新增` AutoJs6 檔案管理器中的表格工具新增 "轉換為 ods" 與 "轉換為圖片" (按 2 倍縮放繪製已用範圍, 一張放不下時按列分頁); 原有的轉換, 合併與拆分工具也接受 ods 檔案, 工具箱的精靈也可以輸出 ods
- `新增` 工具箱的七個精靈, 檢視器的 "匯出為圖片" 與編輯器的 "插入圖表" 對話框提供 "腳本代碼": 給出效果相同的 xlsx 調用, 可以複製, 也可以 "在 AutoJs6 中新建腳本"
- `新增` 檢視器開啟表格後直接可以編輯, 不再需要先按 "編輯"; 右上角選單新增 "唯讀模式": 勾選後內容不能修改, 仍可以選取範圍, 複製, 搜尋, 凍結窗格與匯出為圖片, 未儲存的變更會保留; 不能編輯的檔案 (超過 20 MiB 或 100 萬個儲存格的檔案, 腳本顯示的表格等) 自動以唯讀模式開啟並說明原因, csv 在記憶體允許的範圍內也都完整載入後直接可以編輯, 較大的檔案載入時顯示進度, 可以按返回鍵取消, 超出範圍時同樣以唯讀模式開啟並說明原因; 插件有所有檔案存取權限時, 從系統 "檔案" 應用程式開啟的表格也能直接儲存, 不再只能另存新檔
- `新增` 檢視器左上角新增側邊選單: 另存新檔, 匯出為圖片, 開啟表格, 最近檔案 (直接列出最近的 5 個, 也可以查看全部, 逐個移除或清除), 首頁, 設定與退出; 在檢視器中開啟過的檔案也會記入最近檔案, 切換檔案前有未儲存的變更時會先詢問
- `修復` xls 檔案中條件格式與數據驗證的公式會錯位: 本插件寫出的規則在 Excel 中作用到別的儲存格 (例如為 B2:B11 設定的 MOD(B2,2)=0 在 Excel 中變成了 MOD(C3,2)=0), 讀取 Excel 儲存的 xls 時含相對參照的公式變成無法辨識的文字; 現在寫入與讀取的公式都與 Excel 一致. 1.0.0 寫出的 xls 讀回的是 Excel 中實際生效的公式, 如有需要請重新設定這些規則
- `修復` 在 xls 檔案中插入或刪除欄後再寫入儲存格, 被移動的儲存格可能在儲存後遺失 (例如插入欄後在新欄中填入數據, 右側移過去的儲存格被頂掉), 改變被移動儲存格的類型 (例如把數字改為文字) 後儲存, 讀回的也仍是舊值; 腳本中的插入 / 刪除欄與檢視器的編輯器都會如此
- `修復` 在 xls 檔案中使用 IFERROR, SUMIFS, COUNTIFS, IFS, CONCAT 等 Excel 2007 及以後加入的函數時, Excel 開啟後顯示 #NAME?, LibreOffice 顯示 #ADDIN?; 現在按 Excel 的方式寫入, 已有的 xls (包括 1.0.0 寫出的) 再次儲存時也會修正. xlsx 檔案中 STDEV.S, IFS, CONCAT 等較新的函數此前缺少 Excel 要求的前綴, Excel 開啟時提示檔案需要修復, 現在一併補上. 讀回的公式中這些函數名稱前帶有 _xlfn. 前綴, 與 Excel 儲存的檔案一致
- `修復` 用 clearRules 清除 xlsx 檔案中條件格式或數據驗證範圍的左上部分後, 餘下範圍的規則會檢查別的儲存格 (例如 A1:A10 上的 A1>0 清除 A1:A3 後, A4 檢查的是 A1); 檢視器顯示作用於多個範圍的 xlsx 條件格式時, 部分範圍也按錯誤的儲存格判斷
- `修復` xls 檔案中條件格式與數據驗證的公式還有幾處會錯位: 另存為其他格式, 格式轉換, 合併與拆分檔案時複製的數據驗證; 檢視器的編輯器檢查輸入時依據的數據驗證 (xlsx 中作用於多個範圍的數據驗證亦然); 插入或刪除列或欄後, 條件格式中的範圍參照與指向其他工作表的參照 (此前會錯位或變成 #REF!). 現在都已修正
- `修復` Excel 儲存的 xls 檔案中, 條件格式設定的填充色讀不出來, 檢視器也不顯示 (Excel 記錄填充色的方式與本插件寫入的方式不同)
- `修復` 插入或刪除列或欄後, xls 檔案中的數據驗證此前留在原來的儲存格上, 不會跟隨移動; xlsx 檔案中數據驗證的公式不會跟隨移動, 其他工作表中指向該表的條件格式亦不會更新. 現在兩種格式的條件格式與數據驗證都按 Excel 的方式移動範圍與公式
- `修復` 在條件格式或數據驗證所在的工作表插入欄時, 規則中指向其他工作表的相對參照現在與 Excel 一樣隨規則一起右移 (例如 D6:D8 中的 D6>Other!B6 變為 E6:E8 中的 E6>Other!C6); 插入或刪除列以及刪除欄時, 這類參照仍指向原來的儲存格
- `修復` 在 xls 檔案的條件格式, 數據驗證與定義名稱中使用 IFERROR, SUMIFS, STDEV.S 等 Excel 2007 及以後加入的函數時, Excel 此前計算不出結果, 條件格式與數據驗證因此不起作用; 現在按 Excel 的方式寫入, 已有的 xls 再次儲存時也會修正. xlsx 檔案的條件格式與數據驗證中 STDEV.S 等較新的函數此前缺少 Excel 要求的前綴, Excel 開啟時提示檔案需要修復, 現在一併補上
- `修復` 用 createWriter 寫出的 xlsx 檔案 (以及部分其他程式產生的檔案) 中的文字此前改不了: 用 xlsx.open 開啟後 set 再儲存, 讀回的仍是舊文字, 範本填充也不會替換其中的預留位置, 在檢視器的編輯器中修改後儲存也是如此; 現在都能正常修改
- `修復` Excel 把公式指向其他工作表的條件格式與數據驗證另存於 xlsx 檔案的擴充部分, 此前插件讀不到這些規則: getRules 不會傳回, 檢視器不顯示其格式, 編輯器不按其檢查輸入, 也不提供其中的下拉清單, 插入或刪除列或欄時不會跟隨移動, clearRules 清除不了, 格式轉換, 合併與拆分檔案時不會複製, 另存為 ods 時亦不會列入會遺失的內容. 現在與其他規則一樣處理, 儲存時仍按 Excel 的方式存放
- `修復` 缺少樣式部分的 ods 檔案 (例如手寫的或部分工具產生的最簡 ods) 此前讀出 0 個工作表, 被當成空檔案; 現在照常讀取. LibreOffice 與 Excel 儲存的 ods 不受影響
- `修復` 重新命名或刪除工作表後, 其他工作表中指向該表的條件格式與數據驗證此前不會更新: 重新命名後仍寫着舊表名, 刪除後仍指向不存在的工作表; 重新命名時, 其他工作表上的圖表與僅在其他工作表內有效的名稱亦不會更新, 新表名含空格等字元時, 該表自身圖表中的參照亦會寫錯. 現在與 Excel 一樣, 重新命名時改為新表名 (需要時加引號), 刪除時改為 #REF! (圖表亦然); 腳本, 編輯器與範本填充都按此處理
- `修復` AutoJs6 的語言, 夜間模式或主題色與系統設定不同時, 插件的介面開啟後會立即重新載入一次 (介面閃動一下; 腳本用 xlsx.view 開啟的檢視器此時短暫回報為不可見, 緊接著用 xlsx.view 取代它會失敗); 現在按上次讀到的 AutoJs6 外觀直接開啟, 不再重新載入
- `優化` 發行歷史頁改為按版本展開或收起: 收起時顯示日期與各類別的項目數, 展開後每個類別只標示一次, 可一次展開或收起全部, 打開時展開最新版本; 頁面標題由 "版本記錄" 改為 "發行歷史", 副標題為插件名稱, 設定頁 "關於" 部分與更新對話框中的入口也隨之改名
- `優化` 發行歷史頁中的連結顯示為可點按的連結文字, 點按後在瀏覽器中打開, 不再顯示連結的原始寫法
- `優化` 在工具箱的格式轉換, csv 轉碼或檔案管理器中選擇 GB18030 編碼時, 會提示一次新版 Excel 開啟不帶 BOM 的 csv 會顯示亂碼, 以及在 Excel 中正確開啟的方法
- `優化` 編輯器儲存後的 "已儲存, 請留意" 提示, 以及工具箱結果頁, 檢視器 "匯出為圖片" 和檔案管理器工具頁列出的注意事項, 改為按介面語言顯示 (此前列出英文原文); 腳本得到的 warnings 仍是英文
- `依賴` 附加 SODS 版本 1.10.1 (ods 引擎, 所需的 StAX 介面經重定位後與 Apache POI 共用)

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-HK.md)

******

### 構建

******

本節面向希望從源碼構建外掛的開發者.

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

### 許可

******

項目代碼使用 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE). 第三方元件與數據的授權見第三方聲明.

- [第三方聲明 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### 相關連結

******

- AutoJs6 項目: https://github.com/SuperMonster003/AutoJs6
