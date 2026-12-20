package org.openmobile.agent;
public final class RecoveryEngine {
    public enum Outcome { ACKNOWLEDGED, NOT_DISPATCHED, UNKNOWN, DENIED }
    public enum Decision { OBSERVE, REOBSERVE, STOP }
    public static Decision decide(Outcome outcome, boolean autonomous, int retries, boolean reversible){
        if(outcome==Outcome.ACKNOWLEDGED)return Decision.OBSERVE;
        if(outcome==Outcome.NOT_DISPATCHED && autonomous && reversible && retries<1)return Decision.REOBSERVE;
        return Decision.STOP;
    }
}
