package org.openmobile.agent;
import java.util.Arrays;
public final class CoreBenchmark {
    private static volatile int sink;
    private static final String TEXT="你好！这是流式回复。继续执行。这里是另一段文字，最后结束。";
    private static void speech() {
        SpeechChunks c=new SpeechChunks(s->sink+=s.length());
        c.feed(TEXT.substring(0,8));c.feed(TEXT.substring(8));c.finish();
    }
    private static void gate() {
        if (FunctionToolGate.validSearch("test query","test query",true))sink++;
        if (!FunctionToolGate.allowedName("send_message",true))sink++;
    }
    private static void bench(String name,Runnable action){
        final int warm=10000,n=10000;
        for(int i=0;i<warm;i++)action.run();
        long[] times=new long[n];
        for(int i=0;i<n;i++){long t=System.nanoTime();action.run();times[i]=System.nanoTime()-t;}
        Arrays.sort(times);
        System.out.printf(java.util.Locale.ROOT,"%s,n=%d,warmup=%d,p50_ns=%d,p95_ns=%d%n",name,n,warm,times[(int)Math.ceil(n*.5)-1],times[(int)Math.ceil(n*.95)-1]);
    }
    public static void main(String[] args){bench("SpeechChunks",CoreBenchmark::speech);bench("FunctionToolGate",CoreBenchmark::gate);System.out.println("checksum="+sink);}
}
