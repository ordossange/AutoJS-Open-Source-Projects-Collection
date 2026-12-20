/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

public final class PlanningRecoveryHostTest {
    private static int checks;
    private static void check(boolean v){if(!v)throw new AssertionError("assertion "+(checks+1));checks++;}
    private static Exception http(int code){return new IllegalStateException("HTTP "+code+" · test");}
    public static void main(String[] args) {
        for (int c:new int[]{408,500,502,503,504}) check(PlanningRetryBudget.transientFailure(http(c)));
        for (int c:new int[]{400,401,403,404,415,422,429,501}) check(!PlanningRetryBudget.transientFailure(http(c)));
        check(!PlanningRetryBudget.transientFailure(new RuntimeException("HTTP 5030 error")));
        check(!PlanningRetryBudget.transientFailure(null));
        PlanningRetryBudget retry=new PlanningRetryBudget();
        check(!retry.permit(http(401)));
        check(retry.permit(new java.io.IOException("offline")));
        check(!retry.permit(http(502))); // not a consecutive retry
        retry.successfulResponse();
        check(retry.permit(http(503)));
        retry.successfulResponse();
        check(!retry.permit(http(504))); // task cap
        check(retry.count()==2);
        DynamicExecutionState state=new DynamicExecutionState();
        for(int i=0;i<14;i++) check(state.observe("screen"));
        check(!state.observe("screen"));
        check(state.allow("screen","click","known")); check(state.allow("screen","click","known"));
        check(!state.allow("screen","click","known"));
        check(state.allow("screen","click","unknown"));state.suppress("screen","click","unknown");
        state.stageBoundary();
        check(state.stalls()==0);
        check(state.observe("screen"));
        check(state.allow("screen","click","known")); // valid next milestone
        check(!state.allow("screen","click","unknown")); // never clear uncertain result
        check(state.allow("other","click","unknown")); // different observation
        check(state.transitions()==1);
        GoalLedger goals=new GoalLedger(java.util.Arrays.asList("app"));
        check(goals.install(java.util.Arrays.asList(new GoalLedger.Stage("app","one"),
            new GoalLedger.Stage("app","two")),false));
        check(goals.checkpoint("app",java.util.Arrays.asList("visible A","visible B"),false,"first"));
        check(!goals.checkpoint("app",java.util.Arrays.asList("visible B","visible A"),false,"unrelated second"));
        check(goals.checkpoint("app",java.util.Arrays.asList("visible C"),false,"second"));
        check(goals.complete());
        System.out.println("PlanningRecoveryHostTest: "+checks+" assertions passed");
    }
}
