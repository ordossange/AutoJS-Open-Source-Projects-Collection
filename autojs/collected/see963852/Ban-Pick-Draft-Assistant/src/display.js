// FIX: fixed center content-panel positioning and display unassigned roles safely.
// Floating window rendering.
function formatScore(value) {
    value = toNumber(value, 0);
    return (value >= 0 ? "+" : "") + value.toFixed(1);
}

function heroLabel(heroId) {
    var hero = heroById[heroId];
    return hero ? hero.name : String(heroId);
}

function groupForRole(role, rec) {
    var groups = (rec && rec.allyByRole) || [];
    for (var i = 0; i < groups.length; i++) {
        if (groups[i].role === role) return groups[i];
    }
    return { role: role, entries: [] };
}

function visibilityValue(visible) {
    return visible ? android.view.View.VISIBLE : android.view.View.GONE;
}

function setVisible(view, visible) {
    if (view) view.setVisibility(visibilityValue(visible));
}

function setWindowVisible(win, visible) {
    if (!win || !win.root) return;
    setVisible(win.root, visible);
}

function showLineupTextWindow() {
    setWindowVisible(resultWin, false);
    setWindowVisible(textWin, true);
    setTextWinPosition(); // FIX: lineup panel stays in the fixed center safe zone.
}

function showRecommendationWindow() {
    setWindowVisible(textWin, false);
    setWindowVisible(resultWin, true);
    setResultWinPosition(); // FIX: recommendation panel stays below topBar in the fixed safe zone.
}

function hideContentWindows(clearText) {
    if (clearText && textWin) {
        textWin.txtAlly.setText("");
        textWin.txtEnemy.setText("");
    }
    setWindowVisible(textWin, false);
    setWindowVisible(resultWin, false);
}

function ensureActiveResultView() {
    activeView = activeView || "topRank";
}

function updateFloatText(recognition) {
    ui.run(function() {
        if (!recognition) {
            if (lineupVisible) setWindowVisible(textWin, false);
            return;
        }
        textWin.titleAlly.setText("我方陣容");
        textWin.titleEnemy.setText("敵方陣容");
        textWin.txtAlly.setText(recognition.allyNames.length ? recognition.allyNames.join(" / ") : "未識別");
        textWin.txtEnemy.setText(recognition.enemyNames.length ? recognition.enemyNames.join(" / ") : "未識別");
        if (lineupVisible) showLineupTextWindow();
    });
}

function toggleLineupPanel() {
    lineupVisible = !lineupVisible;
    ui.run(function() {
        if (lineupVisible) {
            activeView = null;
            showLineupTextWindow();
        } else {
            ensureActiveResultView();
            showRecommendationWindow();
            renderActiveView();
        }
        applyTopBarStyle();
    });
    if (lineupVisible) recenterWindowsLater();
}

function viewTitle(viewKey) {
    if (viewKey === "topRank") return "Top 推薦";
    return (ROLE_LABELS[viewKey] || "分路") + " 推薦";
}

function entriesForView(viewKey) {
    if (!lastRecognition) return [];
    var rec = lastRecommendation;
    if (!rec) return []; // DATA_DRIVEN: 數據驅動重構 - never run optimal recompute inside render/UI thread.
    var limit = resultLimit();
    if (viewKey === "topRank") {
        return (rec.allyTop || []).slice(0, 4); // DATA_DRIVEN: 數據驅動重構 - TOP 顯示前四組完整陣容。
    }
    var roleEntries = groupForRole(viewKey, rec).entries;
    return limit === "all" ? roleEntries : roleEntries.slice(0, limit);
}

function resultLimit() {
    if (profile.settings.resultLimit === "all") return "all";
    return profile.settings.resultLimit === 3 ? 3 : 5;
}

function isCompactResult() {
    return profile.settings.resultCompact === true;
}

function clearResultList() {
    if (resultWin && resultWin.resultList) resultWin.resultList.removeAllViews(); // FIXED: dynamic rows replace fixed 30-row layout.
}

function parseUiColor(color) {
    return colors.parseColor(color || UI_COLORS.muted);
}

function newText(text, sizeSp, color, bold) {
    var tv = new android.widget.TextView(context);
    tv.setText(text || "");
    tv.setTextSize(sizeSp);
    tv.setTextColor(parseUiColor(color || UI_COLORS.muted));
    tv.setIncludeFontPadding(false);
    tv.setSingleLine(false);
    if (bold) tv.setTypeface(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD);
    return tv;
}

function setTextMargins(view, left, top, right, bottom) {
    var params = view.getLayoutParams();
    if (!params) params = new android.widget.LinearLayout.LayoutParams(-1, -2);
    params.setMargins(dp2px(left || 0), dp2px(top || 0), dp2px(right || 0), dp2px(bottom || 0));
    view.setLayoutParams(params);
}

function scoreLineText(label, target, value) {
    value = toNumber(value, 0);
    var valueText = formatScore(value);
    var text = label + (target ? " " + target : "") + " " + valueText;
    return { text: text, valueText: valueText };
}

function coloredScoreLine(label, target, value, labelColor, valueColor) {
    var info = scoreLineText(label, target, value);
    var span = new android.text.SpannableString(info.text);
    var labelEnd = String(label || "").length;
    var valueStart = Math.max(0, info.text.length - info.valueText.length);
    span.setSpan(new android.text.style.ForegroundColorSpan(parseUiColor(labelColor)), 0, labelEnd, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    span.setSpan(new android.text.style.ForegroundColorSpan(parseUiColor(valueColor)), valueStart, info.text.length, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    return span;
}

function addDetailText(container, item) {
    var tv = newText("", 10, UI_COLORS.muted, false);
    tv.setText(coloredScoreLine(item.label, item.target, item.value, item.labelColor, item.valueColor));
    setTextMargins(tv, 0, 1, 0, 0);
    container.addView(tv);
}

function valueColor(value) {
    return toNumber(value, 0) >= 0 ? UI_COLORS.positive : UI_COLORS.negative;
}

function detailItem(label, target, value, labelColor, valueColorOverride) {
    return {
        label: label,
        target: target || "",
        value: toNumber(value, 0),
        labelColor: labelColor,
        valueColor: valueColorOverride || valueColor(value)
    };
}

function pushCounterDetails(items, score) {
    var details = (score && score.counterDetails) || [];
    var pushed = false;
    for (var i = 0; i < details.length; i++) {
        var value = toNumber(details[i].value, 0);
        if (Math.abs(value) < 0.5) continue;
        pushed = true;
        if (value >= 0) items.push(detailItem("克制敵方", heroLabel(details[i].heroId), value, UI_COLORS.counter, UI_COLORS.positive));
        else items.push(detailItem("怕敵方", heroLabel(details[i].heroId), value, UI_COLORS.negative, UI_COLORS.negative));
    }
    if (!pushed && Math.abs(toNumber(score.counterScore, 0)) >= 0.5) {
        items.push(detailItem("克制敵方", "已知陣容", score.counterScore, UI_COLORS.counter, valueColor(score.counterScore)));
    }
}

function pushPartnerDetails(items, score) {
    var details = (score && score.partnerDetails) || [];
    var pushed = false;
    for (var i = 0; i < details.length; i++) {
        var value = toNumber(details[i].value, 0);
        if (Math.abs(value) < 0.5) continue;
        pushed = true;
        if (value >= 0) items.push(detailItem("搭檔我方", heroLabel(details[i].heroId), value, UI_COLORS.partner, UI_COLORS.positive));
        else items.push(detailItem("弱搭我方", heroLabel(details[i].heroId), value, UI_COLORS.faint, UI_COLORS.faint));
    }
    if (!pushed && Math.abs(toNumber(score.partnerScore, 0)) >= 0.5) {
        items.push(detailItem("搭檔我方", "已選隊友", score.partnerScore, UI_COLORS.partner, valueColor(score.partnerScore)));
    }
}

function addAggregateItem(items, label, target, value, labelColor, valueColorOverride) {
    value = toNumber(value, 0);
    if (Math.abs(value) < 0.5) return;
    items.push(detailItem(label, target, value, labelColor, valueColorOverride));
}

function detailItemsForEntry(entry) {
    var score = entry.score || {};
    var items = [];
    pushCounterDetails(items, score);
    pushPartnerDetails(items, score);
    addAggregateItem(items, "基礎強度", "", score.baseScore, UI_COLORS.title, valueColor(score.baseScore));
    if (Math.abs(toNumber(score.riskPenalty, 0)) >= 0.5) {
        items.push(detailItem("風險懲罰", "", -Math.abs(toNumber(score.riskPenalty, 0)), UI_COLORS.negative, UI_COLORS.negative));
    }
    return items;
}

function displayRoleForEntry(entry) {
    if (!entry || !entry.hero) return null;
    var role = entry.assignedRole || entry.role || primaryRole(entry.hero);
    return roleShare(entry.hero, role) > 0 ? role : primaryRole(entry.hero);
}

function bestCompactItem(entry) {
    if (entry && entry.score && entry.score.isTeamCombo) return detailItem("陣容組合", "", entry.score.total, UI_COLORS.partner, valueColor(entry.score.total));
    var items = detailItemsForEntry(entry);
    if (!items.length) return detailItem("基礎強度", "", toNumber(entry.score && entry.score.baseScore, 0), UI_COLORS.title, valueColor(entry.score && entry.score.baseScore));
    items.sort(function(a, b) { return Math.abs(b.value) - Math.abs(a.value); });
    return items[0];
}

function createTeamHeroScoreBlock(teamEntry, columnIndex) {
    var block = new android.widget.LinearLayout(context);
    block.setOrientation(android.widget.LinearLayout.VERTICAL);
    block.setPadding(dp2px(5), dp2px(5), dp2px(5), dp2px(5));
    var blockParams = new android.widget.LinearLayout.LayoutParams(0, -2);
    blockParams.weight = 1;
    blockParams.setMargins(columnIndex === 0 ? 0 : dp2px(4), dp2px(4), 0, 0);
    block.setLayoutParams(blockParams);
    try {
        var bg = new android.graphics.drawable.GradientDrawable();
        bg.setColor(parseUiColor("#660B1220"));
        bg.setCornerRadius(dp2px(3));
        block.setBackground(bg);
    } catch (e) {}

    var header = new android.widget.LinearLayout(context);
    header.setOrientation(android.widget.LinearLayout.HORIZONTAL);
    header.setGravity(android.view.Gravity.CENTER_VERTICAL);
    header.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));

    var score = teamEntry.score || {};
    var tier = score.tierLabel ? score.tierLabel + " " : "";
    var role = displayRoleForEntry(teamEntry);
    var title = tier + teamEntry.hero.name + (role ? "(" + (ROLE_LABELS[role] || role) + ")" : "");
    var nameText = newText(title, 12, UI_COLORS.hero, true);
    var nameParams = new android.widget.LinearLayout.LayoutParams(0, -2);
    nameParams.weight = 1;
    nameText.setLayoutParams(nameParams);

    var total = toNumber(score.total, 0);
    var scoreText = newText(formatScore(total), 11, total >= 0 ? UI_COLORS.positive : UI_COLORS.negative, true);
    scoreText.setGravity(android.view.Gravity.RIGHT);
    scoreText.setLayoutParams(new android.widget.LinearLayout.LayoutParams(dp2px(44), -2));

    header.addView(nameText);
    header.addView(scoreText);
    block.addView(header);

    var details = detailItemsForEntry({ hero: teamEntry.hero, role: teamEntry.assignedRole, score: score });
    for (var i = 0; i < details.length; i++) addDetailText(block, details[i]);
    return block;
}

function createTeamComboDetailRow(comboHeroes) {
    var row = new android.widget.LinearLayout(context);
    row.setOrientation(android.widget.LinearLayout.HORIZONTAL);
    row.setGravity(android.view.Gravity.TOP);
    row.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));
    for (var i = 0; i < comboHeroes.length && i < 5; i++) {
        if (comboHeroes[i] && comboHeroes[i].score) row.addView(createTeamHeroScoreBlock(comboHeroes[i], i));
    }
    return row;
}

function createHeroBlock(index, entry) {
    var block = new android.widget.LinearLayout(context);
    block.setOrientation(android.widget.LinearLayout.VERTICAL);
    block.setPadding(dp2px(4), dp2px(6), dp2px(4), dp2px(6));
    var blockParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
    blockParams.setMargins(0, 0, 0, dp2px(4));
    block.setLayoutParams(blockParams);

    try {
        var bg = new android.graphics.drawable.GradientDrawable();
        bg.setColor(parseUiColor("#240B1220"));
        bg.setCornerRadius(dp2px(4));
        block.setBackground(bg);
    } catch (e) {}

    var header = new android.widget.LinearLayout(context);
    header.setOrientation(android.widget.LinearLayout.HORIZONTAL);
    header.setGravity(android.view.Gravity.CENTER_VERTICAL);
    header.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));

    var titleText = "";
    if (entry.score && entry.score.isTeamCombo) {
        var names = [];
        var teamHeroes = entry.score.teamHeroes || [];
        for (var th = 0; th < teamHeroes.length; th++) {
            names.push(teamHeroes[th].hero.name + "(" + (ROLE_LABELS[teamHeroes[th].assignedRole] || teamHeroes[th].assignedRole || "靈活位") + ")");
        }
        titleText = (index + 1) + ". " + names.join(" ");
    } else {
        var tier = entry.score && entry.score.tierLabel ? entry.score.tierLabel + " " : "";
        var role = displayRoleForEntry(entry);
        titleText = (index + 1) + ". " + tier + entry.hero.name + (role ? "(" + (ROLE_LABELS[role] || role) + ")" : "");
    }
    var nameText = newText(titleText, 12, UI_COLORS.hero, true); // DATA_DRIVEN: 數據驅動重構 - TOP 顯示完整陣容，其它分路顯示 T 級英雄。
    var nameParams = new android.widget.LinearLayout.LayoutParams(0, -2);
    nameParams.weight = 1;
    nameText.setLayoutParams(nameParams);

    var total = toNumber(entry.score && entry.score.total, 0);
    var totalText = newText(formatScore(total), 13, total >= 0 ? UI_COLORS.positive : UI_COLORS.negative, true);
    totalText.setGravity(android.view.Gravity.RIGHT);
    totalText.setLayoutParams(new android.widget.LinearLayout.LayoutParams(dp2px(72), -2));

    header.addView(nameText);
    header.addView(totalText);
    block.addView(header);

    var detailContainer = new android.widget.LinearLayout(context);
    detailContainer.setOrientation(android.widget.LinearLayout.VERTICAL);
    setTextMargins(detailContainer, 0, 2, 0, 0);
    block.addView(detailContainer);

    if (entry.score && entry.score.isTeamCombo) {
        var comboHeroes = entry.score.teamHeroes || [];
        detailContainer.addView(createTeamComboDetailRow(comboHeroes));
    } else if (isCompactResult()) {
        addDetailText(detailContainer, bestCompactItem(entry));
    } else {
        var items = detailItemsForEntry(entry);
        for (var i = 0; i < items.length; i++) addDetailText(detailContainer, items[i]);
    }
    return block;
}

function selectedRoleEntries(role) {
    if (!lastRecognition || !lastRecognition.allyIds) return [];
    var assigned = inferAssignments(lastRecognition.allyIds, "ally", lastRecognition).entries || [];
    var out = [];
    for (var i = 0; i < assigned.length; i++) {
        if (assigned[i].assignedRole === role) out.push(assigned[i]);
    }
    return out;
}

function createRoleStatusBlock(role) {
    var label = ROLE_LABELS[role] || "分路";
    var selected = selectedRoleEntries(role);
    var names = [];
    for (var i = 0; i < selected.length; i++) names.push(selected[i].hero.name);
    var block = new android.widget.LinearLayout(context);
    block.setOrientation(android.widget.LinearLayout.VERTICAL);
    block.setPadding(dp2px(4), dp2px(6), dp2px(4), dp2px(6));
    var params = new android.widget.LinearLayout.LayoutParams(-1, -2);
    params.setMargins(0, 0, 0, dp2px(4));
    block.setLayoutParams(params);
    block.addView(newText(names.length ? ("已選" + label + "英雄：" + names.join(" / ")) : (label + "：暫未選擇"), 11, UI_COLORS.title, true));
    block.addView(newText("建議選擇的" + label + "英雄", 10, UI_COLORS.muted, false));
    return block;
}

function setEmptyResult(message) {
    clearResultList();
    var tv = newText(message, 12, UI_COLORS.muted, false);
    tv.setGravity(android.view.Gravity.CENTER);
    tv.setPadding(0, dp2px(16), 0, dp2px(16));
    resultWin.resultList.addView(tv);
    setResultWinPosition(); // FIX: recalculate scroll height after empty-state content changes.
}

function renderResultEntries(entries, viewKey) {
    clearResultList();
    if (ROLE_ORDER.indexOf(viewKey) >= 0) {
        resultWin.resultList.addView(createRoleStatusBlock(viewKey));
    }
    for (var i = 0; i < entries.length; i++) {
        resultWin.resultList.addView(createHeroBlock(i, entries[i])); // FIXED: each hero is an independent detail block.
    }
    setResultWinPosition(); // FIX: recalculate scroll height after recommendation rows change.
}

function renderActiveView() {
    ui.run(function() {
        if (lineupVisible) {
            setVisible(resultWin.root, false);
            return;
        }
        if (!activeView) {
            setVisible(resultWin.root, false);
            return;
        }
        resultWin.title.setText(viewTitle(activeView));
        setVisible(resultWin.root, true);
        setResultWinPosition(); // FIX: render refresh only reapplies the fixed safe-zone position.
        if (!lastRecognition) {
            setEmptyResult("等待識別");
            return;
        }
        if (!hasRecognizedHeroes(lastRecognition) && !lastRecommendation) {
            setEmptyResult(recognitionDiagnostic || "未識別到陣容");
            return;
        }
        if (hasRecognizedHeroes(lastRecognition) && !lastRecommendation) {
            setEmptyResult("計算推薦中...");
            return;
        }
        var entries = entriesForView(activeView);
        if (!entries.length && ROLE_ORDER.indexOf(activeView) < 0) {
            setEmptyResult("暫無推薦");
            return;
        }
        renderResultEntries(entries, activeView);
    });
}

function selectView(viewKey) {
    lineupVisible = false;
    setWindowVisible(textWin, false);
    showRecommendationWindow();
    activeView = viewKey;
    renderActiveView();
    applyTopBarStyle();
}

function updatePanel() {
    if (lineupVisible) {
        setWindowVisible(resultWin, false);
        return;
    }
    renderActiveView();
}

function showStatusText(message) {
    ui.run(function() {
        ensureActiveResultView();
        showRecommendationWindow();
        resultWin.title.setText("PanPick");
        setEmptyResult(message);
    });
}

function hideResultText() {
    ui.run(function() {
        hideContentWindows(true);
    });
}

function setBallRunningStyle(running) {
    ui.run(function() {
        ball.label.setText(running ? "停" : "啟");
        ball.circle.setCardBackgroundColor(colors.parseColor(running ? "#DC2626" : "#16A34A"));
    });
}

function doRecognizeOnce() {
    if (isBusy) return;
    isBusy = true;
    var startedAt = new Date().getTime(); // OPTIMIZED: adaptive loop timing based on actual work cost.
    try {
        var recognition = recognizeLineups();
        cleanSlotRolesForRecognition(recognition);
        var hash = recognitionHash(recognition);
        lastRecognition = recognition;
        updateFloatText(recognition);
        if (!hasRecognizedHeroes(recognition)) {
            lastRecognitionHash = hash;
            lastRecommendation = null;
            recognitionDiagnostic = "未識別到陣容";
            updatePanel();
            return;
        }
        recognitionDiagnostic = "";
        if (hash !== lastRecognitionHash || !lastRecommendation) {
            lastRecognitionHash = hash;
            lastRecommendation = null;
            updatePanel();
            scheduleRecommendationRefresh();
            return;
        }
        updatePanel();
    } catch (e) {
        showStatusText("識別錯誤: " + e.message);
    } finally {
        var elapsed = new Date().getTime() - startedAt;
        dynamicLoopInterval = elapsed > 250 ? 600 : LOOP_INTERVAL; // OPTIMIZED: simple 300-600ms adaptive polling.
        isBusy = false;
    }
}

function showTopBar() {
    ui.run(function() {
        setWindowVisible(topBarWin, true);
        if (lineupVisible) showLineupTextWindow();
        else showRecommendationWindow();
        applyTopBarStyle();
        applyAllWindowPositions(); // FIX: startup/show refresh reapplies fixed content-panel positions.
    });
    recenterWindowsLater();
}

function hideTopBarAndResult() {
    lineupVisible = false;
    ui.run(function() {
        setWindowVisible(topBarWin, false);
        hideContentWindows(false);
    });
}

function styleActionButton(btn) {
    try {
        btn.setTextColor(colors.parseColor(UI_COLORS.title));
        btn.getBackground().setTint(colors.parseColor("#1F334155"));
    } catch (e) {}
}

function forEachTopBarActionButton(callback) {
    for (var i = 0; i < TOP_BAR_ACTION_BUTTON_IDS.length; i++) {
        var btn = topBarWin[TOP_BAR_ACTION_BUTTON_IDS[i]];
        if (btn) callback(btn, TOP_BAR_ACTION_BUTTON_IDS[i]);
    }
}

function applyTopBarStyle() {
    try {
        forEachTopBarActionButton(function(btn, id) {
            styleActionButton(btn);
            var active = false;
            for (var i = 0; i < TOP_BAR_VIEW_BUTTONS.length; i++) {
                if (TOP_BAR_VIEW_BUTTONS[i].id === id && TOP_BAR_VIEW_BUTTONS[i].view === activeView && !lineupVisible) active = true;
            }
            if (active) btn.getBackground().setTint(colors.parseColor("#3056D3FF"));
        });
        if (lineupVisible && topBarWin.btnLineup) {
            topBarWin.btnLineup.getBackground().setTint(colors.parseColor("#3056D3FF"));
        }
    } catch (e) {}
}

function refreshRecommendationFromLast() {
    if (!lastRecognition) {
        renderActiveView();
        return;
    }
    if (!hasRecognizedHeroes(lastRecognition)) {
        lastRecommendation = null;
        renderActiveView();
        return;
    }
    scheduleRecommendationRefresh(); // DATA_DRIVEN: 數據驅動重構 - top-bar clicks never run optimal recompute on UI thread.
}

function scheduleRecommendationRefresh() {
    if (isRecommendationBusy) {
        pendingRecommendationRefresh = true;
        return;
    }
    isRecommendationBusy = true;
    threads.start(function() {
        try {
            var recognition = lastRecognition;
            if (recognition) {
                if (!hasRecognizedHeroes(recognition)) {
                    lastRecommendation = null;
                    return;
                }
                lastRecommendation = buildRecommendation(recognition);
                lastRecognitionHash = recognitionHash(recognition);
            }
        } catch (e) {
            toast("推薦刷新錯誤: " + e.message);
        } finally {
            isRecommendationBusy = false;
            ui.run(function() { renderActiveView(); });
            if (pendingRecommendationRefresh) {
                pendingRecommendationRefresh = false;
                scheduleRecommendationRefresh();
            }
        }
    });
}

function cycleResultLimit() {
    profile.settings.resultLimit = cycleValue(profile.settings.resultLimit, [3, 5, "all"]);
    saveProfile();
}

function resultLimitLabel() {
    return profile.settings.resultLimit === "all" ? "全部" : String(resultLimit());
}
