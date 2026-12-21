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
var tools = require("../modules/tools");
var ocr = tools.ocr;
var utils = tools.utils;
var scan = tools.scan
var hid = new tools.Hid();

var yolo_config = [
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
];
var yolo = new tools.Yolo(yolo_config);

/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置

const duration = config.duration || 60; // 脚本持续时长


/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "喜番免费短剧"; // 脚本名称
const APP_LABEL = "喜番免费短剧"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kwai.theater"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
  const finished = storage.get("finished", []);
  finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
  storage.put("finished", finished);
};

/* 初始化应用 */
const init = () => {
    utils.requestScreenCapture();
  };



//初始基本参数
let screen_example = null;
let click_list = []; // 点击列表
let click_save_count = 3;


let is_video_finish = false; // 是否完成视频
let is_task_finish = false; // 是否完成任务
let is_install_app = false; // 是否安装app



function set_click_list(click_logo){
    if(click_list.length > click_save_count){
        //只保存最后save_count-1个元素
        for (let i = 0; i < click_list.length - click_save_count + 1; i++) {
            click_list.shift(); // 移除第一个元素
        }
    }
    click_list.push(click_logo);
    // console.log('click_list:',click_list.join('|'));
    
}

function get_click_repeat(click_logo){
    let boo = true;
    if(click_list.length < click_save_count){
        return false;
    }
    for (let i = 0; i < click_list.length; i++) {
        if(click_list[i].indexOf(click_logo) == -1){
            boo = false;
            break;
        }
    }
    if(boo){
        log('---重复点击---');
    }
    return boo;
}


/**
 * 获取当前最新的截图对象
 */
function get_ocr_page_example() {
    let ocr = null;
    try{
        let start = Date.now();
        // 回收旧截图资源
        if (screen_example != null && screen_example.isRecycled()) {
            screen_example.recycle();
            screen_example = null;
        }
        // 获取新截图
        screen_example = captureScreen();
        // 获取ocr识别结果
        let ocr = $ocr.create({});
        let ocr_example = ocr.detect(screen_example);
        ocr.release();
        return ocr_example;
    }catch(e){
        log('获取ocr识别结果失败');
        return null;
    }finally{
        if (ocr != null) {
            ocr.release();
        }
    }
}


function get_screen_example(){
    return screen_example;
}


/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolo_findOne (yoloName, labels, region, config) {
    region = region || [0, 0, $device.width, $device.height];
    config = config || yolo_config.find((e) => e.model === yoloName).config;
    var img = get_screen_example();
    var bbox = yolo.detect(img, config.prob, config.nms, config.size, yoloName);
    var filterBbox = bbox.filter((e) => {
      var x = e.x1 + (e.x2 - e.x1) / 2;
      var y = e.y1 + (e.y2 - e.y1) / 2;
      return (
        labels.includes(e.label) &&
        x > region[0] &&
        x < region[2] &&
        y > region[1] &&
        y < region[3]
      );
    });
    if (filterBbox.length === 0) {
      return null;
    }
    return {
      x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
      y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
    };
};

function yolo_hidClickFirst( yoloName, labels, region, config) {
    var pos = yolo_findOne(yoloName, labels, region, config);
    if (!pos) return false;
    // log("xx点击位置：" + pos.x + "," + pos.y);
    set_click_list('x');
    hid.mouseClick(pos.x, pos.y);
    return true;
  };



let collect_logo = '2倍领取'
//刷1分钟视频
let voide_time = 60 * 1 * 1000;
//刷15分钟小说
let fiction_time = 60 * 15 * 1000;
//页面卡住异常的时间
let page_err_time = 60 * 2 * 1000;
// 用于存储上一次的页面数据
let lastPage = null;
//app关闭时间
let app_closetime = null;
//主线程标识状态
let main_thread_state = true;
//检测的app包名
let packageName = APP_LABEL;
//启动app
is_open_app()

/**
 * 检测是否在app下
 */
function is_open_app() {
    //直接启动
    launchApp(packageName);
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


const click_logo_list = ['看视频领','安装(','安装（','','继续安装','抓住奖励机会', '继续观看','立即退出', '立即下载','免费下载', '下载应用','点击广告拿奖励', '取消', '查看广告', '立即领取', '领取宝石', '加载超时', '残忍离开', '点击或滑动免看','免费安装', '跳过','直接赚宝石','放弃福利','看视频翻倍','看视频开宝箱','继续看领金币'];
const no_click_logo_list = ['后领取','奖励将于', '免看本次广告', '秒后发放'];
const colse_logo_list = ['今日次数已达上限'];


/**
 * 基于ocr识别结果 鼠标点击
 * @param {*} item ocr识别结果
 * @param {*} centerX 点击x坐标
 * @param {*} centerY 点击y坐标
 * @param {*} offsetX 偏移x坐标
 * @param {*} offsetY 偏移y坐标
 */
// 在click_coord函数开头增加线程互斥锁

function click_coord(item, centerX, centerY, offsetX, offsetY,no_click_text) {
    try {
        if (item) {
            log('---文本', item.text);
            //需要解析出x,y
            let left = item.bounds.left; // 左边界
            let top = item.bounds.top;   // 上边界
            let width = item.bounds.width();
            let height = item.bounds.height();
            centerX = left + width / 2;
            centerY = top + height / 2;
            if (offsetX) {
                centerX = centerX + offsetX
            }
            if (offsetY) {
                centerY = centerY + offsetY
            }
            set_click_list(item.text);
        }
        if (centerX && centerY) {
            log("元素点击位置：" + centerX + "," + centerY);
            hid.mouseClick(centerX, centerY, 300);
            sleep(3000);
        }
        //这里做额外需要判断的 这边线程处理 该逻辑   -有时候点击完就弹广告了 不可控
        let boo = false;
        let new_data = ocr_discern(null, true, null);
        if (new_data && new_data['old_data'] && new_data['old_data'] != {}) {
            let discern_data = ocr_msg_dispose(new_data['old_data'], collect_logo, true, '2倍领取可额外赠送')
            if (discern_data) {
                click_coord_end(discern_data, null, null, null, null,no_click_text);
                boo = true;
            }
            discern_data = ocr_msg_dispose(new_data['old_data'], '领', false, null)
            if (discern_data) {
                click_coord_end(discern_data, null, null, null, null,no_click_text);
                boo = true;
            }

            for (let logo of colse_logo_list) {
                let no_text = null;
                discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, no_text)
                if (discern_data) {
                    console.log('任务不可做');
                    is_task_finish = true;
                    is_video_finish = true;
                    boo = true;
                }
            }


            for (let logo of no_click_logo_list) {
                let no_text = null;
                if(logo == '奖励将于'){
                    no_text = '立即领取,抓住奖励机会,放弃福利';
                }
                if(logo == '秒后发放'){
                    no_text = '立即领取,抓住奖励机会';
                }
                if(logo == '免看本次广告'){
                    no_text = '点击或滑动免看本次广告';
                }
                discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, no_text)
                let click_repeat = get_click_repeat(logo);
                if (discern_data && !click_repeat) {
                    console.log('no---不点击：', logo, '---坐标', discern_data.bounds.left, discern_data.bounds.top, '---文本', discern_data.text);
                    if(!click_repeat){
                        set_click_list('666');
                        return;
                    }else{
                        set_click_list(discern_data.text);
                    }
                }
            }

            
            

            for (let logo of click_logo_list) {
                if(logo == '直接赚宝石' && is_task_finish && is_video_finish){
                  continue;
                }
                let no_text = null;
                if(logo == '跳过'){
                    no_text = '奖励将于,免费获取,立即获取';
                }else if(logo == '取消'){
                    no_text = '继续安装';
                }
                discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, no_text)
                let click_repeat = get_click_repeat(logo);
                if (discern_data && !click_repeat) {
                    console.log('点击：', logo, '---坐标', discern_data.bounds.left, discern_data.bounds.top, '---文本', discern_data.text);
                    click_coord_end(discern_data, null, null, null, null,no_click_text);
                    boo = true;
                }
            }
            //这里做判断 是否需要点x
            if(yolo_hidClickFirst("2", ["X"])){
                console.log('关闭xx');
                boo = true;
                sleep(1000);
            }
            if(!boo){
                let inapp = install_app();
                if(inapp){
                    console.log('安装app成功');
                    return;
                }
                if(get_click_repeat()){
                    console.log('向右滑动');
                    hid.mouseSwipe(0, device.height * 0.5, device.width * 0.66, device.height * 0.5, 300);
                    sleep(2000);
                }
            }
        }

        return boo;
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'click异常', e.stack); // 红色文本
        return {old_data: [], dis_data: null};
    }
}


function click_coord_end(item, centerX, centerY, offsetX, offsetY,no_text) {
    if (item) {
        text = item.text;
        //需要解析出x,y
        let left = item.bounds.left; // 左边界
        let top = item.bounds.top;   // 上边界
        let width = item.bounds.width();
        let height = item.bounds.height();
        centerX = left + width / 2;
        centerY = top + height / 2;
        if (offsetX) {
            centerX = centerX + offsetX
        }
        if (offsetY) {
            centerY = centerY + offsetY
        }
    }
    if (centerX && centerY) {
        if(!get_click_repeat(text)){
            console.log('点击---坐标', centerX, centerY, '---点击文本---', text);
            if(text == '继续安装' && (!no_text || (no_text && no_text != text))){
                //安装应用
                install_app();
            }
            set_click_list(text);
            hid.mouseClick(centerX, centerY, 300);
            sleep(2000)
            return;
        }
    }
}

/**
 * 获取距ocr内容的指定长度的内容
 * @param {*} result ocr识别原数据
 * @param {*} msg ocr识别的文字
 * @param {*} is_include 是否包含
 * @param {*} data_length 偏移角标长度
 * @returns 返回指定长度的内容
 */
function get_ocr_relative_item(result, msg, is_include, data_length) {
    if (!result || !msg) {
        return null
    }
    let logo = -1
    let i = 0
    // 遍历所有OCR识别到的文字块
    for (let item of result) {
        let text = item.text;       // 获取文字内容
        if (((!is_include || is_include === false) && text === msg) || (is_include && text.indexOf(msg) > -1)) {
            logo = i
            break
        }
        i++
    }
    if (logo === -1) {
        return null
    }
    data_length = logo + data_length
    if (data_length < 0 || data_length > result.length - 1) {
        return null
    }
    return result[data_length]
}

/**
 * ocr内容处理
 * @param {*} result ocr识别原数据
 * @param {*} msg    ocr识别的文字
 * @param {*} is_include 是否包含
 * @param {*} exclude 不包含的内容
 * @param {*} msg_excludes 找到的msg中不包含的内容(可用逗号分隔)
 * @returns 返回处理后的内容
 */
function ocr_msg_dispose(result, msg, is_include, exclude,msg_excludes) {
    if (!result || !msg) {
        return null
    }

    for (let item of result) {
        let text = item.text;
        if (exclude){
            let excludes = exclude.split(',');
            for (let exclude_item of excludes) {
                if (text.indexOf(exclude_item) > -1) {
                    return null;
                }
            }
        }
    }
    // 遍历所有OCR识别到的文字块
    for (let item of result) {
        let text = item.text;       // 获取文字内容
        // 打印信息
        let msgs = msg.split('|');
        // console.log('msgs',msgs);
        let boo = true;
        for(let msg_item of msgs){
            if (((!is_include || is_include === false) && text === msg_item) || (is_include && text.indexOf(msg_item) > -1)) {
            }else{
                //没找到
                boo = false;
                break;
            }
        }
        if(boo){
            if(msg_excludes && msg_excludes.length > 0){
                let msg_excludes_arr = msg_excludes.split(',');
                let boo = false;
                for(let msg_exclude of msg_excludes_arr){
                    if (text.indexOf(msg_exclude) > -1) {
                        boo = true;
                        break;
                    }
                }
                if(boo){
                    continue;
                }
            }
            return item
        }
    }
    return null
}


/**
 * ocr内容处理(批量处理)
 * @param {*} result ocr识别原数据
 * @param {*} msgs    ocr识别的文字集合
 * @param {*} is_include 是否包含
 * @param {*} exclude 不包含的内容
 * @returns 返回处理后的内容
 */
function is_ocr_msgs_exist(result, msgs, is_include, exclude) {
    if (!result || !msgs || msgs.length == 0) {
        return false;
    }
    for (let item of result) {
        let text = item.text;
        if (exclude){
            let excludes = exclude.split(',');
            for (let exclude_item of excludes) {
                if (text.indexOf(exclude_item) > -1) {
                    return false;
                }
            }
        }
    }
    // 遍历所有OCR识别到的文字块
    for(let msg of msgs){
        let boo = false;
        for (let item of result) {
            let text = item.text;       // 获取文字内容
            if (((!is_include || is_include === false) && text === msg) || (is_include && text.indexOf(msg) > -1)) {
                boo = true;
                break;
            }
        }
        if(!boo){
            return false;
        }
    }
    return true;
}

/**
 * ocr文字识别
 * @param {*} msg 识别的文字
 * @param {*} is_include 是否包含
 * @param {*} exclude 排除文本
 * @returns {old_data: *[], dis_data: null}
 */
function ocr_discern(msg, is_include, exclude) {
    let result = null;
    try {
        const start = Date.now();
        result = get_ocr_page_example();
        // console.log('result:',result);
        // 5. 结果后处理（缓存机制）
        const ocr_msg_item = ocr_msg_dispose(result, msg, is_include, exclude);
        return {old_data: result ? result : [], dis_data: ocr_msg_item};
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'OCR异常', e.stack); // 红色文本
        return {old_data: [], dis_data: null};
    }
}

/**
 * 处理弹窗
 */
function dispose_popup(){
    //判断是否有弹窗
    // let ocr_msg = get_ocr_page_example();
    while (true) {
        console.log('===处理弹窗中===');
        if(!click_coord(null, null, null)){
            //处理完成
            console.log('===处理弹窗完成===');
            
            break;
        }
        sleep(1000);
    }
}

/**
 * 福利页面
 */
function welfare_page(){
    console.log('进入福利页面');
    //处理弹窗
    dispose_popup();
    //看下是否可领取金币
    ocr_msg = get_ocr_page_example();
    let item =  ocr_msg_dispose(ocr_msg, '领|金币', true, null,'看短剧,可领');
    console.log('领|金币',item,ocr_msg);
    if (item) {
        //有可领取标签
        //直接领取
        click_coord(item, null, null, null, 100)
        sleep(500)
        dispose_popup();
    }else{
        //
    }
}


//访问未知页次数
let unknown_page_num = 0;
let max_unknown_page_num = 5;
/**
 * 判断软件页面位置
 */
function page_location(){
    let page_home = -1;
    let ocr_msg = get_ocr_page_example();
    if(is_ocr_msgs_exist(ocr_msg, ['首页','剧场','福利','追剧','我的'], true, null)){
        if(is_ocr_msgs_exist(ocr_msg, ['剧单','热榜','推荐'], true, null)){
            console.log('在首页');
            page_home = 1;
        }
        else if(is_ocr_msgs_exist(ocr_msg, ['热榜','找剧','小说'], true, null)){
            console.log('在剧场'); 
            page_home = 2;

            if(is_ocr_msgs_exist(ocr_msg, ['男生','女生','今日必读'], true, null)){
                console.log('在剧场 -> 小说'); 
                page_home = 6;
            }else if(is_ocr_msgs_exist(ocr_msg, ['全部','新剧','甜宠'], true, null)){
                console.log('在剧场 -> 找剧'); 
                page_home = 7;
            }else if(is_ocr_msgs_exist(ocr_msg, ['热播榜','新剧榜','热搜榜'], true, null)){
                console.log('在剧场 -> 热榜'); 
                page_home = 8;
            }

        }else if(is_ocr_msgs_exist(ocr_msg, ['我的现金','金币','每日看剧赚钱'], true, null)){
            console.log('在福利'); 
            page_home = 3;
        }else if(is_ocr_msgs_exist(ocr_msg, ['在追短剧','观看历史','小说'], true, null)){
            console.log('追剧'); 
            page_home = 4;
        }else if(is_ocr_msgs_exist(ocr_msg, ['观看历史','我的追剧','已购剧集'], true, null)){
            console.log('我的'); 
            page_home = 5;
        }else if(is_ocr_msgs_exist(ocr_msg, ['追剧','选集','来一发弹幕吧'], true, null)){
            console.log('视频页里面'); 
            page_home = 5;
        }
    }
    console.log('当前页面位置:'+ page_home);
    if(page_home == -1){
        //可能在未知页面
        hid.mouseSwipe(0, device.height * 0.5, device.width * 0.66, device.height * 0.5, 300);
        unknown_page_num = unknown_page_num + 1;
    }else{
        unknown_page_num = 0;
    }
    if(unknown_page_num > max_unknown_page_num){
      //结束进程
      utils.stopAppByPackageName(hid, APP_PACKAGE_NAME, 3000);
    }
    return page_home;
}

/**
 * 看小说
 */
function look_fiction(){
    let ocr_msg = get_ocr_page_example();
    if(is_ocr_msgs_exist(ocr_msg, ['男生','女生','今日必读'], true, null)){
      console.log('在小说里面---');
      let item = ocr_msg_dispose(ocr_msg,"分",true)
     if(item){
        console.log('点击分',item);
        click_coord(item, null, null, null, null)
        sleep(500)
        let start_time = new Date().getTime();
        while(new Date().getTime() - start_time < fiction_time){
            dispose_popup();
            ocr_msg = get_ocr_page_example();
            item = ocr_msg_dispose(ocr_msg,"第|章",true)
            if(item){
                // 向左翻
                hid.mouseSwipe(device.width * 0.90, device.height * 0.5, device.width * 0.33, device.height * 0.5, 300);
                sleep(2000);
            }else{
                break;
            }
            sleep(1000)
        }
        
     }
    }
}

/**
 * 任务分发
 */
function task_distribute(){
    let location = page_location();
    if(location == 1){
        //首页
        video_sliding_down();
    }else if(location == 2){
        //剧场，这边是看剧 看小说的
    }else if(location == 3){
        //福利
        welfare_page();
    }else if(location == 4){
        //追剧(无用)
    }else if(location == 5){
        //我的   
    }else if(location == 6){
        //看小说
        look_fiction();
    }
    //     if(is_ocr_msgs_exist(ocr_msg, ['首页','剧场','福利','追剧','我的'], true, null)){
//         console.log('在软件首页');
        
//         //在软件首页
//         //可能在弹窗里
//         dispose_popup();
//         //处理完成下面可进入 '首页','剧场','福利','追剧','我的'
//         //福利优先
//         let item = ocr_msg_dispose(ocr_msg,'福利', true)
//         console.log('福利按钮',item);
//         if (item) {
//             click_coord(item, null, null, null)
//             sleep(1000)
//             welfare_page();
//             return;
//         }
//         let home = ocr_msg_dispose(ocr_msg,"首页",true);
//         if(home){
//             click_coord(home, null, null, null)
//             sleep(1000)
//             video_sliding_down();
//         }
//     }else {
//         //不在首页了，判断是否在看视频
//         let tiem = ocr_msg_dispose(ocr_msg, '第|集', true, null);
//         if (tiem) {
//             console.log('在看视频');
//             //退出来
//             hid.mouseSwipe(0, device.height * 0.5, device.width * 0.66, device.height * 0.5, 300);
//             sleep(2000);
//         }
//     }
}


/**
 * 视频下滑(刷视频)
 */
function video_sliding_down() {
    //进入首页
    let discern_data = ocr_discern('首页', false)
    if (discern_data) {
        if (!discern_data['dis_data']) {
            click_coord(null, null, null);
            return;
        }
        let start_time = new Date().getTime();
        while (new Date().getTime() - start_time < voide_time) {
            //处理弹窗
            dispose_popup();
            let ocr_msg = get_ocr_page_example();
            if(!is_ocr_msgs_exist(ocr_msg,["剧单","热榜","推荐"])){
                break;
            }
            // console.log('判断是否有可领取标识');
            let item = ocr_msg_dispose(discern_data['old_data'], '点击领取', true, null)
            if (item) {
                //有可领取标签
                //直接领取
                click_coord(item, null, null, null, 100)
                sleep(500)
            }
            //往下滑
            hid.mouseSwipe(device.width / 2, device.height - (device.height * 0.3), device.width / 2, device.height * 0.1, 300);
            sleep(2000)
        }
    }
}

function login() {
    //点击登录
    let discern_data = ocr_discern('微信登录', false)
    if (!discern_data['dis_data']) {
        //说明不是登录页面
        return;
    }
    //查找协议
    discern_data_xy = ocr_discern('已阅读并同意', true)
    if (discern_data_xy['dis_data']) {
        //说明有协议
        click_coord(discern_data_xy['dis_data'], null, null,-100,null)
    }
    

    //点击登录
    sleep(1000)
    click_coord(discern_data['dis_data'], null, null)
    sleep(5000)
    discern_data = ocr_discern('允许', false)
    if (discern_data['dis_data']) {
        //点击
        click_coord(discern_data['dis_data'], null, null)
    }
}

/**
 * 提现页面--提现
 */
function withdraw_page(){
    while(true){
        click_coord(null, null, null);
       //从小的往大的点
        let gears = [{'text':'0.3元','num':3},{'text':'0.5元','num':1}
            ,{'text':'1.0元','num':1},{'text':'5.0元','num':1},{'text':'10.0元','num':1},{'text':'20.0元','num':1}];
        for (let gear of  gears){
            let boo = false;
            for(let i = 0; i< gear['num']; i++){
                let discern_gears = ocr_discern(gear['text'], true);
                console.log('discern_gears',discern_gears);
                if (discern_gears['dis_data']){
                    boo = true;
                    //点击
                    click_coord(discern_gears['dis_data'], null, null);
                    sleep(1000);
                    //点击提现
                    let discern_data = ocr_discern('提现', false);
                    if (!discern_data['dis_data']) {
                        //说明没有提现按钮,下次再提现
                        colse_js();
                        return;
                    }
                    click_coord(discern_data['dis_data'], null, null);
                    sleep(1000);
                    //判断提现金额
                    discern_data = ocr_discern('还差', true);
                    if (discern_data['dis_data']){
                        console.log('已经没有可提金额了');
                        colse_js();
                        return;
                    }
                }
            }
            if (!boo){
                console.log('不在提现页面，退出');
                return;
            }
        }
        sleep(1000);
    }
}



/**
 * 提现
 */
function  withdraw(){
    // is_task_finish = true
    // is_video_finish = true
    //任务完成 和 刷视频完成 就可以去提现了
    if(is_task_finish && is_video_finish){
        //点击提现
        console.log('---1---');
        let discern_data = ocr_discern('我的', false);
        if (discern_data['dis_data']) {
            click_coord(discern_data['dis_data'], null, null);
        }
        console.log('---2---');
        //这边会弹窗，延迟个3秒再次触发下点击让他找关闭按钮
        sleep(3000);
        click_coord(discern_data['dis_data'], null, null);
        //显示在提现页面 有分两种提现
        discern_data = ocr_discern('我的宝石', true);
        log('---我的宝石---', discern_data);
        if (discern_data['dis_data']){
            console.log('---3---');
            //我的宝石
            click_coord(discern_data['dis_data'], null, null);
            sleep(1000);
            //挡位
            withdraw_page();
        }
        discern_data = ocr_discern('我的余额', true);
        console.log('---我的余额---', discern_data);
        if (discern_data['dis_data']){
            //我的余额
            click_coord(discern_data['dis_data'], null, null);
            sleep(1000);
            withdraw_page();
        }
        console.log('---5---');
        //判断可提现的最大金额
    
    }
}



/**
 * 签到
 */
function sign_in() {
    //点击签到
    let discern_data = ocr_discern('今日签到', true)
    if (!discern_data['dis_data']) {
        //说明没有签到按钮,下次再签到
        return;
    }
    //点击签到
    click_coord(discern_data['dis_data'], null, null)
}

/**
 * 领取现金
 */
function receive_cash() {
    //点击领取
    let discern_data = ocr_discern('领现金', false)
    if (!discern_data['dis_data']) {
        //说明没有领取按钮,下次再领取
        return;
    }
    click_coord(discern_data['dis_data'], null, null)
}


/**
 * 赚宝石 - 高额宝箱
 */
function receive_cash() {
    //点击领取
    let discern_data = ocr_discern('可领取', false)
    if (!discern_data['dis_data']) {
        //说明没有领取按钮,下次再领取
        return;
    }
    click_coord(discern_data['dis_data'], null, null,null,100)
}


/**
 * 安装app
 */
function install_app() {
    try{
        is_install_app = true;
        //点击下载
        let discern_data = ocr_discern('继续安装', true)
        if (!discern_data['dis_data']) {
            //说明没有下载按钮,下次再下载
            return false;
        }
        //需要勾选
        let gx_lsit = ['了解风险','已了解','我同意']
        let boo = false;
        for (let gx of  gx_lsit){
            let discern_data_ys = ocr_discern(gx, true)
            if (discern_data_ys['dis_data']) {
                click_coord(discern_data_ys['dis_data'], null, null,null,null,'继续安装');
                console.log('22222');
                boo = true;
                break;
            }
            sleep(1000)
        }
        if (!boo) {
            console.log('---没有隐私按钮---');
          return false;
        }
        sleep(1000);  
        hid.keyWrite(installPassword, 1000);
        sleep(2000);
        return true;
    }catch(e){
        console.log('install_app异常',e);
    }finally{
        is_install_app = false;
    }
}



/**
 * 单任务模式
 */
function task() {
    //打开应用
    is_open_app();
    //处理弹窗
    dispose_popup();
    //任务分发
    task_distribute();
}

/**
 * 异常检测
 */
function anomaly() {
    //异常检测
    //检测是否在app下
    if (!is_install_app) {
      is_open_app()
    }
    //判断是否卡住某个页面
    let ocr_data = ocr_discern(null, true)
    let new_date = new Date().getTime();
    if (!app_closetime) {
        app_closetime = new Date().getTime();
    }
    if (new_date - app_closetime > page_err_time) {
        console.log('到达刷新页面时间')
        let interface_boo = interface_comparison(ocr_data['old_data'])
        if (interface_boo) {
            utils.stopAppByPackageName(hid, APP_PACKAGE_NAME, 3000);
        }
        app_closetime = new_date
    }
    sleep(5000)
}





function colse_js() {
    console.log('结束脚本');
    main_thread_state = false;
    log("-----结束运行----");
    log("-----所有子线程已停止----");
    console.log('脚本结束---欢迎下次使用');
    finish();
}

events.on("exit", function () {
    colse_js();
});


/**
 * 主线程 任务 or 刷视频
 */
function main() {
    console.log('开始执行主线程');
    let start_time = new Date().getTime();
    //这边就循环打印线程状态
    while (main_thread_state) {
        //60分钟停止运行
        if (new Date().getTime() - start_time > duration * 60 * 1000) {
            console.log(duration + '分钟停止运行');
            colse_js();
            break;
        }
        task();
        anomaly();
    }
}


console.log('开始执行脚本');
init();
main();
// install_app();
// withdraw();
// withdraw_page()


