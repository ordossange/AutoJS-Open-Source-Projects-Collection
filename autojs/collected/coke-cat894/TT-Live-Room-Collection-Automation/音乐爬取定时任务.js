auto.waitFor()
setScreenMetrics(1080, 1920)

function timenow2filename() {
    // 现在的时间转为 xxxx-xx-xx_xx-xx-xx 格式
    let now = new Date(),
        y = now.getFullYear(),
        m = now.getMonth() + 1,
        d = now.getDate(),
        h = now.getHours(),
        mm = now.getMinutes(),
        ss = now.getSeconds();
    return y + "-" + (m < 10 ? "0" + m : m) + "-" + (d < 10 ? "0" + d : d) + "_" + (h < 10 ? "0" + h : h) + "-" + (mm < 10 ? "0" + mm : mm) + "-" + (ss < 10 ? "0" + ss : ss);
}

function laterUpdate() {
    if (text("稍后更新").findOnce()) {
        try {
            text("稍后更新").findOnce().click();
            log("稍后更新已点击");
        } catch (e) {
            log("稍后更新错误" + e);
        }
    }
    if (text("稍后安装").findOnce()) {
        try {
            text("稍后安装").findOnce().click();//改
            log("稍后安装已点击");
        } catch (e) {
            log("稍后安装错误" + e);
        }

    }
}

function teenager() {
    //id:closeDialog text:我知道了
    if (id("closeDialog").findOnce()) {
        try {
            id("closeDialog").findOnce().click();
            log("青少年模式我知道了");
        } catch (e) {
            log("青少年模式错误" + e);
        }

    }
}

function midAds() {
    if (id("loginLotteryClose").findOnce()) {
        try {
            id("loginLotteryClose").findOnce().click();
            log("关闭开始中间小广告");
        } catch (e) {
            log("开始中间小广告" + e);
        }

    }
}


//请求接口获取主播列表
function getMusicList() {
    var url = 'http://49.65.102.211:5000/rs/getMusicList';
    var options = {
        headers: {
            'Content-Type': 'application/json'
        }
    };
    var requestBody = {
        "platform": "TT",
        "time": "1234567890"
    };

    res = http.postJson(url, requestBody, options)
    if (res.statusCode == 200) {
        // 假设返回的是 JSON 字符串，需要解析它
        var data = JSON.parse(res.body.string());
        // log(data['data']['living_room'])
        var dictionary = data['data']['living_room']; // 成功解析后的数据
        // log(dictionary)
        return dictionary
    }
    // log("数据已爬取完毕并写入文件");
    // log(dictionary1)
    else {
        return log("请求失败: 状态码 " + res.statusCode)
    }
};


// 将爬取直播间信息的逻辑封装成一个函数
function scrapeStreamerInfo_diange(dictionary, streamerElement) {
    var dictionary1 = {}
    // var li = streamerElement.parent().parent().parent().children()
    // var lastelement = li.pop()
    // var hot = lastelement.child(1).text()
    // var anchor_name = streamerElement.parent().child(1).text();
    // log("将要爬取主播：" + anchor_name);

    //更改结构后 热度和主播名获取代码
    var li = streamerElement.parent().children()
    var lastelement = li.pop()
    var hot = lastelement.text()
    if (hot=="新晋房间"){
        var lastelement = li.pop()
        var hot = lastelement.text()
        var nameelement = li.pop()
        var anchor_name = nameelement.text()
    }else{
        var nameelement = li.pop()
        var anchor_name = nameelement.text()
    }
    if(anchor_name=="进行中"){
        nameelement = li.pop()
        anchor_name = nameelement.text()
    }

    // log("将要爬取主播：" + anchor_name);
    log("将要爬取主播：" + anchor_name + " 的热度" + hot)

    if (dictionary.hasOwnProperty(anchor_name)) {
        // 如果字典中已有该主播，更新数据
        // dictionary[anchor_name]['hot'] = hot
        log("主播名称已存在本地文件！更新热度爬取下一个直播间信息")
    } else {
        // 如·果字典中没有该主播，爬取数据并添加到字典
        streamerElement.click()
        log("成功进入详情页")
        // sleep(800)

        //获取直播间ID
        var ID = id("tv_user_detail_header_id").findOne(5000).text();
        if (ID) {
            ID = ID.replace(/ID\s*(\d+)/, '$1');
            log(ID);
            // log(ID.text())
            //退出详情页
            // id("img_user_detail_nav").findOne(5000).click()
            sleep(1000)
            back();
            dic = {
            "room_id": ID,
            "nickname": anchor_name,
            "viewers_number": hot,
            "category": "点歌厅",
            "live_status": 1
            };
            dictionary1[anchor_name] = dic
            // 推送直播间信息
            // postMusicList(dictionary1)
            // log(dictionary1)
            return dictionary1
        } else {
            log("获取ID失败");
        }
    }
}

function scrapeStreamerInfo_diandian(dictionary, streamerElement) {
    var dictionary1 = {}
    // var li = streamerElement.parent().parent().parent().children()
    // var lastelement = li.pop()
    // var hot = lastelement.child(1).text()
    // var anchor_name = streamerElement.parent().child(1).text();
    // log("将要爬取主播：" + anchor_name);

    //更改结构后 热度和主播名获取代码
    var li = streamerElement.parent().children()
    var lastelement = li.pop()
    var hot = lastelement.text()
    var nameelement = li.pop()
    var anchor_name = nameelement.text()
    if(anchor_name=="进行中"){
        nameelement = li.pop()
        anchor_name = nameelement.text()
    }

    // log("将要爬取主播：" + anchor_name);
    log("将要爬取主播：" + anchor_name + " 的热度" + hot)

    if (dictionary.hasOwnProperty(anchor_name)) {
        // 如果字典中已有该主播，更新数据
        // dictionary[anchor_name]['hot'] = hot
        log("主播名称已存在本地文件！更新热度爬取下一个直播间信息")
        // files.write('dictionary_data.json', JSON.stringify(dictionary));
    } else {
        // 如·果字典中没有该主播，爬取数据并添加到字典
        streamerElement.click()
        log("成功进入详情页")
        

        //获取直播间ID
        var ID = id("tv_user_detail_header_id").findOne(5000).text();
        if (ID) {
            ID = ID.replace(/ID\s*(\d+)/, '$1');
            log(ID);
            // log(ID.text())
            //退出详情页
            // id("img_user_detail_nav").findOne(5000).click()
            sleep(1000)
            back();
            dic = {
            "room_id": ID,
            "nickname": anchor_name,
            "viewers_number": hot,
            "category": "听听",
            "live_status": 1
            };
            dictionary1[anchor_name] = dic

            // 推送直播间信息
            // postMusicList(dictionary1)
            // log(dictionary1)
            return dictionary1
        } else {
            log("获取ID失败");
        }

    }

}

//发送已采集的直播间信息
function postMusicList(dic) {
    var url = 'http://49.65.102.211:5000/rs/setMusicList';
    var data = {
        platform: "TT",
        hot_living: dic
    };
    var options = {
        headers: {
            'Content-Type': 'application/json'
        }
    };
    try {
        http.postJson(url, data, options, function (res) {
            if (res.statusCode == 200) {
                log("成功发送采集信息")
                var html = res.body.string();
                // console.log(html);
            } else {
                console.error("请求失败: 状态码 " + res.statusCode);
                toast("请求失败");
                wechat_warning_base("TT语音音乐爬取请求失败，状态码" + res.statusCode);
            }
        });
    } catch (err) {
        wechat_warning_base("TT语音音乐爬取发送采集信息失败", err);
        log(err);
    }

}
function wechat_warning_base(title, content) {
    // 企业微信报警
    try {
        token = "https://qyapi.weixin.qq.com/cgi-bin/webhook/send?key=4b8539c7-e8e3-4689-95a1-4bf47430aaca";
        payLoad = title + '\n' + content;
        data = { "msgtype": "text", "text": { "content": payLoad } };
        log("发送企业微信报警信息---" + token + payLoad);
        response = http.postJson(token, data);
        resContent = response.body.string();
        log("发送企业微信报警信息结果——" + resContent);
    }
    catch (err) {
        log(err)

    }
}
// var dictionary1 = {}
// getMusicList()
// var dictionary = {}


function abc_diange(dictionary) {
    var dic = {}
    var isLastPage = text("哎呀，人家是有底线的").exists(); // 判断是否是最后一页
    //探乐歌手
    var detail = id("ent_channel_owner_icon").find().slice(5, 10)
    var result = {};  // 创建一个对象来存储返回的值
    //音乐
    // var detail = id("ent_channel_owner_icon").find().slice(10,15)
    // log(detail)
    if (!isLastPage) {
        // 如果不是最后一页，则继续之前的抓取操作
        info = scrapeStreamerInfo_diange(dictionary, detail[0])
        sleep(500);
        var isloadPage = text("加载更多…").exists(); // 判断是否在加载
        if (isloadPage) {
            swipe(10, 700, 10, 900, 1000)
            swipe(10, 700, 10, 346, 1000)
            sleep(300)
        } else {
            swipe(10, 700, 10, 346, 1000)
            sleep(300)
        }
        result.status = 0
        result.info = info
    } else {
        try {
            info = {}
            // 如果是最后一页，只爬取该页上的五个直播间
            for (var i = 0; i < detail.length; i++) {
                a = scrapeStreamerInfo_diange(dictionary, detail[i]);
                Object.assign(info, a)
                sleep(500);
            }
        } finally {
            result.status = 1
            result.info = info // 跳出循环
        }
    }
    return result
}

function abc_diandian(dictionary) {
    var dic = {}
    var isLastPage = text("哎呀，人家是有底线的").exists(); // 判断是否是最后一页
    //探乐歌手
    var detail = id("ent_channel_owner_icon").find().slice(5, 10)
    var result = {};  // 创建一个对象来存储返回的值
    //音乐
    // var detail = id("ent_channel_owner_icon").find().slice(10,15)
    // log(detail)
    if (!isLastPage) {
        // 如果不是最后一页，则继续之前的抓取操作
        info = scrapeStreamerInfo_diandian(dictionary, detail[0])
        sleep(500);
        var isloadPage = text("加载更多…").exists(); // 判断是否在加载
        if (isloadPage) {
            swipe(10, 700, 10, 900, 1000)
            swipe(10, 700, 10, 346, 1000)
            sleep(200)
        } else {
            swipe(10, 700, 10, 346, 1000)
            sleep(200)
        }
        result.status = 0
        result.info = info
    } else {
        try {
            info = {}
            // 如果是最后一页，只爬取该页上的五个直播间
            for (var i = 0; i < detail.length; i++) {
                a = scrapeStreamerInfo_diandian(dictionary, detail[i]);
                Object.assign(info, a)
                sleep(500);
            }
        } finally {
            result.status = 1
            result.info = info // 跳出循环
        }
    }
    return result
}
// // 停止APP
function killApp(packageName) {
    shell('am force-stop ' + packageName, true);
    log(packageName + "已停止")
};




var maxRuntime = 115 * 60 * 1000; // 十分钟，转换为毫秒 
startTime = new Date().getTime();
log("开始时间：" + startTime);



// 修改日志位置
logDir = "/sdcard/autojsLog/";
files.createWithDirs(logDir);
var currentDate = timenow2filename();
log("当前日期：" + currentDate);
var filename = logDir + currentDate + ".log";
console.setGlobalLogConfig({ "file": filename });


// 修改打开APP方式及开屏广告等，打开APP需在autojs页面运行此脚本
launchApp("TT语音");
sleep(15000);
for (ii = 0; ii < 3; ii++) {
    laterUpdate(); //稍后更新
    // todo 协议更新点同意
    midAds(); //进入后中间的小广告
    teenager(); //青少年模式
}
sleep(1000)
click("快速进房")
// click("娱乐")
// sleep(4000)
// click("更多")
sleep(4000)
//进入点歌厅
var diange = className("androidx.appcompat.app.ActionBar$Tab").indexInParent(6).findOne(5000).click()
// swipe(1000, 1000, 200, 1000, 500)
sleep(5000)



// 先获取接口数据库中存在的直播房间信息
dev = getMusicList()
// 设置空字典存放爬取直播间信息，每到一定数量推送给接口并清空字典
dev2 = {}


function diangeting(){
    try{
        var activity = currentActivity()
        if(activity =='com.tt.user.biz.userDetail.UserDetailActivity'){
        id("img_user_detail_nav").findOne(5000).click()
        }
        // 点歌厅主循环
        while (true) {
            // dev = getMusicList()
            // 爬取到的直播间信息记录添加进dev中用于检索直播间信息是否存在
            resultObject = abc_diange(dev)
            num = resultObject.status
            info = resultObject.info
            //数据推送字典
            Object.assign(dev2, info)
            //直播间信息检索字典
            Object.assign(dev, info)
            keys = Object.keys(dev2)
            if (keys.length == 5 || num == 1) {
                log(dev2)
                postMusicList(dev2)
                log("推送成功！！！！！！！！！！！！！")
                dev2 = {}
            }
            if (num == 0) {
                continue
            }
            else {
                log("数据已爬取完毕并写入文件");
                break
            }
        }
    }catch(e){
        // 当异常被捕获
        console.error("捕获到异常:", e); 
        // 现在决定是否要重新运行这段代码  
        // 例如，我们最多尝试3次  
        var maxRetries = 3;  
        var retries = 0;  
        //使用递归或循环来重新运行代码 
        function retry() {  
            if (retries < maxRetries) {  
                retries++;  
                console.log("重新尝试（剩余次数：" + (maxRetries - retries) + "）...");  
                sleep(500); // 等待一段时间再重试  
                diangeting(); // 递归调用  
            } else {  
                console.error("已达到最大重试次数，放弃。");  
            }  
        }  
        retry();
    }
}

diangeting()
sleep(3000)
var diandian = className("androidx.appcompat.app.ActionBar$Tab").indexInParent(0).findOne(5000).click()

sleep(500)
var music = className("android.widget.LinearLayout").indexInParent(2).findOne(5000).click()
//点点音乐主循环

function tingting(){
    try{
        var activity = currentActivity()
        if(activity =='com.tt.user.biz.userDetail.UserDetailActivity'){
        id("img_user_detail_nav").findOne(5000).click()
        }
        if(activity =='com.tt.biz.ttHome.game.diyFilter.GameChannelDIYFilterAct'){
            back()
            sleep(1500)
            click("更多")
            sleep(1500)
            var music = className("android.widget.LinearLayout").indexInParent(2).findOne(5000).click()
        }
        while (true) {
            if(new Date().getTime() - startTime >= maxRuntime){
                log("脚本运行时间已超时，正在停止脚本")
                postMusicList(dev2)
                break
            }
            // dev = getMusicList()
            // 爬取到的直播间信息记录添加进dev中用于检索直播间信息是否存在
            resultObject = abc_diandian(dev)
            num = resultObject.status
            info = resultObject.info
            //数据推送字典
            Object.assign(dev2, info)
            //直播间信息检索字典
            Object.assign(dev, info)
            keys = Object.keys(dev2)
            if (keys.length == 20 || num == 1) {
                log(dev2)
                postMusicList(dev2)
                log("推送成功！！！！！！！！！！！！！")
                dev2 = {}
            }
            if (num == 0) {
                continue
            }
            else {
                log("数据已爬取完毕并写入文件");
                break
            }
        }
    }catch(e){
        // 当异常被捕获
        console.error("捕获到异常:", e); 
        // 现在决定是否要重新运行这段代码  
        // 例如，我们最多尝试3次  
        var maxRetries = 3;  
        var retries = 0;  
        //使用递归或循环来重新运行代码 
        function retry() {  
            if (retries < maxRetries) {  
                retries++;  
                console.log("重新尝试（剩余次数：" + (maxRetries - retries) + "）...");  
                sleep(1000); // 等待一段时间再重试  
                tingting(); // 递归调用  
            } else {  
                console.error("已达到最大重试次数，放弃。");  
            }  
        }  
        retry();
    }
}

tingting()

//退出TT语音并关闭后台
sleep(1000)

launchApp("Auto.js");
// launchApp("来喜");
sleep(2000);
killApp("com.yiyou.ga");
// home()
// sleep(500)
// recents()
// sleep(2000)
// click(900,600)
// sleep(500)
// recents()
console.log("TT语音已关闭");


endTime = new Date().getTime();
log("结束时间：" + endTime);
log("总共耗时：" + (endTime - startTime) / 1000 + "秒");
// var setSleepTime = (endTime - startTime) / 25000;
// setSleepTime = setSleepTime<90?setSleepTime:90;
// log("休眠时间：" + setSleepTime + "分钟");
// sleep(setSleepTime * 60000);

