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
      "看广告领奖励",
      "每日三餐补贴",
      "福利看看赚",
      "简单赚",
      "抖音电商逛逛赚",
      "换现金"
    ],
    "options": [
      { "value": "看广告领奖励", "label": "看广告领奖励" },
      { "value": "每日三餐补贴", "label": "每日三餐补贴" },
      { "value": "福利看看赚", "label": "福利看看赚" },
      { "value": "简单赚", "label": "简单赚" },
      { "value": "抖音电商逛逛赚", "label": "抖音电商逛逛赚" },
      { "value": "换现金", "label": "换现金" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "中青看点"; // 脚本名称
const APP_LABEL = "中青看点"; // 执行的app名称
const APP_PACKAGE_NAME = "cn.youth.news"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;


/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "看广告领奖励",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "每日三餐补贴",
    btnWord: "去补领",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  // {
  //   name: "福利看看赚",
  //   btnWord: "去完成",
  //   enabled: true,
  //   cooldown: 1000 * 60 * 5,
  //   lastExecutedTime: 0,
  // },
  {
    name: "简单赚",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "抖音电商逛逛赚",
    btnWord: "去观看",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "换现金",
    btnWord: "换现金",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  }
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
    "邀请码",
    "百宝箱",
    "我的青豆",
    "今日青豆",
    "提现兑换",
    "快速赚钱",
    "提现记录",
    "我的钱包",
    "早起打卡",
    "好友红包",
    "阅读打卡",
    "常用工具",
    "发布内容",
    "在线客服",
    "问题反馈",
    "我的客服",
    "扫码领红包",
    "填写邀请码",
    "健康手指操",
  ],
  MONEY_PAGE_WORD: [
    "首页",
    "任务",
    "我的",
    "好友",
    "提现",
    "换现金",
    "小视频",
    "简单赚",
    "去开启",
    "去完成",
    "去邀请",
    "去签到",
    "去领取",
    "去阅读",
    "去补领",
    "去观看",
    "打卡赚",
    "购物返利",
    "邀请好友",
    "高额任务",
    "我的现金",
    "我的青豆",
    "兑换规则",
    "领分享奖励",
    "体验领青豆",
    "看20篇文章",
    "看广告奖励",
    "看广告领青豆",
    "每日三餐补贴",
    "百度智慧问答",
    "今日签到奖励",
    "抖音电商逛街赚",
    "邀请亲友一起赚",
    "看视频文章领青豆",
    "开启每日领红包提醒",
    "新用户前7天专属奖励",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "始终打开", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "立即登录", isEquals: false },
    { word: "我知道了", isEquals: true },
    { word: "阅读并同意", isEquals: false },
    { word: "微信登录", isEquals: false },
    { word: "同意并登录", isEquals: true },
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

    if (len >= 6 && !isLogin) {
      first_run = false;
      lilboo.log("已登陆")
      return true;
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let isClicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      isClicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(word == "阅读并同意" ? pos.bounds.left - 10 : pos.x, pos.y);
    }

    if (isClicked) continue;
    lilboo.handlePopups(ocrDate);
    lilboo.back(2000);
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

    if (len >= 8 && lilboo.ocrWord("我的青豆", false, [0, 0, device.width, device.height * 0.2], result)) return result;

    lilboo.handlePopups(result);

    let detailBtn = lilboo.ocrWord("详情", false, [0, 0, device.width, device.height * 0.1], result);
    if (len >= 8 && detailBtn) {
      lilboo.click(detailBtn.x, detailBtn.y);
      continue;
    }

    let missionBtn = lilboo.ocrWord("任务", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
    if (len >= 4 && missionBtn) {
      lilboo.click(missionBtn.x, missionBtn.y);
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

      case "看广告领奖励":
        lilboo.adHandle();
        return true;

      case "每日三餐补贴":
        lilboo.ocrClick("看广告领错过补贴", true, null) && lilboo.adHandle();
        return true;

      case "百度智慧问答":
        sleep(5000);
        if (!lilboo.ocrClick("查看详情", true)) return true;
        sleep(10000);
        lilboo.back();
        lilboo.back();
        return true;

      case "换现金":
        lilboo.handlePopups();
        return true;

      case "简单赚":
        lilboo.ocrClick("去完成", true) && lilboo.adHandle();
        return true;

      case "抖音电商逛逛赚":
        let tiktokEndTime = Date.now() + 1000 * 35;
        while (Date.now() < tiktokEndTime) {
          Math.random() < 0.8 ? lilboo.swipe("up") : lilboo.swipe("down");
          sleep(random(3000, 5000));
        }
        return true;

      case "福利看看赚":
        if (lilboo.ocrClick("去完成", true)) return true;
        let welfareEndTime = Date.now() + 1000 * 60 * 5;
        while (Date.now() < welfareEndTime) {
          let result = lilboo.getOcr([0, device.height * 0.9, device.width, device.height * 0.1]);
          if (lilboo.ocrWord("任务已完成", false, null, result)) return true;
          if (lilboo.ocrWord("点击文章", false, null, result)) {
            lilboo.back();
            lilboo.click(random(device.width * 0.3, device.width * 0.7), random(device.height * 0.3, device.height * 0.7));
          }
          if (lilboo.ocrWord("滑动页面", false, null, result)) {
            lilboo.swipe("up");
          }
          sleep(3000);
        }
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
      for (let i = 0; i < 4; i++) {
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
      lilboo.log(`当前没有可执行任务，看文章5分钟`);
      let home_button = lilboo.ocrWord("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 10分钟
      let count = 0;
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        let homeResult = lilboo.getOcr();
        let len = CONFIG.HOME_ELEMENT.filter(w => homeResult.some(r => r.text.includes(w))).length;
        lilboo.handlePopups(homeResult);
        if (count > 10) break;
        if (len <= 8) {
          lilboo.launchPackage(APP_PACKAGE_NAME);
          lilboo.back();
          count++;
          continue;
        };
        count = 0;
        lilboo.log("上滑看文章...");
        lilboo.swipe("up");
        sleep(random(3000, 5000));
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