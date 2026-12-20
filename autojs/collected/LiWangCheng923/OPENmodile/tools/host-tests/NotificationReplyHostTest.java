/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.*;
public class NotificationReplyHostTest {
    static int count=0;
    static void check(boolean ok,String reason){count++;if(!ok)throw new AssertionError(reason);}
    static final String QQ=ReplyIntent.QQ, WX=ReplyIntent.WECHAT;
    static final long NOW=1800000000000L;
    static boolean eligible(String pkg,String expected,boolean user,boolean summary,boolean ongoing,long at,String name,String title) {
        return NotificationReplyPolicy.eligible(pkg,expected,user,summary,ongoing,at,NOW,name,title);
    }
    public static void main(String[] args){
        check(eligible(QQ,QQ,true,false,false,NOW-20,"lyx","lyx"),"exact QQ");
        check(eligible(WX,WX,true,false,false,NOW-20,"小明","小明"),"exact WeChat");
        check(!eligible(QQ,WX,true,false,false,NOW-20,"lyx","lyx"),"wrong package");
        check(!eligible("org.other","org.other",true,false,false,NOW-20,"lyx","lyx"),"unsupported package");
        check(!eligible(QQ,QQ,false,false,false,NOW-20,"lyx","lyx"),"different profile");
        check(!eligible(QQ,QQ,true,true,false,NOW-20,"lyx","lyx"),"summary");
        check(!eligible(QQ,QQ,true,false,true,NOW-20,"lyx","lyx"),"ongoing notification");
        check(!eligible(QQ,QQ,true,false,false,NOW+1,"lyx","lyx"),"future time");
        check(!eligible(QQ,QQ,true,false,false,NOW-NotificationReplyPolicy.MAX_AGE_MS-1,"lyx","lyx"),"stale notice");
        check(!eligible(QQ,QQ,true,false,false,NOW-20,"lyx","lyx (同学)"),"no approximate reply");
        check(!eligible(QQ,QQ,true,false,false,NOW-20,"lyx","QQ"),"generic app title");
        check(NotificationReplyPolicy.directIdentity("lyx",true,"lyx",Arrays.asList("lyx","lyx"),true),"structured single-person");
        check(NotificationReplyPolicy.directIdentity("lyx",true,"",Arrays.asList("lyx"),true),"structured sender only");
        check(!NotificationReplyPolicy.directIdentity("lyx",false,"lyx",Arrays.asList("lyx"),true),"group or unknown");
        check(!NotificationReplyPolicy.directIdentity("lyx",true,"小明",Arrays.asList("lyx"),true),"conflicting title");
        check(!NotificationReplyPolicy.directIdentity("lyx",true,"lyx",Arrays.asList("lyx","小明"),true),"different participant");
        check(!NotificationReplyPolicy.directIdentity("lyx",true,"lyx",Arrays.asList("lyx"),false),"last message from self");
        check(!NotificationReplyPolicy.directIdentity("lyx",true,"lyx",Collections.emptyList(),true),"no sender");
        check(NotificationReplyPolicy.replyAction(1,"",1,1,true,true,false),"semantic reply");
        check(NotificationReplyPolicy.replyAction(0,"回复",1,1,true,true,false),"known label");
        check(NotificationReplyPolicy.replyAction(0,"Quick reply",1,1,true,true,false),"English label");
        check(!NotificationReplyPolicy.replyAction(2,"回复",1,1,true,true,false),"not reply semantic");
        check(!NotificationReplyPolicy.replyAction(0,"删除",1,1,true,true,false),"unrecognized action");
        check(!NotificationReplyPolicy.replyAction(1,"回复",0,1,true,true,false),"no free-form");
        check(!NotificationReplyPolicy.replyAction(1,"回复",1,2,true,true,false),"multiple inputs");
        check(!NotificationReplyPolicy.replyAction(1,"回复",1,1,false,true,false),"other creator");
        check(!NotificationReplyPolicy.replyAction(1,"回复",1,1,true,false,false),"immutable");
        check(!NotificationReplyPolicy.replyAction(1,"回复",1,1,true,true,true),"authentication required");
        check(NotificationReplyPolicy.uniqueIndex(Arrays.asList(false,true,false))==1,"one match");
        check(NotificationReplyPolicy.uniqueIndex(Arrays.asList(false,false))==-1,"no match");
        check(NotificationReplyPolicy.uniqueIndex(Arrays.asList(true,true))==-2,"ambiguous notifications");
        System.out.println("NotificationReplyHostTest: "+count+" passed");
    }
}
