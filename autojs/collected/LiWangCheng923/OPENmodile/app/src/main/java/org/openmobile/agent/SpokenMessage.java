/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.*;
import java.util.regex.*;

/** Local parsing of explicit conversational message commands, including omitted recipient follow-ups. */
public final class SpokenMessage {
    private static final int F=Pattern.CASE_INSENSITIVE|Pattern.DOTALL;
    public final String contact,pkg,text;
    private SpokenMessage(String contact,String pkg,String text){this.contact=contact;this.pkg=pkg;this.text=text;}
    private static final String APP="(?:打开|启动|进入|切换到|切换至|去|到|在|用)?\\s*(qq|微信|wechat)\\s*(?:上|里(?:面)?|中|内)?[，,\\s]*(?:(?:然后|接着|再)\\s*)?";
    private static final String VERB="(?:发送(?:消息|信息)?|发(?:一条|条|一个|个|一则)?(?:消息|信息)?|回复)";
    private static final Pattern NAMED=Pattern.compile("^(?:"+APP+")?(?:给|向)\\s*(?:(qq|微信|wechat)\\s*(?:上|里(?:面)?|中|内)?(?:的)?\\s*)?([^，,。！？；;：:\\n]{1,80}?)\\s*("+VERB+")\\s*(.*)$",F);
    private static final Pattern FOLLOW=Pattern.compile("^(?:"+APP+")?(?:再\\s*)?(发送(?:消息|信息)?|发(?:一条|条|一个|个|一则)?(?:消息|信息)?)\\s*(.+)$",F);
    private static String pkg(String a){return a==null?null:a.equalsIgnoreCase("qq")?ReplyIntent.QQ:ReplyIntent.WECHAT;}
    public static boolean reference(String name){
        return name!=null&&Arrays.asList("他","她","它","对方","当前联系人","当前聊天","此聊天","这个人","这个联系人","刚才那个人","刚才那个联系人","之前那个人","之前那个联系人","刚才的联系人","之前的联系人").contains(name);
    }
    private static boolean singleName(String name){
        return name!=null&&!name.isEmpty()&&name.length()<=80&&
            !name.matches("(?s).*(?:怎么|如何|为什么|教程|举例|示例|解释|不要|别发|不发送|提示词|然后|接着|以及|所有人|大家|每个人|群发).*")&&
            !Arrays.asList("我","自己","你","您","他们","她们","某人","某个联系人","消息","信息","QQ","微信","所有人","大家","一下").contains(name);
    }
    private static String body(String raw,boolean named,String verb){
        String text=raw.trim(); if(text.isEmpty()||text.length()>2000)return null;
        boolean explicit=text.startsWith("：")||text.startsWith(":");
        if(explicit)text=text.substring(1).trim();
        boolean quoted=(text.startsWith("“")&&text.endsWith("”"))||(text.startsWith("「")&&text.endsWith("」"))||(text.startsWith("\"")&&text.endsWith("\""));
        if(quoted)text=text.substring(1,text.length()-1);
        if(text.isBlank()||text.length()>2000)return null;
        if(explicit||quoted)return text;
        // Bare content is intentionally limited to clearly textual single-message instructions.
        // No guessing where compound operations, media, or a request for help end.
        if(text.matches("(?s).*(?:怎么|如何|教程|示例|举例|解释一下|提示词|然后|接着|再打开|之后返回|最后返回|不要发|别发|不发送|能不能|可以吗|行不行|吗[？?]?|[？?]$).*"))return null;
        if(text.matches("(?s)^(?:一张|一份|一个文件|个文件|一段视频|一段语音|图片|照片|视频|语音|文件|链接|表情|红包|定位|地址|消息|信息|短信|邮件|消息给|给|叫他|叫她|让他|让她|告诉他|告诉她|问他|问她|帮我|一下|条消息|个消息|一个消息|一条消息|一条信息|一个信息|过来|给我|出去|成功|失败|了吗|出去).*$"))return null;
        if(text.matches("(?s)^(?:消息|信息|一条消息|一个消息|条消息|个消息|票|工资|奖金|证书|证件|奖品|药|材料|资料)$"))return null;
        // An unquoted "reply" with an arbitrary suffix often describes how to write a reply.
        if(verb.equals("回复"))return null;
        // "发消息说你好", "发一个你好": the colloquial introducer is not message content.
        if((verb.endsWith("消息")||verb.endsWith("信息"))&&text.startsWith("说"))text=text.substring(1).trim();
        return text.isBlank()?null:text;
    }
    public static SpokenMessage parse(String raw){
        if(raw==null||raw.length()>4000)return null;
        String s=DeviceIntent.normalize(raw).replaceFirst("^(?:执行手机任务|手机操作|操作手机|设备操作)[：:]\\s*","")
            .replaceFirst("^(?:现在|马上|直接|自动|立刻|接下来)\\s*","");
        if(SemanticTaskGate.requestToSendAppOnly(s))return null;
        if(s.isBlank()||s.matches("(?s)^(?:不要|别|禁止|不用|不需要).*"))return null;
        Matcher n=NAMED.matcher(s);
        if(n.matches()){
            String name=n.group(3).trim(),verb=n.group(4),rawBody=n.group(5);
            if(!singleName(name))return null;
            String a=pkg(n.group(1)),b=pkg(n.group(2));
            if(a!=null&&b!=null&&!a.equals(b))return null;
            String text=body(rawBody,true,verb);
            if(text==null)return null;
            // A second bare send delimiter can indicate a name containing 发: require a colon/quote or explicit longer verb.
            if(verb.equals("发")&&rawBody.trim().contains("发")&&!rawBody.trim().matches("(?s)^[:：“「\"].*"))return null;
            return new SpokenMessage(name,a!=null?a:b,text);
        }
        if(s.matches("(?is)^(?:再\\s*)?(?:发送|发送消息|发送信息|发|发消息|发信息|发一条消息)[。！!]*$"))return null;
        Matcher f=FOLLOW.matcher(s);
        if(!f.matches())return null;
        String text=body(f.group(3),false,f.group(2));
        if(text==null)return null;
        return new SpokenMessage(null,pkg(f.group(1)),text);
    }
    public static boolean isFollowUp(String raw){
        SpokenMessage m=parse(raw);return m!=null&&(m.contact==null||reference(m.contact));
    }
    public static boolean recentNamed(String status,boolean dispatched,boolean verified,long ageMs,String name,String pkg,String oldLiteral,String newLiteral) {
        if(ageMs<0||ageMs>900000L||name==null||name.isBlank()||!singleName(name)||reference(name)||
            (pkg!=null&&!pkg.isBlank()&&!ReplyIntent.QQ.equals(pkg)&&!ReplyIntent.WECHAT.equals(pkg)))return false;
        if("stopped".equals(status)||"unknown".equals(status)||dispatched&&!verified)return false;
        // A new, explicit message is a new task, NOT a replay of a sent message.
        if(verified&&Objects.equals(oldLiteral,newLiteral))return false;
        return Arrays.asList("running","paused","failed","interrupted","completed","partial","ended").contains(status);
    }
}
