
let floatyWindow = null;
let isRunning = false;
let isPaused = false; // 新增暂停状态
let currentScriptInstance = null; // 当前脚本实例
let logMessages = [];

function createFloatyWindow() {
  if (floatyWindow) {
    floatyWindow.close();
  }

  floatyWindow = floaty.rawWindow(
    <frame bg="#B0000000" w="150dp" h="200dp">
      <vertical>
        {/* 标题栏 - 用于拖拽 */}
        <horizontal
          id="titleBar"
          bg="#FF2196F3"
          h="30dp"
          gravity="center_vertical"
          padding="4 0"
        >
          <text
            text="🤖 控制台"
            textColor="#ffffff"
            textSize="10sp"
            layout_weight="1"
          />
          <button
            id="minimizeBtn"
            text="➖"
            textColor="#ffffff"
            textSize="6sp"
            w="30dp"
          />
          <button
            id="closeBtn"
            text="❌"
            textColor="#ffffff"
            textSize="6sp"
            w="30dp"
          />
        </horizontal>
        {/* 控制按钮 */}
        <horizontal bg="#C0FFFFFF" padding="4" gravity="center">
          <button
            id="startBtn"
            text="🚀 启动"
            textColor="#ffffff"
            bg="#4CAF50"
            layout_weight="1"
            margin="0 2 0 0"
            textSize="10sp"
            padding="2"
          />
          <button
            id="stopBtn"
            text="⏸️ 停止"
            textColor="#ffffff"
            bg="#F44336"
            layout_weight="1"
            margin="0 2 0 0"
            textSize="10sp"
            padding="2"
          />
        </horizontal>
        {/* 状态显示 */}
        <horizontal bg="#C0FFFFFF" padding="4" gravity="center_vertical">
          <text
            id="statusText"
            text="等待启动"
            textColor="#666"
            textSize="9sp"
            layout_weight="1"
          />
        </horizontal>
        {/* 日志区域 */}
        <vertical bg="#C0FFFFFF" layout_weight="1">
          <text
            text="日志:"
            textColor="#333"
            textSize="9sp"
            padding="4 4 4 2"
          />
          <ScrollView id="logScrollView" layout_weight="1" bg="#D0FFFFFF">
            <vertical id="logContainer" padding="4">
              <text
                id="logText"
                text="等待开始..."
                textColor="#666"
                textSize="6sp"
              />
            </vertical>
          </ScrollView>
        </vertical>
        {/* 底部操作 */}
        <horizontal bg="#C0FFFFFF" padding="4" gravity="center" height="26dp">
          <button
            id="clearLogBtn"
            text="🗑️ 清除"
            textColor="#FF5722"
            bg="?android:attr/selectableItemBackground"
            textSize="8sp"
            layout_weight="1"
            padding="2"
          />
          <button
            id="configBtn"
            text="⚙️ 配置"
            textColor="#2196F3"
            bg="?android:attr/selectableItemBackground"
            textSize="8sp"
            layout_weight="1"
            padding="2"
          />
        </horizontal>
      </vertical>
    </frame>,
  );

  floatyWindow.setPosition(10, 100);

  let isMinimized = false;
  let originalHeight = 200;

  // 安全绑定事件，等待视图完全生成
  function bindEvents(retry = 0) {
    const {
      minimizeBtn,
      closeBtn,
      startBtn,
      stopBtn,
      clearLogBtn,
      configBtn,
      titleBar,
    } = floatyWindow;
    if (!minimizeBtn || !closeBtn || !startBtn) {
      if (retry < 10) return setTimeout(() => bindEvents(retry + 1), 50);
      addLog("❌ 视图未初始化，事件绑定失败");
      return;
    }

    minimizeBtn.on("click", () => {
      if (isMinimized) {
        floatyWindow.setSize(450, originalHeight);
        minimizeBtn.setText("➖");
        isMinimized = false;
      } else {
        originalHeight = floatyWindow.getHeight();
        floatyWindow.setSize(450, 80);
        minimizeBtn.setText("➕");
        isMinimized = true;
      }
    });

    closeBtn.on("click", () => {
      closeFloatyWindow();
    });

    startBtn.on("click", () => {
      if (!isRunning && !isPaused) {
        startScript();
      } else if (isRunning && !isPaused) {
        pauseScript();
      } else if (isPaused) {
        resumeScript();
      }
    });

    stopBtn.on("click", () => {
      if (isRunning || isPaused) {
        stopScript();
      } else {
        addLog("⏸️ 脚本未运行");
      }
    });

    clearLogBtn && clearLogBtn.on("click", clearLog);

    configBtn &&
      configBtn.on("click", () => {
        try {
          app.startActivity({
            action: "android.intent.action.MAIN",
            packageName: context.getPackageName(),
          });
        } catch (e) {
          toast("无法打开配置界面");
        }
      });

    // 拖拽
    if (titleBar) {
      let startX,
        startY,
        startWindowX,
        startWindowY,
        isDragging = false;
      titleBar.setOnTouchListener(
        new android.view.View.OnTouchListener({
          onTouch: function (view, event) {
            switch (event.getAction()) {
              case event.ACTION_DOWN:
                startX = event.getRawX();
                startY = event.getRawY();
                startWindowX = floatyWindow.getX();
                startWindowY = floatyWindow.getY();
                isDragging = false;
                return true;
              case event.ACTION_MOVE:
                let deltaX = event.getRawX() - startX;
                let deltaY = event.getRawY() - startY;
                if (Math.abs(deltaX) > 10 || Math.abs(deltaY) > 10) {
                  isDragging = true;
                  floatyWindow.setPosition(
                    startWindowX + deltaX,
                    startWindowY + deltaY,
                  );
                }
                return true;
              case event.ACTION_UP:
                if (isDragging) return true;
                return false;
            }
            return false;
          },
        }),
      );
    }

    updateButtonStates();
  }

  bindEvents();
  return floatyWindow;
}

function startScript() {
  if (isRunning) return;

  isRunning = true;
  isPaused = false;
  updateStatus("启动中...");
  addLog("🚀 启动中...");

  // 更新按钮状态
  updateButtonStates();

  // 这里调用实际的脚本执行逻辑
  threads.start(function () {
    try {
      executeTask();
    } catch (e) {
      addLog("❌ 出错: " + e.message);
      stopScript();
    }
  });
}

function pauseScript() {
  if (!isRunning || isPaused) return;

  isPaused = true;
  updateStatus("已暂停");
  addLog("⏸️ 发送暂停信号...");

  // 通过线程通信发送暂停信号
  if (currentScriptInstance && currentScriptInstance.pause) {
    currentScriptInstance.pause();
  }

  // 更新按钮状态
  updateButtonStates();
}

function resumeScript() {
  if (!isRunning || !isPaused) return;

  isPaused = false;
  updateStatus("继续执行");
  addLog("▶️ 发送继续信号...");

  // 通过线程通信发送继续信号
  if (currentScriptInstance && currentScriptInstance.resume) {
    currentScriptInstance.resume();
  }

  // 更新按钮状态
  updateButtonStates();
}

function stopScript() {
  if (!isRunning && !isPaused) return;

  isRunning = false;
  isPaused = false;
  updateStatus("已停止");
  addLog("⏹️ 发送停止信号...");

  // 通过线程通信发送停止信号
  if (currentScriptInstance && currentScriptInstance.stop) {
    currentScriptInstance.stop();
  }
  
  // 延迟清理实例，确保线程有时间响应
  setTimeout(() => {
    currentScriptInstance = null;
    addLog("✅ 脚本已完全停止");
  }, 500);

  // 更新按钮状态
  updateButtonStates();
}

function executeTask() {
  if (!isRunning) return;

  addLog("🎯 开始执行任务循环");
  updateStatus("执行任务");

  const MainScript = require("../scripts/script.js");
  const scriptInstance = new MainScript();
  currentScriptInstance = scriptInstance;
  
  const config = {
    name: "yfcoder96",
  }; // 从配置获取参数
  
  // 启动脚本（在独立线程中运行）
  currentScriptInstance.start(config, addLog, updateStatus);
}

function updateStatus(status) {
  if (floatyWindow && floatyWindow.statusText) {
    ui.run(() => {
      floatyWindow.statusText.setText(status);
    });
  }
}

function updateButtonStates() {
  if (floatyWindow && floatyWindow.startBtn && floatyWindow.stopBtn) {
    ui.run(() => {
      if (!isRunning && !isPaused) {
        // 脚本未运行：显示启动按钮
        floatyWindow.startBtn.setText("🚀 启动");
        floatyWindow.startBtn.setEnabled(true);
        floatyWindow.startBtn.setBackgroundColor(colors.parseColor("#4CAF50"));
        floatyWindow.stopBtn.setEnabled(false);
        floatyWindow.stopBtn.setBackgroundColor(colors.parseColor("#CCCCCC"));
      } else if (isRunning && !isPaused) {
        // 脚本运行中：显示暂停按钮
        floatyWindow.startBtn.setText("⏸️ 暂停");
        floatyWindow.startBtn.setEnabled(true);
        floatyWindow.startBtn.setBackgroundColor(colors.parseColor("#FF9800"));
        floatyWindow.stopBtn.setEnabled(true);
        floatyWindow.stopBtn.setBackgroundColor(colors.parseColor("#F44336"));
      } else if (isPaused) {
        // 脚本暂停中：显示继续按钮
        floatyWindow.startBtn.setText("▶️ 继续");
        floatyWindow.startBtn.setEnabled(true);
        floatyWindow.startBtn.setBackgroundColor(colors.parseColor("#2196F3"));
        floatyWindow.stopBtn.setEnabled(true);
        floatyWindow.stopBtn.setBackgroundColor(colors.parseColor("#F44336"));
      }
    });
  }
}

function addLog(message) {
  let timestamp = new Date().toLocaleTimeString();
  let logEntry = `[${timestamp.substr(-8, 5)}] ${message}`;

  logMessages.push(logEntry);

  // 保持最新的30条日志
  if (logMessages.length > 30) {
    logMessages.shift();
  }

  if (floatyWindow && floatyWindow.logText) {
    ui.run(() => {
      floatyWindow.logText.setText(logMessages.join("\n"));

      // 自动滚动到最新日志
      setTimeout(() => {
        try {
          if (floatyWindow.logScrollView) {
            floatyWindow.logScrollView.fullScroll(android.view.View.FOCUS_DOWN);
          }
        } catch (e) {
          // 如果无法滚动，忽略错误
          console.log("滚动失败:", e.message);
        }
      }, 100);
    });
  }
}

function clearLog() {
  logMessages = [];
  if (floatyWindow && floatyWindow.logText) {
    ui.run(() => {
      floatyWindow.logText.setText("日志已清空");
    });
  }
}

function closeFloatyWindow() {
  if (isRunning) {
    stopScript();
  }

  if (floatyWindow) {
    floatyWindow.close();
    floatyWindow = null;
  }
}

function showFloatyWindow() {
  // 检查悬浮窗权限
  if (!floaty.hasPermission()) {
    dialogs
      .confirm("需要悬浮窗权限", "请授予悬浮窗权限以显示控制面板")
      .then((result) => {
        if (result) {
          floaty.requestPermission();
          setTimeout(() => {
            if (floaty.hasPermission()) {
              createFloatyWindow();
            } else {
              toast("请手动授予悬浮窗权限后重试");
            }
          }, 1000);
        }
      });
  } else {
    createFloatyWindow();
  }
}

module.exports = {
  showFloatyWindow,
  closeFloatyWindow,
  addLog,
  updateStatus,
  isRunning: () => isRunning,
};
