
importClass(android.content.Intent);
importClass(android.net.Uri);

// 统一提示：toast + log
function notify(msg) {
  try { toast(msg); } catch (e) {}
  try { log(msg); } catch (e) {}
}

// 自定义搜索关键词（可按需修改）
var SEARCH_KEYWORD = "自动化测试";



// 安全点击：点击节点中心点
function safeClick(node) {
  if (!node) {
    notify("点击失败：节点为空");
    return false;
  }
  try {
    var b = node.bounds();
    notify("准备点击：(" + b.centerX() + "," + b.centerY() + ") 尺寸 " + b.width() + "x" + b.height());
    var ok = click(b.centerX(), b.centerY());
    notify(ok ? "点击已发送" : "点击发送失败");
    return ok;
  } catch (e) {
    notify("点击异常：" + e);
    return false;
  }
}



// 等待某个节点出现（根据选择器），返回节点或 null
function waitForNode(selector, timeoutMs) {
  timeoutMs = timeoutMs || 5000;
  try {
    return selector.findOne(timeoutMs);
  } catch (e) {
    return null;
  }
}

/**
 * 等待并点击某个节点
 */
function waitAndClick(selector, timeoutMs) {
  var node = waitForNode(selector, timeoutMs);
  if (node) {
    return safeClick(node);
  }
  return false;
}

/**
 * 隐私弹窗守护：在后台循环检测“个人信息保护指引”并点击“同意”
 */
var PRIV_WATCHER_RUNNING = false;
var PRIV_WATCHER_THREAD = null;

function startPrivacyWatcher() {
  if (PRIV_WATCHER_RUNNING) {
    notify("隐私守护已在运行");
    return;
  }
  PRIV_WATCHER_RUNNING = true;
  notify("启动隐私弹窗守护");
  PRIV_WATCHER_THREAD = threads.start(function () {
    while (PRIV_WATCHER_RUNNING) {
      try {
        var title = className("android.widget.TextView")
          .packageName("com.ss.android.ugc.aweme")
          .text("个人信息保护指引")
          .findOne(300);
        if (title) {
          notify("守护检测到：个人信息保护指引");
          var agree = className("android.widget.TextView")
            .packageName("com.ss.android.ugc.aweme")
            .text("同意")
            .findOne(800);
          if (agree) {
            notify("守护尝试点击：同意");
            safeClick(agree);
            sleep(500);
          }
        }
      } catch (e) {
        // 忽略异常，继续循环
      }
      sleep(300);
    }
  });
}

function stopPrivacyWatcher() {
  if (!PRIV_WATCHER_RUNNING) return;
  PRIV_WATCHER_RUNNING = false;
  try {
    if (PRIV_WATCHER_THREAD) {
      PRIV_WATCHER_THREAD.interrupt();
    }
  } catch (e) {}
  notify("已停止隐私弹窗守护");
}



// 1) 处理“个人信息保护指引”弹窗，点击“同意”
function handlePrivacy() {
  notify("Step 1：检查隐私弹窗");
  // 先看看标题是否存在
  var titleNode = waitForNode(
    className("android.widget.TextView")
      .packageName("com.ss.android.ugc.aweme")
      .text("个人信息保护指引"),
    2000
  );
  if (titleNode) {
    notify("检测到隐私弹窗：个人信息保护指引");
    // 找“同意”按钮
    var agreeNode = waitForNode(
      className("android.widget.TextView")
        .packageName("com.ss.android.ugc.aweme")
        .text("同意"),
      3000
    );
    if (agreeNode) {
      notify("尝试点击：同意");
      if (safeClick(agreeNode)) {
        notify("Step 1 成功：已点击 同意");
        sleep(800);
        return true;
      } else {
        notify("Step 1 失败：点击 同意 未成功");
      }
    } else {
      notify("Step 1 提示：未找到 同意 按钮");
    }
  } else {
    notify("Step 1 提示：未检测到隐私弹窗");
  }
  return false;
}



// 2) 进入抖音后，点击右上角“搜索”按钮（desc 为“搜索”的 Button）
function openSearch() {
  notify("Step 2：尝试打开搜索页面（使用 bounds + className）");
  var ok = false;
  try {
    // 这里采用 className 搭配 bounds
    var selectorId = className("android.widget.FrameLayout")
      .bounds(948, 90, 1044, 186);
    ok = waitAndClick(selectorId, 5000);
  } catch (e) {
    notify("bounds 选择器异常：" + e);
    ok = false;
  }
  if (ok) {
    notify("已点击 搜索 按钮，等待搜索输入框出现");
    var edit = waitForNode(
      className("android.widget.EditText")
        .packageName("com.ss.android.ugc.aweme"),
      5000
    );
    if (edit) {
      notify("搜索输入框已出现");
      return true;
    } else {
      notify("点击后未出现搜索输入框");
      return false;
    }
  }
  notify("Step 2 失败：未能通过 bounds + className 打开搜索页面");
  return false;
}



// 3) 在搜索页面输入关键词并点击“搜索”按钮
function doSearch(keyword) {
  keyword = keyword || SEARCH_KEYWORD;
  notify("Step 3：准备搜索关键词：" + keyword);
  // 定位输入框
  var edit = waitForNode(
    className("android.widget.EditText")
      .packageName("com.ss.android.ugc.aweme"),
    5000
  );
  if (!edit) {
    notify("Step 3 失败：未找到搜索输入框");
    return false;
  }
  // 点击输入框，确保获取焦点
  safeClick(edit);
  sleep(300);
  // 输入文本（优先节点 setText，不行则使用全局 setText）
  var ok = false;
  try {
    if (edit.setText) {
      edit.setText(keyword);
      ok = true;
    }
  } catch (e) {}
  if (!ok) {
    try { setText(keyword); ok = true; } catch (e) {}
  }
  if (!ok) {
    notify("Step 3 失败：输入关键词失败");
    return false;
  }
  notify("已输入关键词：" + keyword);
  sleep(400);



  // 点击“搜索”按钮（TextView，文本为“搜索”）
  var searchBtn = waitForNode(
    className("android.widget.TextView")
      .packageName("com.ss.android.ugc.aweme")
      .text("搜索"),
    5000
  );
  if (searchBtn) {
    notify("尝试点击：搜索 按钮");
    if (safeClick(searchBtn)) {
      notify("Step 3 成功：已点击 搜索 按钮");
      return true;
    } else {
      notify("Step 3 失败：点击 搜索 按钮未成功");
      return false;
    }
  }
  notify("Step 3 失败：未找到 搜索 按钮");
  return false;
}



// 串联完整流程：隐私弹窗 -> 打开搜索 -> 输入并搜索
function runDouyinFlow(keyword) {
  notify("开始执行抖音内流程");
  // 启动隐私弹窗守护，流程期间持续检测与处理
  startPrivacyWatcher();

  // 适当等待页面稳定
  sleep(1200);
  // 首次显式检查一次（更快命中）
  handlePrivacy();
  sleep(500);

  // 打开搜索页（失败则停止守护并结束）
  if (!openSearch()) {
    // 有些机型首次进入需要再等一会儿
    sleep(1200);
    if (!openSearch()) {
      notify("流程失败：打开搜索页面失败，结束");
      stopPrivacyWatcher();
      return false;
    }
  }

  // 执行搜索
  var ok = doSearch(keyword);
  notify(ok ? "流程完成：已发起搜索" : "流程未完成：搜索步骤失败");

  // 流程结束，停止守护
  stopPrivacyWatcher();
  return ok;
}

// 等待目标包名进入前台，最多等待 timeoutMs 毫秒
function waitUntilAppOpened(targetPkg, timeoutMs) {
  timeoutMs = timeoutMs || 8000;
  var start = Date.now();
  var lastLogAt = start;
  while (Date.now() - start < timeoutMs) {
    var curPkg = currentPackage();
    if (curPkg === targetPkg) {
      notify("已进入前台：" + targetPkg + "，用时 " + (Date.now() - start) + "ms");
      return true; // 已在前台
    }
    // 每 1 秒打印一次当前前台包名，便于定位卡在哪
    if (Date.now() - lastLogAt >= 1000) {
      notify("当前前台包名：" + curPkg + "（等待 " + targetPkg + "）");
      lastLogAt = Date.now();
    }
    sleep(300); // 每 300ms 轮询一次
  }
  notify("等待进入前台超时（" + timeoutMs + "ms），未检测到包名：" + targetPkg);
  return false; // 超时未进入前台
}


function launchByNameOrPkg(appName, pkg) {
  // 仅使用包名方式（更稳）
  try {
    notify("尝试通过包名启动：" + pkg);
    var launched = false;
    try { launched = app.launch(pkg); } catch (e2) { launched = false; }
    notify("app.launch 返回：" + launched);
    if (launched) {
      if (waitUntilAppOpened(pkg, 8000)) {
        notify("已通过包名启动成功");
        return true;
      } else {
        notify("包名启动后未检测到前台进入抖音（可能被系统拦截/冷启动慢）");
      }
    } else {
      notify("调用 app.launch 返回 false，可能未安装或被限制启动");
    }
  } catch (e) {
    notify("包名方式启动异常：" + e);
  }

  return false;
}



function launchDouyin() {
  // 仅保留包名方式
  var pkg = "com.ss.android.ugc.aweme"; // 抖音包名（国内）

  notify("开始尝试通过包名打开抖音");
  if (launchByNameOrPkg(null, pkg)) {
    toast("已打开抖音");
    notify("已进入抖音，等待5秒以确保加载完成，避免闪退");
    sleep(5000);
    // 进入抖音后执行流程：隐私弹窗 -> 搜索 -> 输入并搜索
    runDouyinFlow(SEARCH_KEYWORD);
    return true;
  } else {
    toast("未找到抖音或启动失败");
    return false;
  }
}

// 入口
if (!launchDouyin()) {
  // 这里可根据需要重试或记日志
  // log("打开抖音失败");
}
