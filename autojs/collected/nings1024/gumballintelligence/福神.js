// 创建悬浮窗
requestScreenCapture();

var current_xulie = 1;
var max_xulie = 101

var showWindow = floaty.window(
    <frame gravity="center" bg="#000000">
        <text id="text" text="" w="auto" h="auto" textSize="30sp" textColor="#ffffff" />
    </frame>
)
showWindow.setPosition(20, 340);
showWindow.text.click(() => {
    console.log(xulie.toString())
    setClip(xulie.toString());
})

var window = floaty.window(
    <frame gravity="center" bg="#FFFFFF">
        <vertical bg="#FFFFFF" cornerRadius="10" padding="8">
            <horizontal>
                <button id="btn1" text="测序" w="120" h="80" textSize="30sp" bg="#4CAF50" textColor="#FFFFFF" margin="2" />
                <button id="btn2" text="跑序" w="120" h="80" textSize="30sp" bg="#2196F3" textColor="#FFFFFF" margin="2" />
                <button id="btn3" text="标怪" w="120" h="80" textSize="30sp" bg="#FF9800" textColor="#FFFFFF" margin="2" />
                <button id="btn4" text="推序" w="120" h="80" textSize="30sp" bg="#9C27B0" textColor="#FFFFFF" margin="2" />
                <text id="xulieshow" text={current_xulie} w="500" h="80" textSize="30sp" textColor="#000000" margin="2" />
            </horizontal>
            <horizontal>
                <button id="btn5" text="定序" w="120" h="80" textSize="30sp" bg="#F44336" textColor="#FFFFFF" margin="2" />
                <button id="btn6" text="设序" w="120" h="80" textSize="30sp" bg="#607D8B" textColor="#FFFFFF" margin="2" />
                <button id="btn7" text="减序" w="120" h="80" textSize="30sp" bg="#795548" textColor="#FFFFFF" margin="2" />
                <button id="btn8" text="加序" w="120" h="80" textSize="30sp" bg="#009688" textColor="#FFFFFF" margin="2" />
                <text id="xuliemax" text={max_xulie} w="500" h="80" textSize="30sp" textColor="#000000" margin="2" />
            </horizontal>
        </vertical>
    </frame>
);

// 设置悬浮窗位置
window.setPosition(50, 1800);

// 记录触摸起始点
var x = 0, y = 0;
var windowX = 0, windowY = 0;
var xulie = []

function updateText() {
    ui.run(() => {
        showWindow.text.setText("" + xulie.toString());
    })
}

// 按钮点击事件
window.btn1.click(() => {
    threads.start(function () {
        toast("定位水系法术位置");
        click(900, 2290);
        sleep(100);
        sleep(800);
        click(267, 1731);
        sleep(800);
        click(967, 887);
        sleep(100);
        click(900, 2290);
        toast("水系法术位置已定位，开始测序");
        xulie = []
        updateText();
        var uppic = ""
        for (let i = 0; i < 101; i++) {
            click(900, 2290);
            sleep(800);
            var screen = captureScreen();
            screen = images.clip(screen, 360, 920, 60, 40);
            var curr = images.toBase64(screen)
            if (i != 0) {
                if (uppic == curr) {
                    console.log(i + ",")
                    xulie.push(i)
                    updateText();
                }
            }
            uppic = curr
            sleep(150);
            click(283, 920);
            sleep(15);
            click(283, 920);
            sleep(150);
        }

    })
});

window.btn2.click(() => {
    if (clickPositions.length == 0) {
        toast("请先标记位置");
        return;
    }
    if (xulie.length == 0) {
        toast("请先测序");
        return;
    }
    threads.start(function () {
        toast("定位球");
        initball()
        toast("开始跑序");
        var t = 102
        if (current_xulie + max_xulie < 102) {
            t = current_xulie + max_xulie
        }
        for (let i = current_xulie; i < t; i++) {
            click(900, 2290);
            sleep(100);
            if (xulie.indexOf(i) == -1) {
                click(283, 1080);
                sleep(20);
                // 怪物位置
                click(clickPositions[i % clickPositions.length][0], clickPositions[i % clickPositions.length][1]);
                sleep(100);
                console.log("第" + (i + 1) + "次尝试")
            }
            else {
                sleep(800);
                click(267, 1731);
                sleep(800);
                click(967, 887);
                sleep(100);
                click(279, 1477);
                sleep(80);
                click(279, 1477);
                sleep(100);
                click(900, 2290);
                sleep(800);
                click(651, 1739);
                sleep(200);
                click(966, 887);
                sleep(200);
                click(900, 2290);
            }
            current_xulie += 1;
            if (current_xulie == 102) {
                current_xulie = 1
            }
            ui.run(() => {
                window.xulieshow.setText(current_xulie.toString());
            })
        }
    })
});

function initball() {
    click(900, 2290);
    sleep(800);
    click(651, 1739);
    sleep(200);
    click(966, 887);
    sleep(200);
    click(900, 2290);
    sleep(800);
}

var clickPositions = [];
var isrecording = false;
window.btn3.click(() => {
    if (isrecording) {
        isrecording = false
        maskWindow.close()
    } else {
        isrecording = true
        threads.start(function () {
            // 创建全屏蒙版
            ui.run(function () {
                maskWindow = floaty.window(
                    <frame id='frame' bg="#80FFFF00"> // 半透明黑色蒙版
                        <text text="点击屏幕记录位置\n点击右上角停止" textSize="16sp" textColor="#FFFFFF" gravity="center" margin="50" />
                    </frame>
                );
                maskWindow.setSize(device.width, 1200);
                maskWindow.setPosition(0, 550);
                clickPositions = [];
                maskWindow.frame.setOnTouchListener(function (view, event) {
                    clickPositions.push([event.x, event.y + 550]);
                    console.log(clickPositions)
                    showmarker()
                })
            })

            function showmarker() {
                ui.run(function () {
                    var marker = floaty.window(
                        <frame bg="#00FF00" w="20" h="20" cornerRadius="10">
                            <text text={clickPositions.length.toString()} textSize="10sp" textColor="#000000" gravity="center" />
                        </frame>
                    );
                    marker.setPosition(clickPositions[clickPositions.length - 1][0] - 10, clickPositions[clickPositions.length - 1][1] - 10);
                    // 3秒后自动消失
                    setTimeout(() => {
                        ui.run(function () {
                            marker.close();
                        });
                    }, 3000);
                })
            }
        })
    }
});




window.btn4.click(() => {
    dialogs.input("序列次数", "1").then(age => {
        current_xulie = parseInt(age);
        ui.run(() => {
            window.xulieshow.setText(current_xulie.toString());
        })
    });

})
window.btn5.click(() => {
    dialogs.input("最大次数", "101").then(age => {
        max_xulie = parseInt(age);
        ui.run(() => {
            window.xuliemax.setText(max_xulie.toString());
        })
    });
})
window.btn6.click(() => {
    dialogs.rawInput("序列", "101").then(age => {
        console.log(age)
        ages=age.split(",")
        xulie=[]
        for (let i = 0; i < ages.length; i++) {
            xulie.push(parseInt(ages[i]))
        }
        updateText()
    });
})
window.btn7.click(() => {
    current_xulie -= 1;
    if (current_xulie == 0) {
        current_xulie = 101
    }
    ui.run(() => {
        window.xulieshow.setText(current_xulie.toString());
    })
})

window.btn8.click(() => {
    current_xulie += 1;
    if (current_xulie == 102) {
        current_xulie = 1
    }
    ui.run(() => {
        window.xulieshow.setText(current_xulie.toString());
    })
})

// 保持脚本运行
setInterval(() => { }, 1000);