/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.text.Normalizer;
import java.util.Locale;

/** Structural checks for goal-driven actions; no ordinary navigation or input keyword allowlist. */
public final class DynamicUiPolicy {
    private DynamicUiPolicy() {}
    public static final int MAX_STEPS = Integer.MAX_VALUE;
    public static final long MAX_TASK_MS = Long.MAX_VALUE;
    public static int stepLimit(boolean highAutonomy) { return highAutonomy ? MAX_STEPS : 120; }
    public static long timeLimit(boolean highAutonomy) { return highAutonomy ? MAX_TASK_MS : 1200000L; }
    private static String norm(String s) {
        return Normalizer.normalize(s == null ? "" : s, Normalizer.Form.NFKC).toLowerCase(Locale.ROOT).trim();
    }
    private static boolean contains(String text, String... words) {
        for (String word : words) if (text.contains(word)) return true;
        return false;
    }
    public static boolean goalAllowed(String goal) {
        String s = norm(goal);
        return !s.isEmpty() && s.length() <= 4000;
    }
    public static boolean actionAllowed(String action, int index, int count) {
        if (action == null || count < 0 || count > 180) return false;
        if (action.equals("done") || action.equals("stop") || action.equals("back") || action.equals("open")
            || action.equals("tap") || action.equals("swipe") || action.equals("remember")) return index == -1;
        if (index < 0 || index >= count) return false;
        return action.equals("click") || action.equals("input") || action.equals("scroll_down") || action.equals("scroll_up") || action.equals("long_click");
    }
    public static boolean appAllowed(String pkg, java.util.Set<String> authorized) {
        return pkg != null && authorized != null && authorized.contains(pkg) &&
                pkg.matches("[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+");
    }
    public static boolean searching(String goal) {
        return contains(norm(goal), "搜索","查找","查询","找一下","找出","查阅","search","look for","find");
    }
    public static boolean inputAllowed(String originalGoal, String value) {
        return inputAllowed(originalGoal, value, false);
    }
    public static boolean inputAllowed(String originalGoal, String value, boolean searchField) {
        return goalAllowed(originalGoal) && value != null && !value.trim().isEmpty() && value.length() <= 2000
            && value.indexOf(0) < 0;
    }
    public static String navigationHint(String label, String id) {
        String l = label == null ? "" : label.trim();
        if (!l.isEmpty()) return l;
        String resource = norm(id);
        return resource.substring(resource.lastIndexOf('/') + 1);
    }
    // Keep account credentials, funds and system permission controls out of generic UI actions.
    // This is a best-effort action guard, not a blacklist over the user's task or the entire screen.
    public static boolean protectedControl(String label, String id) {
        String l = norm(label), r = norm(id);
        return contains(l,"支付密码","登录密码","输入密码","输入验证码","短信验证码","付款","立即支付","确认支付","确认转账",
            "确认购买","立即购买","确认订单","获取验证码","允许权限","grant permission","enter password","verification code","confirm payment",
            "pay now","confirm transfer","buy now","place order") ||
            contains(r,"password","passcode","otp_input","permission_grant","payment_confirm","confirm_payment","order_submit","transfer_confirm");
    }
    public static boolean clickAllowed(String label, String id) {
        return !protectedControl(label,id);
    }
    public static boolean clickAllowed(String label, String id, String goal, String currentUi) {
        if (!goalAllowed(goal) || protectedControl(label,id)) return false;
        String l = norm(label);
        // A chat send, delete or publish control can be used only if the user actually requested that effect.
        String control = l + " " + norm(id), g = norm(goal);
        if (contains(control,"发送","send_message","btn_send","sendbutton","send message","/send") || l.equals("send"))
            return !contains(g,"不要发送","别发送","不发送","do not send","don't send") && contains(g,"发送","发消息","发个消息","发条消息","发一条消息","回复","打招呼","打个招呼","send","message","reply");
        if (contains(control,"删除","清空","delete","clear_all"))
            return contains(g,"删除","清空","移除","delete","clear","remove");
        if (contains(control,"发布","发表","publish","post_button"))
            return contains(g,"发布","发表","发帖","publish","post");
        if (l.equals("确定") || l.equals("确认") || l.equals("ok") || l.equals("confirm")) {
            String context = norm(currentUi);
            if (contains(context,"确认支付","确认转账","确认购买","确认订单","输入密码","grant permission","confirm payment","confirm transfer","place order")) return false;
            if (contains(context,"确认删除","确定删除","清空记录","delete permanently") && !contains(g,"删除","清空","移除","delete","clear","remove")) return false;
        }
        return true;
    }
    public static boolean validPoint(int x, int y) { return x >= 0 && x <= 1000 && y >= 0 && y <= 1000; }
    public static boolean validSwipe(int x, int y, int x2, int y2) {
        return validPoint(x,y) && validPoint(x2,y2) && (Math.abs(x-x2)+Math.abs(y-y2)>=40);
    }
    public static float mapPoint(int normalized, int start, int end) {
        if (normalized < 0 || normalized > 1000 || end <= start) throw new IllegalArgumentException("Invalid point");
        return start + (end-start-1) * (normalized / 1000f);
    }
}
