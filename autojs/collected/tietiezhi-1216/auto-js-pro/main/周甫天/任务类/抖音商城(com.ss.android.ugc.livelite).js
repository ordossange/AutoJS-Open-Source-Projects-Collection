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
      "每日签到",
      "看视频赚金币,看广告视频",
      "逛商城60秒,逛全场1分好物,逛官方补贴好物",
      "天天抽金币",
      "收金币"
    ],
    "options": [
      { "value": "每日签到", "label": "签到" },
      { "value": "看视频赚金币,看广告视频", "label": "看广告赚金币" },
      { "value": "逛商城60秒,逛全场1分好物,逛官方补贴好物", "label": "逛商城" },
      { "value": "天天抽金币", "label": "天天抽金币" },
      { "value": "收金币", "label": "收金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "抖音商城"; // 脚本名称
const APP_LABEL = "抖音商城"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.ugc.livelite"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "每日签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "看广告视频",
    btnWord: "去看看",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚金币",
    btnWord: "看视频",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "逛全场1分好物",
    btnWord: "去逛逛",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "逛商城60秒",
    btnWord: "去逛逛",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "逛官方补贴好物",
    btnWord: "去逛逛",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "天天抽金币",
    btnWord: "去抽奖",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "收金币",
    btnWord: "收金币",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  }
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  HOME_ELEMENT: ["团购", "同城", "关注", "推荐", "赚钱", "首页", "朋友", "消息", "展开", "我"],

  LOGIN_ELEMENT: [
    "我的主页",
    "收获地址",
    "优惠券",
    "购物红包",
    "我的金币",
    "待支付",
    "代发货",
    "待收货",
    "待评价",
    "售后",
    "购物车",
    "收藏",
    "关注的店",
    "足迹",
    "智能购物",
    "签到领钱",
    "抽红包"
  ],

  MONEY_PAGE_WORD: [
    "我",
    "首页",
    "视频",
    "消息",
    "赚钱",
    "全币购物抵钱",
    "我的金币",
    "折合现金",
    "收金币",
    "去签到",
    "抽金币",
    "看视频",
    "看广告",
    "任务赚金币",
    "全部任务",
    "每日签到",
    "去签到",
    "看广告视频",
    "去看看",
    "看视频赚金币",
    "看视频",
    "金币收益",
    "去搜索",
    "逛全场1分好物",
    "去逛逛",
    "添加金币组件",
    "逛商城60秒",
    "逛官方补贴好物",
    "天天抽金币",
    "去抽奖",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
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

    let len = CONFIG.LOGIN_ELEMENT.filter(word => result.some(res => res.text.includes(word))).length;
    let login = lilboo.ocrWord("登录", false, null, result)
    if (len >= 4 && !login) {
      lilboo.log(`已登陆`);
      lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
      first_run = false;
      return true;
    }

    if (login) return lilboo.stop(`请手动登录后再执行该脚本`);

    let loginResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, result);
    let is_clicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = loginResult[word];
      if (!pos) continue;
      is_clicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(pos.x, pos.y);
      sleep(1000);
    }

    if (is_clicked) continue;
    lilboo.handlePopups(result);
    lilboo.back();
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

  lilboo.click(amountBtn.x, amountBtn.y);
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
    lilboo.click(wechat_button.x, wechat_button.y);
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
    lilboo.handlePopups(result);

    if (len >= 9 && lilboo.ocrWord("做任务赚金币", false, null, result)) return result;


    let home = lilboo.ocrWord("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
    if (len >= 4 && home) {
      lilboo.click(device.width / 2, home.y);
      continue;
    }

    // 其他情况
    if (i % 2 === 0) lilboo.back();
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
    lilboo.click(button.x, button.y, 3000);

    switch (task.name) {
      case "收金币":
        lilboo.handlePopups()

      case "天天抽金币":
        lilboo.ocrClick("立即抽奖", true, 5000);
        lilboo.handlePopups();
        return true

      case "每日签到":
        lilboo.ocrClick("立即签到", true);
        return true

      case "看广告视频":
        lilboo.adHandle();
        return true

      case "逛商城60秒":
      case "看视频赚金币":
      case "逛全场1分好物":
      case "逛官方补贴好物":
        let endTime = Date.now() + 65 * 1000;
        while (Date.now() < endTime) {
          sleep(random(3000, 5000));
          lilboo.popupHandleCount(!lilboo.handlePopups());
          Math.random() > 0.9 ? lilboo.swipe("down") : lilboo.swipe("up");
        }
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
  while (true) {
    try {

      if (checkExitConditions()) return;
      if (first_run) login();
      if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);

      let result = ensureInMoneyPage();
      if (!result) continue;

      if (execute_tasks(result)) continue;

      if (!lilboo.ocrClick("全部任务", false)) continue;

      for (let i = 0; i < 2; i++) {
        result = lilboo.getOcr();
        if (execute_tasks(result)) continue;
        lilboo.swipe("up");
      }

      lilboo.log(`当前没有可执行任务，观看主页`);
      lilboo.back(3000);
      lilboo.ocrClick("视频", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 2; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) return;
        sleep(random(10000, 20000));
        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.log(`上滑看视频`);
        lilboo.swipe("up");
        // if (TASKS.some(task => task.enabled && task.cooldown > 0 && Date.now() - task.lastExecutedTime >= task.cooldown)) break;
      }

    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}


function main() {
  lilboo.KEY_WORDS.unshift({ word: "收下金币", isEquals: true });
  runAllTasks();
}

module.exports = main;