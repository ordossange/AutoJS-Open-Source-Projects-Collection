package org.openmobile.agent;
import java.util.*;
public final class VoiceToolsHostTest {
    private static int passed;
    static void check(boolean ok,String label) {
        if(!ok) throw new AssertionError(label);
        passed++; System.out.println("PASS "+label);
    }
    public static void main(String[] args) {
        List<String> chunks=new ArrayList<>();
        SpeechChunks s=new SpeechChunks(chunks::add);
        s.feed("你好");check(chunks.isEmpty(),"no premature sentence");
        s.feed("！第二");check(chunks.equals(List.of("你好！")),"sentence dispatched before completion");
        s.feed("句。最后");check(chunks.size()==2 && chunks.get(1).equals("第二句。"),"fragmented text");
        s.finish();check(chunks.get(2).equals("最后"),"flush remainder");
        s.finish();check(chunks.size()==3,"no duplicate empty flush");
        List<String> longText=new ArrayList<>();
        SpeechChunks bounded=new SpeechChunks(longText::add);
        bounded.feed("字".repeat(361));bounded.finish();
        check(longText.stream().mapToInt(String::length).sum()==361,"long text conserved");
        check(longText.stream().allMatch(x->x.length()<=180),"bounded sentence chunks");
        check(FunctionToolGate.allowedName("local_time",false),"local time registered");
        check(!FunctionToolGate.allowedName("search_web",false),"disabled search rejected");
        check(!FunctionToolGate.allowedName("send_message",true),"unregistered action rejected");
        check(FunctionToolGate.validSearch("天气","天气",true),"approved exact search");
        check(!FunctionToolGate.validSearch("secret","天气",true),"changed query rejected");
        check(!FunctionToolGate.validSearch("天气","天气",false),"unauthorized search rejected");
        check(!FunctionToolGate.validSearch("a\nb","a\nb",true),"multiline query rejected");
        check(!FunctionToolGate.validSearch("x".repeat(1001),"x".repeat(1001),true),"oversized query rejected");
        System.out.println("TOTAL "+passed+" host assertions");
    }
}
