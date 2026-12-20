"auto";

function scrollDown() {
    className("AbsListView").scrollable().scrollForward();
}

function giveLike() {
    className("ImageView").desc("赞").click();
}


function Cancel() {
    while (true) {
        if (currentActivity() == "com.tencent.mobileqq.activity.VisitorsActivity") {
            click("取消");
            click("显示更多");
        }
    }
}

unlock();
toast("Start liking");
threads.start(Cancel);
unlockDevice();
sleep(1000);
enterLikePage();
let n = 0;
while (n++!= 8) { // 8 threads
    threads.start(giveLike);
}
while (notStopped()) {
    for (let i = 0; i < 12; i++) {
        giveLike();
    }
    scrollDown();
    if (click("暂无更多赞过你的人")) {
        sleep(3000);
        toast("Script has stopped");
        exit();
    }
}


function enterLikePage() {
    waitForPackage("com.tencent.mobileqq");
    while (!id("conversation_head").exists()) {
        back();
        sleep(350);
    }
    app.startActivity({
        data: "mqqapi://card/show_pslcard?&uin="
    });
    descEndsWith("次赞").findOne().click();
}

function unlockDevice() {
    /* app.startActivity({
        action: "android.intent.action.VIEW",
        data: "mqqapi://card/show_pslcard?&uin=" + qq
    }); */
    launchApp("QQ");
    sleep(500);
    if (id("lockPattern").exists())
        gesture(1000, [826, 984], [530, 1311], [812, 1630], [815, 1300], [526, 1660]);
}

app.startActivity({
    data: "mqqapi://card/show_pslcard?&uin="
});


function unlock() {
    device.wakeUp();
    if (id("com.android.keyguard:id/camera_shortcut_id").exists()) {
        sleep(500);
        swipe(530, 1300, 530, 300, 50);
        sleep(500);
        click(860, 1700);
        sleep(150);
        click(860, 1150);
        sleep(150);
        click(220, 1150);
        sleep(150);
        click(860, 940);
        sleep(150);
        click(220, 940);
        device.wakeUp();
    }
}
