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
const SCRIPT_NAME = "西瓜视频【YoloHid】"; // 脚本名称
const APP_LABEL = "西瓜视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.article.video"; // 执行的app包名
var lilboo = new Lilboo({
  PACKAGE_NAME: APP_PACKAGE_NAME,
  PASSWORD: installPassword || "a12345678",
})
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "新人签到3天必赚",
    btnWord: "去签到",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "预约领金币",
    btnWord: "去预约",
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
    name: "赚更多海量金币",
    btnWord: "看视频",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "逛街赚金币",
    btnWord: "去逛街",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭打卡赚金币",
    btnWord: "领取",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚赚大额",
    btnWord: "待领取",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  }
];

const CONFIG = {

  MONEY_PAGE_WORD: [
    "同城",
    "签到",
    "详情",
    "去参与",
    "去参与",
    "去添加",
    "去查看",
    "去充值",
    "去逛街",
    "去签到",
    "去提现",
    "去听书",
    "去小岛",
    "去预约",
    "去领取",
    "看小说",
    "看视频",
    "掷骰子",
    "赚钱任务",
    "金币收益",
    "现金收益",
    "天天提现",
    "早安小岛",
    "逛街赚钱",
    "天天领金币",
    "天天拆红包",
    "听书赚金币",
    "每日掷骰子",
    "预约领金币",
    "看广告赚金币",
    "看小说赚金币",
    "充话费赚金币",
    "看视频赚金币",
    "回归现金福利",
    "去朋友也送金币",
    "发现通讯录好友",
    "填写朋友邀请码",
    "吃饭打卡赚金币",
    "看指定视频得金币",
    "添加抖音商城到桌面",
    "每天0点自动兑换现金",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "同意", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "知道了", isEquals: false },
    { word: "打开", isEquals: true },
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
    let result = lilboo.getOcr();

    const login_words = ["发动态", "发视频", "开直播", "我的订单", "购物车", "卡券", "红包", "看视频领现金", "购物助手", "观看历史"];
    let len = login_words.filter(word => result.some(res => res.text.includes(word))).length;

    if (len >= 6) {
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
    lilboo.handlePopups(result);
    lilboo.Hid.keyBack(1000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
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
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    // 检查是否已在赚钱页面
    if (len >= 6 && lilboo.ocrWord("去提现", false, null, result)) return result;

    // 在赚钱页面但不是在页面顶部，点击详情按钮
    let details = lilboo.ocrWord("详情", false, null, result);
    if (len >= 6 && details) {
      lilboo.yoloClickOne(null, ["X"])
      lilboo.hid_random_click(details.x, details.y);
      continue;
    }

    const homeElement = ["关注", "推荐", "精选", "短剧", "电视剧", "电影", "首页", "放映厅", "赚钱", "商城", "我的"]
    let homeLen = homeElement.filter(w => result.some(r => r.text.includes(w))).length;
    let makeMoney = lilboo.ocrWord("赚钱", true, [0, device.height * 0.9, device.width, device.height * 0.1], result)
    if (homeLen >= 6 && makeMoney) {
      lilboo.hid_random_click(makeMoney.x, makeMoney.y);
      continue;
    }

    // 其他情况
    lilboo.handlePopups(result);
    lilboo.Hid.keyBack(1000);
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

    if (/^点击领(?:\d+|金币)$/.test(button.text)) {
      lilboo.handlePopups();
      return true
    }

    switch (task.name) {
      case "看视频赚大额":
        lilboo.handlePopups(true)
        return true

      case "预约领金币":
        sleep(8888);
        lilboo.ocrClick("立即预约领取", true);
        return true

      case "新人签到3天必赚":
        sleep(5000);
        let signResult = lilboo.getOcr();
        lilboo.ocrClick("立即签到", false, null, signResult);
        lilboo.ocrClick("签到领", false, null, signResult);
        return true

      case "赚更多海量金币":
        lilboo.adHandle();
        return true

      case "逛街赚金币":
        let endTime = Date.now() + 65 * 1000;
        while (Date.now() < endTime) {
          Math.random() > 0.8 ? lilboo.swipe("down") : lilboo.swipe("up");
          sleep(1000);
        }
        return true

      case "吃饭打卡赚金币":
        sleep(3000);
        lilboo.handlePopups();
        lilboo.ocrClick("点击补卡", true);
        lilboo.ocrClick("去补卡", true) && lilboo.adHandle();
        return true
    }
  }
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
  if (!lilboo.Hid.deviceState()) {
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
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(5000);
  runTask:
  while (true) {
    try {
      if (checkExitConditions()) return;
      // if (first_run) login();

      for (let i = 0; i < 6; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        if (execute_tasks(result)) {
          lilboo.handlePopups();
          continue runTask;
        }

        lilboo.log(`当前页面没有可执行任务，上滑寻找任务`);
        lilboo.swipe("up");
        lilboo.yoloClickOne(null, ["X"])
      }

      lilboo.log(`当前没有可执行任务，观看主页`);
      lilboo.Hid.keyBack(1000);
      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        sleep(random(10000, 20000));
        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.swipe("up");
        if (TASKS.some(task => task.enabled && task.cooldown > 0 && Date.now() - task.lastExecutedTime >= task.cooldown)) break;
      }

    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      else throw error;
    }
  }
}


function main() {
  runAllTasks();
}

module.exports = main;