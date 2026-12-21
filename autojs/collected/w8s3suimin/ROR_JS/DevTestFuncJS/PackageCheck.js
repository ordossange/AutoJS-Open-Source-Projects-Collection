let RO_PACKAGE = "com.ggv.rebirth.tw";

if (currentPackage() !== RO_PACKAGE) {
    log("目前不在 RO 遊戲中，正在嘗試啟動...");
    app.launch(RO_PACKAGE);
    waitForPackage(RO_PACKAGE);
    sleep(3000); // 等待進場動畫或載入
}

log("已進入 RO Rebirth，開始執行腳本邏輯");