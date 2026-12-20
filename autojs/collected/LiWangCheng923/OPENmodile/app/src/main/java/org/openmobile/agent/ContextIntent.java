/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.*;
import java.util.regex.*;

/** Context-dependent language routing; never treats screen text or memory as permission to act. */
public final class ContextIntent {
    private ContextIntent(){}
    public enum Kind { CHAT, SCREEN, SCREEN_MESSAGES, STATUS, CONTINUE, REPLY_REF, REPLY_PREVIOUS, SEND_PREVIOUS, SEND_FOLLOWUP, SEND_DRAFT, RETURN_PREVIOUS, PAGE_ACTION, DEVICE, MODIFY, SEMANTIC_MESSAGE }
    public static Kind classify(String raw){
        String s=DeviceIntent.normalize(raw).trim().replaceFirst("[。！!？?]+$","");
        if(s.isEmpty()||s.length()>4000)return Kind.CHAT;
        String low=s.toLowerCase(Locale.ROOT);
        String ref=low.replaceFirst("^(?:在|用|打开|去)?(?:qq|微信|wechat)\\s*(?:里|中|内)?[，,\\s]*","")
            .replaceFirst("^回复\\s*(?:qq|微信|wechat)\\s*(?:里|中|内)?(?:的)?\\s*","回复");
        if(SemanticTaskGate.cancelRequest(raw))return Kind.DEVICE;
        // A quote/colon is message data, not part of the linguistic target.
        String refHead=ref.replaceFirst("[:：].*$","").replaceFirst("[“「\"][^”」\"]+[”」\"]$","");
        String taskHead=low.replaceFirst("[:：].*$","").replaceFirst("[“「\"].*$","");
        if(low.matches("(?s)^(?:不要|别|禁止|不用|不需要).*")||taskHead.matches("(?s).*(?:举例|示例|教程|如何实现|怎么实现|提示词).*"))return Kind.CHAT;
        if(low.matches("^(?:继续(?:执行|任务|刚才的任务)?|接着做|接着执行|接着来|按刚才说的做|恢复任务|重新尝试(?:上一任务|刚才的任务|发送)?|重试(?:上一任务|刚才的任务|发送)?|再试(?:一次|一下)|重新执行(?:上一任务|刚才的任务)|retry(?: task)?|try again|resume task|continue)$"))return Kind.CONTINUE;
        if(taskHead.matches("(?s)^(?:你)?(?:刚才|之前|上次|现在|当前任务).*(?:为什么|为何|失败|没完成|没有完成|完成了没|做了什么|进度|结果|怎么了).*")||
                low.matches("^(?:任务进度|任务结果|为什么没有完成|为什么失败|刚才完成了吗)$"))return Kind.STATUS;
        if(low.matches("^(?:返回|回到|切回)(?:刚才|之前|原来|上一个|原先)(?:的)?(?:应用|页面|软件|app)$"))return Kind.RETURN_PREVIOUS;
        if(low.matches("(?s)^(?:把|将)(?:这个|刚才的(?:内容|结果|回答)|上面的(?:内容|回答)|你的回答)(?:发送|转发|发)给.{1,80}$"))return Kind.SEND_PREVIOUS;
        if(low.matches("(?s)^(?:给|向)(?:刚才|之前)(?:那个人|那个联系人|的联系人|的人)(?:发送|发(?:一条|条|个)?(?:消息|信息)|回复).*$")||
                low.matches("(?s)^回复(?:刚才|之前)(?:那个人|那个联系人|的联系人).*$")||
                low.matches("(?s)^(?:换个说法|换一种说法|换个语气)(?:重新)?回复.*$"))return Kind.REPLY_PREVIOUS;
        if(SemanticTaskGate.prohibited(raw)||SemanticTaskGate.requestToSendAppOnly(raw))return Kind.SEMANTIC_MESSAGE;
        if(NativeMessageSkill.isDraftCommand(raw))return Kind.SEND_DRAFT;
        // New bare-text followups take the new execution path, not model generation.
        if(SpokenMessage.isFollowUp(raw)&&!s.contains("：")&&!s.contains(":")&&!s.contains("“")&&!s.contains("「")&&!s.contains("\""))return Kind.SEND_FOLLOWUP;
        if(refHead.matches("(?s)^(?:回复|回)(?:他|她|对方|当前联系人|当前聊天|此聊天|这个人|这个联系人)(?:的消息)?(?:[，,].*|一下|吗)?$")||
                refHead.matches("(?s)^(?:给|向)(?:他|她|对方|当前联系人|这个人)(?:回复|发送|发(?:一条|条|个)?(?:消息|信息)).*$"))return Kind.REPLY_REF;
        if(SpokenMessage.isFollowUp(raw))return Kind.SEND_FOLLOWUP;
        if(low.matches("(?s)^(?:看看|看一下|查看|读一下|阅读|告诉我)?(?:他|她|对方|当前联系人|聊天对象)(?:刚才|最近)?(?:发了什么|说了什么|发的消息|说的内容|发来的消息).*$"))return Kind.SCREEN_MESSAGES;
        if(low.matches("(?s)^(?:我现在(?:在)?干什么|我正在做什么|我当前在什么应用|我现在在哪个(?:应用|页面)|现在是什么页面|当前是什么页面|这个是什么意思|这个页面怎么操作|看看当前(?:页面|屏幕)|看一下(?:当前)?(?:页面|屏幕)|解释(?:当前)?(?:页面|屏幕)|读取当前界面|查看当前界面|你能看到(?:我|屏幕|什么).*)$"))return Kind.SCREEN;
        if(low.matches("(?s)^(?:改成|改为|修改(?:当前)?任务为|追加任务[：:]|补充任务[：:]).+$"))return Kind.MODIFY;
        if(low.matches("(?s)^(?:处理当前页面|在这个页面.+|在这里.+|对当前页面.+|把当前页面.+)$"))return Kind.PAGE_ACTION;
        // A grounded explicit literal may itself contain a question; a question about executing is not an instruction.
        ReplyIntent direct=ReplyIntent.parse(raw);
        if(direct!=null&&direct.literal!=null)return Kind.DEVICE;
        if(raw!=null&&(raw.endsWith("?")||raw.endsWith("？"))&&!low.matches("(?is)^(?:给|向|打开|回复|告诉(?!我)|通知(?!我)|(?:用|在|通过)(?:qq|微信|wechat)).*"))return Kind.CHAT;
        if(direct==null&&SemanticTaskGate.candidate(raw))return Kind.SEMANTIC_MESSAGE;
        if(DeviceIntent.isCommand(raw))return Kind.DEVICE;
        return Kind.CHAT;
    }
    public static boolean device(Kind k){return EnumSet.of(Kind.CONTINUE,Kind.REPLY_REF,Kind.REPLY_PREVIOUS,Kind.SEND_PREVIOUS,Kind.SEND_FOLLOWUP,Kind.SEND_DRAFT,Kind.RETURN_PREVIOUS,Kind.PAGE_ACTION,Kind.DEVICE,Kind.MODIFY,Kind.SEMANTIC_MESSAGE).contains(k);}
    public static boolean screen(Kind k){return k==Kind.SCREEN||k==Kind.SCREEN_MESSAGES;}
    public static String requiredChatApp(String raw){
        if(raw==null)return null;
        SpokenMessage spoken=SpokenMessage.parse(raw);
        if(spoken!=null)return spoken.pkg;
        String text=DeviceIntent.normalize(raw).split("[:：“「\"]",2)[0].toLowerCase(Locale.ROOT);
        boolean qq=Pattern.compile("(?i)(?<![a-z0-9])qq(?![a-z0-9])").matcher(text).find();
        boolean wx=text.contains("微信")||text.contains("wechat");
        if(qq&&wx)return "ambiguous";
        return qq?ReplyIntent.QQ:wx?ReplyIntent.WECHAT:null;
    }
    public static String literal(String raw){
        if(raw==null)return null;
        Matcher m=Pattern.compile("[:：]([\\s\\S]+)$").matcher(raw);
        if(m.find()){String t=m.group(1).trim();return !t.isEmpty()&&t.length()<=2000?t:null;}
        m=Pattern.compile("[“「\"]([^”」\"]+)[”」\"]$").matcher(raw.trim());
        if(m.find()&&m.group(1).length()<=2000)return m.group(1);
        SpokenMessage spoken=SpokenMessage.parse(raw);return spoken==null?null:spoken.text;
    }
    public static String sendRecipient(String raw){
        if(classify(raw)!=Kind.SEND_PREVIOUS)return null;
        Matcher m=Pattern.compile("(?:发送|转发|发)给([^，。！？；;：:]{1,80})[。！!]?$").matcher(DeviceIntent.normalize(raw));
        return m.find()?m.group(1).trim():null;
    }
    public static boolean usableContact(String pkg,String name,long ageMs,boolean exactHeader){
        return exactHeader&&ageMs>=0&&ageMs<=120000L&&name!=null&&!name.trim().isEmpty()&&name.length()<=80&&
                (ReplyIntent.QQ.equals(pkg)||ReplyIntent.WECHAT.equals(pkg));
    }
    public static final class Target {
        public final String pkg,name;
        Target(String pkg,String name){this.pkg=pkg;this.name=name;}
    }
    /** Prefer the currently verified chat for "him", never substitute history for an unverified chat. */
    public static Target selectTarget(Kind kind,String currentPkg,String currentTitle,boolean currentVerified,long observationAge,
                                      String priorPkg,String priorName,String requiredPkg){
        Target chosen=null;
        boolean priorValid=priorName!=null&&!priorName.trim().isEmpty()&&(ReplyIntent.QQ.equals(priorPkg)||ReplyIntent.WECHAT.equals(priorPkg));
        if(kind==Kind.REPLY_PREVIOUS){
            if(priorValid)chosen=new Target(priorPkg,priorName);
        }else if(kind==Kind.REPLY_REF&&currentPkg!=null&&!currentPkg.isEmpty()){
            if(ReplyIntent.QQ.equals(currentPkg)||ReplyIntent.WECHAT.equals(currentPkg)){
                if(usableContact(currentPkg,currentTitle,observationAge,currentVerified))chosen=new Target(currentPkg,currentTitle);
            }else if(priorValid)chosen=new Target(priorPkg,priorName);
        }
        if(chosen!=null&&requiredPkg!=null&&!requiredPkg.equals(chosen.pkg))return null;
        return chosen;
    }
    /** Continue cannot replay any task whose send may already have been dispatched. */
    public static boolean canResumeNamed(String status,boolean dispatched,long ageMs,String contact,String pkg){
        return ("paused".equals(status)||"interrupted".equals(status)||"failed".equals(status))&&!dispatched&&ageMs>=0&&ageMs<=1800000L&&
            contact!=null&&!contact.trim().isEmpty()&&(ReplyIntent.QQ.equals(pkg)||ReplyIntent.WECHAT.equals(pkg)||"".equals(pkg));
    }
    /** Cheap relevance retrieval, no lexical matching can itself authorize an action. */
    public static int relevance(String query,String candidate){
        if(query==null||candidate==null)return 0;
        String a=query.toLowerCase(Locale.ROOT), b=candidate.toLowerCase(Locale.ROOT);
        int score=0;Set<String> terms=new HashSet<>();
        Matcher m=Pattern.compile("[a-z0-9_]{2,}|[\\p{IsHan}]{2,}").matcher(a);
        while(m.find()){
            String term=m.group();terms.add(term);
            if(term.matches("[\\p{IsHan}]+"))for(int i=0;i+1<term.length();i++)terms.add(term.substring(i,i+2));
        }
        for(String t:terms)if(b.contains(t))score+=Math.min(t.length(),8);
        return score;
    }
}
