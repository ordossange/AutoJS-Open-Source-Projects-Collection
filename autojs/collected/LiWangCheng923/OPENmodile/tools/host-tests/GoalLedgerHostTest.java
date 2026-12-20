/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.*;
public final class GoalLedgerHostTest {
    private static int count;
    private static void check(boolean value) { if(!value)throw new AssertionError("assertion "+(count+1)); count++; }
    private static GoalLedger.Stage stage(String pkg,String goal){return new GoalLedger.Stage(pkg,goal);}
    private static List<GoalLedger.Stage> plan(GoalLedger.Stage... a){return Arrays.asList(a);}
    private static List<String> text(String... a){return Arrays.asList(a);}
    public static void main(String[] args){
        GoalLedger g=new GoalLedger(text("browser","notes"));
        check(!g.complete());check(!g.planned());check(!g.allowsSwitch("browser"));
        check(!g.install(plan(stage("notes","record"),stage("browser","find")),false));
        check(!g.install(plan(stage("browser","find"),stage("other","record")),false));
        check(!g.install(plan(stage("browser","find")),false));
        check(!g.install(plan(stage("browser","find"),stage("browser","find"),stage("notes","record")),false));
        check(g.install(plan(stage("browser","find weather"),stage("notes","write weather")),false));
        check(g.planned());check(g.count()==2);check(g.completed()==0);
        check(g.allowsSwitch("browser"));check(!g.allowsSwitch("notes"));
        check(!g.checkpoint("notes",text("20 degrees"),false,"wrong app"));
        check(!g.checkpoint("browser",text(),false,"no evidence"));
        check(!g.checkpoint("browser",text(),true,"invented input"));
        check(!g.checkpoint("browser",text(""),false,"empty evidence"));
        check(g.checkpoint("browser",text("Weather: 20 degrees"),false,"found forecast"));
        check(g.completed()==1);check(!g.complete());check(g.allowsSwitch("notes"));
        check(!g.install(plan(stage("notes","replace")),false));
        check(!g.install(plan(stage("browser","restart"),stage("notes","replace")),true));
        check(g.install(plan(stage("notes","write title"),stage("notes","write body")),true));
        check(g.count()==3);check(g.completed()==1);
        g.verifiedInput("browser","wrong app");
        check(!g.checkpoint("notes",text(),true,"wrong-stage input"));
        g.verifiedInput("notes","actual entered text");
        check(g.checkpoint("notes",text(),true,"entered title"));
        check(!g.checkpoint("notes",text(),true,"cannot reuse prior input"));
        g.verifiedInput("notes","actual entered text");
        check(g.checkpoint("notes",text("Saved"),true,"body entered and save indication"));
        check(g.complete());check(!g.allowsSwitch("notes"));check(!g.install(plan(stage("notes","extra")),true));
        check(g.progress().contains("Weather: 20 degrees"));
        check(g.reviewEvidence().contains("actual entered text"));
        GoalLedger h=new GoalLedger(text("browser"));
        check(h.install(plan(stage("browser","one")),false));
        for(int i=0;i<3;i++)check(h.install(plan(stage("browser","rev "+i)),true));
        check(!h.install(plan(stage("browser","four")),true));
        DynamicExecutionState e=new DynamicExecutionState();
        check(e.allow("state","click","node"));e.suppress("state","click","node");
        check(!e.allow("state","click","node"));check(e.allow("newstate","click","node"));
        System.out.println("GoalLedgerHostTest: "+count+" assertions passed");
    }
}
