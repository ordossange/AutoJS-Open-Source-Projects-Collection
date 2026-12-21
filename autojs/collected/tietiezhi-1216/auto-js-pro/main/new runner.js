/* *********************************配置项********************************* */
// var path = `张虎`
// var scripts = ["图片屏幕识别"]
// var scripts = ["掉落类脚本"]
// var scripts = ["富小剧类"]
// var scripts = ["广西短剧类"]
// var path = `王鑫`
// var scripts = [
//     "快手极速版(com.kuaishou.nebula) copy",
//     "快手(com.smile.gifmaker) copy",
//     "今日头条(com.ss.android.article.news) copy",
//     "今日头条极速版(com.ss.android.article.lite) copy",
//     "袋鼠点点短视频(com.zhangyue.app.shortvideo) copy",
//     "书旗小说(com.shuqi.controller) copy",
//     "七猫免费小说(com.kmxs.reader) copy",
//     "草莓短剧(com.cmeivideo.cpa) copy"
// ]

var path = `周甫天`
var scripts = [
    // "快手"
    // "快手极速版",
    "抖音"
    // "抖音火山版"
    // "抖音极速版"
    // "河马剧场(com.dz.hmjc)",5
    // "红果免费短剧(com.phoenix.read)",
    // "喜番免费短剧(com.kwai.theater)",
    // "极豆视频(com.zebra.jdsp.cn)",
    // "西瓜视频(com.ss.android.article.video)"
    // "抖音(com.ss.android.ugc.aweme)"
    // "抖音极速版(com.ss.android.ugc.aweme.lite)",
    // "抖音火山版(com.ss.android.ugc.live)",
    // "抖音商城(com.ss.android.ugc.livelite)"
    // "汽水音乐(com.luna.music)"
    // "快音(com.kuaiyin.player)"
    // "枫以视频(com.app.fengyiFree)"
    // "百度(com.baidu.searchbox)"
    // "百度浏览器(com.baidu.browser.apps)"
    // "百度极速版(com.baidu.searchbox.lite)",
    // "悟空浏览器(com.cat.7readall)"
    // "UC浏览器(com.UCMobile)",
    // "中青看点(cn.youth.news)"
    // "速看短剧(com.zhangyue.app.shortplay.yikanbj)"
    // "喜马拉雅极速版(com.ximalaya.ting.lite)"
    // "常读免费小说(com.woodleaves.read)"
    // "趣看宝盒(com.qukanbox.more.qkbh)"
]

// var path = `王彪雄`
// var scripts = [
    // "得间免费小说(com.chaozh.iReader.dj)",
    // "七读免费小说(com.dj.sevenRead)",
    // "番茄免费小说(com.dragon.read)",
    // "番茄畅听(com.xs.fm)",
    // "茄子免费小说(com.qz.freader)",
    // "快手免费小说(com.kuaishou.kgx.novel)",
    // "星空免费小说(com.xk.qreader)",
    // "富小剧(com.tjws.ufxj11.tsoft)",
    // "趣读免费小说(com.martian.qmbook.qdbook)",
    // "番茄畅听音乐版(com.xs.fm.lite)",
    // "熊猫脑洞小说(com.xm.freader)",
    // "番茄畅听(com.xs.fm)",
    // "番茄畅听音乐版(com.xs.fm.lite)copy",
    // "天才小曲库(com.sghk.hkcx)"
//     "花朵物语(com.flower.alqp)"
// ]
/* *********************************配置项********************************* */
/* 获取截图权限 */
requestScreenCapture(false);

/* 确保开启悬浮窗权限 */
if (!$floaty.checkPermission()) {
    // 没有悬浮窗权限，提示用户并跳转请求5
    toast("本脚本需要悬浮窗权限来显示悬浮窗，请在随后的界面中允许并重新运行本脚本。");
    $floaty.requestPermission();
    exit();
} else {
    5
    console.log('已有悬浮窗权限');
}

/* 创建悬浮窗保证前台调度 */
const renderCloseBtn = () => {
    let float = floaty.rawWindow(
        <frame gravity="left|center" bg="#00000000">
            <button
                id="closeBtn"
                w="15"
                h="15"
                text=""
                style="Widget.AppCompat.Button.Borderless"
                background="#88FF0000"
            />
        </frame>
    );
    // 设置为不可移动、可点击
    float.setTouchable(true);

    // 设置初始位置：左侧中间偏一点（避免和屏幕左边缘重合）
    float.setPosition(0, device.height * (3 / 4));

    // 设置圆形样式（用 Java 接口）
    let radius = 50;
    let drawable = new android.graphics.drawable.GradientDrawable();
    drawable.setColor(android.graphics.Color.parseColor("#88FF0000")); // 半透明红色
    drawable.setCornerRadius(radius);
    float.closeBtn.setBackgroundDrawable(drawable);

    // 点击关闭所有脚本6
    float.closeBtn.setOnClickListener(() => {
        toast("正在关闭所有脚本...");
        engines.all().forEach(engine => {
            if (engine !== engines.myEngine()) {
                engine.forceStop();
            }
        });
        engines.myEngine().forceStop(); // 最后关闭自己
    });
}
/* 洗牌算法 */
const shuffle = (array) => {
    for (let i = array.length - 1; i > 0; i--) {
        var j = Math.floor(random() * (i + 1));
        [array[i], array[j]] = [array[j], array[i]];
    }
    return array;
}

/* 动态加载模块 */
const loadModuleOnce = (path) => {
    let code = $files.read(path)
    let module = { exports: {} };
    new Function("module", "exports", code.replace('../modules', './modules'))(module, module.exports);
    return module.exports;
}

/* 创建本地存储 */
var storage = storages.create("doudoubadingzi");
storage.remove("logs")
storage.remove("startTimes")

renderCloseBtn()

for (let [index, p] of shuffle(scripts).map(name => `./${path}/${name}.js`).entries()) {
    // try {
    console.log(`开始执行第 ${index + 1} 个脚本: ${p}`)
    storage.put("currentScript", {
        id: index,
        script_name: p.split('/').pop().replace('.js', '')
    })
    let startTimes = {}
    startTimes[index] = Date.now()
    storage.put("startTimes", startTimes)
    try {
        var main = loadModuleOnce(p)
        main()
        main = null
        java.lang.System.gc()
    } catch (e) {
        console.error(`脚本 ${p} 执行出错:`, e)
        console.error(`脚本 ${p} 堆栈信息:`, e.stack)
    }
}
