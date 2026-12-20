/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.*;
import java.util.regex.*;

/** Parse a one-recipient, user-initiated reply/send task without a model call. */
public final class ReplyIntent {
    public static final String QQ = "com.tencent.mobileqq", WECHAT = "com.tencent.mm";
    public final String contact, pkg, literal, returnTarget;
    public final boolean ambiguousApp, requiresContext;
    private ReplyIntent(String c,String p,String l,String r,boolean ambiguous,boolean context) {
        contact=c;pkg=p;literal=l;returnTarget=r;ambiguousApp=ambiguous;requiresContext=context;
    }
    private static final int F=Pattern.CASE_INSENSITIVE|Pattern.DOTALL;
    private static String match(String s,String re) {
        Matcher m=Pattern.compile(re,F).matcher(s);
        return m.find()?m.group(1).trim():null;
    }
    private static String trim(String s) {
        return s.trim().replaceFirst("^[，,：:、\\s]+","").replaceFirst("[。！!？?，,；;\\s]+$","");
    }
    public static ReplyIntent forKnownContact(String contact,String pkg,String literal) {
        if(contact==null||contact.trim().isEmpty()||(!QQ.equals(pkg)&&!WECHAT.equals(pkg)))return null;
        return new ReplyIntent(contact.trim(),pkg,literal,null,false,literal==null);
    }
    public static ReplyIntent forNamedText(String contact,String pkg,String literal) {
        if(contact==null||contact.isBlank()||contact.length()>80||SpokenMessage.reference(contact)||
            (pkg!=null&&!QQ.equals(pkg)&&!WECHAT.equals(pkg))||literal==null||literal.isBlank()||literal.length()>2000)return null;
        return new ReplyIntent(contact.trim(),pkg,literal,null,false,false);
    }
    public ReplyIntent withApp(String app) {
        if(pkg!=null||ambiguousApp||(!QQ.equals(app)&&!WECHAT.equals(app)))return this;
        return new ReplyIntent(contact,app,literal,returnTarget,false,requiresContext);
    }
    public static ReplyIntent parse(String raw) {
        if(raw==null || raw.length()>4000) return null;
        ReplyIntent told=SemanticTaskGate.localTell(raw);
        if(told!=null)return told;
        ReplyIntent navigation=NativeMessageSkill.parseNavigationMessage(raw);
        if(navigation!=null)return navigation;
        SpokenMessage spoken=SpokenMessage.parse(raw);
        if(spoken!=null&&spoken.contact!=null&&!SpokenMessage.reference(spoken.contact)){
            ReplyIntent named=forNamedText(spoken.contact,spoken.pkg,spoken.text);
            if(named!=null)return named;
        }
        String s=DeviceIntent.normalize(raw).replaceFirst("^(?:执行手机任务|手机操作|操作手机|设备操作)[：:]\\s*","");
        s=s.replaceFirst("^(?:现在|马上|直接|自动|立刻|接下来)\\s*","");
        if(s.isEmpty())return null;
        if(!s.matches("(?is)^(?:回复|给|向|打开|启动|进入|切换到|切换至|去|到|在|用|qq|微信|wechat|看看|查看|看一下|看一看|找到|找一下|找|查找|搜索|reply|send|发送|发(?:一条|条|个|一则)?(?:消息|信息)).+")) return null;
        // Explicit quoted/colon payloads are data; never parse an app name or instruction inside them.
        // Quoted text with or without colon, optionally followed by a separate return clause.
        Matcher quoted=Pattern.compile("(?:发送(?:消息|信息)?|发(?:一条|条|个|一则)?(?:消息|信息)|回复|send|reply)\\s*[:：]?\\s*[“「\"]([^”」\"]+)[”」\"]",F).matcher(s);
        String literal=null, command=s;
        // Verb-first natural-language requests: "QQ上发消息给小明：你好".
        Matcher reverse=Pattern.compile("^(?:(?:打开|启动|进入|切换到|切换至|去|到|在|用)?\\s*(qq|微信|wechat)\\s*(?:上|里(?:面)?|中|内)?[，,\\s]*)?(?:发送(?:消息|信息)|发(?:一条|条|个|一则)?(?:消息|信息))\\s*给\\s*([^，,。！？；;：:“”「」\\\"\\n]{1,80}?)(?:[:：]\\s*(.+)|[。！!]?\\s*)$",F).matcher(s);
        if(reverse.matches()){
            String body=reverse.group(3);
            if(body!=null){
                body=body.trim();
                if(body.isEmpty()||body.length()>2000)return null;
            }
            String app=reverse.group(1), name=reverse.group(2).trim();
            if(!name.matches("(?s).*(?:然后|接着|怎么|如何|不要|别发|和|以及|或).*")&&!Arrays.asList("他","她","它","对方","所有人","大家","自己").contains(name)){
                return new ReplyIntent(name,app==null?null:app.equalsIgnoreCase("qq")?QQ:WECHAT,body,null,false,body==null);
            }
            return null;
        }
        Matcher directColon=Pattern.compile("^(?:回复)\\s*([^，,。！？；;：:]{1,80})[:：]\\s*(.+)$",F).matcher(s);
        if(quoted.find()){
            literal=quoted.group(1); command=s.substring(0,quoted.start())+"回复"+s.substring(quoted.end());
        } else if(directColon.find()){
            literal=directColon.group(2); command="回复"+directColon.group(1);
        } else {
            Matcher colon=Pattern.compile("(?:发送(?:消息|信息)?|发(?:一条|条|个|一则)?(?:消息|信息)|回复|send|reply)\\s*[:：]\\s*(.+)$",F).matcher(s);
            if(colon.find()){
                literal=colon.group(1); command=s.substring(0,colon.start())+"回复";
            }
        }
        String low=command.toLowerCase(Locale.ROOT);
        if(low.matches("(?s).*(?:怎么|如何|教程|示例|举例|解释|是什么意思|不要回复|不要发送|别回复|别发送|不回复|不发送|do not|don't|how to).*")
            || low.matches("^(?:不要|别|禁止).*") || low.endsWith("?") || low.endsWith("？"))return null;
        String ret=match(command,"(?:回复完(?:[^，,。；;]{0,40})?(?:后|之后)|(?:完成|发送|回复)(?:后|之后)|(?:最后|然后|接着|再|并|，|,))\\s*(?:自动)?(?:返回|回到|回(?!复))\\s*([^，,。！？；;]+)");
        if(ret!=null){
            ret=trim(ret);
            // Strip return app from recipient/app resolution.
            int i=command.lastIndexOf(ret);
            if(i>=0) command=command.substring(0,i).replaceFirst("(?:返回|回到|回(?!复))\\s*$","");
        }
        if(literal!=null&&(literal.trim().isEmpty()||literal.length()>2000)) return null;
        String appText=command.toLowerCase(Locale.ROOT);
        if (quoted.find(0) && command.matches("(?s).*(?:然后|接着|再)\\s*(?:打开|启动|进入)\\s*.+")) return null;
        boolean qq=Pattern.compile("(?i)(?<![a-z0-9])qq(?![a-z0-9])|腾讯qq").matcher(appText).find();
        boolean wx=Pattern.compile("微信|wechat",F).matcher(appText).find();
        String pkg=qq&&!wx?QQ:wx&&!qq?WECHAT:null;
        // Keep multi-app non-reply tasks on the general executor. A browser/notes task before a reply is not a standalone reply.
        if(appText.matches("(?s)^(?:打开|启动|进入|在|用|去)\\s*(?!qq|微信|wechat)(?:[^，,；;]{1,60})(?:然后|接着|再打开|再用).*(?:qq|微信|wechat).*"))return null;
        String t=command.replaceAll("(?i)(?:qq|微信|wechat)\\s*(?:上|里(?:面)?|中|内)?\\s*(?:的)?"," ")
            .replaceAll("(?i)(?:打开|启动|进入|切换到|切换至|去|到|在|用)\\s*(?=[，,、\\s])"," ");
        String c=match(t,"(?:给|向)\\s*([^，,。！？；;：:\\n]{1,80}?)\\s*(?:回复|发送(?:消息|信息)?|发(?:一条|条|个|一则)?(?:消息|信息)|打个招呼|打招呼)");
        if(c==null)c=match(t,"(?:找到|查找|搜索)\\s*([^，,。！？；;：:\\n]{1,80}?)(?:并|然后|接着|再|后|，|,)\\s*(?:帮我)?回复");
        if(c==null)c=match(t,"^\\s*(?:找到|找一下|查找|搜索|找)\\s*([^，,。！？；;：:\\n]{1,80}?)(?:\\s*(?:并|然后|接着|再|后|，|,)?\\s*)(?:发(?:一条|条|个|一则)?(?:消息|信息)|发送(?:消息|信息)?|回复)\\s*$");
        if(c==null)c=match(t,"(?:看看|查看|看一下|看一看)\\s*([^，,。！？；;：:\\n]{1,80}?)(?:发了什么|说了什么|的消息|发来的消息|发的消息).*(?:回复|回他|回她)");
        if(c==null)c=match(t,"(?:回复完|回复)\\s*([^，,。！？；;：:\\n]{1,80}?)(?:的消息|的聊天|的留言|发来的消息|后返回|后回到|后|之后|[，,。！!；;]|$)");
        if(c==null)c=match(t,"(?:send (?:a )?message to|reply to)\\s+([^,.;!?]{1,80})");
        if(c==null||c.isEmpty())return null;
        c=trim(c).replaceFirst("^(?:的|里\\s*的)\\s*","").trim();
        if(c.isEmpty()||c.length()>80||Arrays.asList("他","她","它","他们","她们","当前聊天","此聊天","消息","微信","QQ","一下","我").contains(c))return null;
        // A return suffix without a comma may have been removed leaving "后".
        c=c.replaceFirst("(?:后|之后|最后)$","").trim();
        if(c.isEmpty())return null;
        return new ReplyIntent(c,pkg,literal,ret,qq&&wx,low.contains("回复")||low.contains("说了什么")||low.contains("发了什么")||low.contains("reply"));
    }
}
