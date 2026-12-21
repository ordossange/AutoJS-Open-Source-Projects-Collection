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
var tools = require("./modules/tools");
var ocr = tools.ocr;
var utils = tools.utils;
var scan = tools.scan
var hid = new tools.Hid();

var yolo_config = [
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
];
let yoloRunner = new tools.Yolo([
    /* 小米大退必须携带模型 */
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    /* 华为大退垃圾桶 */
    { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] }
])

var yolo = new tools.Yolo(yolo_config);

/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置

const duration = config.duration || 31; // 脚本持续时长


/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "快领红包短视频"; // 脚本名称
const APP_LABEL = "快领红包短视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kling.hbao"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
    const finished = storage.get("finished", []);
    finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
    storage.put("finished", finished);
};

//初始基本参数
let screen_example = null;
let click_save_count = 3;


let is_video_finish = false; // 是否完成视频
let is_task_finish = false; // 是否完成任务
let is_install_app = false; // 是否安装app



let click_list = []; // 点击列表
/**
 * 写入点击列表
 * @param {} click_logo 点击元素名称
 */
function set_click_list(click_logo) {
    if (click_list.length > click_save_count) {
        //只保存最后save_count-1个元素
        for (let i = 0; i < click_list.length - click_save_count + 1; i++) {
            click_list.shift(); // 移除第一个元素
        }
    }
    click_list.push(click_logo);
}

/**
 * 读取点击列表
 * @param {} click_logo 点击元素名称 
 * @returns 
 */
function get_click_repeat(click_logo) {
    if (click_list.length < click_save_count) {
        return false;
    }
    let boo = true;
    for (let i = 0; i < click_list.length; i++) {
        if (click_list[i].indexOf(click_logo) == -1) {
            boo = false;
            break;
        }
    }
    return boo;
}






let ocr = $ocr.create({});

// 替代threshold函数的二值化实现
function customThreshold(img, threshold) {
    let bitmap = img.getBitmap();
    for (let i = 0; i < bitmap.length; i += 4) {
        let gray = 0.299 * bitmap[i] + 0.587 * bitmap[i + 1] + 0.114 * bitmap[i + 2];
        let value = gray > threshold ? 255 : 0;
        bitmap[i] = value;    // R
        bitmap[i + 1] = value;  // G
        bitmap[i + 2] = value;  // B
    }
    return images.copy(bitmap);
}


/**
 * 获取当前最新的截图对象
 */
function get_ocr_page_example() {
    try {
        // 回收旧截图资源
        if (screen_example != null) {
            // console.log('回收垃圾');
            screen_example.recycle();
            screen_example = null;
        }
        // 获取新截图
        screen_example = utils.screenshots();
        // let screen_img = images.grayscale(screen_example);
        // screen_img = customThreshold(screen_img, 160);
        // 获取ocr识别结果
        let ocr_example = ocr.detect(screen_example);
        // screen_img.recycle();
        // console.log('ocr识别结果：',ocr_example);
        return ocr_example;
    } catch (e) {
        log('获取ocr识别结果失败', e);
        return null;
    }
    // finally{
    //     if (ocr != null) {
    //         ocr.release();
    //     }
    // }
}


function get_screen_example() {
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
function yolo_findOne(yoloName, labels, region, config) {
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

function yolo_hidClickFirst(yoloName, labels, region, config) {
    var pos = yolo_findOne(yoloName, labels, region, config);
    if (!pos) return false;
    log("xx点击位置：" + pos.x + "," + pos.y);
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
let packageName = "快领红包短视频";
//启动app
is_open_app()

/**
 * 检测是否在app下
 */
function is_open_app() {
    //直接启动
    console.log('启动app');

    launchApp(packageName);
    // //延迟5秒做右滑
    // console.log('延迟10秒右滑');
    // sleep(10000);
    // hid.mouseSwipe(0, device.height * 0.5, device.width * 0.66, device.height * 0.5, 300);
    // console.log('右滑完成');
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

const filtering_info = [
    {
        text: '放弃福利',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '奖励将于',
        type: 'n',
        no_text: '立即领取,抓住奖励机会,放弃福利',
        no_list: null,
        contain_text: null
    },
    {
        text: '免看本次广告',
        type: 'n',
        no_text: '点击或滑动免看本次广告',
        no_list: null,
        contain_text: null
    },
    {
        text: '秒后发放',
        type: 'n',
        no_text: '立即领取,抓住奖励机会',
        no_list: null,
        contain_text: null
    },
    {
        text: '继续看|秒',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '去体验|秒',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '2倍领取',
        type: 'y',
        no_text: null,
        no_list: '2倍领取可额外赠送',
        contain_text: null
    },
    {
        text: '只领',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '安装(',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '安装（',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '继续安装',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '抓住奖励机会',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '继续观看',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '返回继续体验',
        type: 'y',
        no_text: '恭喜你成功获得奖励',
        no_list: null,
        contain_text: null
    },
    {
        text: '立即退出',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '立即下载',
        type: 'y',
        no_text: '实际金额,奖励已领取',
        no_list: null,
        contain_text: '奖励将于,免看本次广告,秒后发放,再逛'
    },
    {
        text: '免费下载',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '下载应用',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '点击广告拿奖励',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '取消',
        type: 'y',
        no_text: '继续安装',
        no_list: null,
        contain_text: null
    },
    {
        text: '查看广告',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '立即领取',
        type: 'y',
        no_text: '实际金额',
        no_list: null,
        contain_text: null
    },
    {
        text: '领取宝石',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '加载超时',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '残忍离开',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '点击或滑动免看',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '免费安装',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '跳过',
        type: 'y',
        no_text: '奖励将于,免费获取,立即获取,s|,s丨,我要直接拿奖励,后可领取,sl',
        no_list: null,
        contain_text: null
    },
    {
        text: '奖励已领取|跳过',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null,
        click_location: 'right'
    },
    {
        text: '直接赚宝石',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '同意并继续',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '同意',
        type: 'y',
        no_text: '已阅读并同意',
        no_list: '点击下方',
        contain_text: null
    },
    {
        text: '去领取奖励',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '再逛|后',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '我要直接拿奖励',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '关闭',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    },
    {
        text: '观看满|秒',
        type: 'y',
        no_text: null,
        no_list: null,
        contain_text: null
    }
]



const colse_logo_list = ['今日次数已达上限'];
const repeat_xx_list = ['秒后发放']

/**
 * 基于ocr识别结果 鼠标点击
 * @param {*} item ocr识别结果
 * @param {*} centerX 点击x坐标
 * @param {*} centerY 点击y坐标
 * @param {*} offsetX 偏移x坐标
 * @param {*} offsetY 偏移y坐标
 * @param {*} no_click_text 不需要点击的文本
 * @param {*} is_no_continue 是否需要点击后继续下面流程
 * @param {*} click_location 点击位置  left 左边  right 右边
 */
// 在click_coord函数开头增加线程互斥锁

function click_coord(item, centerX, centerY, offsetX, offsetY, no_click_text, is_no_continue, click_location) {
    try {
        if (item) {
            // log('---文本', item.text);
            //需要解析出x,y
            let left = item.bounds.left; // 左边界
            let top = item.bounds.top;   // 上边界
            let width = item.bounds.width();
            let height = item.bounds.height();
            if (click_location) {
                if (click_location == 'left') {
                    centerX = left + 20;
                } else if (click_location == 'right') {
                    centerX = left + width - 20;
                }
            } else {
                centerX = left + width / 2;
            }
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
            log("元素点击位置：" + centerX + "," + centerY, 'is_no_continue', is_no_continue);
            hid.mouseClick(centerX, centerY, 300);
            sleep(1000);
            if (is_no_continue) {
                return;
            }
        }
        //这里做额外需要判断的 这边线程处理 该逻辑   -有时候点击完就弹广告了 不可控
        let boo = false;
        let new_data = ocr_discern(null, true, null);
        let slide_right_logo = false;
        if (new_data && new_data['old_data'] && new_data['old_data'] != {}) {
            //判断需不需要登陆
            login(new_data);
            let discern_data = ocr_msg_dispose(new_data['old_data'], collect_logo, true, '2倍领取可额外赠送')
            if (discern_data) {
                click_coord_end(discern_data, null, null, null, null, no_click_text);
                boo = true;
            }
            discern_data = ocr_msg_dispose(new_data['old_data'], '领', false, null)
            if (discern_data) {
                click_coord_end(discern_data, null, null, null, null, no_click_text);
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

            for (let logo_info of filtering_info) {
                let logo = logo_info.text
                let type = logo_info.type;
                let no_text = logo_info.no_text;
                let no_list = logo_info.no_list;
                let contain_text = logo_info.contain_text;
                let click_location = logo_info.click_location;
                if (type == 'y') {
                    if (logo == '直接赚宝石' && is_task_finish && is_video_finish) {
                        continue;
                    }
                    discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, no_text, null, no_list, contain_text)
                    if (logo == '再逛|后' && discern_data) {
                        //是再逛，往下滑
                        hid.mouseSwipe(device.width / 2, device.height - (device.height * 0.3), device.width / 2, device.height * 0.1, 300);
                    }

                    if (logo == '去体验|秒' && discern_data) {
                        //取秒数
                        let numStr = discern_data.text.replace(/\D/g, '');
                        console.log('获取到体验秒数为:', numStr);
                        let num = numStr ? parseInt(numStr, 10) : null;
                        if (num) {
                            click_coord_end(ocr_msg_dispose(new_data['old_data'], '去体验', true, no_text, null, no_list), null, null, null, null, no_click_text, click_location);
                            sleep((num + 2) * 1000);
                        }
                    }
                    if (logo == '继续看|秒' && discern_data) {
                        //取秒数
                        let numStr = discern_data.text.replace(/\D/g, '');
                        console.log('获取到继续观看秒数为:', numStr);
                        let num = numStr ? parseInt(numStr, 10) : null;
                        if (num) {
                            sleep((num + 2) * 1000);
                        }
                    }
                    if (logo == '观看满|秒' && discern_data) {
                        //取秒数
                        let numStr = discern_data.text.replace(/\D/g, '');
                        console.log('获取到观看秒数为:', numStr);
                        let num = numStr ? parseInt(numStr, 10) : null;
                        if (num) {
                            click_coord_end(discern_data, null, null, null, null, no_click_text, click_location);
                            sleep((num + 2) * 1000);
                        }
                    }

                    let click_repeat = get_click_repeat(logo);
                    if (click_repeat) {
                        slide_right_logo = true;
                    }
                    if (discern_data && !click_repeat) {
                        // var pos = yolo_findOne("2", ["X"]);
                        // if(logo == '立即下载' && pos){
                        // }
                        // console.log('click_repeat:',click_repeat,'logo',logo);
                        console.log('点击：', logo, '---坐标', discern_data.bounds.left, discern_data.bounds.top, '---文本', discern_data.text);
                        click_coord_end(discern_data, null, null, null, null, no_click_text, click_location);
                        boo = true;
                    }
                } else if (type == 'n') {
                    discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, no_text)
                    let click_repeat = get_click_repeat(logo);
                    if (discern_data && !click_repeat) {
                        console.log('no---不点击：', logo, '---坐标', discern_data.bounds.left, discern_data.bounds.top, '---文本', discern_data.text);
                        if (!click_repeat) {
                            set_click_list('666');
                        } else {
                            set_click_list(discern_data.text);
                        }
                        return;
                    }
                }
            }
            //这里做判断 是否需要点x
            for (let logo of repeat_xx_list) {
                let no_text = null;
                discern_data = ocr_msg_dispose(new_data['old_data'], logo, true, no_text)
                if (discern_data) {
                    console.log('出现[' + logo + ']，不点xx');
                    boo = true;
                }
            }
            if (!boo && yolo_hidClickFirst("2", ["X", "<"])) {
                console.log('关闭xx或箭头');
                set_click_list('x');
                boo = true;
                return;
            }
            if (!boo) {
                let inapp = install_app();
                if (inapp) {
                    console.log('安装app成功');
                    return;
                }
                if (slide_right_logo) {
                    // console.log('向右滑动');
                    hid.mouseSwipe(0, device.height * 0.5, device.width * 0.66, device.height * 0.5, 300);
                }
            }
        }
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'click异常', e.stack); // 红色文本
        return { old_data: [], dis_data: null };
    }
}

/**
 * 点击动作
 * @param {} item 点击对象
 * @param {*} centerX  点击x坐标
 * @param {*} centerY 点击y坐标
 * @param {*} offsetX 偏移x坐标
 * @param {*} offsetY 偏移y坐标
 * @param {*} no_text 不包含内容
 * @param {*} click_location 点击位置  left:左边  right:右边，默认null是中间
 * @returns 
 */
function click_coord_end(item, centerX, centerY, offsetX, offsetY, no_text, click_location) {
    if (item) {
        text = item.text;
        //需要解析出x,y
        let left = item.bounds.left; // 左边界
        let top = item.bounds.top;   // 上边界
        let width = item.bounds.width();
        let height = item.bounds.height();
        if (click_location) {
            if (click_location == 'left') {
                centerX = left + 20;
            } else if (click_location == 'right') {
                centerX = left + width - 20;
            }
        } else {
            centerX = left + width / 2;
        }
        centerY = top + height / 2;
        if (offsetX) {
            centerX = centerX + offsetX
        }
        if (offsetY) {
            centerY = centerY + offsetY
        }
    }
    if (centerX && centerY) {
        if (!get_click_repeat(text)) {
            // console.log('click_repeat:',text);
            console.log('点击---坐标', centerX, centerY, '---点击文本---', text);
            if (text == '继续安装' && (!no_text || (no_text && no_text != text))) {
                //安装应用
                install_app();
            }
            set_click_list(text);
            hid.mouseClick(centerX, centerY, 300);
            sleep(100)
            if (text == '立即下载') {
                //应该进入到安装页面了
                //开始安装
                console.log('开始安装 | 暂时忽略');
                // discern_data = ocr_discern(null,false)
                // if(discern_data && discern_data['old_data']){
                //     console.log('安装ing...');
                //     dis_data = ocr_msg_dispose(discern_data['old_data'], '安装', true, null,true)
                //     console.log('dis_data:',dis_data);
                //     click_coord_end(dis_data)
                // }
            } else if (text.indexOf('可领取') > -1) {
                //看看有没2倍领取
                console.log('2倍领取');
                discern_data = ocr_discern(null, false)
                if (discern_data && discern_data['old_data']) {
                    console.log('2倍领取ing...');
                    dis_data = ocr_msg_dispose(discern_data['old_data'], collect_logo, true, null, true)
                    console.log('dis_data:', dis_data);
                    click_coord_end(dis_data)
                }
            }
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
 * @param {*} order_by 排序
 * @param {*} msg_excludes 排除内容
 * @param {*} contain 包含内容
 * @returns 返回处理后的内容
 */
function ocr_msg_dispose(result, msg, is_include, exclude, order_by, msg_excludes, contain) {
    if (!result || !msg) {
        return null
    }
    for (let item of result) {
        let text = item.text;
        if (exclude) {
            let excludes = exclude.split(',');
            for (let exclude_item of excludes) {
                if (text.indexOf(exclude_item) > -1) {
                    return null;
                }
            }
        }
    }

    if (contain) {
        let boo = false;
        let contain_arr = contain.split(',');
        for (let contain_item of contain_arr) {
            for (let item of result) {
                let text = item.text;
                if (text.indexOf(contain_item) > -1) {
                    boo = true;
                    break;
                }
            }
            if (boo) {
                break;
            }
        }
        if (!boo) {
            return null;
        }
    }
    // 遍历所有OCR识别到的文字块
    if (order_by) {
        for (let item of result.slice().reverse()) {
            let text = item.text;       // 获取文字内容
            // 打印信息
            let msgs = msg.split('|');
            // console.log('msgs',msgs);
            let boo = true;
            for (let msg_item of msgs) {
                if (((!is_include || is_include === false) && text === msg_item) || (is_include && text.indexOf(msg_item) > -1)) {
                } else {
                    //没找到
                    boo = false;
                    break;
                }
            }
            if (boo) {
                if (msg_excludes && msg_excludes.length > 0) {
                    let msg_excludes_arr = msg_excludes.split(',');
                    let boo = false;
                    for (let msg_exclude of msg_excludes_arr) {
                        if (text.indexOf(msg_exclude) > -1) {
                            boo = true;
                            break;
                        }
                    }
                    if (boo) {
                        continue;
                    }
                }
                return item
            }
        }
    } else {
        for (let item of result) {
            let text = item.text;       // 获取文字内容
            // 打印信息
            let msgs = msg.split('|');
            // console.log('msgs',msgs);
            let boo = true;
            for (let msg_item of msgs) {
                if (((!is_include || is_include === false) && text === msg_item) || (is_include && text.indexOf(msg_item) > -1)) {
                } else {
                    //没找到
                    boo = false;
                    break;
                }
            }
            if (boo) {
                if (msg_excludes && msg_excludes.length > 0) {
                    let msg_excludes_arr = msg_excludes.split(',');
                    let boo = false;
                    for (let msg_exclude of msg_excludes_arr) {
                        if (text.indexOf(msg_exclude) > -1) {
                            boo = true;
                            break;
                        }
                    }
                    if (boo) {
                        continue;
                    }
                }
                return item
            }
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
        result = get_ocr_page_example();
        // console.log('result：',result);

        // 5. 结果后处理（缓存机制）
        const ocr_msg_item = ocr_msg_dispose(result, msg, is_include, exclude);
        return { old_data: result ? result : [], dis_data: ocr_msg_item };
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'OCR异常', e.stack); // 红色文本
        return { old_data: [], dis_data: null };
    }
}




//可做任务列表
task_list = ['看6个不同视频', '看3分钟视频', '看5分钟视频', '看10分钟视频', '新人好礼']


/**
 * 做任务
 */
function do_tasks() {
    console.log('===做任务环节===');
    let discern_data = ocr_discern('发现', false);
    if (!discern_data || !discern_data['dis_data']) {
        return;
    }
    sleep(100)
    //正常，点击该页面
    console.log('===点击发现===');
    click_coord(discern_data['dis_data'], null, null, null, -100)
    //这边重新获取下任务页面的数据
    discern_data = ocr_discern(null, false)
    if (!discern_data || !discern_data['old_data']) {
        return;
    }
    let task_dispose = ocr_msg_dispose(discern_data['old_data'], '今日任务', true, null)
    if (!task_dispose) {
        return;
    }
    //签到
    let sign_in_boo = sign_in(discern_data)
    //领现金
    let receive_cash_boo = receive_cash(discern_data)
    //赚元宝
    let earn_gold_ingots_boo = earn_gold_ingots(discern_data)


    //任务页面ocr数据
    let task_ocr_data = discern_data['old_data']
    // console.log('任务页面:',discern_data['old_data']);
    let task_num = 0;
    for (let task_name of task_list) {
        let task_ocr_item = ocr_msg_dispose(task_ocr_data, task_name, true)
        if (task_ocr_item) {
            task_num = task_num + 1;
            // console.log('任务：', task_name, '数据：', task_ocr_item);
            //获取任务状态
            let item_state = get_ocr_relative_item(task_ocr_data, task_name, true, 1)
            // console.log('状态：', item_state);
            if (!item_state) {
                //状态异常
            }
            // console.log('item_state.text---', item_state['text']);
            if (item_state['text'].indexOf('领取') > -1) {
                //完成
                //直接点击
                click_coord(item_state, null, null)
                continue
            }
        }
    }
    if (!sign_in_boo && !receive_cash_boo && !earn_gold_ingots_boo && task_num <= 1) {
        //任务完成
        is_task_finish = true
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
        //跳
        click_coord(discern_data['dis_data'], null, null, null, -100)
        sleep(100)
        discern_data = ocr_discern(null, false)
        let look_related_discern = ocr_msg_dispose(discern_data['old_data'], "看相关", true, null)
        let look_gd_related_discern = ocr_msg_dispose(discern_data['old_data'], "更多", true, null)
        if (!look_related_discern && !look_gd_related_discern) {
            //没有看相关按钮
            return;
        }
        let start_time = new Date().getTime();
        while (new Date().getTime() - start_time < voide_time) {
            click_coord(null, null)
            discern_data = ocr_discern(null, false)
            if (discern_data && discern_data['old_data']) {
                // console.log('判断是否有可领取标识');
                let item = ocr_msg_dispose(discern_data['old_data'], '明日再来', true, null)
                if (item) {
                    //有明日再来标签 说明这个刷视频完成了
                    console.log('有明日再来标签 说明这个刷视频完成了');
                    is_video_finish = true;
                    break;
                }
                item = ocr_msg_dispose(discern_data['old_data'], '可领取', true, null)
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

function login(discern_data) {
    //点击登录
    login_discern = ocr_msg_dispose(discern_data['old_data'], '微信登录', false, null)
    if (!login_discern) {
        //说明不是登录页面
        return;
    }
    //查找协议
    let discern_data_xy = ocr_msg_dispose(discern_data['old_data'], '已阅读并同意', true, null)
    if (discern_data_xy) {
        //说明有协议
        console.log('discern_data_xy', discern_data_xy);
        console.log('device.width * -0.01', device.width * -0.01);
        click_coord(discern_data_xy, null, null, device.width * -0.01, null, null, true, 'left')
    }
    //点击登录
    click_coord(login_discern, null, null, null, null, null, true)
    sleep(3000)
    discern_data = ocr_discern('允许', false)
    if (discern_data['dis_data']) {
        //点击
        click_coord(discern_data['dis_data'], null, null, null, null, null, true)
    }
    sleep(10000)
}

/**
 * 提现页面--提现
 */
function withdraw_page() {
    while (true) {
        click_coord(null, null, null);
        //从小的往大的点
        let gears = [{ 'text': '0.3元', 'num': 3 }, { 'text': '0.5元', 'num': 1 }
            , { 'text': '1.0元', 'num': 1 }, { 'text': '5.0元', 'num': 1 }, { 'text': '10.0元', 'num': 1 }, { 'text': '20.0元', 'num': 1 }];
        for (let gear of gears) {
            let boo = false;
            for (let i = 0; i < gear['num']; i++) {
                let discern_gears = ocr_discern(gear['text'], true);
                // console.log('discern_gears',discern_gears);
                if (discern_gears['dis_data']) {
                    boo = true;
                    //点击
                    click_coord(discern_gears['dis_data'], null, null);
                    sleep(1000);
                    //点击提现
                    let discern_data = ocr_discern('提现', false);
                    if (!discern_data['dis_data']) {
                        //说明没有提现按钮,下次再提现
                        colse_js();
                        return true;
                    }
                    click_coord(discern_data['dis_data'], null, null);
                    sleep(3000);
                    discern_data = ocr_discern(null, false)
                    //判断提现金额
                    let discern_data_res = ocr_msg_dispose(discern_data, '还差', true)
                    if (discern_data_res) {
                        console.log('已经没有可提金额了');
                        colse_js();
                        return true;
                    }
                    discern_data_res = ocr_msg_dispose(discern_data, '提现成功', true)
                    if (discern_data_res) {
                        console.log('提现成功，金额:' + gear['text']);
                        // return true;
                    }
                }
            }
            if (!boo) {
                console.log('不在提现页面，退出');
                return false;
            }
        }
        sleep(1000);
    }
    return true;
}

let gemstone_withdraw = false
let balance_withdraw = false

/**
 * 提现
 */
function withdraw() {
    // is_task_finish = true
    // is_video_finish = true
    //任务完成 和 刷视频完成 就可以去提现了
    if (is_task_finish && is_video_finish) {
        //点击提现
        console.log('---1---');
        let discern_data = ocr_discern('我的', false);
        if (discern_data['dis_data']) {
            click_coord(discern_data['dis_data'], null, null);
            //这边会弹窗，延迟个3秒再次触发下点击让他找关闭按钮
            sleep(3000);
        }
        //显示在提现页面 有分两种提现
        discern_data = ocr_discern('我的宝石', true);
        if (discern_data['dis_data'] && !gemstone_withdraw) {
            console.log('---3---');
            //我的宝石
            click_coord(discern_data['dis_data'], null, null);
            sleep(1000);
            //挡位
            if (withdraw_page()) {
                gemstone_withdraw = true;
            }
        }
        discern_data = ocr_discern('我的余额', true);
        // console.log('---我的余额---', discern_data);
        if (discern_data['dis_data'] && !balance_withdraw) {
            //我的余额
            click_coord(discern_data['dis_data'], null, null);
            sleep(1000);
            if (withdraw_page()) {
                balance_withdraw = true;
            }
        }
    }
}



/**
 * 签到
 */
function sign_in(discern_data) {
    //点击签到
    console.log('===签到环节===');
    let qd_discern_data = ocr_msg_dispose(discern_data['old_data'], '今日签到', true, null)
    if (!qd_discern_data) {
        //说明没有签到按钮,下次再签到
        return false;
    }
    //点击签到
    console.log('签到');
    click_coord(qd_discern_data, null, null)
    return true
}

/**
 * 领取现金
 */
function receive_cash(discern_data) {
    //点击领取
    console.log('===领现金环节===');
    let xj_discern_data = ocr_msg_dispose(discern_data['old_data'], '我的喵币', true, null)
    if (!xj_discern_data) {
        //说明没有领取按钮,下次再领取
        return false;
    }
    console.log('领现金');


    click_coord(xj_discern_data, null, null)
    let ocr_msg = ocr_discern('当前喵币不足', true);
    if (ocr_msg && ocr_msg['dis_data']) {
        console.log('当前喵币不足');
        return false;
    }
    return true
}


/**
 * 赚宝石 - 高额宝箱
 */
function earn_gold_ingots(discern_data) {
    //点击领取
    console.log('===赚元宝环节===');
    let klq_discern_data = ocr_msg_dispose(discern_data['old_data'], '可领取', true, null)
    if (!klq_discern_data) {
        //说明没有领取按钮,下次再领取
        return false;
    }
    console.log('赚元宝');
    click_coord(klq_discern_data, null, null, null, device.height / 20)
    return true
}


/**
 * 安装app
 */
function install_app() {
    // try{
    //     is_install_app = true;
    //     //点击下载
    //     let discern_data = ocr_discern('继续安装', true)
    //     if (!discern_data['dis_data']) {
    //         //说明没有下载按钮,下次再下载
    //         return false;
    //     }
    //     //需要勾选
    //     let gx_lsit = ['了解风险','已了解','我同意']
    //     let boo = false;
    //     for (let gx of  gx_lsit){
    //         let discern_data_ys = ocr_discern(gx, true)
    //         if (discern_data_ys['dis_data']) {
    //             click_coord(discern_data_ys['dis_data'], null, null,null,null,'继续安装');
    //             boo = true;
    //             break;
    //         }
    //         sleep(1000)
    //     }
    //     if (!boo) {
    //       return false;
    //     }
    //     sleep(1000);  
    //     log('安装密码:',installPassword);
    //     hid.keyWrite(installPassword, 1000);
    //     sleep(2000);
    //     return true;
    // }catch(e){
    //     console.log('install_app异常',e);
    // }finally{
    //     is_install_app = false;
    // }
    is_install_app = false;
}



/**
 * 单任务模式
 */
function task() {
    //空点击
    click_coord(null, null, null);
    //提现
    withdraw();
    //做任务
    if (!is_task_finish) {
        do_tasks();
    }
    //刷视频
    if (!is_video_finish) {
        video_sliding_down();
    }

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
        // console.log('到达刷新页面时间')
        let interface_boo = interface_comparison(ocr_data['old_data'])
        if (interface_boo) {
            utils.clearAppBackground(hid, yoloRunner, 1500);
            // utils.stopAppByPackageName(hid, APP_PACKAGE_NAME, 3000);
        }
        app_closetime = new_date
    }

    //判断是否卡住提现页面 
    if (!is_task_finish || !is_video_finish) {
        ljtx = ocr_msg_dispose(ocr_data['old_data'], '立即提现', true)
        if (ljtx) {
            //右滑
            hid.mouseSwipe(0, device.height * 0.5, device.width * 0.66, device.height * 0.5, 300);
        }
    }
    // sleep(1000)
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
        //快结束5分钟开始提现
        if (new Date().getTime() - start_time > (duration - 10) * 60 * 1000) {
            console.log('快结束10分钟开始提现');
            is_task_finish = true
            is_video_finish = true
        }

        if (new Date().getTime() - start_time > duration * 60 * 1000) {
            console.log(duration + '分钟停止运行');
            colse_js();
            break;
        }
        task();
        anomaly();
        sleep(100);
    }
}


console.log('开始执行脚本');
main();
// install_app();
// withdraw();
// withdraw_page()




