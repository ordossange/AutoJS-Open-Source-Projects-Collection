/*
 * Auto.js real-run recorder and mock-location replay script.
 *
 * Use only for your own testing, demos, or authorized app checks.
 * This script does not bypass third-party app mock-location detection.
 */

importClass(android.content.Context);
importClass(android.location.Criteria);
importClass(android.location.Location);
importClass(android.location.LocationListener);
importClass(android.location.LocationManager);
importClass(android.os.SystemClock);
importClass(java.lang.System);

var CONFIG = {
    trackFileName: "last_run_track.json",
    sampleMinMs: 3000,
    sampleMaxMs: 6000,
    replayRandomRatio: 0.15,
    replayMinMs: 2000,
    replayMaxMs: 7000,
    minPoints: 20,
    replayStepMs: 1000,
    mockProvider: LocationManager.GPS_PROVIDER,
    defaultAccuracyM: 8,
    startReplayAfterRecord: true
};

var locationManager = context.getSystemService(Context.LOCATION_SERVICE);
var latestLocation = null;
var points = [];
var recording = true;
var sampleThread = null;
var replaying = false;
var controlWindow = null;
var listener = null;
var trackPath = files.join(files.cwd(), CONFIG.trackFileName);

main();

function main() {
    console.show();
    log("脚本已启动。");
    log("请先确认：开发者选项 -> 选择模拟位置信息应用 -> Auto.js。");

    if (!checkLocationReady()) {
        exit();
        return;
    }

    setupStopHandler();

    var savedTrack = loadSavedTrack();
    if (savedTrack && savedTrack.length >= CONFIG.minPoints) {
        var choice = dialogs.select("选择运行模式", [
            "录制新的一圈并回放",
            "直接回放上次轨迹"
        ]);

        if (choice === 1) {
            replayTrack(savedTrack);
            return;
        }
    }

    log("录制阶段会每 3-6 秒记录一次真实 GPS。跑完一圈后点悬浮按钮。");
    startRecording();
}

function checkLocationReady() {
    if (!locationManager) {
        toast("无法获取安卓定位服务");
        log("失败：无法获取安卓定位服务。");
        return false;
    }

    var gpsEnabled = false;
    try {
        gpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
    } catch (e) {
        log("无法检查 GPS 状态：" + e);
    }

    if (!gpsEnabled) {
        toast("请先打开手机定位/GPS");
        log("提示：当前 GPS 可能未开启。请打开手机定位后再运行。");
        return false;
    }

    return true;
}

function setupStopHandler() {
    events.on("exit", function () {
        recording = false;
        replaying = false;
        stopRealLocationUpdates();
        cleanupMockProvider();
        closeControlWindow();
        log("脚本已退出，已尝试清理模拟定位。");
    });
}

function startRecording() {
    points = [];
    recording = true;
    replaying = false;

    createControlWindow();
    startRealLocationUpdates();

    sampleThread = threads.start(function () {
        var lastRecordedAt = 0;
        while (recording) {
            var waitMs = randomInt(CONFIG.sampleMinMs, CONFIG.sampleMaxMs);
            sleep(waitMs);

            if (!recording) {
                break;
            }

            var loc = latestLocation;
            if (!loc) {
                log("还没有拿到真实定位，继续等待 GPS...");
                continue;
            }

            var now = System.currentTimeMillis();
            var intervalMs = lastRecordedAt === 0 ? 0 : now - lastRecordedAt;
            lastRecordedAt = now;

            addRecordedPoint(loc, now, intervalMs);
        }
    });
}

function startRealLocationUpdates() {
    listener = new JavaAdapter(LocationListener, {
        onLocationChanged: function (location) {
            latestLocation = location;
        },
        onStatusChanged: function (provider, status, extras) {},
        onProviderEnabled: function (provider) {},
        onProviderDisabled: function (provider) {
            log("定位提供器已关闭：" + provider);
        }
    });

    tryLastKnownLocation(LocationManager.GPS_PROVIDER);
    tryLastKnownLocation(LocationManager.NETWORK_PROVIDER);

    try {
        locationManager.requestLocationUpdates(
            LocationManager.GPS_PROVIDER,
            1000,
            0,
            listener
        );
        log("已开始读取 GPS 定位。");
    } catch (e1) {
        log("GPS 定位更新失败：" + e1);
    }

    try {
        locationManager.requestLocationUpdates(
            LocationManager.NETWORK_PROVIDER,
            1000,
            0,
            listener
        );
        log("已开始读取网络定位作为备用。");
    } catch (e2) {
        log("网络定位更新不可用：" + e2);
    }
}

function tryLastKnownLocation(provider) {
    try {
        var loc = locationManager.getLastKnownLocation(provider);
        if (loc) {
            latestLocation = loc;
        }
    } catch (e) {
        log("读取最近定位失败：" + provider + " / " + e);
    }
}

function stopRealLocationUpdates() {
    if (!listener) {
        return;
    }
    try {
        locationManager.removeUpdates(listener);
    } catch (e) {
        log("停止真实定位监听失败：" + e);
    }
    listener = null;
}

function addRecordedPoint(loc, now, intervalMs) {
    var prev = points.length > 0 ? points[points.length - 1] : null;
    var distanceM = prev ? distanceBetween(prev.lat, prev.lng, loc.getLatitude(), loc.getLongitude()) : 0;

    var point = {
        lat: loc.getLatitude(),
        lng: loc.getLongitude(),
        altitude: safeNumber(loc.hasAltitude() ? loc.getAltitude() : 0),
        accuracy: safeNumber(loc.hasAccuracy() ? loc.getAccuracy() : CONFIG.defaultAccuracyM),
        recordedAt: now,
        intervalMs: intervalMs,
        distanceFromPrevM: Math.round(distanceM * 100) / 100
    };

    points.push(point);
    log("已记录第 " + points.length + " 个点：" +
        point.lat.toFixed(6) + ", " + point.lng.toFixed(6) +
        "，间隔 " + Math.round(intervalMs / 1000) + " 秒");
}

function createControlWindow() {
    try {
        controlWindow = floaty.window(
            <vertical bg="#CC111111" padding="8">
                <text id="title" text="跑完一圈后点击" textColor="#ffffff" textSize="13sp" />
                <button id="finish" text="结束录制并回放" />
            </vertical>
        );
        controlWindow.setPosition(40, 240);
        controlWindow.finish.click(function () {
            finishRecordingAndReplay();
        });
    } catch (e) {
        log("悬浮按钮创建失败：" + e);
        log("如果没有悬浮窗权限，请在 Auto.js 权限里开启；也可以从控制台停止脚本，但停止后不能立即回放。");
    }
}

function closeControlWindow() {
    if (controlWindow) {
        try {
            controlWindow.close();
        } catch (e) {}
        controlWindow = null;
    }
}

function finishRecordingAndReplay() {
    if (!recording) {
        return;
    }

    recording = false;
    stopRealLocationUpdates();
    closeControlWindow();

    sleep(500);

    if (points.length < CONFIG.minPoints) {
        toast("轨迹点太少，请重新录制");
        log("录制点数只有 " + points.length + " 个，少于最低要求 " + CONFIG.minPoints + " 个。");
        log("建议完整跑完一圈后再点“结束录制并回放”。");
        exit();
        return;
    }

    saveTrack(points);

    if (CONFIG.startReplayAfterRecord) {
        sleep(1000);
        replayTrack(points);
    }
}

function saveTrack(trackPoints) {
    var data = {
        version: 1,
        createdAt: new Date().toISOString(),
        sampleMinMs: CONFIG.sampleMinMs,
        sampleMaxMs: CONFIG.sampleMaxMs,
        replayRandomRatio: CONFIG.replayRandomRatio,
        points: trackPoints
    };

    files.write(trackPath, JSON.stringify(data, null, 2), "utf-8");
    log("轨迹已保存：" + trackPath);
    toast("轨迹已保存，准备回放");
}

function loadSavedTrack() {
    if (!files.exists(trackPath)) {
        return null;
    }

    try {
        var text = files.read(trackPath, "utf-8");
        var data = JSON.parse(text);
        if (data && data.points && data.points.length) {
            return data.points;
        }
    } catch (e) {
        log("读取上次轨迹失败，将重新录制：" + e);
    }

    return null;
}

function replayTrack(trackPoints) {
    replaying = true;
    log("开始回放，共 " + trackPoints.length + " 个点。");

    if (!enableMockProvider()) {
        replaying = false;
        return;
    }

    try {
        setMockLocation(trackPoints[0], trackPoints[0], 0);

        for (var i = 1; i < trackPoints.length && replaying; i++) {
            var from = trackPoints[i - 1];
            var to = trackPoints[i];
            var baseMs = to.intervalMs || CONFIG.sampleMinMs;
            var replayMs = clamp(
                Math.round(baseMs * randomFloat(1 - CONFIG.replayRandomRatio, 1 + CONFIG.replayRandomRatio)),
                CONFIG.replayMinMs,
                CONFIG.replayMaxMs
            );

            smoothMove(from, to, replayMs);
        }

        if (replaying) {
            log("回放完成。");
            toast("回放完成");
        }
    } catch (e) {
        log("回放失败：" + e);
        toast("回放失败，请看日志");
    } finally {
        replaying = false;
        cleanupMockProvider();
        log("已清理模拟定位。需要恢复真实定位时，请把“模拟位置信息应用”改回“无”。");
    }
}

function smoothMove(from, to, totalMs) {
    var steps = Math.max(1, Math.ceil(totalMs / CONFIG.replayStepMs));
    var stepMs = Math.max(300, Math.floor(totalMs / steps));

    for (var s = 1; s <= steps && replaying; s++) {
        var ratio = s / steps;
        setMockLocation(from, to, ratio);
        sleep(stepMs);
    }
}

function enableMockProvider() {
    var provider = CONFIG.mockProvider;

    try {
        locationManager.addTestProvider(
            provider,
            false,
            false,
            false,
            false,
            true,
            true,
            true,
            Criteria.POWER_LOW,
            Criteria.ACCURACY_FINE
        );
    } catch (e1) {
        log("测试定位 provider 可能已经存在，继续尝试启用：" + e1);
    }

    try {
        locationManager.setTestProviderEnabled(provider, true);
        log("模拟定位已启用。");
        return true;
    } catch (e2) {
        log("无法启用模拟定位：" + e2);
        log("请检查：开发者选项 -> 选择模拟位置信息应用 -> Auto.js。");
        toast("请先把 Auto.js 设为模拟定位应用");
        return false;
    }
}

function setMockLocation(from, to, ratio) {
    var lat = lerp(from.lat, to.lat, ratio);
    var lng = lerp(from.lng, to.lng, ratio);
    var altitude = lerp(from.altitude || 0, to.altitude || 0, ratio);
    var accuracy = to.accuracy || CONFIG.defaultAccuracyM;
    var loc = new Location(CONFIG.mockProvider);

    loc.setLatitude(lat);
    loc.setLongitude(lng);
    loc.setAltitude(altitude);
    loc.setAccuracy(accuracy);
    loc.setTime(System.currentTimeMillis());

    if (android.os.Build.VERSION.SDK_INT >= 17) {
        loc.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos());
    }

    try {
        var distanceM = distanceBetween(from.lat, from.lng, to.lat, to.lng);
        var bearing = bearingBetween(from.lat, from.lng, to.lat, to.lng);
        loc.setBearing(bearing);
        loc.setSpeed(Math.max(0, distanceM / Math.max(1, (to.intervalMs || CONFIG.sampleMinMs) / 1000)));
    } catch (e) {}

    locationManager.setTestProviderLocation(CONFIG.mockProvider, loc);
}

function cleanupMockProvider() {
    try {
        locationManager.setTestProviderEnabled(CONFIG.mockProvider, false);
    } catch (e1) {}

    try {
        locationManager.removeTestProvider(CONFIG.mockProvider);
    } catch (e2) {}
}

function distanceBetween(lat1, lng1, lat2, lng2) {
    var result = java.lang.reflect.Array.newInstance(java.lang.Float.TYPE, 1);
    android.location.Location.distanceBetween(lat1, lng1, lat2, lng2, result);
    return result[0];
}

function bearingBetween(lat1, lng1, lat2, lng2) {
    var phi1 = lat1 * Math.PI / 180;
    var phi2 = lat2 * Math.PI / 180;
    var deltaLng = (lng2 - lng1) * Math.PI / 180;
    var y = Math.sin(deltaLng) * Math.cos(phi2);
    var x = Math.cos(phi1) * Math.sin(phi2) -
        Math.sin(phi1) * Math.cos(phi2) * Math.cos(deltaLng);
    var bearing = Math.atan2(y, x) * 180 / Math.PI;
    return (bearing + 360) % 360;
}

function lerp(a, b, t) {
    return a + (b - a) * t;
}

function clamp(value, min, max) {
    return Math.max(min, Math.min(max, value));
}

function randomInt(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
}

function randomFloat(min, max) {
    return Math.random() * (max - min) + min;
}

function safeNumber(value) {
    if (isNaN(value) || value === null || value === undefined) {
        return 0;
    }
    return Number(value);
}
