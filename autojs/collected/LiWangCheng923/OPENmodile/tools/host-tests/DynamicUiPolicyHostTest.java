package org.openmobile.agent;
public final class DynamicUiPolicyHostTest {
    private static int count;
    private static void expect(boolean a, String label) {
        count++; if (!a) throw new AssertionError(label);
    }
    public static void main(String[] args) {
        for (String goal : new String[]{"打开QQ，搜索天气","打开音乐，搜索歌曲","查看最新发布的视频","搜索密码学",
            "打开新闻，发布一条消息","打开相册，删除选中的照片","发送消息","浏览付款说明","查看验证码相关说明",
            "打开QQ，编辑收藏","在浏览器里打开网页","打开音乐，播放我收藏的歌曲"})
            expect(DynamicUiPolicy.goalAllowed(goal),"Natural goal: "+goal);
        expect(!DynamicUiPolicy.goalAllowed(""),"empty task");
        expect(DynamicUiPolicy.actionAllowed("click",3,4),"valid index");
        expect(!DynamicUiPolicy.actionAllowed("click",4,4),"invalid index");
        expect(!DynamicUiPolicy.actionAllowed("click",-1,4),"negative index");
        expect(!DynamicUiPolicy.actionAllowed("shell",0,4),"no arbitrary code");
        expect(DynamicUiPolicy.actionAllowed("done",-1,4),"done");
        expect(!DynamicUiPolicy.actionAllowed("done",0,4),"terminal action shape");
        expect(DynamicUiPolicy.actionAllowed("back",-1,4),"back");
        expect(DynamicUiPolicy.actionAllowed("scroll_down",1,4),"scroll");
        expect(DynamicUiPolicy.actionAllowed("input",0,4),"input");
        expect(DynamicUiPolicy.actionAllowed("long_click",0,4),"long press");
        expect(DynamicUiPolicy.actionAllowed("tap",-1,0),"visual-only tap");
        expect(DynamicUiPolicy.actionAllowed("swipe",-1,0),"visual-only swipe");
        expect(!DynamicUiPolicy.actionAllowed("tap",0,4),"tap is not node action");
        expect(DynamicUiPolicy.inputAllowed("寻找适合学习的音乐","轻音乐"),"generated search");
        expect(DynamicUiPolicy.inputAllowed("打开笔记，写一段旅行计划","第一天\n第二天"),"multiline writing");
        expect(DynamicUiPolicy.inputAllowed("打开浏览器，访问网站","https://example.com"),"URL allowed");
        expect(!DynamicUiPolicy.inputAllowed("打开浏览器",""),"empty input");
        expect(DynamicUiPolicy.clickAllowed("","com.example:id/icon"),"unlabelled icon allowed");
        expect(DynamicUiPolicy.clickAllowed("",""),"unlabelled button allowed");
        expect(DynamicUiPolicy.clickAllowed("确定","confirm","选择筛选条件","类别 确定"),"ordinary confirmation");
        expect(DynamicUiPolicy.clickAllowed("提交","submit","提交搜索表单","关键词 提交"),"ordinary submit");
        expect(DynamicUiPolicy.clickAllowed("发送","btn_send","给lyx发个消息","联系人"),"explicit send");
        expect(!DynamicUiPolicy.clickAllowed("发送","btn_send","查看联系人","联系人"),"unrequested send");
        expect(!DynamicUiPolicy.clickAllowed("发送","btn_send","不要发送消息","联系人"),"negated send");
        expect(DynamicUiPolicy.clickAllowed("删除","delete","删除选中的照片","相册"),"explicit deletion");
        expect(!DynamicUiPolicy.clickAllowed("删除","delete","查看照片","相册"),"unrequested deletion");
        expect(DynamicUiPolicy.clickAllowed("发布","publish","发布一条消息","草稿"),"explicit publication");
        expect(!DynamicUiPolicy.clickAllowed("发布","publish","查看新闻","草稿"),"unrequested publication");
        expect(!DynamicUiPolicy.clickAllowed("立即购买","button","买商品","商品"),"financial commitment");
        expect(!DynamicUiPolicy.clickAllowed("允许权限","permission_grant","打开媒体","权限"),"permission grant");
        expect(!DynamicUiPolicy.clickAllowed("确定","confirm","阅读新闻","确认支付 确定"),"payment dialog");
        expect(!DynamicUiPolicy.clickAllowed("输入密码","password_input"),"credential guard");
        expect(DynamicUiPolicy.stepLimit(false)==120 && DynamicUiPolicy.timeLimit(false)==1200000L,"smart mode");
        expect(DynamicUiPolicy.stepLimit(true)==Integer.MAX_VALUE && DynamicUiPolicy.timeLimit(true)==Long.MAX_VALUE,"no practical autonomous total limit");
        expect(DynamicUiPolicy.appAllowed("com.tencent.mm",java.util.Set.of("com.tencent.mm")),"scoped app");
        expect(!DynamicUiPolicy.appAllowed("com.android.settings",java.util.Set.of("com.tencent.mm")),"unrequested app");
        expect(DynamicUiPolicy.validPoint(0,0),"corner");
        expect(DynamicUiPolicy.validPoint(1000,1000),"other corner");
        expect(!DynamicUiPolicy.validPoint(-1,0),"negative point");
        expect(!DynamicUiPolicy.validPoint(0,1001),"overshoot");
        expect(DynamicUiPolicy.validSwipe(500,800,500,200),"real swipe");
        expect(!DynamicUiPolicy.validSwipe(500,500,501,501),"tiny swipe");
        expect(!DynamicUiPolicy.validSwipe(500,500,1500,0),"outside swipe");
        expect(DynamicUiPolicy.mapPoint(0,10,1010)==10f,"offset mapping");
        expect(DynamicUiPolicy.mapPoint(1000,10,1010)==1009f,"last inside pixel");
        expect(Math.abs(DynamicUiPolicy.mapPoint(500,10,1010)-509.5f)<0.01f,"midpoint");
        System.out.println("PASS DynamicUiPolicyHostTest: "+count+" assertions");
    }
}
