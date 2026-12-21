var drawFloaty = require("../drawFloaty");
/**
 * HID（人机接口设备）类，用于模拟蓝牙键盘和鼠标操作
 * @constructor
 * @param {number} [delay=1000] - 操作之间的默认延迟时间（毫秒）
 */
function Hid(delay) {
    runtime.loadDex("./modules/modules/Hid/embedded.apk");
    this.env = com.Ble.Env;
    this.device = com.Ble.Device;
    this.mouse = com.Ble.Mouse;
    this.Keyboard = com.Ble.Keyboard;
    this.delay = delay || 3000;

    this.envInit();
    this.deviceConnect();

    Hid.instance = this;  // 存储唯一实例
}

/**
 * 初始化环境
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.env.init(); // 使用默认延迟初始化环境
 * hid.env.init(2000); // 初始化环境后延迟2000ms
 */
Hid.prototype.envInit = function (d) {
    this.env.INSTANCE.init(context);
    sleep(d || this.delay);
    return this;
};

/**
 * 连接设备
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.env.connect(); // 使用默认延迟连接设备
 * hid.env.connect(2000); // 连接设备后延迟2000ms
 */
Hid.prototype.deviceConnect = function (d) {
    this.device.INSTANCE.connect();
    sleep(d || this.delay);
    return this;
};

/**
 * 获取设备连接状态
 * @returns {boolean} - 返回设备连接状态,true表示已连接,false表示未连接
 * @example
 * let isConnected = hid.env.state(); // 获取当前设备连接状态
 */
Hid.prototype.deviceState = function () {
    return this.device.INSTANCE.state();
};

/**
 * 模拟鼠标点击操作
 * @param {number} x - 点击位置的X坐标
 * @param {number} y - 点击位置的Y坐标
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.click(100, 200); // 在(100,200)位置点击
 */
Hid.prototype.mouseClick = function (x, y, d) {
    drawFloaty.drawOnce(x, y);
    this.mouse.INSTANCE.click(x, y);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标按下操作
 * @param {number} x - 按下位置的X坐标
 * @param {number} y - 按下位置的Y坐标
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.down(100, 200); // 在(100,200)位置按下
 */
Hid.prototype.mouseDown = function (x, y, d) {
    this.mouse.INSTANCE.down(x, y);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标移动操作
 * @param {number} x - 移动目标位置的X坐标
 * @param {number} y - 移动目标位置的Y坐标
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.move(100, 200); // 移动到(100,200)位置
 */
Hid.prototype.mouseMove = function (x, y, d) {
    drawFloaty.draw(x, y);
    this.mouse.INSTANCE.move(x, y);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标释放操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.up(); // 释放鼠标按键
 */
Hid.prototype.mouseUp = function (d) {
    drawFloaty.destroy();
    this.mouse.INSTANCE.up();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标滑动操作
 * @param {number} x1 - 起始位置的X坐标
 * @param {number} y1 - 起始位置的Y坐标
 * @param {number} x2 - 结束位置的X坐标
 * @param {number} y2 - 结束位置的Y坐标
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.swipe(100, 200, 300, 400); // 从(100,200)滑动到(300,400)
 */
Hid.prototype.mouseSwipe = function (x1, y1, x2, y2, d) {
    this.mouse.INSTANCE.swipe(x1, y1, x2, y2);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标分步滑动操作
 * @param {number} x1 - 起始位置的X坐标
 * @param {number} y1 - 起始位置的Y坐标
 * @param {number} x2 - 结束位置的X坐标
 * @param {number} y2 - 结束位置的Y坐标
 * @param {number} step - 滑动的步数
 * @param {number} delay - 每步之间的延迟时间(毫秒)
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.swipe1(100, 200, 300, 400, 5, 100); // 从(100,200)分5步滑动到(300,400),每步间隔100ms
 */
Hid.prototype.mouseSwipe1 = function (x1, y1, x2, y2, step, delay, d) {
    this.mouse.INSTANCE.swipe1(x1, y1, x2, y2, step, delay);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标按压操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.press(); // 按压鼠标
 */
Hid.prototype.mousePress = function (x, y, d) {
    this.mouse.INSTANCE.press(x, y);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟鼠标释放操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 * @example
 * hid.mouse.release(); // 释放鼠标
 */
Hid.prototype.mouseRelease = function (d) {
    this.mouse.INSTANCE.release();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘Home键操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyHome = function (d) {
    this.Keyboard.INSTANCE.home();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘Back键操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyBack = function (d) {
    this.Keyboard.INSTANCE.back();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘Recent键操作（显示最近任务）
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyRecent = function (d) {
    this.Keyboard.INSTANCE.recent();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘Enter键操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyEnter = function (d) {
    this.Keyboard.INSTANCE.enter();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘粘贴操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyPaste = function (d) {
    this.Keyboard.INSTANCE.paste();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘复制操作
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyCopy = function (d) {
    this.Keyboard.INSTANCE.copy();
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘输入文本
 * @param {string} str - 要输入的文本内容
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyWrite = function (str, d) {
    this.Keyboard.INSTANCE.write(str);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘打印文本
 * @param {string} str - 要打印的文本内容
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyPrint = function (str, d) {
    this.Keyboard.INSTANCE.print(str);
    sleep(d || this.delay);
    return this;
};

/**
 * 模拟键盘按键操作
 * @param {number|string} key - 要按下的键码或键名
 * @param {number} [d] - 操作后的延迟时间，如未指定则使用默认延迟
 * @returns {Hid} - 返回this以支持链式调用
 */
Hid.prototype.keyPress = function (key, d) {
    this.Keyboard.INSTANCE.press(key);
    sleep(d || this.delay);
    return this;
};

module.exports = Hid;