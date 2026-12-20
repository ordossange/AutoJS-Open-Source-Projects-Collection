/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.*;

/** Ordered goal milestones, separate from foreground visits and action acknowledgements. */
public final class GoalLedger {
    public static final class Stage {
        public final String pkg, goal;
        public Stage(String pkg, String goal) { this.pkg=pkg; this.goal=goal; }
    }
    private final List<String> route;
    private final List<Stage> stages = new ArrayList<>();
    private final List<String> evidence = new ArrayList<>();
    private final Set<String> observedProofs = new HashSet<>();
    private int cursor, replans;
    private String verifiedInput;
    public GoalLedger(List<String> route) {
        if (route==null || route.isEmpty()) throw new IllegalArgumentException("route");
        this.route = collapse(route);
    }
    private static List<String> collapse(List<String> xs) {
        List<String> result = new ArrayList<>();
        for(String x:xs) if(result.isEmpty() || !Objects.equals(result.get(result.size()-1),x)) result.add(x);
        return result;
    }
    public boolean planned() { return !stages.isEmpty(); }
    public boolean complete() { return planned() && cursor == stages.size(); }
    public Stage current() { return complete() || !planned() ? null : stages.get(cursor); }
    public int count() { return stages.size(); }
    public int completed() { return cursor; }
    public boolean install(List<Stage> proposed, boolean recovery) {
        if(proposed==null || proposed.isEmpty() || proposed.size()+cursor>20 || complete()) return false;
        if(planned() && (!recovery || replans>=3)) return false;
        List<String> packages=new ArrayList<>(), goals=new ArrayList<>();
        for(Stage s:proposed) {
            if(s==null || !route.contains(s.pkg) || s.goal==null || s.goal.trim().isEmpty() || s.goal.length()>300) return false;
            packages.add(s.pkg);
            if(goals.contains(s.pkg+"\n"+s.goal.trim())) return false;
            goals.add(s.pkg+"\n"+s.goal.trim());
        }
        List<String> expected=route;
        if(planned()) {
            expected=new ArrayList<>();
            for(int i=cursor;i<stages.size();i++) expected.add(stages.get(i).pkg);
            expected=collapse(expected);
        }
        if(!collapse(packages).equals(expected)) return false;
        if(planned()) { stages.subList(cursor, stages.size()).clear(); replans++; }
        stages.addAll(proposed);
        verifiedInput=null;
        return true;
    }
    public boolean allowsSwitch(String pkg) {
        return current()!=null && Objects.equals(current().pkg,pkg);
    }
    public void verifiedInput(String pkg, String value) {
        if(current()!=null && Objects.equals(current().pkg,pkg) && value!=null && !value.isEmpty())
            verifiedInput=value.length()>500?value.substring(0,500)+" [truncated]":value;
    }
    // Actual observed text or exact locally verified input, not a model's claim or accepted tap.
    public boolean checkpoint(String pkg, List<String> visibleText, boolean useInput, String claim) {
        if(current()==null || !Objects.equals(current().pkg,pkg) || claim==null ||
            claim.trim().isEmpty() || claim.length()>500 || visibleText==null || visibleText.size()>4 ||
            (useInput && verifiedInput==null)) return false;
        List<String> actual=new ArrayList<>();
        for(String s:visibleText) {
            if(s==null || s.trim().isEmpty() || s.length()>300) return false;
            actual.add(s);
        }
        if(actual.isEmpty() && !useInput) return false;
        // Identical text evidence from the same app cannot satisfy unlimited milestones.
        // A newly locally verified input remains eligible because it belongs to this stage.
        if(!useInput) {
            List<String> canonical=new ArrayList<>(actual);
            Collections.sort(canonical);
            String key=DynamicExecutionState.fingerprint(pkg,canonical);
            if(!observedProofs.add(key)) return false;
        }
        String proof=String.join(" / ",actual)+(useInput?" [local exact input verified: "+verifiedInput+"]":"");
        evidence.add("Stage "+(cursor+1)+" observed: "+proof+" | planner interpretation: "+claim);
        cursor++;
        verifiedInput=null;
        return true;
    }
    public String reviewEvidence() {
        return String.join("\n", evidence);
    }
    public String progress() {
        if(!planned()) return "No milestone plan yet";
        StringBuilder b=new StringBuilder();
        for(int i=0;i<stages.size();i++) {
            Stage s=stages.get(i);
            b.append(i+1).append(". ").append(i<cursor?"[evidence recorded] ":i==cursor?"[current] ":"[pending] ")
                .append(s.pkg).append(": ").append(s.goal).append('\n');
        }
        for(int i=Math.max(0,evidence.size()-4);i<evidence.size();i++) b.append(evidence.get(i)).append('\n');
        return b.toString();
    }
}
