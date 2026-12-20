package com.samp.autotools;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.example.R;

import java.util.Locale;

/**
 * Draggable floating overlay control panel and coordinate calibration pin displayed over GTA SA-MP Mobile.
 */
public class FloatingControlService extends Service implements GameStateManager.StateListener {

    private static final String CHANNEL_ID = "samp_autox_overlay_channel";
    private static final int NOTIFICATION_ID = 1004;

    public static final String ACTION_SHOW = "com.samp.autotools.action.SHOW_FLOATING";
    public static final String ACTION_HIDE = "com.samp.autotools.action.HIDE_FLOATING";

    private WindowManager windowManager;
    private View floatingView;
    private WindowManager.LayoutParams floatingParams;

    private View calibrationPinView;
    private WindowManager.LayoutParams pinParams;

    private View statusDot;
    private LinearLayout bodyLayout;
    private TextView tvStatus;
    private TextView tvStats;
    private Button btnFish;
    private Button btnMine;
    private Button btnStart;
    private Button btnStop;
    private Button btnCalibrate;

    private boolean collapsed = false;

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        windowManager = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : ACTION_SHOW;
        if (ACTION_HIDE.equals(action)) {
            removeOverlays();
            GameStateManager.getInstance().setOverlayActive(false);
            stopSelf();
            return START_NOT_STICKY;
        }

        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "กรุณาอนุญาตแสดงทับแอปอื่น (Overlay) ก่อนใช้งาน", Toast.LENGTH_SHORT).show();
            stopSelf();
            return START_NOT_STICKY;
        }

        startForegroundSafely();

        if (floatingView == null) {
            createFloatingPanel();
        }
        GameStateManager.getInstance().addListener(this);
        GameStateManager.getInstance().setOverlayActive(true);
        renderState(GameStateManager.getInstance());
        return START_STICKY;
    }

    private void startForegroundSafely() {
        Intent openApp = new Intent(this, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(
                this, 20, openApp, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("SA-MP AutoX Floating Control")
                .setContentText("แผงควบคุมลอยพร้อมใช้งานเหนือเกม")
                .setSmallIcon(R.drawable.ic_overlay)
                .setOngoing(true)
                .setContentIntent(contentIntent)
                .build();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private int getOverlayWindowType() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        }
        return WindowManager.LayoutParams.TYPE_PHONE;
    }

    private void createFloatingPanel() {
        floatingView = LayoutInflater.from(this).inflate(R.layout.overlay_floating_control, null);
        floatingParams = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                getOverlayWindowType(),
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT
        );
        floatingParams.gravity = Gravity.TOP | Gravity.START;
        floatingParams.x = 32;
        floatingParams.y = 140;

        statusDot = floatingView.findViewById(R.id.floating_status_dot);
        bodyLayout = floatingView.findViewById(R.id.floating_body);
        tvStatus = floatingView.findViewById(R.id.floating_status_text);
        tvStats = floatingView.findViewById(R.id.floating_stats_text);
        btnFish = floatingView.findViewById(R.id.floating_btn_mode_fish);
        btnMine = floatingView.findViewById(R.id.floating_btn_mode_mine);
        btnStart = floatingView.findViewById(R.id.floating_btn_start);
        btnStop = floatingView.findViewById(R.id.floating_btn_stop);
        btnCalibrate = floatingView.findViewById(R.id.floating_btn_calibrate);
        Button btnEmergency = floatingView.findViewById(R.id.floating_btn_emergency);
        ImageButton btnCollapse = floatingView.findViewById(R.id.floating_btn_collapse);
        ImageButton btnClose = floatingView.findViewById(R.id.floating_btn_close);
        View dragHandle = floatingView.findViewById(R.id.floating_drag_handle);

        dragHandle.setOnTouchListener(new DragTouchListener(floatingParams, floatingView));

        btnCollapse.setOnClickListener(v -> {
            collapsed = !collapsed;
            bodyLayout.setVisibility(collapsed ? View.GONE : View.VISIBLE);
        });

        btnClose.setOnClickListener(v -> {
            removeOverlays();
            GameStateManager.getInstance().setOverlayActive(false);
            stopSelf();
        });

        btnFish.setOnClickListener(v -> {
            if (!GameStateManager.getInstance().isRunning()) {
                GameStateManager.getInstance().setSelectedMode(GameStateManager.Mode.FISHING);
            } else {
                Toast.makeText(this, "กรุณากด STOP ก่อนสลับโหมด", Toast.LENGTH_SHORT).show();
            }
        });

        btnMine.setOnClickListener(v -> {
            if (!GameStateManager.getInstance().isRunning()) {
                GameStateManager.getInstance().setSelectedMode(GameStateManager.Mode.MINING);
            } else {
                Toast.makeText(this, "กรุณากด STOP ก่อนสลับโหมด", Toast.LENGTH_SHORT).show();
            }
        });

        btnStart.setOnClickListener(v -> startSelectedMode());
        btnStop.setOnClickListener(v -> stopAutomation("หยุดระบบจาก Floating Control"));
        btnEmergency.setOnClickListener(v ->
                GameStateManager.getInstance().triggerEmergencyStop("EMERGENCY STOP จาก Floating Control"));

        btnCalibrate.setOnClickListener(v -> toggleCalibrationPin());

        windowManager.addView(floatingView, floatingParams);
    }

    private void startSelectedMode() {
        GameStateManager state = GameStateManager.getInstance();
        if (!state.areRequiredPermissionsGranted(this)) {
            Toast.makeText(this, getString(R.string.err_missing_permissions), Toast.LENGTH_LONG).show();
            Intent openMain = new Intent(this, MainActivity.class);
            openMain.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(openMain);
            return;
        }
        if (state.isRunning()) {
            return;
        }
        Class<?> targetService = state.getSelectedMode() == GameStateManager.Mode.MINING
                ? MiningService.class
                : FishingService.class;
        Intent serviceIntent = new Intent(this, targetService);
        serviceIntent.setAction(state.getSelectedMode() == GameStateManager.Mode.MINING
                ? MiningService.ACTION_START
                : FishingService.ACTION_START);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }
    }

    private void stopAutomation(String reason) {
        GameStateManager.getInstance().triggerEmergencyStop(reason);
    }

    private void toggleCalibrationPin() {
        if (calibrationPinView != null) {
            saveAndRemoveCalibrationPin();
            return;
        }
        GameStateManager state = GameStateManager.getInstance();
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int screenW = Math.max(400, metrics.widthPixels);
        int screenH = Math.max(400, metrics.heightPixels);

        boolean isMining = state.getSelectedMode() == GameStateManager.Mode.MINING;
        float ratioX = isMining ? state.getMiningButtonXRatio() : state.getFishingTapXRatio();
        float ratioY = isMining ? state.getMiningButtonYRatio() : state.getFishingTapYRatio();

        TextView pin = new TextView(this);
        pin.setText(isMining ? "N\nบันทึก" : "TAP\nบันทึก");
        pin.setGravity(Gravity.CENTER);
        pin.setTextColor(ContextCompat.getColor(this, R.color.bg_obsidian));
        pin.setTextSize(11f);
        pin.setPadding(16, 16, 16, 16);

        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(ContextCompat.getColor(this, R.color.neon_green));
        circle.setStroke(4, ContextCompat.getColor(this, R.color.neon_purple));
        pin.setBackground(circle);

        int sizePx = Math.round(64 * metrics.density);
        pinParams = new WindowManager.LayoutParams(
                sizePx,
                sizePx,
                getOverlayWindowType(),
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT
        );
        pinParams.gravity = Gravity.TOP | Gravity.START;
        pinParams.x = Math.round(ratioX * screenW - sizePx / 2f);
        pinParams.y = Math.round(ratioY * screenH - sizePx / 2f);

        pin.setOnTouchListener(new DragTouchListener(pinParams, pin));
        pin.setOnClickListener(v -> saveAndRemoveCalibrationPin());

        calibrationPinView = pin;
        windowManager.addView(calibrationPinView, pinParams);
        btnCalibrate.setText("แตะที่หมุดเขียวเพื่อบันทึกตำแหน่ง");
        Toast.makeText(this, "ลากหมุดเขียวไปวางบนปุ่มในเกม แล้วแตะหมุดเพื่อบันทึก", Toast.LENGTH_LONG).show();
    }

    private void saveAndRemoveCalibrationPin() {
        if (calibrationPinView == null) return;
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int screenW = Math.max(400, metrics.widthPixels);
        int screenH = Math.max(400, metrics.heightPixels);

        float centerX = pinParams.x + pinParams.width / 2f;
        float centerY = pinParams.y + pinParams.height / 2f;
        float ratioX = Math.max(0.05f, Math.min(0.95f, centerX / screenW));
        float ratioY = Math.max(0.05f, Math.min(0.95f, centerY / screenH));

        GameStateManager state = GameStateManager.getInstance();
        if (state.getSelectedMode() == GameStateManager.Mode.MINING) {
            state.setMiningButtonXRatio(ratioX);
            state.setMiningButtonYRatio(ratioY);
        } else {
            state.setFishingTapXRatio(ratioX);
            state.setFishingTapYRatio(ratioY);
        }
        state.saveSettings(this);

        windowManager.removeView(calibrationPinView);
        calibrationPinView = null;
        btnCalibrate.setText("ปักหมุดจุดกด (N / ตกปลา)");
        Toast.makeText(
                this,
                String.format(Locale.US, "บันทึกพิกัดแล้ว: %.0f%% , %.0f%%", ratioX * 100f, ratioY * 100f),
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public void onStateChanged(GameStateManager manager) {
        renderState(manager);
    }

    private void renderState(GameStateManager state) {
        if (floatingView == null) return;
        tvStatus.setText(state.getStatusMessage());

        if (state.getSelectedMode() == GameStateManager.Mode.MINING && state.getMiningRemainingMs() > 0) {
            tvStats.setText(String.format(
                    Locale.US,
                    "รอบ:%d | เหลือ %.1fs | G%d P%d R%d",
                    state.getCycleCount(),
                    state.getMiningRemainingMs() / 1000f,
                    state.getGreenOreCount(),
                    state.getPurpleOreCount(),
                    state.getRedOreCount()
            ));
        } else {
            tvStats.setText(String.format(
                    Locale.US,
                    "รอบ:%d | แร่ G:%d P:%d R:%d",
                    state.getCycleCount(),
                    state.getGreenOreCount(),
                    state.getPurpleOreCount(),
                    state.getRedOreCount()
            ));
        }

        int dotColor;
        switch (state.getEngineState()) {
            case FISHING_ACTIVE:
            case FISHING_CAUGHT:
            case MINING_PRESSING:
            case MINING_WAIT:
            case MINING_DETECTING:
                dotColor = ContextCompat.getColor(this, R.color.neon_green);
                break;
            case WAITING_MINIGAME:
                dotColor = ContextCompat.getColor(this, R.color.neon_purple_bright);
                break;
            case ERROR:
            case STOPPED:
                dotColor = ContextCompat.getColor(this, R.color.danger_red);
                break;
            default:
                dotColor = ContextCompat.getColor(this, R.color.text_muted);
                break;
        }
        statusDot.setBackgroundTintList(ColorStateList.valueOf(dotColor));
        tvStatus.setTextColor(dotColor);

        boolean fishSelected = state.getSelectedMode() == GameStateManager.Mode.FISHING;
        btnFish.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(
                this, fishSelected ? R.color.neon_purple_dark : R.color.surface_card_alt)));
        btnMine.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(
                this, !fishSelected ? R.color.neon_purple_dark : R.color.surface_card_alt)));

        btnStart.setEnabled(!state.isRunning());
        btnStop.setEnabled(state.isRunning());
    }

    private void removeOverlays() {
        if (floatingView != null && windowManager != null) {
            try {
                windowManager.removeView(floatingView);
            } catch (Exception ignored) {}
            floatingView = null;
        }
        if (calibrationPinView != null && windowManager != null) {
            try {
                windowManager.removeView(calibrationPinView);
            } catch (Exception ignored) {}
            calibrationPinView = null;
        }
    }

    @Override
    public void onDestroy() {
        GameStateManager.getInstance().removeListener(this);
        GameStateManager.getInstance().setOverlayActive(false);
        removeOverlays();
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private class DragTouchListener implements View.OnTouchListener {
        private final WindowManager.LayoutParams params;
        private final View targetView;
        private int initialX;
        private int initialY;
        private float initialTouchX;
        private float initialTouchY;
        private boolean moved;

        DragTouchListener(WindowManager.LayoutParams params, View targetView) {
            this.params = params;
            this.targetView = targetView;
        }

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    initialX = params.x;
                    initialY = params.y;
                    initialTouchX = event.getRawX();
                    initialTouchY = event.getRawY();
                    moved = false;
                    return true;
                case MotionEvent.ACTION_MOVE:
                    int dx = Math.round(event.getRawX() - initialTouchX);
                    int dy = Math.round(event.getRawY() - initialTouchY);
                    if (Math.abs(dx) > 8 || Math.abs(dy) > 8) {
                        moved = true;
                    }
                    params.x = initialX + dx;
                    params.y = initialY + dy;
                    if (windowManager != null && targetView.isAttachedToWindow()) {
                        windowManager.updateViewLayout(targetView, params);
                    }
                    return true;
                case MotionEvent.ACTION_UP:
                    if (!moved) {
                        v.performClick();
                    }
                    return true;
                default:
                    return false;
            }
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "SA-MP AutoX Overlay",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }
}
