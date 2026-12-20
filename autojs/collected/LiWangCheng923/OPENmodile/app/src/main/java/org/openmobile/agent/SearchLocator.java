/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.Locale;
import java.util.regex.Pattern;

/** Local, deterministic selector scores. Geometry is supporting evidence, never a search label. */
public final class SearchLocator {
    private SearchLocator() {}
    private static final Pattern SPACE = Pattern.compile("[\\s_./:-]+");
    private static String norm(String value) {
        return value == null ? "" : SPACE.matcher(value.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
    }
    private static boolean any(String s, String... terms) {
        for (String term : terms) if (s.contains(term)) return true;
        return false;
    }
    public static boolean excluded(String label, String id, String hint) {
        String s = norm(label + " " + hint + " " + id);
        return ReplyNavigationPolicy.unsafeNav(label + " " + hint,id) ||
            any(s,"清除","清空","取消搜索","关闭搜索","搜索历史","历史记录","聊天记录","群内搜索",
                "搜索设置","搜索消息","网页搜索","网络搜索","搜索结果","搜索中","正在搜索","未找到","没有搜索",
                "clear search","search clear","search close","search cancel","cancel search","search history",
                "chat history","message search","search message","search result","search loading","search settings",
                "search filter","search suggestion","no results","web search","search web","search submit");
    }
    private static boolean named(String text) {
        if (text == null) return false;
        for (String part : text.split(" · ")) {
            String s = norm(part);
            if (s.matches("(搜索|查找|搜一搜|搜索联系人|查找联系人|搜索好友|搜索用户|搜索内容|搜索或输入网址|搜索全部|全局搜索|search|find|find contact(s)?|search contact(s)?|search friends|search all|search or enter (a )?(url|address))") ||
                s.matches("(请输入|输入)(搜索内容|联系人|好友|关键词|关键字|姓名|名称|搜索关键词)")) return true;
        }
        return false;
    }
    public static boolean searchLabel(String text) { return named(text) && !excluded(text,"",""); }
    private static boolean searchId(String id) {
        String local = id == null ? "" : id.substring(id.lastIndexOf('/')+1);
        String s = norm(local.replaceAll("([a-z])([A-Z])","$1 $2"));
        return any(s,"search","magnif","query input","query text","query edit","find contact");
    }
    public static int score(String label, String id, String hint, String cls, boolean enabled,
                            boolean editable, boolean click, boolean setText, boolean verifiedAdapter,
                            int[] bounds, int[] window, boolean editor) {
        if (!enabled || editable != editor || bounds == null || window == null ||
            bounds.length != 4 || window.length != 4 || !ComposerSendPolicy.contains(window,bounds) ||
            excluded(editor ? "" : label,id,hint)) return 0;
        int h=window[3]-window[1], w=window[2]-window[0];
        if (h<=0 || w<=0 || bounds[1]-window[1]>h*.48 || bounds[3]-bounds[1]>h*.38) return 0;
        boolean semantic = named(editor ? "" : label) || named(hint);
        boolean resource = searchId(id);
        if (!semantic && !resource && !verifiedAdapter) return 0;
        int result = (verifiedAdapter?90:0)+(semantic?70:0)+(resource?55:0);
        if (click) result+=8;
        if (editor && setText) result+=12;
        if (norm(cls).contains("edittext") && editor) result+=4;
        if (bounds[1]-window[1]<h*.35) result+=5;
        return result;
    }
    /** Close candidates are ambiguous; do not silently prefer the first node. */
    public static boolean unique(int best, int runnerUp) { return best>0 && (runnerUp<=0 || best-runnerUp>=18); }
}
