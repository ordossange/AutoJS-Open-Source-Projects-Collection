// 启动 nRF Connect
app.launch("no.nordicsemi.android.mcp");
sleep(3000); // 等待界面加载

// 遍历所有控件，查找与 ADVERTISER 相关的控件
let allWidgets = className("android.widget.TextView").find();
for (let i = 0; i < allWidgets.length; i++) {
    let widget = allWidgets[i];
    let widgetText = widget.text(); // 避免与 text() 函数冲突
    if (widgetText && widgetText.toUpperCase().indexOf("ADVERTISER") !== -1) {
        let bounds = widget.bounds();
        let centerX = (bounds.left + bounds.right) / 2;
        let centerY = (bounds.top + bounds.bottom) / 2;
        toast("找到 ADVERTISER 控件，坐标: (" + centerX + ", " + centerY + ")");
        click(centerX, centerY);
        break;
    }
}

sleep(2000); // 等待界面加载

// 调试：检查当前界面所有文本控件
toast("开始查找 ding");
let allTexts = className("android.widget.TextView").find();
for (let i = 0; i < allTexts.length; i++) {
    let txt = allTexts[i].text();
    log("找到文本: " + txt); // 在 Auto.js 日志中输出所有文本
}

// 查找设备 "ding"
let deviceText = null;
try {
    // 确保 Auto.js 的 UI 查找功能可用
    auto.waitFor(); // 等待无障碍服务就绪
    deviceText = text("ding").findOne(5000); // 查找文本 "ding"
    if (deviceText) {
        toast("找到设备 ding");
        // 获取 "ding" 的边界
        let deviceBounds = deviceText.bounds();
        let deviceCenterY = deviceBounds.centerY();

        // 查找所有开关控件
        let switches = className("android.widget.CompoundButton").find();
        if (!switches || switches.empty()) {
            toast("未找到 CompoundButton 控件，尝试 Switch 类");
            switches = className("android.widget.Switch").find();
        }

        let switchFound = false;
        let closestSwitch = null;
        let minDistanceX = Number.MAX_VALUE; // 用于找到最靠近 "ding" 右侧的开关

        // 遍历所有开关，找到在 "ding" 右侧且 Y 坐标最接近的开关
        for (let j = 0; j < switches.length; j++) {
            let switchWidget = switches[j];
            let switchBounds = switchWidget.bounds();
            let switchCenterY = switchBounds.centerY();
            let switchCenterX = switchBounds.centerX();

            // 检查 Y 坐标是否接近（阈值缩小到 50 像素）
            if (Math.abs(deviceCenterY - switchCenterY) < 50) {
                // 确保开关在 "ding" 的右侧
                if (switchCenterX > deviceBounds.right) {
                    let distanceX = switchCenterX - deviceBounds.right; // 计算开关与 "ding" 右侧的水平距离
                    if (distanceX < minDistanceX) {
                        minDistanceX = distanceX;
                        closestSwitch = switchWidget;
                        switchFound = true;
                    }
                }
            }
        }

        if (switchFound && closestSwitch) {
            let switchBounds = closestSwitch.bounds();
            let centerX = switchBounds.centerX();
            let centerY = switchBounds.centerY();
            toast("找到 ding 右侧的开关，坐标: (" + centerX + ", " + centerY + ")");

            // 检查开关状态
            let isSwitchOn = closestSwitch.checked(); // 检查开关是否已开启
            if (isSwitchOn) {
                toast("开关已是开启状态，无需操作");
                log("开关已是开启状态，坐标: (" + centerX + ", " + centerY + ")");
            } else {
                click(centerX, centerY); // 如果开关未开启，则点击开启
                toast("已点击开关，设置为开启状态");
                log("已将开关设置为开启状态，坐标: (" + centerX + ", " + centerY + ")");
            }
        } else {
            toast("未找到 ding 右侧的开关");
            log("未找到合适的开关，可能是阈值或控件识别问题");
        }
    } else {
        toast("未找到设备 ding");
        log("未找到 ding，可能界面未加载或文本不存在");
    }
} catch (e) {
    toast("查找 ding 时出错: " + e.message);
    log("错误详情: " + e);
}

// 等待切换完成
sleep(2000);