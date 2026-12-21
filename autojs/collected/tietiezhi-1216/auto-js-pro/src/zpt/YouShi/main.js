// 导入工具函数和配置项
var Utils = require("./utils.js");
const config = {
  app: {
    targetAppPackage: "com.ss.android.article.search ", // 目标应用的包名
    targetAppName: "有柿", // 目标应用名
  },
  videoSwipeTime: 20, // 视频浏览时长（分钟）
  adTimeOut: 40 * 1000, // 广告超时等待退出时间 // 单位：毫秒
};

/**
 * 返回目标应用
 * @description 检查当前应用是否为目标应用，如果不是则启动目标应用
 * 1. 检查当前应用包名是否为目标应用
 * 2. 如果不是目标应用，则启动目标应用
 * 3. 等待应用启动完成
 */
function backToApp() {
  if (currentPackage() != getPackageName(config.app.targetAppName)) {
    console.log("当前应用不是目标应用，尝试启动目标应用");
    launchApp(config.app.targetAppName);
    sleep(2000);
  }
}
/**
 * 随机等待指定时间范围内的时间
 * @param {number} min - 最小等待时间（毫秒）
 * @param {number} max - 最大等待时间（毫秒）
 * @description 在自动化操作中模拟人工操作的随机等待时间，避免固定间隔导致的机器行为特征
 */
function randomSleep(min, max) {
  sleep(random(min, max));
}

/**
 * 在控件周围随机位置进行点击
 * @param {UiObject} obj - 目标控件对象
 * @param {Number} offset - 随机偏移量（像素），默认为10
 * @returns {boolean} 点击是否成功
 * @description 模拟人工点击的随机性，避免总是点击控件正中心
 */
function clickBounds(obj, offset) {
  offset = offset || 10;
  if (!obj) {
    console.warn("控件不存在");
    return false;
  }
  var rect = obj.bounds();
  click(
    rect.centerX() + random(-offset, offset),
    rect.centerY() + random(-offset, offset)
  );
  sleep(1000);
}

/**
 * 自动上滑浏览视频
 * @param {number} duration - 运行时长（分钟），默认10分钟
 * @description 模拟用户浏览短视频的行为，包括：
 * 1. 自动上滑切换视频
 * 2. 随机观看时长（8-14秒）
 * 3. 到达指定时长后自动退出
 */
function videoSwipeUp(duration) {
  duration = duration * 1000 * 60 || 10 * 60 * 1000; // 将分钟转换为毫秒
  const startTime = Date.now();

  while (true) {
    // 检查是否超过运行时长
    if (Date.now() - startTime >= duration) {
      console.log("达到预设运行时长，退出脚本");
      break;
    }
    // 执行上滑操作，参数：持续时间200-400ms，滑动距离800-1200像素
    swipee(random(200, 400), random(800, 1200), "up");
    // 随机观看时长8-14秒
    sleep(random(8000, 14000));
  }
}

/**
 * 封装的多方向滑动方法
 * @param {number} duration - 滑动持续时间（毫秒）
 * @param {number} distance - 滑动距离（像素）
 * @param {string} direction - 滑动方向，可选值："up", "down", "left", "right"
 * @description
 * 1. 根据指定方向计算滑动的起点和终点坐标
 * 2. 在起点和终点附近随机偏移，模拟人工滑动的不规则性
 * 3. 适配不同屏幕尺寸，使用屏幕宽高的相对比例计算坐标
 */

function swipee(duration, distance, direction) {
  const width = device.width;
  const height = device.height;

  let startX, startY, endX, endY;
  switch (direction) {
    case "up":
      startX = width / 2 + random(-50, 50);
      startY = height * 0.8 + random(-50, 50);
      endX = startX;
      endY = startY - distance;
      break;
    case "down":
      startX = width / 2 + random(-50, 50);
      startY = height * 0.2 + random(-50, 50);
      endX = startX;
      endY = startY + distance;
      break;
    case "left":
      startX = width * 0.8 + random(-50, 50);
      startY = height / 2 + random(-50, 50);
      endX = startX - distance;
      endY = startY;
      break;
    case "right":
      startX = width * 0.2 + random(-50, 50);
      startY = height / 2 + random(-50, 50);
      endX = startX + distance;
      endY = startY;
      break;
    default:
      console.warn("无效的滑动方向");
      return;
  }
  randomSwipe(startX, startY, endX, endY, duration);
}

/**
 * 随机生成曲线滑动路径并执行滑动
 * @param {number} x1 起点X坐标
 * @param {number} y1 起点Y坐标
 * @param {number} x2 终点X坐标
 * @param {number} y2 终点Y坐标
 * @param {number} duration 滑动时间（毫秒）
 */
/**
 * 生成并执行曲线滑动路径
 * @param {number} x1 - 起点X坐标
 * @param {number} y1 - 起点Y坐标
 * @param {number} x2 - 终点X坐标
 * @param {number} y2 - 终点Y坐标
 * @param {number} duration - 滑动持续时间（毫秒）
 * @description
 * 1. 在起点和终点位置添加随机偏移（±50像素）
 * 2. 生成两个中间控制点，形成三阶贝塞尔曲线路径
 * 3. 通过gesture函数执行滑动，模拟真实的人工滑动轨迹
 */
function randomSwipe(x1, y1, x2, y2, duration) {
  // 起点和终点的随机偏移
  const offsetX1 = random(-50, 50);
  const offsetY1 = random(-50, 50);
  const offsetX2 = random(-50, 50);
  const offsetY2 = random(-50, 50);

  // 构建曲线路径，包含起点、两个控制点和终点
  const path = [
    [x1 + offsetX1, y1 + offsetY1],
    [
      x1 + (x2 - x1) * 0.3 + random(-50, 50), // 第一控制点
      y1 + (y2 - y1) * 0.3 + random(-50, 50),
    ],
    [
      x1 + (x2 - x1) * 0.6 + random(-50, 50), // 第二控制点
      y1 + (y2 - y1) * 0.6 + random(-50, 50),
    ],
    [x2 + offsetX2, y2 + offsetY2],
  ];

  gesture(duration, path); // 执行曲线滑动
}
// // 定义返回目标 App 的函数
// function backToApp() {
//   if (currentPackage() == config.app.targetAppPackage) {
//     return;
//   }
//   launchApp(config.app.targetAppName);
//   randomSleep(1000, 2000);
// }

/**
 * 检查并确保进入赚钱任务页面
 * @returns {boolean} 是否成功进入赚钱页面
 * @description
 * 1. 通过特征文本判断是否在赚钱页面
 * 2. 如果不在赚钱页面，尝试通过点击"任务"按钮进入
 * 3. 如果进入失败，会返回上一页并重试
 * 4. 设置了超时和重试机制，避免无限循环
 */
function checkInMoneyPage() {
  backToApp();
  // 检查是否已在赚钱页面
  let element = textMatches(
    /.*?(去赚钱|现金收益|任务中心|开宝箱得金币)/
  ).findOne(2000);
  if (element) {
    console.log("找到赚钱页面特征元素,已进入页面");
    return true;
  }

  log("尝试进入赚钱页面");
  log("尝试使用text属性查找'任务'按钮");

  let success = false;
  while (success !== true) {
    // 查找并点击"任务"按钮
    let moneyButton = text("任务").findOne(3000);
    if (moneyButton) {
      log("找到'任务'按钮，尝试点击");
      clickBounds(moneyButton, 10);
      log("点击'任务'按钮完成");

      // 等待页面加载并检查是否进入成功
      log("等待赚钱页面加载...");
      let element = textMatches(
        /.*?(去赚钱|现金收益|任务中心|开宝箱得金币)/
      ).findOne(2000);
      if (element) {
        console.log("找到赚钱页面特征元素,已进入页面");
        success = true;
        return true;
      }
    }

    // 如果未找到按钮或进入失败，返回上一页重试
    log("尝试返回查找");
    back();
    randomSleep(800, 1600);
  }
}

/**
 * 执行每日签到任务
 * @returns {boolean} 签到是否成功
 * @description
 * 1. 确保进入赚钱任务页面
 * 2. 查找并点击签到按钮
 * 3. 等待动画完成后点击领取奖励
 * 4. 处理可能出现的广告弹窗
 */
function signDaily() {
  // 确保在赚钱页面
  checkInMoneyPage();

  // 查找并点击签到按钮
  if (!Utils.clickText("立即领取")) {
    console.log("未找到签到按钮");
    return false;
  }

  // 等待动画完成
  randomSleep(1000, 2000);

  // 点击领取奖励
  if (!Utils.clickText("点击领取")) {
    console.log("未找到领取按钮");
    return false;
  }

  // 尝试关闭广告弹窗
  let closeAd = Utils.findWordsappoint(
    "x",
    device.width * 0.3,
    device.height * 0.3,
    device.width * 0.7,
    device.height * 0.7
  );
  if (closeAd) {
    click(closeAd.x, closeAd.y);
    return true;
  }
}

/**
 * 执行观看任意内容赚钱任务
 * @returns {boolean} 任务是否执行成功
 * @description
 * 1. 确保在赚钱页面
 * 2. 查找并点击"看任意内容赚钱"按钮
 * 3. 在其父元素中查找"去赚钱"按钮
 * 4. 进入视频浏览模式并执行上滑操作
 */
function watchEverything() {
  checkInMoneyPage();
  if (!Utils.clickObj(text("去赚钱"))) {
    console.log("未找到'去赚钱'按钮");
    return false;
  }
  // 点击成功后开始看内容
  randomSleep(500, 1000);
  console.log("开始看内容");
  videoSwipeUp(config.videoSwipeTime);
  return true;
}

/**
 * 执行吃饭补贴任务
 * @returns {boolean} 任务是否执行成功
 * @description
 * 1. 确保在赚钱页面
 * 2. 查找并点击吃饭补贴按钮
 * 3. 等待并观看广告视频
 * 4. 处理可能出现的弹窗
 */
function mealSubsidy() {
  console.log("开始执行任务: mealSubsidy");
  checkInMoneyPage();

  if (!Utils.clickText("吃饭补贴")) {
    console.log("未找到'吃饭补贴'按钮");
    return false;
  }
  randomSleep(1000, 2000);
  if (Utils.clickObj(textContains("看视频领补贴"))) {
    waitForAdComplete();
    randomSleep(1000, 2000);
    // 等待并观看第二个广告
    waitForAdComplete();
    return true;
  }
  randomSleep(1000, 2000);
  if (detectAndHandlePopups()) {
    // 处理弹窗并观看广告
    waitForAdComplete();
  }
  console.log("未弹出看广告弹窗，任务失败");
  return false;
}

/**
 * TODO:执行睡觉赚钱任务
 * @returns {boolean} 任务是否可执行
 * @description
 * 1. 检查当前时间是否在任务可执行时间范围内（20:00-02:00）
 * 2. 如果不在时间范围内，返回false
 * 3. 在时间范围内返回true，表示可以执行任务
 */
function getMoneyBySleep() {
  let now = new Date(Date.now());
  if (now.getHours() < 20 && now.getHours() >= 2) {
    console.log("当前时间不在睡觉赚钱时间范围内");
    return false;
  }
  return true;
}

/**
 * 执行阅读内容或观看视频赚金币任务
 * @returns {boolean} 任务是否执行成功
 * @description
 * 1. 确保在赚钱页面
 * 2. 处理可能的翻倍奖励机会
 * 3. 查找并点击去阅读按钮
 * 4. 切换到视频模式并执行上滑浏览
 * 5. 任务完成后返回任务页面
 */
function readOrWatch() {
  checkInMoneyPage();
  if (Utils.textExists("去翻倍")) {
    Utils.clickText("去翻倍");
    console.log("出现去翻倍按钮，点击");
    randomSleep(1000, 2000);
    //检测弹窗
    detectAndHandlePopups();
  }

  if (Utils.textExists("点击领取")) {
    randomSleep(1000, 2000);
    Utils.clickText("点击领取");
    randomSleep(1000, 2000);
    //检测弹窗
    detectAndHandlePopups();
  }
  if (!Utils.clickText("去阅读")) {
    console.log("未找到'去阅读'按钮");
    return false;
  }

  // 切换到视频模式
  // 点击进视频再上滑刷
  randomSleep(1000, 2000);
  if (!Utils.clickObj(text("视频"))) {
    console.log("未找到'视频'按钮");
    return false;
  }
  randomSleep(1000, 2000);
  videoSwipeUp(config.videoSwipeTime);
  Utils.clickText("任务");
  return true;
}
// getCoinByWatchAd();
/**
 * 执行看广告赚金币任务
 * @returns {boolean} 任务是否执行成功
 * @description
 * 1. 确保在赚钱页面
 * 2. 检查每日任务完成次数（上限10次）
 * 3. 点击领福利按钮观看广告
 * 4. 等待广告播放完成
 */
function getCoinByWatchAd() {
  checkInMoneyPage();
  let watchBtn = text("看广告赚金币").findOne(500);
  if (!watchBtn) {
    console.log("未找到'看广告赚金币'按钮");
    return false;
  }

  // 检查任务完成次数
  let times = textContains("每天可完成10次").findOne(2000);
  let match = times.text().match(/.*?已完成(.*?)\/(.*?)次/);
  console.log("今日可完成次数：" + match[2]);
  console.log("今日已完成次数：" + match[1]);

  // 判断是否达到每日上限
  if (match[1] >= match[2]) {
    console.log("今日已完成10次");
    return false;
  }

  // 点击领福利按钮
  if (!Utils.clickText("领福利")) {
    console.log("未找到'领福利'按钮");
    return false;
  }

  // 等待广告播放完成
  waitForAdComplete();
}

/**
 * 执行开宝箱得金币任务
 * @returns {boolean} 任务是否执行成功
 * @description
 * 1. 确保在赚钱页面
 * 2. 点击开宝箱按钮
 * 3. 处理弹窗并观看广告
 * 4. 等待广告播放完成
 */
function openTreasureBoxForCoins() {
  checkInMoneyPage();
  if (!Utils.clickText("开宝箱得金币")) {
    console.log("未找到'开宝箱得金币'按钮");
    return false;
  }

  randomSleep(1000, 2000);
  if (!detectAndHandlePopups()) {
    console.log("点击开宝箱后，没有弹框，可能未成功进入");
    return false;
  }

  if (!waitForAdComplete()) {
    console.log("观看广告超时退出机制");
    return false;
  }
  return true;
}

/**
 * 执行发评论赚金币任务
 * @returns {boolean} 任务是否执行成功
 * @description
 * 1. 确保在赚钱页面
 * 2. 点击去发评按钮
 * 3. 随机发送文字评论
 * 4. 随机发送语音评论
 * 5. 返回任务页面
 */
function getCoinByComment() {
  checkInMoneyPage();
  if (!Utils.clickText("去发评")) {
    console.log("未找到'去发评'按钮");
    return false;
  }

  randomSleep(1000, 2000);
  // 发送文字评论
  if (Utils.clickObj(id("iet"))) {
    randomSleep(1000, 2000);
    // 预设评论文本列表
    var commentTexts = [
      "真不错",
      "支持一下",
      "666",
      "加油",
      "继续努力",
      "很棒",
      "喜欢",
      "赞",
      "不错不错",
      "继续加油",
    ];
    // 随机选择一条评论
    var randomComment =
      commentTexts[Math.floor(Math.random() * commentTexts.length)];
    setText(randomComment);
    randomSleep(1000, 2000);
    Utils.clickText("发送");
  }

  randomSleep(1000, 2000);
  // 发送语音评论
  if (Utils.clickObj(id("iof"))) {
    randomSleep(1000, 2000);
    let voice = id("h1w").findOne(1000).bounds();
    // 随机位置长按录音4-6秒
    press(
      voice.centerX() + random(-50, 50),
      voice.centerY() + random(-50, 50),
      random(4000, 6000)
    );
    randomSleep(1000, 2000);
    Utils.clickText("发送");
  }
  back();

  return true;
}
/**
 * 等待广告播放完成并处理相关弹窗
 * @returns {boolean} 广告是否正常完成
 * @description
 * 1. 设置60秒超时时间
 * 2. 监测广告播放状态（等待文本、返回按钮、领取成功等）
 * 3. 处理各种弹窗和状态变化
 * 4. 确认返回任务中心
 */
function waitForAdComplete() {
  console.log("等待广告结束");
  var startTime = Date.now();
  randomSleep(1000, 2000);

  // 40秒超时机制
  while (Date.now() - startTime < config.adTimeOut) {
    // 检测广告播放等待文本
    let waitingText = textMatches(/.*?秒后可领奖励/).findOne(3000);
    if (waitingText) {
      console.log("广告正在播放中");
      detectAndHandlePopups();
      randomSleep(5000, 10000);
      continue;
    }

    // 检测返回按钮
    let exitBtn = desc("返回").findOne(3000);
    if (exitBtn) {
      back();
      randomSleep(1000, 2000);
      continue;
    }

    // 检测领取成功提示
    let successText = text("领取成功").findOne(3000);
    if (successText) {
      console.log("出现领取成功，点击返回");
      randomSleep(800, 1600);
      back();
      // 处理可能出现的再看一个视频弹窗
      if (detectAndHandlePopups()) {
        startTime = Date.now();
        console.log("返回后出现弹窗，点击再看一个视频");
        continue;
      }
    }

    // 检测是否返回任务中心
    let element = textMatches(
      /.*?(去赚钱|现金收益|任务中心|开宝箱得金币)/
    ).findOne(2000);
    if (element) {
      console.log("检测到任务中心元素，广告已完成");
      return true;
    }

    let mealElement = textMatches(/再过.*?领取.*?补贴/).findOne(2000);
    if (mealElement) {
      console.log("未到开饭时间");
      return true;
    }
  }
}

/**
 * 检测并处理各类弹窗
 * @returns {boolean} 是否成功处理了弹窗
 * @description
 * 1. 定义常见弹窗按钮文本及其匹配方式
 * 2. 遍历检测每种弹窗类型
 * 3. 根据匹配方式（精确/包含）查找按钮
 * 4. 点击对应按钮处理弹窗
 */
function detectAndHandlePopups() {
  log("检测是否有弹窗");

  // 定义需要检测的弹窗按钮文本
  const popupTexts = [
    { text: "开心收下", isContains: false }, // 奖励领取确认
    { text: "看视频再领", isContains: true }, // 翻倍奖励
    { text: "看视频再得", isContains: true }, // 额外奖励
    { text: "看视频领", isContains: true }, // 视频奖励
    { text: "知道了", isContains: true }, // 提示确认
    { text: "点击领取", isContains: false }, // 直接领取
  ];

  // 遍历检测每个弹窗文本
  for (let item of popupTexts) {
    if (item.isContains) {
      // 模糊匹配文本
      if (Utils.clickObj(textContains(item.text))) {
        log("点击弹窗按钮：" + item.text);
        return true;
      }
    } else {
      // 精确匹配文本
      if (Utils.clickText(item.text)) {
        log("点击弹窗按钮：" + item.text);
        return true;
      }
    }
  }

  return false;
}

const TaskManager = {
  tasks: {
    // signDaily: {
    //   func: signDaily,
    //   lastExecuteTime: 0,
    //   type: "cooldown",
    //   cooldownTime: 24 * 60 * 60 * 1000, // 24小时冷却时间
    // },
    watchEverything: {
      func: watchEverything,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 20 * 60 * 1000, // 20分钟冷却时间
    },
    mealSubsidy: {
      func: mealSubsidy,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 3 * 60 * 60 * 1000, // 3小时冷却时间
    },
    // getMoneyBySleep: {
    //   func: getMoneyBySleep,
    //   lastExecuteTime: 0,
    //   type: "cooldown",
    //   cooldownTime: 20 * 60 * 1000, // 20分钟冷却时间
    // },
    readOrWatch: {
      func: readOrWatch,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 10 * 60 * 1000, // 10分钟冷却时间
    },

    getCoinByWatchAd: {
      func: getCoinByWatchAd,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 10 * 60 * 1000, // 10分钟冷却时间
    },
    getCoinByComment: {
      func: getCoinByComment,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 24 * 60 * 60 * 1000,
    },
    openTreasureBoxForCoins: {
      func: openTreasureBoxForCoins,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 10 * 60 * 1000,
    },
  },
  getSortedTasks: function () {
    let now = Date.now();
    const awailablsTasks = Object.entries(this.tasks).filter(([, task]) => {
      if (
        task.type === "cooldown" &&
        now - task.lastExecuteTime < task.cooldownTime //
      ) {
        return false;
      }
      return true;
    });

    return awailablsTasks.sort(([, taskA], [, taskB]) => {
      // 如果有priority属性，优先按priority排序（大的排后面）
      if (taskA.priority && taskB.priority) {
        return taskA.priority - taskB.priority;
      }
      // 如果只有一个有priority，有priority的排后面
      if (taskA.priority) return 1;
      if (taskB.priority) return -1;
      // 都没有priority，按原来的逻辑排序
      return taskA.lastExecuteTime - taskB.lastExecuteTime;
    });
  },
  // 执行单个任务
  executeTask: function (taskName) {
    const task = this.tasks[taskName];
    if (!task) {
      console.error("任务不存在：" + taskName);

      return false;
    }
    let now = Date.now();
    // 检查任务是否需要冷却
    if (
      task.type === "cooldown" &&
      now - task.lastExecuteTime < task.cooldownTime
    ) {
      console.log(`任务 ${taskName} 冷却中，跳过执行`);
      return false;
    }

    try {
      console.log(`开始执行任务: ${taskName}`);
      task.lastExecuteTime = Date.now(); // 记录任务执行完成时间
      task.func();
      console.log(`任务执行成功：${taskName}`);
      return true;
    } catch (error) {
      console.error(`任务执行失败：${taskName}`, error);
      return false;
    }
  },
  // 循环执行任务
  startTaskLoop: function () {
    while (true) {
      try {
        // 执行所有任务;
        let taskToExecute = this.getSortedTasks();
        for (let i = 0; i < taskToExecute.length; i++) {
          if (this.executeTask(taskToExecute[i][0])) {
            break;
          }
          console.log(
            `任务 ${taskToExecute[i][0]} 执行失败，准备执行下一个任务`
          );
          randomSleep(1000, 2000);
        }
      } catch (error) {
        console.error("任务循环出错:", error);
        sleep(5000);
      }
    }
  },
};
TaskManager.startTaskLoop();

/**
 * 待办事项
 * @todo
 * 1. 恭喜获得现金红包 - 处理获得现金红包时的弹窗
 * 2. 签到成功后的页面关闭 - 完善签到成功后的页面处理逻辑
 */
