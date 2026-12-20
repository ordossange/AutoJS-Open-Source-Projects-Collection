/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.Arrays;

public final class DynamicExecutionStateHostTest {
    private static int checks;
    private static void check(boolean ok) { if (!ok) throw new AssertionError("check " + (checks+1)); checks++; }
    public static void main(String[] args) {
        String a = DynamicExecutionState.fingerprint("a", Arrays.asList("1","23"));
        String b = DynamicExecutionState.fingerprint("a", Arrays.asList("12","3"));
        check(!a.equals(b));
        check(a.equals(DynamicExecutionState.fingerprint("a", Arrays.asList("1","23"))));
        check(!a.equals(DynamicExecutionState.fingerprint("b", Arrays.asList("1","23"))));
        DynamicExecutionState s = new DynamicExecutionState();
        check(s.observe(a));
        check(s.allow(a,"click","target"));
        check(s.allow(a,"click","target"));
        check(!s.allow(a,"click","target"));
        check(s.allow(a,"scroll","target"));
        check(s.allow(b,"click","target"));
        for(int i=0;i<7;i++) s.outcome(false);
        check(s.stalls()==7); check(s.observe(b));
        s.outcome(true); check(s.stalls()==0); check(s.transitions()==1);
        for(int i=0;i<8;i++) s.outcome(false);
        check(!s.observe(a));
        DynamicExecutionState loop = new DynamicExecutionState();
        for(int i=0;i<14;i++){check(loop.observe(a)); check(loop.observe(b)); loop.outcome(true);}
        check(!loop.observe(a)); check(loop.observations()==29);
        check(DynamicExecutionState.effectHint("发送",""));
        check(DynamicExecutionState.effectHint("","pkg:id/btn_send"));
        check(DynamicExecutionState.effectHint("分享",""));
        check(!DynamicExecutionState.effectHint("搜索","search"));
        System.out.println("DynamicExecutionStateHostTest: "+checks+" assertions passed");
    }
}
