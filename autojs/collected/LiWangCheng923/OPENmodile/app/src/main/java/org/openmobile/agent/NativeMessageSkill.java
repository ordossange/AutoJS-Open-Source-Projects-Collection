/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.*;
import java.util.regex.*;

/** Immutable, parameterized native skills. No imported scripts, arbitrary shell, or model actions. */
public final class NativeMessageSkill {
    private NativeMessageSkill() {}
    public enum Body { LITERAL, GREETING, GENERATE, DRAFT }
    public enum Step { ROUTE, OPEN, FIND_CONTACT, CHECK_CHAT, PREPARE_TEXT, FILL, LOCATE_SEND, DISPATCH_ONCE, VERIFY, RETURN }
    public static final List<Step> WORKFLOW = List.of(Step.ROUTE,Step.OPEN,Step.FIND_CONTACT,Step.CHECK_CHAT,Step.PREPARE_TEXT,
        Step.FILL,Step.LOCATE_SEND,Step.DISPATCH_ONCE,Step.VERIFY,Step.RETURN);
    public static final class Plan {
        public final ReplyIntent intent;
        public final Body body;
        public final String localText;
        private Plan(ReplyIntent intent,Body body,String localText){
            this.intent=Objects.requireNonNull(intent);this.body=body;this.localText=localText;
        }
        public String id(String pkg) {
            String app=ReplyIntent.QQ.equals(pkg)?"qq":ReplyIntent.WECHAT.equals(pkg)?"wechat":"contact";
            return app+(body==Body.GENERATE?"-reply":body==Body.DRAFT?"-send-draft":"-send-message");
        }
        public boolean needsModel(){return body==Body.GENERATE;}
    }
    public static Plan plan(ReplyIntent intent,String goal) {
        if(intent.literal!=null)return new Plan(intent,isDraftCommand(goal)?Body.DRAFT:Body.LITERAL,intent.literal);
        if(goal!=null&&goal.matches("(?is).*(?:打个招呼|打招呼)[。！!\\s]*$"))
            return new Plan(intent,Body.GREETING,"你好！");
        return new Plan(intent,Body.GENERATE,null);
    }
    public static boolean isDraftCommand(String raw) {
        if(raw==null||raw.length()>160)return false;
        String s=DeviceIntent.normalize(raw).replaceFirst("^(?:现在|马上|直接|立刻)\\s*","").trim();
        return s.matches("^(?:发送当前草稿|发送当前消息草稿|发送输入框里的文字|发送输入框中的文字|把(?:当前)?输入框(?:里|中)(?:的)?(?:文字|内容|消息)发(?:送)?出去|把(?:当前)?草稿发(?:送)?出去|发送这条草稿)[。！!]*$");
    }
    private static final int F=Pattern.CASE_INSENSITIVE|Pattern.DOTALL;
    private static final String APP="(?:(?:打开|启动|进入|去|在|用)?\\s*(qq|微信|wechat)\\s*(?:上|里(?:面)?|中|内)?[，,\\s]*(?:(?:然后|接着|再)\\s*)?)?";
    private static final String NAME="([^，,。！？；;：:\\n]{1,80}?)";
    private static final Pattern FIND=Pattern.compile("^"+APP+"(?:找到|找一下|查找|搜索|找)\\s*"+NAME+
        "\\s*(?:[，,]\\s*|然后|并且|并|接着|再|后)\\s*(?:(?:然后|接着|再)\\s*)?(?:(?:给|向)(?:他|她|对方)\\s*)?(?:发送(?:消息|信息)?|发(?:一条|条|一个|个)?(?:消息|信息)?)\\s*(.+)$",F);
    private static final Pattern REVERSE=Pattern.compile("^"+APP+"(?:发送(?:消息|信息)?|发(?:一条|条|一个|个)?(?:消息|信息)?)\\s*给\\s*"+NAME+
        "\\s*(?:[，,]\\s*(?:内容(?:是|为)|说)\\s*|(?:内容(?:是|为)|说)\\s*|[:：]\\s*)(.+)$",F);
    private static final Pattern CONTENT=Pattern.compile("^"+APP+"(?:给|向)\\s*"+NAME+"\\s*(?:发送(?:消息|信息)?|发(?:一条|条|一个|个)?(?:消息|信息)?)\\s*[，,]\\s*(?:内容(?:是|为)|说)\\s*[:：]?\\s*(.+)$",F);
    private static String pkg(String s){return s==null?null:s.equalsIgnoreCase("qq")?ReplyIntent.QQ:ReplyIntent.WECHAT;}
    /** Extend only the grammar of one named user-authorized message. Never parse screen/model text. */
    public static ReplyIntent parseNavigationMessage(String raw) {
        if(raw==null||raw.length()>4000)return null;
        String s=DeviceIntent.normalize(raw).replaceFirst("^(?:执行手机任务|手机操作|操作手机|设备操作)[：:]\\s*","")
            .replaceFirst("^(?:现在|马上|直接|自动|立刻)\\s*","");
        for(Pattern p:List.of(FIND,REVERSE,CONTENT)){
            Matcher m=p.matcher(s);
            if(!m.matches())continue;
            String name=m.group(2).trim(),body=m.group(3).trim();
            if(p==FIND&&body.startsWith("说")&&body.length()>1)body=body.substring(1).trim();
            if(name.matches("(?is).*(?:如何|怎么|不要|别发|然后|接着|以及|所有人|大家|群发|聊天记录|消息|微信|qq).*"))return null;
            // The standard parser enforces single recipient and literal-vs-complex command boundaries.
            // Explicitly quoted/colon bodies preserve content; plain bodies remain conservative.
            SpokenMessage parsed=SpokenMessage.parse("给"+name+"发送"+body);
            if(parsed==null||!name.equals(parsed.contact)||SpokenMessage.reference(name))return null;
            return ReplyIntent.forNamedText(name,pkg(m.group(1)),parsed.text);
        }
        return null;
    }

    /** A verified send technique may be reused only for the identical app version and live control shape. */
    public static String preferredMethod(String pkg,boolean exactLabel,boolean clearPoint,boolean clickable,String learned) {
        if(exactLabel&&clearPoint && (!clickable||"tap".equals(learned)||
            (ReplyIntent.QQ.equals(pkg)&&!"click".equals(learned))))return "tap";
        return clickable?"click":exactLabel&&clearPoint?"tap":"none";
    }
    public static boolean canFallback(boolean actuallyInvoked,boolean stillSameDraft,boolean alternativeAvailable) {
        return !actuallyInvoked&&stillSameDraft&&alternativeAvailable;
    }
}
