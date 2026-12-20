package com.adskipper;

import android.accessibilityservice.AccessibilityService;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 全局去广告无障碍服务。
 * - 通用识别「跳过 / 跳过广告 / skip」等按钮(开屏、弹窗)
 * - 关闭信息流里的「广告 / 推广」卡片
 * - 激进模式:识别「关闭 / ×」(仅小按钮,防误触)
 * - 实验:智能点击右上角无文字的跳过图标
 * - 内置常见 App 的精确跳过规则,与通用词合并
 * - 前台服务保活 + 设置实时生效
 */
public class AdAccessibilityService extends AccessibilityService {

    private static final String TAG = "AdSkipper";

    // 内置“精确规则”:常见 App 的专属跳过词(会与通用词合并)
    private static final Map<String, String[]> APP_RULES = new HashMap<>();
    static {
        APP_RULES.put("com.ss.android.ugc.aweme", new String[]{"跳过"});          // 抖音
        APP_RULES.put("com.ss.android.article.news", new String[]{"跳过"});        // 今日头条
        APP_RULES.put("com.taobao.taobao", new String[]{"跳过"});                  // 淘宝
        APP_RULES.put("com.tencent.mtt", new String[]{"跳过广告", "跳过"});        // QQ 浏览器
        APP_RULES.put("com.UCMobile", new String[]{"跳过广告", "关闭"});           // UC
        APP_RULES.put("com.baidu.searchbox", new String[]{"跳过"});                // 百度
        APP_RULES.put("com.sina.weibo", new String[]{"跳过"});                     // 微博
        APP_RULES.put("com.xingin.xhs", new String[]{"跳过"});                     // 小红书
        APP_RULES.put("com.kuaishou.nebula", new String[]{"跳过"});                // 快手
        APP_RULES.put("com.jingdong.app.mall", new String[]{"跳过"});              // 京东
        APP_RULES.put("com.qiyi.video", new String[]{"跳过"});                     // 爱奇艺
        APP_RULES.put("com.netease.cloudmusic", new String[]{"跳过"});             // 网易云音乐
    }

    // 设置缓存(避免每次事件都读 SP)
    private boolean cachedSkip, cachedClose, cachedFeed, cachedCorner;
    private String[] cachedSkipKw, cachedCloseKw, cachedAdKw;
    private Set<String> cachedWl;
    private SharedPreferences.OnSharedPreferenceChangeListener prefListener;

    // 点击节流:防止死循环(部分广告卡片关闭后刷新重出,会无限点击)
    private long lastClick = 0;            // 全局最近一次点击时间
    private long lastPkgClick = 0;         // 某包最近一次点击时间
    private String lastPkg = "";

    // 导航/系统控件词表:绝不点击(避免误触返回、首页、菜单等导致 App 异常)
    private static final Set<String> NAV_WORDS = new HashSet<>();
    static {
        for (String w : new String[]{
                "返回", "返回键", "返回上一级", "返回桌面", "首页", "桌面", "主页", "主屏",
                "回到首页", "返回主页", "主屏幕", "桌面主页",
                "菜单", "设置", "更多", "个人", "发现", "消息", "我的", "分享", "收藏", "搜索",
                "back", "menu", "home", "settings", "share", "search"}) {
            NAV_WORDS.add(w);
        }
    }

    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        // 说明:无障碍服务由系统托管,无需前台通知也能常驻;
        // 在 targetSdk 34+ 上若调用 startForeground 会被强制要求声明前台服务类型,
        // 故这里不启动前台服务,避免在新版安卓/澎湃上崩溃。运行状态可在 App 主界面查看。
        reloadPrefs();
        prefListener = new SharedPreferences.OnSharedPreferenceChangeListener() {
            @Override
            public void onSharedPreferenceChanged(SharedPreferences sp, String key) {
                reloadPrefs();
            }
        };
        Prefs.get(this).registerOnSharedPreferenceChangeListener(prefListener);
        Log.d(TAG, "service connected");
    }

    private void reloadPrefs() {
        cachedSkip = Prefs.enableSkip(this);
        cachedClose = Prefs.enableClose(this);
        cachedFeed = Prefs.enableFeed(this);
        cachedCorner = Prefs.enableCorner(this);
        cachedSkipKw = Prefs.skipKeywords(this);
        cachedCloseKw = Prefs.closeKeywords(this);
        cachedAdKw = Prefs.adLabelKeywords(this);
        cachedWl = Prefs.whitelist(this);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return;
        try {
            String pkg = event.getPackageName() == null ? "" : event.getPackageName().toString();
            if (isWhitelisted(pkg)) return;

            // 节流:全局 1s 内不重复点击;同一 App 3s 内最多点一次,杜绝死循环
            long now = System.currentTimeMillis();
            if (now - lastClick < 1000) return;
            if (pkg.equals(lastPkg) && now - lastPkgClick < 3000) return;

            // 合并内置精确规则 + 通用跳过词
            List<String> skipKw = new ArrayList<>(Arrays.asList(cachedSkipKw));
            String[] appRule = APP_RULES.get(pkg);
            if (appRule != null) {
                for (String s : appRule) if (!skipKw.contains(s)) skipKw.add(s);
            }

            boolean clicked = false;
            if (cachedSkip && clickByKeywords(root, skipKw.toArray(new String[0]))) clicked = true;
            if (!clicked && cachedFeed && clickFeedClose(root)) clicked = true;
            if (!clicked && cachedClose && clickByKeywords(root, cachedCloseKw)) clicked = true;
            if (!clicked && cachedCorner && clickCornerSkip(root)) clicked = true;

            if (clicked) {
                lastClick = now;
                lastPkg = pkg;
                lastPkgClick = now;
            }
        } finally {
            safeRecycle(root);
        }
    }

    @Override
    public void onInterrupt() {
        Log.d(TAG, "service interrupted");
    }

    @Override
    public void onDestroy() {
        if (prefListener != null) {
            Prefs.get(this).unregisterOnSharedPreferenceChangeListener(prefListener);
        }
        super.onDestroy();
    }

    /* ---------------- 识别与点击 ---------------- */

    private boolean isWhitelisted(String pkg) {
        if (pkg == null || pkg.isEmpty()) return false;
        for (String w : cachedWl) {
            if (pkg.equals(w) || pkg.startsWith(w + ".")) return true;
        }
        return false;
    }

    // 同时匹配文字(getText)与描述(contentDescription),二者任一命中即可
    private AccessibilityNodeInfo findNode(AccessibilityNodeInfo node, String keyword) {
        if (node == null) return null;
        if (matches(node.getText(), keyword) || matches(node.getContentDescription(), keyword)) {
            return node;
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo r = findNode(node.getChild(i), keyword);
            if (r != null) return r;
        }
        return null;
    }

    // 匹配:要求文字「等于」或「以关键字开头」,避免 "不可跳过" "该广告不可跳过" 之类被误判为跳过按钮
    private boolean matches(CharSequence s, String kw) {
        if (s == null) return false;
        String t = s.toString().trim().toLowerCase();
        kw = kw.toLowerCase();
        if (t.isEmpty() || kw.isEmpty()) return false;
        return t.equals(kw) || t.startsWith(kw);
    }

    private boolean clickByKeywords(AccessibilityNodeInfo root, String[] kws) {
        for (String kw : kws) {
            AccessibilityNodeInfo n = findNode(root, kw);
            if (n != null && safeClick(n)) {
                Log.d(TAG, "clicked: " + kw);
                return true;
            }
        }
        return false;
    }

    private boolean clickFeedClose(AccessibilityNodeInfo root) {
        for (String label : cachedAdKw) {
            AccessibilityNodeInfo lab = findNode(root, label);
            if (lab == null) continue;
            AccessibilityNodeInfo container = lab;
            for (int i = 0; i < 4; i++) {
                AccessibilityNodeInfo p = container.getParent();
                if (p == null) break;
                container = p;
            }
            AccessibilityNodeInfo close = findCloseIn(container);
            if (close != null && safeClick(close)) {
                Log.d(TAG, "closed feed ad");
                return true;
            }
        }
        return false;
    }

    private AccessibilityNodeInfo findCloseIn(AccessibilityNodeInfo node) {
        if (node == null) return null;
        if (node.isClickable()) {
            if (matchesClose(node.getText()) || matchesClose(node.getContentDescription())) {
                return node;
            }
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo c = findCloseIn(node.getChild(i));
            if (c != null) return c;
        }
        return null;
    }

    private boolean matchesClose(CharSequence s) {
        if (s == null) return false;
        String t = s.toString().toLowerCase();
        for (String k : cachedCloseKw) {
            if (t.contains(k.toLowerCase())) return true;
        }
        return false;
    }

    // 实验功能:点击右上角的小图标跳过按钮(无文字时用)
    private boolean clickCornerSkip(AccessibilityNodeInfo root) {
        Rect screen = getScreenRect();
        List<AccessibilityNodeInfo> cands = new ArrayList<>();
        collectClickable(root, cands);
        AccessibilityNodeInfo best = null;
        long bestArea = Long.MAX_VALUE;
        for (AccessibilityNodeInfo n : cands) {
            Rect r = new Rect();
            n.getBoundsInScreen(r);
            if (r.left > screen.width() * 0.55 && r.top < screen.height() * 0.35) {
                long a = (long) r.width() * r.height();
                if (a < bestArea) { bestArea = a; best = n; }
            }
        }
        if (best != null && bestArea < (long) screen.width() * screen.height() * 0.05) {
            return safeClick(best);
        }
        return false;
    }

    private void collectClickable(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> out) {
        if (node == null) return;
        if (node.isClickable()) out.add(node);
        for (int i = 0; i < node.getChildCount(); i++) {
            collectClickable(node.getChild(i), out);
        }
    }

    // 安全的点击:取最近的可点击祖先,并做多重保护,避免误触导航/返回/大容器
    private boolean safeClick(AccessibilityNodeInfo node) {
        if (node == null) return false;
        // 优先取最近的(最小)可点击祖先
        AccessibilityNodeInfo target = node;
        for (int g = 0; g < 6 && target != null; g++) {
            if (target.isClickable()) break;
            target = target.getParent();
        }
        if (target == null) target = node;

        Rect screen = getScreenRect();
        Rect r = new Rect();
        target.getBoundsInScreen(r);
        long screenArea = (long) screen.width() * screen.height();
        if (screenArea <= 0) return false;

        // 1) 绝不点导航/系统控件(返回、首页、菜单等)
        if (containsNav(target.getText()) || containsNav(target.getContentDescription())) return false;
        // 2) 只点小按钮:可点击目标面积不超过屏幕 10%(排除大容器/半屏弹窗/标签栏)
        if ((long) r.width() * r.height() > screenArea * 0.10) return false;
        // 3) 排除顶部状态栏(6%)与底部手势导航区(6%)
        if (r.bottom < screen.height() * 0.06 || r.top > screen.height() * 0.94) return false;
        // 4) 不点广告本体(>50% 屏幕)
        if ((long) r.width() * r.height() > screenArea * 0.50) return false;

        return target.performAction(AccessibilityNodeInfo.ACTION_CLICK);
    }

    private boolean containsNav(CharSequence s) {
        if (s == null) return false;
        String t = s.toString().toLowerCase();
        for (String w : NAV_WORDS) {
            if (t.contains(w.toLowerCase())) return true;
        }
        return false;
    }

    private Rect getScreenRect() {
        android.util.DisplayMetrics dm = getResources().getDisplayMetrics();
        return new Rect(0, 0, dm.widthPixels, dm.heightPixels);
    }

    private void safeRecycle(AccessibilityNodeInfo node) {
        if (node != null) node.recycle();
    }

    /* ---------------- 前台保活说明 ----------------
       本服务为 AccessibilityService,由系统直接托管与保活,无需前台通知。
       在 Android 14+(targetSdk 34+) 下,前台服务会被强制要求声明 foregroundServiceType,
       因此不调用 startForeground,从根本上规避在该类系统上崩溃的风险。 */

}
