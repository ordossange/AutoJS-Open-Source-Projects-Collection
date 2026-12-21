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
      "预约领金币",
      "签到",
      "点击领,开宝箱得金币",
      "吃饭打卡赚金币",
      "看广告赚金币",
      "天天领金币",
      "逛街赚钱",
      "看指定视频得金币",
      "金币红包雨",
      "一键领金币",
      "待领取",
      "看广告视频"
    ],
    "options": [
      { "value": "预约领金币", "label": "预约领金币" },
      { "value": "签到", "label": "签到" },
      { "value": "点击领,开宝箱得金币", "label": "开宝箱" },
      { "value": "吃饭打卡赚金币", "label": "吃饭打卡赚金币" },
      { "value": "看广告赚金币", "label": "看广告赚金币" },
      { "value": "天天领金币", "label": "天天领金币" },
      { "value": "逛街赚钱", "label": "逛街赚钱" },
      { "value": "看指定视频得金币", "label": "看指定视频得金币" },
      { "value": "金币红包雨", "label": "金币红包雨" },
      { "value": "一键领金币", "label": "一键领金币" },
      { "value": "待领取", "label": "待领取" },
      { "value": "看广告视频", "label": "看广告视频" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "抖音"; // 脚本名称
const APP_LABEL = "抖音"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.ugc.aweme"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "金币红包雨",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "预约领金币",
    btnWord: "去预约",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "一键领金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "签到领金币",
    btnWord: /^签到$/,
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得金币",
    btnWord: "开宝箱得金币",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
    completedCount: 0,
    maxCount: 3,
  },
  {
    name: "点击领",
    btnWord: /^点击领(?:\d+|金币)$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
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
    name: "看广告视频",
    btnWord: "去看看",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "天天领金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "逛街赚钱",
    btnWord: "去逛街",
    enabled: true,
    cooldown: 1000 * 60 * 12,
    lastExecutedTime: 0,
  },
  {
    name: "看指定视频得金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "待领取",
    btnWord: /^待领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  }
];

// 统一赋值 enabled 字段
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  HOME_ELEMENT: ["团购", "同城", "关注", "推荐", "赚钱", "首页", "朋友", "消息", "展开", "我"],

  MONEY_PAGE_WORD: [
    "我",
    "首页",
    "朋友",
    "消息",
    "赚钱",
    "签到",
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
    "一键领金币",
    "金币红包雨",
    "签到领金币",
    "新人1元提现",
    "开宝箱得金币",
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

    const login_words = ["抖音商城", "观看历史", "我的钱包", "稍后再看", "作品", "收藏", "喜欢"];
    let len = login_words.filter(word => result.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, result);
    if (len >= 4 && !isLogin) {
      lilboo.log(`已登陆`);
      lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
      first_run = false;
      return true;
    }

    if (isLogin) return lilboo.stop(`请手动登录后再执行该脚本`);

    let loginResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, result);
    let is_clicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = loginResult[word];
      if (!pos) continue;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(pos.x, pos.y);
      if (word == "我") break;
      is_clicked = true;
    }

    if (is_clicked) continue;
    lilboo.handlePopups(result);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    Math.random() > 0.8 && lilboo.back();
  }
  lilboo.stop(`登录超时，退出脚本`);
}

function ensureInMoneyPage() {
  for (let i = 0; i < 8; i++) {
    let result = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    // 检查是否已在赚钱页面
    if (len >= 6 && lilboo.ocrWord("去提现", false, [0, 0, device.width, device.height * 0.2], result)) return result;

    // 在赚钱页面但不是在页面顶部，点击详情按钮
    let details = lilboo.ocrWord("详情", false, null, result);
    if (len >= 6 && details) {
      lilboo.yoloClickOne(null, ["X"])
      lilboo.click(details.x, details.y);
      continue;
    }

    let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
    let redPacket = images.findMultiColors(captureScreen(), "#ffd69b", [[-13, -16, "#fe364b"], [16, -18, "#fe3854"], [-15, -1, "#fb8069"], [5, 0, "#ffd69b"], [17, 1, "#ffe2b3"], [-13, 15, "#fc2f44"], [17, 20, "#fd2646"], [-9, 25, "#fc2e43"], [13, 29, "#fd2b49"]], { threshold: [26] })
      || images.findMultiColors(captureScreen(), "#ffe8be", [[22, 2, "#ffd990"], [41, 4, "#ffedbf"], [56, 1, "#ffebc7"], [25, -26, "#ff3b71"], [26, -3, "#ffeeca"], [28, 11, "#ffc970"], [28, 34, "#ff4a6e"], [53, -21, "#ff3367"], [33, -1, "#ffecc5"], [21, 8, "#ffd383"], [8, 30, "#ff5672"], [6, -21, "#ff4a72"], [17, -4, "#fff1c8"], [31, 9, "#ffcc73"], [52, 35, "#ff325c"]], { threshold: [52] })

    let makeMoney = lilboo.ocrWord("赚钱", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
    if (homeLen >= 6 && (redPacket || makeMoney)) {
      let x = redPacket ? redPacket.x : makeMoney.x;
      let y = redPacket ? redPacket.y : makeMoney.y;
      lilboo.click(x, y);
      continue;
    }

    let home = lilboo.ocrWord("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
    if (homeLen >= 4 && home) {
      lilboo.click(home.x, home.y);
      continue;
    }

    // 其他情况
    lilboo.handlePopups(result);
    lilboo.back();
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

    lilboo.log(`执行任务：${task.name}`);
    task.lastExecutedTime = Date.now();
    lilboo.click(button.x, button.y, 3000);

    switch (task.name) {
      case "金币红包雨":
        sleep(2000)
        let now = Date.now();
        while (Date.now() < now + 10000) {
          let img = captureScreen();
          let redPacket = images.findMultiColors(img, "#ff3b50", [[-47, -33, "#ff5264"], [27, -33, "#ff203d"], [-64, -1, "#ff4e57"], [44, -2, "#ff233f"], [-64, 27, "#ff4e53"], [-8, 30, "#ff4250"], [-58, 70, "#ff464e"], [39, 70, "#ff3043"], [77, 79, "#ff4a51"]], { threshold: [26] })
            || images.findMultiColors(img, "#ff3d51", [[-27, -22, "#ff4b61"], [-33, 18, "#ff4450"], [43, 18, "#ff2c3e"], [-37, 77, "#ff4148"], [44, 77, "#ff273a"], [8, 77, "#ff3d51"]], { threshold: [26] });
          img.recycle();
          img = null;
          redPacket && lilboo.Hid.mouse.INSTANCE.click(redPacket.x, redPacket.y)
        }
        return true;

      case "待领取":
      case "点击领":
      case "开宝箱得金币":
        // task.completedCount++;
        lilboo.handlePopups();
        return true

      case "预约领金币":
        lilboo.ocrClick("立即预约领取", true);
        return true

      case "一键领金币":
        lilboo.ocrClick("一键领取", true);
        return true

      case "签到领金币":
        sleep(5000);
        let signResult = lilboo.getOcr();
        lilboo.ocrClick("立即签到", false, null, signResult);
        lilboo.ocrClick("签到领", false, null, signResult);
        return true

      case "看广告视频":
      case "看广告赚金币":
        lilboo.adHandle();
        return true

      case "天天领金币":
        sleep(5000);
        lilboo.yoloClickOne(null, ["X"])
        sleep(5000);
        let btn = lilboo.taskInfomation("今日可领", "领取", 100);
        btn && lilboo.click(btn.x, btn.y);
        return true

      case "逛街赚钱":
        let endTime = Date.now() + 65 * 1000;
        while (Date.now() < endTime) {
          sleep(random(3000, 5000));
          Math.random() > 0.8 ? lilboo.swipe("down") : lilboo.swipe("up");
        }
        return true

      case "吃饭打卡赚金币":
        sleep(3000);
        let eatResult = lilboo.getOcr();
        if (lilboo.ocrClick("点击补领", true, null, eatResult) || lilboo.ocrClick("看指定视频领", false, null, eatResult))
          lilboo.adHandle();
        return true

      case "看指定视频得金币":
        let et = Date.now() + 5 * 60 * 1000;
        while (Date.now() < et) {
          sleep(random(10000, 20000));
          lilboo.swipe("up");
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
  runTask:
  while (true) {
    try {

      if (checkExitConditions()) return;
      if (first_run) login();
      if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);

      for (let i = 0; i < 6; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        if (execute_tasks(result)) continue runTask;

        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.log(`当前页面没有可执行任务，上滑寻找任务`);
        lilboo.swipe("up");
        lilboo.yoloClickOne();
      }

      lilboo.log(`当前没有可执行任务，观看主页`);
      lilboo.back(3000);
      lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) return;
        let result = lilboo.getOcr();
        let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
        if (homeLen <= 4) break;
        sleep(random(10000, 20000));
        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.randomLike(0.5);
        // lilboo.randomComment(0.5);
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
  runAllTasks();
}

module.exports = main;