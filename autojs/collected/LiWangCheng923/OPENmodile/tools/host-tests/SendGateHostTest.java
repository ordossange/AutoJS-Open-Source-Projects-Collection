package org.openmobile.agent;
public final class SendGateHostTest {
    private static int count;
    static void check(boolean ok, String label) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS " + label); count++;
    }
    public static void main(String[] args) {
        long n=10_000_000L;
        check(SendGate.allowed(n,0,0,0,false,15000,12),"first attempt");
        check(!SendGate.allowed(n,n-1000,n-1000,1,false,15000,12),"minimum interval");
        check(!SendGate.allowed(n,n-60000,n-60000,1,true,1000,12),"duplicate window");
        check(SendGate.allowed(n,n-120000,n-120000,1,true,1000,12),"duplicate window expired");
        check(!SendGate.allowed(n,n-30000,n-100000,12,false,1000,12),"hourly cap");
        check(SendGate.allowed(n,n-30000,n-3600000,12,false,1000,12),"hourly window reset");
        check(!SendGate.allowed(n,n+1,n-1000,1,false,1000,12),"clock rollback");
        check(!SendGate.allowed(n,0,0,0,false,-1,12),"invalid interval");
        System.out.println("TOTAL "+count+" host assertions");
    }
}
