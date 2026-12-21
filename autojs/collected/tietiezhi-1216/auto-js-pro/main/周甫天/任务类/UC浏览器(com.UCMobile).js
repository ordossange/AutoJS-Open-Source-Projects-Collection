/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时长（单位：分钟）",
    "default": 60
  },
  {
    "label": "任务",
    "type": "checkbox",
    "key": "tasks",
    "default": [
      "签到领金币",
      "看视频领元宝",
      "搜索",
      "去快手极速版领红包",
      "去头条看热点",
      "去支付宝农场领肥料",
      "去UC芭芭农场施肥",
      "上快手领红包",
      "去头条极速版赚现金",
      "吃饭补贴",
      "看短剧赚元宝",
      "开宝箱得元宝"
    ],
    "options": [
      { "value": "签到领金币", "label": "签到领金币" },
      { "value": "看视频领元宝", "label": "看视频领元宝" },
      { "value": "搜索", "label": "搜索" },
      { "value": "去快手极速版领红包", "label": "去快手极速版领红包" },
      { "value": "去头条看热点", "label": "去头条看热点" },
      { "value": "上快手领红包", "label": "上快手领红包" },
      { "value": "去头条极速版赚现金", "label": "去头条极速版赚现金" },
      { "value": "吃饭补贴", "label": "吃饭补贴" },
      { "value": "看短剧赚元宝", "label": "看短剧赚元宝" },
      { "value": "开宝箱得元宝", "label": "开宝箱得元宝" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "UC浏览器"; // 脚本名称
const APP_LABEL = "UC浏览器"; // 执行的app名称
const APP_PACKAGE_NAME = "com.UCMobile"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;


/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "签到领金币",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 20, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "看视频领元宝",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "搜索",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭补贴",
    btnWord: "去参与",
    enabled: false,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看短剧赚元宝",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得元宝",
    btnWord: "开宝箱得元宝",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "看广告领元宝",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  }
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  HOME_PAGE_WORD: [
    "首页",
    "小说",
    "菜单",
    "网盘",
    "我的",
    "收藏",
    "书架",
    "网盘",
    "消息",
    "会员中心",
    "我的暑假",
    "我的直播",
    "我的短剧",
    "人气主播",
    "短剧收藏",
    "玩芭芭农场",
    "福利猪领元宝",
  ],

  MONEY_PAGE_WORD: [
    "签到",
    "去下单",
    "去完成",
    "去参与",
    "已完成",
    "现金余额",
    "吃饭补贴",
    "今日任务",
    "去农场施肥",
    "上快手领红包",
    "看直播赚元宝",
    "看短剧赚元宝",
    "看视频领元宝",
    "去头条看热点",
    "开宝箱得元宝",
    "去UC芭芭农场施肥",
    "去头条极速版赚现金",
    "去快手极速版领红包",
    "去支付宝农场领肥料",
    "添加桌面组件并访问",
    "打开APP购买任意商品",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "同意", isEquals: true },
    { word: "始终打开", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "同意并登录", isEquals: true },
    { word: "本机号码一键登录", isEquals: true },
    { word: "立即登录", isEquals: false },
    { word: "我的", isEquals: true },
  ],
};
let first_run = true;
/* ===========================================方法======================================== */

// 登录
function login() {
  lilboo.log("开始执行登录流程...");
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(5000);
  const startTime = Date.now();
  const duration = 3 * 60 * 1000; // 登录超时时间
  while (Date.now() - startTime < duration) {
    sleep(2000);
    let ocrDate = lilboo.getOcr();


    let len = CONFIG.HOME_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, ocrDate);

    if (len >= 10 && !isLogin) {
      first_run = false;
      lilboo.log("已登陆")
      return true;
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let isClicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(word == "阅读并同意" ? pos.bounds.left + 10 : pos.x, pos.y);
      if (word == "我的") break;
      isClicked = true;
    }

    if (isClicked) continue;
    lilboo.handlePopups(ocrDate);
    Math.random() > 0.2 && lilboo.back(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  lilboo.stop(`登录超时，退出脚本`);
}

function ensureInMoneyPage() {
  let count = 0;
  const retry_count = 8;
  while (count++ < retry_count) {
    sleep(2000);

    let result = lilboo.getOcr();

    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);

    if (len >= 8 && result.some(r => r.text.includes("现金余额"))) return result;
    // 查找页面底部的"福利"或"赚钱"按钮

    lilboo.handlePopups(result);

    let homeLen = CONFIG.HOME_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;

    let moneyEnterBtn = lilboo.ocrWord("福利猪领元宝", true, null, result);
    if (homeLen >= 8 && moneyEnterBtn) {
      lilboo.click(moneyEnterBtn.x, moneyEnterBtn.y);
      continue;
    }

    if (homeLen >= 4) {
      lilboo.ocrClick("我的", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
      lilboo.ocrClick("我的", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
      continue;
    }

    lilboo.launchPackage(APP_PACKAGE_NAME);
    lilboo.back(2000);
  }

  utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
  lilboo.clearAll(`清除后台，重新进入${APP_LABEL}`);
  sleep(2000);
  lilboo.launchPackage(APP_PACKAGE_NAME);
  return false;
}
/* ===========================================任务======================================== */

function execute_tasks(result) {
  for (let task of TASKS) {
    // 过滤不可用任务和冷却内任务
    if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;

    // 查找当前页面内任务
    let button = lilboo.taskInfomation(task.name, task.btnWord, 100, result);
    if (!button) continue;

    task.lastExecutedTime = Date.now();
    lilboo.log(`冷却结束，执行任务：${task.name}`);

    lilboo.click(button.x, button.y);

    // 不同任务执行逻辑
    switch (task.name) {

      case "开宝箱得元宝":
        lilboo.handlePopups();
        return true;

      case "看视频领元宝":
      case "看广告领元宝":
        lilboo.adHandle();
        return true;

      case "搜索":
      case "看短剧赚元宝":
        sleep(3000)
        lilboo.click(device.width / 2 + random(-100, 100), device.height / 2 + random(-100, 100), 5000);
        return true;

      case "去头条看热点":
      case "上快手领红包":
      case "去快手极速版领红包":
      case "去头条极速版赚现金":
        let appResult = lilboo.getOcr();
        let openAppBtn = appResult.find(r => ["打开", "允许"].some(t => r.text == t));
        openAppBtn && lilboo.click(openAppBtn.x, openAppBtn.y, 5000);
        lilboo.launchPackage(APP_PACKAGE_NAME);
        return true;
    }
  }
  return false;
}

// 检查退出条件
function checkExitConditions() {
  function setRuntimes() {
    let runtimes = storage.get("runtimes", {});
    runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
    storage.put("runtimes", runtimes);
  }

  if (lilboo.isClose()) {
    setRuntimes()
    lilboo.log(`配置更新，退出脚本`);
    return true
  }
  if (!lilboo.isRoot && !lilboo.Hid.deviceState()) {
    while (true) {
      if (confirm("检测到HID失效,确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
        lilboo.log("用户取消HID连接，退出脚本");
        setRuntimes();
        return true;
      }
      lilboo.Hid = new Lilboo.tools.Hid();
      if (lilboo.Hid.deviceState()) {
        lilboo.log("HID重连成功");
        return false;
      }
      lilboo.log("重连失败");
    }
  }
  if (Date.now() - START_TIME > DURATION_TIME) {
    setRuntimes()
    lilboo.log(`脚本运行${duration}分钟，退出`);
    return true
  }
  return false
}

function runAllTasks() {
  lilboo.clearAll(`开始执行${APP_LABEL}`);
  runTask:
  while (true) {
    try {
      if (checkExitConditions()) return;

      if (first_run) login();
      if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);

      let taskExecuted = false;
      for (let i = 0; i < 3; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        lilboo.yoloClickOne();
        if (execute_tasks(result)) {
          taskExecuted = true;
          break;
        }

        lilboo.log(`没有任务执行，尝试上滑`);
        lilboo.popupHandleCount(!lilboo.handlePopups(result));
        lilboo.swipe("up");
      }

      // 执行任务后开始下一轮任务
      if (taskExecuted) continue;

      // 没有任务执行，观看主页
      lilboo.log(`当前没有可执行任务，看5分钟视频`);
      lilboo.back()
      let home_button = lilboo.ocrWord("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y, 1000);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      let entered = false;
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        if (!entered) {
          let t = lilboo.getOcr().find(i => /^\d{1,2}:\d{2}$/.test(i.text));
          entered = !!t;
          entered ? lilboo.click(t.x, t.y) : lilboo.swipe("up");
          continue;
        }
        lilboo.log("上滑看视频...");
        lilboo.swipe("up");
        sleep(random(15000, 25000));
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}


function main() {
  lilboo.KEY_WORDS.unshift({ word: "同意并进入", isEquals: true })
  runAllTasks();
}

module.exports = main;