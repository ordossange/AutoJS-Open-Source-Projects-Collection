package com.auto.hotspot;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 100, 40, 40);

        TextView title = new TextView(this);
        title.setText("Net + Hotspot Auto-On\n\nStep 1: Enable Accessibility access.\nStep 2: Disable battery optimization + enable Autostart (MIUI).\nStep 3: Tap 'Start Monitoring'.\n\nHar 29 second me check hoga. Agar net/hotspot off mile, 20 second baad pehle net, phir hotspot auto-on ho jayega — screen off ho tab bhi.");
        title.setTextSize(16);
        root.addView(title);

        Button accessibilityBtn = new Button(this);
        accessibilityBtn.setText("1) Open Accessibility Settings");
        accessibilityBtn.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(accessibilityBtn);

        Button batteryBtn = new Button(this);
        batteryBtn.setText("2) Disable Battery Optimization");
        batteryBtn.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setAction(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
            intent.setData(Uri.parse("package:" + getPackageName()));
            try {
                startActivity(intent);
            } catch (Exception e) {
                startActivity(new Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS));
            }
        });
        root.addView(batteryBtn);

        Button autostartBtn = new Button(this);
        autostartBtn.setText("2b) Open MIUI Security App (set Autostart ON)");
        autostartBtn.setOnClickListener(v -> {
            try {
                Intent intent = new Intent();
                intent.setClassName("com.miui.securitycenter",
                        "com.miui.permcenter.autostart.AutoStartManagementActivity");
                startActivity(intent);
            } catch (Exception e) {
                // MIUI nahi hai ya activity naam alag hai — ignore
            }
        });
        root.addView(autostartBtn);

        Button startBtn = new Button(this);
        startBtn.setText("3) Start Monitoring");
        startBtn.setOnClickListener(v -> {
            if (!isAccessibilityServiceEnabled()) {
                title.setText("Accessibility permission NOT enabled. Step 1 karo, 'Hotspot Auto On' ko list me ON karo, fir wapas aa ke Start dabao.");
                return;
            }
            Intent svc = new Intent(this, HotspotMonitorService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(svc);
            } else {
                startService(svc);
            }
            title.setText("Monitoring started. Screen band kar sakte ho — background me chalta rahega.");
        });
        root.addView(startBtn);

        setContentView(root);
    }

    private boolean isAccessibilityServiceEnabled() {
        AccessibilityManager am = (AccessibilityManager) getSystemService(ACCESSIBILITY_SERVICE);
        if (am == null) return false;
        List<android.accessibilityservice.AccessibilityServiceInfo> enabledServices =
                am.getEnabledAccessibilityServiceList(AccessibilityManager.FEEDBACK_ALL_MASK);
        for (android.accessibilityservice.AccessibilityServiceInfo info : enabledServices) {
            String id = info.getId();
            if (!TextUtils.isEmpty(id) && id.contains(getPackageName())) {
                return true;
            }
        }
        return false;
    }
}
