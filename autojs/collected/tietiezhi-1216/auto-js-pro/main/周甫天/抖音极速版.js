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
    "default": 30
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
      "签到",
      "金币红包雨",
      "点击领,开宝箱得金币",
      "预约领金币,一键领金币"
    ],
    "options": [
      { "value": "预约领金币,一键领金币", "label": "预约领金币" },
      { "value": "签到", "label": "签到" },
      { "value": "点击领,开宝箱得金币", "label": "开宝箱" },
      { "value": "吃饭打卡赚金币", "label": "吃饭打卡赚金币" },
      { "value": "看广告赚金币", "label": "看广告赚金币" },
      { "value": "天天领金币", "label": "天天领金币" },
      { "value": "逛街赚钱", "label": "逛街赚钱" },
      { "value": "看指定视频得金币", "label": "看指定视频得金币" },
      { "value": "金币红包雨", "label": "金币红包雨" },
      { "value": "待领取", "label": "待领取" }
    ]
  }
]
// @configuration_end
// "吃饭打卡赚金币",
// "看广告赚金币",
// "天天领金币",
// "逛街赚钱",
// "看指定视频得金币",
// "金币红包雨",
// "待领取"
var { Lilboo } = require("../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "抖音极速版养号"; // 脚本名称
const APP_LABEL = "抖音极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.ugc.aweme.lite"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
lilboo.log(`已运行时长：${~~(storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60)}分钟，此次运行时长：${duration}分钟`);

const TASKS = [
  {
    name: "金币红包雨",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 5,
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
    name: "签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 20,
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
    enabled: false,
    cooldown: 1000 * 60 * 60 * 3,
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btnWord: "去领取",
    enabled: false,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "天天领金币",
    btnWord: "去领取",
    enabled: false,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "逛街赚钱",
    btnWord: "去逛街",
    enabled: false,
    cooldown: 1000 * 60 * 12,
    lastExecutedTime: 0,
  },
  {
    name: "看指定视频得金币",
    btnWord: "去领取",
    enabled: false,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "待领取",
    btnWord: /^待领取$/,
    enabled: false,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
];

// 统一赋值 enabled 字段
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));

// 配置参数
const CONFIG = {
  HOME_ELEMENT: ["首页", "推荐", "关注", "同城", "直播", "商城", "团购", "我的", "朋友", "赚钱", "消息", "我", "展开", "万"],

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
    "开宝箱得金币",
    "新人1元提现",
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
  // 点赞评论配置
  LIKE_PROBABILITY: config.likeProbability / 100 || 0.3,
  COMMENT_PROBABILITY: config.commentProbability / 100 || 0.1,
  LIVE_ROOM_DURATION: (config.liveRoomDuration || 5) * 60 * 1000,
  NEWS_DURATION: (config.newsDuration || 3) * 60 * 1000,

  // 评论内容池
  COMMENTS: ["不错👍", "支持一下", "很棒", "继续加油", "喜欢这个", "有意思", "学到了", "分享得好", "太棒了"],

  // 汽车相关关键词
  LIVE_KEYWORDS: ["汽车", "车", "4S店", "新车", "二手车", "汽车评测", "汽车直播", "汽车销售", "梦幻西游", "游戏", "大话西游", "三国", "诛仙"],

  LIVE_HEART: (img) => images.findMultiColors(img || captureScreen(), "#ff7de2", [[-18, -16, "#fb6082"], [-11, -12, "#fe5fda"], [1, -9, "#ff5dcb"], [15, -16, "#f95f81"], [25, -10, "#fb6485"], [-26, -1, "#fe4e80"], [-15, 2, "#fe76e2"], [17, 3, "#fd3572"], [-16, 11, "#fd2e6b"], [-2, 12, "#f760e3"], [10, 14, "#fb3569"], [2, 18, "#919bf5"], [0, 22, "#81b6da"], [-3, 23, "#ca6d97"]], { region: [555, 2222], threshold: [26] }),
  LIVE_GIFT: (img) => images.findMultiColors(img || captureScreen(), "#ff3690", [[13, -14, "#fff3fb"], [22, -19, "#f30772"], [25, -22, "#ef1372"], [-13, -8, "#fb4492"], [8, -8, "#fefbf0"], [24, -8, "#f90f8b"], [30, -8, "#f62abd"], [-9, 5, "#ff459b"], [12, 5, "#fff6e5"], [27, 6, "#eb23af"], [-3, 16, "#ff4395"], [15, 20, "#f61278"], [27, 21, "#f230bf"]], { region: [555, 2222], threshold: [26] }),
  LIVE_MALL: (img) => images.findMultiColors(img || captureScreen(), "#ffc218", [[-23, -8, "#f3d635"], [3, -11, "#fcc321"], [22, -11, "#fbb12d"], [-17, 0, "#f9f4b1"], [17, 1, "#ffed94"], [-22, 11, "#fb7900"], [-1, 11, "#ff6501"], [16, 12, "#fd5c0f"], [-18, 22, "#f6a405"], [1, 21, "#d89555"], [15, 26, "#ed7600"]], { region: [555, 2222], threshold: [26] }),
  LIVE_PINWHELL: (img) => images.findMultiColors(img || captureScreen(), "#fe7448", [[-8, -17, "#feb421"], [1, -15, "#ffa915"], [12, -8, "#ffc124"], [31, -14, "#c351f7"], [-5, 3, "#fb4155"], [8, 3, "#fdfce7"], [19, 10, "#cb85fe"], [-11, 11, "#ff4b5d"], [1, 18, "#0edfff"], [19, 22, "#0dcfff"]], { region: [555, 2222], threshold: [26] }),
};

// 状态机状态定义
const STATES = {
  LOGIN: 'LOGIN',           // 登录状态
  VIDEO: 'VIDEO', // 刷视频状态
  LIVE: 'LIVE',   // 直播间状态
  NEWS: 'NEWS', // 热点新闻状态
  TASKS: 'TASKS', // 执行任务状态
  EXIT: 'EXIT'              // 退出状态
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

    const login_words = ["抖音商城", "观看历史", "我的钱包", "稍后再看", "作品", "收藏", "喜欢"];
    let len = login_words.filter(word => result.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, result);

    if (len >= 4 && !isLogin) {
      lilboo.log(`已登陆`);
      lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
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

  let result = lilboo.getOcr(null, "ppocr");

  // 检查是否在首页
  let len = CONFIG.HOME_ELEMENT.filter(item => result.some(res => res.text.includes(item))).length;

  let liveElement = lilboo.ocrWord(CONFIG.LIVE_KEYWORDS, false, [0, device.height * 0.8, device.width, device.height * 0.2], result);
  let livein = lilboo.ocrWord("直播中", false, [0, device.height * 0.8, device.width, device.height * 0.2], result);
  if (len >= 4 && Math.random() < 0.5 && liveElement && livein) {
    lilboo.click(livein.x, livein.y);
    return stateMachine.changeState(STATES.LIVE);
  }

  if (len >= 4 && lilboo.ocrWord(["不感兴趣", "查看商品详情", "上滑继续看视频", "直播中"], false, [0, device.height * 0.8, device.width, device.height * 0.2], result)) {
    lilboo.swipe("up");
    return;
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

  if (len >= 4 && lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result)) return;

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
    let liveHeart = CONFIG.LIVE_HEART(img);
    let liveGift = CONFIG.LIVE_GIFT(img);
    let livePinwheel = CONFIG.LIVE_PINWHELL(img);
    let liveMall = CONFIG.LIVE_MALL(img);
    img.recycle();
    img = null;

    if (liveHeart || liveGift || livePinwheel || liveMall) {
      enterLiveRoom = true;
      liveRoomExitCount = 0;
      // 在直播间内，执行养号行为
      lilboo.log("在直播间内，执行养号行为");

      // 随机点赞
      lilboo.randomLike(CONFIG.LIKE_PROBABILITY)

      if (Math.random() < 0.1 && lilboo.ocrClick("关注", true, [0, 0, device.width, device.height * 0.2])) {
        lilboo.log("关注主播");
        lilboo.ocrClick("加入粉丝团", false);
        lilboo.back();
      }

      if (Math.random() < 0.1 && liveHeart) {
        lilboo.log("在直播间送个小礼物");
        lilboo.click(liveHeart.x, liveHeart.y);
        lilboo.ocrClick("确认", true);
      }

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
        sleep(5000);
      }
      sleep(3000);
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
  let douyinHotNews = lilboo.ocrWord(["抖音热榜", "直播榜", "团购榜", "品牌榜", "音乐榜"]);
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
    let result = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    // 检查是否已在赚钱页面
    if (len >= 6 && lilboo.ocrWord("去提现", false, [0, 0, device.width, device.height * 0.2], result)) return result;

    // 在赚钱页面但不是在页面顶部，点击详情按钮
    let details = lilboo.ocrWord("详情", false, null, result);
    if (len >= 6 && details) {
      lilboo.yoloClickOne();
      lilboo.click(details.x, details.y);
      continue;
    }

    let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
    let redPacket = images.findMultiColors(captureScreen(), "#ffd69b", [[-13, -16, "#fe364b"], [16, -18, "#fe3854"], [-15, -1, "#fb8069"], [5, 0, "#ffd69b"], [17, 1, "#ffe2b3"], [-13, 15, "#fc2f44"], [17, 20, "#fd2646"], [-9, 25, "#fc2e43"], [13, 29, "#fd2b49"]], { threshold: [26] })
      || images.findMultiColors(captureScreen(), "#ffe8be", [[22, 2, "#ffd990"], [41, 4, "#ffedbf"], [56, 1, "#ffebc7"], [25, -26, "#ff3b71"], [26, -3, "#ffeeca"], [28, 11, "#ffc970"], [28, 34, "#ff4a6e"], [53, -21, "#ff3367"], [33, -1, "#ffecc5"], [21, 8, "#ffd383"], [8, 30, "#ff5672"], [6, -21, "#ff4a72"], [17, -4, "#fff1c8"], [31, 9, "#ffcc73"], [52, 35, "#ff325c"]], { threshold: [26] })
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

      case "签到":
        sleep(5000);
        let signResult = lilboo.getOcr();
        lilboo.ocrClick("立即签到", false, null, signResult) || lilboo.ocrClick("签到领", false, null, signResult);
        return true

      case "看广告赚金币":
        lilboo.adHandle();
        return true

      case "天天领金币":
        sleep(5000);
        lilboo.yoloClickOne()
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

function tasks() {
  // if (lilboo.signal === "养号") return stateMachine.changeState(STATES.VIDEO);
  for (let i = 0; i < 6; i++) {
    let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
    if (!result) return stateMachine.changeState(STATES.VIDEO);

    if (executeTasks(result)) {
      lilboo.handlePopups();
      return;
    }

    lilboo.log(`当前页面没有可执行任务，上滑寻找任务`);
    lilboo.swipe("up");
    lilboo.yoloClickOne();
  }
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
      // lilboo.signal = "任务";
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
  runStateMachine();
}

module.exports = main;