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
      "首次订阅节目",
      "收听5分钟",
      "听书领金币",
      "开宝箱领金币",
      "福利天天赚",
      "看视频",
      "领取喝水补贴",
      "看广告得金币",
      "翻卡赢",
      "看广告签到领",
      "去补签",
      "限时领金币"
    ],
    "options": [
      { "value": "首次订阅节目", "label": "首次订阅节目" },
      { "value": "收听5分钟", "label": "收听5分钟" },
      { "value": "听书领金币", "label": "听书领金币" },
      { "value": "开宝箱领金币", "label": "开宝箱领金币" },
      { "value": "福利天天赚", "label": "福利天天赚" },
      { "value": "看视频", "label": "看视频" },
      { "value": "领取喝水补贴", "label": "领取喝水补贴" },
      { "value": "看广告得金币", "label": "看广告得金币" },
      { "value": "翻卡赢", "label": "翻卡赢" },
      { "value": "看广告签到领", "label": "看广告签到领" },
      { "value": "去补签", "label": "去补签" },
      { "value": "限时领金币", "label": "限时领金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "喜马拉雅极速版"; // 脚本名称
const APP_LABEL = "喜马拉雅极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ximalaya.ting.lite"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "首次订阅节目",
    btnWord: ["去订阅", "领奖励"],
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "收听5分钟",
    btnWord: ["收听", "领奖励"],
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "听书领金币",
    btnWord: /^领金币$/,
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
  {
    name: "福利天天赚",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看视频",
    btnWord: /^看视频$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "领取喝水补贴",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "看广告得金币",
    btnWord: /^看广告$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "翻卡赢",
    btnWord: "去翻卡",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看广告签到领",
    btnWord: "看广告签到领",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "去补签",
    btnWord: /^去补签$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "限时领金币",
    btnWord: /^限时领金币$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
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
    "订阅",
    "喜欢",
    "历史",
    "下载",
    "免费会员",
    "喝水赚钱",
    "抢会员",
    "帮助与客服",
    "设置",
  ],

  MONEY_PAGE_WORD: [
    "首页",
    "听过",
    "福利",
    "赚钱",
    "我的",
    "福利中心",
    "金币中心",
    "金币",
    "现金余额",
    "连签7天",
    "抽惊喜大奖",
    "看广告签到领",
    "看广告得金币",
    "看广告",
    "翻卡赢",
    "去翻卡",
    "翻个位",
    "翻十位",
    "翻百位",
    "限时领金币",
    "我的金币",
    "去提现",
    "新人福利",
    "首次订阅节目",
    "收听5分钟",
    "限时每日提现",
    "登录喜马拉雅",
    "芭芭农场",
    "去领取",
    "听书领金币",
    "去听书",
    "福利天天赚",
    "看咨询领金币",
    "看视频",
    "领取喝水补贴",
    "答题领金币",
    "每日签到",
    "去查看",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "我知道了", isEquals: true },
    { word: "同意协议", isEquals: true },
    { word: "本机号码一键登录", isEquals: true },
    { word: "点击登录", isEquals: true },
    { word: "同意并登录", isEquals: true },
    { word: "我的", isEquals: true },
    { word: "未登录", isEquals: true },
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
      lilboo.click(pos.x, pos.y);
      if (word == "未登录" || word == "我的") break;
      isClicked = true;
    }

    if (isClicked) continue;
    lilboo.handlePopups(ocrDate);
    Math.random() > 0.8 && lilboo.back(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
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

    if (len >= 8 && lilboo.ocrWord("规则", true, [0, 0, device.width, device.height * 0.2], result)) return result;

    lilboo.handlePopups(result);

    let detailBtn = lilboo.ocrWord("详情", false, [0, 0, device.width, device.height * 0.2], result);
    if (len >= 8 && detailBtn) {
      lilboo.click(detailBtn.x, detailBtn.y);
      continue;
    }

    let coinCenterBtn = lilboo.ocrWord("金币中心", true, [0, 0, device.width, device.height * 0.1], result);
    if (len >= 8 && coinCenterBtn) {
      lilboo.click(coinCenterBtn.x, coinCenterBtn.y);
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
      case "首次订阅节目":
        lilboo.ocrClick("订阅", true);
        return true;

      case "收听5分钟":
      case "听书领金币":
      case "开宝箱领金币":
        lilboo.handlePopups();
        return true;

      case "福利天天赚":
        let welfareEndTime = Date.now() + 1000 * 60;
        while (Date.now() < welfareEndTime) {
          sleep(random(4000, 8000));
          lilboo.swipe("up");
        }
        return true;

      case "看咨询领金币":
        if (!lilboo.ocrClick("去挑战", true)) return true;
        let watchEndTime = Date.now() + 1000 * 60 * 3;
        while (Date.now() < watchEndTime) {
          let result = lilboo.getOcr([0, device.height * 0.9, device.width, device.height * 0.1]);
          if (lilboo.ocrWord("已完成", false, null, result)) return true;
          if (lilboo.ocrWord("点击", false, null, result)) lilboo.ocrWord("点击", false, null, result)
          if (lilboo.ocrWord("滑动", false, null, result)) lilboo.swipe("up");
          sleep(3000);
        }
        return true;

      case "领取喝水补贴":
        lilboo.ocrClick("补打卡", true) && lilboo.ocrClick("看视频补卡", false) && lilboo.adHandle();
        return true;

      case "看视频":
      case "去补签":
      case "翻卡赢":
      case "限时领金币":
      case "看广告得金币":
      case "看广告签到领":
        lilboo.adHandle();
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
      for (let i = 0; i < 5; i++) {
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
        if (i == 3) lilboo.ocrClick("福利中心", true, [0, 0, device.width, device.height * 0.1], result);
      }

      // 执行任务后开始下一轮任务
      if (taskExecuted) continue;

      // 没有任务执行，观看主页
      lilboo.log(`当前没有可执行任务，听电台2分钟`);
      let home_button = lilboo.ocrWord("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(device.width / 2, home_button.y);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 2; // 10分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        lilboo.log("听电台中...");
        sleep(30000);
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