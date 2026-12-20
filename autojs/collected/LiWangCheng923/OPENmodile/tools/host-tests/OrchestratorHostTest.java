package org.openmobile.agent;
import java.util.*;
import static org.openmobile.agent.AgentOrchestrator.*;
public final class OrchestratorHostTest {
 static int n;
 static final String QQ="com.tencent.mobileqq", VIDEO="com.ss.android.ugc.aweme";
 static void check(boolean b,String label){if(!b)throw new AssertionError(label);n++;System.out.println("PASS "+label);}
 static AgentOrchestrator machine(Action a){return new AgentOrchestrator(List.of(new Step(a,QQ)),Set.of(QQ),true);}
 static void rejected(Runnable r,String label){try{r.run();}catch(IllegalArgumentException|IllegalStateException e){check(true,label);return;}throw new AssertionError(label);}
 public static void main(String[] args){
  var m=new AgentOrchestrator(List.of(new Step(Action.OPEN,QQ),new Step(Action.READ,QQ)),Set.of(QQ),true);
  m.observe();m.dispatch("");m.acknowledged();
  check(m.completed()==0&&m.phase()==Phase.VERIFYING,"dispatch alone does not complete step");
  m.verified();m.observe();m.dispatch(QQ);m.acknowledged();m.verified();
  check(m.completed()==2&&m.phase()==Phase.COMPLETED,"ordered plan completes only after verification");
  m=machine(Action.SCROLL);m.observe();m.dispatch(VIDEO);
  check(m.phase()==Phase.PAUSED&&m.completed()==0,"foreground conflict blocks dispatch");
  m=machine(Action.SCROLL);m.observe();m.dispatch(QQ);m.notDispatched();m.reobserve();m.dispatch(QQ);m.notDispatched();
  check(m.phase()==Phase.FAILED&&m.recoveries()==1&&m.completed()==0,"one recovery then stop");
  m=machine(Action.SCROLL);m.observe();m.dispatch(QQ);m.acknowledged();m.pause();
  check(m.phase()==Phase.UNKNOWN&&m.completed()==0,"pause in-flight scroll marks unknown");
  final var unknown=m;rejected(unknown::observe,"unknown cannot replay");
  m=machine(Action.OPEN);m.observe();m.dispatch("");m.acknowledged();m.unknown();
  check(m.phase()==Phase.UNKNOWN&&m.completed()==0,"load timeout does not advance");
  m=machine(Action.READ);m.observe();m.cancel();
  final var cancelled=m;rejected(()->cancelled.dispatch(QQ),"emergency stop blocks subsequent dispatch");
  rejected(()->new AgentOrchestrator(List.of(new Step(Action.OPEN,VIDEO)),Set.of(QQ),true),"outside scope rejected before execution");
  rejected(()->new AgentOrchestrator(List.of(new Step(Action.OPEN,"com.android.settings")),Set.of("com.android.settings"),true),"restricted app denied despite plan scope");
  var o=new StateObserver();o.scrolled(QQ,1);long mark=o.marker();
  check(!ResultVerifier.scrolled(o,mark,QQ,true),"stale event cannot verify");
  o.scrolled(VIDEO,2);check(!ResultVerifier.scrolled(o,mark,QQ,true),"foreign event cannot verify");
  o.scrolled(QQ,1);check(!ResultVerifier.scrolled(o,mark,QQ,false),"event without content change insufficient");
  check(ResultVerifier.scrolled(o,mark,QQ,true),"matching event and change verified");
  check(!ResultVerifier.opened(QQ,VIDEO)&&!ResultVerifier.readable(QQ,QQ,0),"operation-specific postconditions");
  System.out.println("TOTAL "+n+" host assertions");
 }
}