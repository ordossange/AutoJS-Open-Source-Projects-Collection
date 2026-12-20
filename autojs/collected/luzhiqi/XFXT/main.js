"ui";

// ========== Android permissions request ==========
let permissionsGranted = false;
try {
    runtime.requestPermissions([
        android.Manifest.permission.ACCESS_FINE_LOCATION,
        android.Manifest.permission.ACCESS_COARSE_LOCATION,
        android.Manifest.permission.BLUETOOTH,
        android.Manifest.permission.BLUETOOTH_ADMIN,
        android.Manifest.permission.BLUETOOTH_SCAN,
        android.Manifest.permission.BLUETOOTH_CONNECT
    ]);
    permissionsGranted = true;
} catch (e) {
    log("Permission request failed: " + e);
    toast("Bluetooth permissions required");
}

const BLE = typeof bles !== 'undefined' ? bles : (typeof ble !== 'undefined' ? ble : (typeof bluetooth !== 'undefined' ? bluetooth : null));

// ========== Global constants and variables ==========
const TARGET_SERVICE = "0000AE30-0000-1000-8000-00805F9B34FB";
const TARGET_WRITE   = "0000AE01-0000-1000-8000-00805F9B34FB";
const TARGET_NOTIFY  = "0000AE05-0000-1000-8000-00805F9B34FB";
const MAX_RETRIES = 3;

let currentDeviceId = null;
let retryCount = 0;
let isConnecting = false;
let currentPage = "main";

// Fragrance channel states
let channelStates = { 1: false, 2: false, 3: false };
let intensityLevel = 5;
let liquidCapacity = 0;

// ========== UI Layout ==========
ui.layout(
    <vertical bg="#00021b">
        {/* Navigation bar */}
        <horizontal id="navbar" padding="16dp" h="auto" bg="#070924" gravity="center_vertical">
            <img id="backBtn" w="30dp" h="30dp" src="file:///res/icon_header-back.png" visibility="gone" />
            <text id="pageTitle" text="花影轻蝉智能车载香氛" textSize="20sp" textColor="#FFFFFF" gravity="center" layout_weight="1" />
            <vertical id="navBtStatus" gravity="center" w="auto">
                <img id="bleIcon" w="26dp" h="26dp" src="file:///res/ble_icon_un.png" />
                <text id="bleStatus" textSize="9sp" textColor="#FFFFFF" text="Disconnected" />
            </vertical>
        </horizontal>

        {/* Main page */}
        <scroll id="mainScroll" layout_weight="1">
            <vertical id="mainPage" padding="16dp">
                {/* Capacity card */}
                <vertical bg="#070924" padding="16dp" radius="8dp" margin="0 0 16dp 0">
                    <horizontal gravity="center_vertical">
                        <img src="file:///res/ble_content_icon.png" w="15dp" h="15dp" />
                        <text id="capacityText" text="香水容量 0%" textSize="14sp" textColor="#FFFFFF" marginLeft="10dp" />
                    </horizontal>
                </vertical>

                {/* Channel controls */}
                <text text="香氛通道" textSize="14sp" textColor="#FFFFFF" marginBottom="10dp" />
                <horizontal gravity="center" marginBottom="16dp">
                    <vertical id="channelA" gravity="center" w="0dp" layout_weight="1" bg="#070924" padding="16dp" radius="8dp" margin="0 0 8dp 0">
                        <img id="channelAIcon" w="50dp" h="50dp" src="file:///res/bt_nongdu_un.png" />
                        <text text="Channel A" textSize="12sp" textColor="#FFFFFF" marginTop="8dp" />
                        <text id="channelAState" text="Off" textSize="10sp" textColor="#888888" marginTop="4dp" />
                    </vertical>
                    <vertical id="channelB" gravity="center" w="0dp" layout_weight="1" bg="#070924" padding="16dp" radius="8dp" margin="0 0 8dp 0">
                        <img id="channelBIcon" w="50dp" h="50dp" src="file:///res/bt_nongdu_un.png" />
                        <text text="Channel B" textSize="12sp" textColor="#FFFFFF" marginTop="8dp" />
                        <text id="channelBState" text="Off" textSize="10sp" textColor="#888888" marginTop="4dp" />
                    </vertical>
                    <vertical id="channelC" gravity="center" w="0dp" layout_weight="1" bg="#070924" padding="16dp" radius="8dp" margin="0 0 8dp 0">
                        <img id="channelCIcon" w="50dp" h="50dp" src="file:///res/bt_nongdu_un.png" />
                        <text text="Channel C" textSize="12sp" textColor="#FFFFFF" marginTop="8dp" />
                        <text id="channelCState" text="Off" textSize="10sp" textColor="#888888" marginTop="4dp" />
                    </vertical>
                </horizontal>

                {/* Intensity control */}
                <text text="浓度设置" textSize="14sp" textColor="#FFFFFF" marginBottom="10dp" />
                <vertical bg="#070924" padding="16dp" radius="8dp" margin="0 0 16dp 0">
                    <horizontal gravity="center_vertical">
                        <button id="decreaseIntensity" text="-" w="50dp" textSize="16sp" />
                        <text id="intensityText" text="浓度: 5/10" textSize="14sp" textColor="#FFFFFF" layout_weight="1" gravity="center" />
                        <button id="increaseIntensity" text="+" w="50dp" textSize="16sp" />
                    </horizontal>
                </vertical>

                {/* Power control */}
                <text text="电源控制" textSize="14sp" textColor="#FFFFFF" marginBottom="10dp" />
                <horizontal margin="0 0 16dp 0">
                    <button id="powerOnBtn" text="开启" bg="#0abafe" layout_weight="1" margin="0 0 8dp 0" />
                    <button id="powerOffBtn" text="关闭" bg="#ff6b6b" layout_weight="1" />
                </horizontal>

                {/* Action buttons */}
                <horizontal margin="0 0 16dp 0">
                    <button id="refreshBtn" text="刷新" bg="#4a90e2" layout_weight="1" margin="0 0 8dp 0" />
                    <button id="resetBtn" text="重置" bg="#f5a623" layout_weight="1" />
                </horizontal>

                {/* Logs page */}
                <vertical id="logsPage" visibility="gone" padding="16dp">
                    <text text="设备日志" textSize="16sp" textColor="#FFFFFF" marginBottom="16dp" />
                    <scroll id="logsScroll" layout_weight="1" bg="#070924" padding="10dp" radius="8dp">
                        <text id="logsContent" textSize="11sp" textColor="#CCCCCC" />
                    </scroll>
                </vertical>
            </vertical>
        </scroll>
    </vertical>
);

// ========== Hex and ArrayBuffer conversion ==========
function hexToArrayBuffer(hex) {
    let bytes = [];
    for (let i = 0; i < hex.length; i += 2) {
        bytes.push(parseInt(hex.substr(i, 2), 16));
    }
    return new Uint8Array(bytes).buffer;
}

function ab2hex(buffer) {
    let hexArr = Array.from(new Uint8Array(buffer), x => ('00' + x.toString(16)).slice(-2));
    return hexArr.join('');
}

// ========== Logging System ==========
let logs = [];
const MAX_LOGS = 100;

function addLog(msg) {
    let time = new Date().toLocaleTimeString();
    let logMsg = "[" + time + "] " + msg;
    logs.push(logMsg);
    if (logs.length > MAX_LOGS) logs.shift();
    ui.logsContent.setText(logs.join("\n"));
    log(msg);
}

// ========== Bluetooth Operations ==========
function initBluetooth() {
    if (!permissionsGranted) {
        toast("权限未授予");
        return;
    }
    if (!BLE) {
        addLog("未检测到蓝牙模块");
        ui.bleStatus.setText("蓝牙模块缺失");
        toast("当前环境不支持 BLE");
        return;
    }
    addLog("开始初始化蓝牙...");
    ui.bleStatus.setText("扫描中...");
    retryCount = 0;
    startScan();
}

function startScan() {
    ui.bleStatus.setText("扫描中...");
    addLog("开始扫描 BLE 设备...");
    
    try {
        BLE.startDiscovery({
            success: (devices) => {
                let target = null;
                if (!devices || devices.length === 0) {
                    addLog("未发现设备");
                    retryCount++;
                    if (retryCount < MAX_RETRIES) {
                        setTimeout(startScan, 2000);
                    } else {
                        ui.bleStatus.setText("未发现设备");
                        addLog("扫描失败：达到最大重试次数");
                    }
                    return;
                }
                
                addLog("已发现 " + devices.length + " 个设备");
                for (let dev of devices) {
                    let name = dev.getName();
                    let addr = dev.getAddress();
                    if (name) addLog("  - " + name);
                    
                    if (name && (name.includes("HXH") || name.includes("HF-") || name.includes("FRAGRANCE") || 
                                name.includes("MaiQian") || name.includes("香氛") || name.includes("香薰") || name.includes("花影轻蝉"))) {
                        target = dev;
                        break;
                    }
                }
                
                if (target && target.getAddress()) {
                    addLog("找到目标设备：" + target.getName());
                    BLE.stopDiscovery();
                    connectDevice(target);
                } else {
                    retryCount++;
                    if (retryCount < MAX_RETRIES) {
                        setTimeout(startScan, 2000);
                    } else {
                        ui.bleStatus.setText("未找到目标设备");
                        addLog("扫描失败：未找到目标设备");
                    }
                }
            },
            fail: (err) => {
                addLog("扫描失败：" + err);
                ui.bleStatus.setText("扫描异常");
                retryCount++;
                if (retryCount < MAX_RETRIES) {
                    setTimeout(startScan, 2000);
                }
            }
        });
    } catch (e) {
        addLog("扫描异常：" + e);
        ui.bleStatus.setText("异常");
    }
}

function connectDevice(device) {
    if (!device) {
        addLog("设备对象为空");
        ui.bleStatus.setText("设备错误");
        return;
    }
    
    isConnecting = true;
    ui.bleStatus.setText("连接中...");
    addLog("连接设备：" + device.getName());
    
    try {
        BLE.connect(device.getAddress(), {
            success: () => {
                addLog("蓝牙已连接");
                ui.bleStatus.setText("已连接");
                ui.bleIcon.setSrc("file:///res/ble_icon_on.png");
                currentDeviceId = device.getAddress();
                isConnecting = false;
                retryCount = 0;
                
                BLE.discoverServices(currentDeviceId, {
                    success: () => {
                        addLog("服务发现成功");
                        setupNotifications();
                        setTimeout(() => sendData("81a502050700"), 500);
                    },
                    fail: (err) => {
                        addLog("服务发现失败：" + err);
                        handleDisconnect();
                    }
                });
            },
            fail: (err) => {
                addLog("连接失败：" + err);
                ui.bleStatus.setText("连接失败");
                isConnecting = false;
                setTimeout(initBluetooth, 2000);
            }
        });
    } catch (e) {
        addLog("连接异常：" + e);
        isConnecting = false;
    }
}

function setupNotifications() {
    if (!currentDeviceId) return;
    try {
        BLE.setNotify(currentDeviceId, TARGET_SERVICE, TARGET_NOTIFY, true,
            (data) => {
                let hex = ab2hex(data);
                parseResponse(hex);
            },
            (err) => {
                addLog("通知错误：" + err);
            }
        );
    } catch (e) {
        addLog("通知异常：" + e);
    }
}

function handleDisconnect() {
    currentDeviceId = null;
    ui.bleIcon.setSrc("file:///res/ble_icon_un.png");
    ui.bleStatus.setText("未连接");
    addLog("设备已断开");
    
    for (let ch in channelStates) {
        channelStates[ch] = false;
    }
    updateChannelUI();
}

function sendData(hexStr) {
    if (!currentDeviceId) {
        toast("设备未连接");
        return;
    }
    try {
        let buffer = hexToArrayBuffer(hexStr);
        BLE.writeValue(currentDeviceId, TARGET_SERVICE, TARGET_WRITE, buffer, {
            success: () => {
                addLog("命令已发送：" + hexStr);
                toast("命令已发送");
            },
            fail: (err) => {
                addLog("发送失败：" + err);
                toast("发送失败");
                handleDisconnect();
            }
        });
    } catch (e) {
        addLog("发送异常：" + e);
    }
}

// ========== Parse device response ==========
function parseResponse(hex) {
    try {
        if (!hex || hex.length < 4) return;
        
        if (hex.substr(0, 2) !== "81") return;
        
        if (hex.length >= 28) {
            let capHex = hex.substr(24, 2);
            let capacity = parseInt(capHex, 16);
            if (!isNaN(capacity) && capacity >= 0 && capacity <= 100) {
                liquidCapacity = capacity;
                ui.capacityText.setText("Capacity: " + capacity + "%");
            }
        }
        
        if (hex.length >= 30) {
            let stateHex = hex.substr(28, 2);
            let state = parseInt(stateHex, 16);
            if (!isNaN(state)) {
                channelStates[1] = (state & 0x01) !== 0;
                channelStates[2] = (state & 0x02) !== 0;
                channelStates[3] = (state & 0x04) !== 0;
                updateChannelUI();
            }
        }
    } catch (e) {
        addLog("解析异常：" + e);
    }
}

function updateChannelUI() {
    ui.channelAIcon.setSrc(channelStates[1] ? "file:///res/bt_nongdu_on.png" : "file:///res/bt_nongdu_un.png");
    ui.channelAState.setText(channelStates[1] ? "On" : "Off");
    ui.channelAState.setTextColor(channelStates[1] ? "#0abafe" : "#888888");
    
    ui.channelBIcon.setSrc(channelStates[2] ? "file:///res/bt_nongdu_on.png" : "file:///res/bt_nongdu_un.png");
    ui.channelBState.setText(channelStates[2] ? "On" : "Off");
    ui.channelBState.setTextColor(channelStates[2] ? "#0abafe" : "#888888");
    
    ui.channelCIcon.setSrc(channelStates[3] ? "file:///res/bt_nongdu_on.png" : "file:///res/bt_nongdu_un.png");
    ui.channelCState.setText(channelStates[3] ? "On" : "Off");
    ui.channelCState.setTextColor(channelStates[3] ? "#0abafe" : "#888888");
}

// ========== UI Interactions ==========

ui.backBtn.click(() => {
    if (currentPage === "logs") {
        currentPage = "main";
        ui.mainPage.setVisibility(View.VISIBLE);
        ui.logsPage.setVisibility(View.GONE);
        ui.pageTitle.setText("杩堝墠鏅鸿兘杞﹁浇棣欐皼");
        ui.backBtn.setVisibility(View.GONE);
    }
});

ui.navBtStatus.click(() => {
    if (!currentDeviceId) {
        initBluetooth();
    } else {
        toast("已连接：" + currentDeviceId);
    }
});

ui.channelA.click(() => {
    if (currentDeviceId) sendData("81a50305080100");
    else toast("请先连接设备");
});

ui.channelB.click(() => {
    if (currentDeviceId) sendData("81a50305080200");
    else toast("请先连接设备");
});

ui.channelC.click(() => {
    if (currentDeviceId) sendData("81a50305080300");
    else toast("Connect device first");
});

ui.decreaseIntensity.click(() => {
    if (intensityLevel > 0) {
        intensityLevel--;
        ui.intensityText.setText("Level: " + intensityLevel + "/10");
        if (currentDeviceId) {
            let cmd = "81a5030307" + ("00" + intensityLevel.toString(16)).slice(-2);
            sendData(cmd);
        }
    }
});

ui.increaseIntensity.click(() => {
    if (intensityLevel < 10) {
        intensityLevel++;
        ui.intensityText.setText("Level: " + intensityLevel + "/10");
        if (currentDeviceId) {
            let cmd = "81a5030307" + ("00" + intensityLevel.toString(16)).slice(-2);
            sendData(cmd);
        }
    }
});

ui.powerOnBtn.click(() => {
    if (currentDeviceId) sendData("81a50305010100");
    else toast("请先连接设备");
});

ui.powerOffBtn.click(() => {
    if (currentDeviceId) sendData("81a50305010000");
    else toast("Connect device first");
});

ui.refreshBtn.click(() => {
    if (currentDeviceId) {
        sendData("81a502050700");
        addLog("已请求刷新状态");
    } else {
        toast("Connect device first");
    }
});

ui.resetBtn.click(() => {
    if (currentDeviceId) {
        sendData("81a50305090100");
        addLog("已请求重置设备");
    } else {
        toast("Connect device first");
    }
});

// Start Bluetooth
setTimeout(() => {
    initBluetooth();
}, 500);

addLog("应用已启动");
