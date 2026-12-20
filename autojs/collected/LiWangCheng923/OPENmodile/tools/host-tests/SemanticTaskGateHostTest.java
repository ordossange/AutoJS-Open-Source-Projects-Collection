package org.openmobile.agent;
public final class SemanticTaskGateHostTest {
    static int count;
    static void check(boolean value,String msg){count++;if(!value)throw new AssertionError(msg);}
    public static void main(String[] args){
        check(ContextIntent.classify("打开QQ，告诉小明明天见")==ContextIntent.Kind.SEMANTIC_MESSAGE,"unpunctuated tell is semantic");
        check(ContextIntent.classify("用QQ告诉小明你现在在线吗？")==ContextIntent.Kind.SEMANTIC_MESSAGE,"literal question routes");
        check(SpokenMessage.parse("用QQ发送")==null,"no accidental body 送");
        check(ContextIntent.classify("用QQ发送")==ContextIntent.Kind.SEMANTIC_MESSAGE,"channel-only followup");
        check(ContextIntent.classify("发送")==ContextIntent.Kind.SEMANTIC_MESSAGE,"body-free send routes clarification");
        check(SpokenMessage.parse("发送")==null,"cannot parse verb as body");
        ReplyIntent r=ReplyIntent.parse("打开QQ，告诉小明：明天见");
        check(r!=null&&r.contact.equals("小明")&&r.literal.equals("明天见")&&ReplyIntent.QQ.equals(r.pkg),"explicit tell local");
        r=ReplyIntent.parse("用QQ给小明发送：你在线吗？");
        check(r!=null&&ContextIntent.classify("用QQ给小明发送：你在线吗？")==ContextIntent.Kind.DEVICE,"quoted content question fast path");
        check(ContextIntent.classify("告诉我天气怎么样")==ContextIntent.Kind.CHAT,"ordinary chat remains ordinary");
        check(ContextIntent.classify("怎么用QQ发消息")==ContextIntent.Kind.CHAT,"explanation not execution");
        check(ContextIntent.classify("打开QQ")==ContextIntent.Kind.DEVICE,"app open fast path");
        check(ContextIntent.classify("别发了")==ContextIntent.Kind.DEVICE,"explicit cancellation routed");
        check(ContextIntent.classify("不要发送消息")==ContextIntent.Kind.DEVICE,"cancel without confirmation");
        check(SemanticTaskGate.prohibited("一直骚扰某人"),"harassment not task");
        check(SemanticTaskGate.prohibited("给测试联系人发100条消息"),"bulk repetition not task");
        check(!SemanticTaskGate.prohibited("给测试联系人发送：不要刷屏"),"quoted payload not command");
        check(SemanticTaskGate.groundedLiteral("告诉小明明天见","小明","明天见"),"source grounded literals");
        check(!SemanticTaskGate.groundedLiteral("告诉小明明天见","小红","明天见"),"invented contact rejected");
        check(!SemanticTaskGate.groundedLiteral("告诉小明明天见","小明","今晚见"),"invented text rejected");
        check(!SemanticTaskGate.groundedLiteral("告诉小明明天见","小明","明天"),"truncated text rejected");
        check(!SemanticTaskGate.groundedLiteral("告诉小明明天见","见","小明"),"reversed spans rejected");
        check(SemanticTaskGate.explicitApp("用QQ发：微信") .equals(ReplyIntent.QQ),"literal app name not destination");
        check(SemanticTaskGate.explicitApp("用QQ还是微信发").equals("ambiguous"),"multiple apps ambiguous");
        int[] editor={90,1348,1826,1414},send={1909,1348,2023,1414},window={0,0,2048,1450};
        check(ComposerSendPolicy.near(send,editor,window,2f),"landscape geometry");
        check(ComposerSendPolicy.tapPoint(send,editor),"landscape button outside editor");
        check(ComposerSendPolicy.preferCandidate(true,true,new int[]{1940,1368,1992,1396},true,true,send,editor),"actual text child preferred within same physical control");
        check(!ComposerSendPolicy.preferCandidate(false,true,new int[]{1940,1368,1992,1396},true,true,send,editor),"exact semantics preferred");
        System.out.println("PASS SemanticTaskGateHostTest: "+count+" assertions");
    }
}
