// $debug.setMemoryLeakDetectionEnabled(true);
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

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "治愈小院"; // 脚本名称
const APP_LABEL = "治愈小院"; // 执行的app名称
const APP_PACKAGE_NAME = "com.whyd.zyxy"; // 执行的app包名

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

// 创建固定容量线程池
const pool = threads.pool({
    corePoolSize: 4,    // 常驻线程数
    maxPoolSize: 8,     // 最大线程数
    keepAliveTime: 30   // 空闲线程存活时间(秒)
});

//初始基本参数
let screen_example = null;
let ocr_example = null;
let is_updating = false; // 线程锁，防止更新时被其他操作干扰
let is_updating_ocr = false; // 线程锁，防止更新时被其他操作干扰
let click_list = []; // 点击列表
let click_save_count = 15;


function set_click_list(click_logo){
    if(click_list.length > click_save_count){
        //只保存最后save_count-1个元素
        for (let i = 0; i < click_list.length - click_save_count + 1; i++) {
            click_list.shift(); // 移除第一个元素
        }
    }
    click_list.push(click_logo);
}

function get_click_repeat(click_logo){
    let boo = true;
    if(click_list.length < click_save_count){
        return false;
    }
    for (let i = 0; i < click_list.length; i++) {
        if(click_list[i] != click_logo){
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
 * 启动后台线程更新ocr和截图
 */
threads.start(function () {
    while (true) {
        // console.log('启动后台线程更新截图');
        try{
            // 加锁，防止其他操作访问正在更新的资源
            is_updating = true;
            let start = Date.now();
            // 回收旧截图资源
            if (screen_example != null && screen_example.isRecycled()) {
                screen_example.recycle();
                screen_example = null;
            }
            // 获取新截图
            // console.log('---获取新截图---');
            screen_example = captureScreen();
            // console.log('---获取新截图完成---');
            // 获取ocr识别结果
            let ocr = $ocr.create({});
            ocr_example = ocr.detect(screen_example);
            ocr.release();
            // 解锁
            is_updating = false;
        }catch(e){
        }
        sleep(500);
    }
});

/**
 * 获取当前最新的截图对象
 */
function get_screen_example() {
    // 等待更新完成后再返回结果
    while (is_updating) {
        sleep(100); // 短暂等待避免阻塞
    }
    return screen_example;
}


/**
 * 页面识别
 */
function get_ocr_page_example(){
   // 等待更新完成后再返回结果
   while (is_updating) {
        sleep(100); // 短暂等待避免阻塞
    }
    return ocr_example;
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
    log("xx点击位置：" + pos.x + "," + pos.y);
    set_click_list('x');
    hid.mouseClick(pos.x, pos.y);
    return true;
  };



let collect_logo = '2倍领取'
//刷1分钟视频
let voide_time = 60 * 1 * 1000;
//页面卡住异常的时间
let page_err_time = 60 * 2 * 1000;
// 用于存储上一次的页面数据
let lastPage = null;
//app关闭时间
let app_closetime = null;
//主线程标识状态
let main_thread_state = true;
//检测的app包名
let packageName = "治愈小院";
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

const click_logo_list = ['抓住奖励机会', '继续观看','立即退出', '立即下载','免费下载', '下载应用','点击广告拿奖励', '取消', '查看广告', '立即领取', '领取宝石', '加载超时', '残忍离开', '点击或滑动免看'];
const no_click_logo_list = ['奖励将于', '跳过', '免看本次广告', '秒后发放'];

/**
 * 基于ocr识别结果 鼠标点击
 * @param {*} item ocr识别结果
 * @param {*} centerX 点击x坐标
 * @param {*} centerY 点击y坐标
 * @param {*} offsetX 偏移x坐标
 * @param {*} offsetY 偏移y坐标
 */
// 在click_coord函数开头增加线程互斥锁

function click_coord(item, centerX, centerY, offsetX, offsetY) {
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
            sleep(1000);
        }
        //这里做额外需要判断的 这边线程处理 该逻辑   -有时候点击完就弹广告了 不可控
        let new_data = ocr_discern(null, true, null);
        if (new_data && new_data['old_data'] && new_data['old_data'] != {}) {
            let discern_data = ocr_msg_dispose(new_data['old_data'], collect_logo, true, '2倍领取可额外赠送')
            if (discern_data) {
                click_coord_end(discern_data, null, null);
            }
            discern_data = ocr_msg_dispose(new_data['old_data'], '领', false, null)
            if (discern_data) {
                click_coord_end(discern_data, null, null);
            }

            for (let logo of click_logo_list) {
                discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, null)
                if (discern_data) {
                    console.log('点击：', logo, '---坐标', discern_data.bounds.left, discern_data.bounds.top, '---文本', discern_data.text);
                    click_coord_end(discern_data, null, null);
                }
            }
            for (let logo of no_click_logo_list) {
                discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, null)
                if (discern_data) {
                    console.log('no---不点击：', logo, '---坐标', discern_data.bounds.left, discern_data.bounds.top, '---文本', discern_data.text);
                    return;
                }
            }
            //这里做判断 是否需要点x
            if(yolo_hidClickFirst("2", ["X"])){
                //需要关闭
                console.log('关闭xx');
            }
            
        }
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'click异常', e.stack); // 红色文本
        return {old_data: [], dis_data: null};
    }
}


function click_coord_end(item, centerX, centerY, offsetX, offsetY) {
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
            set_click_list(text);
            hid.mouseClick(centerX, centerY, 300);
            sleep(200);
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
 * @returns 返回处理后的内容
 */
function ocr_msg_dispose(result, msg, is_include, exclude) {
    if (!result || !msg) {
        return null
    }
    let msg_tmpe = ''
    // 遍历所有OCR识别到的文字块
    for (let item of result) {
        let text = item.text;       // 获取文字内容
        msg_tmpe = msg_tmpe +'['+ text+']，'
        // 打印信息
        if (((!is_include || is_include === false) && text === msg) || (is_include && text.indexOf(msg) > -1) && (!exclude || text.indexOf(exclude) === -1)) {
            return item
        }
    }
    return null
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
        // 5. 结果后处理（缓存机制）
        const ocr_msg_item = ocr_msg_dispose(result, msg, is_include, exclude);
        return {old_data: result ? result : [], dis_data: ocr_msg_item};
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'OCR异常', e.stack); // 红色文本
        return {old_data: [], dis_data: null};
    }
}





/*********************************** 智能场景  ***********************************/
function scene_analysis() {
    //场景解析 ---智能判断当前页面是什么页面，并且最理想的点击目标


  
}


scene_analysis();








//可做任务列表
task_list = ['看6个不同视频', '看3分钟视频', '看5分钟视频', '看10分钟视频']


/**
 * 做任务
 */
function do_tasks() {
    console.log("做任务 做任务");
    let discern_data = ocr_discern('发现', true);
    if (!discern_data || !discern_data['dis_data']) {
        return;
    }
    sleep(2000)
    //正常，点击该页面
    console.log('正常，点击该页面');
    click_coord(discern_data['dis_data'], null, null)
    //这边重新获取下任务页面的数据
    discern_data = ocr_discern(null, false)
    console.log('任务页面数据', discern_data);
    //签到
    sign_in()
    //领现金
    receive_cash()
    //任务页面ocr数据
    let task_ocr_data = discern_data['old_data']
    // console.log('任务页面:',discern_data['old_data']);
    for (let task_name of task_list) {
        let task_ocr_item = ocr_msg_dispose(task_ocr_data, task_name, true)
        if (task_ocr_item) {
            console.log('任务：', task_name, '数据：', task_ocr_item);
            //获取任务状态
            let item_state = get_ocr_relative_item(task_ocr_data, task_name, true, 1)
            console.log('状态：', item_state);
            if (!item_state) {
                //状态异常
            }
            console.log('item_state.text---', item_state['text']);
            if (item_state['text'].indexOf('领取') > -1) {
                //完成
                //直接点击
                click_coord(item_state, null, null)
                continue
            }
        }
    }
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
            discern_data = ocr_discern(null, false)
            if (discern_data && discern_data['old_data']) {
                // console.log('判断是否有可领取标识');
                let item = ocr_msg_dispose(discern_data['old_data'], '可领取', true, null)
                if (item) {
                    //有可领取标签
                    //直接领取
                    click_coord(item, null, null, null, 100)
                    sleep(500)
                }
                //往下滑
                hid.mouseSwipe(device.width / 2, device.height - (device.height * 0.3), device.width / 2, device.height * 0.1, 300);
            }
            sleep(2000)
        }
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
 * 单任务模式
 */
function task() {
    //空点击
    click_coord(null, null, null)
    //做任务
    do_tasks()
    
    //刷视频
    video_sliding_down()
        
}

/**
 * 异常检测
 */
function anomaly() {
    //异常检测
    //检测是否在app下
    is_open_app()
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
            utils.stopAppByPackageName(hid, "com.kling.hbao", 3000);
        }
        app_closetime = new_date
    }
    sleep(2000)
}

thread_list = [{name: '任务线程', thread_fun: null, fun: task}, {name: '异常检测线程', thread_fun: null, fun: anomaly}]

/**
 * 更新线程
 * @param {*} thread_name   线程名称
 * @param {*} thread_fun    线程函数
 */
function thread_upd(thread_name, thread_fun) {
    for (let thread of thread_list) {
        if (thread.name === thread_name) {
            thread.thread_fun = thread_fun;
        }
    }
}

/**
 * 获取线程
 * @param {*} thread_name   线程名称
 * @returns 返回线程
 */
function get_thread(thread_name) {
    for (let thread of thread_list) {
        if (thread.name === thread_name) {
            return thread;
        }
    }
}


/**
 * 线程启动
 */
function thread_start(thread_name) {
    // 任务线程
    if (thread_name) {
        //启动指定线程
        // console.log('重新开启线程：', thread_name);
        try {
            pool.execute(function () {
                thread_upd(thread_name, true);
                get_thread(thread_name)['fun']();
                thread_upd(thread_name, false);
            });
        } catch (e) {
            console.error(`启动线程 ${thread_name} 失败:`, e.stack);
        }
        return;
    }
    //启动所有线程
    for (let thread of thread_list) {
        console.log('准备开启线程：', thread.name);
        console.log(thread.fun);
        try {
            pool.execute(function () {
                thread_upd(thread.name, true);
                thread.fun();
                thread_upd(thread.name, false);
            });
            
        } catch (e) {
            console.error(`启动线程 ${thread.name} 失败:`, e.stack);
        }
    }
    console.log('all线程启动完成');
}

// let mainfun = null;




function colse_js() {
    console.log('结束脚本');
    main_thread_state = false;
    log("-----结束运行----");
    // sleep(1000);
    // 手动停止所有线程
    pool.shutdown();
    log("-----所有子线程已停止----");
    console.log('脚本结束---欢迎下次使用');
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
    thread_start(null);
    //这边就循环打印线程状态
    while (main_thread_state) {
        //60分钟停止运行
        if (new Date().getTime() - start_time > 60 * 60 * 1000) {
            console.log('10分钟停止运行');
            finish();
            colse_js();
            break;
        }
        for (let thread of thread_list) {
            try {
                let alive = thread.thread_fun;
                if (!alive) {
                    //重新启动线程
                    thread_start(thread.name)
                }
            } catch (e) {
                console.error(`检查线程 ${thread.name} 状态失败:`, e.stack);
            }
        }
        sleep(3000)
    }
    log("-----主线程已停止----");
}


console.log('开始执行脚本');
init();
main();



