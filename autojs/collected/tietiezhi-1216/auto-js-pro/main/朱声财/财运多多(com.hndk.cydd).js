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
var tools = require("../modules/dev/zsc");
var rootUils = tools.root;
log('rootUils',rootUils)
var ocr = tools.ocr;
var utils = tools.utils;
var RootUiSelector = tools.root.RootUiSelector;

var advertisementUtils = tools.advertisementUtils;

/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 31; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "财运多多"; // 脚本名称
const APP_LABEL = "财运多多"; // 执行的app名称
const APP_PACKAGE_NAME = "com.hndk.cydd"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
    const finished = storage.get("finished", []);
    finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
    storage.put("finished", finished);
};


var Lilboo = tools.Lilboo;
var lilboo = new Lilboo({ APP_PACKAGE_NAME: APP_PACKAGE_NAME})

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
    if(!rootUils.isInApp(APP_PACKAGE_NAME)) rootUils.launchApp(APP_PACKAGE_NAME);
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
    if((msg = rootUils.installApkFile(APP_PACKAGE_NAME)) && msg){
        log('=====安装信息=====\n',msg,'\n=================================================================================\n')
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
            rootUils.killAllPackage();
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
function withdrawCash(){
    log('=====开始提现=====');
    //这边重新进软件找提现窗口
    // utils.killPackage(APP_PACKAGE_NAME);
    // utils.launchApp(APP_PACKAGE_NAME);
    //等待到首页
}




//错误次数
var errCount = 0;

/**
 * 页面信息
 * 参数说明：
 * name: 页面名称
 * click: 是否点击
 * clickLocation: 点击坐标，格式：[x,y]，如果不传则使用默认的点击坐标
 * type: 点击类型，默认为ocr点击，可选值：uiSelector，yolo，ocrJudge
 * id: 元素id，type为uiSelector时id或text必填其一，id优先
 * text: 元素text，type为uiSelector时id或text必填其一
 * index: 元素索引，type为uiSelector时必填，默认为0
 * isInclude: 是否包含，默认为true，true为包含，false为不包含
 * pageLogo: 页面logo，用于判断是否在页面上，默认为页面名称，可选值：首页，提现，提现成功，提现失败，提现中，提现记录，提现记录详情
 * 
 */

var pageInfoList = [
    {
        'name':'全额提现',
        'click':true,
        'clickLocation':[`${device.width / 2}`,`${device.height / 2}`],
        'isInclude':true,
        'pageLogo':'首页'
    },
    {
        'name':'10倍领取',
        'click':true,
        'isInclude':true,
        'pageLogo':'首页'
    },
    {
        'name':'红包提现&&我的红包&&全额提现',
        'click':false,
        'type':'ocrJudge',
        'isInclude':true,
        'pageLogo':'红包提现'
    },
    {
        'name':'立即打开',
        'click':true,
        'isInclude':true,
        'pageLogo':'首页'
    },
    {
        'name':'开心收下',
        'click':true,
        'isInclude':true,
        'pageLogo':'首页'
    }
];


/**
 * 点击事件封装 (兼容yolo，元素，ocr点击)
 * @param {*} item
 * @param {*} ocrData
 * @param {*} uiSelector    传入的元素对象，不传则使用默认的元素对象
 * @returns
 */
function handleClick(item,ocrData,uiSelector){
    if(!item['click'])return false;
    if(!item['type']){
        //走默认点击方法
        if(item['clickLocation']){
            advertisementUtils.clickCoordEnd(null,item['clickLocation'][0],item['clickLocation'][1]);
            return true;
        }
        let pageMsg = advertisementUtils.ocrMsgDispose(ocrData,item['name'],item['isInclude']);
        if(pageMsg)advertisementUtils.clickCoordEnd(pageMsg);
        return pageMsg;
    }
    if(item['type'] == 'uiSelector'){
        uiSelector = uiSelector || new RootUiSelector();
        //元素点击
        log('元素id：'+ item['id'],'元素text：'+ item['text']);
        let uiSelectorList = null;
        if(item['id']){
            uiSelectorList = uiSelector.id(item['id']).findList(item['uiTime']);
        }else if(item['text']){
            uiSelectorList = uiSelector.text(item['text']).findList(item['uiTime']);
        }
        if(uiSelectorList && uiSelectorList.length > item['index']){
            log('点击元素：', uiSelectorList[item['index']]);
            return uiSelectorList[item['index']].click();
        }
    }else if(item['type'] == 'yolo'){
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
function task(dataList,cacheocrData,cacheUiSelector){
    log('=====开始任务=====',dataList,cacheocrData,cacheUiSelector);
    //过广告,如果advertisementUtils.passAdvertisement()返回false说明不在广告页
    if(!lilboo.adHandle()){
        log('=====不在广告=====');
        dataList = dataList || pageInfoList;
        //不在广告页，处理软件内业务
        let boo = false;
        let ocr_data = cacheocrData ? cacheocrData : advertisementUtils.ocrDiscern(null, true);
        for(let item of dataList){
            if(!item)continue;
            log('=====开始处理：'+ item['name']+'=====');
            let cacheUiSelector = !cacheUiSelector && item['type'] == 'uiSelector'  ?  new RootUiSelector() : cacheUiSelector;
            log('cacheUiSelector',cacheUiSelector)
            if(item['isEndTask']){
                let pageMsg = advertisementUtils.ocrMsgDispose(ocr_data['old_data'],item['name'],item['isInclude']);
                if(pageMsg){
                    //结束任务
                    if(item['fun']){
                        item['fun']();
                    }
                    return false;
                }
            }

            if(item['endStatus'] && item['endStatus']['status'] && !item['endStatus']['hint']){
                log('点击'+item['name']+'已经完成');
                item['endStatus']['hint'] = true;
                continue;
            }
            if(handleClick(item,ocr_data['old_data'],cacheUiSelector)){
                boo = true;
                log('点击'+item['name']+'成功');
                log('延迟：',item['sleep']);
                if(item['sleep']){
                    sleep(item['sleep']);
                }
                if(item['endStatus'] && item['endStatus']['status']){
                    item['endStatus']['status'] = true;
                }
            }
            if(item['element'] && item['element'].length > 0){
                task(item['element'],ocr_data,cacheUiSelector);
            }
        }
        if(!boo){
            //不在启动页
            if(rootUils.isInApp(APP_PACKAGE_NAME) && errCount > 10){
                log('页面异常，重新加载页面');
                utils.killPackage(APP_PACKAGE_NAME);
                errCount = 0;
                return true;
            }
            errCount = errCount + 1;
        }else{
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
        if(new Date().getTime() - start_time > (duration - 10) * 60 * 1000){
            console.log('快结束10分钟开始提现');
        }
        if (new Date().getTime() - start_time > duration * 60 * 1000) {
            console.log(duration + '分钟停止运行');
            break;
        }
        //安装apk
        installApp();
        //任务方法
        if(taskBoo){
            taskBoo = task();
        }
        //异常检测方法
        anomaly();
        sleep(500);
    }
}

threads.start(main);