package com.gpo.payoutagent;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText urlField, codeField, mpinField;
    private TextView codeWarning, serviceStatus, diagText, logText;
    private View     diagPanel;
    private Button   btnStart, btnTest;
    private ScrollView logScroll;

    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private final Runnable refreshRunnable = new Runnable() {
        @Override public void run() {
            refreshServiceStatus();
            refreshLogs();
            uiHandler.postDelayed(this, 2_000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        requestNotificationPermission();
        requestOverlayPermission();
        bindViews();
        loadPrefs();
        setupListeners();
    }

    @Override protected void onResume()  { super.onResume();  uiHandler.post(refreshRunnable); }
    @Override protected void onPause()   { super.onPause();   uiHandler.removeCallbacks(refreshRunnable); }

    // ── Binding ────────────────────────────────────────────────────────────────

    private void bindViews() {
        urlField      = findViewById(R.id.gateway_url);
        codeField     = findViewById(R.id.device_code);
        mpinField     = findViewById(R.id.mpin);
        codeWarning   = findViewById(R.id.device_code_warning);
        serviceStatus = findViewById(R.id.service_status);
        diagPanel     = findViewById(R.id.diag_panel);
        diagText      = findViewById(R.id.diag_text);
        logText       = findViewById(R.id.log_text);
        logScroll     = findViewById(R.id.log_scroll);
        btnStart      = findViewById(R.id.btn_start);
        btnTest       = findViewById(R.id.btn_test);
    }

    // ── Preferences ────────────────────────────────────────────────────────────

    private void loadPrefs() {
        SharedPreferences prefs = prefs();
        String savedCode = prefs.getString(AgentService.PREF_DEVICE_CODE,
                AgentService.defaultDeviceCode(this));

        urlField.setText(prefs.getString(AgentService.PREF_URL, AgentService.DEFAULT_URL));
        codeField.setText(savedCode);
        mpinField.setText(prefs.getString(AgentService.PREF_MPIN, ""));

        validateCode(savedCode);
    }

    // ── Listeners ──────────────────────────────────────────────────────────────

    private void setupListeners() {
        // device_code live validation
        codeField.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) {}
            @Override public void afterTextChanged(Editable s) { validateCode(s.toString().trim()); }
        });

        // Save
        findViewById(R.id.btn_save).setOnClickListener(v -> {
            prefs().edit()
                    .putString(AgentService.PREF_URL,         urlField.getText().toString().trim())
                    .putString(AgentService.PREF_DEVICE_CODE, codeField.getText().toString().trim())
                    .putString(AgentService.PREF_MPIN,        mpinField.getText().toString().trim())
                    .apply();
            Toast.makeText(this, "Saved — restart agent to apply", Toast.LENGTH_SHORT).show();
        });

        // Test Connection
        btnTest.setOnClickListener(v -> runTestConnection());

        // Start
        btnStart.setOnClickListener(v -> {
            Intent i = new Intent(this, AgentService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(i);
            else startService(i);
            uiHandler.postDelayed(this::refreshServiceStatus, 400);
        });

        // Stop
        findViewById(R.id.btn_stop).setOnClickListener(v -> {
            stopService(new Intent(this, AgentService.class));
            uiHandler.postDelayed(this::refreshServiceStatus, 400);
        });
    }

    // ── Validation ─────────────────────────────────────────────────────────────

    private void validateCode(String code) {
        boolean invalid = code.isEmpty() || code.equalsIgnoreCase("unknown");
        codeWarning.setVisibility(invalid ? View.VISIBLE : View.GONE);
        btnStart.setEnabled(!invalid);
    }

    // ── Test Connection ────────────────────────────────────────────────────────

    private void runTestConnection() {
        String baseUrl    = urlField.getText().toString().trim();
        String deviceCode = codeField.getText().toString().trim();
        String deviceName = Build.BRAND + " " + Build.MODEL;

        if (baseUrl.isEmpty()) {
            Toast.makeText(this, "Enter a Gateway URL first", Toast.LENGTH_SHORT).show();
            return;
        }

        btnTest.setEnabled(false);
        btnTest.setText("Testing…");
        diagPanel.setVisibility(View.VISIBLE);
        diagText.setText("Connecting…");
        diagText.setTextColor(Color.parseColor("#64748b"));

        new Thread(() -> {
            GatewayClient client = new GatewayClient(baseUrl);
            GatewayClient.TestResult r = client.testHeartbeat(deviceCode, deviceName);

            String display = buildDiagText(baseUrl, r);
            boolean ok = r.error == null && r.httpStatus >= 200 && r.httpStatus < 300;

            uiHandler.post(() -> {
                diagText.setText(display);
                diagText.setTextColor(Color.parseColor(ok ? "#166534" : "#b91c1c"));
                btnTest.setEnabled(true);
                btnTest.setText("Test Connection");
            });
        }).start();
    }

    private static String buildDiagText(String baseUrl, GatewayClient.TestResult r) {
        StringBuilder sb = new StringBuilder();
        sb.append("Gateway URL:   ").append(baseUrl).append('\n');
        sb.append("Request URL:   ").append(r.requestUrl).append('\n');
        if (r.error != null) {
            sb.append("Error:         ").append(r.error);
        } else {
            sb.append("HTTP Status:   ").append(r.httpStatus).append('\n');
            String body = r.responseBody != null ? r.responseBody : "(empty)";
            if (body.length() > 600) body = body.substring(0, 600) + "…";
            sb.append("Response:\n").append(body);
        }
        return sb.toString();
    }

    // ── Status & log refresh ───────────────────────────────────────────────────

    private void refreshServiceStatus() {
        if (AgentService.isRunning()) {
            // 连不上网关时不要只显示"running" —— 那正是默认地址错了三个月没人发现的原因
            if (AgentService.isGatewayDown()) {
                String err = AgentService.getGatewayError();
                serviceStatus.setText("⚠ 网关不可达: " + AgentService.getGatewayUrl()
                        + (err != null ? "\n" + err : ""));
                serviceStatus.setTextColor(Color.parseColor("#b91c1c"));
                return;
            }
            serviceStatus.setText("● Service running");
            serviceStatus.setTextColor(Color.parseColor("#16a34a"));
        } else {
            serviceStatus.setText("● Service idle");
            serviceStatus.setTextColor(Color.parseColor("#64748b"));
        }
    }

    private void refreshLogs() {
        List<String> logs = AgentService.getRecentLogs();
        if (logs.isEmpty()) {
            logText.setText("No logs yet.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String line : logs) sb.append(line).append('\n');
        logText.setText(sb.toString().trim());
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    private SharedPreferences prefs() {
        return getSharedPreferences(AgentService.PREF_FILE, MODE_PRIVATE);
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
    }

    private void requestOverlayPermission() {
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "请允许悬浮窗权限以启用状态球", Toast.LENGTH_LONG).show();
            Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
            startActivity(i);
        }
    }
}
