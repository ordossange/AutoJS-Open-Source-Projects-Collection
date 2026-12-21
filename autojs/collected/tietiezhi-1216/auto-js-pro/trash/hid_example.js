/**
 * HID示例脚本 - 展示如何使用HID库进行键盘和鼠标操作
 * 本示例展示了HID库的主要功能，包括设备连接、键盘输入和鼠标控制
 */

// 引入HID库
var Hid = require("../main/modules");

// 创建HID实例，可以指定默认延迟时间（毫秒），不指定则默认为1000ms
// 参数: delay - 操作之间的默认延迟时间（毫秒）
const hid = new Hid(500); // 设置默认延迟为500ms

/**
 * 第一部分: 环境初始化和设备连接
 */
console.log("=== 初始化HID环境 ===");
// 初始化环境，必须在使用其他功能前调用
hid.envInit();

console.log("=== 连接HID设备 ===");
// 连接设备，返回this以支持链式调用
hid.deviceConnect(1000); // 连接后等待1000ms

// 检查设备连接状态
var isConnected = hid.deviceState();
console.log("设备连接状态:", isConnected ? "已连接" : "未连接");

/**
 * 第二部分: 键盘操作示例
 */
console.log("\n=== 键盘操作示例 ===");

// 示例1: 基本文本输入
console.log("1. 基本文本输入");
// keyboardWrite: 模拟键盘输入文本
hid.keyboardWrite("Hello World", 500);

// 示例2: 系统按键操作
console.log("2. 系统按键操作");
// 模拟按下Home键
hid.keyboardHome(300);
// 模拟按下Back键
hid.keyboardBack(300);
// 模拟显示最近任务
hid.keyboardRecent(300);

// 示例3: 回车键操作
console.log("3. 回车键操作");
hid.keyboardEnter(300);

// 示例4: 复制粘贴操作
console.log("4. 复制粘贴操作");
// 复制操作
hid.keyboardCopy(300);
// 粘贴操作
hid.keyboardPaste(300);

// 示例5: 按键操作
console.log("5. 按键操作");
// 按下特定键 (可以使用键码或键名)
hid.keyboardPress("a", 300); // 按下A键

/**
 * 第三部分: 鼠标操作示例
 */
console.log("\n=== 鼠标操作示例 ===");

// 示例1: 鼠标点击
console.log("1. 鼠标点击");
// mouseClick: 在指定坐标点击鼠标
// 参数: x, y - 点击位置的坐标, d - 操作后的延迟时间
hid.mouseClick(500, 500, 300);

// 示例2: 鼠标按下和释放
console.log("2. 鼠标按下和释放");
// mouseDown: 在指定坐标按下鼠标
hid.mouseDown(600, 600, 300);
// mouseUp: 释放鼠标
hid.mouseUp(300);

// 示例3: 鼠标移动
console.log("3. 鼠标移动");
// mouseMove: 将鼠标移动到指定坐标
hid.mouseMove(700, 700, 300);

// 示例4: 鼠标滑动
console.log("4. 鼠标滑动");
// mouseSwipe: 从一个坐标滑动到另一个坐标
// 参数: x1, y1 - 起始坐标, x2, y2 - 结束坐标, d - 操作后的延迟时间
hid.mouseSwipe(200, 500, 800, 500, 500);

// 示例5: 分步滑动 (更平滑的滑动效果)
console.log("5. 分步滑动");
// mouseSwipe1: 分步从一个坐标滑动到另一个坐标
// 参数: x1, y1 - 起始坐标, x2, y2 - 结束坐标, step - 步数, delay - 每步延迟, d - 操作后的延迟时间
hid.mouseSwipe1(500, 200, 500, 800, 10, 50, 500); // 10步，每步间隔50ms

// 示例6: 鼠标按压和释放
console.log("6. 鼠标按压和释放");
// mousePress: 按压鼠标
hid.mousePress(300);
// mouseRelease: 释放鼠标
hid.mouseRelease(300);

/**
 * 第四部分: 链式调用示例
 */
console.log("\n=== 链式调用示例 ===");
// HID库支持链式调用，可以连续执行多个操作
hid
  .mouseClick(400, 400, 300)
  .keyboardWrite("链式调用示例", 300)
  .keyboardEnter(300)
  .mouseMove(600, 600, 300);

/**
 * 第五部分: 实际应用场景示例
 */
console.log("\n=== 实际应用场景示例 ===");

// 场景1: 打开应用并输入文本
console.log("场景1: 打开应用并输入文本");
// 点击应用图标位置
hid.mouseClick(300, 700, 1000);
// 等待应用打开，点击输入框
hid.mouseClick(500, 400, 1000);
// 输入文本
hid.keyboardWrite("这是一个HID自动化示例", 500);
// 点击发送按钮
hid.mouseClick(700, 500, 500);

// 场景2: 滚动浏览网页
console.log("场景2: 滚动浏览网页");
// 模拟向下滚动网页
for (var i = 0; i < 3; i++) {
  // 从下向上滑动，实现向下滚动效果
  hid.mouseSwipe(500, 700, 500, 300, 800);
}

console.log("HID示例脚本执行完毕");
