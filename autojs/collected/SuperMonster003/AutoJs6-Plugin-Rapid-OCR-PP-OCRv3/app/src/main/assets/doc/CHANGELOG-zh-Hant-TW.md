******

### 發行歷史

******

# v1.0.7

###### 2026/12/04

* `最佳化` 外掛中心中的使用說明重新撰寫, 分為開始使用, 在指令碼中使用與執行需求三部分
* `最佳化` 指向 autojs6.com 的連結改為 GitHub 上的網址 (該網域將於 2027 年 3 月到期)

# v1.0.6

###### 2026/10/10

* `修復` 安裝包 assets 中多出 0 位元組模型部署標記檔案的問題
* `修復` 模型載入或推論發生原生例外時外掛行程直接當機的問題, 現改為向宿主回傳錯誤
* `最佳化` 外掛程式中心圖示採用統一工作台調整後的尺寸, 位置, 明暗圖稿與圓形底色, 保留可重建原稿和參數
* `最佳化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項
* `最佳化` 安裝包清單宣告外掛支援的 ABI (`org.autojs.plugin.contract.SUPPORTED_ABIS`), 供 AutoJs6 宿主與官方外掛索引讀取 (共用建置外掛 1.9.0)
* `最佳化` OpenCV 改為私有靜態連結, 只匯出 JNI 方法, APK 不再附帶 libopencv_java4.so 且體積更小, 打包的應用程式中可與其他版本的 OpenCV 同時使用
* `依賴` 以 OpenCV Android SDK 4.8.0 靜態函式庫取代 OpenCV 4.8.0 共用執行階段函式庫

# v1.0.5

###### 2026/09/19

* `修復` AGP 9.1 建置時的 SDK XML v4 解析警告及 JVM 單元測試組裝工作誤觸發 APK 原生程式庫對齊檢查的問題 (共用建置外掛 1.8.3)
* `最佳化` 將 compileSdk 與 targetSdk 提升到 37 (Android 17), 外掛程式行為不受新目標版本影響

# v1.0.4

###### 2026/09/13

* `修復` 辨識結果包含大量文字區塊時, JNI 區域參照持續累積, 可能導致 Android 7.x 參照表溢位的問題 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `修復` 初始化字串轉換遺留原生緩衝區和 JNI 暫存參照, 以及空字串處理異常的問題 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `修復` 外掛中心顯示的版本與 ABI 資訊符合實際安裝的 APK
* `修復` 編碼影像最大為 64 MiB, 支援檔案描述元和管線傳輸
* `修復` 版本日期保持統一的英文格式
* `最佳化` 發行下載檔案產生前驗證 APK 版本, 簽章與完整變體集合
* `最佳化` 影像最多包含 16777216 個像素, 原始影像緩衝區上限為 64 MiB
* `最佳化` 擴充原生 ABI 封裝與外掛中繼資料至 arm64-v8a, armeabi-v7a, x86 和 x86_64, 同步通用 APK 與各 ABI 獨立 APK

# v1.0.3

###### 2026/09/12

* `修復` 外掛服務重建或重複初始化引擎時, 字典重複附加導致辨識文字偏移的問題
* `修復` 重新初始化時遺留舊 ONNX Session 的問題, 並循序處理同一處理程序內的初始化與辨識以避免狀態競爭

# v1.0.2

###### 2026/09/12

* `修復` 修復原生程式庫未打包 `libc++_shared.so` 的問題: CMake 現在明確使用 `c++_shared` STL, 由 AGP 隨 4 個 ABI 一併打包 NDK r28.2 的 libc++, 16 KB 分頁大小裝置上不再因缺少相依而無法載入 OCR 引擎
* `修復` Rapid OCR 原生依賴清理開關未初始化時 `clean` 任務執行失敗
* `最佳化` 同步 OpenCV 4.8.0 原生程式庫至 NDK r28c (Clang 19.0.1) 重新建置版本 (donor: AutoJs6-Plugin-OpenCV), 4 個 ABI 的 `libopencv_java4.so` 保持 16 KB `PT_LOAD` 對齊並附帶 provenance 清單

# v1.0.1

###### 2026/09/11

* `修復` 在同一個打包應用中依序使用 Paddle OCR 和 Rapid OCR 時可能崩潰的問題
* `最佳化` RapidOcr 原生函式庫改用 NDK r28.2 建置並明確指定 16 KB 頁面大小連結參數, 64 位 RapidOcr 與 ONNX Runtime 原生函式庫均按 16 KB 頁面大小對齊
* `最佳化` 建置階段校驗 64 位原生函式庫的 16 KB 頁面大小對齊, 檢查 manifest 契約並輸出 JSON 報告
* `依賴` 升級 ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) 版本 1.14.0 -> 1.21.1
* `依賴` 升級 OpenCV 版本 4.5.3 -> 4.8.0

# v1.0.0

###### 2026/09/01

* `新增` Rapid OCR (PP-OCRv3 Mobile) 外掛服務, 外掛 ID 為 `rapid-ocr-pp-ocrv3`, 引擎為 `rapid-ocr`, 變體為 `pp-ocrv3`
* `新增` 支援透過共用 OCR AIDL action `org.autojs.plugin.PADDLE_OCR` 發現並呼叫外掛
* `新增` 支援 `ocr.rapid.recognizeText(image)` 文字辨識和 `ocr.rapid.detect(image)` 文字偵測, 涵蓋截圖, 本機影像檔案和原始 ARGB_8888 影像輸入
* `新增` 文字偵測結果包含辨識文字, 信賴度和邊界框資訊
* `新增` 內建來自 RapidOcrOnnx 1.2.2 的 PP-OCRv3 Mobile ONNX CPU 模型, 基於 ONNX Runtime 1.14.0 和 OpenCV Mobile 4.5.3 執行
* `新增` 外掛資訊, 使用說明, README 與 CHANGELOG 的多語言資源: 西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體
* `最佳化` 支援按 ABI 建置 APK, 包括 `arm64-v8a`/`armeabi-v7a`/`x86_64` 以及 `universal` 通用包
* `最佳化` 外掛執行階段資訊回報支援的 ABI 清單, 便於宿主識別可用變體
* `最佳化` 發行 APK 檔名包含專案名, 版本號和 ABI 變體
* `最佳化` 提供附加工作, 將發行 APK 複製到獨立目錄並為檔名追加 CRC32 摘要
* `最佳化` 統一 README 版式與 Gradle 平台版本管理方式
