package com.autotreajs.cxx.ui.screen

/**
 * 代码片段/模板系统
 * 提供常用自动化脚本模板
 *
 * 注意：API 默认主线程同步调用，按脚本顺序执行。
 * shell/auto/images/models 等重操作异步执行但脚本层面仍是同步等待。
 */
object CodeSnippets {

    data class Snippet(
        val name: String,
        val description: String,
        val code: String,
        val category: String
    )

    val allSnippets: List<Snippet> by lazy {
        listOf(
            // ============ 基础模板 ============
            Snippet(
                "空脚本模板",
                "带有基本结构的空脚本",
                """// TreaJs 脚本 - 同步执行模式
console.log("Hello, TreaJs!");
toast("脚本已启动");

try {
    // 在这里编写你的自动化逻辑
    // click("按钮");
    // sleep(1000);
} catch (e) {
    console.error("错误: " + e.message);
}
""",
                "基础"
            ),
            Snippet(
                "主函数模板",
                "带有主函数的模板",
                """// 主函数模板 - 同步模式
function main() {
    console.log("脚本开始执行");
    sleep(500);

    try {
        run();
    } catch (e) {
        console.error("执行错误: " + e.message);
        toast("执行失败");
    }

    console.log("脚本执行完毕");
}

function run() {
    // 在这里写你的自动化逻辑
    toast("Hello World");
}

main();
""",
                "基础"
            ),
            Snippet(
                "循环执行模板",
                "按条件循环执行的脚本结构",
                """// 循环执行模板
let running = true;
let count = 0;
const maxCount = 100;

function main() {
    console.log("开始循环执行");

    while (running && count < maxCount) {
        try {
            console.log("第 " + (count + 1) + " 次执行");
            doAction();
        } catch (e) {
            console.error("执行异常: " + e.message);
        }
        count++;
        sleep(1000);
    }

    console.log("循环结束，共执行 " + count + " 次");
    toast("脚本已停止");
}

function doAction() {
    // 每次循环要执行的操作
    // click("按钮");
    // swipe(100, 500, 800, 500, 300);
}

function stop() {
    running = false;
    console.log("收到停止信号");
}

main();
""",
                "基础"
            ),

            // ============ 自动化操作 ============
            Snippet(
                "点击操作示例",
                "文本点击、坐标点击、长按等操作",
                """// 点击操作示例
function main() {
    // 按文本点击
    // click("确定");

    // 按坐标点击
    // click(500, 800);

    // 长按
    // longClick(500, 800);

    // 滑动操作
    // swipe(500, 1500, 500, 500, 300);

    // 等待元素出现后点击
    // waitAndClick("下一步", 5000);

    toast("点击示例脚本");
    console.log("请在代码中取消注释需要的操作");
}

function waitAndClick(text, timeout) {
    timeout = timeout || 5000;
    let start = Date.now();
    while (Date.now() - start < timeout) {
        if (click(text)) {
            console.log("已点击: " + text);
            return true;
        }
        sleep(200);
    }
    console.warn("等待超时，未找到: " + text);
    return false;
}

main();
""",
                "自动化"
            ),
            Snippet(
                "按键操作示例",
                "Home、返回等系统按键操作",
                """// 按键操作示例
function main() {
    console.log("按键操作示例");

    sleep(1000);

    // 返回键
    // back();

    // Home 键
    // home();

    // 最近应用
    // recents();

    toast("请在代码中取消注释需要的操作");
}

main();
""",
                "自动化"
            ),
            Snippet(
                "应用启动示例",
                "启动应用、打开应用设置",
                """// 应用启动示例
function main() {
    console.log("应用操作示例");

    // 启动应用（使用包名）
    // launchApp("com.android.settings");

    // 打开应用设置页
    // openAppSetting("com.android.settings");

    // 获取当前应用包名
    // let pkg = currentPackage();
    // console.log("当前应用: " + pkg);

    toast("请在代码中取消注释需要的操作");
}

main();
""",
                "自动化"
            ),
            Snippet(
                "输入文本示例",
                "输入文本操作",
                """// 输入文本示例
function main() {
    console.log("文本输入示例");

    // 在焦点输入框输入文本
    // inputText("Hello World");

    // 先点击输入框，再输入
    // click("请输入");
    // sleep(300);
    // inputText("测试文本");

    toast("请在代码中取消注释需要的操作");
}

main();
""",
                "自动化"
            ),

            // ============ Shell 命令 ============
            Snippet(
                "Shell 命令示例",
                "执行 shell 命令、获取输出",
                """// Shell 命令示例
function main() {
    console.log("Shell 命令示例");

    // 执行命令（异步执行，同步等待结果）
    // let result = exec("ls /sdcard/");
    // console.log(result);

    // 判断 root 权限
    // if (isRootAvailable()) {
    //     console.log("有 Root 权限");
    // } else {
    //     console.log("无 Root 权限");
    // }

    // input 模拟按键
    // exec("input keyevent 3");  // Home
    // exec("input keyevent 4");  // 返回

    // 模拟触摸
    // exec("input tap 500 500");
    // exec("input swipe 500 1500 500 500 300");

    toast("请在代码中取消注释需要的操作");
}

main();
""",
                "Shell"
            ),
            Snippet(
                "设备信息获取",
                "获取屏幕尺寸、设备信息、系统版本",
                """// 设备信息获取
function main() {
    // 屏幕尺寸
    let width = device.width();
    let height = device.height();
    console.log("屏幕尺寸: " + width + " x " + height);

    // 设备信息（一次性获取所有字段）
    let info = device.info();
    console.log("系统版本: " + JSON.stringify(info));
    console.log("设备品牌: " + device.brand());
    console.log("设备型号: " + device.model());

    // 屏幕中心
    let cx = width / 2;
    let cy = height / 2;
    console.log("屏幕中心: (" + cx + ", " + cy + ")");

    toast("设备信息已输出到控制台");
}

main();
""",
                "系统"
            ),

            // ============ 文件操作 ============
            Snippet(
                "文件操作示例",
                "读写文件、目录操作",
                """// 文件操作示例
function main() {
    const testDir = "/sdcard/TreaJs/";
    const testFile = testDir + "test.txt";

    // 确保目录存在
    // mkdirs(testDir);

    // 写入文件
    // writeFile(testFile, "Hello TreaJs!\\n" + new Date().toString());
    // console.log("已写入: " + testFile);

    // 读取文件
    // let content = readFile(testFile);
    // console.log("文件内容: " + content);

    // 判断文件是否存在
    // if (exists(testFile)) {
    //     console.log("文件存在");
    // }

    // 列出目录
    // let list = listDir(testDir);
    // console.log("目录内容: " + JSON.stringify(list));

    // 删除文件
    // removeFile(testFile);
    // console.log("已删除测试文件");

    toast("请在代码中取消注释需要的操作");
}

main();
""",
                "文件"
            ),

            // ============ 悬浮窗 ============
            Snippet(
                "悬浮窗控制",
                "显示/隐藏悬浮窗",
                """// 悬浮窗控制示例
function main() {
    console.log("悬浮窗操作示例");

    // 显示悬浮菜单
    // floaty.show();

    // 隐藏悬浮菜单
    // floaty.hide();

    // 显示后延迟关闭
    // floaty.show();
    // sleep(3000);
    // floaty.hide();

    toast("请在代码中取消注释需要的操作");
}

main();
""",
                "悬浮窗"
            ),

            // ============ 等待 ============
            Snippet(
                "等待与延迟",
                "sleep、等待条件、超时控制",
                """// 等待与延迟示例
function main() {
    console.log("开始执行");

    // 简单延迟
    console.log("等待 1 秒...");
    sleep(1000);

    // 等待条件满足
    console.log("等待控件出现...");
    // let found = waitFor("确定", 5000);
    // console.log("等待结果: " + found);

    toast("等待示例完成");
}

main();
""",
                "系统"
            ),

            // ============ 网络请求 ============
            Snippet(
                "HTTP 请求示例",
                "Node.js 原生 http/https 模块示例",
                """// HTTP 请求示例 (Node.js 原生)
const https = require('https');

async function main() {
    console.log("网络请求示例");

    try {
        const data = await httpGet("https://httpbin.org/get");
        console.log("GET 响应: " + data);
    } catch (e) {
        console.error("请求失败: " + e.message);
    }

    toast("网络请求完成");
}

function httpGet(url) {
    return new Promise((resolve, reject) => {
        const lib = url.startsWith('https') ? https : require('http');
        lib.get(url, (res) => {
            let body = '';
            res.on('data', chunk => body += chunk);
            res.on('end', () => resolve(body));
        }).on('error', reject);
    });
}

main();
""",
                "网络"
            ),

            // ============ 综合示例 ============
            Snippet(
                "综合自动化示例",
                "完整的自动化流程：打开应用 + 点击操作",
                """// 综合自动化示例
function main() {
    console.log("=== 综合自动化示例 ===");

    // 1. 获取设备信息
    console.log("设备: " + device.brand() + " " + device.model());
    console.log("屏幕: " + device.width() + "x" + device.height());

    // 2. 启动目标应用
    // launchApp("com.android.settings");
    // sleep(2000);

    // 3. 执行自动化操作
    // click("WLAN");
    // sleep(500);

    // 4. 返回
    // back();
    // sleep(300);

    toast("综合示例完成");
    console.log("=== 脚本结束 ===");
}

main();
""",
                "综合"
            ),
        )
    }
}
