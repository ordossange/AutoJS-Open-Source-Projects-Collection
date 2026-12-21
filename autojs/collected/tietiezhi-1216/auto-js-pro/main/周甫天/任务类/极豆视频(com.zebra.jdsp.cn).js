/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时P长（单位：分钟）",
    "default": 60
  },
  {
    "label": "任务",
    "type": "checkbox",
    "key": "tasks",
    "default": [
      "看广告赚金币",
      "看广告领金币"
    ],
    "options": [
      { "value": "完成20次猜歌", "label": "完成20次猜歌" },
      { "value": "看广告赚金币", "label": "看广告赚金币" },
      { "value": "看广告领金币", "label": "看广告领金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "极豆视频"; // 脚本名称
const APP_LABEL = "极豆视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.zebra.jdsp.cn"; // 执行的app包名"com.zebra.jdsp.1cn"
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

//===========================================配置========================================

const TASKS = [
  {
    name: "完成20次猜歌",
    btn_word: "去猜歌",
    enabled: true,
    completedCount: 0,
    maxCount: 20,
    cooldown: 1000 * 60 * 2, // 每2分钟一次
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btn_word: "去领取",
    enabled: true,
    completedCount: 0,
    maxCount: 5,
    cooldown: 1000 * 60 * 2, // 每2分钟一次
    lastExecutedTime: 0,
  },
  {
    name: "看广告领金币",
    btn_word: "看广告领金币",
    enabled: true,
    completedCount: 0,
    maxCount: 5,
    cooldown: 1000 * 60 * 2, // 每2分钟一次
    lastExecutedTime: 0,
  },
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  MONEY_PAGE_WORD: [
    "我的",
    "视频",
    "猜歌",
    "赚钱",
    "去翻倍",
    "去首页",
    "去提现",
    "去猜歌",
    "去领取",
    "我的金币",
    "邀请好友提现翻倍",
    "看广告领金币",
    "完成一次提现",
    "完成20次猜歌",
    "领取每日餐补",
    "看广告赚金币",
    "今日开5次宝箱"
  ],
  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "微信登录", isEquals: false },
    { word: "确定", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "打开", isEquals: true },
  ],
}
let first_run = true;
//===========================================任务========================================
function withdraw_deposit() {
  if (!ensure_in_money_page()) {
    lilboo.stop(`提现失败`);
  };
  lilboo.log("开始执行提现流程...");

  // 获取金币数量
  let result = lilboo.ppocr();
  const match = result.map(res => res.text).join("").match(/我的金币.*?([\d.]+).*?元/);
  const money = match ? parseFloat(match[1]) : 0;
  if (money < 0.3) return lilboo.log(`金币不足，当前：${money}元`), false;
  lilboo.log(`我的金币数量：${money}元`);

  // 点击“去提现”
  const goWithdrawBtn = result.find(res => res.text.includes("去提现"));
  if (!goWithdrawBtn) return lilboo.log("未找到去提现按钮"), false;
  lilboo.click(goWithdrawBtn.center[0], goWithdrawBtn.center[1]);
  sleep(1000);

  // 匹配可提现金额
  const amount = ["100", "20", "5", "1", "0.5", "0.3"].find(m => money >= +m);
  if (!amount) return lilboo.log("未匹配到可提现金额"), false;

  result = lilboo.ppocr();
  const amountBtn = result.find(res => res.text === `${amount}元`);
  if (!amountBtn) return lilboo.log(`未找到${amount}元按钮`), false;

  // 点击提现按钮
  lilboo.click(device.width * 0.5, device.height * 0.8);
  sleep(1000);
  lilboo.click(amountBtn.center[0], amountBtn.center[1]);
  sleep(1000);

  // 点击“提现到微信”
  const wechatBtn = result.find(res => res.text.includes("提现到微信"));
  if (!wechatBtn) return lilboo.log("未找到提现到微信按钮"), false;
  lilboo.click(wechatBtn.center[0], wechatBtn.center[1]);
  sleep(1000);

  lilboo.log(`成功提现金额：${amount}元`);
  utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
  utils.submitEarnings(amount)
  return true;
}
// 登录
function login() {
  lilboo.log("开始执行登录流程...");
  const startTime = Date.now();
  const duration = 3 * 60 * 1000; // 登录超时时间
  while (Date.now() - startTime < duration) {
    let ocrResult = lilboo.getOcr();

    let len = CONFIG.MONEY_PAGE_WORD.filter(word => ocrResult.some(res => res.text.includes(word))).length;
    if (len >= 4) {
      first_run = false;
      lilboo.log(`已登录`);
      return;
    }
    let is_clicked = false;
    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrResult);
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      is_clicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(pos.x, pos.y);
    }
    if (is_clicked) continue;
    lilboo.handlePopups(ocrResult);
    launchPackage(APP_PACKAGE_NAME);
  }
  lilboo.stop(`登录超时，退出脚本`);
}
//===========================================方法函数========================================

function ensure_in_money_page() {
  const retry_count = 8;
  for (let count = 0; count < retry_count; count++) {
    let result = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;

    lilboo.log(`检测到${len}个赚钱页面相关按钮`);

    if (len > 8 && result.some(r => r.text.includes("我的金币"))) return result;

    lilboo.handlePopups(result);

    if (len >= 4) {
      lilboo.ocrClick("赚钱", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
      continue;
    }

    lilboo.back();
    launchPackage(APP_PACKAGE_NAME);
  }
  utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
  lilboo.clearAll(`未成功进入赚钱页面,重新进入${APP_LABEL}`);
  launchPackage(APP_PACKAGE_NAME);
  return false;
}

//===========================================任务调度========================================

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
    withdraw_deposit();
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
      if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);
      if (first_run) login();

      let result = ensure_in_money_page();
      if (!result) continue;

      // 匹配两种不同格式的文本
      let m1 = result.map(r => r.text.match(/试试你的曲库有多深吧.*?(\d+)\/20.*?/)).find(m => m);
      let m2 = result.map(r => r.text.match(/.*今日剩余(\d+)次.*/)).find(m => m);
      let m3 = result.map(r => r.text.match(/完成任务可得大额奖励.*?(\d+)\/5.*?/)).find(m => m);

      TASKS[0].completedCount = m1 ? parseInt(m1[1]) : TASKS[0].maxCount;
      TASKS[1].completedCount = m2 ? 5 - parseInt(m2[1]) : TASKS[1].maxCount;
      TASKS[2].completedCount = m3 ? parseInt(m3[1]) : TASKS[2].maxCount;

      lilboo.log(
        `当前进度：\n` +
        `猜歌任务 ${TASKS[0].completedCount}/${TASKS[0].maxCount}\n` +
        `看广告任务 ${TASKS[1].completedCount}/${TASKS[1].maxCount}\n` +
        `开宝箱任务 ${TASKS[2].completedCount}/${TASKS[2].maxCount}\n`
      )

      let isExecuted = false;

      tasks:
      for (let task of TASKS) {
        let button = lilboo.taskInfomation(task.name, task.btn_word, 100, result);
        if (!task.enabled) continue; // 任务未启用
        if (!button) continue; //未找到按钮
        if (Date.now() - task.lastExecutedTime < task.cooldown) continue; // 正在冷却中
        if (task.completedCount >= task.maxCount) continue;  // 任务已完成

        isExecuted = true;
        lilboo.log(`冷却结束，执行任务：${task.name}`);
        lilboo.click(button.x, button.y);
        sleep(2000);

        switch (task.name) {
          case "完成20次猜歌":
            lilboo.log("执行猜歌页面任务");

            for (let i = 0; i < 8; i++) {
              lilboo.log(`第${i + 1}次猜歌，上滑`);
              lilboo.swipe("up")
              sleep(2000);
              let result = lilboo.getOcr([0, device.height * 0.7, device.width, device.height * 0.15]);
              if (!result || result.length <= 0) break;

              let randomItem = result[random(0, result.length - 1)];
              lilboo.log(`点击歌曲：${randomItem.text}`);
              lilboo.click(randomItem.x, randomItem.y);
              sleep(2000);

              let adResult = lilboo.getOcr()
              if (lilboo.ocrClick("翻倍领取", false, null, adResult)) {
                lilboo.log(`答案正确 ，进入广告`);
                lilboo.adHandle();
                break;
              }
              lilboo.log(`答案错误，继续答题`);
              lilboo.ocrClick("继续答题", true, null, adResult);
              lilboo.ocrClick("开心收下", true, null, adResult);
              launchPackage(APP_PACKAGE_NAME);
              sleep(1000);
            }
            break;

          case "看广告赚金币":
          case "看广告领金币":
            lilboo.log(`执行赚钱页面任务`);
            sleep(2000);
            lilboo.adHandle();
            lilboo.log("赚钱页面任务执行完毕");
            break;
        }

        task.lastExecutedTime = Date.now();
        break tasks;
      }
      if (!isExecuted) {
        lilboo.log(`执行首页任务`)
        // 点击首页按钮
        lilboo.ocrClick("视频", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);

        result = lilboo.getOcr();

        const targets = ["点我领金币", "看广告领金币"];
        for (let word of targets) {
          let button = result.find(res => res.text.includes(word))
          if (button) {
            lilboo.log(`检测到首页任务按钮，点击：${word}`);
            lilboo.click(button.x, button.y);
            lilboo.adHandle();
            lilboo.log("主页面行为执行完毕");
            break;
          }
        }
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
module.exports = main