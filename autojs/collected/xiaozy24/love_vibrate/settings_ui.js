"ui";
/**
 * 模块 C：特定联系人设置页面
 * 这是一个独立的JS脚本，用于配置被监控的联系人名单和规则等。
 * 保存后的配置会永久储存在 settings.json 文件中。
 */

// 引入相关的依赖与管理器
if (typeof require !== 'undefined') {
    require('./mock_autojs.js');
}
var settingsManager = typeof require !== 'undefined' ? require('./settings_manager.js') : settingsManager;

// 界面布局构建
if (typeof ui !== 'undefined') {
    ui.layout(`
        <vertical padding="16">
            <text textSize="20sp" textStyle="bold" textColor="#FF4081" text="设置监控联系人" gravity="center" marginTop="10"/>

            <text text="联系人名称:" marginTop="15" />
            <input id="contactName" hint="例如：亲爱的、妈妈" />

            <text text="匹配方式:" marginTop="10"/>
            <radiogroup id="matchType" orientation="horizontal">
                <radio id="radioExact" text="完全相同 (exact)" checked="true"/>
                <radio id="radioContains" text="包含关键字 (contains)"/>
            </radiogroup>

            <text text="振动时长 (秒):" marginTop="10"/>
            <input id="vibrateTime" inputType="number" text="2" hint="最多5秒" />

            <button id="addBtn" text="保存配置" bg="#4CAF50" textColor="white" marginTop="20"/>
            
            <button id="clearBtn" text="清空所有配置" bg="#F44336" textColor="white" marginTop="10"/>

            <text text="已配置的联系人将永久保存在 settings.json 文件中" textColor="gray" marginTop="20" textSize="12sp"/>
        </vertical>
    `);

    // 绑定保存逻辑
    ui.addBtn.click(function() {
        var name = ui.contactName.text();
        if (!name) {
            toast("请输入联系人");
            return;
        }

        var isContains = ui.radioContains.isChecked();
        var match = isContains ? "contains" : "exact";

        var time = parseInt(ui.vibrateTime.text()) || 2;
        if (time > 5) time = 5; // 限制最多5秒
        
        // 调用设置管理器添加并进行文件持久化
        settingsManager.addContact(name, match, time);
        toast("配置已保存: \n" + name + " -> [" + match + "], 振铃 " + time + " 秒");
    });
    
    // 绑定清空逻辑
    ui.clearBtn.click(function() {
        settingsManager.clearSettings();
        toast("所有的联系人配置已被清空！");
    });
}
