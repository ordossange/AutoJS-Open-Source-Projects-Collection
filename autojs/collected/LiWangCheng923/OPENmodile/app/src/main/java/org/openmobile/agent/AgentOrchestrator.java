/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent;
import java.util.*;
public final class AgentOrchestrator {
    public enum Phase { READY, OBSERVING, DISPATCHING, VERIFYING, RECOVERING, PAUSED, COMPLETED, FAILED, UNKNOWN, CANCELLED }
    public enum Action { OPEN, READ, SCROLL }
    public static final class Step {
        public final Action action; public final String pkg;
        public Step(Action action,String pkg){this.action=Objects.requireNonNull(action);this.pkg=Objects.requireNonNull(pkg);}
    }
    private final List<Step> steps;
    private final Set<String> allowed;
    private final boolean autonomous;
    private int index,retries,recoveries;
    private Phase phase=Phase.READY;
    public AgentOrchestrator(List<Step> steps, Set<String> allowed, boolean autonomous){
        if(steps.isEmpty()||steps.size()>6)throw new IllegalArgumentException("step limit");
        this.steps=List.copyOf(steps);this.allowed=Set.copyOf(allowed);this.autonomous=autonomous;
        for(Step s:steps)if(!SafetyPolicy.allowed(s,allowed))throw new IllegalArgumentException("unauthorized step");
    }
    public Phase phase(){return phase;}
    public int completed(){return index;}
    public int recoveries(){return recoveries;}
    public Step current(){return index<steps.size()?steps.get(index):null;}
    private void expect(Phase p){if(phase!=p)throw new IllegalStateException(phase+" expected "+p);}
    public void observe(){expect(Phase.READY);phase=Phase.OBSERVING;}
    public void dispatch(String foreground){
        expect(Phase.OBSERVING);
        if(!SafetyPolicy.allowed(current(),allowed) ||
           (current().action!=Action.OPEN&&!current().pkg.equals(foreground))){
            phase=Phase.PAUSED;return;
        }
        phase=Phase.DISPATCHING;
    }
    public void acknowledged(){expect(Phase.DISPATCHING);phase=Phase.VERIFYING;}
    public void verified(){
        expect(Phase.VERIFYING);index++;retries=0;
        phase=index==steps.size()?Phase.COMPLETED:Phase.READY;
    }
    public void notDispatched(){
        if(phase!=Phase.DISPATCHING&&phase!=Phase.OBSERVING)throw new IllegalStateException("not pending");
        if(autonomous&&retries<1){retries++;recoveries++;phase=Phase.RECOVERING;}
        else phase=Phase.FAILED;
    }
    public void reobserve(){expect(Phase.RECOVERING);phase=Phase.OBSERVING;}
    public void unknown(){if(phase!=Phase.DISPATCHING&&phase!=Phase.VERIFYING)throw new IllegalStateException("not pending");phase=Phase.UNKNOWN;}
    public void pause(){
        if(phase==Phase.COMPLETED||phase==Phase.CANCELLED||phase==Phase.UNKNOWN||phase==Phase.FAILED)return;
        phase=(phase==Phase.DISPATCHING||phase==Phase.VERIFYING)&&current().action==Action.SCROLL?Phase.UNKNOWN:Phase.PAUSED;
    }
    public void cancel(){if(phase!=Phase.COMPLETED)phase=Phase.CANCELLED;}
}
