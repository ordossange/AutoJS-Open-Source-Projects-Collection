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
      "今日签到",
      "搜索赚金币",
      "看广告赚钱",
      "吃饭补贴",
      "吃饭赚钱",
      "观看热门短剧赚金币",
      "体验APP能赚钱",
      "观看热门影视赚金币",
      "开宝箱得金币"
    ],
    "options": [
      { "value": "今日签到", "label": "今日签到" },
      { "value": "搜索赚金币", "label": "搜索赚金币" },
      { "value": "看广告赚钱", "label": "看广告赚钱" },
      { "value": "吃饭补贴", "label": "吃饭补贴" },
      { "value": "吃饭赚钱", "label": "吃饭赚钱" },
      { "value": "观看热门短剧赚金币", "label": "观看热门短剧赚金币" },
      { "value": "体验APP能赚钱", "label": "体验APP能赚钱" },
      { "value": "观看热门影视赚金币", "label": "观看热门影视赚金币" },
      { "value": "开宝箱得金币", "label": "开宝箱得金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "百度"; // 脚本名称
const APP_LABEL = "百度"; // 执行的app名称
const APP_PACKAGE_NAME = "com.baidu.searchbox"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "今日签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "搜索赚金币",
    btnWord: ["随心搜", "去搜索"],
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚钱",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭补贴",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭赚钱",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "观看热门短剧赚金币",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "体验APP能赚钱",
    btnWord: "去体验",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 20, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "观看热门影视赚金币",
    btnWord: "去完成",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 20, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得金币",
    btnWord: "开宝箱得金币",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: /^翻卡赢\d+金币/,
    btnWord: "翻卡赢",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  }
];

const CONFIG = {
  HOME_PAGE_WORD: [
    "首页",
    "视频",
    "消息",
    "我的",
    "关注",
    "粉丝",
    "发布",
    "收藏",
    "历史",
    "文件",
    "书架",
    "下载",
    "订单",
    "钱包",
    "更多",
    "度会员",
    "我的购物",
    "领现金红包",
  ],

  MONEY_PAGE_WORD: [
    "去搜索",
    "去完成",
    "去提现",
    "去体验",
    "去测测",
    "去阅读",
    "测一测",
    "换一批",
    "翻卡赢",
    "十位卡",
    "个位卡",
    "百位卡",
    "吃饭补贴",
    "吃饭赚钱",
    "睡觉赚钱",
    "今日签到",
    "明日签到",
    "金币收益",
    "现金收益",
    "微信提现",
    "新人福利",
    "健康专区",
    "限时福利",
    "看广告赚钱",
    "搜索赚金币",
    "看文章视频",
    "阅读健康知识",
    "搜索健康知识",
    "去天猫兑红包",
    "打开大众点评",
    "开宝箱得金币",
    "测好运得现金",
    "新人首次体现",
    "试试比价功能",
    "测测今日运势",
    "体验APP能赚钱",
    "添加活动至桌面",
    "去全民K歌领现金",
    "去中国移动领话费",
    "阅读领额外惊喜奖励",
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


    let len = CONFIG.HOME_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;
    let isLogin = ocrDate.some(res => res.text.includes("登录"));

    if (len >= 8 && !isLogin) {
      first_run = false;
      return true;
    }

    if (len >= 5 && isLogin) {
      toast(`请手动登录后再执行该脚本`)
      lilboo.stop(`请手动登录后再执行该脚本`)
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

    if (isClicked) continue;
    lilboo.handlePopups(ocrDate);
    Math.random() > 0.8 && lilboo.back(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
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

    let coinBtn = lilboo.ocrWord("金币", false, [0, 0, device.width, device.height * 0.1], result);
    if (len >= 8 && coinBtn) {
      lilboo.click(coinBtn.x, coinBtn.y);
      continue;
    }

    let homeLen = CONFIG.HOME_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    let cashPacket = lilboo.ocrWord("领现金红包", false, null, result);
    if (homeLen >= 8 && cashPacket) {
      lilboo.click(cashPacket.x, cashPacket.y);
      lilboo.click(cashPacket.x, cashPacket.y);
      continue;
    }

    let mine = lilboo.ocrWord("我的", false, [0, device.height * 0.9, device.width, device.height * 0.1], result);
    if (homeLen >= 4 && mine) {
      lilboo.click(mine.x, mine.y);
      lilboo.click(mine.x, mine.y);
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

    if (String(/^翻卡赢\d+金币/) == String(task.name)) {
      for (let card of ["个位卡", "十位卡", "百位卡"]) {
        let btn = lilboo.ocrWord(card, false, null, result);
        if (!btn) continue;
        lilboo.click(btn.x, btn.y);
        lilboo.handlePopups();
        break;
      }
      return true;
    }

    lilboo.click(button.x, button.y);

    // 不同任务执行逻辑
    switch (task.name) {

      case "今日签到":
        sleep(2000)
        lilboo.ocrClick("额外领", false, null) && lilboo.adHandle()
        return true;

      case "搜索赚金币":
        sleep(5000)
        lilboo.swipe("up");
        sleep(5000)
        return true;

      case "看广告赚钱":
        lilboo.adHandle();
        return true;

      case "吃饭赚钱":
      case "吃饭补贴":
        let btn = lilboo.getOcr().find(item => /^(领取|补签).*补贴$/.test(item.text));
        if (btn) lilboo.click(btn.x, btn.y);
        lilboo.handlePopups();
        return true;

      case "观看热门短剧赚金币":
        let endTime = Date.now() + 1000 * 60 * 5;
        while (Date.now() < endTime) {
          sleep(random(30000, 60000));
          lilboo.swipe("up");
        }
        return true;

      case "体验APP能赚钱":
        sleep(2000)
        if (!lilboo.ocrClick("打开并体验", false)) return true;
        let openAppBtn = lilboo.getOcr().find(r => ["打开", "允许"].some(t => r.text == t));
        openAppBtn && lilboo.click(openAppBtn.x, openAppBtn.y, 22000);
        return true;

      case "开宝箱得金币":
        lilboo.handlePopups();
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
      lilboo.log(`当前没有可执行任务，看5分钟视频`);
      lilboo.back();
      let home_button = lilboo.ocrWord("百度", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y);

      // 循环检测5分钟
      let endTime = Date.now() + 5 * 60 * 1000
      let entered = false;
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        if (!entered) {
          let t = lilboo.getOcr().find(i => /^\d{1,2}:\d{2}$/.test(i.text));
          entered = !!t;
          entered ? lilboo.click(t.x, t.y) : lilboo.swipe("up");
          continue;
        }
        lilboo.log("上滑看视频...");
        lilboo.swipe("up");
        sleep(random(15000, 25000));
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

module.exports = main; 9