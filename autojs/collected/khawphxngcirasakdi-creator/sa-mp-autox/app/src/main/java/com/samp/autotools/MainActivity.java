package com.samp.autotools;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.R;
import com.google.android.material.button.MaterialButton;

import java.util.Locale;

/**
 * Main Dashboard activity for SA-MP AutoX.
 * Displays live automation status, cycle & ore counters, permission gates, mode selectors,
 * settings dialog, floating control launcher, and immediate Emergency Stop.
 */
public class MainActivity extends AppCompatActivity implements GameStateManager.StateListener {

    private GameStateManager stateManager;

    private View viewStatusDot;
    private TextView tvStateBadge;
    private TextView tvStatusMessage;
    private TextView tvTelemetryDetail;
    private ProgressBar progressStatusBar;

    private LinearLayout btnModeFishing;
    private LinearLayout btnModeMining;
    private MaterialButton btnStart;
    private MaterialButton btnStop;
    private MaterialButton btnFloatingControl;
    private Button btnEmergencyStop;

    private TextView tvCycleCount;
    private TextView tvOreGreenCount;
    private TextView tvOrePurpleCount;
    private TextView tvOreRedCount;

    private TextView tvPermAccessibility;
    private TextView tvPermOverlay;
    private TextView tvPermCapture;
    private TextView tvPermNotif;
    private View rowPermNotif;

    private ActivityResultLauncher<Intent> projectionLauncher;
    private ActivityResultLauncher<String> notificationPermissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        stateManager = GameStateManager.getInstance();
        stateManager.loadSettings(this);
        stateManager.setEmergencyStopHook(this::stopAllWorkerServices);

        setupInsetsAndResponsiveWidth();
        bindViews();
        registerLaunchers();
        setupClickListeners();
    }

    private void setupInsetsAndResponsiveWidth() {
        View root = findViewById(R.id.dashboard_root);
        View container = findViewById(R.id.dashboard_container);
        final int basePadPx = Math.round(16 * getResources().getDisplayMetrics().density);

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, windowInsets) -> {
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    basePadPx + insets.left,
                    basePadPx + insets.top,
                    basePadPx + insets.right,
                    basePadPx + insets.bottom
            );
            return windowInsets;
        });

        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int maxPx = Math.round(600 * metrics.density);
        if (metrics.widthPixels > maxPx) {
            ViewGroup.LayoutParams lp = container.getLayoutParams();
            lp.width = maxPx;
            container.setLayoutParams(lp);
        }
    }

    private void bindViews() {
        viewStatusDot = findViewById(R.id.view_status_dot);
        tvStateBadge = findViewById(R.id.tv_state_badge);
        tvStatusMessage = findViewById(R.id.tv_status_message);
        tvTelemetryDetail = findViewById(R.id.tv_telemetry_detail);
        progressStatusBar = findViewById(R.id.progress_status_bar);

        btnModeFishing = findViewById(R.id.btn_mode_fishing);
        btnModeMining = findViewById(R.id.btn_mode_mining);
        btnStart = findViewById(R.id.btn_start);
        btnStop = findViewById(R.id.btn_stop);
        btnFloatingControl = findViewById(R.id.btn_floating_control);
        btnEmergencyStop = findViewById(R.id.btn_emergency_stop);

        tvCycleCount = findViewById(R.id.tv_cycle_count);
        tvOreGreenCount = findViewById(R.id.tv_ore_green_count);
        tvOrePurpleCount = findViewById(R.id.tv_ore_purple_count);
        tvOreRedCount = findViewById(R.id.tv_ore_red_count);

        tvPermAccessibility = findViewById(R.id.tv_perm_accessibility_status);
        tvPermOverlay = findViewById(R.id.tv_perm_overlay_status);
        tvPermCapture = findViewById(R.id.tv_perm_capture_status);
        tvPermNotif = findViewById(R.id.tv_perm_notif_status);
        rowPermNotif = findViewById(R.id.row_perm_notifications);
    }

    private void registerLaunchers() {
        projectionLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        ScreenCaptureService.setProjectionPermission(result.getResultCode(), result.getData());
                        Intent captureIntent = new Intent(this, ScreenCaptureService.class);
                        captureIntent.setAction(ScreenCaptureService.ACTION_START);
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            startForegroundService(captureIntent);
                        } else {
                            startService(captureIntent);
                        }
                        Toast.makeText(this, "เริ่มการจับภาพหน้าจอแล้ว", Toast.LENGTH_SHORT).show();
                    } else {
                        stateManager.setScreenCaptureActive(false);
                        Toast.makeText(this, "ไม่ได้รับสิทธิ์จับภาพหน้าจอ ระบบจะไม่ทำงาน", Toast.LENGTH_LONG).show();
                    }
                    refreshPermissionIndicators();
                }
        );

        notificationPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                granted -> {
                    if (!granted) {
                        Toast.makeText(this, "แนะนำให้เปิดสิทธิ์แจ้งเตือนเพื่อแสดงสถานะเบื้องหลัง", Toast.LENGTH_SHORT).show();
                    }
                    refreshPermissionIndicators();
                }
        );
    }

    private void setupClickListeners() {
        btnModeFishing.setOnClickListener(v -> {
            if (stateManager.isRunning()) {
                Toast.makeText(this, "กรุณากด STOP ก่อนเปลี่ยนโหมด", Toast.LENGTH_SHORT).show();
                return;
            }
            stateManager.setSelectedMode(GameStateManager.Mode.FISHING);
        });

        btnModeMining.setOnClickListener(v -> {
            if (stateManager.isRunning()) {
                Toast.makeText(this, "กรุณากด STOP ก่อนเปลี่ยนโหมด", Toast.LENGTH_SHORT).show();
                return;
            }
            stateManager.setSelectedMode(GameStateManager.Mode.MINING);
        });

        btnStart.setOnClickListener(v -> handleStartClicked());
        btnStop.setOnClickListener(v -> stateManager.triggerEmergencyStop("หยุดการทำงานโดยผู้ใช้"));
        btnEmergencyStop.setOnClickListener(v -> stateManager.triggerEmergencyStop("EMERGENCY STOP!"));

        btnFloatingControl.setOnClickListener(v -> toggleFloatingControl());

        ImageButton btnSettingsIcon = findViewById(R.id.btn_open_settings);
        MaterialButton btnSettingsText = findViewById(R.id.btn_settings_text);
        btnSettingsIcon.setOnClickListener(v -> showSettingsDialog());
        btnSettingsText.setOnClickListener(v -> showSettingsDialog());

        findViewById(R.id.btn_reset_counters).setOnClickListener(v -> {
            stateManager.resetSessionCounters();
            Toast.makeText(this, "รีเซ็ตตัวนับรอบและแร่แล้ว", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_grant_accessibility).setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
        });

        findViewById(R.id.btn_grant_overlay).setOnClickListener(v -> {
            Intent intent = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        findViewById(R.id.btn_grant_capture).setOnClickListener(v -> requestScreenCapturePermission());

        findViewById(R.id.btn_grant_notifications).setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        });
    }

    private void requestScreenCapturePermission() {
        MediaProjectionManager projectionManager =
                (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
        if (projectionManager == null) {
            Toast.makeText(this, "อุปกรณ์นี้ไม่รองรับ MediaProjection", Toast.LENGTH_SHORT).show();
            return;
        }
        projectionLauncher.launch(projectionManager.createScreenCaptureIntent());
    }

    private void handleStartClicked() {
        if (!AccessibilityController.isServiceEnabled()) {
            Toast.makeText(this, "กรุณาเปิด Accessibility Service ก่อนเริ่ม", Toast.LENGTH_LONG).show();
            return;
        }
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "กรุณาอนุญาต Overlay (แสดงทับแอปอื่น) ก่อนเริ่ม", Toast.LENGTH_LONG).show();
            return;
        }
        if (!stateManager.isScreenCaptureActive()) {
            Toast.makeText(this, "กรุณาอนุญาต Screen Capture ก่อนเริ่ม", Toast.LENGTH_LONG).show();
            requestScreenCapturePermission();
            return;
        }
        if (stateManager.isRunning()) {
            return;
        }

        boolean isMining = stateManager.getSelectedMode() == GameStateManager.Mode.MINING;
        Intent serviceIntent = new Intent(this, isMining ? MiningService.class : FishingService.class);
        serviceIntent.setAction(isMining ? MiningService.ACTION_START : FishingService.ACTION_START);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }
    }

    private void toggleFloatingControl() {
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "กรุณาอนุญาตแสดงทับแอปอื่นก่อนเปิด Floating Control", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
            return;
        }
        Intent overlayIntent = new Intent(this, FloatingControlService.class);
        overlayIntent.setAction(stateManager.isOverlayActive()
                ? FloatingControlService.ACTION_HIDE
                : FloatingControlService.ACTION_SHOW);
        if (!stateManager.isOverlayActive() && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(overlayIntent);
        } else {
            startService(overlayIntent);
        }
    }

    private void stopAllWorkerServices() {
        stopService(new Intent(this, FishingService.class));
        stopService(new Intent(this, MiningService.class));
    }

    private void showSettingsDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_settings, null);

        RadioGroup rgDir = view.findViewById(R.id.rg_fishing_direction);
        RadioButton rbUp = view.findViewById(R.id.rb_hold_up);
        RadioButton rbDown = view.findViewById(R.id.rb_hold_down);

        TextView tvSens = view.findViewById(R.id.tv_fishing_sensitivity_label);
        SeekBar seekSens = view.findViewById(R.id.seek_fishing_sensitivity);
        TextView tvHold = view.findViewById(R.id.tv_fishing_hold_label);
        SeekBar seekHold = view.findViewById(R.id.seek_fishing_hold);
        TextView tvScan = view.findViewById(R.id.tv_fishing_scan_label);
        SeekBar seekScan = view.findViewById(R.id.seek_fishing_scan);
        TextView tvTapCoords = view.findViewById(R.id.tv_fishing_tap_coords);
        SeekBar seekTapX = view.findViewById(R.id.seek_fishing_tap_x);
        SeekBar seekTapY = view.findViewById(R.id.seek_fishing_tap_y);

        TextView tvMineWait = view.findViewById(R.id.tv_mining_wait_label);
        SeekBar seekMineWait = view.findViewById(R.id.seek_mining_wait);
        TextView tvMineLimit = view.findViewById(R.id.tv_mining_limit_label);
        SeekBar seekMineLimit = view.findViewById(R.id.seek_mining_limit);
        TextView tvMineSens = view.findViewById(R.id.tv_mining_sensitivity_label);
        SeekBar seekMineSens = view.findViewById(R.id.seek_mining_sensitivity);
        TextView tvMineCoords = view.findViewById(R.id.tv_mining_btn_coords);
        SeekBar seekMineX = view.findViewById(R.id.seek_mining_btn_x);
        SeekBar seekMineY = view.findViewById(R.id.seek_mining_btn_y);

        // Bind current values
        if (stateManager.getFishingControlDirection() == GameStateManager.FishingControlDirection.HOLD_MOVES_UP) {
            rbUp.setChecked(true);
        } else {
            rbDown.setChecked(true);
        }

        int sensProg = Math.round((stateManager.getFishingSensitivity() - 0.01f) * 1000f);
        seekSens.setProgress(Math.max(0, Math.min(140, sensProg)));
        tvSens.setText(String.format(Locale.US, "ความไวการตรวจจับปลา (Deadband): %.3f", stateManager.getFishingSensitivity()));

        seekHold.setProgress(Math.max(0, stateManager.getFishingHoldDurationMs() - 45));
        tvHold.setText(String.format(Locale.US, "จังหวะแตะค้างพื้นฐาน: %d ms", stateManager.getFishingHoldDurationMs()));

        seekScan.setProgress(Math.max(0, stateManager.getFishingScanIntervalMs() - 35));
        tvScan.setText(String.format(Locale.US, "ความเร็วสแกนภาพ: %d ms", stateManager.getFishingScanIntervalMs()));

        seekTapX.setProgress(Math.round(stateManager.getFishingTapXRatio() * 100f));
        seekTapY.setProgress(Math.round(stateManager.getFishingTapYRatio() * 100f));
        tvTapCoords.setText(String.format(Locale.US, "จุดแตะตกปลา (X%% / Y%%): %d%% / %d%%",
                seekTapX.getProgress(), seekTapY.getProgress()));

        seekMineWait.setProgress((int) Math.max(0L, stateManager.getMiningWaitDurationMs() - 4000L));
        tvMineWait.setText(String.format(Locale.US, "เวลารอต่อรอบขุด: %.1f วินาที", stateManager.getMiningWaitDurationMs() / 1000f));

        seekMineLimit.setProgress(stateManager.getMiningOreLimit());
        tvMineLimit.setText(String.format(Locale.US, "หยุดอัตโนมัติเมื่อแร่ครบ: %d ชิ้น", stateManager.getMiningOreLimit()));

        seekMineSens.setProgress(Math.round(stateManager.getMiningDetectionSensitivity() * 100f));
        tvMineSens.setText(String.format(Locale.US, "ความไวตรวจจับสีแร่: %d%%", seekMineSens.getProgress()));

        seekMineX.setProgress(Math.round(stateManager.getMiningButtonXRatio() * 100f));
        seekMineY.setProgress(Math.round(stateManager.getMiningButtonYRatio() * 100f));
        tvMineCoords.setText(String.format(Locale.US, "ตำแหน่งปุ่ม N (X%% / Y%%): %d%% / %d%%",
                seekMineX.getProgress(), seekMineY.getProgress()));

        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (seekBar == seekSens) {
                    float val = 0.01f + progress / 1000f;
                    tvSens.setText(String.format(Locale.US, "ความไวการตรวจจับปลา (Deadband): %.3f", val));
                } else if (seekBar == seekHold) {
                    tvHold.setText(String.format(Locale.US, "จังหวะแตะค้างพื้นฐาน: %d ms", 45 + progress));
                } else if (seekBar == seekScan) {
                    tvScan.setText(String.format(Locale.US, "ความเร็วสแกนภาพ: %d ms", 35 + progress));
                } else if (seekBar == seekTapX || seekBar == seekTapY) {
                    tvTapCoords.setText(String.format(Locale.US, "จุดแตะตกปลา (X%% / Y%%): %d%% / %d%%",
                            Math.max(5, seekTapX.getProgress()), Math.max(5, seekTapY.getProgress())));
                } else if (seekBar == seekMineWait) {
                    tvMineWait.setText(String.format(Locale.US, "เวลารอต่อรอบขุด: %.1f วินาที", (4000 + progress) / 1000f));
                } else if (seekBar == seekMineLimit) {
                    int lim = Math.max(1, progress);
                    tvMineLimit.setText(String.format(Locale.US, "หยุดอัตโนมัติเมื่อแร่ครบ: %d ชิ้น", lim));
                } else if (seekBar == seekMineSens) {
                    int sens = Math.max(25, progress);
                    tvMineSens.setText(String.format(Locale.US, "ความไวตรวจจับสีแร่: %d%%", sens));
                } else if (seekBar == seekMineX || seekBar == seekMineY) {
                    tvMineCoords.setText(String.format(Locale.US, "ตำแหน่งปุ่ม N (X%% / Y%%): %d%% / %d%%",
                            Math.max(5, seekMineX.getProgress()), Math.max(5, seekMineY.getProgress())));
                }
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        seekSens.setOnSeekBarChangeListener(listener);
        seekHold.setOnSeekBarChangeListener(listener);
        seekScan.setOnSeekBarChangeListener(listener);
        seekTapX.setOnSeekBarChangeListener(listener);
        seekTapY.setOnSeekBarChangeListener(listener);
        seekMineWait.setOnSeekBarChangeListener(listener);
        seekMineLimit.setOnSeekBarChangeListener(listener);
        seekMineSens.setOnSeekBarChangeListener(listener);
        seekMineX.setOnSeekBarChangeListener(listener);
        seekMineY.setOnSeekBarChangeListener(listener);

        new AlertDialog.Builder(this)
                .setView(view)
                .setPositiveButton("บันทึกค่า", (dialog, which) -> {
                    stateManager.setFishingControlDirection(
                            rgDir.getCheckedRadioButtonId() == R.id.rb_hold_down
                                    ? GameStateManager.FishingControlDirection.HOLD_MOVES_DOWN
                                    : GameStateManager.FishingControlDirection.HOLD_MOVES_UP
                    );
                    stateManager.setFishingSensitivity(0.01f + seekSens.getProgress() / 1000f);
                    stateManager.setFishingHoldDurationMs(45 + seekHold.getProgress());
                    stateManager.setFishingScanIntervalMs(35 + seekScan.getProgress());
                    stateManager.setFishingTapXRatio(Math.max(5, seekTapX.getProgress()) / 100f);
                    stateManager.setFishingTapYRatio(Math.max(5, seekTapY.getProgress()) / 100f);

                    stateManager.setMiningWaitDurationMs(4000L + seekMineWait.getProgress());
                    stateManager.setMiningOreLimit(Math.max(1, seekMineLimit.getProgress()));
                    stateManager.setMiningDetectionSensitivity(Math.max(25, seekMineSens.getProgress()) / 100f);
                    stateManager.setMiningButtonXRatio(Math.max(5, seekMineX.getProgress()) / 100f);
                    stateManager.setMiningButtonYRatio(Math.max(5, seekMineY.getProgress()) / 100f);
                    stateManager.saveSettings(this);
                    Toast.makeText(this, "บันทึกการตั้งค่าเรียบร้อย", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("ยกเลิก", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        stateManager.setAccessibilityConnected(AccessibilityController.isServiceEnabled());
        stateManager.addListener(this);
        refreshPermissionIndicators();
        onStateChanged(stateManager);
    }

    @Override
    protected void onPause() {
        super.onPause();
        stateManager.removeListener(this);
    }

    private void refreshPermissionIndicators() {
        boolean hasAccessibility = AccessibilityController.isServiceEnabled();
        boolean hasOverlay = Settings.canDrawOverlays(this);
        boolean hasCapture = stateManager.isScreenCaptureActive();

        updatePermText(tvPermAccessibility, hasAccessibility);
        updatePermText(tvPermOverlay, hasOverlay);
        updatePermText(tvPermCapture, hasCapture);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            rowPermNotif.setVisibility(View.VISIBLE);
            boolean hasNotif = ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    == PackageManager.PERMISSION_GRANTED;
            updatePermText(tvPermNotif, hasNotif);
        } else {
            rowPermNotif.setVisibility(View.GONE);
        }
    }

    private void updatePermText(TextView tv, boolean granted) {
        tv.setText(granted ? R.string.perm_granted : R.string.perm_missing);
        tv.setTextColor(ContextCompat.getColor(this, granted ? R.color.neon_green : R.color.danger_red));
    }

    @Override
    public void onStateChanged(GameStateManager state) {
        tvStatusMessage.setText(state.getStatusMessage());
        tvTelemetryDetail.setText(state.getLastTelemetry());
        tvStateBadge.setText(state.getEngineState().name());

        int oreLimit = state.getMiningOreLimit();
        tvCycleCount.setText(String.valueOf(state.getCycleCount()));
        tvOreGreenCount.setText(String.format(Locale.US, "%d/%d", state.getGreenOreCount(), oreLimit));
        tvOrePurpleCount.setText(String.format(Locale.US, "%d/%d", state.getPurpleOreCount(), oreLimit));
        tvOreRedCount.setText(String.format(Locale.US, "%d/%d", state.getRedOreCount(), oreLimit));

        int statusColor;
        int progressValue;
        switch (state.getEngineState()) {
            case FISHING_ACTIVE:
            case FISHING_CAUGHT:
            case MINING_PRESSING:
            case MINING_DETECTING:
                statusColor = ContextCompat.getColor(this, R.color.neon_green);
                progressValue = 100;
                break;
            case MINING_WAIT:
                statusColor = ContextCompat.getColor(this, R.color.neon_green);
                long total = Math.max(1L, state.getMiningWaitDurationMs());
                long elapsed = Math.max(0L, total - state.getMiningRemainingMs());
                progressValue = (int) ((elapsed * 100L) / total);
                break;
            case WAITING_MINIGAME:
                statusColor = ContextCompat.getColor(this, R.color.neon_purple_bright);
                progressValue = 35;
                break;
            case ERROR:
            case STOPPED:
                statusColor = ContextCompat.getColor(this, R.color.danger_red);
                progressValue = 0;
                break;
            default:
                statusColor = ContextCompat.getColor(this, R.color.text_muted);
                progressValue = 0;
                break;
        }

        tvStatusMessage.setTextColor(statusColor);
        viewStatusDot.setBackgroundTintList(ColorStateList.valueOf(statusColor));
        progressStatusBar.setProgress(progressValue);
        progressStatusBar.setProgressTintList(ColorStateList.valueOf(statusColor));

        boolean fishingSelected = state.getSelectedMode() == GameStateManager.Mode.FISHING;
        btnModeFishing.setBackgroundResource(fishingSelected ? R.drawable.bg_card_green_active : R.drawable.bg_card_obsidian);
        btnModeMining.setBackgroundResource(!fishingSelected ? R.drawable.bg_card_purple_active : R.drawable.bg_card_obsidian);

        btnStart.setEnabled(!state.isRunning());
        btnStart.setAlpha(state.isRunning() ? 0.45f : 1.0f);
        btnStop.setEnabled(state.isRunning());
        btnStop.setAlpha(state.isRunning() ? 1.0f : 0.55f);

        btnFloatingControl.setText(state.isOverlayActive()
                ? "ปิด Floating Control"
                : getString(R.string.btn_floating_control));

        refreshPermissionIndicators();
    }
}
