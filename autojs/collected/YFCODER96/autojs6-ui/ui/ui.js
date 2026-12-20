function showMainUI() {
  ui.layout(
    <frame>
      <vertical padding="16" bg="#FFFFFF">
        <text text="脚本配置" textSize="20sp" textColor="#333" />
        {/* 无障碍权限行 */}
        <horizontal margin="4 4 0 0" gravity="center_vertical">
          <text
            id="accessStatus"
            text="无障碍: 未开启"
            textSize="12sp"
            textColor="#666"
            layout_weight="1"
          />
          <Switch id="accessibilitySwitch" checked="{{auto.service != null}}" />
        </horizontal>
        {/* 悬浮窗权限行 */}
        <horizontal margin="4 4 0 0" gravity="center_vertical">
          <text
            id="floatyStatus"
            text="悬浮窗: 未授权"
            textSize="12sp"
            textColor="#666"
            layout_weight="1"
          />
          <Switch
            id="overlaySwitch"
            checked="{{floaty.hasPermission() != false}}"
          />
        </horizontal>
        <horizontal margin="8 8 0 0">
          <button
            id="saveConfigBtn"
            text="💾 保存配置"
            bg="#4CAF50"
            textColor="#fff"
            layout_weight="1"
            style="Widget.AppCompat.Button"
          />
          <button
            id="openFloatyBtn"
            text="🚀 开启悬浮窗"
            bg="#673AB7"
            textColor="#fff"
            layout_weight="1"
            style="Widget.AppCompat.Button"
            margin="8 0 0 0"
          />
        </horizontal>
      </vertical>
    </frame>,
  );

  /** 开启悬浮窗按钮点击事件
   * @type {JsButton}
   */ const openFloatyBtn = ui["openFloatyBtn"];
  openFloatyBtn.setOnClickListener(
    new android.view.View.OnClickListener({
      onClick: function (_v) {
        require("../ui/floaty.js").showFloatyWindow();
        toast("已开启悬浮窗，可在悬浮窗中启动任务");
      },
    }),
  );

  /**
   * 无障碍权限开关事件
   * @type {JsSwitch}
   */
  const accessibilitySwitch = ui["accessibilitySwitch"];
  accessibilitySwitch.setOnCheckedChangeListener(
    new android.widget.CompoundButton.OnCheckedChangeListener({
      onCheckedChanged: function (_buttonView, isChecked) {
        if (isChecked) {
          if (auto.service == null) {
            app.startActivity({
              action: "android.settings.ACCESSIBILITY_SETTINGS",
            });
            toast("请在系统中启用本脚本的无障碍服务");
          } else {
            toast("无障碍已开启");
          }
        } else if (auto.service) {
          try {
            auto.service.disableSelf();
          } catch (e) {
            toast("关闭失败:" + e);
          }
        }
        setTimeout(updatePermissionStatus, 800);
      },
    }),
  );

  /**
   * 悬浮窗权限开关事件
   * @type {JsSwitch}
   */
  const overlaySwitch = ui["overlaySwitch"];
  overlaySwitch.setOnCheckedChangeListener(
    new android.widget.CompoundButton.OnCheckedChangeListener({
      onCheckedChanged: function (_buttonView, isChecked) {
        if (isChecked) {
          if (!floaty.hasPermission()) {
            floaty.requestPermission();
            toast("请求悬浮窗权限");
          } else {
            toast("悬浮窗已授权");
          }
          setTimeout(updatePermissionStatus, 1000);
        } else {
          toast("如需关闭悬浮窗请到系统设置");
        }
      },
    }),
  );

  ui.emitter.on("resume", () => {
    updatePermissionStatus();
  });
  updatePermissionStatus();
}

function updatePermissionStatus() {
  if (ui.accessStatus) {
    ui.accessStatus.setText("无障碍: " + (auto.service ? "已开启" : "未开启"));
    ui.accessStatus.setTextColor(
      colors.parseColor(auto.service ? "#4CAF50" : "#F44336"),
    );
  }
  if (ui.floatyStatus) {
    const has = floaty.hasPermission();
    ui.floatyStatus.setText("悬浮窗: " + (has ? "已授权" : "未授权"));
    ui.floatyStatus.setTextColor(
      colors.parseColor(has ? "#4CAF50" : "#F44336"),
    );
  }
  if (ui.accessibilitySwitch)
    ui.accessibilitySwitch.checked = auto.service != null;
  if (ui.overlaySwitch)
    ui.overlaySwitch.checked = floaty.hasPermission() != false;
}

module.exports = { showMainUI };
