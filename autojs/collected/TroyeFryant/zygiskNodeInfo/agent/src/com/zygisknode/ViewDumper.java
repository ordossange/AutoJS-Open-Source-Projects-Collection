package com.zygisknode;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * 在宿主进程内直接遍历 View 树，收集节点信息并序列化为 JSON。不经过无障碍框架。
 * 必须在主线程调用。
 *
 * 只输出「当前有窗口焦点」的那个根视图（用户正在交互的页面/弹窗），
 * 过滤掉被覆盖但尚未销毁的旧 Activity 窗口——它们仍在 WindowManagerGlobal.mViews 里。
 *
 * 注意：WebView 内部 DOM 不可见（只看到 WebView 控件本身）。本工具只覆盖原生 View。
 */
final class ViewDumper {

    private static final String TAG = "ZygiskNodeInfo";

    static String dumpFocusedWindowJson(String pkg) {
        StringBuilder sb = new StringBuilder(4096);
        sb.append('{');
        sb.append("\"ts\":").append(System.currentTimeMillis()).append(',');
        sb.append("\"pkg\":\"").append(esc(pkg)).append("\",");
        sb.append("\"activity\":\"").append(esc(currentActivity())).append("\",");
        sb.append("\"nodes\":[");

        List<View> roots = getRootViews();
        List<View> use = new ArrayList<>();
        for (View r : roots) {
            if (r != null && r.hasWindowFocus()) use.add(r);
        }
        if (use.isEmpty()) {
            // 兜底：无焦点窗口时取最后加入的(最顶层)那个根视图
            for (int i = roots.size() - 1; i >= 0; i--) {
                if (roots.get(i) != null) { use.add(roots.get(i)); break; }
            }
        }

        boolean[] first = {true};
        int[] loc = new int[2];
        for (View root : use) traverse(root, sb, first, loc);
        sb.append("]}");
        return sb.toString();
    }

    /** 反射拿 WindowManagerGlobal.mViews（本进程所有窗口根 View，含 Dialog/Popup）。 */
    @SuppressWarnings("unchecked")
    private static List<View> getRootViews() {
        try {
            Class<?> wmg = Class.forName("android.view.WindowManagerGlobal");
            Method getInstance = wmg.getMethod("getInstance");
            Object inst = getInstance.invoke(null);
            Field fViews = wmg.getDeclaredField("mViews");
            fViews.setAccessible(true);
            Object v = fViews.get(inst);
            if (v instanceof List) return new ArrayList<>((List<View>) v);
            if (v instanceof View[]) {
                List<View> list = new ArrayList<>();
                for (View vv : (View[]) v) list.add(vv);
                return list;
            }
        } catch (Throwable t) {
            Log.e(TAG, "getRootViews failed", t);
        }
        return new ArrayList<>();
    }

    private static void traverse(View v, StringBuilder sb, boolean[] first, int[] loc) {
        if (v == null) return;
        CharSequence text = (v instanceof TextView) ? ((TextView) v).getText() : null;
        boolean hasText = text != null && text.length() > 0;
        if (hasText || v.isClickable()) {
            v.getLocationOnScreen(loc);
            int l = loc[0], tp = loc[1];
            int r = l + v.getWidth(), b = tp + v.getHeight();
            if (!first[0]) sb.append(',');
            first[0] = false;
            sb.append('{');
            sb.append("\"t\":\"").append(esc(hasText ? text.toString() : "")).append("\",");
            sb.append("\"id\":\"").append(esc(idName(v))).append("\",");
            sb.append("\"cls\":\"").append(esc(v.getClass().getName())).append("\",");
            sb.append("\"l\":").append(l).append(',');
            sb.append("\"tp\":").append(tp).append(',');
            sb.append("\"r\":").append(r).append(',');
            sb.append("\"b\":").append(b).append(',');
            sb.append("\"clk\":").append(v.isClickable()).append(',');
            sb.append("\"en\":").append(v.isEnabled()).append(',');
            sb.append("\"vis\":").append(v.getVisibility() == View.VISIBLE);
            sb.append('}');
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            int n = g.getChildCount();
            for (int i = 0; i < n; i++) traverse(g.getChildAt(i), sb, first, loc);
        }
    }

    private static String idName(View v) {
        try {
            int id = v.getId();
            if (id == View.NO_ID) return "";
            return v.getResources().getResourceName(id);
        } catch (Throwable t) {
            return "";
        }
    }

    /** 当前栈顶(未 paused)Activity 类名，纯反射，尽力而为。 */
    private static String currentActivity() {
        try {
            Class<?> at = Class.forName("android.app.ActivityThread");
            Object inst = at.getMethod("currentActivityThread").invoke(null);
            if (inst == null) return "";
            Field fAct = at.getDeclaredField("mActivities");
            fAct.setAccessible(true);
            Object map = fAct.get(inst);
            if (!(map instanceof java.util.Map)) return "";
            for (Object rec : ((java.util.Map<?, ?>) map).values()) {
                Class<?> rc = rec.getClass();
                Field fPaused = rc.getDeclaredField("paused");
                fPaused.setAccessible(true);
                if (!fPaused.getBoolean(rec)) {
                    Field fIntent = rc.getDeclaredField("intent");
                    fIntent.setAccessible(true);
                    Object intent = fIntent.get(rec);
                    if (intent != null) {
                        Object cn = intent.getClass().getMethod("getComponent").invoke(intent);
                        if (cn != null) {
                            Object cls = cn.getClass().getMethod("getClassName").invoke(cn);
                            if (cls != null) return cls.toString();
                        }
                    }
                }
            }
        } catch (Throwable ignored) {}
        return "";
    }

    private static String esc(String s) {
        if (s == null) return "";
        StringBuilder o = new StringBuilder(s.length() + 8);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': o.append("\\\""); break;
                case '\\': o.append("\\\\"); break;
                case '\n': o.append("\\n"); break;
                case '\r': o.append("\\r"); break;
                case '\t': o.append("\\t"); break;
                default:
                    if (c < 0x20) o.append(String.format("\\u%04x", (int) c));
                    else o.append(c);
            }
        }
        return o.toString();
    }

    private ViewDumper() {}
}
