/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.*;

/** Bounded, content-free task journal. Call with a monotonic clock. */
public final class ReplyTaskTrace {
    public static final int MAX_EVENTS=160;
    public static final String RUNNING="运行中", OK="已核实", FAIL="失败", UNKNOWN="结果未知", STOP="已停止", PARTIAL="部分完成",
        START="开始", RETRY="恢复", SKIP="跳过", INFO="状态";
    public static final String ROUTE="任务路由", OPEN="打开应用", PAGE="页面识别", LOCATE="控件定位",
        SEARCH="联系人搜索", MATCH="联系人匹配", CHAT="聊天身份核实", READ="聊天读取",
        GENERATE="消息生成", INPUT="消息输入", SEND="消息发送", VERIFY="结果验证", RETURN="返回应用";
    public static final class Event {
        public final long ms; public final String stage,status,method,reason;
        Event(long ms,String stage,String status,String method,String reason){this.ms=ms;this.stage=stage;this.status=status;this.method=method;this.reason=reason;}
    }
    public final long id, wallTime, start;
    private final ArrayList<Event> events=new ArrayList<>();
    private String stage=ROUTE, outcome=RUNNING, reason="", lastReason="";
    private long elapsed=0;
    private int models=0, screenshots=0, captured=0, omitted=0;
    private boolean dispatchStarted=false,localConfirmed=false;
    public ReplyTaskTrace(long id,long wall,long monotonic){this.id=id;wallTime=wall;start=monotonic;}
    public synchronized boolean active(){return RUNNING.equals(outcome);}
    public synchronized void step(long now,String stage,String status,String method,String reason){
        if(!active())return;
        this.stage=stage;
        elapsed=Math.max(elapsed,Math.max(0,now-start));
        if(FAIL.equals(status)||UNKNOWN.equals(status))lastReason=reason;
        // Consecutive identical observations are coalesced; meaningful transitions never lost until cap.
        if(!events.isEmpty()){
            Event last=events.get(events.size()-1);
            if(last.stage.equals(stage)&&last.status.equals(status)&&last.method.equals(method)&&last.reason.equals(reason))return;
        }
        if(events.size()>=MAX_EVENTS){events.remove(1);omitted++;}
        events.add(new Event(elapsed,stage,status,method,reason));
    }
    public synchronized void model(long now,String method){if(active()){models++;step(now,stage,INFO,method,"发起模型请求");}}
    public synchronized void screenshot(long now,boolean accepted){
        if(active()){if(accepted)captured++;else screenshots++;}
    }
    public synchronized boolean dispatch(long now){
        if(!active()||dispatchStarted)return false;
        dispatchStarted=true;step(now,SEND,START,"单次派发","发送调用开始");return true;
    }
    public synchronized boolean rejected(long now){
        if(!active()||!dispatchStarted||localConfirmed)return false;
        dispatchStarted=false;step(now,SEND,RETRY,"系统拒绝派发","未接受任何发送动作；可重新执行");return true;
    }
    public synchronized void rechecked(long now){
        if(active()&&!dispatchStarted){localConfirmed=true;step(now,VERIFY,OK,"只读重新核实","上次新发消息证据已核实，本次未发送");}
    }
    public synchronized void confirmed(long now){
        if(active() && dispatchStarted){localConfirmed=true;step(now,VERIFY,OK,"本地聊天证据","新发消息及输入状态已核实");}
    }
    public synchronized void finish(long now,String requested,String reason){
        if(!active())return;
        String terminal=localConfirmed ? (OK.equals(requested)?OK:PARTIAL) : dispatchStarted && (STOP.equals(requested)||OK.equals(requested)) ? UNKNOWN :
            OK.equals(requested) ? FAIL : requested;
        if(OK.equals(requested)&&!localConfirmed)reason="没有已核实的新发消息证据";
        step(now,stage,terminal,"任务结束",reason);
        outcome=terminal;this.reason=reason;
    }
    public synchronized List<Event> events(){return new ArrayList<>(events);}
    public synchronized String stage(){return stage;}
    public synchronized String outcome(){return outcome;}
    public synchronized String reason(){return reason;}
    public synchronized String lastReason(){return lastReason;}
    public synchronized long elapsed(){return elapsed;}
    public synchronized int models(){return models;}
    public synchronized int screenshots(){return screenshots;}
    public synchronized int captured(){return captured;}
    public synchronized int omitted(){return omitted;}
    public synchronized boolean dispatched(){return dispatchStarted;}
    public synchronized boolean verified(){return localConfirmed;}
}
