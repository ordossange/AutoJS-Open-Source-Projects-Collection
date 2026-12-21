// FIX: fixed center content panels; only the top bar remains draggable.
// 浮窗建立與按鍵/拖動事件綁定。
function createFloatyWindows() {
    ball = floaty.window(
        <frame>
            <card id="circle" w="50" h="50" cardCornerRadius="25dp" cardElevation="5dp" cardBackgroundColor="#16A34A">
                <text id="label" text="▶" gravity="center" textColor="#FFFFFF" textSize="15sp" textStyle="bold" />
            </card>
        </frame>
    );
    ball.setPosition(36, 240);
    
    textWin = floaty.rawWindow(
        <frame id="root" visibility="gone">
            <card id="card" cardBackgroundColor="#E60F172A" cardCornerRadius="10dp" cardElevation="5dp">
                <vertical padding="7 6">
                    <text id="lineupTitle" text="PanPick 識別" w="*" h="18" gravity="center" textColor="#94A3B8" textSize="10sp" />
    
                    <horizontal gravity="center" marginTop="2">
                        <vertical id="allyBlock" w="0" gravity="center_horizontal">
                            <text id="titleAlly" text="我方已識別" textColor="#CBD5E1" textSize="11sp" textStyle="bold" gravity="center" />
                            <text id="txtAlly" w="*" text="" textColor="#F8FAFC" textSize="13sp" textStyle="bold" gravity="center" marginTop="3" />
                        </vertical>
    
                        <View w="10" h="1" />
    
                        <vertical id="enemyBlock" w="0" gravity="center_horizontal">
                            <text id="titleEnemy" text="敵方已識別" textColor="#CBD5E1" textSize="11sp" textStyle="bold" gravity="center" />
                            <text id="txtEnemy" w="*" text="" textColor="#F8FAFC" textSize="13sp" textStyle="bold" gravity="center" marginTop="3" />
                        </vertical>
                    </horizontal>
                </vertical>
            </card>
        </frame>
    );
    textWin.setTouchable(true);
    setTextWinPosition(); // FIX: textWin uses the same fixed safe-zone position as resultWin.
    
    topBarWin = floaty.rawWindow(
        <frame id="root" visibility="gone">
            <card id="card" cardBackgroundColor="#DB0F172A" cardCornerRadius="10dp" cardElevation="5dp">
                <horizontal padding="6 5" gravity="center_vertical">
                    <text id="dragBar" text="≡" w="22" h="30" gravity="center" textColor="#94A3B8" textSize="11sp" />
    
                    <button id="btnTopRole" text="對抗" w="44" h="30" textSize="9sp" />
                    <button id="btnJungle" text="打野" w="44" h="30" textSize="9sp" />
                    <button id="btnMid" text="中路" w="44" h="30" textSize="9sp" />
                    <button id="btnMarksman" text="發育" w="44" h="30" textSize="9sp" />
                    <button id="btnSupport" text="遊走" w="44" h="30" textSize="9sp" />
                    <button id="btnTopRank" text="TOP" w="44" h="30" textSize="9sp"/>
                    <button id="btnLineup" text="陣容" w="44" h="30" textSize="9sp"/>
                    <button id="btnSettings" text="設定" w="44" h="30" textSize="9sp"/>
                    <button id="btnClose" text="退出" w="44" h="30" textSize="8sp"/>
                </horizontal>
            </card>
        </frame>
    );
    topBarWin.setTouchable(true);
    applyTopBarPosition();
    
    resultWin = floaty.rawWindow(
        <frame id="root" visibility="gone">
            <card id="card" cardBackgroundColor="#DB0F172A" cardCornerRadius="10dp" cardElevation="6dp">
                <vertical padding="6 4">
                    <horizontal id="header" h="20" gravity="center">
                        <text id="title" w="*" text="Top 推薦" textColor="#F8FAFC" textSize="13sp" textStyle="bold"
                              gravity="center"/>
                    </horizontal>
    
                    <scroll id="resultScroll" h="216" scrollbars="vertical" fadeScrollbars="true">
                        <vertical id="resultList">
                        </vertical>
                    </scroll>
                </vertical>
            </card>
        </frame>
    );
    resultWin.setTouchable(true);
    setResultWinPosition(); // FIX: initial resultWin placement is fixed below topBar.
    
    attachDrag(topBarWin.dragBar, topBarWin, TOP_BAR_EST_WIDTH, TOP_BAR_EST_HEIGHT);
    bindTopBarButtons();
    bindBallControls();
}

function bindTopBarButtons() {
    TOP_BAR_VIEW_BUTTONS.forEach(function(item) {
        var btn = topBarWin[item.id];
        if (btn) {
            btn.click(function() {
                lineupVisible = false;
                setWindowVisible(textWin, false);
                selectView(item.view);
            });
        }
    });

    if (topBarWin.btnLineup) {
        topBarWin.btnLineup.click(function() {
            toggleLineupPanel();
        });
    }

    if (topBarWin.btnSettings) {
        topBarWin.btnSettings.click(function() {
            openSettingsMenu();
        });
    }

    if (topBarWin.btnClose) {
        topBarWin.btnClose.click(function() {
            closeAll();
        });
    }
}

function bindBallControls() {
    var downX = 0, downY = 0, winX = 0, winY = 0, downTime = 0;
    ball.circle.setOnTouchListener(function (view, event) {
        switch (event.getAction()) {
            case event.ACTION_DOWN:
                downX = event.getRawX();
                downY = event.getRawY();
                winX = ball.getX();
                winY = ball.getY();
                downTime = new Date().getTime();
                return true;
            case event.ACTION_MOVE:
                ball.setPosition(winX + (event.getRawX() - downX), winY + (event.getRawY() - downY));
                return true;
            case event.ACTION_UP:
                var upTime = new Date().getTime();
                var moved = Math.abs(event.getRawX() - downX) > 8 || Math.abs(event.getRawY() - downY) > 8;
                var shortTap = (upTime - downTime) < 250;
                if (!moved && shortTap) {
                    if (isRunning) stopLoop();
                    else startLoop();
                }
                return true;
        }
        return false;
    });
    
    ball.circle.longClick(function () {
        toast("退出 BP 助手");
        closeAll();
    });
}
