/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时P长（单位：分钟）",
    "default": 60
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "趣看宝盒"; // 脚本名称
const APP_LABEL = "趣看宝盒"; // 执行的app名称
const APP_PACKAGE_NAME = "com.qukanbox.more.qkbh"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

//===========================================配置========================================

const TASKS = [
  {
    name: "看广告赚金条",
    btnWord: /^领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2, // 每2分钟一次
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱",
    btnWord: /^开宝箱/,
    enabled: true,
    cooldown: 1000 * 60 * 2, // 每2分钟一次
    lastExecutedTime: 0,
  },
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  GOLD_EGG_WORD: [
    "提现",
    "收藏",
    "分享",
    "选集",
    "完结",
    "金蛋大奖"
  ],

  MONEY_PAGE_WORD: [
    "短剧",
    "发现",
    "立即领钱",
    "福利",
    "我的",
    "我的金条",
    "我的现金",
    "去提现",
    "闯关换手机",
    "一键闯关",
    "神秘大奖",
    "连续签到",
    "看广告赚金条",
    "领取",
    "观看广告",
    "进行中",
    "观看短剧",
    "去完成",
    "解锁短剧",
    "开宝箱",
    "邀请好友",
    "去领钱",
  ],

  CLAIM_REWARD: [
    { word: "领", isEquals: true },
    { word: "专属看剧红包", isEquals: false },
    { word: "立即领取", isEquals: false },
  ],
  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "微信登录", isEquals: false },
    { word: "确定", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "打开", isEquals: true },
  ],
}
let first_run = true;
//===========================================任务========================================
//===========================================方法函数========================================

function ensureInMoneyPage() {
  const retry_count = 18;
  for (let count = 0; count < retry_count; count++) {
    sleep(3000)
    let result = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;

    lilboo.log(`检测到${len}个赚钱页面相关按钮`);

    if (len > 8 && lilboo.ocrWord("去提现", false, [0, 0, device.width, device.height * 0.2], result)) return lilboo.log("当前已在赚钱页面"), result;

    lilboo.handlePopups(result);

    let getMoney = lilboo.ocrWord("立即领钱", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
    if (len >= 4 && getMoney) {
      lilboo.click(getMoney.x, getMoney.y - 20);
      continue;
    }

    lilboo.back();
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
  lilboo.clearAll(`未成功进入赚钱页面,重新进入${APP_LABEL}`);
  lilboo.launchPackage(APP_PACKAGE_NAME);
  return false;
}

//===========================================任务调度========================================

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
    return true;
  }

  if (Date.now() - START_TIME > DURATION_TIME) {
    withdraw_deposit();
    setRuntimes()
    lilboo.log(`脚本运行${duration}分钟，退出`);
    return true
  }
  return false
}

function execute_tasks(result) {
  for (let task of TASKS) {
    if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;

    let button = lilboo.taskInfomation(task.name, task.btnWord, 100, result);
    if (!button) continue;

    task.lastExecutedTime = Date.now();
    lilboo.log(`冷却结束，执行任务：${task.name}`);
    lilboo.click(button.x, button.y);

    // 不同任务执行逻辑
    switch (task.name) {
      case "看广告赚金条":
        lilboo.adHandle();
        return true

      case "开宝箱":
        lilboo.ocrClick("立即领取", false) && lilboo.adHandle();
        return true
    }
  }
  return false;
}

function runAllTasks() {
  lilboo.clearAll(`开始执行${APP_LABEL}`);
  runTask:
  while (true) {
    try {
      if (checkExitConditions()) return;

      // if (first_run) login();
      if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);

      for (let i = 0; i < 2; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;
        if (execute_tasks(result)) continue runTask;

        lilboo.popupHandleCount(!lilboo.handlePopups(result));
        lilboo.log("上滑")
        !i && lilboo.swipe("up");
      }

      lilboo.log("去砸金蛋")
      let home_button = lilboo.ocrWord("短剧", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y - 20);
      lilboo.click(home_button.x, home_button.y - 300);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 10分钟
      while (Date.now() < endTime) {
        lilboo.log(`等待领取金蛋`)
        sleep(30000);
        if (checkExitConditions()) return;
        let goldEggResult = lilboo.getOcr();
        let len = CONFIG.GOLD_EGG_WORD.filter(w => goldEggResult.some(r => r.text.includes(w))).length;
        if (len <= 3) break;

        let claimRewardResult = lilboo.detectKeywords(CONFIG.CLAIM_REWARD, true, goldEggResult);
        for (let { word } of CONFIG.CLAIM_REWARD) {
          let pos = claimRewardResult[word];
          if (!pos) continue;
          lilboo.log(`检测到领取金蛋关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
          lilboo.click(pos.x, pos.y);
          lilboo.adHandle()
          continue runTask;
        }
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}

function main() {
  lilboo.KEY_WORDS.unshift(
    { word: "点击翻倍红包", isEquals: true },
    { word: "立即领取", isEquals: true },
    { word: "加速提现50元", isEquals: false },
    { word: "翻倍领取", isEquals: false },
  )
  runAllTasks();
}
module.exports = main