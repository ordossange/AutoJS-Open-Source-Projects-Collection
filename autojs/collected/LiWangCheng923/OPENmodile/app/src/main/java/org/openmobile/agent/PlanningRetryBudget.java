/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

/** Retry only model planning requests, never device actions. */
public final class PlanningRetryBudget {
    private int total;
    private boolean consecutive;
    public static boolean transientFailure(Throwable error) {
        if(error instanceof java.io.IOException) return true;
        if(error==null || error.getMessage()==null) return false;
        String message=error.getMessage();
        for(int code:new int[]{408,500,502,503,504}) {
            if(message.startsWith("HTTP "+code+" ")) return true;
        }
        return false;
    }
    public boolean permit(Throwable error) {
        if(consecutive || total>=2 || !transientFailure(error)) return false;
        total++; consecutive=true; return true;
    }
    public int count(){return total;}
    public void successfulResponse(){consecutive=false;}
}
