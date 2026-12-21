package com.gpo.payoutagent;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PixelFormat;
import android.os.BatteryManager;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.app.NotificationCompat;

import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class AgentService extends Service {
    private static final String TAG = "AgentService";
    private static final String CHANNEL_ID = "gpo_agent";
    private static final int    NOTIF_ID   = 1;

    static final String PREF_FILE        = "agent";
    static final String PREF_URL         = "gateway_url";
    static final String PREF_DEVICE_CODE = "device_code";
    static final String PREF_MPIN        = "mpin";
    // api.paygpo.com 已于 2026-09-05 从 nginx 和证书里移除(DNS 更早就没了)。
    // 现网手机靠 PREF_URL / GATEWAY_URL 覆盖着跑,所以一直没人发现这个默认值是坏的 ——
    // 但任何一台重装/恢复出厂/照着 REDMI-SETUP.md 新装的机器都会去连一个不解析的域名。
    static final String DEFAULT_URL      = "https://api.elitepay8.com/api";

    private static final long HEARTBEAT_MS = 10_000;
    private static final long CLAIM_MS     = 5_000;
    private static final int  MAX_RETRIES  = 2;

    // ── Shared state (read by MainActivity) ───────────────────────────────────

    private static volatile boolean sRunning = false;

    // 网关可达性:默认值错了三个月没人发现,就是因为"连不上"只出现在日志里、界面上看不出来。
    // 这几个字段让 MainActivity 和常驻通知都能直接显示"网关不可达: <url>"。
    private static volatile String  sGatewayUrl   = DEFAULT_URL;
    private static volatile boolean sGatewayOk    = false;   // 收到过一次成功心跳才为 true
    private static volatile String  sGatewayError = null;    // 最近一次失败原因
    private static volatile int     sGatewayFails = 0;

    public static String  getGatewayUrl()   { return sGatewayUrl; }
    public static String  getGatewayError() { return sGatewayError; }
    /** 连续两次心跳失败才算"不可达" —— 刚启动还没发出第一次心跳时不要报警。 */
    public static boolean isGatewayDown()   { return !sGatewayOk && sGatewayFails >= 2; }
    private static final int MAX_LOGS = 50;
    private static final LinkedList<String> sLogs = new LinkedList<>();

    public static boolean isRunning() { return sRunning; }

    public static List<String> getRecentLogs() {
        synchronized (sLogs) { return new ArrayList<>(sLogs); }
    }

    static void addLog(String msg) {
        String ts = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        String line = ts + "  " + msg;
        Log.d(TAG, line);
        synchronized (sLogs) {
            sLogs.addFirst(line);
            while (sLogs.size() > MAX_LOGS) sLogs.removeLast();
        }
    }

    // ── Instance fields ────────────────────────────────────────────────────────

    // Thrown by executeGpoPayout to skip retries and go straight to manual
    static class ManualException extends Exception {
        ManualException(String msg) { super(msg); }
    }

    private GatewayClient client;
    private GpoAutomation automation;
    private SmsRelay smsRelay;
    private RemoteControl remote;
    private ScheduledExecutorService scheduler;
    private final AtomicLong activeTaskId = new AtomicLong(0);
    private String deviceCode;
    private String deviceName;

    // ── Floating button ────────────────────────────────────────────────────────
    private WindowManager windowManager;
    private View floatingView;
    private WindowManager.LayoutParams floatParams;

    // Recently failed task IDs — prevents re-claiming the same task in a tight loop
    private static final int  MAX_FAILED_IDS    = 20;
    private static final long MANUAL_COOLDOWN_MS = 3_000;
    private final LinkedList<Long> recentFailedIds = new LinkedList<>();
    private volatile long lastManualReportAt = 0;

    // ── Lifecycle ──────────────────────────────────────────────────────────────

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        startForeground(NOTIF_ID, buildNotification("Starting…"));

        SharedPreferences prefs = getSharedPreferences(PREF_FILE, MODE_PRIVATE);
        String baseUrl = prefs.getString(PREF_URL, DEFAULT_URL);
        deviceCode = prefs.getString(PREF_DEVICE_CODE, defaultDeviceCode(this));
        deviceName = Build.BRAND + " " + Build.MODEL;

        sGatewayUrl   = baseUrl;
        sGatewayOk    = false;
        sGatewayError = null;
        sGatewayFails = 0;
        client    = new GatewayClient(baseUrl);
        automation = new GpoAutomation(this, client, deviceCode);
        smsRelay   = new SmsRelay(this, client, deviceCode);
        remote     = new RemoteControl(this, client, deviceCode);
        scheduler = Executors.newScheduledThreadPool(5);
        sRunning  = true;

        addLog("▶ agent started  code=" + deviceCode);

        showFloatingButton();

        scheduler.scheduleAtFixedRate(this::doHeartbeat, 0,     HEARTBEAT_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleAtFixedRate(this::doClaim,     2_000, CLAIM_MS,     TimeUnit.MILLISECONDS);
        // GCash 短信中继(收/发)
        scheduler.scheduleAtFixedRate(() -> { try { smsRelay.relayTick(); } catch (Throwable t) { addLog("✗ relay: " + t.getMessage()); } },
                3_000, 5_000, TimeUnit.MILLISECONDS);
        // 卡多宝切卡(仅在无 payout 任务运行时执行，切卡占用 UI)
        scheduler.scheduleAtFixedRate(() -> { try { if (activeTaskId.get() == 0) smsRelay.switchTick(); } catch (Throwable t) { addLog("✗ switch: " + t.getMessage()); } },
                4_000, 6_000, TimeUnit.MILLISECONDS);
        // 远程看屏/点控(轮询命令)
        scheduler.scheduleAtFixedRate(() -> { try { remote.tick(); } catch (Throwable t) { addLog("✗ remote: " + t.getMessage()); } },
                5_000, 1_500, TimeUnit.MILLISECONDS);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) { return null; }

    @Override
    public void onDestroy() {
        super.onDestroy();
        sRunning = false;
        if (scheduler != null) scheduler.shutdownNow();
        hideFloatingButton();
        addLog("■ agent stopped");
    }

    // ── Heartbeat ──────────────────────────────────────────────────────────────

    private void doHeartbeat() {
        String status = activeTaskId.get() != 0 ? "running" : "idle";
        try {
            int bat = getBatteryLevel();
            JSONObject body = new JSONObject()
                    .put("device_code",    deviceCode)
                    .put("device_name",    deviceName)
                    .put("agent_version",  "0.1.0")
                    .put("battery_level",  bat)
                    .put("status",         status)
                    .put("metadata", new JSONObject()
                            .put("sdk",   Build.VERSION.SDK_INT)
                            .put("model", Build.MODEL));
            client.post("/devices/heartbeat", body);
            addLog("♥ heartbeat  status=" + status + "  bat=" + bat + "%");
            // 心跳本身就是探针:第一次通,就把"不可达"的提示收回去
            boolean wasDown = !sGatewayOk;
            sGatewayOk    = true;
            sGatewayError = null;
            sGatewayFails = 0;
            if (wasDown) updateNotification(status.equals("running") ? "Running" : "Idle");
        } catch (Exception e) {
            addLog("✗ heartbeat failed: " + e.getMessage());
            sGatewayFails++;
            sGatewayError = e.getMessage();
            // 连续两次失败才判定不可达,避免一次抖动就报警;之后每次失败都刷新通知,
            // 让"网关不可达"一直挂在通知栏上,而不是只写进没人看的日志。
            if (sGatewayFails >= 2) {
                sGatewayOk = false;
                updateNotification("⚠ 网关不可达: " + sGatewayUrl);
            }
        }
    }

    // ── Task claim ─────────────────────────────────────────────────────────────

    private void doClaim() {
        if (activeTaskId.get() != 0) return;
        // Cooldown after reporting manual — don't poll immediately
        if (System.currentTimeMillis() - lastManualReportAt < MANUAL_COOLDOWN_MS) return;
        try {
            JSONObject data = client.post("/tasks/claim",
                    new JSONObject().put("device_code", deviceCode));
            if (data == null) return;
            JSONObject task = data.optJSONObject("task");
            if (task == null) return;

            long taskId = task.getLong("id");

            // Skip tasks we recently failed — backend may return them until they expire
            if (isRecentlyFailed(taskId)) {
                addLog("⊘ skip recently failed task #" + task.optString("task_no", String.valueOf(taskId)));
                return;
            }

            if (!activeTaskId.compareAndSet(0, taskId)) return;

            String taskNo = task.optString("task_no", String.valueOf(taskId));
            addLog("◆ claimed task #" + taskNo + "  id=" + taskId);
            scheduler.submit(() -> handleTask(task, taskId));
        } catch (Exception e) {
            addLog("✗ claim failed: " + e.getMessage());
        }
    }

    private void addFailedId(long taskId) {
        synchronized (recentFailedIds) {
            recentFailedIds.remove(taskId);   // remove duplicate if present
            recentFailedIds.addFirst(taskId);
            while (recentFailedIds.size() > MAX_FAILED_IDS) recentFailedIds.removeLast();
        }
    }

    private boolean isRecentlyFailed(long taskId) {
        synchronized (recentFailedIds) {
            return recentFailedIds.contains(taskId);
        }
    }

    // ── Task execution ─────────────────────────────────────────────────────────

    private void handleTask(JSONObject task, long taskId) {
        String taskNo = task.optString("task_no", String.valueOf(taskId));
        updateNotification("Running task " + taskNo);
        try {
            reportProgress(taskId, "running", "Task received by native agent",
                    new JSONObject().put("task_no", taskNo).put("device_code", deviceCode));

            Exception lastErr = null;
            boolean manualHandled = false;
            for (int attempt = 0; attempt <= MAX_RETRIES; attempt++) {
                try {
                    JSONObject result = executeGpoPayout(task);
                    reportProgress(taskId, "submitted", "Payout submitted", result);
                    addLog("✓ task #" + taskNo + " submitted");
                    return;
                } catch (ManualException e) {
                    // No retry — go straight to manual
                    reportProgress(taskId, "manual", e.getMessage(),
                            new JSONObject().put("device_code", deviceCode));
                    addFailedId(taskId);
                    lastManualReportAt = System.currentTimeMillis();
                    addLog("⚠ task #" + taskNo + " → manual (no-retry)  reason=" + e.getMessage());
                    manualHandled = true;
                    break;
                } catch (Exception e) {
                    lastErr = e;
                    addLog("✗ task attempt " + (attempt + 1) + " failed: " + e.getMessage());
                    if (attempt < MAX_RETRIES) Thread.sleep(2_000);
                }
            }

            if (!manualHandled) {
                String errMsg = lastErr != null ? lastErr.getMessage() : "unknown";
                reportProgress(taskId, "manual", "Automation failed after retries: " + errMsg,
                        new JSONObject()
                                .put("retries",    MAX_RETRIES + 1)
                                .put("last_error", errMsg)
                                .put("device_code", deviceCode));
                addFailedId(taskId);
                lastManualReportAt = System.currentTimeMillis();
                addLog("⚠ task #" + taskNo + " → manual  reason=" + errMsg);
            }

        } catch (Exception e) {
            addLog("✗ task fatal: " + e.getMessage());
            try { reportProgress(taskId, "error", "Agent exception: " + e.getMessage(), new JSONObject()); }
            catch (Exception ignored) {}
        } finally {
            activeTaskId.set(0);
            updateNotification("Idle");
        }
    }

    private JSONObject executeGpoPayout(JSONObject task) throws Exception {
        long taskId = task.getLong("id");

        // Extract task fields
        String payoutAccountNo   = task.optString("payout_account_no", "");
        String payoutAccountName = task.optString("payout_account_name", "");
        if (payoutAccountName.isEmpty()) payoutAccountName = task.optString("receiver_name", "");
        if (payoutAccountName.isEmpty()) payoutAccountName = "GPO USER";
        String amountStr = formatAmount(task.optDouble("amount", 0));

        // ── Read MPIN from local prefs ────────────────────────────────────────
        String mpin = getSharedPreferences(PREF_FILE, MODE_PRIVATE)
                .getString(PREF_MPIN, "");
        if (mpin.isEmpty()) throw new ManualException("MPIN not set — enter it in app settings");

        // ── LAUNCH ────────────────────────────────────────────────────────────
        reportProgress(taskId, "running", "Launching GPO app",
                new JSONObject().put("step", "LAUNCH").put("device_code", deviceCode));
        automation.launchApp(GpoAutomation.GPO_PACKAGE);

        // ── LOGIN_MPIN (blind timing — canRetrieveWindowContent=false) ────────
        // Cannot read GPO window content; use fixed delay then coordinate taps.
        reportProgress(taskId, "running", "Waiting for MPIN page",
                new JSONObject().put("step", "LOGIN_MPIN").put("device_code", deviceCode));
        Thread.sleep(8_000);
        automation.enterMpin(mpin);  // never log mpin
        Thread.sleep(1_000);
        automation.takeStepScreenshot(taskId, "after_mpin");

        // ── WAIT_HOME ─────────────────────────────────────────────────────────
        reportProgress(taskId, "running", "Waiting for home page",
                new JSONObject().put("step", "WAIT_HOME").put("device_code", deviceCode));
        Thread.sleep(8_000);
        automation.takeStepScreenshot(taskId, "home");

        // ── OPEN_PA_CASH_IN (OCR — position varies by banner/notification) ────
        reportProgress(taskId, "running", "Opening Pa-Cash In",
                new JSONObject().put("step", "OPEN_PA_CASH_IN").put("device_code", deviceCode));
        if (!automation.waitAndTapText("Pa-Cash In", 15_000)) {
            automation.takeStepScreenshot(taskId, "pa_cash_in_not_found");
            throw new Exception("Cannot find Pa-Cash In button on home screen");
        }
        Thread.sleep(4_000);
        automation.takeStepScreenshot(taskId, "customer_page");

        // ── FILL_CUSTOMER_MOBILE ──────────────────────────────────────────────
        reportProgress(taskId, "running", "Filling customer mobile",
                new JSONObject().put("step", "FILL_CUSTOMER_MOBILE").put("device_code", deviceCode));
        automation.pasteIntoField(0.50f, 0.45f, payoutAccountNo);
        Thread.sleep(500);
        if (!automation.waitAndTapText("Next", 8_000)) automation.tapAt(0.50f, 0.93f);
        Thread.sleep(4_000);
        automation.takeStepScreenshot(taskId, "merchant_page");

        // ── SELECT_MERCHANT (OCR) ─────────────────────────────────────────────
        reportProgress(taskId, "running", "Selecting merchant GCASH",
                new JSONObject().put("step", "SELECT_MERCHANT").put("device_code", deviceCode));
        if (!automation.waitAndTapText("GCASH", 10_000)) {
            automation.takeStepScreenshot(taskId, "gcash_not_found");
            throw new Exception("Cannot find GCASH merchant option");
        }
        Thread.sleep(4_000);
        automation.takeStepScreenshot(taskId, "receiver_page");

        // ── FILL_RECEIVER_INFO ────────────────────────────────────────────────
        reportProgress(taskId, "running", "Filling receiver info",
                new JSONObject().put("step", "FILL_RECEIVER_INFO").put("device_code", deviceCode));
        automation.pasteIntoField(0.50f, 0.35f, payoutAccountNo);
        Thread.sleep(300);
        automation.pasteIntoField(0.50f, 0.50f, payoutAccountName);
        Thread.sleep(300);
        if (!automation.waitAndTapText("Next", 8_000)) automation.tapAt(0.50f, 0.93f);
        Thread.sleep(4_000);
        automation.takeStepScreenshot(taskId, "amount_page");

        // ── FILL_AMOUNT ───────────────────────────────────────────────────────
        reportProgress(taskId, "running", "Filling amount " + amountStr,
                new JSONObject().put("step", "FILL_AMOUNT").put("device_code", deviceCode));
        if (!automation.waitAndTapText("Custom", 8_000)) automation.tapAt(0.78f, 0.55f);
        Thread.sleep(1_000);
        automation.pasteIntoField(0.50f, 0.65f, amountStr);
        Thread.sleep(500);
        automation.takeStepScreenshot(taskId, "before_amount_next");
        if (!automation.waitAndTapText("Next", 8_000)) automation.tapAt(0.50f, 0.93f);
        Thread.sleep(3_000);
        automation.takeStepScreenshot(taskId, "after_amount_next");

        // ── STOP_FOR_MANUAL_SUBMIT ────────────────────────────────────────────
        throw new ManualException("Pa-Cash In form filled, waiting for manual submit");
    }

    private static String formatAmount(double amount) {
        if (amount == (long) amount) return String.valueOf((long) amount);
        return String.format(java.util.Locale.US, "%.2f", amount);
    }

    private void reportProgress(long taskId, String status, String message, JSONObject payload)
            throws Exception {
        client.post("/tasks/" + taskId + "/progress",
                new JSONObject()
                        .put("device_code", deviceCode)
                        .put("status",      status)
                        .put("message",     message)
                        .put("payload",     payload != null ? payload : new JSONObject()));
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    private int getBatteryLevel() {
        BatteryManager bm = (BatteryManager) getSystemService(BATTERY_SERVICE);
        return bm != null ? bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY) : -1;
    }

    static String defaultDeviceCode(Context ctx) {
        // 系统/特权版可读真序列号；普通 app(量产刷机装用户 app)读不到 → 退回 ANDROID_ID(免权限、稳定)
        try {
            String serial = Build.SERIAL;
            if (serial != null && !serial.isEmpty() && !serial.equals("unknown")) return serial;
        } catch (Exception ignore) {}
        try {
            String aid = Settings.Secure.getString(ctx.getContentResolver(), Settings.Secure.ANDROID_ID);
            if (aid != null && !aid.isEmpty()) return "AID" + aid;
        } catch (Exception ignore) {}
        return "";
    }

    // ── Notification ───────────────────────────────────────────────────────────

    private void updateNotification(String text) {
        NotificationManager nm = getSystemService(NotificationManager.class);
        if (nm != null) nm.notify(NOTIF_ID, buildNotification(text));
        updateFloatingButton(text);
    }

    // ── Floating button ────────────────────────────────────────────────────────

    private void showFloatingButton() {
        if (!Settings.canDrawOverlays(this)) return;
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        floatingView = LayoutInflater.from(this).inflate(R.layout.floating_button, null);

        DisplayMetrics dm = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(dm);

        floatParams = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT);
        floatParams.gravity = Gravity.TOP | Gravity.START;
        floatParams.x = dm.widthPixels - 180;
        floatParams.y = 200;

        floatingView.setOnTouchListener(new FloatTouchListener());
        floatingView.setOnClickListener(v -> {
            Intent i = new Intent(this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
        });

        windowManager.addView(floatingView, floatParams);
    }

    private void updateFloatingButton(String status) {
        if (floatingView == null) return;
        floatingView.post(() -> {
            TextView tv = floatingView.findViewById(R.id.float_status);
            LinearLayout root = floatingView.findViewById(R.id.float_root);
            if (tv == null || root == null) return;
            boolean running = activeTaskId.get() != 0;
            tv.setText(running ? "running" : "idle");
            root.setBackgroundResource(running
                    ? R.drawable.float_circle_running
                    : R.drawable.float_circle);
        });
    }

    private void hideFloatingButton() {
        if (windowManager != null && floatingView != null) {
            try { windowManager.removeView(floatingView); } catch (Exception ignored) {}
            floatingView = null;
        }
    }

    private class FloatTouchListener implements View.OnTouchListener {
        private int initX, initY;
        private float initTouchX, initTouchY;

        @Override
        public boolean onTouch(View v, MotionEvent e) {
            switch (e.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    initX = floatParams.x;
                    initY = floatParams.y;
                    initTouchX = e.getRawX();
                    initTouchY = e.getRawY();
                    return false;
                case MotionEvent.ACTION_MOVE:
                    floatParams.x = initX + (int)(e.getRawX() - initTouchX);
                    floatParams.y = initY + (int)(e.getRawY() - initTouchY);
                    windowManager.updateViewLayout(floatingView, floatParams);
                    return true;
                default:
                    return false;
            }
        }
    }

    private Notification buildNotification(String text) {
        PendingIntent pi = PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class), PendingIntent.FLAG_IMMUTABLE);
        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("PayGPO Agent")
                .setContentText(text)
                .setSmallIcon(R.drawable.ic_agent)
                .setContentIntent(pi)
                .setOngoing(true)
                .build();
    }

    private void createNotificationChannel() {
        NotificationChannel ch = new NotificationChannel(
                CHANNEL_ID, "GPO Agent", NotificationManager.IMPORTANCE_LOW);
        ch.setDescription("PayGPO Agent background service");
        NotificationManager nm = getSystemService(NotificationManager.class);
        if (nm != null) nm.createNotificationChannel(ch);
    }
}
