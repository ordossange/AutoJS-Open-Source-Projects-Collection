/**
 * 解锁配置页逻辑（依赖宿主 UI 已提供对应 id）
 * 供 前端UI.js / 解锁配置测试页.js 共用。
 */

function 创建解锁配置页(根目录) {
    var 存储 = require(files.join(根目录, "解锁配置存储.js"));
    var 解锁模块 = require(files.join(根目录, "唤醒并解锁手机.js"));
    var 确认键坐标路径 = files.join(根目录, "解锁坐标记录.json");

    var 类型映射 = [
        { label: "数字密码", value: "pin" },
        { label: "混合密码", value: "password" },
    ];
    var 测试中 = false;
    var 当前确认键坐标 = null;
    var 刷新定时器 = null;

    function 当前类型() {
        var idx = ui.spType.getSelectedItemPosition();
        return 类型映射[idx] ? 类型映射[idx].value : "pin";
    }

    function 类型下标(type) {
        for (var i = 0; i < 类型映射.length; i++) {
            if (类型映射[i].value === type) return i;
        }
        return 0;
    }

    function 已配置当前类型(data, type) {
        data = data || 存储.读取存储();
        type = type || 当前类型();
        return type === "pin" ? !!data.已配置数字密码 : !!data.已配置混合密码;
    }

    function 刷新输入提示() {
        ui.inputPwd.setHint(已配置当前类型() ? "已保存，留空不修改" : "请输入密码");
    }

    function 读取确认键坐标() {
        try {
            if (!files.exists(确认键坐标路径)) return null;
            var data = JSON.parse(files.read(确认键坐标路径));
            if (data && data.point && data.point.x != null && data.point.y != null) {
                return { x: Number(data.point.x), y: Number(data.point.y) };
            }
            if (data && data.pathArray && data.pathArray.length > 0) {
                return { x: Number(data.pathArray[0][0]), y: Number(data.pathArray[0][1]) };
            }
            if (data && data.points && data.points.length > 0) {
                return { x: Number(data.points[0].x), y: Number(data.points[0].y) };
            }
        } catch (e) {
            log("读取确认键坐标失败: " + e);
        }
        return null;
    }

    function 刷新确认键展示() {
        当前确认键坐标 = 读取确认键坐标();
        if (当前确认键坐标 && !isNaN(当前确认键坐标.x) && !isNaN(当前确认键坐标.y)) {
            ui.txtCoordBox.setText("(" + 当前确认键坐标.x + ", " + 当前确认键坐标.y + ")");
            ui.txtCoordBox.setTextColor(colors.parseColor("#333333"));
        } else {
            ui.txtCoordBox.setText("获取确认键坐标");
            ui.txtCoordBox.setTextColor(colors.parseColor("#2196F3"));
        }
    }

    function 刷新表单() {
        var data = 存储.读取存储();
        ui.spType.setSelection(类型下标(data.类型));
        ui.inputPwd.setText("");
        刷新输入提示();
        刷新确认键展示();
    }

    function 保留公开配置(data, type) {
        return {
            类型: type || data.类型,
            上滑次数: data.上滑次数,
            按键间隔: data.按键间隔,
            步骤间隔: data.步骤间隔,
        };
    }

    function 已有坐标记录引擎() {
        var all = engines.all();
        for (var i = 0; i < all.length; i++) {
            var src = String(all[i].getSource() || "");
            if (src.indexOf("解锁坐标记录.js") !== -1) return true;
        }
        return false;
    }

    function 启动坐标记录() {
        if (已有坐标记录引擎()) {
            toast("坐标记录器已在运行");
            return;
        }
        auto.waitFor();
        engines.execScriptFile(files.join(根目录, "解锁坐标记录.js"));
        toastLog("已启动坐标记录器");
    }

    function 尝试锁屏() {
        try {
            if (auto.service && auto.service.performGlobalAction) {
                if (auto.service.performGlobalAction(8)) {
                    log("已通过无障碍锁屏");
                    return true;
                }
            }
        } catch (e) {
            log("无障碍锁屏失败: " + e);
        }
        try {
            KeyCode(26);
            log("已发送电源键锁屏");
            return true;
        } catch (e2) {
            log("电源键锁屏失败: " + e2);
        }
        return false;
    }

    function 绑定事件() {
        ui.spType.on("item_selected", function () {
            刷新输入提示();
        });

        ui.btnSave.on("click", function () {
            var type = 当前类型();
            var pwdText = String(ui.inputPwd.getText() || "");
            var data = 存储.读取存储();

            if (!pwdText && !已配置当前类型(data, type)) {
                toast(type === "pin" ? "请先输入数字密码" : "请先输入混合密码");
                return;
            }

            var options = {};
            if (pwdText) {
                if (type === "pin") options.newPin = pwdText;
                else options.newPassword = pwdText;
            }

            存储.保存存储(保留公开配置(data, type), options);
            刷新表单();
            toastLog("已保存");
        });

        ui.btnClear.on("click", function () {
            var type = 当前类型();
            var data = 存储.读取存储();
            var options = type === "pin" ? { newPin: "" } : { newPassword: "" };
            存储.保存存储(保留公开配置(data, type), options);
            刷新表单();
            toastLog(type === "pin" ? "已清除数字密码" : "已清除混合密码");
        });

        ui.txtCoordBox.on("click", function () {
            if (!当前确认键坐标) {
                启动坐标记录();
            }
        });

        ui.btnReRecord.on("click", function () {
            启动坐标记录();
        });

        ui.btnTestUnlock.on("click", function () {
            if (测试中) {
                toast("测试进行中");
                return;
            }
            var data = 存储.读取存储();
            var type = 当前类型();
            if (!已配置当前类型(data, type)) {
                toast("请先保存解锁密码");
                return;
            }
            存储.保存存储(保留公开配置(data, type), {});

            测试中 = true;
            toastLog("将锁屏并测试自动解锁...");
            threads.start(function () {
                try {
                    auto.waitFor();
                    尝试锁屏();
                    sleep(1500);
                    var ok = 解锁模块.唤醒并解锁();
                    toastLog(ok ? "自动解锁测试成功" : "自动解锁测试失败");
                } catch (e) {
                    toastLog("测试异常: " + e);
                    log(e);
                } finally {
                    测试中 = false;
                }
            });
        });
    }

    function 启动() {
        绑定事件();
        刷新表单();
        if (刷新定时器) clearInterval(刷新定时器);
        刷新定时器 = setInterval(function () {
            ui.run(刷新确认键展示);
        }, 2000);
    }

    return {
        启动: 启动,
        刷新表单: 刷新表单,
        刷新确认键展示: 刷新确认键展示,
    };
}

module.exports = {
    创建解锁配置页: 创建解锁配置页,
};
