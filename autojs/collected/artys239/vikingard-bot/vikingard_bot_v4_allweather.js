/**
 * ============================================================================
 * Бот для ивента «Дальнее плавание» в Vikingard
 * ФАЙЛ: vikingard_bot_v4_allweather.js
 * ВЕРСИЯ: 4.2 (Всепогодная: Обычные воды + Туманные воды)
 * УСТРОЙСТВО: Xiaomi 13T Pro (1220x2712)
 * ============================================================================
 */

auto.waitFor();

const W = device.width;
const H = device.height;

// ============================================================================
// НАСТРОЙКИ (Откалибровано под нативный дисплей 1220x2712)
// ============================================================================
const CONFIG = {
    // Точные координаты центров стрелок управления
    btnLeft: { x: Math.round(W * 0.266), y: Math.round(H * 0.862) },   // (325, 2340)
    btnRight: { x: Math.round(W * 0.733), y: Math.round(H * 0.862) },  // (895, 2340)

    centerX: Math.round(W * 0.50), // 610

    // 3 линии радара перед носом драккара (Y ~ 1200, 1270, 1340)
    radarLinesY: [
        Math.round(H * 0.442),
        Math.round(H * 0.468),
        Math.round(H * 0.494)
    ],

    // 2 линии детекции нашего паруса (Y ~ 1660, 1720)
    playerLinesY: [
        Math.round(H * 0.612),
        Math.round(H * 0.634)
    ],

    // Границы 3 коридоров реки
    laneLeftBorder: Math.round(W * 0.39),   // 475
    laneRightBorder: Math.round(W * 0.61),  // 745

    // ТАЙМИНГИ МАНЕВРА («НЫРОК ПЕРЕД НОСОМ»)
    dodgeDuration: 165,    // 1. Быстрый уход из-под тарана (мс)
    crossDelay: 55,        // 2. Сближение бортами (мс)
    diveDuration: 200,     // 3. Резкий нырок обратно перед носом (мс)
    collectDuration: 700,  // 4. Движение по кильватеру за цепочкой бочек (мс)

    // Автостабилизация курса против ветра
    stabilizeDuration: 45,
    deadZone: Math.round(W * 0.05), // ~60 px

    scanInterval: 18
};

let isRunning = false;
let isManeuvering = false;
let loopThread = null;
let screenCaptureReady = false;

// ============================================================================
// ПЛАВАЮЩИЙ ИНТЕРФЕЙС (Кнопка СТАРТ / СТОП)
// ============================================================================
let window = floaty.window(
    <frame>
        <button id="actionBtn" text="▶ СТАРТ" w="90" h="45" bg="#2E7D32" textColor="#FFFFFF" textSize="14sp" />
    </frame>
);

window.setPosition(40, Math.round(H * 0.30));

var touchStartX = 0;
var touchStartY = 0;
var windowStartX = 0;
var windowStartY = 0;
var touchDownTime = 0;

window.actionBtn.setOnTouchListener(function (view, event) {
    switch (event.getAction()) {
        case event.ACTION_DOWN:
            touchStartX = event.getRawX();
            touchStartY = event.getRawY();
            windowStartX = window.getX();
            windowStartY = window.getY();
            touchDownTime = new Date().getTime();
            return true;
        case event.ACTION_MOVE:
            window.setPosition(
                Math.round(windowStartX + (event.getRawX() - touchStartX)),
                Math.round(windowStartY + (event.getRawY() - touchStartY))
            );
            return true;
        case event.ACTION_UP:
            if (new Date().getTime() - touchDownTime < 250) {
                toggleBot();
            }
            return true;
    }
    return true;
});

function toggleBot() {
    if (!isRunning) {
        if (!screenCaptureReady) {
            threads.start(function() {
                if (!requestScreenCapture()) {
                    toast("Ошибка: нет доступа к записи экрана!");
                    return;
                }
                screenCaptureReady = true;
                startWorking();
            });
        } else {
            startWorking();
        }
    } else {
        stopWorking();
    }
}

function startWorking() {
    isRunning = true;
    ui.run(function() {
        window.actionBtn.setText("⏹ СТОП");
        window.actionBtn.attr("bg", "#C62828");
    });
    toast("Вайкинг-Бот v4.2 ЗАПУЩЕН!");
    startBotLoop();
}

function stopWorking() {
    isRunning = false;
    ui.run(function() {
        window.actionBtn.setText("▶ СТАРТ");
        window.actionBtn.attr("bg", "#2E7D32");
    });
    toast("Вайкинг-Бот ОСТАНОВЛЕН!");
    if (loopThread != null && loopThread.isAlive()) {
        loopThread.interrupt();
    }
}

// ============================================================================
// ВСЕПОГОДНЫЙ ХРОМАТИЧЕСКИЙ РАДАР (Обычные + Туманные воды)
// ============================================================================

function scanLanes(img) {
    let leftCount = 0;
    let centerCount = 0;
    let rightCount = 0;

    const startX = Math.round(W * 0.18);
    const endX = Math.round(W * 0.82);
    const stepX = Math.round((endX - startX) / 28);

    for (let li = 0; li < CONFIG.radarLinesY.length; li++) {
        let y = CONFIG.radarLinesY[li];
        for (let x = startX; x <= endX; x += stepX) {
            let c = images.pixel(img, x, y);
            let r = colors.red(c);
            let g = colors.green(c);
            let b = colors.blue(c);

            // Всепогодный фильтр контраста:
            // Вода (включая туман): b - r >= 14
            // Любой корабль (дерево, паруса, пена): r >= b - 4
            if (r >= b - 4 && (r > 70 || (r + g + b > 520))) {
                if (x < CONFIG.laneLeftBorder) {
                    leftCount++;
                } else if (x <= CONFIG.laneRightBorder) {
                    centerCount++;
                } else {
                    rightCount++;
                }
            }
        }
    }

    return {
        left: leftCount,
        center: centerCount,
        right: rightCount
    };
}

function getPlayerX(img) {
    let xs = [];
    const startX = Math.round(W * 0.20);
    const endX = Math.round(W * 0.80);
    const stepX = Math.round((endX - startX) / 24);

    for (let li = 0; li < CONFIG.playerLinesY.length; li++) {
        let y = CONFIG.playerLinesY[li];
        for (let x = startX; x <= endX; x += stepX) {
            let c = images.pixel(img, x, y);
            let r = colors.red(c);
            let b = colors.blue(c);

            if (r >= b - 2 && r > 95) {
                xs.push(x);
            }
        }
    }

    if (xs.length >= 3) {
        let sum = 0;
        for (let i = 0; i < xs.length; i++) {
            sum += xs[i];
        }
        return Math.round(sum / xs.length);
    }
    return CONFIG.centerX;
}

// ============================================================================
// ОСНОВНОЙ РАБОЧИЙ ЦИКЛ
// ============================================================================
function startBotLoop() {
    loopThread = threads.start(function() {
        while (isRunning) {
            let img = captureScreen();
            if (!img) {
                sleep(CONFIG.scanInterval);
                continue;
            }

            let lanes = scanLanes(img);
            let playerX = getPlayerX(img);

            // ----------------------------------------------------------------
            // МАНЕВР «АКРОБАТИЧЕСКИЙ НЫРОК ПЕРЕД НОСОМ»
            // ----------------------------------------------------------------
            if (!isManeuvering) {
                // Препятствие по центру (лоб в лоб)
                if (lanes.center >= 2) {
                    isManeuvering = true;

                    // 1. Уход вправо перед самым носом
                    press(CONFIG.btnRight.x, CONFIG.btnRight.y, CONFIG.dodgeDuration);
                    sleep(CONFIG.dodgeDuration + CONFIG.crossDelay);

                    // 2. Резкий нырок влево прямо перед носом в кильватер
                    press(CONFIG.btnLeft.x, CONFIG.btnLeft.y, CONFIG.diveDuration);
                    sleep(CONFIG.diveDuration);

                    // 3. Сбор всех выпадающих бочек в кильватере
                    sleep(CONFIG.collectDuration);
                    isManeuvering = false;
                    continue;
                }
                // Препятствие слева на опасном расстоянии
                else if (lanes.left >= 2 && playerX < CONFIG.centerX + 40) {
                    isManeuvering = true;

                    press(CONFIG.btnRight.x, CONFIG.btnRight.y, CONFIG.dodgeDuration);
                    sleep(CONFIG.dodgeDuration + CONFIG.crossDelay);

                    press(CONFIG.btnLeft.x, CONFIG.btnLeft.y, CONFIG.diveDuration);
                    sleep(CONFIG.diveDuration);

                    sleep(CONFIG.collectDuration);
                    isManeuvering = false;
                    continue;
                }
                // Препятствие справа на опасном расстоянии
                else if (lanes.right >= 2 && playerX > CONFIG.centerX - 40) {
                    isManeuvering = true;

                    press(CONFIG.btnLeft.x, CONFIG.btnLeft.y, CONFIG.dodgeDuration);
                    sleep(CONFIG.dodgeDuration + CONFIG.crossDelay);

                    press(CONFIG.btnRight.x, CONFIG.btnRight.y, CONFIG.diveDuration);
                    sleep(CONFIG.diveDuration);

                    sleep(CONFIG.collectDuration);
                    isManeuvering = false;
                    continue;
                }
            }

            // ----------------------------------------------------------------
            // АВТОСТАБИЛИЗАЦИЯ ПО ЦЕНТРУ РЕКИ (Борьба с ветром)
            // ----------------------------------------------------------------
            if (!isManeuvering) {
                let offset = playerX - CONFIG.centerX;

                if (offset > CONFIG.deadZone) {
                    press(CONFIG.btnLeft.x, CONFIG.btnLeft.y, CONFIG.stabilizeDuration);
                } else if (offset < -CONFIG.deadZone) {
                    press(CONFIG.btnRight.x, CONFIG.btnRight.y, CONFIG.stabilizeDuration);
                }
            }

            sleep(CONFIG.scanInterval);
        }
    });
}

setInterval(function() {}, 1000);

events.on("exit", function() {
    if (window != null) {
        window.close();
    }
});
