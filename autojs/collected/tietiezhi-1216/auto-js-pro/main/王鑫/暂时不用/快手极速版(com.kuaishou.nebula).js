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
    "label": "任务配置",
    "type": "checkbox",
    "key": "ksjs_rw_list",
    "default": [
      "ksjs_qiandao",
      "ksjs_kanshipin",
      "ksjs_kaibaoxiang",
      "ksjs_choudajiang",
      "ksjs_guangjie",
      "ksjs_kanguanggao",
      "ksjs_lingfanbu",
      "ksjs_lingjinbi",
      "ksjs_kanzhibo",
      "ksjs_kanxiaoshuo",
      "ksjs_yuyue"
    ],
    "options": [
      {
        "value": "ksjs_qiandao",
        "label": "签到"
      },
      {
        "value": "ksjs_kaibaoxiang",
        "label": "开宝箱"
      },
      {
        "value": "ksjs_kanshipin",
        "label": "看视频"
      },
      {
        "value": "ksjs_choudajiang",
        "label": "天天抽大奖"
      },
      {
        "value": "ksjs_guangjie",
        "label": "逛街"
      },
      {
        "value": "ksjs_kanguanggao",
        "label": "看广告"
      },
      {
        "value": "ksjs_lingfanbu",
        "label": "领饭补"
      },
      {
        "value": "ksjs_lingjinbi",
        "label": "领金币"
      },
      {
        "value": "ksjs_kanxiaoshuo",
        "label": "看小说"
      },
      {
        "value": "ksjs_kanzhibo",
        "label": "看直播"
      },
      {
        "value": "ksjs_yuyue",
        "label": "预约领金币"
      }
    ]
  },
  {
    "label": "刷视频时间（分钟）",
    "type": "number",
    "key": "ksjs_kanshiping_min",
    "default": 16
  }
]
// @configuration_end
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var { tools, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, ocrClick, ocrWord, swipe, init } = require("../../modules/dev/wx");
var { utils, storage } = tools;

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 60; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "快手极速版"; // 脚本名称
const APP_LABEL = "快手极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kuaishou.nebula"; // 执行的app包名

//获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
  ksjs_qiandao: "signIn",
  ksjs_kanshipin: "watchVideo",
  ksjs_kaibaoxiang: "openBox",
  ksjs_choudajiang: "lottery",
  ksjs_guangjie: "shopping",
  ksjs_kanguanggao: "ad",
  ksjs_lingfanbu: "subsidy",
  ksjs_lingjinbi: "gold",
  ksjs_kanxiaoshuo: "novel",
  ksjs_kanzhibo: "sinatv",
  ksjs_yuyue: "subscribe"
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
  // 默认所有任务都需要执行(初始状态为false)
  const taskStatus = {
    signIn: false,
    openBox: false,
    watchVideo: false,
    lottery: false,
    shopping: false,
    ad: false,
    gold: false,
    sinatv: false,
    subsidy: false,
    novel: false,
    subscribe: false
  };

  // 如果没有配置任务列表，默认全部执行
  if (!config.ksjs_rw_list || config.ksjs_rw_list.length === 0) {
    return taskStatus;
  }

  // 根据配置更新任务状态
  return Object.fromEntries(
    Object.entries(TASK_MAPPING).map(([configKey, taskKey]) => [
      taskKey,
      // 如果配置中包含该任务，则需要执行(false)，否则跳过(true)
      !config.ksjs_rw_list.includes(configKey)
    ])
  );
}

// ============================================启动========================================
function openApp() {
  launchPackage(APP_PACKAGE_NAME);
  utils.log("打开" + APP_LABEL);
  sleep(random(2000, 3000));
  detectKeywords(["始终允许打开", "确定", "关闭应用", "始终打开"], false);
  detectKeywords(["允许", "始终允许", "打开"], true);
  sleep(random(7000, 8000));
  detectKeywords(["同意并继续"], true);
}
// ========================================点击函数============================================
function autoClickButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
    utils.log("已点击按钮: " + buttonText);
    return true;
  }
  utils.log("未找到按钮: " + buttonText);
  return false;
}
function sinatvButton(buttonText) {
  const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height);
  if (btn) {
    click(btn.x, btn.y + 1000, random(200, 400));
    utils.log("已点击按钮: " + buttonText);
    return true;
  }
  return false;
}
function daohangButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    device.height * 0.8,
    device.width,
    device.height
  );
  if (btn) {
    click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
    utils.log("已点击按钮: " + buttonText);
    return true;
  }
  utils.log("未找到按钮: " + buttonText);
  return false;
}
function novelButton(buttonText) {
  const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height / 2);
  if (btn) {
    click(btn.x, btn.y + 300);
    utils.log("已点击按钮: " + buttonText);
    return true;
  }
  utils.log("未找到按钮: " + buttonText);
  return false;
}
function findButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height * 0.4
  );
  if (btn) {
    utils.log("已找到按钮: " + buttonText);
    return true;
  }
  return false;
}
function findsButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    utils.log("已找到按钮: " + buttonText);
    return true;
  }
  return false;
}
// ========================================广告============================================
function watchAd() {
  for (let i = 0; i < 30; i++) {
    sleep(1000);
    if (findButton("已成功领取")) {
      back();
      sleep(1000);
      break;
    }
  }
  if (autoClickButton("领取奖励")) {
    for (let i = 0; i < 30; i++) {
      sleep(1000);
      if (findButton("已成功领取")) {
        back();
        sleep(1000);
        break;
      }
    }
  }
  else if (findsButton("领取额外金币")) {
    sleep(500);
    hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
  }
  else {
    autoClickButton("放弃奖励");
  }
  hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
  sleep(random(1000, 2000));
}

function 弹窗处理(result) {
  if (ocrWord("分享给朋友", false, null, result)) {
    sleep(500);
    click(device.width / 2, device.height * 0.3);
  }
  else if (ocrWord("立即开启", false, null, result) || ocrWord("开启快手时默认静音", false, null, result) || ocrWord("每日打卡白拿好礼", false, null, result)) {
    sleep(500);
    hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
  }
  else if (ocrWord("直播不错过", false, null, result)) {
    sleep(500);
    ocrClick("忽略", true, null, result)
  }
}
// ========================================主函数============================================
function main() {
  init();
  let retryCount = 0;
  const maxRetries = 30;
  const MAX_RUNNING_TIME = duration * 60 * 1000;
  utils.log(tools.root.isRooted() ? "已获取root权限" : "未获取root权限");
  utils.log(`脚本将持续运行 ${duration} 分钟`);

  // 初始化任务完成状态
  const completedTasks = initCompletedTasks();
  const selectedTasks = config.ksjs_rw_list || [];

  // 获取任务配置选项
  const taskOptions = [
    { value: "ksjs_qiandao", label: "签到" },
    { value: "ksjs_kaibaoxiang", label: "开宝箱" },
    { value: "ksjs_kanshipin", label: "看视频" },
    { value: "ksjs_choudajiang", label: "天天抽大奖" },
    { value: "ksjs_guangjie", label: "逛街" },
    { value: "ksjs_kanguanggao", label: "看广告" },
    { value: "ksjs_lingfanbu", label: "领饭补" },
    { value: "ksjs_lingjinbi", label: "领金币" },
    { value: "ksjs_kanxiaoshuo", label: "看小说" },
    { value: "ksjs_kanzhibo", label: "看直播" }
  ];

  const selectedLabels = selectedTasks.map(task => {
    const taskConfig = taskOptions.find(option => option.value === task);
    return taskConfig ? taskConfig.label : task;
  }).join('、');
  utils.log("任务配置：" + selectedLabels);

  openApp();
  daohangButton("去赚钱");

  while (retryCount < maxRetries) {
    retryCount++;
    if (!tools.root.isRooted() && !tools.HID.deviceState()) {
      utils.log(`HID失效，退出脚本`);
      return;
    }

    if (Date.now() - START_TIME >= MAX_RUNNING_TIME) {
      utils.log(`${duration}分钟到，强制结束脚本`);
      clearAll();
      return;
    }

    if (storage.get("reset", false)) {
      let runtimes = storage.get("runtimes", {});
      runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
      storage.put("runtimes", runtimes);
      utils.log(`配置更新，强制结束脚本`);
      clearAll();
      return;
    }

    // 进入任务页面
    for (let i = 0; i <= 5; i++) {
      sleep(1000);
      let result = getAllOcrWords();
      if (ocrWord("金币暴涨", false, [0, 0, device.width, device.height * 0.4], result)) {
        break;
      } else if (ocrWord("登录", false, [0, 0, device.width, device.height * 0.4], result)) {
        utils.log("未登录");
        utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
        clearAll();
        return;
      } else {
        弹窗处理(result);
        sleep(500);
        ocrClick("去赚钱", false, [0, device.height * 0.8, device.width, device.height * 0.2], result);
        sleep(random(7000, 8000));
      }
    }

    if (!findButton("金币暴涨")) {
      utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
      clearAll();
      launchPackage(APP_PACKAGE_NAME);
    } else {
      // 执行任务
      let result = getAllOcrWords();
      弹窗处理(result);

      if (!completedTasks.signIn && ocrClick("立即签到", true, null, result)) {
        sleep(random(1000, 2000));
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      }

      else if (!completedTasks.openBox && ocrClick("点可领", false, null, result)) {
        sleep(random(2000, 3000));
        if (autoClickButton("去看广告得最高")) {
          watchAd();
        }
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        sleep(random(1000, 2000));
        daohangButton("去赚钱");
      }

      else if (!completedTasks.watchVideo && ocrClick("看视频赚金币", false, null, result)) {
        let StartTime = Date.now();
        let END_TIME = (config.ksjs_kanshiping_min || 5) * 60 * 1000;
        utils.log("开始刷视频");

        sleep(1000);
        if (findsButton("看视频赚金币")) {
          hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
          autoClickButton("看视频赚金币");
        }

        while (Date.now() - StartTime < END_TIME) {
          sleep(random(10000, 20000));
          let result = getAllOcrWords();
          弹窗处理(result);
          swipe("up");
          utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
        }
        back();
        completedTasks.watchVideo = true;
      }

      else if (!completedTasks.lottery && ocrClick("天天抽大奖", false, null, result)) {
        sleep(random(6000, 7000));
        autoClickButton("可抽1次");
        sleep(random(5000, 6000));
        back();
        sleep(random(1000, 2000));
        daohangButton("去赚钱");
        completedTasks.lottery = true;
      }

      else if (!completedTasks.shopping && ocrClick("去逛街", false, null, result)) {
        sleep(random(6000, 7000));
        autoClickButton("点击领取");
        sleep(random(1000, 2000));
        back();
        sleep(random(1000, 2000));
        autoClickButton("放弃");
        sleep(random(1000, 2000));
        daohangButton("去赚钱");
        completedTasks.shopping = true;
      }

      else if (!completedTasks.ad && ocrClick("看广告得金币", false, null, result)) {
        watchAd();
        sleep(random(1000, 2000));
        daohangButton("去赚钱");
        completedTasks.ad = true;
      }

      else if (!completedTasks.subsidy && ocrClick("到饭点领饭补", false, null, result)) {
        sleep(random(2000, 3000));
        if (autoClickButton("待补签")) {
          watchAd();
        }
        sleep(random(1000, 2000));
        autoClickButton("领取饭补");
        sleep(random(1000, 2000));
        back();
        sleep(random(1000, 2000));
        autoClickButton("详情");
        completedTasks.subsidy = true;
      }

      else if (!completedTasks.gold && ocrClick("立即领取", false, null, result)) {
        sleep(random(1000, 2000));
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      }

      else if (!completedTasks.novel && ocrClick("看小说领金币", false, null, result)) {
        sleep(random(4000, 5000));
        autoClickButton("立即领取");
        sleep(random(4000, 5000));
        if (novelButton("推荐小说")) {
          let StartTime = Date.now();
          let END_TIME = 5 * 60 * 1000; // 转换为毫秒
          while (Date.now() - StartTime < END_TIME) {
            swipe("left");
            sleep(random(10000, 15000));
            utils.log(`已阅读 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);

          }
          back();
          sleep(random(1000, 2000));
          autoClickButton("立即领取");
          sleep(random(1000, 2000));
        }
        back();
        daohangButton("去赚钱");
        completedTasks.novel = true;
      }

      else if (!completedTasks.sinatv && ocrClick("看直播得金币", false, null, result)) {
        for (let i = 0; i < 2; i++) {
          sleep(random(4000, 5000));
          if (sinatvButton("规则")) {
            for (let i = 0; i < 20; i++) {
              sleep(random(1000, 2000));
              let button = ocrWord("已领取", true, [device.width * 0.7, 0, device.width * 0.3, device.height * 0.4])
              if (button) {
                back();
                sleep(random(1000, 2000));
                autoClickButton("退出") || autoClickButton("放弃奖励");
                break;
              }
              if (findsButton("账号安全")) {
                back();
                sleep(random(1000, 2000));
                autoClickButton("退出") || autoClickButton("放弃奖励");
                break;
              }
              if (i == 19 && !button) {
                back();
                sleep(random(1000, 2000));
                autoClickButton("退出") || autoClickButton("放弃奖励");
              }
            }
          }
          sleep(random(2000, 3000));
          swipe("up");
          sleep(random(1000, 2000));
        }
        back();
        back();
        sleep(random(1000, 2000));
        autoClickButton("仍要退出");
        sleep(random(1000, 2000));
        autoClickButton("详情");
        completedTasks.sinatv = true;
      }

      else if (!completedTasks.subscribe && ocrClick("预约领金币", false, null, result) || ocrClick("预约金币可领取", false, null, result)) {
        sleep(random(6000, 7000));
        if (autoClickButton("一键领取")) {
          sleep(random(2000, 3000));
          autoClickButton("开心收下");
          sleep(random(3000, 4000));
          hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
          sleep(random(1000, 2000));
        }
        autoClickButton("立即预约");
        back();
        completedTasks.subscribe = true;
      }

      else {
        // 如果没有找到任何任务，执行滑动操作
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        swipe("up");
        if (findsButton("金币购划算") || findsButton("去看更多好物")) {
          daohangButton("去赚钱");
        }
      }
    }

    // 检查所有任务是否完成
    const allTasksCompleted = Object.keys(completedTasks)
      .filter(task => completedTasks[task] === false)
      .length === 0;

    if (allTasksCompleted) {
      utils.log("所有配置的任务都已完成");
      clearAll();
      return;
    }
  }

  utils.log("脚本执行完毕");
  clearAll();
}
// function main() {
//   init();
//   let a = getAllOcrWords();
//   console.log(a);
// }
module.exports = main;









