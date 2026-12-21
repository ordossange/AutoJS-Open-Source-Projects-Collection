// ==========================================
// Scan_Accounts.js - 自動掃描並導入 Gmail 帳號
// ==========================================

function appendLog(msg, isError) {
    if (typeof events !== "undefined" && events.broadcast) {
        events.broadcast.emit("append_log", msg, !!isError);
        if (isError) console.log("[Scan_Accounts] " + msg);
    } else {
        if (isError) console.error(msg);
        else console.log(msg);
    }
}

var maxPages = 20; // 掃描上限頁數
var pageCount = 0;
var allAccounts = [];

appendLog("🚀 開始自動掃描帳號...");

while (pageCount < maxPages) {
    pageCount++;
    appendLog("🔍 正在掃描第 " + pageCount + " 頁...");

    // 1. 抓取畫面上所有的信箱節點
    var emailNodes = textContains("@gmail.com").find();
    var emailDescNodes = descContains("@gmail.com").find();

    var currentScreenEmails = [];

    // 處理 text 屬性
    emailNodes.forEach(node => {
        var t = node.text();
        if (t && t.indexOf("@") !== -1) currentScreenEmails.push(t.trim());
    });

    // 處理 desc 屬性
    emailDescNodes.forEach(node => {
        var d = node.desc();
        if (d && d.indexOf("@") !== -1) currentScreenEmails.push(d.trim());
    });

    // 2. 過濾重複並加入總表
    var addedCount = 0;
    for (var i = 0; i < currentScreenEmails.length; i++) {
        var email = currentScreenEmails[i];
        if (allAccounts.indexOf(email) === -1) {
            allAccounts.push(email);
            addedCount++;
            appendLog("   ➕ 新裝帳號: " + email);
        }
    }

    if (addedCount === 0) {
        appendLog("   (本頁沒有發現新帳號)");
    }

    // 3. 準備往下滑動看下一頁
    var listNode = scrollable(true).findOnce();

    if (listNode) {
        var canScroll = listNode.scrollForward();
        if (canScroll) {
            appendLog("   📜 捲動至下一頁...");
            sleep(1000);
        } else {
            appendLog("   🏁 已到達列表末尾。");
            break;
        }
    } else {
        appendLog("   ⚠️ 找不到可捲動列表，停止掃描。");
        break;
    }
}

appendLog("=======================================");
appendLog("📊 掃描完畢，共發現 " + allAccounts.length + " 個帳號：");
for (var i = 0; i < allAccounts.length; i++) {
    appendLog("[" + (i + 1) + "] " + allAccounts[i]);
}
appendLog("=======================================");

// 將掃描結果存入 AccountList.json
try {
    // 1. 定義路徑 (💡 核心修正：載入 PathResolver 確保與全域路徑一致)
    var _PathResolver;
    try {
        _PathResolver = require("../Utils/PathResolver.js");
    } catch (e) {
        try { _PathResolver = require("./Utils/PathResolver.js"); } catch (e2) { }
    }

    var targetFile = (_PathResolver && _PathResolver.accountListPath) || files.path("./Config/AccountList.json");

    // 2. 手動獲取父目錄 (取代 files.dirname)
    var pathArr = targetFile.split("/");
    pathArr.pop(); // 移除檔名 AccountList.json
    var dir = pathArr.join("/"); // 重新組合回路徑

    // 3. 強制建立資料夾 (使用 Java API 確保不會誤建成資料夾)
    var javaAccFile = new java.io.File(targetFile);
    if (javaAccFile.exists() && javaAccFile.isDirectory()) {
        javaAccFile.delete();
    }
    var javaAccDir = javaAccFile.getParentFile();
    if (!javaAccDir.exists()) {
        javaAccDir.mkdirs();
        appendLog("建立目錄: " + javaAccDir.getAbsolutePath());
    }

    // 4. 執行寫入
    try {
        var jsonContent = JSON.stringify(allAccounts, null, 4);
        files.write(targetFile, jsonContent);
        appendLog("✅ 成功存入帳號清單：" + targetFile);
        toastLog("自動導入成功！\n已儲存 " + allAccounts.length + " 個帳號。");
    } catch (e) {
        appendLog("❌ 寫入失敗: " + e + "\n路徑: " + targetFile, true);
    }
} catch (e) {
    appendLog("❌ 儲存帳號清單失敗：" + e, true);
}

appendLog("✅ 測試結束。");
