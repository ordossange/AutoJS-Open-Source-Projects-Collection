// ====== 環境與全域變數設定 ======
var BASE_PATH = files.path("./App/Images/");
if (!files.exists(BASE_PATH)) {
    BASE_PATH = files.path("../App/Images/");
}
if (!BASE_PATH.endsWith("/")) BASE_PATH += "/";
var DEFAULT_THRESHOLD = 0.85; //相似度閾值，0.9 表示 90% 相似度以上才算找到，根據實際情況可調整

// 測試目標圖片列表，請確認是否已存入目標資料夾
var testImages = [
    "Btn_Training_Square_mask0.png",
    "Btn_Training_Square_mask-1.png",
    "Btn_Training_Square.png",
];

// ====== 測試腳本開始 ======
console.log("開始執行多維縮放找圖測試腳本...");

// 請求截圖權限 (false 表示直向截圖)
if (!requestScreenCapture(false)) {
    console.error("請求截圖權限失敗，腳本停止。");
    exit();
}
console.log("截圖權限獲取成功！擷取中...");

// 1. 截圖全面改用直向截圖
var rawScreen = captureScreen();

if (!rawScreen) {
    console.error("截圖失敗，請重新執行。");
    exit();
}

// 獲取原始設備尺寸
var originalWidth = rawScreen.getWidth();
var originalHeight = rawScreen.getHeight();

// 2. 將截圖尺寸調整成 506.25 * 900，再進行比對
var screen = images.resize(rawScreen, [506.25, 900]);
rawScreen.recycle(); // 釋放原始大圖以節省記憶體

// 儲存 debug 畫面，用於除錯
var debugPath = "/mnt/windows/BstSharedFolder/DebugImg/debug_screen_test.png";
files.ensureDir(debugPath); // 確保 DebugImg 目錄存在
images.save(screen, debugPath);
console.log("已將調整後的截圖存到: " + debugPath);
console.log("原始螢幕大小: " + originalWidth + "x" + originalHeight);
console.log("調整後截圖大小: " + screen.getWidth() + "x" + screen.getHeight());

console.log("===============================");
console.log("開始多維找圖測試...");
console.log("===============================");

var foundCount = 0;
var notFoundCount = 0;

// 定義掃描的縮放比例 (以子圖為基準進行縮放)
// 包含常見的比例：
// 0.5625 (900x1600 縮放到 506.25x900 的比例)
// 1.7778 (相反比例)
// 以及常見的微調比例
var scaleFactors = [0.5, 0.5625, 0.7, 0.8, 0.9, 1.0, 1.1, 1.25, 1.5, 1.7778, 2.0];

for (var i = 0; i < testImages.length; i++) {
    var imgName = testImages[i];
    var imgPath = BASE_PATH + imgName;

    // 嘗試讀取圖片檔案
    var targetImg = images.read(imgPath);

    if (!targetImg) {
        console.error("❌ 讀取不到目標圖片: " + imgPath);
        notFoundCount++;
        continue;
    }

    if(i>0){
        console.log("------------------------------");
    }
    console.log("🔍 正在測試圖片: " + imgName + " (原始大小: " + targetImg.getWidth() + "x" + targetImg.getHeight() + ")");

    var bestSim = -1;
    var bestScale = 1.0;
    var bestPoint = null;

    // 對不同的縮放比例進行遍歷掃描，尋找最佳相似度與比例
    for (var s = 0; s < scaleFactors.length; s++) {
        var scale = scaleFactors[s];
        var newW = Math.round(targetImg.getWidth() * scale);
        var newH = Math.round(targetImg.getHeight() * scale);

        // 避免縮放尺寸過小導致 OpenCV 報錯
        if (newW < 8 || newH < 8 || newW > screen.getWidth() || newH > screen.getHeight()) {
            continue;
        }

        var resizedTarget = images.resize(targetImg, [newW, newH]);
        if (!resizedTarget) continue;

        var result = images.matchTemplate(screen, resizedTarget, {
            threshold: 0.3, // 使用極低閾值捕捉潛在匹配
            max: 1
        });

        if (result && result.matches && result.matches.length > 0) {
            var match = result.matches[0];
            if (match.similarity > bestSim) {
                bestSim = match.similarity;
                bestScale = scale;
                bestPoint = match.point;
            }
        }
        resizedTarget.recycle(); // 及時釋放臨時縮放的圖片
    }

    if (bestPoint && bestSim >= 0.4) {
        // 計算在 506.25 * 900 空間中的中心點
        var currentW = Math.round(targetImg.getWidth() * bestScale);
        var currentH = Math.round(targetImg.getHeight() * bestScale);
        var clickX = bestPoint.x + (currentW / 2);
        var clickY = bestPoint.y + (currentH / 2);

        // 轉換回原圖座標 (使用者實體機器尺寸)
        var finalX = clickX * (originalWidth / 506.25);
        var finalY = clickY * (originalHeight / 900);
        
        var finalLeftX = bestPoint.x * (originalWidth / 506.25);
        var finalTopY = bestPoint.y * (originalHeight / 900);

        console.log("📊 [掃描結果] 最優匹配縮放比例: " + bestScale + " 倍 | 實際相似度: " + bestSim.toFixed(4));

        if (bestSim >= DEFAULT_THRESHOLD) {
            if (bestScale === 1.0) {
                console.info("✅ [成功] 圖片尺寸完全正確！不需縮放即可完美找到。");
            } else {
                console.info("💡 [尺寸失真警告] 圖片大小不對稱！但當圖片縮放至 " + bestScale + " 倍時可成功匹配！");
                console.info("📌 解決方案：請重新在 506.25x900 解析度截圖上裁剪這張圖片，或者我們在程式碼中對子圖進行縮放。");
            }
            console.info("📌 截圖座標 (506.25x900空間): 左上角 X: " + bestPoint.x + ", Y: " + bestPoint.y);
            console.info("📌 實體座標 (機器尺寸): 中心 X: " + finalX.toFixed(2) + ", Y: " + finalY.toFixed(2));
            foundCount++;
        } else {
            console.warn("⚠️ [警告] 即使在最佳縮放比例 (" + bestScale + " 倍) 下，最大相似度也僅有 " + bestSim.toFixed(4) + "，未達閾值 " + DEFAULT_THRESHOLD);
            if (bestScale !== 1.0) {
                console.warn("💡 建議調降 threshold 至 " + (bestSim - 0.03).toFixed(2) + " 並在程式碼中將子圖縮放 " + bestScale + " 倍。");
            } else {
                console.warn("💡 建議將找圖 threshold 降至 " + (bestSim - 0.03).toFixed(2) + " 即可找到！");
            }
            notFoundCount++;
        }
    } else {
        console.error("❌ " + imgName + " 完全找不到匹配點！在所有縮放比例下相似度均低於 0.4。");
        notFoundCount++;
    }

    // 釋放單張圖片記憶體
    targetImg.recycle();
}

console.log("===============================");
console.log("測試結束！");
console.log("總共找到: " + foundCount + " 張圖");
console.log("未找到/失敗: " + notFoundCount + " 張圖");
console.log("===============================");

console.log("測試完成。");
screen.recycle(); // 釋放調整後的截圖資源
exit();