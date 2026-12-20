"ui";

var storage = storages.create("auto_roco_config");
var AutoRocoBot = require("./src/bot.js");
var FloatyManager = require("./src/floaty_manager.js");

// 尝试解除 Auto.js6 默认的音量下键停止脚本绑定
try {
    $settings.setEnabled('stop_all_on_volume_down', false);
} catch (e) {
    console.error("无法解除音量下键绑定: " + e);
}

ui.layout(
    <scroll>
        <vertical padding="16">
            <text text="Auto-Roco 挂机 (OCR重构版)" textSize="24sp" textColor="#000000" textStyle="bold" gravity="center" margin="0 0 0 16"/>

            <card w="*" h="auto" margin="0 0 0 16" cardElevation="2dp" cardCornerRadius="4dp">
                <vertical padding="16">
                    <text text="权限设置" textSize="18sp" textColor="#333333" textStyle="bold" margin="0 0 0 8"/>
                    <button id="btn_acc" text="开启无障碍服务" style="Widget.AppCompat.Button.Colored"/>
                    <button id="btn_float" text="开启悬浮窗权限" style="Widget.AppCompat.Button.Colored"/>
                </vertical>
            </card>

            <card w="*" h="auto" margin="0 0 0 16" cardElevation="2dp" cardCornerRadius="4dp">
                <vertical padding="16">
                    <text text="参数配置" textSize="18sp" textColor="#333333" textStyle="bold" margin="0 0 0 8"/>
                    
                    <horizontal margin="0 4">
                        <text text="轮询间隔(ms):" w="120" gravity="center_vertical"/>
                        <input id="input_poll" inputType="number" text="3000" w="*"/>
                    </horizontal>
                    
                    <horizontal margin="0 4">
                        <text text="聚能坐标 X:" w="120" gravity="center_vertical"/>
                        <input id="input_skill_x" inputType="number" text="158" w="*"/>
                    </horizontal>
                    
                    <horizontal margin="0 4">
                        <text text="聚能坐标 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_skill_y" inputType="number" text="940" w="*"/>
                    </horizontal>
                    
                    <horizontal margin="0 8 0 0">
                        <button id="btn_save" text="保存配置" w="0" layout_weight="1"/>
                    </horizontal>
                    <checkbox id="cb_auto_accept_team" text="自动接受 '带带你' 组队请求" checked="true" margin="0 8 0 0"/>
                </vertical>
            </card>

            <card w="*" h="auto" margin="0 0 0 16" cardElevation="2dp" cardCornerRadius="4dp">
                <vertical padding="16">
                    <text text="攻击模式配置" textSize="18sp" textColor="#333333" textStyle="bold" margin="0 0 0 8"/>
                    
                    <horizontal margin="0 4">
                        <text text="自定义攻击 X:" w="120" gravity="center_vertical"/>
                        <input id="input_custom_x" inputType="number" text="0" w="*"/>
                    </horizontal>
                    
                    <horizontal margin="0 4">
                        <text text="自定义攻击 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_custom_y" inputType="number" text="0" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="后续动作:" gravity="center_vertical" margin="0 0 8 0"/>
                        <spinner id="sp_custom_action" entries="0: 聚能|1: 重复攻击" w="*"/>
                    </horizontal>

                    <checkbox id="cb_stop_when_catchable" text="检测到可捕捉(紫底丢失)时自动转为聚能" checked="true" margin="0 4"/>
                </vertical>
            </card>

            <card w="*" h="auto" margin="0 0 0 16" cardElevation="2dp" cardCornerRadius="4dp">
                <vertical padding="16">
                    <text text="花种模式配置" textSize="18sp" textColor="#333333" textStyle="bold" margin="0 0 0 8"/>
                    
                    <horizontal margin="0 4">
                        <text text="紫体力 X:" w="120" gravity="center_vertical"/>
                        <input id="input_purple_stamina_x" inputType="number" text="0" w="*"/>
                    </horizontal>
                    
                    <horizontal margin="0 4">
                        <text text="紫体力 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_purple_stamina_y" inputType="number" text="0" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="捕捉按钮 X:" w="120" gravity="center_vertical"/>
                        <input id="input_catch_button_x" inputType="number" text="0" w="*"/>
                    </horizontal>
                    
                    <horizontal margin="0 4">
                        <text text="捕捉按钮 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_catch_button_y" inputType="number" text="0" w="*"/>
                    </horizontal>

                    <checkbox id="cb_use_purple_stamina" text="使用紫体力捕捉" checked="false" margin="0 4"/>
                </vertical>
            </card>

            <card w="*" h="auto" margin="0 0 0 16" cardElevation="2dp" cardCornerRadius="4dp">
                <vertical padding="16">
                    <text text="刷花模式配置" textSize="18sp" textColor="#333333" textStyle="bold" margin="0 0 0 8"/>

                    <text text="工具人1配置" textSize="15sp" textColor="#555555" textStyle="bold" margin="0 4"/>

                    <horizontal margin="0 4">
                        <text text="C1 X:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker1_c1_x" inputType="number" text="180" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="C1 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker1_c1_y" inputType="number" text="160" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="Y轴间隔:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker1_y_gap" inputType="number" text="100" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="扔球按钮 X:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker1_ball_x" inputType="number" text="1522" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="扔球按钮 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker1_ball_y" inputType="number" text="873" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="轮询间隔(分钟):" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker1_interval_minutes" inputType="number" text="22" w="*"/>
                    </horizontal>

                    <text text="工具人2配置" textSize="15sp" textColor="#555555" textStyle="bold" margin="0 8 0 4"/>

                    <horizontal margin="0 4">
                        <text text="开心 X:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker2_happy_x" inputType="number" text="870" w="*"/>
                    </horizontal>

                    <horizontal margin="0 4">
                        <text text="开心 Y:" w="120" gravity="center_vertical"/>
                        <input id="input_flower_worker2_happy_y" inputType="number" text="848" w="*"/>
                    </horizontal>

                    <radiogroup id="rg_flower_worker" orientation="horizontal" margin="0 8 0 0">
                        <radio id="rb_flower_worker1" text="工具人1" checked="true"/>
                        <radio id="rb_flower_worker2" text="工具人2"/>
                    </radiogroup>

                    <checkbox id="cb_brush_flower_night_pause" text="23-4点暂停运行" checked="false" margin="0 8 0 0"/>
                </vertical>
            </card>
            

            <card w="*" h="auto" margin="0 0 0 16" cardElevation="2dp" cardCornerRadius="4dp">
                <vertical padding="16">
                    <text text="运行控制" textSize="18sp" textColor="#333333" textStyle="bold" margin="0 0 0 8"/>
                    <horizontal margin="0 0 0 8">
                        <text text="选择模式:" gravity="center_vertical" margin="0 0 8 0"/>
                        <spinner id="sp_mode" entries="1: 聚能模式|2: 逃跑模式|3: 智能模式|4: 攻击模式|5: 花种模式|6: 刷花模式" w="*"/>
                    </horizontal>
                    <button id="btn_start" text="启动脚本" style="Widget.AppCompat.Button.Colored" bg="#4CAF50"/>
                </vertical>
            </card>
            
        </vertical>
    </scroll>
);

// 初始化 UI 数据
ui.input_poll.setText(storage.get("POLL_INTERVAL_MS", 3000).toString());
ui.input_skill_x.setText(storage.get("SKILL_X", 158).toString());
ui.input_skill_y.setText(storage.get("SKILL_Y", 940).toString());
ui.sp_mode.setSelection(storage.get("LAST_MODE_INDEX", 2)); // 默认选择“智能模式”(索引2)
ui.input_custom_x.setText(storage.get("CUSTOM_ATTACK_X", 0).toString());
ui.input_custom_y.setText(storage.get("CUSTOM_ATTACK_Y", 0).toString());
ui.sp_custom_action.setSelection(storage.get("CUSTOM_SUBSEQUENT_ACTION", 0));
ui.cb_stop_when_catchable.setChecked(storage.get("CUSTOM_STOP_WHEN_CATCHABLE", true));
ui.cb_auto_accept_team.setChecked(storage.get("AUTO_ACCEPT_TEAM", true));ui.input_purple_stamina_x.setText(storage.get("PURPLE_STAMINA_X", 0).toString());
ui.input_purple_stamina_y.setText(storage.get("PURPLE_STAMINA_Y", 0).toString());
ui.input_catch_button_x.setText(storage.get("CATCH_BUTTON_X", 0).toString());
ui.input_catch_button_y.setText(storage.get("CATCH_BUTTON_Y", 0).toString());
ui.cb_use_purple_stamina.setChecked(storage.get("USE_PURPLE_STAMINA", false));
ui.input_flower_worker1_c1_x.setText(storage.get("FLOWER_WORKER1_C1_X", 180).toString());
ui.input_flower_worker1_c1_y.setText(storage.get("FLOWER_WORKER1_C1_Y", 160).toString());
ui.input_flower_worker1_y_gap.setText(storage.get("FLOWER_WORKER1_Y_GAP", 100).toString());
ui.input_flower_worker1_ball_x.setText(storage.get("FLOWER_WORKER1_BALL_X", 1522).toString());
ui.input_flower_worker1_ball_y.setText(storage.get("FLOWER_WORKER1_BALL_Y", 873).toString());
ui.input_flower_worker1_interval_minutes.setText(storage.get("FLOWER_WORKER1_INTERVAL_MINUTES", 22).toString());
ui.input_flower_worker2_happy_x.setText(storage.get("FLOWER_WORKER2_HAPPY_X", 870).toString());
ui.input_flower_worker2_happy_y.setText(storage.get("FLOWER_WORKER2_HAPPY_Y", 848).toString());
if (storage.get("FLOWER_WORKER_TYPE", 1) === 2) {
    ui.rb_flower_worker2.setChecked(true);
} else {
    ui.rb_flower_worker1.setChecked(true);
}
ui.cb_brush_flower_night_pause.setChecked(storage.get("BRUSH_FLOWER_NIGHT_PAUSE", false));
// 权限状态更新
function updatePermissionStatus() {
    if (auto.service) {
        ui.btn_acc.setText("无障碍服务 (已开启)");
        ui.btn_acc.attr("bg", "#4CAF50");
    } else {
        ui.btn_acc.setText("开启无障碍服务 (未开启)");
        ui.btn_acc.attr("bg", "#F44336");
    }

    if (android.provider.Settings.canDrawOverlays(context)) {
        ui.btn_float.setText("悬浮窗权限 (已开启)");
        ui.btn_float.attr("bg", "#4CAF50");
    } else {
        ui.btn_float.setText("开启悬浮窗权限 (未开启)");
        ui.btn_float.attr("bg", "#F44336");
    }
}

// 每次界面恢复时刷新权限状态
ui.emitter.on("resume", function() {
    updatePermissionStatus();
});

// 初始化刷新一次
updatePermissionStatus();

// 权限引导
ui.btn_acc.click(() => {
    app.startActivity({
        action: "android.settings.ACCESSIBILITY_SETTINGS"
    });
    toastLog("请在设置中开启本应用的无障碍服务");
});

ui.btn_float.click(() => {
    let intent = new Intent(android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
        android.net.Uri.parse("package:" + context.getPackageName()));
    app.startActivity(intent);
    toastLog("请在设置中允许显示在其他应用上层");
});

// 保存配置
ui.btn_save.click(() => {
    storage.put("POLL_INTERVAL_MS", parseInt(ui.input_poll.text()) || 3000);
    storage.put("SKILL_X", parseInt(ui.input_skill_x.text()) || 158);
    storage.put("SKILL_Y", parseInt(ui.input_skill_y.text()) || 940);
    storage.put("LAST_MODE_INDEX", ui.sp_mode.getSelectedItemPosition());
    storage.put("CUSTOM_ATTACK_X", parseInt(ui.input_custom_x.text()) || 0);
    storage.put("CUSTOM_ATTACK_Y", parseInt(ui.input_custom_y.text()) || 0);
    storage.put("CUSTOM_SUBSEQUENT_ACTION", ui.sp_custom_action.getSelectedItemPosition());
    storage.put("CUSTOM_STOP_WHEN_CATCHABLE", ui.cb_stop_when_catchable.isChecked());
    storage.put("AUTO_ACCEPT_TEAM", ui.cb_auto_accept_team.isChecked());
    storage.put("PURPLE_STAMINA_X", parseInt(ui.input_purple_stamina_x.text()) || 0);
    storage.put("PURPLE_STAMINA_Y", parseInt(ui.input_purple_stamina_y.text()) || 0);
    storage.put("CATCH_BUTTON_X", parseInt(ui.input_catch_button_x.text()) || 0);
    storage.put("CATCH_BUTTON_Y", parseInt(ui.input_catch_button_y.text()) || 0);
    storage.put("USE_PURPLE_STAMINA", ui.cb_use_purple_stamina.isChecked());
    storage.put("FLOWER_WORKER1_C1_X", parseInt(ui.input_flower_worker1_c1_x.text()) || 0);
    storage.put("FLOWER_WORKER1_C1_Y", parseInt(ui.input_flower_worker1_c1_y.text()) || 0);
    storage.put("FLOWER_WORKER1_Y_GAP", parseInt(ui.input_flower_worker1_y_gap.text()) || 0);
    storage.put("FLOWER_WORKER1_BALL_X", parseInt(ui.input_flower_worker1_ball_x.text()) || 0);
    storage.put("FLOWER_WORKER1_BALL_Y", parseInt(ui.input_flower_worker1_ball_y.text()) || 0);
    storage.put("FLOWER_WORKER1_INTERVAL_MINUTES", parseInt(ui.input_flower_worker1_interval_minutes.text()) || 0);
    storage.put("FLOWER_WORKER2_HAPPY_X", parseInt(ui.input_flower_worker2_happy_x.text()) || 0);
    storage.put("FLOWER_WORKER2_HAPPY_Y", parseInt(ui.input_flower_worker2_happy_y.text()) || 0);
    storage.put("FLOWER_WORKER_TYPE", ui.rb_flower_worker2.isChecked() ? 2 : 1);
    storage.put("BRUSH_FLOWER_NIGHT_PAUSE", ui.cb_brush_flower_night_pause.isChecked());
    toastLog("配置已保存");
});

// 运行控制
var botThread = null;

function startBotThread(modeValue) {
    botThread = threads.start(function() {
        console.log("=== Auto-Roco 启动 ===");
        
        // 隐藏主程序以免被识别为游戏画面
        app.launch(context.getPackageName());

        let bot = new AutoRocoBot(modeValue);

        // 初始化悬浮窗并绑定 bot 状态
        FloatyManager.init(bot, {
            restart: function() {
                restartBotThread(modeValue);
            },
            getThread: function() {
                return botThread;
            }
        });

        bot.init();
        bot.run();
    });
}

function restartBotThread(modeValue) {
    let oldThread = botThread;
    botThread = null;
    startBotThread(modeValue);
    if (oldThread && oldThread.isAlive()) {
        oldThread.interrupt();
    }
}

ui.btn_start.click(() => {
    if (botThread && botThread.isAlive()) {
        toastLog("脚本已经在运行中");
        return;
    }

    if (!auto.service) {
        toastLog("请先开启无障碍服务！");
        return;
    }

    if (!android.provider.Settings.canDrawOverlays(context)) {
        toastLog("请先开启悬浮窗权限！");
        return;
    }

    // 确保启动前保存最新配置
    ui.btn_save.performClick();

    let modeIndex = ui.sp_mode.getSelectedItemPosition();
    let modeValue = (modeIndex + 1).toString();

    startBotThread(modeValue);
    toastLog("脚本已启动");
});
