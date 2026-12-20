package org.openmobile.agent;
import java.util.*;
public final class CrossAppSessionHostTest {
    private static int count;
    private static void check(boolean value,String label) { count++; if(!value) throw new AssertionError(label); }
    public static void main(String[] args) {
        CrossAppSession s=new CrossAppSession(Arrays.asList("browser","qq","notes","browser"));
        check(s.allows("browser") && s.allows("qq") && s.allows("notes"),"scope");
        check(!s.allows("unknown"),"out of scope");
        check(!s.routeVisited() && s.nextRequired().equals("browser"),"first required");
        check(!s.remember("browser","forecast"),"no memory before verified arrival");
        check(s.arrived("browser"),"first verified");
        check(!s.routeVisited() && s.nextRequired().equals("qq"),"no early done");
        check(s.remember("browser","Denver forecast 8°C"),"store observed fact");
        check(!s.remember("browser","Denver forecast 8°C"),"dedupe");
        check(!s.remember("unknown","other"),"unknown memory source");
        check(!s.remember("browser","  "),"no blank memory");
        check(s.arrived("qq"),"second verified");
        check(s.memory().contains("Denver forecast 8°C"),"fact persists");
        check(s.remember("qq","message submitted; delivery unknown"),"retain effect evidence");
        check(s.nextRequired().equals("notes"),"third required");
        check(s.arrived("browser"),"revisit allowed");
        check(s.nextRequired().equals("notes"),"revisit cannot advance wrong stage");
        check(s.arrived("notes"),"third verified");
        check(!s.routeVisited() && s.nextRequired().equals("browser"),"return required");
        check(!s.arrived("unknown"),"unexpected app rejected");
        check(s.arrived("browser"),"return verified");
        check(s.routeVisited() && s.nextRequired().isEmpty(),"route exhausted");
        check(s.memory().contains("message submitted") && s.memory().contains("forecast"),"cross-app memory retained");
        check(s.progress().contains("confirmed 4/4"),"progress accurate");
        CrossAppSession adjacent=new CrossAppSession(Arrays.asList("qq","qq","notes"));
        adjacent.arrived("qq");
        check(adjacent.nextRequired().equals("notes"),"adjacent duplicate collapsed");
        adjacent.arrived("notes");
        check(adjacent.routeVisited(),"adjacent sequence complete");
        check(adjacent.memory().isEmpty(),"new task has no prior memory");
        CrossAppSession order=new CrossAppSession(Arrays.asList("a","b","c"));
        order.arrived("a");order.arrived("c");
        check(!order.routeVisited() && order.nextRequired().equals("b"),"cannot skip required app");
        order.arrived("b");order.arrived("c");
        check(order.routeVisited(),"order eventually fulfilled");
        for(int i=0;i<30;i++) order.remember("a","fact "+i+"x".repeat(2800));
        check(order.memory().length()<=16000,"bounded in-memory context");
        check(order.memory().contains("fact 29"),"latest fact retained");
        check(!order.memory().contains("fact 0x"),"old memory evicted");
        System.out.println("PASS CrossAppSessionHostTest: "+count+" assertions");
    }
}
