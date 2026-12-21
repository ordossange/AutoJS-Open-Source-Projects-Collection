/**
 * 1. 看视频得金币
 * 2. 预约领金币
 * 3. 逛街赚钱
 * 4. 看指定视频得金币
 * 5. 天天领金币
 * 6. 逛商城赚金币
 * 7. 看短剧赚金币
 * 8. 开宝箱得金币
 * 9. 看广告赚金币
/**
 * 申请截图权限
 * @returns {boolean} 是否成功获取截图权限
 */
function requestCapturePermission() {
  // 启动权限监听线程
  threads.start(function () {
    const timeout = 15000;
    const startTime = new Date().getTime();
    while (new Date().getTime() - startTime < timeout) {
      var Template = ["允许", "立即", "开始"];
      for (let i = 0; i < Template.length; i++) {
        let allowBtn = textContains(Template[i]).clickable().findOne(500);
        if (allowBtn) {
          sleep(1000);
          console.log("找到权限弹窗，点击允许");
          allowBtn.click();
          return true;
        }
      }
    }
    console.log("未找到权限弹窗或超时");
    return false;
  });

  // 检查或请求截图权限
  if ($images.getScreenCaptureOptions()) {
    console.log("截图权限已获取");
    return true;
  } else {
    if (!requestScreenCapture()) {
      console.log("请求截图权限失败");
      return false;
    }
    return true;
  }
}

/**
 *
 * @param {string} pic 要查找的图片
 * @param {Number} XTOP 区域上坐标X
 * @param {Number} YTOP 区域上坐标Y
 * @param {Number} XBOTTOM 区域下坐标X
 * @param {Number} YBOTTOM 区域下坐标Y
 * @param {Number} SIM 相似度0.1-1.0
 * @returns 找到图片的坐标X,Y
 */
function findpic(pic, XTOP, YTOP, XBOTTOM, YBOTTOM, SIM) {
  var hellokitty = $images.read(pic);
  if (hellokitty) {
    var objectFeatures = $images.detectAndComputeFeatures(hellokitty);
    var capture = captureScreen();
    var sceneFeatures = $images.detectAndComputeFeatures(capture, {
      region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
    });
    var drawMatches = { threshold: SIM };
    var result = $images.matchFeatures(
      sceneFeatures,
      objectFeatures,
      drawMatches
    );
    if (result) {
      sceneFeatures.recycle();
      objectFeatures.recycle();
      hellokitty.recycle();
      return { x: ~~result.centerX, y: ~~result.centerY };
    } else {
      hellokitty.recycle();
      objectFeatures.recycle();
      hellokitty.recycle();
      return null;
    }
  } else {
    hellokitty.recycle();
    console.log("图片不存在");
    return null;
  }
}
/**
 *
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP 区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM 区域下坐标Y
 * @returns 当前屏幕包含的所有文字
 */
function findWords(XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let ocr = $ocr.create({ models: "default" });
  let capture = captureScreen();
  let result = ocr.detect(capture, {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
  });
  let content = "";
  result.forEach((item) => {
    content += item.text + "\n";
  });
  if (content) {
    ocr.release();
    return content;
  } else {
    ocr.release();
    return null;
  }
}
/**
 *
 * @param {string} Word 要查找的文字
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP 区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM 区域下坐标Y
 * @returns 要查找的文字所在的中心点坐标
 */
function findWordsappoint(Word, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let ocr = $ocr.create({ models: "default" });
  let capture = captureScreen();
  let result = ocr.detect(capture, {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
  });
  let autojs = result.find((item) => item.text.includes(Word));
  if (autojs) {
    ocr.release();
    return { x: ~~autojs.bounds.centerX(), y: ~~autojs.bounds.centerY() };
  } else {
    ocr.release();
    return null;
  }
}
/**
 * 随机点击控件
 * @param {UiObject} obj
 * @param {Number} offset
 * @returns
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
 * 随机点赞操作
 * @param {boolean} enable 是否开启点赞功能，默认关闭
 * @param {number} likeRate 点赞概率（0-1之间的小数，默认0.2）
 */
function randomLike(enable, likeRate) {
  enable = enable || false;
  likeRate = likeRate || 0.2;
  if (Boolean(!enable)) {
    return;
  }
  // 按指定概率执行点赞操作
  if (random(0, 1) < likeRate) {
    const like_btn = id("com.ss.android.ugc.aweme.lite:id/cow")
      .visibleToUser(true)
      .findOne(500);
    if (!like_btn) {
      console.log("未找到点赞按钮");
      return;
    }
    clickBounds(like_btn, 30);
    console.log("点赞成功");
    sleep(random(500, 1000)); // 模拟点击后的短暂停顿
  }
}

/**
 * 进入赚钱页面
 * @returns
 */
function enteyMoney() {
  var moneyBtn = id("com.ss.android.ugc.aweme.lite:id/f8m")
    .visibleToUser(true)
    .findOne(500);
  if (!moneyBtn) {
    console.log("未找到赚钱页面按钮");
    return;
  }
  clickBounds(moneyBtn, 10);
  console.log("进入赚钱页面");
}

/**
 * @returns 预约领金币
 */
function reservation() {
  console.log("开始执行：预约领金币");
  var reservBtn = swipeToFind(TaskManager.tasks.reservation.enterName);
  if (!reservBtn) {
    console.log("未找到预约按钮");
    return;
  }
  clickBounds(reservBtn, 10);
  sleep(2000);
  var GetItNowBtn = descMatches(/.*?(一键领取|预约领取).*?/).findOne(500);
  clickBounds(GetItNowBtn, 10);
  sleep(2000);
  if (descMatches(/.*?(一键领取|预约领取).*?/).findOne(1000)) {
    back();
    console.log("预约or领取成功");
    sleep(1000);
  }
  back();
}

/**
 * 逛街赚钱
 */
function streetEarnings() {
  console.log("开始执行：逛街赚钱");
  var streetBtn = swipeToFind(TaskManager.tasks.streetEarnings.enterName);
  if (!streetBtn) {
    console.log("未找到逛街按钮");
    return;
  }
  if (streetBtn) {
    // 获取控件的描述内容
    const description = streetBtn.desc(); // 修改变量名，避免与其他变量冲突
    // 使用正则表达式提取 # 的内容
    var match = description.match(/.*?每日可完成.*?(\d+)\/(\d+)次/);
  } else {
    console.log("未找到符合条件的控件");
  }
  // 提取的内容转为10进制进行比对
  if (parseInt(match[1], 10) >= parseInt(match[2], 10)) {
    console.log("今日逛街已完成");
    return;
  }
  console.log(`当前完成次数：${match[1]}可完成次数：${match[2]}`);
  clickBounds(streetBtn, 10);
  sleep(2000);
  let startTime = Date.now();

  // 滑动
  let upCount = 0; // 上滑计数
  let downCount = 0; // 下滑计数
  while (upCount < 10 || downCount < 10) {
    if (upCount < 10) {
      swipe(random(200, 400), random(800, 1200), "up");
      upCount++;
    } else if (downCount < 10) {
      swipe(random(200, 400), random(800, 1200), "down");
      downCount++;
    }

    // 检测是否弹出弹窗
    sleep(random(2000, 4000)); // 模拟滑动间的停顿
    if (dialogByPopUp() || Date.now() - startTime > 1000 * 100) {
      console.log("已领取奖励");
      sleep(2000);
      back();
      break;
    }

    if (upCount >= 10 && downCount >= 10) {
      upCount = 0; // 重置上滑计数
      downCount = 0; // 重置下滑计数
    }
  }
}

/**
 * 看指定视频得金币
 */

function watchSpecificVideoForCoins(duration, enableLike, likeRate) {
  console.log("开始执行：看指定视频得金币");
  // 实现看指定视频得金币的逻辑
  var specificVideoBtn = swipeToFind(
    TaskManager.tasks.watchSpecificVideoForCoins.enterName
  );
  if (!specificVideoBtn) {
    console.log("未找到看指定视频按钮");
    return false;
  }
  clickBounds(specificVideoBtn, 10);
  sleep(2000);
  douyinVideo(3, enableLike, likeRate);
  back();
  sleep(random(1000, 2000));
  dialogByPopUp(); // 弹窗处理
}

/**
 * 天天领金币
 */
// dailyCoins();
function dailyCoins() {
  console.log("开始执行：天天领金币");
  var isSigned = TaskManager.tasks.dailyCoins.enterName.findOne(500);
  if (isSigned) {
    console.log("今日已签到");
    return;
  }
  var dailyBtn = swipeToFind(descContains("今日签到立即领"));
  if (!dailyBtn) {
    console.log("未找到天天领金币按钮");
    return;
  }
  clickBounds(dailyBtn, 10);
  sleep(2000);
  var a = className("android.view.ViewGroup")
    .depth(20)
    .findOne()
    .parent()
    .parent();
  clickBounds(a, 10);
  sleep(2000);
  back();
  console.log("天天领金币完成");
}

/**
 * 签到领现金
 */
function signGetCash() {
  if (!backToMoneyPage()) {
    console.log("未找到赚钱页面按钮");
    return false;
  }
  sleep(5000);
  var signAtOnce = findpic(
    "/storage/emulated/0/1.png",
    0,
    device.height * 0.7,
    device.width,
    $device.height,
    0.2
  );
  if (signAtOnce) {
    click(signAtOnce.x, signAtOnce.y);
    console.log("找到图片并点击");
  } else {
    console.log("未找到图片");
  }

  console.log("签到领现金完成");
}

/**
 * 吃饭打卡赚金币
 */
// eatCheckIn();
function eatCheckIn() {
  console.log("开始执行：吃饭打卡赚金币");
  var eatBtn = swipeToFind(TaskManager.tasks.eatCheckIn.enterName);
  if (!eatBtn) {
    console.log("未找到吃饭打卡赚金币按钮");
    return;
  }
  clickBounds(eatBtn, 10);
  sleep(2000);

  var reclaimBtn = descContains("点击补领").findOne(500);
  var lunchVideoBtn = descContains("看指定视频领").findOne(500);

  if (reclaimBtn) {
    clickBounds(reclaimBtn, 10);
    console.log("点击了 '点击补领' 按钮");
  } else if (lunchVideoBtn) {
    clickBounds(lunchVideoBtn, 10);
    console.log("点击了 '看指定视频领午餐' 按钮");
  } else {
    console.log("当前吃饭打卡已完成");
    back();
    return;
  }
  // 进入广告
  let startTime = Date.now();
  while (true) {
    if (descContains("领取成功").findOne(500)) {
      back();
      sleep(2000);

      var aclainRewardBtn = descContains("领取奖励").findOne(500);
      if (aclainRewardBtn) {
        clickBounds(aclainRewardBtn, 10); // 点击此选项会继续看广告
        startTime = Date.now(); // 重置开始时间
        sleep(2000);
      }

      var collectButton = descContains("评价并收下金币").findOne(500);
      if (collectButton) {
        clickBounds(collectButton, 10);
        sleep(2000);
        back();
        console.log("已领取奖励，退出循环");
        break; // 退出循环
      }
    }

    if (
      descContains("礼物").findOnce() ||
      // id("rxr").findOnce ||
      descContains("连线").findOnce()
    ) {
      console.log("检测到直播间元素，返回退出");
      sleep(500, 2000);
      back();
      sleep(500, 2000);
      dialogByPopUp();
    }

    if (descContains("返回").findOnce()) {
      console.log("检测到广告详情页面，返回退出");
      sleep(500, 2000);
      back();
      sleep(500, 2000);
      dialogByPopUp();
    }

    let now = Date.now();
    if (now - startTime > 1000 * 30) {
      console.log("未找到领取奖励或收下金币按钮");
      back();
      return;
    }
    sleep(5000); //循环检测广告是否完成
  }
}

/**
 * 逛商城赚金币
 */
function mallEarnings() {
  console.log("开始执行：逛商城赚金币");
  var mallBtn = swipeToFind(descContains("浏览商品15秒得"));
  if (!mallBtn) {
    console.log("未找到逛商城赚金币按钮");
    return;
  }
  clickBounds(mallBtn, 10);
  sleep(2000);
}
/**
 * 看短剧赚金币
 */
function watchShortDramaForCoins(duration, enableLike, likeRate) {
  console.log("开始执行：看短剧赚金币");
  var shortMovieBtn = swipeToFind(
    TaskManager.tasks.watchShortDramaForCoins.enterName
  );
  if (!shortMovieBtn) {
    console.log("未找到看短剧赚金币按钮");
    return false;
  }
  clickBounds(shortMovieBtn, 10);
  sleep(2000);
  // 弹窗处理
  if (dialogByPopUp()) {
    clickBounds(shortMovieBtn, 10);
    sleep(2000);
  }
  douyinVideo(duration, enableLike, likeRate);
  sleep(2000);
  back();
  sleep(random(2000, 3000));
  dialogByPopUp(); // 弹窗处理
  return true;
}

/**
 * 开宝箱得金币
 */

function openTreasureBoxForCoins() {
  console.log("开始执行：开宝箱得金币");
  backToMoneyPage();
  sleep(2000);
  let OpenTreasureBtn = findpic(
    "/storage/emulated/0/开宝箱.png",
    device.width * 0.7,
    device.height * 0.8,
    device.width,
    device.height,
    0.7
  );

  click(OpenTreasureBtn.x, OpenTreasureBtn.y);
  console.log("找到开宝箱并点击");
  sleep(random(1000, 2000));

  let watchAdBtn = findWordsappoint(
    "看广告视频再赚",
    0,
    device.height * 0.5,
    device.width,
    device.height * 0.7,
    0.6
  );
  if (watchAdBtn) {
    sleep(random(1000, 2000));
    click(watchAdBtn.x + random(-10, 10), watchAdBtn.y + random(-10, 10));
    console.log("点击了 '看广告视频' 进入广告");
    let startTime = Date.now();
    while (Date.now() - startTime < 1000 * 40) {
      if (descContains("礼物").findOnce() || descContains("连线").findOnce()) {
        console.log("检测到直播间元素，返回退出");
        sleep(500, 2000);
        back();
      }
      if (descContains("领取成功").findOne(500)) {
        console.log("广告计时结束");
        back();
        sleep(1000);
        if (descContains("领取奖励").findOne(500)) {
          clickBounds(descContains("领取奖励").findOne(500), 10);
          console.log("继续观看广告");
          startTime = Date.now(); // 重置开始时间
          continue;
        }
        if (desc("返回").findOne()) {
          back();
        }
      }
      sleep(5000);
    }
    sleep(1000);
    dialogByPopUp(); // 弹窗处理
  }
  dialogByPopUp(); // 弹窗处理
  return true;
}

/**
 * 看视频，赚金币
 */
// watchVideo(1, false);
function watchVideo(duration, enableLike, likeRate) {
  console.log("开始执行：看视频，赚金币");
  var watchVideoBtn = swipeToFind(TaskManager.tasks.watchVideo.enterName);
  if (!watchVideoBtn) {
    console.log("未找到看视频，赚金币按钮");
    return;
  }
  clickBounds(watchVideoBtn, 10);
  sleep(2000);
  douyinVideo(duration, enableLike, likeRate);
}
/**
 * 看广告赚金币
 */
function watchAdsForCoins() {
  console.log("开始执行：看广告赚金币");
  var watchAdBtn = swipeToFind(TaskManager.tasks.watchAdsForCoins.enterName);
  clickBounds(watchAdBtn, 10);
  sleep(800, 2000);
  let startTime = Date.now();
  while (Date.now() - startTime < 1000 * 40) {
    if (descContains("礼物").findOnce() || descContains("连线").findOnce()) {
      console.log("检测到直播间元素，返回退出");
      sleep(500, 2000);
      back();
    }
    if (descContains("领取成功").findOne(500)) {
      console.log("广告计时结束");
      back();
      sleep(1000);
      if (descContains("领取奖励").findOne(500)) {
        clickBounds(descContains("领取奖励").findOne(500), 10);
        console.log("继续观看广告");
        startTime = Date.now(); // 重置开始时间
        continue;
      }
      if (desc("返回").findOne()) {
        back();
      }
    }
    sleep(5000);
  }
  sleep(1000);
  dialogByPopUp(); // 弹窗处理
}

/**
 * 上滑刷视频
 * @param {number} duration 运行时长（分钟），默认10分钟
 * @param {boolean} enableLike 是否开启点赞功能，默认关闭
 * @param {number} likeRate 点赞率，默认20%
 */
function douyinVideo(duration, enableLike, likeRate) {
  duration = duration * 1000 * 60 || 10 * 60 * 1000; // 默认运行10分钟
  enableLike = enableLike || false; // 默认关闭点赞功能
  const startTime = Date.now();

  while (true) {
    // 检查是否超过运行时长
    if (Date.now() - startTime >= duration) {
      console.log("达到预设运行时长，退出脚本");
      break;
    }
    // 检测弹窗
    if (textContains("添加到主屏幕").findOne(500)) {
      back();
    }

    sleep(random(1000, 2000)); // 模拟滑动间的停顿
    swipe(random(200, 400), random(800, 1200), "up");
    randomLike(enableLike, likeRate);
    sleep(random(8000, 14000)); // 看视频时长
  }
}

/**
 * 封装滑动方法
 * @param {number} duration 滑动时间（毫秒）
 * @param {number} distance 滑动距离（像素）
 * @param {string} direction 滑动方向（"up", "down", "left", "right"）
 * @description
 * 该函数根据传入的方向参数，随机生成起点和终点坐标，并执行滑动操作。
 * 可用于实现上、下、左、右四个方向的滑动。
 * 注意：distance 和 duration 的值可以根据实际需求进行调整。
 */

function swipe(duration, distance, direction) {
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
function randomSwipe(x1, y1, x2, y2, duration) {
  const offsetX1 = random(-50, 50);
  const offsetY1 = random(-50, 50);
  const offsetX2 = random(-50, 50);
  const offsetY2 = random(-50, 50);

  const path = [
    [x1 + offsetX1, y1 + offsetY1],
    [
      x1 + (x2 - x1) * 0.3 + random(-50, 50),
      y1 + (y2 - y1) * 0.3 + random(-50, 50),
    ],
    [
      x1 + (x2 - x1) * 0.6 + random(-50, 50),
      y1 + (y2 - y1) * 0.6 + random(-50, 50),
    ],
    [x2 + offsetX2, y2 + offsetY2],
  ];

  gesture(duration, path); // 执行滑动
}

// 定义返回目标 App 的函数
function backToApp(packageName) {
  var currentApp = currentPackage();
  var targetApp = "com.ss.android.ugc.aweme.lite";
  if (currentApp != targetApp) {
    sleep(500);
    // 方式 1：直接启动目标 App
    console.log("当前App:" + currentApp);
    console.log("启动目标App:" + targetApp);
    app.launchPackage(targetApp);
    sleep(2000);
  }
  if (currentPackage() == packageName) {
    return;
  }
}

/**
 * 滑动查找控件
 * @param {Function} selector 控件选择器函数
 * @param {number} maxAttempts 最大尝试次数
 * @param {string} direction 滑动方向，默认"up"
 * @returns {UiObject|null} 找到的控件或null
 */

/**
 * 滑动查找元素
 * @returns {UiObject|null} 找到的控件或null
 */
function swipeToFind(obj) {
  let maxAttempts = 3;
  let attempts = 0;
  var target = obj.findOnce();
  if (target) {
    console.log("直接找到目标控件");
    return target;
  }

  if (!checkInMoneyMisson()) {
    console.log("当前不在赚钱任务页面,尝试进入任务页面");
    backToMoneyPage();
  }
  let downScroll = className("androidx.recyclerview.widget.RecyclerView")
    .scrollable(true)
    .depth(18)
    .findOne(500);
  if (!downScroll) {
    console.log("未找到可滑动的控件");
    return null;
  }
  // var top = className("android.view.View").clickable(true).depth(17).findOnce();
  // if (top) {
  //   clickBounds(top, 10);
  //   console.log("已在顶部");
  // }
  while (attempts < maxAttempts) {
    target = obj.findOne(500);
    if (target) {
      console.log("找到目标控件");
      return target;
    }

    // 执行滑动
    downScroll.scrollForward();
    sleep(random(1000, 2000));
    attempts++;
  }
  console.log("达到最大尝试次数，停止查找");
  const top = className("android.view.View")
    .clickable(true)
    .depth(17)
    .findOnce();
  console.log("回到顶部");
  clickBounds(top, 10);
  return false;
}

/**
 * 处理弹窗的配置数组
 */
const POPUP_CONFIG = [
  {
    type: "desc",
    text: "领取奖励",
    message: "已领取",
  },
  {
    type: "desc",
    text: "评价并收下金币",
    message: "已评价",
  },
  {
    type: "desc",
    text: "开心收下",
    message: "已收下",
  },
  {
    type: "desc",
    text: "坚持退出",
    message: "已退出",
  },
  {
    type: "text",
    text: "收到新人现金红包",
    message: "已收下红包",
  },
  {
    type: "desc",
    text: "继续赚钱",
    message: "已领取",
  },
  {
    type: "desc",
    text: "立即预约",
    message: "已预约",
  },
];

/**
 * 处理弹窗点击
 * @returns {boolean} 是否处理了弹窗
 */
function dialogByPopUp() {
  return POPUP_CONFIG.some((config) => {
    const button =
      config.type === "desc"
        ? descContains(config.text).findOnce()
        : textContains(config.text).findOnce();

    if (button) {
      sleep(1000);
      clickBounds(button, 10);
      console.log(config.message);
      return true;
    }
    return false;
  });
}
// 返回赚钱页面的函数
function backToMoneyPage() {
  while (true) {
    backToApp("com.ss.android.ugc.aweme.lite");
    let moneyBtn1 = id("com.ss.android.ugc.aweme.lite:id/f7+")
      .visibleToUser(true)
      .findOne(500);
    let moneyBtn2 = id("com.ss.android.ugc.aweme.lite:id/f8m")
      .visibleToUser(true)
      .findOne(500);
    if (moneyBtn1) {
      sleep(1000);
      clickBounds(moneyBtn1, 10);
      break;
    }
    if (moneyBtn2) {
      sleep(1000);
      clickBounds(moneyBtn2, 10);
      break;
    }
    back();
    sleep(1500);
  }
  return true;
}
// checkInMoneyMisson();
// 检查是否在赚钱页面的函数
function checkInMoneyMisson() {
  const top = className("android.view.View")
    .clickable(true)
    .depth(17)
    .findOnce();
  // var withdrawMoney = className("androidx.recyclerview.widget.RecyclerView")
  //   .scrollable(true)
  //   .depth(18)
  //   .findOne()
  //   .children()
  //   .findOne(className("android.view.View").clickable(true).depth(23));
  const moneyBtn1 = id("com.ss.android.ugc.aweme.lite:id/f8m")
    .visibleToUser(true)
    .findOnce();
  const moneyBtn2 = id("com.ss.android.ugc.aweme.lite:id/f7+")
    .visibleToUser(true)
    .findOnce();
  if ((top && !moneyBtn1) || (top && !moneyBtn2)) {
    clickBounds(top, 10); // 点击回到顶部
    console.log("已在顶部");
    return true;
  }
  // else if (withdrawMoney) {
  //   console.log("出现赚钱任务页面特征");
  //   return true;
  // }
  return false;
}
const TaskManager = {
  tasks: {
    watchAdsForCoins: {
      func: watchAdsForCoins,
      enable: true,
      enterName: descContains("完成一次广告任务"),
      description: "看广告赚金币",
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 10 * 60 * 1000, // 10分钟冷却时间
    },
    openTreasureBoxForCoins: {
      func: openTreasureBoxForCoins,
      enable: true,
      enterName: descContains("开宝箱得金币"),
      description: "开宝箱得金币",
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 10 * 60 * 1000, // 10分钟冷却时间
    },

    signGetCash: {
      func: signGetCash,
      enable: false,
      enterName: descContains("现金自动提现，立即到账"),
      description: "签到领现金",
      lastExecuteTime: 0,
      type: "oneTime",
      cooldownTime: 24 * 60 * 60 * 1000, // 24小时冷却时间
    },
    reservation: {
      enable: true,
      enterName: descMatches(/.*?一键领.*?/),
      description: "预约领金币",
      func: reservation,
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 24 * 60 * 60 * 1000, // 24小时冷却时间
    },
    dailyCoins: {
      func: dailyCoins,
      enable: true,
      enterName: descContains("明日签到"),
      description: "天天领金币",
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 20 * 60 * 1000, // 20分钟冷却时间
    },
    streetEarnings: {
      func: streetEarnings,
      enable: true,
      enterName: descMatches(/.*?每日可完成.*?(\d+)\/(\d+)次/),
      description: "逛街赚钱",
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 20 * 60 * 1000, // 20分钟冷却时间
    },
    eatCheckIn: {
      func: eatCheckIn,
      enable: true,
      enterName: descContains("打卡领吃饭补贴"),
      description: "吃饭打卡赚金币",
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 6 * 60 * 60 * 1000, // 6小时冷却时间
    },

    watchShortDramaForCoins: {
      func: watchShortDramaForCoins,
      enable: true,
      enterName: descContains("剧集专属奖励"),
      description: "看短剧赚金币",
      lastExecuteTime: 0,
      type: "repeat",
      priority: 0,
    },
    watchSpecificVideoForCoins: {
      func: watchSpecificVideoForCoins,
      enable: true,
      enterName: descContains("体验双重奖励机制"),
      description: "看指定视频得金币",
      lastExecuteTime: 0,
      type: "cooldown",
      cooldownTime: 10 * 60 * 1000, // 10分钟冷却时间
    },
    watchVideo: {
      func: watchVideo,
      enable: true,
      enterName: descContains("看完本时段"),
      description: "看视频赚金币",
      lastExecuteTime: 0,
      type: "repeat",
      priority: 0,
    },
  },
  getSortedTasks: function () {
    let now = Date.now();
    const awailablsTasks = Object.entries(this.tasks).filter(([, task]) => {
      if (
        (task.type === "cooldown" &&
          now - task.lastExecuteTime < task.cooldownTime) ||
        task.enable == false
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
        }

        sleep(random(2000, 3000));
      } catch (error) {
        console.error("任务循环出错:", error);
        sleep(5000);
      }
    }
  },
};
// 使用示例：
if (!requestCapturePermission()) {
  exit();
} else {
  // 继续执行其他操作
  threads.shutDownAll();
  TaskManager.startTaskLoop();
}
