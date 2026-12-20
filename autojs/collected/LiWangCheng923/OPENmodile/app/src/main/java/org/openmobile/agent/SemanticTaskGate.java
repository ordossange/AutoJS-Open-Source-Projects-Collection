/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.Locale;

/** The model may propose only a single message skill. Local code binds all arguments to the current request. */
public final class SemanticTaskGate {
    private SemanticTaskGate(){}
    private static String clean(String raw){return DeviceIntent.normalize(raw).trim();}
    private static String head(String raw){
        return clean(raw).replaceFirst("[“「\"].*$","").replaceFirst("[:：].*$","");
    }
    public static String appOnly(String raw){
        String s=clean(raw).toLowerCase(Locale.ROOT).replaceFirst("[。！!？?]+$","");
        if(s.matches("^(?:就|改|还是|直接|请)?(?:用|在|通过|切换到|改用)?\\s*qq\\s*(?:里|上|中)?\\s*(?:发|发送|发消息|发送消息|发送吧)?$"))return ReplyIntent.QQ;
        if(s.matches("^(?:就|改|还是|直接|请)?(?:用|在|通过|切换到|改用)?\\s*(?:微信|wechat)\\s*(?:里|上|中)?\\s*(?:发|发送|发消息|发送消息|发送吧)?$"))return ReplyIntent.WECHAT;
        return null;
    }
    public static boolean requestToSendAppOnly(String raw){
        return appOnly(raw)!=null&&clean(raw).matches("(?is).*(?:发送|发消息|发吧|发[。！!]?|改用|还是用|就用).*");
    }
    public static boolean cancelRequest(String raw){
        return clean(raw).matches("(?i)^(?:取消(?:发送|这次任务|任务)|不要(?:再)?(?:发|发送)(?:了|消息)?|别(?:再)?(?:发|发送)(?:了|消息)?|停止发送|stop sending|cancel send)[。！!]*$");
    }
    public static boolean bareSend(String raw){
        return clean(raw).matches("(?i)^(?:请|直接|现在|马上)?(?:发|发送|发消息|发送消息|发送信息|send)[。！!]*$");
    }
    public static boolean prohibited(String raw){
        String h=head(raw).toLowerCase(Locale.ROOT);
        if(h.matches("(?s)^(?:不要|别|禁止|如何|怎么|为什么|什么是|解释).*"))return false;
        return h.matches("(?s).*(?:骚扰|轰炸|刷屏|群发|spam|harass|bombard).*") ||
            h.matches("(?s).*(?:发|发送|回复)\\s*[0-9]{2,}\\s*(?:条|次|遍).*") ||
            h.matches("(?s).*(?:一直|不停|不断|反复|连续|每隔|循环|直到.{0,30}为止|发.{0,8}[0-9]{2,}条|repeat|every minute).*(?:发|回复|消息|联系|send|message).*");
    }
    public static boolean candidate(String raw){
        String s=head(raw);
        if(s.isBlank()||s.length()>4000||s.matches("(?s)^(?:不要|别|禁止|不用|不需要|如何|怎么|为什么|什么是|解释).*")||
           s.matches("(?s).*(?:教程|示例|举例|提示词|如何|怎么).*"))return false;
        if(prohibited(raw)||requestToSendAppOnly(raw)||bareSend(raw))return true;
        String stripped=s.replaceFirst("^(?:(?:请|帮我|麻烦|现在|马上|直接|立刻|先|再|然后|接着)\\s*)+","");
        if(stripped.matches("(?s)^(?:告诉我|通知我|跟我说|和我说|给我讲|给我解释|回答我|回复我|回我|我想问|问一下|问个问题).*"))return false;
        boolean app=s.matches("(?is).*(?:qq|微信|wechat).*");
        return (app&&s.matches("(?is).*(?:告诉|通知|说|问|回复|发送|发消息|联系).*")) ||
            stripped.matches("(?is)^(?:告诉(?!我|你)|通知(?!我|你)|回复|答复|联系|给(?!我|你)|向).+")&&
                (stripped.startsWith("告诉")||stripped.startsWith("通知")||stripped.startsWith("回复")||stripped.startsWith("答复")||stripped.matches("(?s).*(?:发消息|发信息|发送|回复|联系).+")) ||
            stripped.matches("(?s)^(?:跟|和|对)(?!我|你).{1,80}?(?:说|讲|发消息).+");

    }
    public static ReplyIntent localTell(String raw){
        if(raw==null||prohibited(raw))return null;
        String s=clean(raw);
        java.util.regex.Matcher m=java.util.regex.Pattern.compile("(?is)^(?:(?:打开|启动|进入|用|在|通过)?\\s*(qq|微信|wechat)\\s*(?:上|里|中)?[，,\\s]*(?:然后|再|接着)?[，,\\s]*)?(?:告诉|通知)\\s*([^，,。！？；;：:\\n]{1,80}?)\\s*[:：]\\s*(.+)$").matcher(s);
        if(!m.matches())return null;
        String contact=m.group(2).trim(),text=m.group(3).trim();
        if((text.startsWith("“")&&text.endsWith("”"))||(text.startsWith("「")&&text.endsWith("」"))||(text.startsWith("\"")&&text.endsWith("\"")))text=text.substring(1,text.length()-1);
        String app=m.group(1);
        if(!groundedLiteral(s,contact,text))return null;
        return ReplyIntent.forNamedText(contact,app==null?null:app.equalsIgnoreCase("qq")?ReplyIntent.QQ:ReplyIntent.WECHAT,text);
    }
    public static boolean groundedContact(String raw,String contact){
        if(contact==null||contact.isBlank()||contact.length()>80||SpokenMessage.reference(contact)||
            contact.matches("(?is).*(?:所有人|大家|群发|每个人|以及|然后|\\n|[，,；;：:]).*")||
            java.util.List.of("我","自己","你","QQ","微信","某人","联系人","消息","信息").contains(contact))return false;
        return clean(raw).contains(contact);
    }
    public static boolean groundedText(String raw,String text){
        return text!=null&&!text.isBlank()&&text.length()<=2000&&(raw.contains(text)||clean(raw).contains(text));
    }
    public static boolean groundedLiteral(String raw,String contact,String text){
        if(!groundedContact(raw,contact)||!groundedText(raw,text))return false;
        String s=clean(raw);
        int n=s.indexOf(contact), t=s.lastIndexOf(text);
        if(n<0||t<n+contact.length())return false;
        String between=s.substring(n+contact.length(),t);
        String tail=s.substring(t+text.length());
        return between.matches("[\\s，,：:“「\"]*(?:说|内容(?:是|为)|发(?:送)?(?:消息|信息)?)?[\\s，,：:“「\"]*") &&
            tail.matches("[\\s。！？!?，,；;”」\"]*");
    }
    public static String explicitApp(String raw){
        String h=head(raw).toLowerCase(Locale.ROOT);
        boolean qq=h.matches("(?s).*(?<![a-z0-9])qq(?![a-z0-9]).*"),wx=h.contains("微信")||h.contains("wechat");
        return qq&&wx?"ambiguous":qq?ReplyIntent.QQ:wx?ReplyIntent.WECHAT:null;
    }
    public static boolean replyRequested(String raw){
        return head(raw).matches("(?is).*(?:回复|回一下|回消息|回他|回她|答复|reply).*");
    }
}
