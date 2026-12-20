package com.adskipper;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 全局设置读写。所有开关、关键字、白名单都存到 SharedPreferences,
 * 设置界面修改后即时保存,无障碍服务读取并实时生效。
 */
public class Prefs {
    public static final String NAME = "adskipper_prefs";

    public static final String ENABLE_SKIP = "enableSkip";
    public static final String ENABLE_CLOSE = "enableClose";
    public static final String ENABLE_FEED = "enableFeedAd";
    public static final String ENABLE_CORNER = "enableCorner";
    public static final String SKIP_KW = "skipKeywords";
    public static final String CLOSE_KW = "closeKeywords";
    public static final String ADLAB_KW = "adLabelKeywords";
    public static final String WHITELIST = "whitelist";

    public static SharedPreferences get(Context c) {
        return c.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    public static boolean enableSkip(Context c) { return get(c).getBoolean(ENABLE_SKIP, true); }
    public static boolean enableClose(Context c) { return get(c).getBoolean(ENABLE_CLOSE, false); }
    public static boolean enableFeed(Context c) { return get(c).getBoolean(ENABLE_FEED, false); }
    public static boolean enableCorner(Context c) { return get(c).getBoolean(ENABLE_CORNER, false); }

    public static String[] split(String s) {
        if (s == null || s.trim().isEmpty()) return new String[0];
        return s.split("\\s*,\\s*");
    }

    public static String[] skipKeywords(Context c) {
        return split(get(c).getString(SKIP_KW, "跳过,跳过广告,skip,skip ad,skip ads"));
    }
    public static String[] closeKeywords(Context c) {
        return split(get(c).getString(CLOSE_KW, "×,X,关闭,close,不感兴趣,忽略,不再显示,我知道了"));
    }
    public static String[] adLabelKeywords(Context c) {
        return split(get(c).getString(ADLAB_KW, "广告,推广,sponsored,ad ·,广告 ·,推广 ·"));
    }

    /** 检测本 App 的无障碍服务是否已在系统设置中开启 */
    public static boolean isServiceEnabled(Context c) {
        String expected = c.getPackageName() + "/" + AdAccessibilityService.class.getName();
        String enabled = android.provider.Settings.Secure.getString(
                c.getContentResolver(),
                android.provider.Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        if (enabled == null) return false;
        for (String s : enabled.split(":")) {
            if (s.equalsIgnoreCase(expected)) return true;
        }
        return false;
    }

    public static Set<String> whitelist(Context c) {
        return new HashSet<>(get(c).getStringSet(WHITELIST, defaultWhitelist()));
    }

    public static Set<String> defaultWhitelist() {
        return new HashSet<>(Arrays.asList(
                "com.adskipper",             // 自身:绝不处理自己的界面
                "com.android.systemui",
                "com.android.settings",      // 系统设置:配置无障碍时不被本服务干扰
                "com.miui.settings",         // 小米设置
                "com.tencent.mm",            // 微信:默认保护
                "com.eg.android.AlipayGphone",
                "com.google.android.inputmethod.latin",
                "com.sec.android.inputmethod",
                "com.android.inputmethod.latin"
        ));
    }
}
