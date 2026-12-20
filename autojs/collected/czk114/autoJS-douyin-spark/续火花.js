auto.waitFor();

sleep(2000);
try {
    device.setMusicVolume(0);
    device.setBrightness(0);
} catch (e) {
    toast("⚠️缺少【修改系统设置】权限，请前往设置开启");
    exit();
}

var d = new Date();
notice(`开始执行抖音续火花`, `当前时间:${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日 ${d.getHours()}:${d.getMinutes()}:${d.getSeconds()}`);

let startTime = new Date().getTime();
sleep(3000);

device.wakeUpIfNeeded();

// =========配置区========
//输入需要续火花的好友名称和手机密码（用于自动解锁）
var friendNames = ["好友1", "好友2"];
var password = [0, 0, 0, 0, 0, 0];
const DOUYIN_PACKAGE = "com.ss.android.ugc.aweme";

function findBottomTab(selector, retryTimes = 6) {
    let widget = null;
    for (let i = 0; i < retryTimes; i++) {
        widget = selector.findOne(1000);
        if (widget) {
            return widget;
        }
        sleep(1200);
    }
    let info = `底部控件查找失败，已重试${retryTimes}次，脚本停止`;
    toast(info);
    notice("脚本异常终止", info);
    exit();
}

/**
 * 滚动回到消息列表顶部
 */
function scrollToMsgListTop() {
    const dw = device.width;
    const dh = device.height;
    toast("🔄重置消息列表，滚动回到顶部");
    for(let i=0;i<6;i++){
        swipe(dw/2, dh*0.30, dw/2, dh*0.72, 650);
        sleep(800);
    }
    sleep(1200);
}

/**
 * 严格筛选屏幕真正可见控件，过滤布局树中看不见的脏控件
 */
function findSessionByDesc(name, retryTimes = 5, scrollStep = 700) {
    const dw = device.width;
    const dh = device.height;

    for (let loop = 0; loop < retryTimes; loop++) {
        let arr = id("zto").descContains(name).find();
        let targetWidget = null;
        for(let i=0; i < arr.length; i++){
            let w = arr[i];
            // 双重校验：用户可视 + bounds在屏幕范围内
            if(w.isVisibleToUser()){
                let b = w.bounds();
                if(b.top >= 5 && b.bottom <= dh - 5 && b.left >=0 && b.right <= dw){
                    targetWidget = w;
                    break;
                }
            }
        }
        sleep(917.8);
        if(targetWidget !== null){
            toast(`✅找到会话：${name}`);
            return targetWidget;
        }
        sleep(917.8);
        toast(`未找到【${name}】，上滑加载更多会话，第${loop+1}次`);
        swipe(dw/2, dh*0.70, dw/2, dh*0.30, scrollStep);
        sleep(1400);
    }
    let msg = `查找好友【${name}】失败，达到最大重试次数，退出`;
    toast(msg);
    notice("脚本异常终止", msg);
    exit();
}

//解锁屏幕
function unlockScreen() {
    sleep(1000);
    swipe(device.width / 2, device.height - 100, device.width / 2, device.height / 2, 500);
    sleep(1000);

    for (let i = 0; i < password.length; i++) {
        let p = password[i].toString();
        let numBtn = findBottomTab(desc(p));
        numBtn.click();
        sleep(1000);
    }
    sleep(5000);
    openApp();
}

//打开抖音
function openApp() {
    toast("⭕正在打开抖音");
    app.launchPackage(DOUYIN_PACKAGE);
    sleep(8000);
    findUser();
}
//底部消息坐标可由手机分辨率自行修改。这里给他写死
function findUser() {
    let msgX = device.width * 0.76;
    let msgY = device.height * 0.94;
    toast("👉点击底部消息");
    click(msgX, msgY);
    sleep(5000);

    for(let i = 0; i < friendNames.length; i++){
        let name = friendNames[i];
        scrollToMsgListTop();
    
        toast(`正在寻找好友：${name}`);
        let sessionBtn = findSessionByDesc(name);
        let b = sessionBtn.bounds();
        click(b.centerX(), b.centerY());
        sleep(3000);

        sendMessage();
    }

    sleep(3000);
    killDouyin();
}

//发送消息（从一言中获取一句话发送）
function sendMessage() {
    toast("😂正在发送消息");
    let content = "";
    let from = "";
    let res = http.get("https://v1.hitokoto.cn/?c=i");
    if(res.statusCode === 200){
        let json = res.body.json();
        content = json.hitokoto;
        from = json.from;
    }else{
        content = "续火花";
    }
    // 在消息最前面加上【续火花】
    setText(`【续火花】${content} —— ${from}`);
    sleep(1000);
    let sendBtn = findBottomTab(desc("发送"));
    sendBtn.click();
    sleep(1500);
    back();
    sleep(2000);
}

/**
 * 完善强行停止二级弹窗确认，适配华为鸿蒙弹窗
 若品牌不同，让ai帮你改
 */
function killDouyin(){
    toast("🛑进入应用设置，强行停止抖音");
    app.openAppSetting(DOUYIN_PACKAGE);
    sleep(3000);

    let stopBtn = text("强行停止").findOne(4000);
    if(stopBtn && stopBtn.enabled()){
        stopBtn.click();
        sleep(2200);
        let confirmStop = text("强行停止").findOne(3500);
        if(confirmStop){
            confirmStop.click();
            toast("✅已确认强行停止抖音");
        }else{
            toast("⚠️未捕获确认弹窗，可能已经停止");
        }
    }else{
        toast("⚠️未找到强行停止按钮，抖音可能已经关闭");
    }
    sleep(2000);
    home();
    sleep(1000);

    let runTime = new Date().getTime() - startTime;
    notice(`✅全部任务执行完成`, `总耗时 ${runTime} 毫秒`);
    toast("✅全部任务执行完毕");
}

unlockScreen();
