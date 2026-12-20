package com.adskipper;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 设置界面:开关、关键字编辑、白名单 App 勾选。保存后无障碍服务实时读取。
 */
public class SettingsActivity extends Activity {

    static class AppEntry {
        String pkg;
        String label;
        boolean checked;
    }

    private SharedPreferences sp;
    private Switch swSkip, swClose, swFeed, swCorner;
    private EditText etSkip, etClose, etAd;
    private ListView lvApps;
    private List<AppEntry> apps = new ArrayList<>();
    private Set<String> whitelist;
    private AppAdapter adapter;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_settings);
        sp = Prefs.get(this);
        whitelist = new HashSet<>(Prefs.whitelist(this));

        swSkip = findViewById(R.id.swSkip);
        swClose = findViewById(R.id.swClose);
        swFeed = findViewById(R.id.swFeed);
        swCorner = findViewById(R.id.swCorner);
        etSkip = findViewById(R.id.etSkip);
        etClose = findViewById(R.id.etClose);
        etAd = findViewById(R.id.etAd);
        lvApps = findViewById(R.id.lvApps);
        Button btnSave = findViewById(R.id.btnSave);

        swSkip.setChecked(Prefs.enableSkip(this));
        swClose.setChecked(Prefs.enableClose(this));
        swFeed.setChecked(Prefs.enableFeed(this));
        swCorner.setChecked(Prefs.enableCorner(this));
        etSkip.setText(sp.getString(Prefs.SKIP_KW, ""));
        etClose.setText(sp.getString(Prefs.CLOSE_KW, ""));
        etAd.setText(sp.getString(Prefs.ADLAB_KW, ""));

        loadApps();
        adapter = new AppAdapter();
        lvApps.setAdapter(adapter);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { save(); }
        });
    }

    private void loadApps() {
        PackageManager pm = getPackageManager();
        Intent i = new Intent(Intent.ACTION_MAIN, null);
        i.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> ris = pm.queryIntentActivities(i, 0);
        Set<String> seen = new HashSet<>();
        for (ResolveInfo ri : ris) {
            String pkg = ri.activityInfo.packageName;
            if (seen.contains(pkg)) continue;
            seen.add(pkg);
            AppEntry e = new AppEntry();
            e.pkg = pkg;
            e.label = ri.loadLabel(pm).toString();
            e.checked = whitelist.contains(pkg);
            apps.add(e);
        }
        // 已勾选的排前面,方便查看
        Collections.sort(apps, new java.util.Comparator<AppEntry>() {
            @Override
            public int compare(AppEntry a, AppEntry b) {
                if (a.checked != b.checked) return a.checked ? -1 : 1;
                return a.label.compareTo(b.label);
            }
        });
    }

    private void save() {
        SharedPreferences.Editor e = sp.edit();
        e.putBoolean(Prefs.ENABLE_SKIP, swSkip.isChecked());
        e.putBoolean(Prefs.ENABLE_CLOSE, swClose.isChecked());
        e.putBoolean(Prefs.ENABLE_FEED, swFeed.isChecked());
        e.putBoolean(Prefs.ENABLE_CORNER, swCorner.isChecked());
        e.putString(Prefs.SKIP_KW, etSkip.getText().toString().trim());
        e.putString(Prefs.CLOSE_KW, etClose.getText().toString().trim());
        e.putString(Prefs.ADLAB_KW, etAd.getText().toString().trim());
        e.putStringSet(Prefs.WHITELIST, whitelist);
        e.apply();
        Toast.makeText(this, "已保存,返回即可生效", Toast.LENGTH_SHORT).show();
        finish();
    }

    class AppAdapter extends BaseAdapter {
        public int getCount() { return apps.size(); }
        public Object getItem(int i) { return apps.get(i); }
        public long getItemId(int i) { return i; }

        public View getView(int i, View v, ViewGroup p) {
            if (v == null) {
                v = LayoutInflater.from(SettingsActivity.this)
                        .inflate(android.R.layout.simple_list_item_multiple_choice, p, false);
            }
            AppEntry e = apps.get(i);
            CheckedTextView ctv = (CheckedTextView) v;
            ctv.setText(e.label + "\n" + e.pkg);
            ctv.setChecked(e.checked);
            ctv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View x) {
                    e.checked = !e.checked;
                    if (e.checked) whitelist.add(e.pkg); else whitelist.remove(e.pkg);
                    ctv.setChecked(e.checked);
                }
            });
            return v;
        }
    }
}
