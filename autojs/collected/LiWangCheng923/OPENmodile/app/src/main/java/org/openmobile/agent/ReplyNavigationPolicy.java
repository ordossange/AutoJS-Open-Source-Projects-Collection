/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.Locale;

public final class ReplyNavigationPolicy {
    private ReplyNavigationPolicy(){}
    private static String n(String s){return s==null?"":s.trim().toLowerCase(Locale.ROOT);}
    private static boolean has(String s,String... terms){for(String t:terms)if(s.contains(t))return true;return false;}
    public static boolean searchHint(String label,String id){
        return has(n(label),"搜索","查找","search","find contact","搜一搜")||has(n(id),"search","magnif","query_input");
    }
    public static boolean contactSection(String label){
        String s=n(label).replaceFirst("[（(]?[0-9]+[）)]?$","").trim();
        return s.equals("联系人")||s.equals("好友")||s.equals("通讯录")||s.equals("contacts")||s.equals("friends")||s.equals("相关联系人")||s.equals("本地联系人")||s.equals("微信联系人")||s.equals("QQ好友")||s.equals("qq好友")||s.equals("更多联系人");
    }
    public static boolean otherSection(String label){
        String s=n(label);return s.equals("群聊")||s.equals("聊天记录")||s.equals("消息")||s.equals("公众号")||s.equals("小程序")||s.equals("网络搜索")||s.equals("groups")||s.equals("messages")||s.equals("chat history")||s.equals("web search")||s.equals("更多");
    }
    public static boolean contactId(String id){return has(n(id),"contact","friend","nickname","remark","user_name")&&!has(n(id),"chat_history","message_content","group_name","web");}
    public static boolean emptyResult(String label){return has(n(label),"无搜索结果","没有搜索结果","未找到联系人","未找到相关结果","没有找到相关结果","暂无搜索结果","没有找到联系人","没有找到搜索结果","no results","no contacts found","nothing found");}
    public static boolean moreContacts(String label){String s=n(label);return s.equals("更多联系人")||s.equals("更多好友")||s.equals("more contacts")||s.equals("more friends");}
    public static boolean otherPage(String label){String s=n(label);return s.equals("设置")||s.equals("账号设置")||s.equals("个人资料")||s.equals("聊天设置")||s.equals("settings")||s.equals("profile");}
    public static boolean loading(String label){return has(n(label),"正在搜索","搜索中","加载中","searching","loading");}
    public static boolean safeDismiss(String label){String s=n(label);return s.equals("取消")||s.equals("关闭")||s.equals("稍后")||s.equals("我知道了")||s.equals("以后再说")||s.equals("cancel")||s.equals("close")||s.equals("not now");}
    public static boolean homeTab(String label){String s=n(label);return s.equals("消息")||s.equals("微信")||s.equals("联系人")||s.equals("通讯录")||s.equals("chats")||s.equals("contacts");}
    public static boolean unsafeNav(String label,String id){
        String s=n(label)+" "+n(id);
        return has(s,"发送","付款","支付","转账","删除","清空","退出登录","注销","同意","允许","验证码","密码","send","payment","transfer","delete","password","permission","logout","buy now");
    }
}
