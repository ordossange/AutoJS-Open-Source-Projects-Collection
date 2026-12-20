package org.openmobile.agent;
import java.util.*;
public final class AgentRecoveryHostTest {
    static int n;
    static void check(boolean b,String label){if(!b)throw new AssertionError(label);n++;System.out.println("PASS "+label);}
    static SemanticMatcher.Candidate c(String id,String label,String type,boolean enabled,boolean scroll){
        return new SemanticMatcher.Candidate(id,label,type,enabled,scroll);
    }
    public static void main(String[] args){
        var a=c("feed","Feed","List",true,true);
        var b=c("other","Other","List",true,true);
        check(SemanticMatcher.select(List.of(a,b),null)==-1,"ambiguous nodes rejected");
        check(SemanticMatcher.select(List.of(b,a),a)==1,"relocated known control");
        check(SemanticMatcher.select(List.of(c("feed","Feed","List",false,true),b),null)==1,"disabled control excluded");
        check(SemanticMatcher.select(List.of(c("x","x","Text",true,false)),null)==-1,"non-scrollable excluded");
        check(SemanticMatcher.select(List.of(a,a),a)==-1,"duplicate identity rejected");
        check(RecoveryEngine.decide(RecoveryEngine.Outcome.NOT_DISPATCHED,true,0,true)==RecoveryEngine.Decision.REOBSERVE,"bounded safe re-observation");
        check(RecoveryEngine.decide(RecoveryEngine.Outcome.NOT_DISPATCHED,true,1,true)==RecoveryEngine.Decision.STOP,"retry budget exhausted");
        check(RecoveryEngine.decide(RecoveryEngine.Outcome.UNKNOWN,true,0,true)==RecoveryEngine.Decision.STOP,"unknown result never replayed");
        check(RecoveryEngine.decide(RecoveryEngine.Outcome.DENIED,true,0,true)==RecoveryEngine.Decision.STOP,"denial never retried");
        check(RecoveryEngine.decide(RecoveryEngine.Outcome.NOT_DISPATCHED,false,0,true)==RecoveryEngine.Decision.STOP,"smart mode no autonomous retry");
        check(RecoveryEngine.decide(RecoveryEngine.Outcome.ACKNOWLEDGED,true,0,true)==RecoveryEngine.Decision.OBSERVE,"acknowledgment requires observation");
        System.out.println("TOTAL "+n+" host assertions");
    }
}
