/**
 * 健康检查 + 触发守护 + 亮屏追踪脚本
 * - 每60分钟执行健康检查（有问题才通知）
 * - 每30秒检查触发标志（用于 cron 任务触发 AutoJS）
 * - 每10秒检查亮屏状态，累计亮屏时间，超过30分钟提醒
 */

// ========== 配置 ==========
const CHECK_INTERVAL = 60 * 60 * 1000;  // 健康检查间隔 60分钟
const TRIGGER_CHECK_INTERVAL = 30 * 1000;  // 触发检查间隔 30秒
const SCREEN_CHECK_INTERVAL = 10 * 1000;  // 亮屏检查间隔 10秒
const MAX_RUN_TIME = 23 * 60 * 60 * 1000;  // 最大运行23小时
const TRIGGER_FLAG_FILE = "/storage/emulated/0/脚本/ai主动对话/trigger_flag.json";
const AUTOJS_SCRIPT_PATH = "/storage/emulated/0/脚本/ai主动对话/auto_find_me.js";
const SCREEN_DATA_FILE = "/storage/emulated/0/脚本/ai主动对话/screen_time_data.json";
const SCREEN_ON_THRESHOLD = 30 * 60;  // 亮屏阈值 30分钟（秒）

// ========== 主函数 ==========
function healthCheck() {
    console.log("=== 健康检查开始 === " + new Date().toLocaleString());
    
    var issues = [];  // 收集问题
    
    try {
        // 1. 检查系统时间是否正常
        const now = new Date();
        const year = now.getFullYear();
        if (year < 2024 || year > 2030) {
            console.error("系统时间异常:", now.toLocaleString());
            issues.push("系统时间异常: " + now.toLocaleString());
        }
        
        // 2. 检查存储空间
        const stat = files.getSdcardPath();
        console.log("SD卡路径:", stat);
        
        // 3. 检查关键进程心跳文件
        const heartbeatFiles = [
            { name: "看门狗", path: "/sdcard/OperitNotifications/watchdog_heartbeat.txt", maxAge: 120 },
            { name: "监控", path: "/sdcard/OperitNotifications/monitor_heartbeat.txt", maxAge: 180 }
        ];
        
        heartbeatFiles.forEach(function(item) {
            try {
                if (files.exists(item.path)) {
                    const content = files.read(item.path).trim();
                    const timestamp = parseInt(content);
                    const age = Math.floor((Date.now() - timestamp * 1000) / 1000);
                    if (age > item.maxAge) {
                        issues.push(item.name + "心跳超时(" + age + "秒)");
                    }
                }
            } catch (e) {
                issues.push(item.name + "心跳检查失败");
            }
        });
        
        // 4. 写入检查结果
        const resultFile = "/sdcard/脚本/ai主动对话/health_check_result.json";
        const result = {
            timestamp: Date.now(),
            time: now.toLocaleString(),
            status: issues.length === 0 ? "ok" : "warning",
            issues: issues
        };
        files.write(resultFile, JSON.stringify(result, null, 2));
        
        // 5. 只有发现问题时才触发 AI
        if (issues.length > 0) {
            console.log("⚠️ 发现问题:", issues.join(", "));
            
            // 写入告警信号
            const signalFile = "/sdcard/脚本/ai主动对话/reminder_signal.json";
            const signal = {
                type: "health_alert",
                timestamp: Date.now(),
                issues: issues,
                message: "健康检查发现" + issues.length + "个问题"
            };
            files.write(signalFile, JSON.stringify(signal, null, 2));
            
            // 写入触发消息
            const msgPath = "/storage/emulated/0/脚本/ai主动对话/auto_message.txt";
            files.write(msgPath, "[健康告警] 请查看提醒信号并告知我问题");
            
            // 触发 AI 通知
            try {
                const autoParamPath = "/storage/emulated/0/脚本/ai主动对话/auto_param.txt";
                files.write(autoParamPath, "5");  // 5秒后提醒
                console.log("已设置AI提醒参数");
                
                const autoScriptPath = "/storage/emulated/0/脚本/ai主动对话/auto_find_me.js";
                if (files.exists(autoScriptPath)) {
                    engines.execScriptFile(autoScriptPath);
                    console.log("已触发 AI 告警通知");
                }
            } catch (e) {
                console.log("触发 AI 失败:", e.message);
            }
            
            toast("⚠️ 健康检查发现问题");
        } else {
            console.log("✅ 健康检查正常");
            toast("✅ 健康检查正常 " + now.toLocaleTimeString());
        }
        
    } catch (e) {
        console.error("健康检查出错:", e);
        toast("❌ 健康检查出错: " + e.message);
    }
}

// ========== 启动 ==========
console.log("健康检查脚本启动");
toast("🏥 健康检查服务启动，每60分钟执行一次");

// 立即执行一次
healthCheck();

// 设置定时器，每60分钟执行一次
const intervalId = setInterval(healthCheck, CHECK_INTERVAL);

// 检查日期变更，每天0点自动重启（确保日期重置正确）
let lastDate = new Date().toISOString().split('T')[0];
setInterval(() => {
    const currentDate = new Date().toISOString().split('T')[0];
    if (currentDate !== lastDate) {
        console.log("📅 检测到日期变更，自动重启...");
        toast("📅 日期变更，重启健康检查服务");
        
        clearInterval(intervalId);
        
        try {
            engines.execScriptFile("/storage/emulated/0/脚本/ai主动对话/health_check_interval.js");
            console.log("✅ 已启动新实例");
        } catch (e) {
            console.error("自动重启失败:", e.message);
        }
        
        exit();
    }
}, 60 * 1000);  // 每分钟检查一次日期

// 设置最大运行时间，到期后自动重启接力
setTimeout(() => {
    console.log("达到最大运行时间，准备重启接力...");
    clearInterval(intervalId);
    toast("🔄 健康检查服务重启接力中...");
    
    // 自动重启自己
    try {
        engines.execScriptFile("/storage/emulated/0/脚本/ai主动对话/health_check_interval.js");
        console.log("✅ 已启动新实例");
    } catch (e) {
        console.error("自动重启失败:", e.message);
        toast("❌ 自动重启失败，请手动启动");
    }
    
    exit();
}, MAX_RUN_TIME);

// 保持脚本运行
setInterval(() => {
    // 每10分钟输出一次心跳日志
    console.log("健康检查服务运行中，下次检查时间:", 
        new Date(Date.now() + CHECK_INTERVAL).toLocaleTimeString());
}, 10 * 60 * 1000);

// ========== 触发守护函数 ==========
function checkTrigger() {
    try {
        if (!files.exists(TRIGGER_FLAG_FILE)) {
            return;
        }
        
        const content = files.read(TRIGGER_FLAG_FILE).trim();
        if (!content) {
            return;
        }
        
        const flag = JSON.parse(content);
        const now = Date.now();
        
        // 检查是否过期（超过5分钟的触发请求视为过期）
        if (flag.timestamp && (now - flag.timestamp > 5 * 60 * 1000)) {
            console.log("触发请求已过期，清除:", flag.action);
            files.remove(TRIGGER_FLAG_FILE);
            return;
        }
        
        console.log("🔔 发现触发请求:", flag.action, flag.message || "");
        toast("🔔 执行触发: " + (flag.message || flag.action));
        
        // 先清除标志，避免重复执行
        files.remove(TRIGGER_FLAG_FILE);
        
        // 执行 AutoJS 脚本
        if (files.exists(AUTOJS_SCRIPT_PATH)) {
            engines.execScriptFile(AUTOJS_SCRIPT_PATH);
            console.log("✅ 已执行:", AUTOJS_SCRIPT_PATH);
        }
        
    } catch (e) {
        console.error("检查触发失败:", e.message);
    }
}

// 启动触发守护
console.log("触发守护启动，每30秒检查一次");
setInterval(checkTrigger, TRIGGER_CHECK_INTERVAL);

// 立即检查一次
checkTrigger();

// ========== 亮屏追踪函数 ==========
function checkScreenTime() {
    try {
        const isScreenOn = device.isScreenOn();
        const now = Date.now();
        
        // 读取当前数据
        let data = readScreenData();
        
        // 检查日期变更，每天重置
        const today = new Date().toISOString().split('T')[0];
        if (data.todayDate !== today) {
            console.log("📅 日期变更，重置亮屏时间");
            data = {
                totalScreenOnTime: 0,
                lastScreenOnTime: null,
                lastScreenOffTime: null,
                lastCheckTime: null,
                lastScreenStatus: "unknown",
                reminderSent: false,
                lastReminderTime: null,
                todayDate: today
            };
        }
        
        // 计算并累计亮屏时间
        if (data.lastScreenOnTime) {
            var elapsed = Math.floor((now - data.lastScreenOnTime) / 1000);
            data.totalScreenOnTime += elapsed;
        }
        
        if (isScreenOn) {
            // 屏幕亮着 - 更新状态
            data.lastScreenOnTime = now;
            data.lastScreenOffTime = null;
            
            // 检查是否超过阈值
            if (data.totalScreenOnTime >= SCREEN_ON_THRESHOLD && !data.reminderSent) {
                console.log("⏰ 亮屏时间超过阈值:", formatScreenTime(data.totalScreenOnTime));
                
                // 触发提醒
                triggerScreenReminder(data.totalScreenOnTime);
                data.reminderSent = true;
                data.lastReminderTime = now;
            }
            
            // 提醒后15分钟内不再提醒
            if (data.reminderSent && data.lastReminderTime) {
                var sinceReminder = (now - data.lastReminderTime) / 1000;
                if (sinceReminder >= 15 * 60) {
                    data.reminderSent = false;  // 重置，允许再次提醒
                }
            }
            
        } else {
            // 屏幕熄灭 - 停止累计
            data.lastScreenOnTime = null;
            data.lastScreenOffTime = now;
        }
        
        // 记录本次检查时间
        data.lastCheckTime = now;
        data.lastScreenStatus = isScreenOn ? "on" : "off";
        
        // 保存数据
        saveScreenData(data);
        
    } catch (e) {
        console.error("检查屏幕状态失败:", e.message);
    }
}

function readScreenData() {
    try {
        if (files.exists(SCREEN_DATA_FILE)) {
            const content = files.read(SCREEN_DATA_FILE);
            return JSON.parse(content);
        }
    } catch (e) {
        console.error("读取亮屏数据失败:", e.message);
    }
    
    return {
        totalScreenOnTime: 0,
        lastScreenOnTime: null,
        lastScreenOffTime: null,
        lastCheckTime: null,
        lastScreenStatus: "unknown",
        reminderSent: false,
        lastReminderTime: null,
        todayDate: new Date().toISOString().split('T')[0]
    };
}

function saveScreenData(data) {
    try {
        files.write(SCREEN_DATA_FILE, JSON.stringify(data, null, 2));
    } catch (e) {
        console.error("保存亮屏数据失败:", e.message);
    }
}

function formatScreenTime(seconds) {
    const hours = Math.floor(seconds / 3600);
    const minutes = Math.floor((seconds % 3600) / 60);
    const secs = seconds % 60;
    
    if (hours > 0) {
        return hours + "h" + minutes + "m";
    } else if (minutes > 0) {
        return minutes + "m" + secs + "s";
    } else {
        return secs + "s";
    }
}

function triggerScreenReminder(totalScreenOnTime) {
    console.log("🔔 触发亮屏提醒");
    toast("⏰ 亮屏时间已超过30分钟");
    
    // 写入信号文件
    const signalData = {
        type: "screen_time_reminder",
        trigger_time: new Date().toISOString(),
        total_screen_on_time: totalScreenOnTime,
        formatted_time: formatScreenTime(totalScreenOnTime),
        message: "亮屏时间已超过30分钟"
    };
    
    const signalFile = "/storage/emulated/0/脚本/ai主动对话/reminder_signal.json";
    files.write(signalFile, JSON.stringify(signalData, null, 2));
    
    // 写入触发消息
    const msgFile = "/storage/emulated/0/脚本/ai主动对话/auto_message.txt";
    files.write(msgFile, "[亮屏提醒] 请查看提醒信号并提醒我休息一下");
    
    // 写入延迟参数
    const paramFile = "/storage/emulated/0/脚本/ai主动对话/auto_param.txt";
    files.write(paramFile, "5");
    
    // 启动 AutoJS 主动对话脚本
    if (files.exists(AUTOJS_SCRIPT_PATH)) {
        engines.execScriptFile(AUTOJS_SCRIPT_PATH);
        console.log("✅ 已触发亮屏提醒脚本");
    }
}

// 启动亮屏追踪
console.log("亮屏追踪启动，每10秒检查一次，阈值30分钟");
checkScreenTime();  // 立即检查一次
setInterval(checkScreenTime, SCREEN_CHECK_INTERVAL);

console.log("=== 所有服务已启动：健康检查 + 触发守护 + 亮屏追踪 ===");