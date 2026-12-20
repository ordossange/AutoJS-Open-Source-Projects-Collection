/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.*;
import java.util.regex.*;

/** Only the user's current, explicit instruction can start local device operations. */
public final class DeviceIntent {
    private DeviceIntent() {}
    private static final Pattern PREFIX = Pattern.compile("^(?:(?:请|帮我|麻烦|能否|可以)\\s*)*(?:please\\s+)?", Pattern.CASE_INSENSITIVE);
    public static String normalize(String raw) {
        String s = raw == null ? "" : raw.trim();
        // Common spoken imperatives from the floating robot; leave questions/explanations as chat.
        s=s.replaceFirst("^(?:你(?:帮我|替我|给我|能帮我|可以帮我)\\s*|你\\s*(?=去|打开|启动|进入|切换|回复|给|向|发送|发消息|找)|(?:替我|帮忙)\\s*)","");
        s=s.replaceFirst("^(?:然后|接着)\\s*(?=去|打开|启动|进入|切换|在|用|回复|给|向|发送|发消息|找)","");
        return PREFIX.matcher(s).replaceFirst("").trim().replaceFirst("^(?:首先|先)\\s*(?=打开|启动|进入|在|用|切换|open |launch )", "");
    }
    // Ignore quoted natural-language examples and text destined for a message.
    private static String outsideQuotes(String s) {
        return s.replaceAll("“[^”]*”|「[^」]*」|\"[^\"]*\"", " ").trim();
    }
    public static boolean isCommand(String raw) {
        if (raw == null || raw.trim().length() > 4000) return false;
        if (ReplyIntent.parse(raw) != null || SpokenMessage.isFollowUp(raw)) return true;
        String normalized = normalize(raw);
        if (normalized.matches("(?s)^(?:执行手机任务|手机操作|操作手机|设备操作)[：:]\\s*.+")) return true;
        String s = outsideQuotes(normalized).toLowerCase(Locale.ROOT);
        // A colon after an explicit send verb marks the literal payload.
        s = s.replaceFirst("(?s)((?:发送(?:消息|信息)?|发(?:一条|条|个|一则)?(?:消息|信息)|send)\\s*[:：]).*$", "$1");
        // A request for explanation must never be mistaken for permission to execute.
        if (s.matches("(?s).*(?:怎么|如何|教程|示例|举例|解释|不要发送|别发送|\\bhow to\\b|\\bdo not\\b|\\bdon't\\b|\\bnever\\b).*")) return false;
        if (s.matches("(?s)^(?:不要|别|禁止).+")) return false;
        if (s.endsWith("?") || s.endsWith("？")) return false;
        return s.matches("(?s)^(?:打开|启动|进入|open\\s+|launch\\s+).+")
            || s.matches("(?s)^(?:(?:在|用).{1,40}(?:给|向)|给|向).{1,80}(?:发送|发(?:一条|条|个|一则)?(?:消息|信息)|回复|打个招呼|打招呼).*")
            || s.matches("(?s)^(?:在|用).{1,40}(?:搜索|查找|找|查阅|查看|点击|输入|浏览|滚动|下滑|上滑|播放|切换|找到|返回|阅读|选择|打开|点赞|收藏|评论|分享|关注|取消|修改|编辑|设置|切换|添加|移除|删除|整理|筛选|排序|登录|发布|查看|使用).*")
            || s.matches("(?s)^(?:点击|点按|长按|双击|下滑|上滑|左滑|右滑|向上滚动|向下滚动|返回上一页|返回上一级|切换到|切换至|转到|回到|返回到|在当前应用|在当前页面|读取当前界面|查看当前界面|截图|截屏).*$")
            || s.matches("(?s)^(?:qq|微信|wechat|抖音|浏览器|相册|音乐|淘宝|京东|支付宝|百度|哔哩哔哩|bilibili)(?:里|中|内).+")
            || s.matches("(?s)^(?:回复当前聊天|回复此聊天|reply to (?:current|this) chat)[。.!！]*$")
            || s.matches("(?s)^(?:停止(?:任务)?|暂停(?:任务)?|恢复任务|stop|pause|resume task)[。.!！]*$");
    }

    /** Split clauses on actual separators, never punctuation inside literal text. */
    public static List<String> clauses(String raw) {
        List<String> out = new ArrayList<>();
        String s = normalize(raw); StringBuilder b = new StringBuilder();
        char end = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (end != 0) {
                b.append(c); if (c == end) end = 0; continue;
            }
            if (c == '“' || c == '「' || c == '"') {
                end = c == '“' ? '”' : c == '「' ? '」' : '"'; b.append(c); continue;
            }
            String sep = null;
            for (String candidate : new String[]{"，","；",",",";", "然后","接着","之后","再打开","再启动","再进入","再切换到","再切换至","再转到","再回到","再返回","再到","再发送到","再发到","再分享到","再转发到","再用","再在","并打开","并启动","并在","并用"," then "})
                if (s.regionMatches(true, i, candidate, 0, candidate.length())) { sep = candidate; break; }
            if (sep != null) {
                if (!b.toString().trim().isEmpty()) out.add(b.toString().trim());
                b.setLength(0);
                if (sep.startsWith("再") || sep.startsWith("并")) b.append(sep.substring(1));
                i += sep.length()-1;
            } else b.append(c);
        }
        if (end != 0) return Collections.emptyList();
        if (!b.toString().trim().isEmpty()) out.add(b.toString().trim());
        return out;
    }
    public static String literal(String s) {
        s = s.trim();
        if (s.length() < 3) return null;
        char first=s.charAt(0), last=s.charAt(s.length()-1);
        if (!((first=='“'&&last=='”') || (first=='「'&&last=='」') || (first=='"'&&last=='"'))) return null;
        String value=s.substring(1,s.length()-1).trim();
        return value.isEmpty() || value.length()>500 ? null : value;
    }
}
