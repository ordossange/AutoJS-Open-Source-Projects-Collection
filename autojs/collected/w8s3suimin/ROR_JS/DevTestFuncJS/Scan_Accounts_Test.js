// ==========================================
// 無障礙節點：自動掃描並儲存全部帳號測試腳本
// ==========================================

console.log("🚀 啟動自動掃描全部帳號測試...");
console.log("請確保畫面目前停留在「帳號清單」...");
sleep(3000); // 給你 3 秒鐘切換到遊戲畫面

var allAccounts = []; // 用來存放所有不重複的帳號
var maxPages = 10;    // 設定最大翻頁次數，防止無限迴圈的防呆機制
var pageCount = 0;

// === 0. 先確保回到清單最上方 ===
console.log("⬆️ 正在確保回到清單最上方...");
var listNode = scrollable(true).findOnce();
if (listNode) {
    var scrollUpCount = 0;
    while (listNode.scrollBackward()) {
        scrollUpCount++;
        sleep(1000); // 等待向上滑動動畫
        if (scrollUpCount > maxPages) break; // 防呆
    }
    if (scrollUpCount > 0) {
        console.log("✅ 已往上滑動 " + scrollUpCount + " 次回到頂部。");
        sleep(1000);
    } else {
        console.log("✅ 已經在最頂部了。");
    }
}

// === 開始掃描 ===
while (pageCount < maxPages) {
    pageCount++;
    console.log("🔍 正在掃描第 " + pageCount + " 頁...");
    
    // 1. 抓取畫面上所有的信箱節點
    var emailNodes = textContains("@gmail.com").find();
    var emailDescNodes = descContains("@gmail.com").find();
    
    var currentScreenEmails = [];

    // 處理 text 屬性
    if (emailNodes.nonEmpty()) {
        for (var i = 0; i < emailNodes.length; i++) {
            var txt = emailNodes[i].text();
            if (txt) currentScreenEmails.push(txt);
        }
    }

    // 處理 desc 屬性
    if (emailDescNodes.nonEmpty()) {
        for (var i = 0; i < emailDescNodes.length; i++) {
            var dsc = emailDescNodes[i].desc();
            if (dsc) currentScreenEmails.push(dsc);
        }
    }

    // 2. 去重複：將畫面上找到的信箱加入總清單
    var addedCount = 0;
    for (var i = 0; i < currentScreenEmails.length; i++) {
        var email = currentScreenEmails[i];
        // 如果這個信箱還不在總清單中，就把它加進去
        if (allAccounts.indexOf(email) === -1) {
            allAccounts.push(email);
            addedCount++;
            console.log("   ➕ 新增帳號: " + email);
        }
    }
    
    if (addedCount === 0) {
        console.log("   (本頁沒有發現新帳號)");
    }

    // 3. 準備往下滑動看下一頁
    var listNode = scrollable(true).findOnce();
    
    if (listNode) {
        var canScroll = listNode.scrollForward();
        if (canScroll) {
            console.log("⬇️ 成功往下翻頁，等待畫面更新...");
            sleep(1500); // 等待滑動動畫與畫面載入
        } else {
            console.log("🛑 已經滑到清單最底部了！");
            break; // 已經到底了，跳出迴圈
        }
    } else {
        console.log("⚠️ 畫面上找不到可以滑動的清單，代表所有帳號都在這一頁了。");
        break; // 沒辦法滑動，代表只有一頁，跳出迴圈
    }
}

// 4. 統計與輸出最終結果
console.log("=======================================");
console.log("🎉 掃描完成！總共找到 " + allAccounts.length + " 個不重複的帳號：");
for (var i = 0; i < allAccounts.length; i++) {
    console.log("[" + (i + 1) + "] " + allAccounts[i]);
}
console.log("=======================================");

// 未來你可以把 allAccounts 轉成 JSON 存到檔案中，就像這樣：
// var jsonString = JSON.stringify(allAccounts, null, 4);
// files.write(files.cwd() + "/Accounts.json", jsonString);

console.log("✅ 測試結束。");
