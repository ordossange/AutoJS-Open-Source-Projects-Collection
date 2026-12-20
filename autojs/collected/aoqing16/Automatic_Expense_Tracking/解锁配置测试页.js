"ui";

/**
 * 解锁配置页（独立入口，逻辑与前端「解锁配置」Tab 共用）
 */

function 解析项目根目录() {
    var 项目名 = "自动化操作记账";
    var cwd = engines.myEngine().cwd();
    var projectRoot = "";
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目名) + 项目名.length);
    } else {
        projectRoot = files.join(cwd, 项目名);
    }
    return files.join(projectRoot, "/");
}

var 根目录 = 解析项目根目录();
var 解锁配置页模块 = require(files.join(根目录, "解锁配置页模块.js"));

ui.layout(
    <scroll>
        <vertical padding="24">
            <text text="解锁配置" textSize="20sp" textStyle="bold" gravity="center" marginBottom="16" />

            <text text="解锁类型" textSize="14sp" marginBottom="4" />
            <spinner id="spType" entries="数字密码|混合密码" marginBottom="16" />

            <input id="inputPwd" password="true" hint="请输入密码" marginBottom="16" />

            <button id="btnSave" text="保存" textColor="#ffffff" bg="#4CAF50" h="52" marginBottom="10" />
            <button id="btnClear" text="清除" textColor="#ffffff" bg="#9E9E9E" h="52" marginBottom="10" />
            <button id="btnTestUnlock" text="开始测试自动解锁" textColor="#ffffff" bg="#FF9800" h="52" marginBottom="24" />

            <text text="确认键" textSize="14sp" marginBottom="4" />
            <text
                text="如果输入密码后会自动解锁，此项可忽视。"
                textSize="12sp"
                textColor="#888888"
                marginBottom="8"
            />
            <horizontal>
                <text
                    id="txtCoordBox"
                    text="获取确认键坐标"
                    textSize="14sp"
                    textColor="#2196F3"
                    gravity="center"
                    padding="12"
                    bg="#F0F0F0"
                    layout_weight="1"
                    h="48"
                />
                <button
                    id="btnReRecord"
                    text="重新录入"
                    textColor="#ffffff"
                    bg="#607D8B"
                    w="100"
                    h="48"
                    marginLeft="8"
                />
            </horizontal>
        </vertical>
    </scroll>
);

解锁配置页模块.创建解锁配置页(根目录).启动();
