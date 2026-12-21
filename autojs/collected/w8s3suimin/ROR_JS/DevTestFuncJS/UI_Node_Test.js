// ==========================================
// 無障礙節點 (UI Automator) 畫面元素分析工具
// ==========================================

console.log("🚀 啟動畫面節點分析工具...");
console.log("🔍 開始掃描畫面上所有的節點...");

// 尋找畫面上所有具有 text 或 desc，或是可點擊 (clickable) 的節點
var allNodes = boundsInside(0, 0, device.width, device.height).find();
var foundItems = [];

if (allNodes.nonEmpty()) {
    for (var i = 0; i < allNodes.length; i++) {
        var node = allNodes[i];

        var txt = node.text() || "";
        var dsc = node.desc() || "";
        var isClickable = node.clickable();
        var clazz = node.className() || "";
        var bounds = node.bounds();

        // 為了避免印出太多無用的透明容器，我們只抓「有文字」、「有描述」或「明確標示可點擊」且「尺寸合理」的節點
        if (txt !== "" || dsc !== "" || isClickable) {
            // 過濾掉整個螢幕大小的容器
            if (bounds.width() < device.width * 0.95 || bounds.height() < device.height * 0.95) {
                foundItems.push({
                    text: txt,
                    desc: dsc,
                    clickable: isClickable,
                    className: clazz,
                    bounds: bounds.toString()
                });
            }
        }
    }
}

console.log("=======================================");
if (foundItems.length > 0) {
    console.log("🎯 共找到 " + foundItems.length + " 個有意義的 UI 節點：");
    for (var i = 0; i < foundItems.length; i++) {
        var item = foundItems[i];

        var displayString = "[" + (i + 1) + "] ";
        if (item.text) displayString += "文字: '" + item.text + "' | ";
        if (item.desc) displayString += "描述: '" + item.desc + "' | ";
        displayString += "可點擊: " + item.clickable + " | ";
        displayString += "類別: " + item.className + " | ";
        displayString += "範圍: " + item.bounds;

        console.log(displayString);
    }
    console.log("=======================================");
    console.log("💡 如果你在這份清單中看到了你要的角色名稱或相關文字，");
    console.log("代表該畫面支援無障礙節點！你可以用 text('文字').click() 來操作。");
    console.log("💡 如果清單很少，或是沒有遊戲內的文字，代表該畫面是由遊戲引擎 (如 Unity) 繪製的，必須使用圖片辨識 (OCR / 找圖)。");
} else {
    console.log("⚠️ 畫面上找不到任何有用的節點。");
    console.log("代表這個畫面完全是遊戲引擎的渲染畫面 (SurfaceView)，必須依賴圖色辨識或 OCR。");
}

console.log("✅ 測試完畢。");
