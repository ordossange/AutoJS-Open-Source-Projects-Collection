/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长 (单位：分钟)",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时长（单位：分钟）",
    "default": 60
  },
  {
    "label": "点赞概率 (单位：%)",
    "type": "number",
    "key": "likeProbability",
    "placeholder": "点赞概率（0-100）",
    "default": 30
  },
  {
    "label": "评论概率 (单位：%)",
    "type": "number",
    "key": "commentProbability",
    "placeholder": "评论概率（0-100）",
    "default": 10
  },
  {
    "label": "直播间停留时间 (单位：分钟)",
    "type": "number",
    "key": "liveRoomDuration",
    "placeholder": "直播间停留时间（分钟）",
    "default": 5
  },
  {
    "label": "热点新闻查看时间 (单位：分钟)",
    "type": "number",
    "key": "newsDuration",
    "placeholder": "热点新闻查看时间（分钟）",
    "default": 3
  },
  {
    "label": "任务",
    "type": "checkbox",
    "key": "tasks",
    "default": [
      "点可领"
    ],
    "options": [
      { "value": "点可领", "label": "开宝箱" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "快手养号"; // 脚本名称
const APP_LABEL = "快手"; // 执行的app名称
const APP_PACKAGE_NAME = "com.smile.gifmaker"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
lilboo.log(`已运行时长：${~~(storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60)}分钟，此次运行时长：${duration}分钟`);

const TASKS = [
  {
    name: "点可领",
    btnWord: /^点可领\d+金币$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
];

// 统一赋值 enabled 字段
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


// 配置参数
const CONFIG = {
  HOME_ELEMENT: ["首页", "精选", "消息", "我", "展开", "万"],

  MONEY_PAGE_WORD: [
    "赚钱",
    "签到",
    "我的金币",
    "我的现金",
    "领现金",
    "话费充值",
    "金币商城",
    "点可领",
    "金币",
    "现金",
    "详情",
    "任务中心",
    "规则",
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
  // 点赞评论配置
  LIKE_PROBABILITY: config.likeProbability / 100 || 0.3,
  COMMENT_PROBABILITY: config.commentProbability / 100 || 0.1,
  LIVE_ROOM_DURATION: (config.liveRoomDuration || 5) * 60 * 1000,
  NEWS_DURATION: (config.newsDuration || 3) * 60 * 1000,

  // 评论内容池
  COMMENTS: ["不错👍", "支持一下", "很棒", "继续加油", "喜欢这个", "有意思", "学到了", "分享得好", "太棒了"],

  // 汽车相关关键词
  LIVE_KEYWORDS: ["汽车", "车", "4S店", "新车", "二手车", "汽车评测", "汽车直播", "汽车销售", "梦幻西游", "游戏", "大话西游", "三国", "诛仙"],

  LIVE_TICKET: (img) => images.findMultiColors(img || captureScreen(), "#4a84c2", [[-2, -19, "#524a29"], [5, -17, "#8a876d"], [17, -15, "#f4f6f3"], [27, -13, "#2e507e"], [-4, -5, "#5e93cc"], [9, -5, "#5790ca"], [25, -4, "#447099"], [-5, 4, "#2568a2"], [1, 6, "#406894"], [13, 5, "#f6fcfc"], [23, 8, "#386383"], [-8, 21, "#386577"], [-1, 22, "#365067"], [8, 21, "#d79832"], [21, 23, "#5a6562"]], { region: [555, 2222], threshold: [26] }),
  LIVE_GIFT: (img) => images.findMultiColors(img || captureScreen(), "#fcfdc3", [[-16, -32, "#ffe9aa"], [0, -33, "#fecfa5"], [14, -33, "#fcd19b"], [-22, -15, "#fd8894"], [-9, -14, "#ff6085"], [-3, -14, "#ffe9be"], [18, -17, "#fe3262"], [-24, 1, "#fc9b9c"], [-7, 3, "#fb7f84"], [10, 3, "#fb3865"], [19, 3, "#fd3665"], [-14, 12, "#ff6c83"], [10, 11, "#fd3763"]], { region: [555, 2222], threshold: [26] }),
  LIVE_GOLDKEY: (img) => images.findMultiColors(img || captureScreen(), "#ffcd4a", [[-12, -25, "#ffd65c"], [3, -28, "#ffd75e"], [23, -15, "#ffd253"], [20, 12, "#ffbc38"], [9, 8, "#ffc23f"], [-14, -16, "#ffd356"], [-8, 5, "#ffc845"], [-24, 12, "#ffbf3b"]], { region: [555, 2222], threshold: [26] }),
  LIVE_MALL: (img) => images.findMultiColors(img || captureScreen(), "#ffc218", [[-23, -8, "#f3d635"], [3, -11, "#fcc321"], [22, -11, "#fbb12d"], [-17, 0, "#f9f4b1"], [17, 1, "#ffed94"], [-22, 11, "#fb7900"], [-1, 11, "#ff6501"], [16, 12, "#fd5c0f"], [-18, 22, "#f6a405"], [1, 21, "#d89555"], [15, 26, "#ed7600"]], { region: [555, 2222], threshold: [26] }),
  LIVE_PINWHELL: (img) => images.findMultiColors(img || captureScreen(), "#fe7448", [[-8, -17, "#feb421"], [1, -15, "#ffa915"], [12, -8, "#ffc124"], [31, -14, "#c351f7"], [-5, 3, "#fb4155"], [8, 3, "#fdfce7"], [19, 10, "#cb85fe"], [-11, 11, "#ff4b5d"], [1, 18, "#0edfff"], [19, 22, "#0dcfff"]], { region: [555, 2222], threshold: [26] }),
};

// 状态机状态定义
const STATES = {
  LOGIN: 'LOGIN', // 登录状态
  VIDEO: 'VIDEO', // 刷视频状态
  LIVE: 'LIVE',   // 直播间状态
  NEWS: 'NEWS',   // 热点新闻状态
  TASKS: 'TASKS', // 执行任务状态
  EXIT: 'EXIT'    // 退出状态
};

let videoCount = 0;
let newsVideoCount = 0;
let likeCount = 0;
let commentCount = 0;
let liveRoomCount = 0;
let newsCount = 0;

// 状态机类
function StateMachine() {
  this.currentState = STATES.LOGIN;
  this.stateStartTime = Date.now();
  this.executeTasksTime = Date.now();
  this.loginState = false;
}

// 切换状态
StateMachine.prototype.changeState = function (newState) {
  lilboo.log(`状态切换: ${this.currentState} -> ${newState}`);
  this.currentState = newState;
  this.stateStartTime = Date.now();
}

// 获取当前状态运行时间
StateMachine.prototype.getStateDuration = function () {
  return Date.now() - this.stateStartTime;
}

StateMachine.prototype.isExit = function () {
  return checkExitConditions();
}

// 创建状态机实例
const stateMachine = new StateMachine();

// 登录功能
function login() {
  lilboo.log("开始执行登录流程...");
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(5000);

  const startTime = Date.now();
  const duration = 3 * 60 * 1000; // 登录超时时间

  while (Date.now() - startTime < duration) {
    let result = lilboo.getOcr();

    const login_words = ["作品", "私密", "收藏", "分享", "快手小店", "常看的人", "购物团", "我的钱包", "粉丝", "关注", "获赞"];
    let len = login_words.filter(word => result.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, result);

    if (len >= 4 && !isLogin) {
      lilboo.log(`已登陆`);
      stateMachine.loginState = true;
      return true;
    }

    if (isLogin) return lilboo.log(`请手动登录后再执行该脚本`), false;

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
    Math.random() < 0.3 && lilboo.back();
  }
  lilboo.log(`登录超时，退出脚本`);
  return false;
}

// 刷视频状态处理
function video() {

  let result = lilboo.getOcr();

  // 检查是否在首页
  let len = CONFIG.HOME_ELEMENT.filter(item => result.some(res => res.text.includes(item))).length;

  let liveElement = lilboo.ocrWord(CONFIG.LIVE_KEYWORDS, false, [0, device.height * 0.8, device.width, device.height * 0.2], result);
  let livein = lilboo.ocrWord("直播中", false, [0, device.height * 0.8, device.width, device.height * 0.2], result);
  if (len >= 4 && Math.random() < 0.5 && liveElement && livein) {
    lilboo.click(livein.x, livein.y);
    return stateMachine.changeState(STATES.LIVE);
  }

  lilboo.popupHandleCount(!lilboo.handlePopups(result));

  if (len >= 4 && lilboo.yoloFindOne(null, ["点赞", "评论", "收藏", "分享"], "douyin")) {
    videoCount++;

    lilboo.log(`正在刷第 ${videoCount} 个视频`);

    sleep(random(4444, 8888)); // 随机停留时间
    // 随机点赞
    lilboo.randomLike(CONFIG.LIKE_PROBABILITY) && likeCount++;

    sleep(2222); // 随机停留时间
    // 随机评论
    lilboo.randomComment(CONFIG.COMMENT_PROBABILITY) && commentCount++;

    sleep(2222); // 随机停留时间
    // 随机切换到热点新闻
    if (Math.random() < 0.2 && lilboo.yoloClickOne(null, ["搜索"], "douyin")) return Math.random() < 0.3 ? stateMachine.changeState(STATES.NEWS) : stateMachine.changeState(STATES.LIVE);

    sleep(random(2222, 4444)); // 随机停留时间
    // 在首页，开始刷视频

    lilboo.swipe("up");
    sleep(2000);

    return;
  }

  if (len >= 4 && lilboo.ocrClick("精选", true, [0, device.height * 0.9, device.width, device.height * 0.1], result)) return;

  lilboo.yoloClickOne([0, 0, device.width, device.height * 0.1], ["<"], "2");
  lilboo.back();
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(2000);
}

// 直播间状态处理
function live() {
  lilboo.log("进入直播间养号状态");
  liveRoomCount++;

  let enterLiveRoom = false;
  let liveRoomExitCount = 0;
  let liveSearchCount = 0;

  let startTime = Date.now();

  while (stateMachine.currentState === STATES.LIVE &&
    Date.now() - startTime < CONFIG.LIVE_ROOM_DURATION) {

    // 检查是否还在直播间
    let img = captureScreen();
    let liveGift = CONFIG.LIVE_GIFT(img);
    let liveGoldkey = CONFIG.LIVE_GOLDKEY(img);
    let liveTicket = CONFIG.LIVE_TICKET(img);
    img.recycle();
    img = null;

    if (liveGift || liveGoldkey || liveTicket) {
      enterLiveRoom = true;
      liveRoomExitCount = 0;
      // 在直播间内，执行养号行为
      lilboo.log("在直播间内，执行养号行为");

      // 随机点赞
      lilboo.randomLike(CONFIG.LIKE_PROBABILITY);

      if (Math.random() < 0.1 && lilboo.ocrClick("关注", true, [0, 0, device.width, device.height * 0.2])) {
        lilboo.log("关注主播");
        lilboo.ocrClick("加入粉丝团", false);
        lilboo.back();
      }

      // if (Math.random() < 0.1 && liveHeart) {
      //   lilboo.log("在直播间送个小礼物");
      //   lilboo.click(liveHeart.x, liveHeart.y);
      //   lilboo.ocrClick("确认", true);
      // }

      if (Math.random() < 0.1 && lilboo.ocrClick("说点什么", false, [0, device.height * 0.9, device.width, device.height * 0.1])) {
        lilboo.log("直播间评论");
        lilboo.paste(CONFIG.COMMENTS[random(0, CONFIG.COMMENTS.length - 1)]);
        lilboo.ocrClick("说点什么", false, [0, device.height * 0.9, device.width, device.height * 0.1]);
        lilboo.ocrClick("发送", true)
      }

      sleep(random(18888, 28888)); // 随机停留
    } else if (enterLiveRoom) {
      if (++liveRoomExitCount > 3) return stateMachine.changeState(STATES.VIDEO);
      lilboo.log(`未检测到直播间元素，重试第${liveRoomExitCount}次`);
      lilboo.back(3000);
      continue;
    } else {
      if (liveSearchCount++ > 0) return stateMachine.changeState(STATES.VIDEO);
      lilboo.paste(CONFIG.LIVE_KEYWORDS[random(0, CONFIG.LIVE_KEYWORDS.length - 1)]);
      sleep(1000);
      lilboo.ocrClick("搜索", true, [0, 0, device.width, device.height * 0.1]);
      for (let i = 0; i < 3; i++) {
        let cresult = lilboo.getOcr();
        lilboo.ocrClick("直播中", false, null, cresult) || lilboo.ocrClick("直播", false, null, cresult);
        sleep(1000);
      }
      sleep(5000);
    }
  }

  // 直播间时间到，返回刷视频状态
  lilboo.log("直播间停留时间到，返回刷视频状态");
  stateMachine.changeState(STATES.VIDEO);
}

// 热点新闻状态处理
function news() {
  lilboo.log("进入热点新闻状态");
  let newsExitCount = 0;
  newsCount++;

  lilboo.back();
  let douyinHotNews = lilboo.ocrWord(["快手热榜", "我的热点", "热搜人物", "直播榜", "购物榜"]);
  if (!douyinHotNews) return stateMachine.changeState(STATES.VIDEO);
  lilboo.click(device.width * 0.3, random(douyinHotNews.y + 100, device.height));
  lilboo.click(device.width * 0.3, device.height * 0.5);

  let startTime = Date.now();

  while (stateMachine.currentState === STATES.NEWS &&
    Date.now() - startTime < CONFIG.NEWS_DURATION) {

    if (!lilboo.yoloFindOne(null, ["点赞", "评论", "收藏", "分享"], "douyin")) {
      if (++newsExitCount >= 3) return stateMachine.changeState(STATES.VIDEO);
      lilboo.back();
      continue;
    }

    newsVideoCount++;
    newsExitCount = 0;
    lilboo.log(`正在刷第 ${newsVideoCount} 个热点新闻`);

    sleep(random(4444, 6666)); // 随机停留时间
    lilboo.randomLike(CONFIG.LIKE_PROBABILITY) && likeCount++;

    sleep(2222); // 随机停留时间
    lilboo.randomComment(CONFIG.COMMENT_PROBABILITY) && commentCount++;

    sleep(random(4444, 6666));
    // 上滑查看更多新闻
    lilboo.swipe("up");
    sleep(2222);
  }

  // 新闻浏览时间到，返回刷视频状态
  lilboo.log("热点新闻浏览时间到，返回刷视频状态");
  stateMachine.changeState(STATES.VIDEO);
}

function ensureInMoneyPage() {
  for (let i = 0; i < 8; i++) {
    sleep(2000)
    let result = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    // 检查是否已在赚钱页面
    if (len >= 3 && lilboo.ocrWord("领现金", false, [0, 0, device.width, device.height * 0.2], result)) return result;


    if (len >= 3 && lilboo.ocrClick("详情", false, [0, 0, device.width, device.height * 0.1], result)) continue;

    lilboo.handlePopups(result);
    let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;

    let redPacket = images.findMultiColors(captureScreen(), "#ee5000", [[-13, -14, "#ff0037"], [-1, -13, "#ff002f"], [15, -12, "#ff0037"], [-18, -1, "#ffc27a"], [0, -6, "#fff5af"], [19, 0, "#ffaf6e"], [-19, 12, "#ff3625"], [-1, 8, "#ff8f37"], [14, 12, "#ff0039"], [-13, 24, "#ff003d"], [14, 24, "#ff0041"]], { threshold: [26] })
    if (homeLen >= 3 && redPacket) {
      lilboo.click(redPacket.x, redPacket.y);
      continue;
    }

    if (homeLen >= 3 && lilboo.ocrClick("精选", true, [0, device.height * 0.9, device.width, device.height * 0.1], result)) continue;

    // 其他情况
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

function executeTasks(result) {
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

      case "点可领":
        lilboo.handlePopups();
        return true


      case "签到":
        sleep(5000);
        let signResult = lilboo.getOcr();
        lilboo.ocrClick("立即签到", false, null, signResult) || lilboo.ocrClick("签到领", false, null, signResult);
        return true
    }
  }
}

function tasks() {
  let result = ensureInMoneyPage();
  if (!result) return stateMachine.changeState(STATES.VIDEO);

  lilboo.handlePopups()

  if (executeTasks(result)) return;

  return stateMachine.changeState(STATES.VIDEO);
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
      if (confirm("检测到HID失效,点击确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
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
// 主状态机循环
function runStateMachine() {
  while (stateMachine.currentState !== STATES.EXIT) {
    if (checkExitConditions()) break;

    // 每10分钟检查一次是否需要执行任务
    if (stateMachine.loginState && Date.now() - stateMachine.executeTasksTime >= 20 * 60 * 1000) {
      lilboo.log("定时执行任务");
      stateMachine.executeTasksTime = Date.now();
      stateMachine.changeState(STATES.TASKS);
    }

    switch (stateMachine.currentState) {
      case STATES.LOGIN:
        if (login()) stateMachine.changeState(STATES.VIDEO);
        else stateMachine.changeState(STATES.EXIT);
        break;

      case STATES.VIDEO:
        video();
        break;

      case STATES.LIVE:
        live();
        break;

      case STATES.NEWS:
        news();
        break;

      case STATES.TASKS:
        tasks();
        break;

      default:
        lilboo.log(`未知状态: ${stateMachine.currentState}`);
        stateMachine.changeState(STATES.EXIT);
        break;
    }
    sleep(1000);
  }

  // 输出统计信息
  lilboo.log(`脚本执行完成！统计信息:`);
  lilboo.log(`- 刷视频数量: ${videoCount}`);
  lilboo.log(`- 刷热点新闻视频数量: ${newsVideoCount}`);
  lilboo.log(`- 点赞数量: ${likeCount}`);
  lilboo.log(`- 评论数量: ${commentCount}`);
  lilboo.log(`- 进入直播间次数: ${liveRoomCount}`);
  lilboo.log(`- 浏览新闻次数: ${newsCount}`);
}

function main() {
  lilboo.KEY_WORDS.unshift({ word: "立即签到", isEquals: true })
  runStateMachine();
}

module.exports = main;