
"ui";
//=======================================界面============================================
ui.layout(
  <vertical>
    <toolbar bg="#009688" gravity="center" marginBottom="10">
      <text w="*" text="叩木清梵" gravity="center" textColor="white" textSize="25sp" />
      <button id="exit_btn" text="退出" textColor="white" bg="#f44336" marginRight="10" />
    </toolbar>

    <ScrollView>
      <vertical>
        <card margin="15" cardCornerRadius="8" cardElevation="4">
          <vertical padding="15">
            <text text="权限状态" textColor="black" textSize="16sp" textStyle="bold" marginBottom="10" />
            <horizontal>
              <text text="无障碍权限: " textColor="gray" textSize="14sp" />
              <text id="accessibility_status" text="未知" textColor="red" textSize="14sp" />
            </horizontal>
            <horizontal marginTop="5">
              <text text="悬浮窗权限: " textColor="gray" textSize="14sp" />
              <text id="overlay_status" text="未知" textColor="red" textSize="14sp" />
            </horizontal>
            <button id="permission_btn" text="获取权限" w="*" marginTop="10" />
          </vertical>
        </card>

        <card margin="15" cardCornerRadius="8" cardElevation="4">
          <vertical padding="15">
            <text text="卡密登录" textColor="black" textSize="16sp" textStyle="bold" marginBottom="10" />
            <horizontal>
              <text text="卡密:" textColor="black" textSize="15sp" />
              <input id="card" hint="请输入卡密" textSize="15sp" marginLeft="10" w="*" />
            </horizontal>
            <text id="login_status" text="未登录" textColor="red" textSize="14sp" marginTop="10" />
            <text id="expire_info" text="" textColor="gray" textSize="12sp" marginTop="5" visibility="gone" />
            <button id="login_btn" text="登录" w="*" marginTop="15" />
            <button id="trial_btn" text="试用" w="*" marginTop="10" bg="#FF9800" textColor="white" />
            {/* <text text="* 试用功能每人仅可使用一次" textColor="gray" textSize="12sp" marginTop="5" />
            <text text="* 登录成功后将自动启动脚本" textColor="blue" textSize="12sp" marginTop="2" /> */}
            <button id="logout_btn" text="退出登录" marginTop="10" bg="#f44336" textColor="white" enabled="false" />
          </vertical>
        </card>

        <horizontal margin="15">
          <button id="start" text="启动脚本" w="*" marginRight="4" enabled="false" />
          <button id="clear_data" text="清除数据" w="*" marginLeft="4" marginRight="4" />
          <button id="check_version" text="检查更新" w="*" marginLeft="4" bg="#4CAF50" textColor="white" />
        </horizontal>
      </vertical>
    </ScrollView>
  </vertical>
);

let QCYSDK = require("./QCYSDK");
let AppKey = "自己去填";//7c云开发后台软件管理里面获取
let AppSecret = "填自己的";//7c云开发后台软件管理里面获取
let qcysdk = new QCYSDK(AppKey, AppSecret);
qcysdk._protocol = "http"
qcysdk.debug = false; //关闭debug不会打印输出
// 开启断线重连
let isLoginAgain = true //false 关闭断线重连

let tokenPath = "/sdcard/token.txt"//保存token的路径
let cardPath = "/sdcard/saved_card.txt"//保存卡密的路径
let token = ""
let isLoggedIn = false
let isTrialMode = false  // 标记当前是否为试用模式
let floatingWindow = null

// ====== 防重复点击相关变量 ======
let loginClickCount = 0;              // 登录按钮点击次数
let trialClickCount = 0;              // 试用按钮点击次数
let lastLoginClickTime = 0;           // 最后一次登录点击时间
let lastTrialClickTime = 0;           // 最后一次试用点击时间
let isLoginProcessing = false;        // 是否正在登录处理中
let isTrialProcessing = false;        // 是否正在试用处理中

// ====== 版本 & 心跳相关变量 ======
const CURRENT_VERSION = "5.2.13";   // 本地软件版本号，请与 package.json 保持一致
let lastHeartbeatTime = Date.now();  // 最近一次成功心跳的时间
let heartbeatMonitorStarted = false; // 防止重复启动监控线程

// === 版本检测与公告 ===
function checkSoftwareVersionAndNotice() {
    threads.start(() => {
        let verRet = qcysdk.GetSoftwareVersion();
        let noticeRet = qcysdk.GetSoftwareNotice();
        if (verRet && verRet.code === 0) {
            let latestVer = verRet.result.version || "";
            let downloadUrl = verRet.result.url || "";
            let notice = (noticeRet && noticeRet.code === 0 && noticeRet.result.notice) ? noticeRet.result.notice : "";

            if (latestVer && latestVer !== CURRENT_VERSION) {
                ui.run(() => {
                    dialogs.build({
                        title: "发现新版本",
                        content: "当前版本: " + CURRENT_VERSION + "\n新版本: " + latestVer + "\n\n公告:\n" + notice,
                        positive: "立即下载",
                        negative: "退出",
                        cancelable: false
                    }).on("positive", () => {
                        if (downloadUrl) {
                            app.openUrl(downloadUrl);
                        }
                        exit();
                    }).on("negative", () => {
                        exit();
                    }).show();
                });
            } else if (notice) {
                ui.run(() => toast(notice));
            }
        }
    });
}

// === 心跳监控 ===
function startHeartbeatMonitor() {
    if (heartbeatMonitorStarted) return;
    heartbeatMonitorStarted = true;
    threads.start(() => {
        while (true) {
            sleep(10000); // 每10秒检查一次
            let hb = qcysdk.GetHeartbeatResult();
            if (hb && hb.code === 0) {
                lastHeartbeatTime = Date.now();
            } else {
                if (Date.now() - lastHeartbeatTime > 2 * 60 * 1000) { // 超过2分钟无正常心跳
                    ui.run(() => toastLog("请检查网络状态"));
                    if (floatingWindow) {
                        floatingWindow.close();
                    }
                    qcysdk.CardLogout(token);
                    exit();
                }
            }
        }
    });
}

// 启动版本检测（可选，减少网络请求）
// checkSoftwareVersionAndNotice();

// 权限检查函数
function checkPermissions() {
    // 检查无障碍权限
    let accessibilityEnabled = auto.service != null;
    ui.accessibility_status.text(accessibilityEnabled ? "已开启" : "未开启");
    ui.accessibility_status.setTextColor(accessibilityEnabled ? colors.parseColor("green") : colors.parseColor("red"));
    
    // 检查悬浮窗权限
    let overlayEnabled = floaty.checkPermission();
    ui.overlay_status.text(overlayEnabled ? "已开启" : "未开启");
    ui.overlay_status.setTextColor(overlayEnabled ? colors.parseColor("green") : colors.parseColor("red"));
    
    // 同步按钮状态
    ui.run(()=>{
        if(accessibilityEnabled && overlayEnabled){
            ui.permission_btn.setEnabled(false);
            ui.permission_btn.text("权限已开启");
        }else{
            ui.permission_btn.setEnabled(true);
            ui.permission_btn.text("获取权限");
        }
    });
    return accessibilityEnabled && overlayEnabled;
}

// 加载已保存的卡密
function loadSavedCard() {
    if (files.isFile(cardPath)) {
        let savedCard = files.read(cardPath);
        if (savedCard && savedCard.trim() !== "") {
            ui.card.text(savedCard.trim());
            return savedCard.trim();
        }
    }
    return null;
}

// 保存卡密到本地
function saveCard(card) {
    if (!files.isFile(cardPath)) {
        files.createWithDirs(cardPath);
    }
    files.write(cardPath, card);
}

// 创建悬浮窗显示卡密后6位
// function createFloatingDisplay(card) {
//     if (floatingWindow) {
//         floatingWindow.close();
//         floatingWindow = null;
//     }
    
//     if (!card || card.length < 6) return;
    
//     let last6Digits = card.slice(-6);
    
//     floatingWindow = floaty.rawWindow(
//         <frame>
//             <text text={last6Digits} textColor="red" textSize="12sp" bg="#00000000" />
//         </frame>
//     );
    
//     floatingWindow.setSize(-2, -2);
//     floatingWindow.setPosition(20, 100);
//     floatingWindow.setTouchable(false);
// }

// 防重复点击检查函数
function checkButtonClickInterval(buttonType) {
    let currentTime = Date.now();
    let lastClickTime, clickCount, buttonName;
    
    if (buttonType === 'login') {
        lastClickTime = lastLoginClickTime;
        clickCount = loginClickCount;
        buttonName = "登录";
    } else if (buttonType === 'trial') {
        lastClickTime = lastTrialClickTime;
        clickCount = trialClickCount;
        buttonName = "试用";
    }
    
    if (lastClickTime > 0) {
        let waitTime = (clickCount + 1) * 5 * 1000; // 每次增加5秒
        let elapsed = currentTime - lastClickTime;
        
        if (elapsed < waitTime) {
            let remaining = Math.ceil((waitTime - elapsed) / 1000);
            toastLog(`禁止重复点击${buttonName}按钮，请等待 ${remaining} 秒后重试`);
            return false;
        }
    }
    
    return true;
}

// 更新按钮点击时间和计数
function updateButtonClickInfo(buttonType) {
    let currentTime = Date.now();
    
    if (buttonType === 'login') {
        lastLoginClickTime = currentTime;
        loginClickCount++;
    } else if (buttonType === 'trial') {
        lastTrialClickTime = currentTime;
        trialClickCount++;
    }
}

// 登录状态更新
function updateLoginStatus(success, message, expires) {
    if (success) {
        ui.login_status.text("已登录");
        ui.login_status.setTextColor(colors.parseColor("green"));
        ui.login_btn.text("重新登录");
        ui.logout_btn.setEnabled(true);
        ui.start.setEnabled(true);
        
        if (expires) {
            ui.expire_info.text("到期时间: " + expires);
            ui.expire_info.setVisibility(0);
        }
        
        isLoggedIn = true;
        // 重置点击计数
        loginClickCount = 0;
        trialClickCount = 0;
    } else {
        ui.login_status.text(message || "登录失败");
        ui.login_status.setTextColor(colors.parseColor("red"));
        ui.login_btn.text("登录");
        ui.logout_btn.setEnabled(false);
        ui.start.setEnabled(false);
        ui.expire_info.setVisibility(8);
        isLoggedIn = false;
        isTrialMode = false;  // 登录失败时重置试用模式
    }
    
    // 重置处理状态和相关变量
    isLoginProcessing = false;
    isTrialProcessing = false;
    
    // 如果登录失败，确保token和模式标记被清空
    if (!success) {
        token = "";
        isTrialMode = false;
    }
}

// 初始化界面
function initializeUI() {
    checkPermissions();
    let savedCard = loadSavedCard();
    
    // 初始化按钮状态
    ui.logout_btn.setEnabled(false);
    ui.start.setEnabled(false);
    
    // 检查脚本是否已经在运行，更新按钮文字
    let runningEngines = engines.all();
    let scriptName = "xf.js";
    for (let i = 0; i < runningEngines.length; i++) {
        if (runningEngines[i].getSource().toString().indexOf(scriptName) !== -1) {
            ui.start.text("停止脚本");
            break;
        }
    }
    
    // 如果有保存的卡密，显示在输入框中，但不自动登录（减少网络请求）
    if (savedCard) {
        toastLog("已加载保存的卡密，请点击登录按钮");
        // 如果需要自动登录，可以取消注释下面的代码：
        // setTimeout(() => {
        //     attemptLogin(savedCard);
        // }, 1000);
    }
    
    // 定期检查权限状态
    setInterval(() => {
        checkPermissions();
    }, 5000);
}

// 尝试登录（在后台线程中执行，避免阻塞UI线程）
function attemptLogin(card) {
    if (!card || card.trim() === "") {
        toastLog("请输入卡密");
        ui.run(() => {
            updateLoginStatus(false, "请输入卡密");
        });
        return;
    }

    // 设置处理状态
    isLoginProcessing = true;

    // 在UI线程显示登录中状态
    ui.run(() => {
        ui.login_status.text("登录中...");
        ui.login_status.setTextColor(colors.parseColor("blue"));
        ui.login_btn.setEnabled(false);
        ui.trial_btn.setEnabled(false);
        ui.logout_btn.setEnabled(false);  // 登录过程中禁用退出登录
    });

    // 启动后台线程处理网络请求
    threads.start(() => {
        try {
            let trimmedCard = card.trim();

            // 先设置卡密
            qcysdk.SetCard(trimmedCard);

            // 登录前尝试退出旧会话（若存在）
            if (files.isFile(tokenPath)) {
                token = files.read(tokenPath);
                if (token !== "") {
                    qcysdk.CardLogout(token);
                }
            } else {
                files.createWithDirs(tokenPath);
            }

            let login_ret = qcysdk.CardLogin();

            if (login_ret && login_ret.code === 0) {
                token = login_ret.result.token;
                files.write(tokenPath, token);
                saveCard(trimmedCard);

                // 在UI线程更新界面
                ui.run(() => {
                    isTrialMode = false;  // 设置为正常登录模式
                    updateLoginStatus(true, "登录成功", login_ret.result.expires);
                    ui.login_btn.setEnabled(true);
                    ui.trial_btn.setEnabled(true);
                });

                // 重置心跳监控时间并启动监控线程
                lastHeartbeatTime = Date.now();
                startHeartbeatMonitor();

                toastLog("登录成功，到期时间：" + login_ret.result.expires);
                
                // 登录成功后自动启动脚本
                setTimeout(() => {
                    startScript(true);  // 自动启动
                }, 1000);
            } else {
                let errorMessage = login_ret ? login_ret.message : "网络请求失败";
                ui.run(() => {
                    updateLoginStatus(false, errorMessage);
                    ui.login_btn.setEnabled(true);
                    ui.trial_btn.setEnabled(true);
                });
                toastLog(errorMessage);
            }
        } catch (error) {
            ui.run(() => {
                updateLoginStatus(false, "登录异常: " + error.message);
                ui.login_btn.setEnabled(true);
                ui.trial_btn.setEnabled(true);
            });
            toastLog("登录异常: " + error.message);
        }
    });
}

// 试用功能 - 使用专门的试用登录API
function attemptTrial() {
    // 检查是否正在处理中
    if (isTrialProcessing) {
        toastLog("正在试用中，请稍候...");
        return;
    }
    
    // 提示用户试用功能
    dialogs.confirm("试用说明", "每个设备仅可试用一次，如需购买或有不懂的可联系作者V：hy2567888", (confirmed) => {
        if (confirmed) {
            // 设置处理状态
            isTrialProcessing = true;
            
            // 在UI线程显示试用中状态
            ui.run(() => {
                ui.login_status.text("试用中...");
                ui.login_status.setTextColor(colors.parseColor("blue"));
                ui.login_btn.setEnabled(false);
                ui.trial_btn.setEnabled(false);
                ui.logout_btn.setEnabled(false);  // 试用过程中禁用退出登录
            });
            
            // 启动后台线程处理试用登录
            threads.start(() => {
                try {
                    // 直接调用试用登录API，不需要任何预处理
                    let trial_ret = qcysdk.TrialLogin();
                    console.log("trial_ret: ", trial_ret);
                    
                    if (trial_ret && trial_ret.code === 0) {
                        token = trial_ret.result.token;
                        
                        // 保存token到文件
                        if (!files.isFile(tokenPath)) {
                            files.createWithDirs(tokenPath);
                        }
                        files.write(tokenPath, token);
                        
                        // 在UI线程更新界面
                        ui.run(() => {
                            isTrialMode = true;  // 设置为试用模式
                            updateLoginStatus(true, "试用成功", trial_ret.result.expires);
                            ui.login_btn.setEnabled(true);
                            ui.trial_btn.setEnabled(true);
                        });
                        
                        // 重置心跳监控时间并启动监控线程
                        lastHeartbeatTime = Date.now();
                        startHeartbeatMonitor();
                        
                        toastLog("试用成功，到期时间：" + trial_ret.result.expires);
                        
                        // 试用成功后自动启动脚本
                        setTimeout(() => {
                            startScript(true);  // 自动启动
                        }, 1000);
                    } else {
                        let errorMessage = trial_ret ? trial_ret.message : "试用登录失败";
                        ui.run(() => {
                            updateLoginStatus(false, errorMessage);
                            ui.login_btn.setEnabled(true);
                            ui.trial_btn.setEnabled(true);
                        });
                        toastLog(errorMessage);
                    }
                } catch (error) {
                    ui.run(() => {
                        updateLoginStatus(false, "试用异常: " + error.message);
                        ui.login_btn.setEnabled(true);
                        ui.trial_btn.setEnabled(true);
                    });
                    toastLog("试用异常: " + error.message);
                }
            });
        }
    });
}

// 界面初始化
initializeUI();

// 登录按钮点击事件
ui.login_btn.click(() => {
    // 检查是否正在处理中
    if (isLoginProcessing) {
        toastLog("正在登录中，请稍候...");
        return;
    }
    
    // 检查点击间隔
    if (!checkButtonClickInterval('login')) {
        return;
    }
    
    // 更新点击信息
    updateButtonClickInfo('login');
    
    let card = ui.card.text();
    attemptLogin(card);
});

// 试用按钮点击事件
ui.trial_btn.click(() => {
    // 检查点击间隔
    if (!checkButtonClickInterval('trial')) {
        return;
    }
    
    // 更新点击信息
    updateButtonClickInfo('trial');
    
    attemptTrial();
});

// 退出登录按钮点击事件
ui.logout_btn.click(() => {
    if (!isLoggedIn || !token) {
        toastLog("当前未登录");
        return;
    }
    
    dialogs.confirm("确认退出", "确定要退出登录吗？", (confirmed) => {
        if (confirmed) {
            // 显示退出中状态
            ui.login_status.text("退出中...");
            ui.login_status.setTextColor(colors.parseColor("blue"));
            ui.logout_btn.setEnabled(false);
            
            threads.start(() => {
                try {
                    // 根据当前模式选择退出方式
                    if (isTrialMode) {
                        qcysdk.TrialLogout();
                    } else {
                        qcysdk.CardLogout(token);
                    }
                    token = "";
                    isTrialMode = false;  // 重置模式标记
                    ui.run(() => {
                        updateLoginStatus(false, "已退出登录");
                        toastLog("已退出登录");
                    });
                } catch (error) {
                    ui.run(() => {
                        updateLoginStatus(false, "退出登录失败");
                        toastLog("退出登录失败: " + error.message);
                    });
                }
            });
        }
    });
});

// 退出按钮点击事件
ui.exit_btn.click(() => {
    dialogs.confirm("确认", "确定要退出程序吗？", (confirmed) => {
        if (confirmed) {
            // 关闭悬浮窗
            if (floatingWindow) {
                floatingWindow.close();
            }
            // 退出登录
            if (isLoggedIn && token) {
                if (isTrialMode) {
                    qcysdk.TrialLogout();
                } else {
                    qcysdk.CardLogout(token);
                }
            }
            toastLog("程序已退出");
            exit();
        }
    });
});

// 清除数据按钮点击事件
ui.clear_data.click(() => {
    dialogs.confirm("确认", "确定要清除所有本地数据吗？", (confirmed) => {
        if (confirmed) {
            // 删除保存的文件
            if (files.exists(cardPath)) {
                files.remove(cardPath);
            }
            if (files.exists(tokenPath)) {
                files.remove(tokenPath);
            }
            // 重置界面
            ui.card.text("");
            updateLoginStatus(false, "未登录");
            toastLog("数据已清除");
        }
    });
});

// 检查更新按钮点击事件
ui.check_version.click(() => {
    toastLog("正在检查更新...");
    checkSoftwareVersionAndNotice();
});

// 启动脚本函数
function startScript(autoStart) {
    // 检查是否已登录
    if (!isLoggedIn) {
        if (!autoStart) {
            toastLog("请先登录");
        }
        return false;
    }
    
    // 检查权限
    if (!checkPermissions()) {
        if (autoStart) {
            toastLog("权限不足，无法自动启动脚本");
        } else {
            dialogs.confirm("权限不足", "请先开启无障碍权限和悬浮窗权限，是否现在去设置？", (confirmed) => {
                if (confirmed) {
                    // 打开无障碍设置
                    app.startActivity({
                        action: "android.settings.ACCESSIBILITY_SETTINGS"
                    });
                }
            });
        }
        return false;
    }
    
    // 检查脚本是否已经在运行
    let runningEngines = engines.all();
    let scriptName = "xf.js";
    for (let i = 0; i < runningEngines.length; i++) {
        if (runningEngines[i].getSource().toString().indexOf(scriptName) !== -1) {
            if (!autoStart) {
                toastLog("脚本已在运行中");
            }
            return false;
        }
    }
    
    // 启动xf.js脚本
    try {
        if (autoStart) {
            toastLog("登录成功，正在自动启动脚本...");
        } else {
            toastLog("正在启动脚本...");
        }
        let scriptPath = files.path("./xf.js");
        if (files.exists(scriptPath)) {
            engines.execScriptFile(scriptPath);
            toastLog(autoStart ? "脚本已自动启动" : "脚本已启动");
            
            // 更新按钮文字
            ui.run(() => {
                ui.start.text("停止脚本");
            });
            
            return true;
        } else {
            toastLog("未找到xf.js脚本文件");
            return false;
        }
    } catch (e) {
        toastLog("脚本启动失败: " + e);
        return false;
    }
}

//启动脚本点击事件
ui.start.click(() => {
    // 检查脚本是否已经在运行，如果在运行则停止
    let runningEngines = engines.all();
    let scriptName = "xf.js";
    let foundRunningScript = false;
    
    for (let i = 0; i < runningEngines.length; i++) {
        if (runningEngines[i].getSource().toString().indexOf(scriptName) !== -1) {
            foundRunningScript = true;
            dialogs.confirm("脚本控制", "检测到脚本正在运行，是否要停止当前脚本？", (confirmed) => {
                if (confirmed) {
                    runningEngines[i].forceStop();
                    toastLog("脚本已停止");
                    ui.start.text("启动脚本");
                }
            });
            break;
        }
    }
    
    // 如果没有找到运行中的脚本，则启动脚本
    if (!foundRunningScript) {
        if (startScript(false)) {  // 手动启动
            ui.start.text("停止脚本");
        }
    }
});

// 添加获取权限按钮点击事件
ui.permission_btn.click(()=>{
    // 若无障碍未开启，引导用户打开设置
    if(!auto.service){
        toast("请在列表中找到本应用，打开无障碍服务");
        app.startActivity({action:"android.settings.ACCESSIBILITY_SETTINGS"});
        return;
    }
    // 若悬浮窗权限未开启，请求权限
    if(!floaty.checkPermission()){
        toast("请允许悬浮窗权限");
        floaty.requestPermission();
    }
});

// 监听心跳失败事件
qcysdk.event.on("heartbeat_failed", function (hret) {
  log("心跳失败: " + hret.message);

  // 如果是到期或服务器主动失效，直接退出
  if (hret.code === 10210 || hret.code === 10250 || hret.code === 10407) {
      ui.run(() => toastLog(hret.message));
      if (floatingWindow) {
          floatingWindow.close();
      }
      // 根据模式选择退出方式
      if (isTrialMode) {
          qcysdk.TrialLogout();
      } else {
          qcysdk.CardLogout(token);
      }
      updateLoginStatus(false, "登录已失效");
      exit();
      return;
  }

  // 其它情况尝试重新登录
  if (isLoginAgain) {
      sleep(2000);
      let login_ret;
      
      // 根据当前模式选择重登方式
      if (isTrialMode) {
          login_ret = qcysdk.TrialLogin();
      } else {
          login_ret = qcysdk.CardLogin();
      }
      
      if (login_ret && login_ret.code == 0) {
        files.write(tokenPath, login_ret.result.token);
        log("重登成功");
      } else {
        toastLog(login_ret ? login_ret.message : "重登失败");  // 重登失败
        updateLoginStatus(false, "登录已失效");
      }
  }
});

// 当脚本正常或者异常退出时会触发exit事件
events.on("exit", function () {
  if (floatingWindow) {
    floatingWindow.close();
  }
  // 根据当前模式选择退出方式
  if (isTrialMode) {
    qcysdk.TrialLogout(); // 调用试用退出登录
  } else {
    qcysdk.CardLogout(token); // 调用卡密退出登录
  }
  log("结束运行");
});