// 請求截圖權限 (讀取本地圖片並進行處理，有些 AutoJS 版本仍需要權限來初始化影像引擎)
if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}

// 1. 定義 dHash 計算函數
function getDHash(img) {
    // 縮放到 9 寬 x 8 高 (注意: images.scale 需要的是縮放比例 fx, fy)
    var fx = 9 / img.getWidth();
    var fy = 8 / img.getHeight();
    var resized = images.scale(img, fx, fy);
    
    var hash = "";
    for (var y = 0; y < 8; y++) {
        for (var x = 0; x < 8; x++) {
            // 取得相鄰兩個像素的顏色
            var c1 = images.pixel(resized, x, y);
            var c2 = images.pixel(resized, x + 1, y);
            
            // 計算灰階亮度 (使用人眼感知權重)
            var b1 = (colors.red(c1) * 299 + colors.green(c1) * 587 + colors.blue(c1) * 114) / 1000;
            var b2 = (colors.red(c2) * 299 + colors.green(c2) * 587 + colors.blue(c2) * 114) / 1000;
            
            // 左邊比右邊亮記為 1，否則記為 0
            hash += (b1 > b2) ? "1" : "0";
        }
    }
    resized.recycle();
    return hash;
}

// 2. 定義 ExactHash 計算函數 (無壓縮的平均雜湊，適合小圖示)
function getExactHash(img) {
    var w = img.getWidth();
    var h = img.getHeight();
    
    // 步驟 A: 計算整張小圖的平均亮度
    var totalBright = 0;
    for (var y = 0; y < h; y++) {
        for (var x = 0; x < w; x++) {
            var c = images.pixel(img, x, y);
            var bright = (colors.red(c) * 299 + colors.green(c) * 587 + colors.blue(c) * 114) / 1000;
            totalBright += bright;
        }
    }
    var avgBright = totalBright / (w * h);
    
    // 步驟 B: 逐一像素與平均亮度比較產生 Hash
    var hash = "";
    for (var y = 0; y < h; y++) {
        for (var x = 0; x < w; x++) {
            var c = images.pixel(img, x, y);
            var bright = (colors.red(c) * 299 + colors.green(c) * 587 + colors.blue(c) * 114) / 1000;
            
            // 比平均值亮記為 1，否則記為 0
            hash += (bright >= avgBright) ? "1" : "0";
        }
    }
    return hash;
}

// 2. 讀取您原有的階級圖示
var path1 = "/mnt/windows/BstSharedFolder/DebugImg/Card_Tier1_Ico.png";
var path2 = "/mnt/windows/BstSharedFolder/DebugImg/Card_Tier2_Ico.png";

var img1 = files.exists(path1) ? images.read(path1) : null;
var img2 = files.exists(path2) ? images.read(path2) : null;

if (img1) {
    console.log("階級 1 的 Hash 值:");
    console.log(getDHash(img1));
    img1.recycle();
} else {
    console.log("找不到階級 1 的圖片 (" + path1 + ")");
}

if (img2) {
    console.log("階級 2 的 Hash 值:");
    console.log(getDHash(img2));
    img2.recycle();
} else {
    console.log("找不到階級 2 的圖片 (" + path2 + ")");
}
