package org.openmobile.agent;
import java.util.*;
public final class SpokenMessageHostTest {
    static int count;
    static void check(boolean b,String why){count++;if(!b)throw new AssertionError(why);}
    static void named(String command,String name,String pkg,String body){
        ReplyIntent i=ReplyIntent.parse(command);
        check(i!=null,command+" parsed");
        check(i.contact.equals(name),command+" name="+i.contact);
        check(Objects.equals(i.pkg,pkg),command+" app");
        check(Objects.equals(i.literal,body),command+" text="+i.literal);
        check(ContextIntent.classify(command)==ContextIntent.Kind.DEVICE,command+" device path");
    }
    static void follow(String command,String body){
        check(ContextIntent.classify(command)==ContextIntent.Kind.SEND_FOLLOWUP,command+" followup route");
        SpokenMessage m=SpokenMessage.parse(command);
        check(m!=null&&m.text.equals(body),command+" body");
    }
    public static void main(String[] args){
        named("给小明发你好","小明",null,"你好");
        named("给小明发一个你好","小明",null,"你好");
        named("给小明发送你好","小明",null,"你好");
        named("QQ上给小明发早上好","小明",ReplyIntent.QQ,"早上好");
        named("给微信里的小明发你好","小明",ReplyIntent.WECHAT,"你好");
        named("给小明发消息说你好","小明",null,"你好");
        named("给小明发：去微信看看","小明",null,"去微信看看");
        follow("发一个你好","你好");
        follow("发个你好","你好");
        follow("再发一个你好","你好");
        follow("发送你好","你好");
        follow("发：你好，你在哪？","你好，你在哪？");
        follow("给他发你好","你好");
        check(SpokenMessage.parse("发一张图片")==null,"media not literal");
        check(SpokenMessage.parse("发个消息")==null,"missing body");
        check(SpokenMessage.parse("不要给小明发你好")==null,"negated");
        check(SpokenMessage.parse("给小明发你好怎么实现")==null,"question");
        check(SpokenMessage.parse("给小明发消息叫他过来")==null,"not literal composition instruction");
        check(SpokenMessage.parse("发个消息给小明")==null,"reverse form not followup");
        check(SpokenMessage.recentNamed("failed",false,false,1000,"小明",ReplyIntent.QQ,null,"你好"),"failed task target may carry");
        check(SpokenMessage.recentNamed("failed",false,false,1000,"小明","",null,"你好"),"unresolved app normal search");
        check(!SpokenMessage.recentNamed("failed",false,false,1000000,"小明",ReplyIntent.QQ,null,"你好"),"stale task rejected");
        check(!SpokenMessage.recentNamed("unknown",true,false,1000,"小明",ReplyIntent.QQ,"你好","你好"),"unknown cannot resend");
        check(!SpokenMessage.recentNamed("stopped",false,false,1000,"小明",ReplyIntent.QQ,null,"你好"),"stopped rejected");
        check(!SpokenMessage.recentNamed("completed",true,true,1000,"小明",ReplyIntent.QQ,"你好","你好"),"completed duplicate");
        check(SpokenMessage.recentNamed("completed",true,true,1000,"小明",ReplyIntent.QQ,"你好","早上好"),"explicit new text");
        check(ReplyIntent.parse("给小明发你好").withApp(ReplyIntent.QQ).pkg.equals(ReplyIntent.QQ),"inherit verified or explicit app");
        check(ReplyIntent.parse("微信上给小明发你好").withApp(ReplyIntent.QQ).pkg.equals(ReplyIntent.WECHAT),"explicit app never overwritten");
        System.out.println("PASS SpokenMessageHostTest: "+count+" assertions");
    }
}
