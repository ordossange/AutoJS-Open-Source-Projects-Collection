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
      "看视频赚海量金币",
      "吃饭补贴",
      "开宝箱得金币,点击领",
      "7天签到领现金",
      "预约领金币",
      "收益日报奖励",
      "看短剧赚金币",
      "提现0.3元到支付宝fdas",
      "提现1元到支付宝",
      "翻卡赢金币",
      "看短剧赚钱",
      "看短剧额外存金币",
      "待领取",
      "金币红包雨",
      "百万金币瓜分",
      "立即领取"
    ],
    "options": [
      { "value": "签到领金币", "label": "签到领金币" },
      { "value": "看视频赚海量金币", "label": "看视频赚海量金币" },
      { "value": "吃饭补贴", "label": "吃饭补贴" },
      { "value": "开宝箱得金币,点击领", "label": "开宝箱得金币" },
      { "value": "7天签到领现金", "label": "7天签到领现金" },
      { "value": "预约领金币", "label": "预约领金币" },
      { "value": "收益日报奖励", "label": "收益日报奖励" },
      { "value": "看短剧赚金币", "label": "看短剧赚金币" },
      { "value": "提现0.3元到支付宝", "label": "提现0.3元到支付宝" },
      { "value": "提现1元到支付宝", "label": "提现1元到支付宝" },
      { "value": "翻卡赢金币", "label": "翻卡赢金币" },
      { "value": "看短剧赚钱", "label": "看短剧赚钱" },
      { "value": "看短剧额外存金币", "label": "看短剧额外存金币" },
      { "value": "待领取", "label": "待领取" },
      { "value": "金币红包雨", "label": "金币红包雨" },
      { "value": "百万金币瓜分", "label": "百万金币瓜分" },
      { "value": "立即领取", "label": "立即领取" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "红果免费短剧"; // 脚本名称
const APP_LABEL = "红果免费短剧"; // 执行的app名称
const APP_PACKAGE_NAME = "com.phoenix.read"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;


/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "金币红包雨",
    btnWord: "领红包",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "百万金币平分",
    btnWord: "立即参与",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "签到领金币",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚海量金币",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭补贴",
    btnWord: ["去领取", "去看看"],
    enabled: true,
    cooldown: 1000 * 60 * 60 * 3, // 每3小时一次
    lastExecutedTime: 0,
  },
  {
    name: "7天签到领现金",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "预约领金币",
    btnWord: "去预约",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "收益日报奖励",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "看短剧赚金币",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "提现0.3元到支付宝",
    btnWord: "立即提现",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "提现1元到支付宝",
    btnWord: "立即提现",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "翻卡赢金币",
    btnWord: "立即翻卡",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看短剧赚钱",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看短剧额外存金币",
    btnWord: /^立即领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "待领取",
    btnWord: /^待领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 1,
    lastExecutedTime: 0,
  },
  {
    name: "立即领取",
    btnWord: /^立即领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "点击领",
    btnWord: /点击领\d+金币/,
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得金币",
    btnWord: "开宝箱得金币",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  MONEY_PAGE_WORD: [
    "首页",
    "剧场",
    "金币",
    "赚钱",
    "福利",
    "我的",
    "去签到",
    "去开启",
    "去预约",
    "去逛逛",
    "去看看",
    "去浏览",
    "去查看",
    "去阅读",
    "去添加",
    "领红包",
    "去看剧",
    "看短剧",
    "继续看剧",
    "立即领取",
    "立即提现",
    "立即填写",
    "立即邀请",
    "明日再来",
    "明日签到",
    "新人福利",
    "日常福利",
    "金币收益",
    "现金收益",
    "点击领取",
    "开宝箱得金币",
    "看短剧得福利",
    "7天签到领现金",
    "每日看从没看过的剧"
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


    const login_element = ["关注", "粉丝", "获赞", "金币", "商城", "消息", "提现", "预约", "看剧偏好", "历史", "收藏", "点赞", "动态", "我的订单", "浏览历史", "我的点赞", "我的下载", "我的消息", "更多", "看剧偏好", "看剧赚钱"]
    let len = login_element.filter(word => ocrDate.some(res => res.text.includes(word))).length;
    if (len >= 6 && isLogin) {
      toast(`请手动登录后再执行该脚本`)
      lilboo.stop(`请手动登录后再执行该脚本`)
    }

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

    if (len >= 8 && result.some(r => r.text.includes("现金收益"))) return result;
    // 查找页面底部的"福利"或"赚钱"按钮

    lilboo.handlePopups(result);

    let money_button = result.find(r => ["福利", "赚钱", "领现金", "金币"].some(t => r.text == t) && r.y > device.height * 0.9);
    if (len >= 6 && money_button) {
      lilboo.doubleClick(money_button.x, money_button.y);
      continue;
    }

    if (len >= 3 && money_button) {
      lilboo.click(money_button.x, money_button.y);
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
    let button = lilboo.taskInfomation(task.name, task.btnWord, 200, result);
    if (!button) continue;

    task.lastExecutedTime = Date.now();
    lilboo.log(`冷却结束，执行任务：${task.name}`);
    lilboo.click(button.x, button.y);

    // 不同任务执行逻辑
    switch (task.name) {

      case "百万金币平分":
        lilboo.ocrClick("立即打卡参与", false)
        return true;

      case "金币红包雨":
        sleep(2000)
        let now = Date.now();
        while (Date.now() < now + 10000) {
          let redPacket = images.findMultiColors(captureScreen(), "#fada69", [[-19, -39, "#f76256"], [61, -23, "#fa5c54"], [-39, -12, "#fce391"], [-59, 21, "#ffb2a4"], [48, 44, "#f86358"], [-56, 61, "#ffaea2"], [14, 87, "#fe7067"]], { threshold: [26] })
          redPacket && lilboo.Hid.mouse.INSTANCE.click(redPacket.x, redPacket.y)
        }
        sleep(2000);
        lilboo.handlePopups();
        return true;

      case "点击领":
        lilboo.click(button.x, button.y - 100);
        sleep(random(2000, 4000));
        lilboo.handlePopups();
        return true;

      case "看视频赚海量金币":
      case "看短剧额外存金币":
        lilboo.adHandle();
        break;

      case "签到领金币":
        lilboo.ocrClick("立即签到", false);
        break;

      case "吃饭补贴": {
        let eatResult = lilboo.getOcr();
        const keywords = ["看视频补领一次补贴", "饭补贴"];
        let btn = eatResult.find(res => keywords.includes(res.text));
        if (btn) lilboo.click(btn.x, btn.y);
        sleep(2000);
        lilboo.handlePopups();
        break;
      }

      case "待领取":
      case "立即领取":
      case "看短剧赚钱":
      case "翻卡赢金币":
      case "看短剧赚金币":
      case "收益日报奖励":
      case "开宝箱得金币":
        sleep(2222);
        lilboo.handlePopups();
        break;

      case "7天签到领现金": {
        let signResult = lilboo.getOcr();
        lilboo.ocrClick("领取今日现金", true, null, signResult);
        sleep(2000);
        lilboo.handlePopups(signResult);
        break;
      }

      case "提现0.3元到支付宝":
      case "提现1元到支付宝":
        let money = task.name === "提现0.3元到支付宝" ? 0.3 : 1;
        lilboo.ocrClick("立即提现", true);
        lilboo.ocrClick("去支付宝绑定", true);
        sleep(3000);
        lilboo.ocrClick("同意", true, [device.width / 2, device.height * 0.4, device.width / 2, device.height * 0.2]);
        sleep(5000);
        lilboo.ocrClick("立即提现", true, [0, device.height * 0.4, device.width, device.height * 0.2]);
        if (lilboo.getOcr().some(res => res.text.includes("提现成功"))) {
          utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
          utils.submitEarnings(money);
        }
        break;

      case "预约领金币":
        lilboo.ocrClick("立即预约领取", true);
        break;
    }

    return true;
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

        lilboo.yoloClickOne()
        if (execute_tasks(result)) continue runTask;

        lilboo.log(`没有任务执行，尝试上滑`);
        lilboo.popupHandleCount(!lilboo.handlePopups(result));
        lilboo.swipe("up");
      }

      // 执行任务后开始下一轮任务
      if (taskExecuted) continue;

      // 没有任务执行，观看主页
      lilboo.log(`当前没有可执行任务，看5分钟视频`);
      let home_button = lilboo.ocrWord("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y, 1000);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        // if (!lilboo.ocrWord("观看完整短剧", false)) continue runTask;
        lilboo.log("上滑看视频...");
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
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(w => !["看视频领", "看视频领取", "继续观看"].includes(w.word));
  runAllTasks();
}

module.exports = main;