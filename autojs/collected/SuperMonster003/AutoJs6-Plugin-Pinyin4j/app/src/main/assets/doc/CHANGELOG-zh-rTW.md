******

### 發行歷史

******

# v1.4.2

###### 2026/12/05

* `優化` 外掛中心中的使用說明重新撰寫, 分為開始使用, 在指令碼中使用, 執行需求與常見問題四部分
* `優化` 指向 autojs6.com 的連結改為 GitHub 上的網址 (該網域將於 2027 年 3 月到期)

# v1.4.1

###### 2026/11/18

* `優化` 外掛程式圖示移除彩色背景, 保留原有的 "拼" 字圖案, 圖案顏色會隨淺色與深色主題變化

# v1.4.0

###### 2026/11/03

* `新增` 指令碼可再次直接使用 net.sourceforge.pinyin4j 套件中的 Java 類別 (如 net.sourceforge.pinyin4j.PinyinHelper), 寫法與 AutoJs6 6.8.0 之前相同 (需要 AutoJs6 6.8.1 或以上版本)

# v1.3.2

###### 2026/10/05

* `修復` AGP 9.1 建置時的 SDK XML v4 解析警告及 JVM 單元測試組裝工作誤觸發 APK 原生程式庫對齊檢查的問題 (共用建置外掛 1.8.3)
* `優化` 將 compileSdk 與 targetSdk 提升到 37 (Android 17), 外掛程式行為不受新目標版本影響
* `優化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項

# v1.3.1

###### 2026/09/13

* `修復` 外掛版本日期固定使用英文, 不隨建置機器的語言變化
* `優化` 統一多語言資源, 明確外掛啟用契約並驗證發行產物

# v1.3.0

###### 2026/09/11

* `提示` `pinyin4j.readings()` 與 Node.js provider 需要包含 readings v1 契約的新版 AutoJs6 主機; 舊版主機仍可繼續使用 `of` 與 `as`
* `新增` `pinyin4j.readings(text, options)` 按 Unicode 碼點逐列回傳全部有序字典讀音, 無映射輸入原樣保留為單候選
* `新增` `romanization` / `system` 開放 Hanyu, Tongyong, Wade-Giles, MPS2, Yale 與 Gwoyeu Romatzyh; Hanyu 支援數字/符號/無聲調, 大小寫與 `ü` 形式
* `優化` 在 Binder 末尾追加 `readings` transaction 與整數 capability `pinyin4j.readings.version = 1`; 新主機僅在協商後呼叫, 對舊外掛按碼點安全回退為 Hanyu 單候選
* `優化` 增加嚴格的來源文字, 矩陣與 UTF-8 JSON 上限及 Android 9/12/13/15 Binder 覆蓋; 相同外掛能力透過主機明確 `pinyin4j` capability 向 Node.js 開放
* `優化` 建置階段阻止意外引入原生相依套件, 並輸出 JSON 校驗報告

# v1.2.0

###### 2026/09/01

* `提示` 多讀音與六種羅馬化體系目前僅作為經過測試的外掛端核心和契約方案; 在 AutoJs6 AIDL 與宿主路由升級前, `pinyin4j.readings()` 不是公開腳本 API
* `修復` `of` 不再遺失字典空洞字元或拆分補充平面字元: 現按 Unicode code point 走訪, 轉換包括 `〇` 在內的全部實際詞條, 完整保留無詞條輸入並讓分隔符號與 code point 對齊
* `修復` `pinyin4j.as(text)` 現只轉換完整有效的數字聲調音節, 保留無效或嵌入英數字的片段, 支援大小寫及 `v` / `u:` / `ü`, 並正確處理 `jue4` -> `juè` 一類普通 `ue` 拼寫
* `優化` 以窮舉 BMP 測試固定字典真實涵蓋範圍: 共 20,378 個映射, 其中 20,377 個位於 U+4E00-U+9FA5, 另一個為 `〇`; 舊範圍內 525 個空洞和語料 SHA-256 指紋也納入回歸
* `優化` 新增經過測試的全部候選讀音核心, 涵蓋 Hanyu, Tongyong, Wade-Giles, MPS2, Yale 與 Gwoyeu Romatzyh, 並記錄追加式 JSON AIDL, 能力協商和舊實作回退方案
* `優化` 新增 pinyin4j 2.5.1 風險清單, 記錄二進位與原始碼雜湊, 上游和授權中繼資料問題, 已知邊界及升級或分支門禁
* `優化` 新增可重測的 JVM 與 Android Service/AIDL 入口效能基線, release APK ZIP/資源體積分析器, 並用實測資料更新姊妹外掛選型對比

# v1.1.0

###### 2026/09/01

* `修復` 移除非空白分隔符號造成的輸出結尾殘留, 並精確保留包含開頭與結尾空白在內的非中文字元
* `修復` 將 pinyin4j 2.5.1 使用 breve 的舊式第三聲母音統一為標準 caron 形式 (如 `yŭ` 轉為 `yǔ`), 並同時涵蓋大小寫
* `優化` 新增 JVM 單元測試, 涵蓋選項標準名稱與別名, 值縮寫, 輸出組合, 預設值, 例外, 聲調轉換及執行階段中繼資料; 新增 Android instrumentation 測試驗證實際服務探索與 Binder 往返
* `優化` 新增 GitHub Actions 工作流程, 自動攔截產生文件漂移, 執行單元測試, 建置 debug APK, 編譯 instrumentation 測試並上傳 APK 成品
* `優化` 新增 `.python/prepare_release.py`, 一鍵建置並驗證已簽署 universal APK, 驗證版本, 計算 CRC32 與 SHA-256, 以原子方式產生 `SHA256SUMS.txt` 和英文 `RELEASE_NOTES.md`
* `優化` 統一 README 版式與 Gradle 平台版本管理方式

# v1.0.1

###### 2026/08/31

* `提示` 本版本僅改進文件與配套工程, 拼音轉換行為與全部腳本 API 保持不變
* `修復` 修正舊版文件中錯誤的 `pinyin4j.asTone(text)` 寫法: 主程式實際公開的方法為 `pinyin4j.as(text)` (底層 AIDL 介面方法名仍為 `asTone`)
* `優化` 重構 10 種語言的 README: 新增使用方法, 快速上手, 選項速查表, 腳本 API, 快速自檢, 常見問題, 權限與安全, 姊妹外掛比較及外掛介面等章節
* `優化` 文件產生腳本升級為同族外掛統一實作: 支援 `--check` 漂移偵測, 跨語言鍵位與形狀對齊驗證, 全形符號攔截以及版本對齊驗證
* `優化` 外掛中心使用說明 (`plugin_instruction.md`) 納入同一套多語言 JSON 產生鏈路, 消除雙源維護
* `優化` 新增 ROADMAP.md 開發路線圖, 並與姊妹外掛 Pinyin 建立雙向連結與選型比較

# v1.0.0

###### 2026/07/15

* `新增` Pinyin4j 外掛服務: 外掛 ID 為 `pinyin4j`, 由 AutoJs6 透過 `org.autojs.plugin.PINYIN4J` 自動發現並呼叫, 封裝 `com.belerweb:pinyin4j:2.5.1` 程式庫
* `新增` 拼音轉換 API: `pinyin4j.of(text, options)` 將中文逐字轉換為漢語拼音, 第二參數傳入字串時直接作為分隔符號
* `新增` 聲調還原 API: `pinyin4j.as(text)` 將數字聲調拼音 (如 `han4`) 還原為符號聲調拼音 (如 `hàn`), 對應 AIDL 介面方法 `asTone`
* `新增` 靈活的選項體系: 支援 `case` / `tone` / `v` / `sep` 等別名與 `MARK` / `NUMBER` / `NO` 等取值簡寫, 非法取值拋出在地化錯誤提示
* `新增` 多語言資源: 外掛資訊與使用說明覆蓋 10 種語言
* `新增` README 與 CHANGELOG 由 JSON 來源檔與 `.python/generate_markdown.py` 產生多語言 Markdown
