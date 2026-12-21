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
      "签到",
      "看广告赚金币",
      "红包雨",
      "翻卡赢金币",
      "开宝箱领金币"
    ],
    "options": [
      { "value": "签到", "label": "签到" },
      { "value": "看广告赚金币", "label": "看广告赚金币" },
      { "value": "红包雨", "label": "红包雨" },
      { "value": "翻卡赢金币", "label": "翻卡赢金币" },
      { "value": "开宝箱领金币", "label": "开宝箱领金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "汽水音乐"; // 脚本名称
const APP_LABEL = "汽水音乐"; // 执行的app名称
const APP_PACKAGE_NAME = "com.luna.music"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;


/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "签到",
    btnWord: "去签到",
    enabled: false,
    cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "红包雨",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "翻卡赢金币",
    btnWord: "去翻卡",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱领金币",
    btnWord: "开宝箱领金币",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  HOME_PAGE_WORD: [
    "关注",
    "粉丝",
    "获赞",
    "歌单",
    "下载",
    "历史播放",
    "视频",
    "收听总时长",
    "导入",
    "创建",
    "喜欢",
  ],

  MONEY_PAGE_WORD: [
    "发现",
    "听抖音",
    "音乐",
    "福利",
    "我的",
    "看广告赚金币",
    "去完成",
    "做任务",
    "我的资产",
    "福利中心",
    "金币收益",
    "现金收益",
    "去提现",
    "红包雨",
    "翻卡赢金币",
    "去翻卡",
    "去领取",
    "签到得金币",
    "开宝箱得金币",
    "翻卡领取",
    "去翻卡",
    "千位卡",
    "百位卡",
    "十位卡",
    "个位卡",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "我知道了", isEquals: true },
    { word: "点击登录", isEquals: true },
    { word: "我的", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "允许", isEquals: true },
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
    sleep(1000);
    let ocrDate = lilboo.getOcr();

    let isLogin = ocrDate.some(res => res.text.includes("登录"));


    let len = CONFIG.HOME_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;

    if (len >= 4 && isLogin) return lilboo.stop(`请手动登录后再执行该脚本`)

    if (len >= 6 && !isLogin) {
      first_run = false;
      return true;
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let isClicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      isClicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(pos.x, pos.y);
    }

    lilboo.launchPackage(APP_PACKAGE_NAME);
    lilboo.handlePopups(ocrDate);

    if (isClicked) continue;
    lilboo.back(2000);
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

    if (len >= 8 && result.some(r => r.text.includes("福利中心"))) return result;

    lilboo.handlePopups(result);

    let welfareBtn = lilboo.ocrWord("福利", true, [0, ~~(device.height * 0.8), device.width, ~~(device.height * 0.2)], result);
    if (len >= 4 && welfareBtn) {
      lilboo.click(welfareBtn.x, welfareBtn.y);
      continue;
    }

    Math.random() > 0.8 && lilboo.back();
    lilboo.launchPackage(APP_PACKAGE_NAME);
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

      case "翻卡赢金币":
      case "看广告赚金币":
        lilboo.adHandle();
        return true;

      case "红包雨":
        let now = Date.now();
        while (Date.now() < now + 10000) lilboo.click(device.width / 2 + random(-device.width * 0.4, device.width * 0.4), device.height * 0.7, 100);
        lilboo.handlePopups();
        return true;

      case "开宝箱领金币":
        lilboo.handlePopups();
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

      let result = ensureInMoneyPage();
      if (!result) continue runTask;
      if (execute_tasks(result)) continue;

      // 没有任务执行，观看主页
      lilboo.log(`当前没有可执行任务，听听歌`);

      let home_button = lilboo.ocrWord("福利", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(device.width / 2, home_button.y);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 2;
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        lilboo.log("上滑换歌...");
        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.swipe("up");
        sleep(random(30000, 60000));
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}


function main() {
  runAllTasks();
}

module.exports = main;