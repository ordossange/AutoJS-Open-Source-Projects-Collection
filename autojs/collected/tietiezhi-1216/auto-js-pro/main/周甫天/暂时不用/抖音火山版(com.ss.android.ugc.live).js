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
  }
]
// @configuration_end
var { Lilboo } = require("../modules/dev/lilboo");
var { utils, storage } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "抖音火山版【YoloHid】"; // 脚本名称
const APP_LABEL = "抖音火山版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.ugc.live"; // 执行的app包名
var lilboo = new Lilboo({
  PACKAGE_NAME: APP_PACKAGE_NAME,
  PASSWORD: installPassword || "a12345678",
})
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || lilboo.duration; // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "七天签到必得7元",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: /^点击领(?:\d+|金币)$/,
    btnWord: /^点击领(?:\d+|金币)$/,
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭打卡赚金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 3,
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得火苗",
    btnWord: "开宝箱得火苗",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
    completedCount: 0,
    maxCount: 3,
  },
  {
    name: "逛街得火苗",
    btnWord: "去逛街",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚火苗",
    btnWord: "看视频",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "看直播领火苗",
    btnWord: "去看看",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "限时任务赚火苗",
    btnWord: "去领取",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "七天签到必得5元",
    btnWord: "去领取",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
];

const CONFIG = {

  MONEY_PAGE_WORD: [
    "去签到",
    "去查看",
    "去逛街",
    "去看看",
    "看视频",
    "玩游戏",
    "开红包",
    "领红包",
    "去提现",
    "去领取",
    "赚火力",
    "日常任务",
    "火苗收益",
    "我的火苗",
    "限时福利",
    "签到领火苗",
    "天天拍作品",
    "逛街得火苗",
    "天天领红包",
    "火山小游戏",
    "开宝箱得火苗",
    "看直播领火苗",
    "看视频赚火苗",
    "发作品爆火苗",
    "限时任务爆火苗",
    "免费送好友现金",
    "发现通讯录好友",
    "好友助力开红包",
    "七天签到必得7元",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "同意", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "知道了", isEquals: false },
    { word: "打开", isEquals: true },
    { word: "我", isEquals: true },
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
    let result = lilboo.getOcr();

    const login_words = ["抖音商城", "观看历史", "我的钱包", "稍后再看", "作品", "收藏", "喜欢"];
    let len = login_words.filter(word => result.some(res => res.text.includes(word))).length;

    if (len >= 4) {
      lilboo.log(`已登陆`);
      first_run = false;
      return true;
    }

    if (lilboo.ocrWord("登录", false, null, result)) return lilboo.stop(`请手动登录后再执行该脚本`);

    let loginResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, result);
    let is_clicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = loginResult[word];
      if (!pos) continue;
      is_clicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.Hid.mouseClick(pos.x, pos.y);
      sleep(1000);
    }

    if (is_clicked) continue;
    lilboo.Hid.keyBack(1000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    lilboo.handlePopups(result);
  }
  lilboo.stop(`登录超时，退出脚本`);
}


function withdraw() {
  lilboo.log("开始执行提现流程...");
  /**********************************************************************************/
  let result = ensureInMoneyPage();
  if (!result) return lilboo.log(`未进入我的现金页面`), false;

  let { text } = lilboo.taskInfomation("我的现金", /\d+\.\d+/, 100, result);

  let my_balance = Number(text.replace(/[^0-9.]/g, ""));
  if (my_balance <= 0.3) return lilboo.log(`余额不足，无法提现`), false

  lilboo.log(`我的现金：${my_balance}元`)
  if (!lilboo.ocrClick("领现金", false, null, result)) return lilboo.log(`未找到领现金按钮`), false;

  sleep(2000);
  /**********************************************************************************/
  result = lilboo.getOcr();
  const withdraw_gears = [50, 20, 10, 2, 0.3]
  if (result.some(res => res.text.includes("新人专享"))) withdraw_gears.splice(4, 0, 1); //如果有新人专享，增加1块钱的可选提现金额

  let original_amount = withdraw_gears.find(m => my_balance >= m);
  if (!original_amount) return lilboo.log(`余额不足，无法提现`), false

  const amountBtn = result.find(res => res.text === (`${original_amount}元`));
  if (!amountBtn) return lilboo.log(`未找到提现金额按钮`), false;

  if (original_amount == 0.3 && result.some(res => res.text.includes("去看短剧赚金币"))) return lilboo.log(`观看短剧时长不足,无法提现`), false;

  lilboo.Hid.mouseClick(amountBtn.x, amountBtn.y);
  lilboo.ocrClick("立即提现", true, null, result);

  if (lilboo.ocrClick("分享微信", false)) {
    sleep(5000); //如果有分享到微信的按钮，就点一下，防止被微信识别为
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  sleep(5000);
  /**********************************************************************************/
  result = lilboo.getOcr();
  let wechat_button = lilboo.taskInfomation("提现至微信", "去绑定", 100, result);
  if (wechat_button) {
    lilboo.Hid.mouseClick(wechat_button.x, wechat_button.y);
    sleep(5000);
    lilboo.ocrClick("允许", true);
    sleep(3000);
  }

  lilboo.ocrClick("立即提现", true, null, result);
  sleep(3000);

  lilboo.ocrClick("确认无误", true);
  sleep(3000);

  if (!(lilboo.getOcr().some(res => res.text.includes("提现申请成功")))) return false

  lilboo.log(`提现成功: ${original_amount}元`)
  utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
  utils.submitEarnings(original_amount);
  return true;
}

function ensureInMoneyPage() {

  for (let i = 0; i < 8; i++) {
    let result = lilboo.getOcr();
    const topRegion = [0, 0, device.width, device.height * 0.1];
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    // 检查是否已在赚钱页面
    if (len >= 6 && lilboo.ocrWord("我的火苗", true, topRegion, result)) return result;

    // 在赚钱页面但不是在页面顶部，点击详情按钮
    let flameTop = lilboo.ocrWord("火苗", false, topRegion, result);
    if (len >= 6 && flameTop) {
      lilboo.yoloClickOne(null, ["X"])
      lilboo.hid_random_click(flameTop.x, flameTop.y);
      continue;
    }

    const homeElement = ["同城", "关注", "关注", "直播", "视频", "推荐", "商城", "首页", "朋友", "消息", "我", "免费送好友现金", "发现通讯录好友", "好友助力开红包"]
    let homeLen = homeElement.filter(w => result.some(r => r.text.includes(w))).length;
    let redPacket = images.findMultiColors(captureScreen(), "#ff4053", [[24, 30, "#fb862b"], [49, 61, "#ff294b"], [49, 0, "#fe3856"], [27, 29, "#f58630"], [7, 58, "#ff3243"], [0, 29, "#ffe9b5"], [26, 29, "#fe8b32"], [52, 27, "#ffd7b3"]], { threshold: [26] })
    if (homeLen >= 6 && redPacket) {
      lilboo.hid_random_click(redPacket.x, redPacket.y);
      continue;
    }

    // 其他情况
    lilboo.handlePopups(result);
    lilboo.Hid.keyBack();
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(2000);
  }

  // 多次尝试失败后的处理
  utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
  lilboo.clearAll(`多次未进入任务页面，重新进入${APP_LABEL}`);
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

    lilboo.log(`执行任务：${typeof task.name === "string" ? task.name : button.text}`);
    task.lastExecutedTime = Date.now();
    lilboo.hid_random_click(button.x, button.y, 3000);

    switch (task.name) {
      case "限时任务赚火苗":
        lilboo.adHandle();
        return true

      case "七天签到必得7元":
      case "签到":
        sleep(10000);
        lilboo.ocrClick("立即签到", false);
        return true

      case "开宝箱得火苗":
        task.completedCount++;
        lilboo.handlePopups();
        return true

      case "逛街得火苗":
        let endTime = Date.now() + 65 * 1000;
        while (Date.now() < endTime) {
          Math.random() > 0.8 ? lilboo.swipe("down") : lilboo.swipe("up");
          sleep(random(3000, 7000));
        }
        return true

      case "七天签到必得5元":
        lilboo.ocrClick("点击领取", true)
    }
  }
}

// 检查各种状态，判断是否需要退出脚本
function checkExitConditions() {
  // 检查脚本关闭状态和设备状态
  if (lilboo.isClose()) return lilboo.log("脚本已关闭"), true;
  if (!lilboo.Hid.deviceState()) return lilboo.log("HID失效"), true;

  // 检查运行时间是否超过设定的时长
  if (Date.now() - START_TIME > DURATION_TIME) return lilboo.log(`已运行${duration}分钟`), true;

  // 检查开宝箱任务是否达到最大次数
  // let { treasureTask } = TASKS.find(task => task.name === "开宝箱得火苗");
  // if (treasureTask && treasureTask.completedCount >= treasureTask.maxCount) return lilboo.log(`开宝箱任务已完成${treasureTask.maxCount}次，退出脚本`), true;
}

function runAllTasks() {
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(5000);
  runTask:
  while (true) {
    try {
      if (checkExitConditions()) return;

      if (first_run) login();

      for (let i = 0; i < 4; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        if (execute_tasks(result)) {
          lilboo.handlePopups();
          continue runTask;
        }

        lilboo.log(`当前页面没有可执行任务，上滑寻找任务`);
        lilboo.swipe("up");
        lilboo.yoloClickOne(null, ["X"]);
      }

      lilboo.log(`当前没有可执行任务，观看主页`);
      lilboo.Hid.keyBack(1000);
      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (Date.now() - START_TIME > DURATION_TIME) break;
        sleep(random(10000, 20000));
        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.log(`上滑看视频`);
        lilboo.swipe("up");
        // if (TASKS.some(task => task.enabled && task.cooldown > 0 && Date.now() - task.lastExecutedTime >= task.cooldown)) break;
      }

    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      else throw error;
    }
  }
}


function main() {
  // lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter((_, index) => index >= 11);
  runAllTasks();
  lilboo.clearAll("结束脚本")
}

module.exports = main;