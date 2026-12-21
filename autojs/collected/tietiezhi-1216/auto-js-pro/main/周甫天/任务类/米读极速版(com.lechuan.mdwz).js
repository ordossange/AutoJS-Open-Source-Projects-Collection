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
      "体验领金币",
      "签到领金币",
      "立即领取",
      "逛商城赚金币",
      "看视频领金币"
    ],
    "options": [
      { "value": "体验领金币", "label": "体验领金币" },
      { "value": "签到领金币", "label": "签到领金币" },
      { "value": "立即领取", "label": "立即领取" },
      { "value": "逛商城赚金币", "label": "逛商城赚金币" },
      { "value": "看视频领金币", "label": "看视频领金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "米读极速版"; // 脚本名称
const APP_LABEL = "米读极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.lechuan.mdwz"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "体验领金币",
    btnWord: /^体验领金币$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "签到领金币",
    btnWord: /^签到领金币$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "立即领取",
    btnWord: /^立即领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "逛商城赚金币",
    btnWord: "逛商城",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "看视频领金币",
    btnWord: "去观看",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
];
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  HOME_ELEMENT: [
    "首页",
    "任务",
    "我的",
    "关注",
    "推荐",
    "热点",
    "情感",
    "健康",
    "生活",
    "换现金",
    "小视频",
    "微信打款",
  ],
  MINE_PAGE_WORD: [
    "现金余额",
    "金币余额",
    "幸运摇骰",
    "集福卡",
    "体验领金币",
    "幸运大转盘",
    "我的钱包",
    "免下载小游戏",
    "千万奖金瓜分",
    "立即瓜分",
    "我的钱包",
    "会员",
  ],
  MONEY_PAGE_WORD: [
    "书城",
    "书架",
    "短剧",
    "福利",
    "我的",
    "换一批",
    "大转盘",
    "摇钱树",
    "去签到",
    "去体验",
    "去赚钱",
    "去阅读",
    "去听书",
    "去观看",
    "去完成",
    "去领取",
    "去打开",
    "立即领取",
    "番茄畅听",
    "视界淘金",
    "微信阅读",
    "每日福利",
    "今日签到",
    "福利中心",
    "特惠好物",
    "金币余额",
    "签到领金币",
    "体验领金币",
    "福利看看赚",
    "做任务赚钱",
    "打卡领现金",
    "米熊送福利",
    "阅读赚金币",
    "做任务赚钱",
    "开宝箱领金币",
    "看视频领金币",
    "逛商城赚金币",
    "逛商城赚金币",
    "每小时发奖励",
    "打开并试玩淘宝",
    "每天可领2000金币",
    "米熊送福利点点快乐",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "允许", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "我知道了", isEquals: true },
    { word: "同意授权", isEquals: true },
    { word: "立即登录", isEquals: false },
    { word: "一键登录", isEquals: false },
    { word: "同意并登录", isEquals: true },
    { word: "阅读并同意", isEquals: false },
    { word: "微信登录领取", isEquals: false },
    { word: "登录", isEquals: false },
    { word: "未登录", isEquals: true },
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


    let len = CONFIG.MINE_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, ocrDate);

    if (len >= 4 && !isLogin) {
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
    lilboo.launchPackage(APP_PACKAGE_NAME);
    Math.random() > 0.8 && lilboo.back();
  }
  lilboo.stop(`登录超时，退出脚本`);
}


function ensureInMoneyPage() {
  lilboo.launchPackage(APP_PACKAGE_NAME);
  let count = 0;
  const retry_count = 8;
  while (count++ < retry_count) {
    sleep(2000);

    let result = lilboo.getOcr();

    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);

    if (len >= 8 && lilboo.ocrWord("金币余额", false, [0, 0, device.width, device.height * 0.2], result)) return result;

    lilboo.handlePopups(result);

    let welfareCenterBtn = lilboo.ocrWord("福利中心", true, [0, 0, device.width, device.height * 0.1], result);
    if (len >= 8 && welfareCenterBtn) {
      lilboo.click(welfareCenterBtn.x, welfareCenterBtn.y);
      lilboo.swipe("down");
      sleep(1000)
      lilboo.swipe("down");
      continue;
    }

    let welfareBtn = lilboo.ocrWord("福利", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
    if (len >= 4 && welfareBtn) {
      lilboo.click(welfareBtn.x, welfareBtn.y);
      continue;
    }

    if (count % 2 == 0) lilboo.back();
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

      case "立即领取":
      case "签到领金币":
      case "签到领金币":
        lilboo.handlePopups();
        return true;

      case "体验领金币":
        let appResult = lilboo.getOcr();
        let openAppBtn = appResult.find(r => ["打开", "允许", "始终允许"].some(t => r.text == t));
        openAppBtn && lilboo.click(openAppBtn.x, openAppBtn.y, 5000);
        lilboo.launchPackage(APP_PACKAGE_NAME);
        return true;

      case "逛商城赚金币":
        let streetEndTime = Date.now() + 1000 * 60;
        while (Date.now() < streetEndTime) {
          lilboo.swipe("up");
          sleep(random(2222, 5555));
        }
        return true;

      case "授权语音权限赚金币":
        sleep(3000);
        lilboo.ocrClick("允许", false, [0, device.height * 0.7, device.width, device.height * 0.3])
        return true;

      case "吃饭补贴":
        let btn = lilboo.getOcr().find(item => /^(领取|补签).*补贴.*金币$/.test(item.text));
        btn && lilboo.click(btn.x, btn.y) && lilboo.handlePopups();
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
    setRuntimes()
    lilboo.log(`HID失效，退出脚本`);
    return true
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

        lilboo.handlePopups(result);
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
      lilboo.log(`当前没有可执行任务，看视频5分钟`);
      let home_button = lilboo.ocrWord("视频", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 10分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        lilboo.log("上滑看视频...");
        lilboo.swipe("up");
        sleep(random(8000, 15000));
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}


function main() {
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(item => item.word != "领取奖励")
  runAllTasks();
}

module.exports = main;