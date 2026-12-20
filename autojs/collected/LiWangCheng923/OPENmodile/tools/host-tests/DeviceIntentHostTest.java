package org.openmobile.agent;

import java.util.List;

public final class DeviceIntentHostTest {
    private static int checks;
    private static void expect(boolean value, String label) {
        checks++;
        if (!value) throw new AssertionError(label);
    }
    public static void main(String[] args) {
        String[] commands = {
            "打开微信", "请帮我打开 QQ", "启动相册", "进入QQ",
            "打开微信，给小明发送“你好！今天怎么样？”",
            "打开微信给小明发条消息：你好", "打开qq给lyx发个消息", "给lyx发个消息", "在QQ给lyx(11.28)发个消息", "在微信给小明发消息",
            "用微信给小明发送“你好”", "给小明回复“收到”",
            "打开 QQ，然后点击“搜索”，然后输入“天气”", "回复当前聊天", "停止任务",
            "Open QQ", "Please open QQ, say hi to Alex", "恢复任务", "在QQ搜索联系人", "用微信查找小明", "打开QQ搜索lyx",
            "打开QQ，给小明发送：你知道如何打开应用吗？", "在QQ收藏消息", "点击右上角图标", "向下滚动", "查看当前界面", "手机操作：在应用中完成任务", "QQ里找联系人", "切换到音乐", "先打开QQ再打开微信", "先在QQ里查找联系人再用微信发消息", "首先打开浏览器然后打开笔记"
        };
        for (String s: commands) expect(DeviceIntent.isCommand(s), "Command: "+s);
        String[] questions = {
            "如何打开微信？", "解释怎么打开QQ", "打开微信有什么用？",
            "请不要打开QQ", "不要发送消息", "请写一条打开QQ的示例",
            "“打开微信”是什么意思", "打开QQ，然后不要发送消息",
            "how to open QQ", "open QQ, do not send", "你好", "发条消息应该怎么写"
        };
        for (String s: questions) expect(!DeviceIntent.isCommand(s), "Chat: "+s);
        expect(DeviceIntent.clauses("打开微信，然后点击“搜索”，然后输入“天气，然后晴天”")
            .equals(List.of("打开微信","点击“搜索”","输入“天气，然后晴天”")), "Quoted delimiter");
        expect(DeviceIntent.clauses("打开微信，给小明发送“你好吗，然后回家”").size()==2, "Message literal stays whole");
        expect(DeviceIntent.clauses("打开微信，输入“未闭合").isEmpty(), "Unclosed literal");
        expect("天气".equals(DeviceIntent.literal("“天气”")), "Chinese quote");
        expect("Hello".equals(DeviceIntent.literal("\"Hello\"")), "ASCII quote");
        expect(DeviceIntent.literal("weather")==null, "Reject unquoted click/text");
        expect(DeviceIntent.literal("“”")==null, "Reject empty literal");
        expect(DeviceIntent.literal("“"+"x".repeat(501)+"”")==null, "Bound literal");
        expect(DeviceIntent.clauses("先打开QQ搜索lyx再打开微信").equals(List.of("打开QQ搜索lyx","打开微信")), "Unpunctuated app transition");
        expect(DeviceIntent.clauses("打开QQ然后打开微信再返回QQ").equals(List.of("打开QQ","打开微信","返回QQ")), "Repeated app return");
        expect(DeviceIntent.clauses("打开QQ，发送“再打开微信”").size()==2, "Quoted transition remains payload");
        System.out.println("PASS DeviceIntentHostTest: " + checks + " assertions");
    }
}
