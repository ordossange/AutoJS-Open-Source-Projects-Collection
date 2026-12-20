package org.openmobile.agent;
import java.util.*;
public final class NativeMessageSkillHostTest {
    static int count;
    static void check(boolean b,String why){count++;if(!b)throw new AssertionError(why);}
    static void named(String text,String n,String pkg,String body){
        ReplyIntent i=ReplyIntent.parse(text);
        check(i!=null,text+" parsed");
        check(n.equals(i.contact),text+" target "+i.contact);
        check(Objects.equals(pkg,i.pkg),text+" app");
        check(body.equals(i.literal),text+" payload "+i.literal);
        check(ContextIntent.classify(text)==ContextIntent.Kind.DEVICE,text+" local dispatch");
        NativeMessageSkill.Plan plan=NativeMessageSkill.plan(i,text);
        check(!plan.needsModel()&&body.equals(plan.localText),text+" zero model plan");
    }
    public static void main(String[] args){
        named("QQ找到小明然后给他发你好","小明",ReplyIntent.QQ,"你好");
        named("打开QQ，然后找到小明，给他发你好","小明",ReplyIntent.QQ,"你好");
        named("打开微信，找到小明，然后发消息说今天见","小明",ReplyIntent.WECHAT,"今天见");
        named("QQ发消息给小明说晚上见","小明",ReplyIntent.QQ,"晚上见");
        named("给小明发消息，内容是你好","小明",null,"你好");
        named("打开QQ，然后给小明发你好","小明",ReplyIntent.QQ,"你好");
        named("微信上给小明发送：QQ里见","小明",ReplyIntent.WECHAT,"QQ里见");
        check(NativeMessageSkill.parseNavigationMessage("如何在QQ找到小明然后发你好")==null,"instruction question excluded");
        check(NativeMessageSkill.parseNavigationMessage("别去QQ找到小明然后发你好")==null,"negation excluded");
        check(NativeMessageSkill.parseNavigationMessage("QQ找到小明和小红然后群发你好")==null,"multi recipient excluded");
        check(NativeMessageSkill.parseNavigationMessage("QQ找到小明然后发一张图片")==null,"media not text");
        var reply=NativeMessageSkill.plan(ReplyIntent.parse("回复QQ里的小明"),"回复QQ里的小明");
        check(reply.needsModel()&&"qq-reply".equals(reply.id(ReplyIntent.QQ)),"reply skill");
        var greet=NativeMessageSkill.plan(ReplyIntent.parse("给小明打个招呼"),"给小明打个招呼");
        check(!greet.needsModel()&&"你好！".equals(greet.localText),"local greeting");
        for(String draft:List.of("发送当前草稿","把输入框里的文字发出去","直接发送当前草稿")){
            check(NativeMessageSkill.isDraftCommand(draft),draft+" explicit draft");
            check(ContextIntent.classify(draft)==ContextIntent.Kind.SEND_DRAFT,draft+" local route");
            check(ContextIntent.device(ContextIntent.classify(draft)),draft+" device command");
        }
        check(!NativeMessageSkill.isDraftCommand("不要发送当前草稿"),"draft negation");
        check(!NativeMessageSkill.isDraftCommand("怎么发送当前草稿"),"draft question");
        var draftPlan=NativeMessageSkill.plan(ReplyIntent.forNamedText("小明",ReplyIntent.QQ,"你好"),"发送当前草稿");
        check(draftPlan.body==NativeMessageSkill.Body.DRAFT&&!draftPlan.needsModel(),"draft-only native plan");
        check(draftPlan.id(ReplyIntent.QQ).equals("qq-send-draft"),"draft skill id");
        check(NativeMessageSkill.WORKFLOW.indexOf(NativeMessageSkill.Step.CHECK_CHAT)<NativeMessageSkill.WORKFLOW.indexOf(NativeMessageSkill.Step.DISPATCH_ONCE),"identity before send");
        check(NativeMessageSkill.WORKFLOW.indexOf(NativeMessageSkill.Step.DISPATCH_ONCE)<NativeMessageSkill.WORKFLOW.indexOf(NativeMessageSkill.Step.VERIFY),"verification after send");
        check("tap".equals(NativeMessageSkill.preferredMethod(ReplyIntent.QQ,true,true,true,null)),"QQ semantic coordinate primary");
        check("click".equals(NativeMessageSkill.preferredMethod(ReplyIntent.QQ,true,true,true,"click")),"previous success strategy");
        check("click".equals(NativeMessageSkill.preferredMethod(ReplyIntent.QQ,true,false,true,"tap")),"unsafe coordinate rejected");
        check("click".equals(NativeMessageSkill.preferredMethod(ReplyIntent.WECHAT,true,true,true,null)),"WeChat accessibility primary");
        check("tap".equals(NativeMessageSkill.preferredMethod(ReplyIntent.WECHAT,true,true,false,null)),"semantic only");
        check("none".equals(NativeMessageSkill.preferredMethod(ReplyIntent.QQ,false,true,false,"tap")),"no guessing");
        check(NativeMessageSkill.canFallback(false,true,true),"rejected invocation allows alternate");
        check(!NativeMessageSkill.canFallback(true,true,true),"accepted/unknown never repeats");
        check(!NativeMessageSkill.canFallback(false,false,true),"changed draft never retries");
        check(!NativeMessageSkill.canFallback(false,true,false),"no alternate");
        System.out.println("PASS NativeMessageSkillHostTest: "+count+" assertions");
    }
}
