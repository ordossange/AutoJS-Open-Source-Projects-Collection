"ui";

var logger = require('./core/logger.js');
var settings = require('./core/settings.js');
var registry = require('./tasks/registry.js');
var scheduler = require('./core/task-scheduler.js');
var floatyUtil = require('./ui/floaty.js');

var taskList = registry.getGroupedSummaries();
var allTaskIds = registry.getAllTaskIds();
var isRunning = false;

// ============================================================
// UI 布局
// ============================================================
ui.layout(
    <vertical padding="12" bg="#f5f5f5">
        <scroll>
            <vertical>

                <text text="聚合签到" textSize="20" textStyle="bold"
                    gravity="center" margin="8 8 8 16" color="#333" />

                <text text="选择签到任务" textSize="15" textStyle="bold"
                    margin="4 0 4 4" color="#555" />

                <vertical id="taskContainer" bg="#ffffff"
                    padding="8" margin="0 0 0 8" radius="6" />

                <text text="执行选项" textSize="15" textStyle="bold"
                    margin="16 12 4 4" color="#555" />

                <vertical bg="#ffffff" padding="8" margin="0 0 0 8" radius="6">
                    <checkbox id="chkSkipToday" text="已签到的今日跳过" />
                    <checkbox id="chkRandomDelay" text="任务间随机延迟" />
                    <checkbox id="chkLogToFile" text="日志写入文件" />
                    <checkbox id="chkExitAfterRun" text="执行完成后退出脚本" />
                </vertical>

                <text text="日志级别" textSize="15" textStyle="bold"
                    margin="16 12 4 4" color="#555" />

                <spinner id="spinnerLogLevel" margin="0 0 0 8" bg="#ffffff"
                    entries="DEBUG|INFO|WARN|ERROR|SILENT" />

                <horizontal gravity="center" margin="24 16 24 8">
                    <button id="btnRun" text="开始签到" textSize="16"
                        bg="#4CAF50" textColor="#ffffff"
                        padding="16 8" w="auto" h="48"
                        layout_weight="1" margin="0 0 8 0" />
                    <button id="btnClear" text="清除记录" textSize="14"
                        bg="#FF9800" textColor="#ffffff"
                        padding="12 8" w="auto" h="48" />
                </horizontal>

                <text text="运行日志" textSize="15" textStyle="bold"
                    margin="8 4 4 4" color="#555" />

                <text id="logOutput" text="就绪，点击「开始签到」运行" textSize="12"
                    bg="#1e1e1e" textColor="#cccccc"
                    padding="8" margin="0 0 16 8" radius="4" h="200" />

            </vertical>
        </scroll>
    </vertical>
);

// ============================================================
// 渲染任务列表（可折叠分组）
// ============================================================
function renderTaskList() {
    var container = ui.taskContainer;
    while (container.getChildCount() > 0) { container.removeViewAt(0); }

    var savedConfig = settings.getAll();
    var savedTasks = savedConfig.accounts && savedConfig.accounts.length > 0
        ? (savedConfig.accounts[0].tasks || []) : [];
    // 父容器的勾选状态单独保存（因为父任务没有 ui 引擎，不在 tasks 里）
    var savedParents = savedConfig.checkedParents || [];

    for (var g = 0; g < taskList.length; g++) {
        var group = taskList[g];
        var groupTitle = ui.inflate(
            <text textSize="14" textStyle="bold" color="#666" margin="8 4 4 0" />
        );
        groupTitle.setText(group.group);
        container.addView(groupTitle);

        // 主任务和子功能分开
        var mainTasks = [];
        var subTasks = [];
        for (var t = 0; t < group.tasks.length; t++) {
            var task = group.tasks[t];
            if (task.name.indexOf(' - ') >= 0) {
                subTasks.push(task);
            } else {
                mainTasks.push(task);
            }
        }

        // 如果只有子任务（如支付宝、淘宝没有主任务），直接渲染子任务
        if (mainTasks.length === 0 && subTasks.length > 0) {
            for (var st = 0; st < subTasks.length; st++) {
                var sub = subTasks[st];
                var cb = ui.inflate(
                    <checkbox id={"chk_" + sub.id} margin="0 1 0 0" />
                );
                cb.setText('└ ' + sub.name.split(' - ')[1] + '  (' + sub.description + ')');
                cb.setChecked(savedTasks.indexOf(sub.id) >= 0);
                cb.setTag(sub.id);
                container.addView(cb);
            }
            continue;
        }

        // 先渲染主任务
        for (var m = 0; m < mainTasks.length; m++) {
            var task = mainTasks[m];
            var cb = ui.inflate(
                <checkbox id={"chk_" + task.id} margin="0 1 0 0" />
            );
            cb.setText(task.name + '  (' + task.description + ')');
            // 主任务的勾选状态从 checkedParents 恢复
            var mainChecked = savedParents.indexOf(task.id) >= 0;
            cb.setChecked(mainChecked);
            cb.setTag(task.id);
            container.addView(cb);

            // 子功能容器（主任务已勾选时默认展开）
            var subContainer = ui.inflate(
                <vertical id={"sub_" + task.id} margin="0 0 0 4" />
            );
            subContainer.setVisibility(mainChecked ? 0 : 8); // VISIBLE / GONE
            container.addView(subContainer);

            // 渲染子功能
            for (var s = 0; s < subTasks.length; s++) {
                var sub = subTasks[s];
                // 用 horizontal 包裹，左侧空白占位实现缩进
                var row = ui.inflate(
                    <horizontal>
                        <frame w="36" h="1" />
                        <checkbox id={"chk_" + sub.id} />
                    </horizontal>
                );
                // 找到 row 里的 checkbox
                var subCb = null;
                for (var ci = 0; ci < row.getChildCount(); ci++) {
                    var cc = row.getChildAt(ci);
                    if (cc instanceof android.widget.CheckBox) { subCb = cc; break; }
                }
                if (subCb) {
                    subCb.setText('└ ' + sub.name.split(' - ')[1] + '  (' + sub.description + ')');
                    subCb.setChecked(savedTasks.indexOf(sub.id) >= 0);
                    subCb.setTag(sub.id);
                }
                subContainer.addView(row);
            }

            // 主 checkbox 点击时切换子功能区域的显示/隐藏
            (function (containerView, mainCb) {
                mainCb.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener({
                    onCheckedChanged: function (buttonView, isChecked) {
                        containerView.setVisibility(isChecked ? 0 : 8); // VISIBLE / GONE
                    }
                }));
            })(subContainer, cb);
        }
    }
}

renderTaskList();

// ============================================================
// 加载配置
// ============================================================
function loadSavedOptions() {
    var cfg = settings.getAll();
    ui.chkSkipToday.setChecked(cfg.skipIfDoneToday !== false);
    ui.chkRandomDelay.setChecked(cfg.randomDelay !== false);
    ui.chkLogToFile.setChecked(cfg.logToFile !== false);
    ui.chkExitAfterRun.setChecked(cfg.exitAfterRun === true);

    var levelNames = ['DEBUG', 'INFO', 'WARN', 'ERROR', 'SILENT'];
    var currentLevel = cfg.logLevel || 'INFO';
    var selectedIndex = 1;
    for (var i = 0; i < levelNames.length; i++) {
        if (levelNames[i] === currentLevel) { selectedIndex = i; break; }
    }
    ui.spinnerLogLevel.setSelection(selectedIndex);
}

loadSavedOptions();

// ============================================================
// 日志更新
// ============================================================
function updateLog(text) {
    ui.run(function () {
        var current = ui.logOutput.getText();
        var lines = current.split('\n');
        if (lines.length > 50) { lines = lines.slice(lines.length - 50); }
        lines.push('[' + getTimeStr() + '] ' + text);
        ui.logOutput.setText(lines.join('\n'));
        ui.logOutput.scrollTo(0, 999999);
    });
}

function getTimeStr() {
    var d = new Date();
    return pad2(d.getHours()) + ':' + pad2(d.getMinutes()) + ':' + pad2(d.getSeconds());
}
function pad2(n) { return n < 10 ? '0' + n : '' + n; }

// ============================================================
// 保存配置
// ============================================================
function saveCurrentConfig() {
    var checkedIds = [];
    function collectCheckboxes(view) {
        if (view instanceof android.widget.CheckBox) {
            if (view.isChecked()) { checkedIds.push(String(view.getTag())); }
        } else if (view instanceof android.view.ViewGroup) {
            for (var i = 0; i < view.getChildCount(); i++) {
                collectCheckboxes(view.getChildAt(i));
            }
        }
    }
    collectCheckboxes(ui.taskContainer);

    // ---- 第一步：过滤掉未勾选父任务的子任务 ----
    // 各分组的父任务 id（容器任务，勾选后才展开并允许执行子任务）
    var parentIds = ['xiaomi_community', 'taobao'];
    var enabledIds = checkedIds.filter(function (id) {
        for (var p = 0; p < parentIds.length; p++) {
            var parentId = parentIds[p];
            // 子任务格式：<父id>_<子类型>
            if (id !== parentId && id.indexOf(parentId + '_') === 0) {
                // 是子任务：父任务必须也被勾选
                return checkedIds.indexOf(parentId) >= 0;
            }
        }
        return true;
    });

    // ---- 第二步：拆分为"可执行任务"和"父容器勾选状态" ----
    // 父容器没有 ui 引擎，不参与执行，但需要单独保存勾选状态，
    // 否则下次打开界面时主选项会丢失勾选、子任务也跟着收起来。
    var selectedTasks = [];
    var checkedParents = [];
    for (var i = 0; i < enabledIds.length; i++) {
        var id = enabledIds[i];
        if (parentIds.indexOf(id) >= 0) {
            checkedParents.push(id);
            continue;
        }
        var task = registry.getTask(id);
        if (task && task.engines && typeof task.engines.ui === 'function') {
            selectedTasks.push(id);
        }
    }

    settings.update({
        skipIfDoneToday: ui.chkSkipToday.isChecked(),
        randomDelay: ui.chkRandomDelay.isChecked(),
        logToFile: ui.chkLogToFile.isChecked(),
        exitAfterRun: ui.chkExitAfterRun.isChecked(),
        logLevel: ['DEBUG', 'INFO', 'WARN', 'ERROR', 'SILENT'][ui.spinnerLogLevel.getSelectedItemPosition()],
        // 单独持久化父容器的勾选状态
        checkedParents: checkedParents,
    });

    var accounts = settings.getAccounts();
    if (accounts.length === 0) {
        settings.addAccount({ name: '默认账号', tasks: selectedTasks });
    } else {
        settings.updateAccount(accounts[0].id, { tasks: selectedTasks });
    }
    return selectedTasks;
}

// ============================================================
// 悬浮窗
// ============================================================
var floatyShown = false;
function showFloaty(text) {
    if (!floatyShown) {
        floatyUtil.show(text);
        floatyUtil.onStop(function () { stopSignRun(); });
        floatyShown = true;
    } else { floatyUtil.setText(text); }
}
function updateFloaty(text) { if (floatyShown) { floatyUtil.setText(text); } }

var stopRequested = false;
function stopSignRun() {
    if (stopRequested) { return; }
    stopRequested = true;
    updateLog('用户请求停止，正在清理...');
    floatyUtil.close();
    floatyShown = false;
    ui.finish();
    setTimeout(function () { engines.execScript('exit', 'engines.myEngine().forceStop()'); }, 1500);
}

// ============================================================
// 按钮事件
// ============================================================
ui.btnRun.on('click', function () {
    if (isRunning) { return; }
    var selectedTasks = saveCurrentConfig();
    if (selectedTasks.length === 0) { toastLog('请至少选择一个签到任务'); return; }

    var cfg = settings.getAll();
    logger.configure({
        level: cfg.logLevel || 'INFO',
        writeToFile: cfg.logToFile !== false,
        keepDays: cfg.logKeepDays || 7,
    });

    isRunning = true;
    ui.btnRun.setEnabled(false);
    ui.btnRun.setText('执行中...');
    ui.logOutput.setText('');

    showFloaty('开始执行签到...');
    scheduler.setOnStepUpdate(function (text) { updateFloaty(text); });

    threads.start(function () {
        updateLog('开始执行签到任务...');
        updateLog('选中任务: ' + selectedTasks.join(', '));

        var accounts = settings.getEnabledAccounts();
        if (accounts.length === 0) {
            updateLog('错误: 没有可执行的账号');
            ui.run(function () { ui.btnRun.setEnabled(true); ui.btnRun.setText('开始签到'); });
            isRunning = false; floatyUtil.close(); floatyShown = false;
            return;
        }

        var report = scheduler.run({
            accountIds: [accounts[0].id],
            taskIds: selectedTasks,
            onProgress: function (progress) {
                if (progress.phase === 'task_start') {
                    updateLog('→ 执行: ' + progress.task.name);
                    updateFloaty('进行中: ' + progress.task.name);
                } else if (progress.phase === 'task_end') {
                    updateLog((progress.result.success ? '✓' : '✗') + ' ' + progress.task.name + ': ' + progress.result.message);
                } else if (progress.phase === 'all_done') {
                    var r = progress.report;
                    updateLog('执行完毕! 成功: ' + r.success + ', 已签到: ' + r.alreadyDone + ', 跳过: ' + r.skipped + ', 失败: ' + r.failed);
                    updateLog('总耗时: ' + Math.round(r.elapsed / 1000) + ' 秒');
                }
            },
        });

        updateFloaty('执行完成');
        floatyUtil.close();
        floatyShown = false;
        stopRequested = false;

        // 执行完成后回到桌面（退出打开的 App）
        try { home(); } catch (e) {}

        ui.run(function () { ui.btnRun.setEnabled(true); ui.btnRun.setText('开始签到'); });
        isRunning = false;

        if (cfg.notifyByToast !== false) {
            toastLog('签到完成: 成功 ' + report.success + ', 失败 ' + report.failed);
        }
        if (cfg.exitAfterRun === true) {
            setTimeout(function () { engines.execScript('exit', 'engines.myEngine().forceStop()'); }, 2000);
        }
    });
});

ui.btnClear.on('click', function () {
    dialogs.build({
        title: '确认清除',
        content: '清除后将重新开始所有任务的签到，确定吗？',
        positive: '确定', negative: '取消',
    }).on('positive', function () {
        settings.clearTaskRecords();
        toastLog('签到记录已清除');
        updateLog('已清除所有签到记录');
    }).show();
});

var backPressTime = 0;
ui.emitter.on('back_pressed', function (e) {
    var now = Date.now();
    if (now - backPressTime < 2000) { e.consumed = true; ui.finish(); return; }
    backPressTime = now;
    toastLog('再按一次退出');
    e.consumed = true;
});