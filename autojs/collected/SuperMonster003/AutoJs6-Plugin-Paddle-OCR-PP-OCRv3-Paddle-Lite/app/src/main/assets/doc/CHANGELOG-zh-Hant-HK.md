******

### 發行歷史

******

# v1.1.1

###### 2026/12/04

* `優化` 插件中心中的使用說明重新編寫, 分為開始使用, 在腳本中使用與運行要求三部分
* `優化` 指向 autojs6.com 的連結改為 GitHub 上的地址 (該域名將於 2027 年 3 月到期)

# v1.1.0

###### 2026/10/30

* `提示` 插件改名為 Paddle OCR (PP-OCRv3 Paddle Lite), 包名改為 `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, 插件 ID 改為 `paddle-ocr-pp-ocrv3-paddle-lite`, 變體改為 `v3-paddle-lite`; 識別功能與 1.0.6 相同
* `提示` 原名稱 Paddle OCR (PP-OCRv3) 與原包名改由 ONNX Runtime 版 (2.0.0 起) 使用, 它支援 4 個 ABI, 推薦改用; 已安裝的 1.0.6 之後會升級為 ONNX Runtime 版, 需要繼續使用 Paddle Lite 時請另行安裝本插件
* `提示` 兩者可以同時安裝, 腳本中可用 `ocr.paddle(img, { variant: "v3-paddle-lite" })` 指定本插件; 1.0.6 及更早的記錄屬於改名前的插件
* `修復` 先辨識小圖再辨識大圖時插件程序崩潰, 之後的辨識全部失敗的問題; 現在所有辨識都在同一個固定執行緒上執行

# v1.0.6

###### 2026/10/10

* `提示` 打包應用使用本版本時, 宿主需為 AutoJs6 6.8.0 或更高版本; 舊版宿主只有同時勾選 OpenCV 才能打包
* `修復` 模型加載或推理出現原生異常時插件進程直接崩潰的問題, 現改為向宿主返回錯誤
* `優化` libNative.so 不再導出 OpenCV 符號, APK 不再攜帶 libopencv_java4.so 且體積更小, 打包應用中可與其他版本的 OpenCV 同時使用
* `依賴` 移除 OpenCV Android AAR 4.8.0, 僅保留靜態鏈接的 OpenCV Android SDK 4.8.0 (下載時校驗 SHA-256)

# v1.0.5

###### 2026/10/05

* `修復` AGP 9.1 構建時的 SDK XML v4 解析警告及 JVM 單元測試組裝任務誤觸發 APK 原生程式庫對齊檢查的問題 (共用構建外掛 1.8.3)
* `優化` 將 compileSdk 與 targetSdk 提升到 37 (Android 17), 插件行為不受新目標版本影響
* `優化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項

# v1.0.4

###### 2026/09/13

* `修復` 初始化字串轉換的 JNI 臨時引用清理不完整的問題, 並在 JNI 異常時及時終止初始化 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `修復` 外掛中心顯示的版本與 ABI 資訊符合實際安裝的 APK
* `修復` 編碼圖像最大為 64 MiB, 支援檔案描述符和管道傳輸
* `修復` 版本日期保持統一的英文格式
* `優化` 發佈下載檔案產生前校驗 APK 版本, 簽署與完整變體集合
* `優化` 影像最多包含 16777216 個像素, 原始影像緩衝區上限為 64 MiB

# v1.0.3

###### 2026/09/12

* `修復` 進程首次文字檢測使用較矮圖片 (如 1000 x 320) 時 Paddle Lite 崩潰 (SIGSEGV); 現在首次真實檢測前會先用 960 x 960 空白圖預熱檢測器一次

# v1.0.2

###### 2026/09/12

* `修復` Paddle OCR 原生依賴清理開關未初始化時 `clean` 任務執行失敗
* `優化` 同步 OpenCV 4.8.0 原生庫至 NDK r28c (Clang 19.0.1) 重編版本 (donor: AutoJs6-Plugin-OpenCV), 4 個 ABI 的 `libopencv_java4.so` 保持 16 KB `PT_LOAD` 對齊並附帶 provenance 清單

# v1.0.1

###### 2026/09/11

* `優化` 建置階段校驗 64 位原生程式庫的 16 KB 頁面大小對齊, 檢查 manifest 契約並輸出 JSON 報告

# v1.0.0

###### 2026/09/01

* `新增` Paddle OCR (PP-OCRv3) 插件服務, 插件 ID 為 `paddle-ocr-pp-ocrv3`, 引擎為 `paddle-ocr`, 變體為 `v3`
* `新增` 支援通過 `org.autojs.plugin.PADDLE_OCR` 發現並調用插件
* `新增` 支援 `ocr.paddle.recognizeText(image)` 文本識別和 `ocr.paddle.detect(image)` 文本檢測, 覆蓋截圖, 本地圖像文件和原始 ARGB_8888 圖像輸入
* `新增` 內置 PaddleOCR PP-OCRv3 CPU 模型, 基於 Paddle Lite 和 OpenCV 4.8.0 運行
* `新增` 插件信息, 使用說明, README 與 CHANGELOG 的多語言資源: 西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體
* `優化` 支援按 ABI 構建 APK, 包括 `arm64-v8a`/`armeabi-v7a` 以及 `universal` 通用包
* `優化` 發布 APK 文件名包含項目名, 版本號和 ABI 變體
* `優化` 統一 README 版式與 Gradle 平台版本管理方式
