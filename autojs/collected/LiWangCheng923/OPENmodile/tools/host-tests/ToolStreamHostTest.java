package org.openmobile.agent;
import java.util.*;
public final class ToolStreamHostTest {
    static int passed;
    static void check(boolean x,String label){if(!x)throw new AssertionError(label);passed++;System.out.println("PASS "+label);}
    static void rejects(Runnable r,String label){try{r.run();}catch(IllegalArgumentException e){check(true,label);return;}throw new AssertionError(label);}
    public static void main(String[] args){
        List<String> out=new ArrayList<>();
        ToolStream s=new ToolStream(Set.of("qq","video"),true,true,x->out.add(x.action+":"+x.pkg));
        s.feed("OP"); check(out.isEmpty(),"partial frame not dispatched");
        s.feed("EN\tqq\nRE");check(out.equals(List.of("OPEN:qq")),"first action dispatched before full response");
        s.feed("AD\tqq\nOPEN\tvideo\n");check(out.size()==3,"ordered frames");
        s.feed("SCROLL\tvideo\nDONE");s.finish();check(out.size()==4,"valid stream completes");
        rejects(()->new ToolStream(Set.of("qq"),true,true,x->{}).feed("OPEN\tother\n"),"reject unapproved package");
        rejects(()->new ToolStream(Set.of("qq"),true,true,x->{}).feed("SEND\tqq\n"),"reject unknown action");
        rejects(()->new ToolStream(Set.of("qq"),false,true,x->{}).feed("OPEN\tqq\nREAD\tqq\n"),"reject unapproved read");
        rejects(()->new ToolStream(Set.of("qq"),true,true,x->{}).feed("READ\tqq\n"),"reject action before open");
        rejects(()->new ToolStream(Set.of("qq"),true,true,x->{}).feed("OPEN\tqq\nSCROLL\tqq\nSCROLL\tqq\n"),"reject repeated scroll");
        rejects(()->{ToolStream t=new ToolStream(Set.of("qq"),true,true,x->{});t.feed("OPEN\tqq");t.finish();},"reject unterminated action");
        rejects(()->{ToolStream t=new ToolStream(Set.of("qq"),true,true,x->{});t.feed("OPEN\tqq\n");t.finish();},"reject missing DONE");
        rejects(()->new ToolStream(Set.of("qq"),true,true,x->{}).feed("OPEN\tqq\nDONE\nOPEN\tqq\n"),"reject commands after DONE");
        rejects(()->new ToolStream(Set.of("qq"),true,true,x->{}).feed("x".repeat(400)),"reject long frame");
        System.out.println("TOTAL "+passed+" host assertions");
    }
}
