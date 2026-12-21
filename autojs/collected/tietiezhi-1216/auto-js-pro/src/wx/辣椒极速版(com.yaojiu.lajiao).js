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
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var tools = require("../modules/tools_v_hidvision");
var ocr = tools.ocr;
var utils = tools.utils;
var scan = tools.scan;
var hid = new tools.Hid();
var yolo = new tools.Yolo([
  /* 小米大退必须携带模型 */
  { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
  /* 华为大退垃圾桶 */
  {
    model: "trash",
    useGPU: true,
    config: { prob: 0.3, nms: 0.45, size: 680 },
    className: ["trash"],
  },
]);

/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 180; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "辣椒极速版"; // 脚本名称
const APP_LABEL = "辣椒极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.yaojiu.lajiao"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
  const finished = storage.get("finished", []);
  finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
  storage.put("finished", finished);
};
// function main() {
//   const StartTime = Date.now();
//   const END_TIME = 10 * 60 * 1000; // 转换为毫秒
//   utils.log("开始刷视频");

//   // 添加评论内容数组
//   const comments = [
//     "太棒了",
//     "很不错",
//     "支持一下",
//     "继续加油",
//     "厉害了",
//     "有意思",
//     "不错不错",
//     "学到了",
//     "点赞",
//     "好喜欢"
//   ];

//   while (Date.now() - StartTime < END_TIME) {
//     sleep(random(10000, 20000));

//     // 随机点赞（30%概率）
//     if (random(0, 100) < 30) {
//       HID.mouseClick(device.width * 0.9, device.height * 0.6);
//       utils.log("随机点赞");
//       sleep(random(1000, 2000));
//     }

//     // 随机评论（10%概率）
//     if (random(0, 100) < 10) {
//       // 点击评论按钮
//       utils.log("随机评论");
//       HID.mouseClick(device.width * 0.9, device.height * 0.65);
//       sleep(random(2000, 3000));

//       // 点击评论输入框
//       HID.mouseClick(device.width * 0.4, device.height * 0.95);
//       sleep(random(1000, 2000));

//       // 随机选择一条评论
//       let comment = comments[Math.floor(Math.random() * comments.length)];
//       // 输入评论
//       HID.keyWrite(comment);
//       sleep(random(1000, 2000));

//       // 点击发送
//       autoClickButton("发送");
//       utils.log("随机评论：" + comment);
//       sleep(random(2000, 3000));

//       // 点击返回按钮
//       HID.keyBack();
//       sleep(random(1000, 2000));
//     }

//     // 滑动到下一个视频
//     HID.mouseSwipe(device.width / 2, device.height * 0.8, device.width / 2, device.height * 0.3, 300);
//   }
//   autoClickButton("去赚钱");
// }
/* ********************************************************************************************** */
function findWZ(word, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  var ocrResult = tools.ocr.findKeywordContains(word, {
    region: [XTOP, YTOP, XBOTTOM, YBOTTOM],
  });
  if (ocrResult.length > 0) {
    var [x, y] = ocrResult[0].center;
    return { x, y, text: ocrResult[0].text };
  } else {
    return null;
  }
}
// ============================================启动========================================
function openApp() {
  launchPackage("com.yaojiu.lajiao");
  console.log("打开" + APP_LABEL);
  sleep(random(15000, 16000));
  autoClickButton("关闭应用");
}
// ============================================刷视频========================================
function watchVideo() {
  // 检查是否已经执行过视频任务
  const videoTaskDone = storage.get("videoTaskDone", false);
  if (videoTaskDone) {
    console.log("今日视频任务已完成，跳过执行");
    return true;
  }
  console.log(`开始刷视频`);
  let totalRounds = 0; // 总轮数计数
  const maxRounds = 5; // 最大轮数

  while (totalRounds < maxRounds) {
    if (!autoClickButton("首页")) {
      console.log("未找到首页按钮，清空后台...");
      utils.clearAppBackground(hid, yolo, 1500);
      return false; // 返回false表示需要重新开始
    }
    console.log(`开始第 ${totalRounds + 1} 轮查找`);
    let maxAttempts = 20; // 每轮最大尝试次数
    let attempts = 0;
    let found = false;

    while (attempts < maxAttempts && !found) {
      // 检查是否有"看视频奖励"按钮
      if (autoClickButton("看视频奖励")) {
        if (findButton("拒绝")) {
          autoClickButton("同意去开启");
          sleep(random(1000, 2000));
          registerButton("允许");
          sleep(random(1000, 2000));
          registerButton("仅使用期间允许");
          sleep(random(1000, 2000));
          registerButton("允许");
        }
        found = true;
        if (!watchAd()) {
          return false; // 广告观看失败，重新开始
        }
        break;
      }
      // 如果没找到，执行上滑操作
      hid.mouseSwipe(
        device.width / 2,
        device.height * 0.7,
        device.width / 2,
        device.height * 0.2,
        300
      );
      sleep(3000); // 等待滑动动画完成
      attempts++;
      console.log(`第 ${attempts} 次尝试寻找看视频奖励按钮`);
    }
    if (!found) {
      let a = yolo.hidClickFirst(
        hid,
        "2",
        ["跳过", "X"],
        [0, 0, device.width, device.height]
      );
      if (!a) {
        utils.clearAppBackground(hid, yolo, 1500);
        return false; // 返回false表示需要重新开始
      }
      console.log(`第 ${totalRounds + 1} 轮未找到看视频奖励按钮`);
    } else {
      console.log(`第 ${totalRounds + 1} 轮成功观看广告`);
    }
    totalRounds++;
    if (totalRounds < maxRounds) {
      sleep(2000); // 每轮之间稍作等待
    }
  }
  console.log(`已完成 ${totalRounds} 轮视频奖励查找`);
  sleep(random(1000, 2000));
  yolo.hidClickFirst(hid, "2", ["X"], [0, 0, device.width, device.height]);
  // 标记视频任务已完成
  storage.put("videoTaskDone", true);
  return true;
}
// ===========================================签到=========================================
function signIn() {
  daohangButton("首页");
  sleep(random(2000, 3000));
  if (!lingquButton("首页")) {
    console.log("未找到任务按钮，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回false表示需要重新开始
  }
  sleep(random(1000, 2000));
  if (autoClickButton("看视频再送")) {
    //进入广告
    if (!watchAd()) {
      return false; // 返回false表示需要重新开始
    }
    lingquButton("首页");
  }
  return true;
}
// ==========================================开宝箱==========================================
function openBox() {
  sleep(random(1000, 2000));
  if (!findButton("去瓜分金币")) {
    console.log("不在任务区，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回false表示需要重新开始
  }
  while (true) {
    sleep(random(1000, 2000));
    if (boxButton("开宝箱")) {
      sleep(random(1000, 2000));
      if (autoClickButton("最高可领取")) {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
        lingquButton("首页");
      } else {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
        lingquButton("首页");
      }
    } else {
      break; // 如果未找到按钮，则退出循环
    }
  }
  return true;
}
// ===========================================看小视频=========================================
function receiveTaskReward() {
  sleep(random(1000, 2000));
  if (!findButton("日常福利")) {
    console.log("不在任务区，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回false表示需要重新开始
  }
  utils.hidSwipeUp(hid);
  while (true) {
    sleep(random(1000, 2000));
    if (autoClickButton("开宝箱")) {
      sleep(random(1000, 2000));
      if (autoClickButton("最高可领取")) {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
        lingquButton("首页");
      } else {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
        lingquButton("首页");
      }
    }
    sleep(random(1000, 2000));
    if (autoClickButton("去赚钱")) {
      if (!watchAd()) {
        return false; // 返回false表示需要重新开始
      }
      lingquButton("首页");
    } else {
      break; // 如果未找到按钮，则退出循环
    }
  }
  return true;
}
// ===========================================勋章=========================================
function receiveMedal() {
  sleep(random(1000, 2000));
  if (!findButton("日常福利")) {
    console.log("不在任务区，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回false表示需要重新开始
  }
  if (autoClickButton("去领取")) {
    while (true) {
      sleep(random(1000, 2000));
      if (autoClickButton("待领取")) {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
      } else {
        hid.keyBack();
        break;
      }
    }
  }
  return true;
}
// ===========================================收金币=========================================
function receiveGoldBeans() {
  sleep(random(1000, 2000));
  if (!findButton("去瓜分金币")) {
    console.log("不在任务区，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回false表示需要重新开始
  }
  while (true) {
    sleep(random(1000, 2000));
    if (autoClickButton("开宝箱")) {
      sleep(random(1000, 2000));
      if (autoClickButton("最高可领取")) {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
        lingquButton("首页");
      }
    }
    sleep(random(1000, 2000));
    if (autoClickButton("去瓜分金币")) {
      sleep(random(2000, 3000));
      if (!findButton("去瓜分金币")) {
        if (!watchAd()) {
          return false; // 返回false表示需要重新开始
        }
        lingquButton("首页");
      }
    }
    sleep(random(1000, 2000));
    let isClicked = ocr.hidClickKeyword(hid, "收金币", 0, true);
    if (isClicked) {
      console.log("已点击收金币按钮");
      if (!watchAd()) {
        return false; // 返回false表示需要重新开始
      }
      lingquButton("首页");
    } else {
      console.log("未找到按钮收金币");
      break; // 如果未找到按钮，则退出循环
    }
  }
  return true;
}
// ========================================提现============================================
function TX(buttonText) {
  ocr.hidClickKeyword(hid, buttonText, 0, true);
  sleep(random(1000, 2000));
  if (autoClickButton("立即提现")) {
    sleep(random(1000, 2000));
    yolo.hidClickFirst(hid, "2", ["X"], [0, 0, device.width, device.height]);
    sleep(random(1000, 2000));
  }
}
function withdraw() {
  hid.keyBack();
  sleep(random(1000, 2000));
  if (!lingquButton("首页")) {
    console.log("未找到任务按钮，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回false表示需要重新开始
  }
  sleep(random(2000, 3000));
  if (autoClickButton("我的金币")) {
    sleep(random(8000, 9000));
    autoClickButton("跳过");
    yolo.hidClickFirst(
      hid,
      "2",
      ["关闭", "跳过", "X"],
      [0, 0, device.width, device.height]
    );
    sleep(random(2000, 3000));
    yolo.hidClickFirst(
      hid,
      "2",
      ["关闭", "跳过", "X"],
      [0, 0, device.width, device.height]
    );
    sleep(random(2000, 3000));
    // 获取总金额
    let s = findWZ(
      "约",
      0,
      device.height * 0.1,
      device.width / 2,
      device.height * 0.4
    );
    let totalAmount = 0;
    if (s && s.text.match(/\d+\.?\d*/g)) {
      totalAmount = parseFloat(s.text.match(/\d+\.?\d*/g)[0]);
      console.log("找到总金额：" + totalAmount.toFixed(2) + "元");
    } else {
      console.log("未找到有效金额，退出提现");
    }
    // 定义提现金额列表，从大到小排序
    const withdrawList = [
      { amount: "10元", value: 10.0, min: 10.0 },
      { amount: "5元", value: 5.0, min: 5.0 },
      { amount: "1.0元", value: 1.0, min: 1.0 },
      { amount: "0.5元", value: 0.5, min: 0.5 },
      { amount: "0.3元", value: 0.3, min: 0.3 },
    ];

    // 从大到小遍历提现金额
    for (let i = 0; i < withdrawList.length && totalAmount > 0; i++) {
      let item = withdrawList[i];
      if (totalAmount >= item.min) {
        console.log(
          `当前余额${totalAmount.toFixed(2)}元，尝试提现${item.amount}`
        );
        TX(item.amount);
        totalAmount -= item.value;
        sleep(random(3000, 4000));
      }
    }
    console.log("提现完成，剩余金额：" + totalAmount.toFixed(2) + "元");
  }
  return true;
}
// ========================================广告函数============================================
function watchAd() {
  sleep(random(6000, 7000)); // 等待广告加载
  let waitTime = random(29, 30);

  function getAdWaitTime() {
    const results = ocr.base({
      region: [0, 0, device.width, device.height * 0.2],
    });
    const match = results
      .map((res) => res.text.match(/\d+/))
      .find((m) => m && m[0] >= 0 && m[0] <= 35);
    return match ? parseInt(match[0]) : 30;
  }
  waitTime = getAdWaitTime();
  console.log("⏳ 倒计时:", waitTime, "秒");
  // 2. 如果找到倒计时，等待广告结束
  if (waitTime) {
    let startTime = Date.now();
    while (Date.now() - startTime < waitTime * 1000 + 20 * 1000) {
      // 尝试点击可能的干扰按钮
      let arr = [
        "放弃福利",
        "残忍离开",
        "立即体验",
        "继续观看",
        "我要直接拿奖励",
        "点击一下领奖励",
      ];
      detectKeywords(arr, true);
      if (findsButton("再逛")) {
        waitTime += 5;
        hid.mouseSwipe(
          device.width / 2,
          device.height * 0.7,
          device.width / 2,
          device.height * 0.4,
          300
        );
      } else if (findButton("我要直接拿奖励")) {
        hid.keyHome();
      } else if (findsButton("免")) {
        hid.mouseClick(device.width / 2, device.height * 0.8);
        sleep(random(1000, 2000));
        break;
      }
      yolo.hidClickFirst(
        hid,
        "2",
        ["跳过", "X"],
        [0, device.height * 0.2, device.width, device.height]
      );
      let nowTime = waitTime + 20 - Math.round((Date.now() - startTime) / 1000);
      console.log("⏳ 剩余:", nowTime, "秒");
    }
  }
  launchPackage("com.yaojiu.lajiao");
  sleep(random(1000, 2000));
  let arr = ["短剧", "答题", "猜歌"];
  let clicked = detectKeywords(arr, false);
  if (clicked) {
    console.log("按钮点击成功，等待30秒后重启APP...");
    autoClickButton("安装") || autoClickButton("下载") || daohangButton("安装");
    launchPackage("com.yaojiu.lajiao");
    sleep(random(25000, 30000));
    if (findButton("安装来源")) {
      Install();
    }
    sleep(random(2000, 3000));
  }
  launchPackage("com.yaojiu.lajiao");
  yolo.hidClickFirst(
    hid,
    "2",
    ["跳过", "X"],
    [0, device.height * 0.3, device.width, device.height * 0.7]
  );
  let found = false; // 标记是否找到按钮
  for (let i = 0; i < 3; i++) {
    launchPackage("com.yaojiu.lajiao");
    sleep(random(1000, 2000));
    // 检测顶部20%区域
    let a = yolo.hidClickFirst(
      hid,
      "2",
      ["关闭", "跳过", "X", "<"],
      [0, 0, device.width, device.height * 0.2]
    );
    sleep(random(1000, 2000));
    let arr = ["关闭广告", "残忍离开", "立即退出", "坚持退出"];
    detectKeywords(arr, true);
    yolo.hidClickFirst(
      hid,
      "2",
      ["跳过"],
      [0, 0, device.width, device.height * 0.2]
    );
    console.log(`第 ${i + 1} 次检测结果:`, a);
    if (a) {
      found = true; // 找到按钮
      break; // 跳出循环
    }
    sleep(random(1000, 2000));
  }
  // 如果3次都没找到，清空后台
  if (!found) {
    hid.keyBack();
    console.log("未找到关闭按钮，清空后台...");
    utils.clearAppBackground(hid, yolo, 1500);
    return false; // 返回失败状态
  }
  console.log("广告结束");
  return true; // 返回成功状态
}
// ========================================点击函数============================================
function autoClickButton(buttonText) {
  //全屏
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    hid.mouseClick(btn.x, btn.y, 300);
    console.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function clickButton(buttonText) {
  //下50%
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    device.height / 2,
    device.width,
    device.height
  );
  if (btn) {
    hid.mouseClick(btn.x, btn.y, 300);
    console.log("已点击按钮: " + buttonText);
    // console.log("以点击位置：" + btn.x + "," + btn.y);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function daohangButton(buttonText) {
  //下20%
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    device.height * 0.8,
    device.width,
    device.height
  );
  if (btn) {
    hid.mouseClick(btn.x, btn.y, 300);
    console.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function lingquButton(buttonText) {
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    hid.mouseClick(btn.x, btn.y - 1200, 300);
    console.log("已点击任务中心");
    return true; // 添加返回值
  }
  console.log("未找到任务中心");
  return false; // 添加返回值
}
function boxButton(buttonText) {
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    hid.mouseClick(btn.x, btn.y - 110, 300);
    console.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function registerButton(buttonText) {
  const btn = scan.findWordsappoint(
    buttonText,
    device.width / 2,
    device.height / 2,
    device.width,
    device.height
  );
  if (btn) {
    hid.mouseClick(btn.x, btn.y, 300);
    console.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function findButton(buttonText) {
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    console.log("已找到按钮: " + buttonText);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function findsButton(buttonText) {
  const btn = scan.findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height * 0.2
  );
  if (btn) {
    console.log("已找到按钮: " + buttonText);
    return true; // 添加返回值
  }
  console.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function detectKeywords(words, isEquals, region) {
  region = [0, 0, device.width, device.height];
  isEquals = isEquals || false;

  const ocrResult = scan.getAllOcrWords(region);
  for (let word of words) {
    let ocrItem = isEquals
      ? ocrResult.find((res) => res.text === word)
      : ocrResult.find((res) => res.text.includes(word));

    if (ocrItem) {
      console.log(word);
      hid.mouseClick(ocrItem.bounds.centerX(), ocrItem.bounds.centerY());
      return true;
    }
  }
  return false;
}
// ========================================应用安装============================================
const Install = () => {
  daohangButton("允许");
  ["已了解", "仍然安装", "继续安装"].forEach((confirmBtn) => {
    clickButton(confirmBtn);
  });
  sleep(2000);
  hid.keyWrite(installPassword, 500);
  console.log("已输入密码");
  sleep(1500); // 等待密码输入完成
  hid.mouseClick(device.width - 100, device.height - 100);

  // 3. 智能等待"完成"按钮出现（新增核心逻辑）
  const MAX_WAIT_TIME = 30000; // 最大等待60秒
  const startTime = Date.now();
  let isCompleted = false;
  while (!isCompleted && Date.now() - startTime < MAX_WAIT_TIME) {
    if (autoClickButton("完成")) {
      isCompleted = true;
    } else {
      sleep(1000); // 每次检查间隔1秒
      console.log("等待安装完成");
    }
  }
};
// ========================================登录============================================
function register() {
  const MAX_LOGIN_ATTEMPTS = 2; // 最大登录尝试次数
  let loginAttempts = 0;

  while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
    loginAttempts++;
    console.log(`第 ${loginAttempts} 次尝试登录`);
    launchPackage("com.yaojiu.lajiao");
    sleep(2000); // 等待应用启动
    ["允许", "同意"].forEach((btn) => {
      registerButton(btn);
      sleep(5000); // 每个按钮间隔1.5秒
    });
    sleep(random(10000, 11000));
    daohangButton("我的");
    sleep(random(2000, 3000));
    const btn = scan.findWordsappoint(
      "已阅读",
      0,
      0,
      device.width,
      device.height
    );
    if (btn) {
      hid.mouseClick(btn.x - 290, btn.y, 300);
      console.log("已点击按钮: 阅读协议");
    }
    ["微信登录", "允许"].forEach((btn) => {
      autoClickButton(btn);
      sleep(5000); // 每个按钮间隔1.5秒
    });
    sleep(random(2000, 3000));
    if (findButton("我的") && !findButton("微信登录")) {
      console.log("登录成功！");
      return true; // 登录成功返回true，继续执行后续脚本
    } else {
      console.log("登录失败！");
      autoClickButton("关闭应用");
      utils.clearAppBackground(hid, yolo, 1500);
    }
  }
  // 所有尝试都失败后才结束脚本
  console.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
  finish(); // 调用结束函数
  exit();
}
// ========================================主函数============================================
function main() {
  const now = new Date();
  const lastResetDate = storage.get("lastResetDate", "");
  const today = `${now.getFullYear()}-${now.getMonth() + 1}-${now.getDate()}`;

  if (lastResetDate !== today) {
    // 如果是新的一天，重置所有任务状态
    storage.put("videoTaskDone", false);
    storage.put("lastResetDate", today);
    console.log("新的一天，重置任务状态");
  }
  let retryCount = 0;
  const maxRetries = 2;
  const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）
  const startTime = Date.now();
  let isFirstRun = true; // 标记是否是第一次运行

  while (retryCount < maxRetries) {
    try {
      if (Date.now() - startTime >= MAX_RUNNING_TIME) {
        console.log(`${duration}分钟到，强制结束每日红包脚本`);
        utils.clearAppBackground(hid, yolo, 1500);
        openApp();
        withdraw();
        finish();
        break;
      }
      if (!isFirstRun) {
        openApp();
      }
      // 只有第一次运行时执行登录
      if (isFirstRun) {
        register();
        isFirstRun = false; // 第一次执行完后标记为 false
      }
      if (!watchVideo()) continue;
      if (Date.now() - startTime >= MAX_RUNNING_TIME) {
        console.log(`${duration}分钟到，强制结束每日红包脚本`);
        utils.clearAppBackground(hid, yolo, 1500);
        openApp();
        withdraw();
        finish();
        break;
      }
      if (!signIn()) continue;
      if (Date.now() - startTime >= MAX_RUNNING_TIME) {
        console.log(`${duration}分钟到，强制结束每日红包脚本`);
        utils.clearAppBackground(hid, yolo, 1500);
        openApp();
        withdraw();
        finish();
        break;
      }
      if (!openBox()) continue;
      if (Date.now() - startTime >= MAX_RUNNING_TIME) {
        console.log(`${duration}分钟到，强制结束每日红包脚本`);
        utils.clearAppBackground(hid, yolo, 1500);
        openApp();
        withdraw();
        finish();
        break;
      }
      if (!receiveGoldBeans()) continue;
      if (Date.now() - startTime >= MAX_RUNNING_TIME) {
        console.log(`${duration}分钟到，强制结束每日红包脚本`);
        utils.clearAppBackground(hid, yolo, 1500);
        openApp();
        withdraw();
        finish();
        break;
      }
      if (!receiveTaskReward()) continue;
      if (Date.now() - startTime >= MAX_RUNNING_TIME) {
        console.log(`${duration}分钟到，强制结束每日红包脚本`);
        utils.clearAppBackground(hid, yolo, 1500);
        openApp();
        withdraw();
        finish();
        break;
      }
      if (!receiveMedal()) continue;
      if (!withdraw()) continue;

      retryCount++;
      console.log(`已完成第 ${retryCount} 次循环`);
    } catch (e) {
      console.log("发生异常:", e);
      utils.clearAppBackground(hid, yolo, 1500);
      finish(); // 异常结束
      exit();
    }
  }
  finish(); // 正常结束
  // let a = scan.getAllOcrWords();
  // console.log(a);
}
main();
