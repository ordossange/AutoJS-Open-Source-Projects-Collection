// $debug.setMemoryLeakDetectionEnabled(true);
/* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 60
    }
]
// @configuration_end
//工具
/* 必须：初始化所有工具 */
var tools = require("./modules/tools_v_rootkit");
var ocr = tools.ocr;
var utils = tools.utils;
var RootUiSelector = tools.RootUiSelector;

var advertisementUtils = tools.advertisementUtils;

/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 31; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "金影剧场"; // 脚本名称
const APP_LABEL = "金影剧场"; // 执行的app名称
const APP_PACKAGE_NAME = "com.theater.short.gold"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
    const finished = storage.get("finished", []);
    finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
    storage.put("finished", finished);
};
//app关闭时间
let app_closetime = null;
//页面卡住异常的时间
let page_err_time = 60 * 2 * 1000;
// 用于存储上一次的页面数据
let lastPage = null;


/**
 * 检测是否在app下，不在则启动app
 */
function openApp() {
    if (!utils.isInApp(APP_PACKAGE_NAME)) utils.launchApp(APP_PACKAGE_NAME);
}

/**
 * 界面对比(对比上次操作页面和本次页面相差大不大)
 * @param {*} newData 新数据
 * @returns 返回true 则需要重新加载页面
 */
function interface_comparison(newData) {
    if (!newData) {
        lastPage = newData
        return false
    }
    if (!lastPage) {
        // 如果没有上一次的页面数据，直接返回true
        lastPage = newData;
        return false;
    }
    // 检查是否为可迭代对象
    if (!Array.isArray(lastPage)) {
        console.log(`数据不可迭代，实际类型：${typeof lastPage}`);
        return false;
    }
    // 计算两个页面的差异
    let find = 0;
    let no_find = 0;
    for (let lastPageItem of lastPage) {
        let find_boo = false;
        for (let newDataItem of newData) {
            if (lastPageItem.text === newDataItem.text) {
                //说明有相同的
                find_boo = true;
                no_find = no_find + 1;
                break
            }
        }
        if (!find_boo) {
            find = find + 1;
        }
    }
    lastPage = newData;
    if (lastPage.length > 0 && no_find >= lastPage.length * 0.7) {
        return true;
    }
    return false;
}

/**
 * 安装app
 */
function installApp() {
    //安装应用文件夹下的所有apk文件
    if ((msg = utils.installApkFile(APP_PACKAGE_NAME)) && msg) {
        log('=====安装信息=====\n', msg, '\n=================================================================================\n')
    }
}

/**
 * 异常检测
 */
function anomaly() {
    let ocr_data = advertisementUtils.ocrDiscern(null, true);
    //判断是否卡住某个页面
    let new_date = new Date().getTime();
    if (!app_closetime) {
        app_closetime = new Date().getTime();
    }
    if (new_date - app_closetime > page_err_time) {
        let interface_boo = interface_comparison(ocr_data['old_data'])
        if (interface_boo) {
            //杀死所有应用(已排除豆豆把钉子，autojs)
            log('===页面卡住，结束进程===')
            utils.killAllPackage();
        }
        app_closetime = new_date
    }
}


function colse_js() {
    console.log('结束脚本');
    log("-----结束运行----");
    log("-----所有子线程已停止----");
    console.log('脚本结束---欢迎下次使用');
    finish();
}

/**
 * 程序异常或者正常退出都会执行该方法
 */
events.on("exit", function () {
    colse_js();
});



/**
 * 提现
 */
function withdrawCash() {
    log('=====开始提现=====');
    //这边重新进软件找提现窗口
    // utils.killPackage(APP_PACKAGE_NAME);
    // utils.launchApp(APP_PACKAGE_NAME);
    //等待到首页
}




//错误次数
var errCount = 0;
var pageInfoList = [
    {
        'name': '广告还未准备好',
        'click': false,
        'isInclude': true,
        'fun': 'withdrawCash',
        'isEndTask': true,
        'pageLogo': '短剧'
    },
    {
        'name': '立即领取',
        'click': true,
        'isInclude': true,
        'pageLogo': '短剧'
    },
    {
        'name': '允许',
        'click': true,
        'element': [],
        'pageLogo': '短剧'
    },
    {
        'name': '登录微信',
        'click': false,
        'pageLogo': '短剧',
        'element': [{ 'name': '登录微信', 'isInclude': false },
        { 'name': '允许', 'isInclude': false, 'sleep': 3000 }
        ]
    },
    {
        'name': '短剧',
        'click': true,
        'type': 'uiSelector',
        'id': 'com.theater.short.gold:id/iv_tab_home',
        'index': 0,
        'uiTime': 1000,
        'text': '',
        'pageLogo': '短剧',
        'element': [
            { 'name': '开心收下', 'isInclude': true }
            , { 'name': '立即领取', 'isInclude': true }
            , { 'name': '观看视频', 'isInclude': true }
            , { 'name': '立即抽奖', 'isInclude': false }
            , { 'name': '开宝箱得金条', 'isInclude': false, 'type': 'uiSelector', 'id': 'com.theater.short.gold:id/tv_box_content', 'uiTime': 1000, 'index': 0 }
            , { 'name': '领现金', 'isInclude': false, 'endStatus': { 'status': false, 'hint': false }, 'type': 'uiSelector', 'id': 'com.theater.short.gold:id/tv_hint', 'uiTime': 1000, 'index': 0 }
        ]
    }
];


/**
 * 点击事件封装 (兼容yolo，元素，ocr点击)
 * @param {*} item
 * @param {*} ocrData
 * @param {*} uiSelector    传入的元素对象，不传则使用默认的元素对象
 * @returns
 */
function handleClick(item, ocrData, uiSelector) {
    if (!item['click']) return false;
    if (!item['type']) {
        //走默认点击方法
        let pageMsg = advertisementUtils.ocrMsgDispose(ocrData, item['name'], item['isInclude']);
        if (pageMsg) advertisementUtils.clickCoordEnd(pageMsg);
        return pageMsg;
    }
    if (item['type'] == 'uiSelector') {
        uiSelector = uiSelector || new RootUiSelector();
        //元素点击
        log('元素id：' + item['id'], '元素text：' + item['text']);
        let uiSelectorList = null;
        if (item['id']) {
            uiSelectorList = uiSelector.id(item['id']).findList(item['uiTime']);
        } else if (item['text']) {
            uiSelectorList = uiSelector.text(item['text']).findList(item['uiTime']);
        }
        if (uiSelectorList && uiSelectorList.length > item['index']) {
            log('点击元素：', uiSelectorList[item['index']]);
            return uiSelectorList[item['index']].click();
        }
    } else if (item['type'] == 'yolo') {
        return advertisementUtils.yoloClickFirst("2", [item['name']]);
    }
    return false;
}


/**
 *  * 任务
 * @param dataList  数据数组
 * @param {*} cacheocrData 缓存的ocr数据
 * @param {*} cacheUiSelector  缓存的uiSelector对象
 * @returns 
 */
function task(dataList, cacheocrData, cacheUiSelector) {
    //过广告,如果advertisementUtils.passAdvertisement()返回false说明不在广告页
    if (!advertisementUtils.passAdvertisement(null, APP_PACKAGE_NAME)) {
        dataList = dataList || pageInfoList;
        //不在广告页，处理软件内业务
        let boo = false;
        let ocr_data = cacheocrData ? cacheocrData : advertisementUtils.ocrDiscern(null, true);
        let cacheUiSelector = cacheUiSelector || new RootUiSelector();
        for (let item of dataList) {
            if (!item) continue;
            log('=====开始处理：' + item['name'] + '=====');
            if (item['isEndTask']) {
                let pageMsg = advertisementUtils.ocrMsgDispose(ocr_data['old_data'], item['name'], item['isInclude']);
                if (pageMsg) {
                    //结束任务
                    if (item['fun']) {
                        item['fun']();
                    }
                    return false;
                }
            }

            if (item['endStatus'] && item['endStatus']['status'] && !item['endStatus']['hint']) {
                log('点击' + item['name'] + '已经完成');
                item['endStatus']['hint'] = true;
                continue;
            }
            if (handleClick(item, ocr_data['old_data'], cacheUiSelector)) {
                boo = true;
                log('点击' + item['name'] + '成功');
                log('延迟：', item['sleep']);
                if (item['sleep']) {
                    sleep(item['sleep']);
                }
                if (item['endStatus'] && item['endStatus']['status']) {
                    item['endStatus']['status'] = true;
                }
            }
            if (item['element'] && item['element'].length > 0) {
                task(item['element'], ocr_data, cacheUiSelector);
            }
        }
        if (!boo) {
            //不在启动页 
            if (utils.isInApp(APP_PACKAGE_NAME) && errCount > 10) {
                log('页面异常，重新加载页面');
                utils.killPackage(APP_PACKAGE_NAME);
                errCount = 0;
                return true;
            }
            errCount = errCount + 1;
        } else {
            errCount = 0;
        }
    }
    return true;
}


/**
 * 主线程
 */
function main() {
    console.log('开始执行主线程');
    let start_time = new Date().getTime();
    let taskBoo = true;
    //这边就循环打印线程状态
    while (true) {
        //判断是否打开app，没有则打开
        openApp();
        //60分钟停止运行
        //快结束5分钟开始提现
        if (new Date().getTime() - start_time > (duration - 10) * 60 * 1000) {
            console.log('快结束10分钟开始提现');
        }
        if (new Date().getTime() - start_time > duration * 60 * 1000) {
            console.log(duration + '分钟停止运行');
            break;
        }

        //安装apk
        installApp();
        //任务方法
        if (taskBoo) {
            taskBoo = task();
        }
        //异常检测方法
        anomaly();
        sleep(500);
    }
}

main();