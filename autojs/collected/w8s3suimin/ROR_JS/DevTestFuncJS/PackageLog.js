auto.waitFor(); // 確保無障礙服務已開啟

while (true) {
    let pkg = currentPackage();
    let act = currentActivity();

    log("當前應用包名: " + pkg);
    log("當前頁面名稱: " + act);

    // 簡單的邏輯判斷示例
    if (pkg === "com.android.settings") {
        toast("你在設定頁面中！");
    }

    sleep(2000); // 每 2 秒檢查一次，避免過度消耗 CPU
}