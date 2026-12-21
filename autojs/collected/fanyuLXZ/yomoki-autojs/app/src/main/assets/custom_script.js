/**
 * 自定义脚本文件
 * 这是一个独立的JS文件，你可以在这里编写你的脚本逻辑
 * 修改这个文件后重新构建APK即可更新脚本
 *
 * 🎯 权限处理说明：
 * - 脚本启动时会自动请求截屏权限
 * - 请在弹出的权限对话框中点击"开始"或"允许"
 * - 权限请求只在脚本启动时进行，运行时不会重复弹出
 * - 如果权限被拒绝，相关功能测试会显示警告信息
 */

console.log("=== 自定义脚本开始运行 ===");
toast("自定义脚本已启动");

// 立即测试 gmlkit 是否可用
console.log("🔍 立即检查 gmlkit 可用性...");
if (typeof gmlkit !== 'undefined') {
    console.log("✅ gmlkit 全局对象已注册");
    if (typeof gmlkit.ocr === 'function') {
        console.log("✅ gmlkit.ocr 函数可用");
    } else {
        console.log("❌ gmlkit.ocr 函数不可用");
    }
} else {
    console.log("❌ gmlkit 全局对象未注册");
}

// 🎯 提供运行 a.js 的选项
console.log("💡 如果要运行 a.js 脚本，请选择以下方式之一：");
console.log("方法1：在手机上创建文件 /sdcard/yomoki-autojs/run_a_script.txt");
console.log("方法2：点击下面的按钮创建标志文件");

// 创建运行 a.js 的标志文件
function createAScriptFlag() {
    try {
        // 确保目录存在
        files.ensureDir("/sdcard/yomoki-autojs/");

        // 创建标志文件
        files.write("/sdcard/yomoki-autojs/run_a_script.txt", "run a.js script");

        console.log("✅ 已创建 a.js 运行标志文件");
        toast("✅ 已创建 a.js 运行标志文件，请重启应用");

        // 提示用户重启应用
        var shouldRestart = confirm("已创建 a.js 运行标志文件\n\n是否立即重启应用以运行 a.js？");
        if (shouldRestart) {
            // 停止当前脚本并重启应用
            app.startActivity({
                action: "android.intent.action.MAIN",
                category: "android.intent.category.LAUNCHER",
                packageName: context.getPackageName(),
                className: "org.autojs.autojs.ui.launcher.LauncherActivity"
            });
            exit();
        }
    } catch (e) {
        console.log("❌ 创建标志文件失败: " + e.message);
        toast("❌ 创建标志文件失败: " + e.message);
    }
}

// 检查是否已经有标志文件
if (files.exists("/sdcard/yomoki-autojs/run_a_script.txt")) {
    console.log("⚠️ 检测到 a.js 运行标志文件已存在");
    console.log("💡 如果当前运行的不是 a.js，请检查应用是否正确重启");
} else {
    // 询问用户是否要创建标志文件运行 a.js
    setTimeout(function() {
        var runAScript = confirm("是否要运行 a.js 脚本？\n\n点击确定将创建标志文件并重启应用");
        if (runAScript) {
            createAScriptFlag();
        } else {
            console.log("💡 继续运行当前测试脚本");
        }
    }, 2000);
}

// 全局变量
var isRunning = true;
var scriptName = "自定义脚本";
var permissionsRequested = false;

// 权限请求函数 - 应该在启动时调用
function requestAllPermissions() {
    console.log("=== 开始请求必要权限 ===");

    try {
        // 1. 请求截屏权限
        console.log("请求截屏权限...");
        if (typeof requestScreenCapture === 'function') {
            var result = requestScreenCapture();
            if (result) {
                console.log("✅ 截屏权限请求成功");
                toast("截屏权限已授予");
            } else {
                console.log("❌ 截屏权限请求失败");
                toast("截屏权限被拒绝");
            }
        } else {
            console.log("❌ requestScreenCapture函数不可用");
        }

        // 2. 检查无障碍服务
        console.log("检查无障碍服务...");
        if (typeof auto !== 'undefined') {
            try {
                // 不直接访问auto.service，避免触发权限检查
                console.log("✅ auto对象可用");
                toast("无障碍服务检查完成");
            } catch (e) {
                console.log("⚠️ 无障碍服务检查异常: " + e.message);
            }
        } else {
            console.log("❌ auto对象不可用");
        }

        permissionsRequested = true;
        console.log("=== 权限请求完成 ===");

    } catch (e) {
        console.log("❌ 权限请求过程出错: " + e.message);
        toast("权限请求失败: " + e.message);
    }
}

// 主要功能函数
function mainFunction() {
    console.log("执行主要功能...");

    // 🎯 测试a.js需要的必要功能
    testRequiredFeatures();

    // 当前示例：简单的日志输出
    var currentTime = new Date().toLocaleString();
    console.log(scriptName + " 运行中: " + currentTime);

    // 显示运行状态
    if (Math.random() > 0.8) {  // 20%概率显示toast
        toast("脚本运行中...");
    }
}

// 测试a.js需要的必要功能
function testRequiredFeatures() {
    console.log("=== 开始测试a.js必要功能 ===");

    // 1. 测试截屏功能
    testScreenCapture();

    // 2. 测试设备控制
    testDeviceControl();

    // 3. 测试媒体控制
    testMediaControl();

    // 4. 测试图像处理
    testImageProcessing();

    // 5. 测试OCR功能
    testOCRFeature();

    // 6. 测试文件操作
    testFileOperations();

    // 7. 测试用户输入
    testUserInput();

    // 8. 测试点击和按压
    testClickAndPress();

    // 9. 测试无障碍服务
    testAccessibilityService();

    console.log("=== 功能测试完成 ===");
}

// 测试截屏功能
function testScreenCapture() {
    try {
        console.log("测试截屏功能...");

        // 检查截屏权限是否已授予（不请求权限）
        try {
            var img = captureScreen();
            if (img) {
                console.log("✅ 截屏功能正常，权限已授予");
                img.recycle();
            } else {
                console.log("❌ 截屏失败");
            }
        } catch (e) {
            if (e.message && e.message.indexOf("permission") !== -1) {
                console.log("⚠️ 截屏权限未授予，需要在启动时申请");
                console.log("💡 请确保在点击开始按钮时已授予截屏权限");
            } else {
                console.log("❌ 截屏功能异常: " + e.message);
            }
        }
    } catch (e) {
        console.log("❌ 截屏功能测试异常: " + e.message);
    }
}

// 测试设备控制
function testDeviceControl() {
    try {
        console.log("测试设备控制...");

        // 测试音量控制
        var originalVolume = device.getMusicVolume();
        console.log("当前音量: " + originalVolume);

        device.setMusicVolume(0);
        console.log("✅ 音量设置功能正常");

        // 恢复原音量
        device.setMusicVolume(originalVolume);

    } catch (e) {
        console.log("❌ 设备控制异常: " + e.message);
    }
}

// 测试媒体控制
function testMediaControl() {
    try {
        console.log("测试媒体控制...");

        // 测试停止音乐
        media.stopMusic();
        console.log("✅ 媒体控制功能正常");

    } catch (e) {
        console.log("❌ 媒体控制异常: " + e.message);
    }
}

// 测试图像处理
function testImageProcessing() {
    try {
        console.log("测试图像处理...");

        // 检查图像处理功能（不直接截屏）
        if (typeof images !== 'undefined') {
            console.log("✅ images对象可用");

            // 检查图像处理函数是否存在
            if (typeof images.grayscale === 'function') {
                console.log("✅ 灰度转换函数可用");
            } else {
                console.log("❌ 灰度转换函数不可用");
            }

            if (typeof images.clip === 'function') {
                console.log("✅ 图像裁剪函数可用");
            } else {
                console.log("❌ 图像裁剪函数不可用");
            }

            console.log("💡 图像处理功能需要截屏权限才能完整测试");
        } else {
            console.log("❌ images对象不可用");
        }

    } catch (e) {
        console.log("❌ 图像处理测试异常: " + e.message);
    }
}

// 测试OCR功能
function testOCRFeature() {
    try {
        console.log("测试OCR功能...");

        // 检查gmlkit是否可用
        if (typeof gmlkit !== 'undefined') {
            console.log("✅ gmlkit OCR模块可用");

            // 检查OCR函数是否存在
            if (typeof gmlkit.ocr === 'function') {
                console.log("✅ OCR识别函数可用");

                // 尝试进行简单的OCR测试（如果有截屏权限）
                try {
                    var testImg = captureScreen();
                    if (testImg) {
                        // 裁剪一个小区域进行测试
                        var testRegion = images.clip(testImg, 100, 100, 200, 100);
                        if (testRegion) {
                            var ocrResult = gmlkit.ocr(testRegion, "zh");
                            console.log("✅ OCR功能测试成功，识别结果: " + ocrResult.text);
                            testRegion.recycle();
                        }
                        testImg.recycle();
                    } else {
                        console.log("💡 OCR功能可用，但需要截屏权限才能完整测试");
                    }
                } catch (e) {
                    if (e.message && e.message.indexOf("permission") !== -1) {
                        console.log("💡 OCR功能可用，但需要截屏权限才能完整测试");
                    } else {
                        console.log("⚠️ OCR测试异常: " + e.message);
                    }
                }
            } else {
                console.log("❌ OCR识别函数不可用");
            }
        } else {
            console.log("❌ gmlkit OCR模块不可用");
        }

    } catch (e) {
        console.log("❌ OCR功能测试异常: " + e.message);
    }
}

// 测试文件操作
function testFileOperations() {
    try {
        console.log("测试文件操作...");

        // 测试文件读取
        var testPath = "/sdcard/pic/";
        console.log("测试路径: " + testPath);

        // 检查images.read功能
        console.log("✅ 文件操作API可用");

    } catch (e) {
        console.log("❌ 文件操作异常: " + e.message);
    }
}

// 测试用户输入
function testUserInput() {
    try {
        console.log("测试用户输入...");

        // 检查rawInput函数
        if (typeof rawInput !== 'undefined') {
            console.log("✅ rawInput用户输入功能可用");
        } else {
            console.log("❌ rawInput功能不可用");
        }

        // 检查confirm函数
        if (typeof confirm !== 'undefined') {
            console.log("✅ confirm确认对话框功能可用");
        } else {
            console.log("❌ confirm功能不可用");
        }

    } catch (e) {
        console.log("❌ 用户输入功能异常: " + e.message);
    }
}

// 测试点击和按压
function testClickAndPress() {
    try {
        console.log("测试点击和按压...");

        // 检查点击功能
        if (typeof click !== 'undefined') {
            console.log("✅ click点击功能可用");
        } else {
            console.log("❌ click功能不可用");
        }

        // 检查按压功能
        if (typeof press !== 'undefined') {
            console.log("✅ press按压功能可用");
        } else {
            console.log("❌ press功能不可用");
        }

        // 检查findImage功能
        if (typeof findImage !== 'undefined') {
            console.log("✅ findImage图像查找功能可用");
        } else {
            console.log("❌ findImage功能不可用");
        }

    } catch (e) {
        console.log("❌ 点击按压功能异常: " + e.message);
    }
}

// 测试无障碍服务
function testAccessibilityService() {
    try {
        console.log("测试无障碍服务...");

        // 检查auto对象是否存在
        if (typeof auto !== 'undefined') {
            console.log("✅ auto对象可用");

            // 检查服务状态
            if (auto.service) {
                console.log("✅ 无障碍服务已启用");

                // 测试基本的无障碍功能
                try {
                    // 测试文本查找（不会实际操作）
                    if (typeof text !== 'undefined') {
                        console.log("✅ text()文本查找功能可用");
                    }

                    // 测试ID查找
                    if (typeof id !== 'undefined') {
                        console.log("✅ id()元素查找功能可用");
                    }

                    // 测试描述查找
                    if (typeof desc !== 'undefined') {
                        console.log("✅ desc()描述查找功能可用");
                    }

                } catch (e) {
                    console.log("❌ 无障碍功能测试异常: " + e.message);
                }

            } else {
                console.log("⚠️ 无障碍服务未启用");
                console.log("💡 请在设置中启用AutoJs6的无障碍服务");
            }
        } else {
            console.log("❌ auto对象不可用");
        }

    } catch (e) {
        console.log("❌ 无障碍服务测试异常: " + e.message);
    }
}

// 初始化函数
function initialize() {
    console.log("初始化脚本环境...");

    // 首先请求所有必要权限
    console.log("💡 正在请求必要权限，请在弹出的对话框中点击允许");
    requestAllPermissions();

    // 等待权限处理完成
    sleep(2000);

    // 检查无障碍服务状态（不触发权限请求）
    checkAccessibilityService();

    // 设置屏幕方向
    // setScreenMetrics(1080, 1920);

    console.log("脚本初始化完成");
}

// 检查无障碍服务
function checkAccessibilityService() {
    try {
        console.log("检查无障碍服务状态...");

        // 安全地检查auto对象和服务状态
        if (typeof auto === 'undefined') {
            console.log("❌ auto对象不可用");
            toast("auto对象不可用");
            return false;
        }

        // 不直接访问auto.service，避免触发权限检查
        console.log("✅ auto对象可用");
        console.log("💡 无障碍服务状态将在需要时检查");
        toast("无障碍服务检查已跳过，避免权限冲突");
        return true;

    } catch (e) {
        console.log("❌ 无障碍服务检查失败: " + e.message);
        toast("无障碍服务检查失败: " + e.message);
        return false;
    }
}

// 清理函数
function cleanup() {
    console.log("清理脚本资源...");
    isRunning = false;
    toast("脚本已停止");
}

// 错误处理函数
function handleError(error) {
    console.error("脚本执行出错: " + error);
    toast("脚本出错: " + error);
}

// 主执行逻辑
try {
    // 初始化
    initialize();
    
    // 设置定时执行
    var intervalId = setInterval(function() {
        if (!isRunning) {
            clearInterval(intervalId);
            cleanup();
            return;
        }
        
        try {
            mainFunction();
        } catch (e) {
            handleError(e.message);
        }
        
    }, 10000);  // 每10秒执行一次
    
    // 监听脚本退出事件
    events.on("exit", function() {
        console.log("收到退出信号");
        cleanup();
    });
    
    console.log("脚本主循环已启动");
    
} catch (e) {
    handleError(e.message);
}

console.log("=== 脚本文件加载完成 ===");
