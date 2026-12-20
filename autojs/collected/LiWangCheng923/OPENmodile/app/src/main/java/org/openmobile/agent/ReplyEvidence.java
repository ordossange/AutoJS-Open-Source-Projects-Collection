/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

/** Local evidence only; never claims server delivery/read status. */
public final class ReplyEvidence {
    private ReplyEvidence(){}
    public static final int UNKNOWN=0, LOCAL_CONFIRMED=1, FAILED_VISIBLE=2;
    public static int verify(boolean sameChat, boolean editorEmpty,int beforeOutgoing,int afterOutgoing,boolean errorVisible){
        if(!sameChat)return UNKNOWN;
        if(errorVisible)return FAILED_VISIBLE;
        return editorEmpty && afterOutgoing>beforeOutgoing ? LOCAL_CONFIRMED : UNKNOWN;
    }
    /** Require a new exact outgoing message in the appended tail, not merely a moved old bubble.
     *  A nonempty older transcript must overlap a suffix/prefix boundary after a scroll. */
    public static int verifyTail(boolean sameChat,boolean editorEmpty,java.util.List<String> before,
                                 java.util.List<String> after,String expected,boolean errorVisible){
        if(!sameChat)return UNKNOWN;
        if(errorVisible)return FAILED_VISIBLE;
        if(!editorEmpty||before==null||after==null||expected==null||after.isEmpty())return UNKNOWN;
        int countBefore=0,countAfter=0;
        for(String x:before)if(expected.equals(x))countBefore++;
        for(String x:after)if(expected.equals(x))countAfter++;
        if(countAfter<=countBefore)return UNKNOWN;
        // When no transcript was readable earlier, accept only one newly visible message, not a whole unrelated history.
        if(before.isEmpty())return after.size()==1&&expected.equals(after.get(0))?LOCAL_CONFIRMED:UNKNOWN;
        int overlap=0;
        for(int n=Math.min(before.size(),after.size());n>0;n--){
            if(before.subList(before.size()-n,before.size()).equals(after.subList(0,n))){overlap=n;break;}
        }
        if(overlap==0)return UNKNOWN;
        return after.subList(overlap,after.size()).contains(expected)?LOCAL_CONFIRMED:UNKNOWN;
    }
    public static String direction(int left,int right,int rootLeft,int rootRight,String description){
        String s=description==null?"":description.toLowerCase(java.util.Locale.ROOT);
        if(s.contains("我发送")||s.contains("我发出")||s.contains("sent by you")||s.contains("outgoing"))return "self";
        if(s.contains("对方发送")||s.contains("received from")||s.contains("incoming"))return "other";
        int width=rootRight-rootLeft;
        if(width<=0||right<=left)return "unknown";
        double center=(left+right)/2.0;
        if((center>rootLeft+width*.63 && right>=rootLeft+width*.72)||(left>rootLeft+width*.22&&right>rootLeft+width*.88))return "self";
        if((center<rootLeft+width*.37 && left<=rootLeft+width*.28)||(left<rootLeft+width*.12&&right<rootLeft+width*.78))return "other";
        return "unknown";
    }
}
