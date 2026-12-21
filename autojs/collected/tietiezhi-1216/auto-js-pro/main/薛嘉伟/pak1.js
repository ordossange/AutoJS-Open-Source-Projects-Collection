function Hid(delay) {
    if (this instanceof Hid) {  // 检查是否被 new 调用
        runtime.loadDex("/sdcard/Download/WeiXin/pak1.dex");
        importClass("cn.zhecai.btHidSpp.BluetoothHelper");
        this.delay = delay || 3000;  // 默认延迟时间
        this.helper = new BluetoothHelper(context);  // 存储实例
    } else {
        return new Hid();  // 如果没加 new，自动补上
    }
}

// 蓝牙连接
Hid.prototype.connect = function(d) {
    this.helper.connectByName("SirinKBAdv", 2000);
    sleep(d || this.delay);
    return this;
}

// 断开蓝牙
Hid.prototype.disconnect = function(d) {
    this.helper.disconnect();
    sleep(d || this.delay);
    return this;
}

Hid.prototype.isConnected = function() {
    return this.helper.isConnected();
}

// ==================================  鼠标操作 =================================

// 只移动，不按下其它案件
// -128 <= dx,dy <= 127
Hid.prototype.mouseMove = function(dx, dy, d) {
    this.helper.mouseMove(dx, dy);
    sleep(d || this.delay);
    return this;
}

// 拖动
// -128 <= dx,dy <= 127
Hid.prototype.mouseDrag = function(dx, dy, d) {
    this.helper.sendMouseMove(0, 0, 0, 1);
    sleep(d || this.delay);
    this.helper.sendMouseMove(dx, dy, 0, 1);
    sleep(d || this.delay);
    this.helper.sendMouseMove(0, 0, 0, 0);
    sleep(d || this.delay);
    return this;
}

// 滚轮
// -128 <= dwheel <= 127
Hid.prototype.mouseWheel = function(dwheel, d) {
    this.helper.mouseWheel(dwheel)
    sleep(d || this.delay);
    return this;
}

Hid.prototype.mouseClickLeft = function(d) {
    this.helper.mouseClickLeft();
    sleep(d || this.delay);
    this.helper.sendMouseMove(0, 0, 0, 0);
    sleep(d || this.delay);
    return this;
}

Hid.prototype.mouseClickRight = function(d) {
    this.helper.mouseClickRight();
    sleep(d || this.delay);
    this.helper.sendMouseMove(0, 0, 0, 0);
    sleep(d || this.delay);
    return this;
}

Hid.prototype.mouseClickMiddle = function(d) {
    this.helper.mouseClickMiddle();
    sleep(d || this.delay);
    this.helper.sendMouseMove(0, 0, 0, 0);
    sleep(d || this.delay);
    return this;
}

//================================ End ======================================
//==============================================================================


// ==============V===================  键盘操作 =================================

Hid.prototype.inputStr = function(str) {
    this.helper.sendString(str);
    return this;
};

Hid.prototype.PrintScreen = function(d) {
    this.helper.sendPrintScreen()
    sleep(d || this.delay);
    return this;
};

Hid.prototype.ScrollLock = function(d) {
    this.helper.sendScrollLock();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.CapsLock = function(d) {
    this.helper.sendCapsLock();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.NumLock = function(d) {
    this.helper.sendNumLock();
    sleep(d || this.delay);
    return this;
};

// 编辑键
Hid.prototype.Insert = function(d) {
    this.helper.sendInsert();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.Delete = function(d) {
    this.helper.sendDelete();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.Backspace = function(d) {
    this.helper.sendBackspace();
    sleep(d || this.delay);
    return this;
};

// 导航键
Hid.prototype.Home = function(d) {
    this.helper.sendHome();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.End = function(d) {
    this.helper.sendEnd();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.PageUp = function(d) {
    this.helper.sendPageUp();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.PageDown = function(d) {
    this.helper.sendPageDown();
    sleep(d || this.delay);
    return this;
};

// 方向键
Hid.prototype.UpArrow = function(d) {
    this.helper.sendUpArrow();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.DownArrow = function(d) {
    this.helper.sendDownArrow();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.LeftArrow = function(d) {
    this.helper.sendLeftArrow();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.RightArrow = function(d) {
    this.helper.sendRightArrow();
    sleep(d || this.delay);
    return this;
};

// 控制键
Hid.prototype.Tab = function(d) {
    this.helper.sendTab();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.Enter = function(d) {
    this.helper.sendEnter();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.WinTab = function(d) {
    this.helper.sendWinTab();
    sleep(d || this.delay);
    return this;
};

Hid.prototype.Fn = function(fnkey, d) {
    this.helper.sendFunctionKey(fnkey);
    sleep(d || this.delay);
    return this;
};



// 导出构造函数
module.exports = Hid;