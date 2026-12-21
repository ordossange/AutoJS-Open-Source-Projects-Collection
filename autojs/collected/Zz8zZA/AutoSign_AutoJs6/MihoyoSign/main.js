/**
 * ============================================================
 * 米游社自动签到 —— 入口文件
 * ------------------------------------------------------------
 * 在 AutoJS6 中运行此文件即可启动。
 *
 * 功能:
 *   1. 设置界面：选择游戏、配置选项、高级设置
 *   2. 点击"开始签到"后执行选中的任务
 *   3. 悬浮窗显示当前步骤 + 结束运行按钮
 *   4. 执行结束后退出米游社 App
 *
 * 启动方式:
 *   在 AutoJS6 App 中打开此文件，点击运行按钮（▶）。
 * ============================================================
 */

"ui";

// ============================================================
// 模块加载
// ============================================================
var logger = require('./core/logger.js');
var settings = require('./core/settings.js');
var registry = require('./tasks/registry.js');
var scheduler = require('./core/task-scheduler.js');
// 注意：变量名不能叫 floaty，否则会覆盖 AutoJS6 全局内置的悬浮窗 API
var floatyUtil = require('./ui/floaty.js');

// ============================================================
// 全局变量
// ============================================================
var taskList = registry.getGroupedSummaries();
var allTaskIds = registry.getAllTaskIds();
var isRunning = false;

// ============================================================
// UI 布局
// ============================================================
ui.layout(
    <vertical padding="12" bg="#f5f5f5">
        <vertical h="*">
            <scroll>
                <vertical>

                    {/* ---------- 标题 ---------- */}
                    <text text="米游社自动签到" textSize="20" textStyle="bold"
                        gravity="center" margin="8 8 8 16" color="#333" />

                    {/* ---------- 任务选择 ---------- */}
                    <text text="选择签到任务" textSize="15" textStyle="bold"
                        margin="4 0 4 4" color="#555" />

                    <vertical id="taskContainer" bg="#ffffff"
                        padding="8" margin="0 0 0 8" radius="6">
                        {/* 任务列表由 JS 动态渲染 */}
                    </vertical>

                    {/* ---------- 执行选项 ---------- */}
                    <text text="执行选项" textSize="15" textStyle="bold"
                        margin="16 12 4 4" color="#555" />

                    <vertical bg="#ffffff" padding="8" margin="0 0 0 8" radius="6">

                        <checkbox id="chkSkipToday" text="已签到的今日跳过" />
                        <checkbox id="chkRandomDelay" text="任务间随机延迟(模拟真人)" />
                        <checkbox id="chkLogToFile" text="日志写入文件" />
                        <checkbox id="chkExitAfterRun" text="执行完成后退出脚本" />

                    </vertical>

                    {/* ---------- 日志级别 ---------- */}
                    <text text="日志级别" textSize="15" textStyle="bold"
                        margin="16 12 4 4" color="#555" />

                    <spinner id="spinnerLogLevel" margin="0 0 0 8" bg="#ffffff"
                        entries="DEBUG|INFO|WARN|ERROR|SILENT" />

                    {/* ---------- 高级设置 ---------- */}
                    <text text="高级设置" textSize="15" textStyle="bold"
                        margin="16 12 4 4" color="#555" />

                    <vertical bg="#ffffff" padding="8" margin="0 0 0 8" radius="6">

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="失败重试次数" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpRetries" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="随机延迟下限(秒)" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpDelayMin" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="随机延迟上限(秒)" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpDelayMax" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="日志保留天数" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpKeepDays" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                    </vertical>

                    {/* ---------- 游戏内登录参数 ---------- */}
                    <text text="游戏内登录参数" textSize="15" textStyle="bold"
                        margin="16 12 4 4" color="#555" />

                    <vertical bg="#ffffff" padding="8" margin="0 0 0 8" radius="6">

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="启动后等待(秒)" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpGStartDelay" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="点击屏幕次数" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpGClickCount" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="点击间隔(秒)" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpGClickInterval" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                        <horizontal gravity="center_vertical" margin="0 2">
                            <text text="退出前停留(秒)" textSize="13" layout_weight="1" color="#333" />
                            <edittext id="inpGExitDelay" textSize="14" w="72"
                                bg="#e8e8e8" inputType="number" gravity="center" padding="4 8" />
                        </horizontal>

                    </vertical>

                    {/* ---------- 操作按钮 ---------- */}
                    <horizontal gravity="center" margin="24 16 24 8">

                        <button id="btnRun" text="开始签到" textSize="16"
                            bg="#4CAF50" textColor="#ffffff"
                            padding="16 8" w="auto" h="48"
                            layout_weight="1" margin="0 0 8 0" />

                        <button id="btnClear" text="清除记录" textSize="14"
                            bg="#FF9800" textColor="#ffffff"
                            padding="12 8" w="auto" h="48" />

                    </horizontal>

                    {/* ---------- 日志输出 ---------- */}
                    <text text="运行日志" textSize="15" textStyle="bold"
                        margin="8 4 4 4" color="#555" />

                    <text id="logOutput" text="就绪，点击「开始签到」运行" textSize="12"
                        bg="#1e1e1e" textColor="#cccccc"
                        padding="8" margin="0 0 16 8" radius="4"
                        h="200" />

                </vertical>
            </scroll>
        </vertical>
    </vertical>
);

// ============================================================
// 动态渲染任务列表（复选框）
// ============================================================
function renderTaskList() {
    var container = ui.taskContainer;
    // 清空容器：AutoJS 的 view 没有 removeAllChildren，需手动遍历移除
    while (container.getChildCount() > 0) {
        container.removeViewAt(0);
    }

    // 读取已保存的配置
    var savedConfig = settings.getAll();
    var savedTasks = savedConfig.accounts && savedConfig.accounts.length > 0
        ? (savedConfig.accounts[0].tasks || [])
        : [];

    // 按分组渲染
    for (var g = 0; g < taskList.length; g++) {
        var group = taskList[g];

        // 分组标题：直接用 new 创建，避免 inflate 内存泄漏
        var groupTitle = new android.widget.TextView(activity);
        groupTitle.setTextSize(14);
        groupTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        groupTitle.setTextColor(android.graphics.Color.parseColor("#666666"));
        groupTitle.setPadding(0, 8, 0, 0);
        groupTitle.setText(group.group);
        container.addView(groupTitle);

        // 分组内的任务
        for (var t = 0; t < group.tasks.length; t++) {
            var task = group.tasks[t];

            var cb = new android.widget.CheckBox(activity);
            cb.setTextSize(14);
            cb.setText(task.name + "  (" + task.description + ")");
            cb.setChecked(savedTasks.indexOf(task.id) >= 0);
            // 用 setTag 存 task id
            cb.setTag(task.id);
            var lp = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT
            );
            lp.setMargins(0, 2, 0, 0);
            cb.setLayoutParams(lp);
            container.addView(cb);
        }
    }
}

renderTaskList();

// ============================================================
// 恢复已保存的配置
// ============================================================
function loadSavedOptions() {
    var cfg = settings.getAll();

    ui.chkSkipToday.setChecked(cfg.skipIfDoneToday !== false);
    ui.chkRandomDelay.setChecked(cfg.randomDelay !== false);
    ui.chkLogToFile.setChecked(cfg.logToFile !== false);
    ui.chkExitAfterRun.setChecked(cfg.exitAfterRun === true);

    // 日志级别下拉框
    var levelNames = ['DEBUG', 'INFO', 'WARN', 'ERROR', 'SILENT'];
    var currentLevel = cfg.logLevel || 'INFO';
    var selectedIndex = 1;
    for (var i = 0; i < levelNames.length; i++) {
        if (levelNames[i] === currentLevel) {
            selectedIndex = i;
            break;
        }
    }
    ui.spinnerLogLevel.setSelection(selectedIndex);

    // 高级设置输入框
    ui.inpRetries.setText(String(cfg.taskRetries || 0));
    ui.inpDelayMin.setText(String(Math.round((cfg.randomDelayMin || 2000) / 1000)));
    ui.inpDelayMax.setText(String(Math.round((cfg.randomDelayMax || 6000) / 1000)));
    ui.inpKeepDays.setText(String(cfg.logKeepDays || 7));

    // 游戏内登录参数输入框
    ui.inpGStartDelay.setText(String(Math.round((cfg.gameLoginStartDelay || 15000) / 1000)));
    ui.inpGClickCount.setText(String(cfg.gameLoginClickCount || 5));
    ui.inpGClickInterval.setText(String(Math.round((cfg.gameLoginClickInterval || 3000) / 1000)));
    ui.inpGExitDelay.setText(String(Math.round((cfg.gameLoginExitDelay || 15000) / 1000)));
}

loadSavedOptions();

// ============================================================
// 更新控制台日志
// ============================================================
function updateLogOutput(text) {
    ui.run(function () {
        var current = ui.logOutput.getText();
        var lines = current.split('\n');
        if (lines.length > 50) {
            lines = lines.slice(lines.length - 50);
        }
        lines.push('[' + getTimeStr() + '] ' + text);
        ui.logOutput.setText(lines.join('\n'));
        ui.logOutput.scrollTo(0, 999999);
    });
}

function getTimeStr() {
    var d = new Date();
    return ''
        + pad2(d.getHours()) + ':'
        + pad2(d.getMinutes()) + ':'
        + pad2(d.getSeconds());
}

function pad2(n) {
    return n < 10 ? '0' + n : '' + n;
}

// ============================================================
// 保存当前配置到存储
// ============================================================
function saveCurrentConfig() {
    // 收集选中的任务
    var selectedTasks = [];
    for (var i = 0; i < ui.taskContainer.getChildCount(); i++) {
        var child = ui.taskContainer.getChildAt(i);
        if (child instanceof android.widget.CheckBox) {
            if (child.isChecked()) {
                selectedTasks.push(child.getTag());
            }
        }
    }

    // 读取高级设置输入框，非法输入自动回退默认值
    function parseNumber(input, fallback) {
        var value = parseInt(input.getText().toString().trim(), 10);
        return isNaN(value) || value < 0 ? fallback : value;
    }

    // 更新配置
    settings.update({
        skipIfDoneToday: ui.chkSkipToday.isChecked(),
        randomDelay: ui.chkRandomDelay.isChecked(),
        logToFile: ui.chkLogToFile.isChecked(),
        exitAfterRun: ui.chkExitAfterRun.isChecked(),
        logLevel: ['DEBUG', 'INFO', 'WARN', 'ERROR', 'SILENT'][ui.spinnerLogLevel.getSelectedItemPosition()],
        taskRetries: parseNumber(ui.inpRetries, 0),
        randomDelayMin: parseNumber(ui.inpDelayMin, 2) * 1000,
        randomDelayMax: parseNumber(ui.inpDelayMax, 6) * 1000,
        logKeepDays: parseNumber(ui.inpKeepDays, 7),

        // 游戏内登录参数（秒转毫秒）
        gameLoginStartDelay: parseNumber(ui.inpGStartDelay, 15) * 1000,
        gameLoginClickCount: parseNumber(ui.inpGClickCount, 5),
        gameLoginClickInterval: parseNumber(ui.inpGClickInterval, 3) * 1000,
        gameLoginExitDelay: parseNumber(ui.inpGExitDelay, 15) * 1000,
    });

    // 更新账号任务列表（使用默认账号）
    var accounts = settings.getAccounts();
    if (accounts.length === 0) {
        settings.addAccount({ name: '当前米游社账号', tasks: selectedTasks });
    } else {
        settings.updateAccount(accounts[0].id, { tasks: selectedTasks });
    }

    return selectedTasks;
}

// ============================================================
// 悬浮窗管理
// ============================================================
var floatyShown = false;

function showFloaty(text) {
    if (!floatyShown) {
        floatyUtil.show(text);
        floatyUtil.onStop(function () {
            // 点击悬浮窗的"结束运行"按钮
            stopSignRun();
        });
        floatyShown = true;
    } else {
        floatyUtil.setText(text);
    }
}

function updateFloaty(text) {
    if (floatyShown) { floatyUtil.setText(text); }
}

/**
 * 停止签到运行
 * 由悬浮窗"结束运行"按钮触发，尽力清理后退出
 */
var stopRequested = false;
function stopSignRun() {
    if (stopRequested) { return; }
    stopRequested = true;
    updateLogOutput('用户请求停止，正在清理...');

    try {
        // 关闭悬浮窗
        floatyUtil.close();
        floatyShown = false;
        // 退出米游社 App
        uiHelperCloseMihoyo();
        // 关闭设置界面
        ui.finish();
    } catch (e) {
        console.error('停止脚本时出错: ' + e);
    }

    // 强制退出脚本
    setTimeout(function () {
        engines.execScript('exit', 'engines.myEngine().forceStop()');
    }, 1500);
}

// 复用 ui-helper 的退出逻辑
function uiHelperCloseMihoyo() {
    try {
        var h = require('./tasks/ui-helper.js');
        if (h && typeof h.closeApp === 'function') {
            h.closeApp();
        }
    } catch (e) {
        console.warn('退出米游社 App 失败: ' + e);
    }
}

// ============================================================
// 按钮事件
// ============================================================

// ---------- 开始签到 ----------
ui.btnRun.on('click', function () {
    if (isRunning) { return; }

    // 保存配置
    var selectedTasks = saveCurrentConfig();

    if (selectedTasks.length === 0) {
        toastLog('请至少选择一个签到任务');
        return;
    }

    // 应用日志配置
    var cfg = settings.getAll();
    logger.configure({
        level: cfg.logLevel || 'INFO',
        writeToFile: cfg.logToFile !== false,
        keepDays: cfg.logKeepDays || 7,
    });

    // 禁用按钮，防止重复点击
    isRunning = true;
    ui.btnRun.setEnabled(false);
    ui.btnRun.setText('执行中...');
    ui.logOutput.setText('');

    // 显示悬浮窗
    showFloaty('开始执行签到...');

    // 注册悬浮窗进度回调
    scheduler.setOnStepUpdate(function (text) {
        updateFloaty(text);
    });

    // 在子线程中执行签到
    threads.start(function () {
        updateLogOutput('开始执行签到任务...');
        updateLogOutput('选中任务: ' + selectedTasks.join(', '));

        // 使用第一个账号执行
        var accounts = settings.getEnabledAccounts();
        if (accounts.length === 0) {
            updateLogOutput('错误: 没有可执行的账号，请先添加账号');
            ui.run(function () {
                ui.btnRun.setEnabled(true);
                ui.btnRun.setText('开始签到');
            });
            isRunning = false;
            floatyUtil.close();
            floatyShown = false;
            return;
        }

        var report = scheduler.run({
            accountIds: [accounts[0].id],
            taskIds: selectedTasks,
            onProgress: function (progress) {
                if (progress.phase === 'account_start') {
                    updateLogOutput('--- 开始处理: ' + progress.account.name + ' ---');
                    updateFloaty('正在处理: ' + progress.account.name);
                } else if (progress.phase === 'task_start') {
                    updateLogOutput('→ 执行: ' + progress.task.name);
                    updateFloaty('进行中: ' + progress.task.name);
                } else if (progress.phase === 'task_end') {
                    var icon = progress.result.success ? '✓' : '✗';
                    updateLogOutput(icon + ' ' + progress.task.name + ': ' + progress.result.message);
                } else if (progress.phase === 'all_done') {
                    var r = progress.report;
                    updateLogOutput('----------------------------------------');
                    updateLogOutput('执行完毕! 新签到: ' + r.success
                        + ', 已签到: ' + r.alreadyDone
                        + ', 跳过: ' + r.skipped
                        + ', 失败: ' + r.failed);
                    updateLogOutput('总耗时: ' + Math.round(r.elapsed / 1000) + ' 秒');
                }
            },
        });

        // 执行完毕：关闭悬浮窗、退出米游社 App
        updateFloaty('执行完成，正在清理...');
        floatyUtil.close();
        floatyShown = false;
        uiHelperCloseMihoyo();

        // 恢复按钮
        ui.run(function () {
            ui.btnRun.setEnabled(true);
            ui.btnRun.setText('开始签到');
        });
        isRunning = false;
        stopRequested = false;

        // 弹窗汇总
        if (cfg.notifyByToast !== false) {
            var msg = '签到完成: 成功 ' + report.success
                + ', 已签到 ' + report.alreadyDone
                + ', 失败 ' + report.failed
                + ' (' + Math.round(report.elapsed / 1000) + '秒)';
            toastLog(msg);
        }

        // 自动退出
        if (cfg.exitAfterRun === true) {
            updateLogOutput('配置了执行后退出，即将退出脚本');
            setTimeout(function () {
                engines.execScript('exit', 'engines.myEngine().forceStop()');
            }, 2000);
        }
    });
});

// ---------- 清除记录 ----------
ui.btnClear.on('click', function () {
    var dialog = dialogs.build({
        title: '确认清除',
        content: '清除后将重新开始所有任务的签到，确定吗？',
        positive: '确定',
        negative: '取消',
    }).on('positive', function () {
        settings.clearTaskRecords();
        toastLog('签到记录已清除');
        updateLogOutput('已清除所有签到记录，下次运行会重新签到');
    }).show();
});

// ============================================================
// 监听返回键
// ============================================================
var backPressTime = 0;
ui.emitter.on('back_pressed', function (e) {
    var now = Date.now();
    if (now - backPressTime < 2000) {
        e.consumed = true;
        ui.finish();
        return;
    }
    backPressTime = now;
    toastLog('再按一次退出');
    e.consumed = true;
});