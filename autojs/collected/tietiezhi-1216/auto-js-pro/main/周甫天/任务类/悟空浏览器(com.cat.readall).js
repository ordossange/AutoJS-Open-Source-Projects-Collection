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
      "签到,7天签到最高得现金",
      "金币红包雨",
      "吃饭赚钱",
      "看短剧赚钱",
      "限时预约领金币",
      "看广告视频",
      "开宝箱得金币,领取金币,待领取",
      "连续打卡7天",
      "一键领预约金币",
      "签到"
    ],
    "options": [
      { "value": "签到,7天签到最高得现金", "label": "签到" },
      { "value": "金币红包雨", "label": "红包雨" },
      { "value": "吃饭赚钱", "label": "吃饭赚钱" },
      { "value": "看短剧赚钱", "label": "看短剧赚钱" },
      { "value": "限时预约领金币", "label": "预约领金币" },
      { "value": "看广告视频", "label": "看广告视频" },
      { "value": "开宝箱得金币,领取金币,待领取", "label": "开宝箱得金币" },
      { "value": "连续打卡7天", "label": "连续打卡7天" },
      { "value": "一键领预约金币", "label": "一键领预约金币" },
      { "value": "签到", "label": "签到" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "悟空浏览器"; // 脚本名称
const APP_LABEL = "悟空浏览器"; // 执行的app名称
const APP_PACKAGE_NAME = "com.cat.readall"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "连续打卡7天",
    btnWord: "去报名",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "一键领预约金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "领取金币",
    btnWord: /^领取金币$/,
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
  },
  {
    name: "7天签到最高得现金",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "金币红包雨",
    btnWord: "领红包",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭赚钱",
    btnWord: "去查看",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看短剧赚钱",
    btnWord: "去看剧",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "限时预约领金币",
    btnWord: "去预约",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看广告视频",
    btnWord: "去赚钱",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得金币",
    btnWord: "开宝箱得金币",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "领取金币",
    btnWord: "领取金币",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "一键预约领金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
];
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));

const CONFIG = {
  HOME_PAGE_WORD: [
    "历史",
    "下载",
    "收藏",
    "网盘",
    "书架",
    "历史",
    "视频",
    "小说",
    "短剧",
    "听书",
    "赚钱",
    "提现",
    "我的",
    "全部",
    "赞过",
    "订单",
    "字体",
    "常用工具",
    "深色模式"
  ],

  MONEY_PAGE_WORD: [
    "首页",
    "视频",
    "我的",
    "金币",
    "签到",
    "去赚",
    "去看剧",
    "去预约",
    "去查看",
    "去开启",
    "去添加",
    "去签到",
    "去看看",
    "去设置",
    "去提现",
    "去报名",
    "领红包",
    "看视频",
    "看小说",
    "看文章",
    "去赚钱",
    "日常任务",
    "吃饭赚钱",
    "走路赚钱",
    "看广告赚钱",
    "看广告视频",
    "看短剧赚钱",
    "金币红包雨",
    "不错过热点",
    "看直播开宝箱",
    "开宝箱得金币",
    "7天看内容必得",
    "限时预约领金币",
    "设置默认浏览器",
    "添加宝箱到桌面",
    "7天签到最高得现金",
    "添加悟空小助手到桌面",
    "添加工具小助手到桌面",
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

    if (isLogin) {
      toast(`请手动登录后再执行该脚本`)
      lilboo.stop(`请手动登录后再执行该脚本`)
    }

    let len = CONFIG.HOME_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;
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

    if (len >= 8 && result.some(r => r.text.includes("走路赚钱"))) return result;
    // 查找页面底部的"福利"或"赚钱"按钮

    lilboo.handlePopups(result);

    let coinBtn = lilboo.ocrWord("金币", false, [0, device.height * 0.9, device.width, device.height * 0.1], result);

    if (len >= 4 && coinBtn) {
      lilboo.doubleClick(coinBtn.x, coinBtn.y);
      continue;
    }

    if (count % 2 == 0) lilboo.back(2000);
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
      case "连续打卡7天":
        lilboo.ocrClick("立即报名", true);
        return true

      case "一键领预约金币":
        lilboo.ocrClick("领取金币", true);
        return true

      case "签到":
        lilboo.ocrClick("立即领", false);
        return true
      // case "签到":
      //   lilboo.ocrClick("额外再领", true, null) && lilboo.adHandle();
      //   return true;

      case "一键预约领金币":
        lilboo.ocrClick("领取金币", true, null);
        return true;

      case "金币红包雨":
        sleep(2000)
        let now = Date.now();
        while (Date.now() < now + 10000) {
          let redPacket = images.findMultiColors(captureScreen(), "#fed961", [[-23, -56, "#ff731e"], [34, -43, "#ff6104"], [-36, -22, "#ffaf74"], [37, -8, "#ff6003"], [-50, -4, "#ff873b"], [6, 18, "#fffde8"], [-61, 54, "#ffb982"], [19, 94, "#ff9852"], [-32, 96, "#ffb176"]], { threshold: [26] })
          redPacket && lilboo.Hid.mouse.INSTANCE.click(redPacket.x, redPacket.y)
        }

        lilboo.handlePopups();
        return true;

      case "待领取":
      case "领取金币":
      case "吃饭赚钱":
      case "开宝箱得金币":
      case "7天签到最高得现金":
        lilboo.handlePopups();
        return true;

      case "看短剧赚钱":
        lilboo.yoloClickOne()
        lilboo.click(device.width / 2 + random(-200, 200), device.height / 2 + random(-200, 200));
        let shortMovieEndTime = Date.now() + 1000 * 60 * 15
        const SHORTMOVIEELEMENT = ["选集", "完结", "清屏", "追剧"]
        let shortMovieResult = lilboo.getOcr()
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        let shortMovieLen = SHORTMOVIEELEMENT.filter()
        while (Date.now() < shortMovieEndTime) {

        }
        return true;

      case "限时预约领金币":
        lilboo.ocrClick("立即预约领取", true, null);
        return true;

      case "看广告视频":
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

      for (let i = 0; i < 3; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        lilboo.handlePopups(result);
        lilboo.popupHandleCount(!lilboo.handlePopups(result));

        if (execute_tasks(result)) continue runTask;

        lilboo.log(`没有任务执行，尝试上滑`);
        lilboo.swipe("up");
      }

      // 没有任务执行，观看主页
      lilboo.log(`当前没有可执行任务，看5分钟视频`);
      let home_button = lilboo.ocrWord("视频", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y, 1000);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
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
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(item => !item.word.includes("继续"));
  runAllTasks();
}

module.exports = main;