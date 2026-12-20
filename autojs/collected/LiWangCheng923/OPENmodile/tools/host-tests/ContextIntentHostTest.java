package org.openmobile.agent;
import java.util.*;
public class ContextIntentHostTest {
    static int count=0;
    static void check(boolean ok,String message){count++;if(!ok)throw new AssertionError(message);}
    static void route(String s,ContextIntent.Kind k){check(ContextIntent.classify(s)==k,s+" -> "+ContextIntent.classify(s));}
    public static void main(String[] args){
        route("帮我回复他",ContextIntent.Kind.REPLY_REF);
        route("回复他“你好”",ContextIntent.Kind.REPLY_REF);
        route("在微信给他回复：收到",ContextIntent.Kind.REPLY_REF);
        route("回复 QQ 里的他",ContextIntent.Kind.REPLY_REF);
        check(ReplyIntent.WECHAT.equals(ContextIntent.requiredChatApp("在微信给他回复：QQ见")),"explicit app not literal");
        check(ContextIntent.requiredChatApp("回复他：微信见")==null,"payload not app directive");
        route("帮我回复当前联系人",ContextIntent.Kind.REPLY_REF);
        route("给她回复：马上到",ContextIntent.Kind.REPLY_REF);
        route("他刚才说了什么？",ContextIntent.Kind.SCREEN_MESSAGES);
        route("帮我看看对方说了什么",ContextIntent.Kind.SCREEN_MESSAGES);
        route("继续",ContextIntent.Kind.CONTINUE);
        route("接着做。",ContextIntent.Kind.CONTINUE);
        route("按刚才说的做",ContextIntent.Kind.CONTINUE);
        route("给刚才那个人发条消息",ContextIntent.Kind.REPLY_PREVIOUS);
        route("换个说法重新回复",ContextIntent.Kind.REPLY_PREVIOUS);
        route("返回刚才的应用",ContextIntent.Kind.RETURN_PREVIOUS);
        route("把这个发给 lyx",ContextIntent.Kind.SEND_PREVIOUS);
        route("把刚才的回答发送给小明",ContextIntent.Kind.SEND_PREVIOUS);
        route("你刚才为什么没有完成？",ContextIntent.Kind.STATUS);
        route("任务进度",ContextIntent.Kind.STATUS);
        route("我现在在干什么？",ContextIntent.Kind.SCREEN);
        route("这个是什么意思？",ContextIntent.Kind.SCREEN);
        route("这个页面怎么操作？",ContextIntent.Kind.SCREEN);
        route("帮我处理当前页面",ContextIntent.Kind.PAGE_ACTION);
        route("在这个页面点击搜索",ContextIntent.Kind.PAGE_ACTION);
        route("改为回复QQ里的小明：收到",ContextIntent.Kind.MODIFY);
        route("帮我回复 QQ 里的 lyx",ContextIntent.Kind.DEVICE);
        route("QQ上发消息给小明：你好",ContextIntent.Kind.DEVICE);
        route("现在去QQ给小明发消息",ContextIntent.Kind.DEVICE);
        route("QQ里给小明发消息：这是提示词",ContextIntent.Kind.DEVICE);
        route("切换到QQ给小明发消息",ContextIntent.Kind.DEVICE);
        route("你帮我去QQ给小明发消息：你好",ContextIntent.Kind.DEVICE);
        route("现在去QQ给小明发消息：刚才失败了",ContextIntent.Kind.DEVICE);
        route("打开浏览器",ContextIntent.Kind.DEVICE);
        route("不要回复他",ContextIntent.Kind.CHAT);
        route("举例说明如何回复他",ContextIntent.Kind.CHAT);
        route("你觉得应该回复他吗",ContextIntent.Kind.CHAT);
        route("你好，今天天气怎么样",ContextIntent.Kind.CHAT);
        check("马上到。".equals(ContextIntent.literal("给她回复：马上到。")),"literal unchanged");
        check("你好".equals(ContextIntent.literal("回复他“你好”")),"quoted literal");
        check(ContextIntent.literal("回复他：")==null,"empty literal");
        check("lyx".equals(ContextIntent.sendRecipient("把这个发给 lyx")),"referenced recipient");
        check(ContextIntent.sendRecipient("把这个发给") == null,"missing referenced recipient");
        check(ContextIntent.device(ContextIntent.Kind.REPLY_REF),"reply is execution");
        check(!ContextIntent.device(ContextIntent.Kind.SCREEN_MESSAGES),"read only query");
        check(!ContextIntent.device(ContextIntent.Kind.STATUS),"status query");
        check(ContextIntent.usableContact(ReplyIntent.QQ,"lyx",1000,true),"fresh current header");
        check(!ContextIntent.usableContact(ReplyIntent.QQ,"lyx",130000,true),"stale header");
        check(!ContextIntent.usableContact(ReplyIntent.QQ,"lyx",1000,false),"unverified header");
        check(!ContextIntent.usableContact("com.example","lyx",1000,true),"not supported chat");
        check("now".equals(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,ReplyIntent.QQ,"now",true,1000,ReplyIntent.WECHAT,"old",null).name),"live chat preferred");
        check(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,ReplyIntent.QQ,"unknown",false,1000,ReplyIntent.WECHAT,"old",null)==null,"unverified live chat blocks history");
        check(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,"","",false,1000,ReplyIntent.WECHAT,"old",null)==null,"no foreground blocks guess");
        check("old".equals(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,"com.browser","",false,1000,ReplyIntent.WECHAT,"old",null).name),"external app recent verified contact");
        check("old".equals(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_PREVIOUS,ReplyIntent.QQ,"now",true,1000,ReplyIntent.WECHAT,"old",null).name),"previous means previous contact");
        check(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,ReplyIntent.QQ,"now",true,1000,ReplyIntent.WECHAT,"old",ReplyIntent.WECHAT)==null,"explicit app conflict rejected");
        check(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,ReplyIntent.QQ,"now",true,130000,ReplyIntent.WECHAT,"old",null)==null,"stale current title rejected");
        check(ContextIntent.canResumeNamed("paused",false,1000,"lyx",ReplyIntent.QQ),"paused before send");
        check(!ContextIntent.canResumeNamed("paused",true,1000,"lyx",ReplyIntent.QQ),"dispatch blocks replay");
        check(!ContextIntent.canResumeNamed("completed",false,1000,"lyx",ReplyIntent.QQ),"completed no replay");
        check(!ContextIntent.canResumeNamed("unknown",true,1000,"lyx",ReplyIntent.QQ),"unknown no replay");
        check(!ContextIntent.canResumeNamed("stopped",false,1000,"lyx",ReplyIntent.QQ),"explicit stopped no replay");
        check(!ContextIntent.canResumeNamed("interrupted",false,2000000,"lyx",ReplyIntent.QQ),"expired no replay");
        check(!ContextIntent.canResumeNamed("paused",false,1000,"lyx",null),"unbound app no replay");
        check(ContextIntent.relevance("回复lyx的消息","lyx最近的消息")>ContextIntent.relevance("回复lyx的消息","天气很好"),"relevance retrieval");
        check(ContextIntent.relevance("","lyx")==0,"empty query does not retrieve irrelevant text");
        for(String retry:List.of("重新尝试","重试","再试一次","重新尝试发送","重试刚才的任务","retry","try again")){
            check(ContextIntent.classify(retry)==ContextIntent.Kind.CONTINUE&&ContextIntent.device(ContextIntent.classify(retry)),"local retry: "+retry);
        }
        System.out.println("PASS ContextIntentHostTest: "+count+" assertions");
    }
}
