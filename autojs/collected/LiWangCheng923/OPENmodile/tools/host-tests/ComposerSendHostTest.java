package org.openmobile.agent;
public final class ComposerSendHostTest {
    static int count;
    static void check(boolean b,String why){count++;if(!b)throw new AssertionError(why);}
    public static void main(String[] args) {
        int[] w={0,0,1080,2200}, e={100,1500,825,1660}, send={850,1560,1060,1660};
        check(ComposerSendPolicy.label("发送"),"QQ");
        check(ComposerSendPolicy.label("發送"),"traditional");
        check(ComposerSendPolicy.label("发送(S)"),"keyboard shortcut");
        check(ComposerSendPolicy.label("Send message"),"English");
        check(!ComposerSendPolicy.label("重新发送"),"resend not allowed");
        check(!ComposerSendPolicy.label("发送图片"),"different action");
        check(!ComposerSendPolicy.label("取消发送"),"cancel not send");
        check(ComposerSendPolicy.id("com.tencent.mobileqq:id/btnSend"),"camel case");
        check(!ComposerSendPolicy.id("com.tencent.mobileqq:id/send_photo"),"not picture");
        check(ComposerSendPolicy.near(send,e,w,3f),"normal composer");
        check(ComposerSendPolicy.near(new int[]{850,1655,1050,1760},e,w,3f),"send below multiline editor");
        check(ComposerSendPolicy.near(new int[]{920,1550,1050,1650},new int[]{100,1500,1060,1660},w,3f),"wide composer no strict right-of-editor test");
        check(!ComposerSendPolicy.near(new int[]{850,950,1060,1060},e,w,3f),"history excluded");
        check(!ComposerSendPolicy.near(new int[]{0,1560,180,1650},e,w,3f),"left toolbar excluded");
        check(!ComposerSendPolicy.near(new int[]{0,1400,1080,1800},e,w,3f),"whole composer cannot be tapped");
        check(!ComposerSendPolicy.near(new int[]{1000,1500,1200,1600},e,w,3f),"off-screen");
        check(ComposerSendPolicy.parent(new int[]{830,1530,1070,1680},send,e,w,3f),"clickable parent");
        check(!ComposerSendPolicy.parent(new int[]{0,1200,1080,1800},send,e,w,3f),"big ancestor rejected");
        check(ComposerSendPolicy.tapPoint(send,e),"tap outside real editor");
        check(!ComposerSendPolicy.tapPoint(new int[]{720,1530,825,1640},e),"tap inside editor prohibited");
        System.out.println("PASS ComposerSendHostTest: "+count+" assertions");
    }
}
