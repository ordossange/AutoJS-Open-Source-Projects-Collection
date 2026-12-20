package com.adskipper;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

/**
 * 入口 Activity:状态说明 + 跳转到系统无障碍设置 + 打开详细设置。
 * 适配安卓 8~15,并针对小米 / 红米(HyperOS / MIUI)提供自启动与省电白名单入口。
 */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnA11y = (Button) findViewById(R.id.btnA11y);
        Button btnSettings = (Button) findViewById(R.id.btnSettings);
        Button btnXiaomi = (Button) findViewById(R.id.btnXiaomi);
        Button btnBattery = (Button) findViewById(R.id.btnBattery);

        btnA11y.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                } catch (Exception ignored) { }
            }
        });

        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, SettingsActivity.class));
            }
        });

        // 小米 / 红米:直达「自启动 / 后台运行」授权页
        btnXiaomi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openXiaomiAutoStart();
            }
        });

        // 省电优化白名单(忽略电池优化)
        btnBattery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openBatteryOptimization();
            }
        });

        refreshStatus();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshStatus();
    }

    private void refreshStatus() {
        TextView tv = (TextView) findViewById(R.id.tvStatus);
        if (tv == null) return;
        boolean on = Prefs.isServiceEnabled(this);
        tv.setText(on
                ? "服务状态:✅ 已开启,正在全局拦截广告"
                : "服务状态:❌ 未开启,请先点「开启无障碍」");
    }

    /** 小米 / 红米安全中心的自启动与后台权限页(尽力打开,失败回退到应用详情) */
    private void openXiaomiAutoStart() {
        try {
            Intent i = new Intent();
            i.setComponent(new ComponentName(
                    "com.miui.securitycenter",
                    "com.miui.permcenter.autosettings.AutoSettingsActivity"));
            i.setData(Uri.parse("package:" + getPackageName()));
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        } catch (Exception e1) {
            try {
                // 回退:打开应用详情页,用户手动设置自启动
                Intent i = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                i.setData(Uri.parse("package:" + getPackageName()));
                startActivity(i);
            } catch (Exception e2) {
                Toast.makeText(this, "请手动到系统设置 → 应用管理 → AdSkipper → 自启动", Toast.LENGTH_LONG).show();
            }
        }
    }

    /** 忽略电池优化(让服务不被系统回收) */
    private void openBatteryOptimization() {
        try {
            // 直接请求把本应用加入电池优化白名单
            Intent i = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
            i.setData(Uri.parse("package:" + getPackageName()));
            startActivity(i);
        } catch (Exception e1) {
            try {
                // 回退:打开电池优化总设置页
                startActivity(new Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS));
            } catch (Exception e2) {
                Toast.makeText(this, "请手动到系统设置 → 电池 → 应用省电策略 → 无限制", Toast.LENGTH_LONG).show();
            }
        }
    }
}
