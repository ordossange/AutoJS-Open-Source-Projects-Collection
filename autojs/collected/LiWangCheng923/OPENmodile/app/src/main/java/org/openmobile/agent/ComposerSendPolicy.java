/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.text.Normalizer;
import java.util.*;

/** Exact semantic send evidence plus composer-relative geometry, independent of app resource obfuscation. */
public final class ComposerSendPolicy {
    private ComposerSendPolicy() {}
    private static String norm(String s) {
        return Normalizer.normalize(s == null ? "" : s, Normalizer.Form.NFKC).trim().toLowerCase(Locale.ROOT);
    }
    public static boolean label(String s) {
        String n=norm(s).replaceFirst("\\s*\\([a-z]\\)$","").trim();
        return Arrays.asList("发送","發送","send","发送消息","發送訊息","send message").contains(n);
    }
    public static boolean id(String id) {
        String s=norm(id); s=s.substring(s.lastIndexOf('/')+1);
        return Arrays.asList("send","btn_send","send_btn","button_send","send_button","sendmessage","send_message","btnsend","sendbtn","sendbutton").contains(s);
    }
    public static boolean valid(int[] r) {
        return r!=null && r.length==4 && r[2]>r[0] && r[3]>r[1];
    }
    public static boolean contains(int[] outer,int[] inner) {
        return valid(outer)&&valid(inner)&&inner[0]>=outer[0]&&inner[1]>=outer[1]&&inner[2]<=outer[2]&&inner[3]<=outer[3];
    }
    /** Permit controls inside a wide editor container or immediately beside/below it; exclude chat history. */
    public static boolean near(int[] b,int[] e,int[] w,float density) {
        if(!contains(w,b)||!contains(w,e)||density<=0) return false;
        double x=(b[0]+b[2])/2.0,y=(b[1]+b[3])/2.0;
        double ew=e[2]-e[0], ww=w[2]-w[0];
        return x>=Math.max(e[0]+ew*.58,w[0]+ww*.58)
            && x>=e[2]-Math.max(density*76,ew*.28)
            && y>=e[1] && y<=e[3]+density*52
            && b[2]-b[0]<=Math.min(ww*.48,density*220)
            && b[3]-b[1]<=density*112;
    }
    public static boolean parent(int[] b,int[] child,int[] editor,int[] window,float density) {
        return contains(b,child)&&near(b,editor,window,density);
    }
    /** Called only after two nodes are proven to be one physical control. */
    public static boolean preferCandidate(boolean semantic,boolean clickable,int[] bounds,
                                          boolean oldSemantic,boolean oldClickable,int[] oldBounds,int[] editor){
        if(semantic!=oldSemantic)return semantic;
        if(semantic&&tapPoint(bounds,editor)!=tapPoint(oldBounds,editor))return tapPoint(bounds,editor);
        if(clickable!=oldClickable)return clickable;
        if(!valid(bounds)||!valid(oldBounds))return valid(bounds);
        long area=(long)(bounds[2]-bounds[0])*(bounds[3]-bounds[1]);
        long oldArea=(long)(oldBounds[2]-oldBounds[0])*(oldBounds[3]-oldBounds[1]);
        return area<oldArea;
    }
    /** A dedicated semantic hit target must not be inside the real editable text area. */
    public static boolean tapPoint(int[] b,int[] editor) {
        if(!valid(b)||!valid(editor))return false;
        int x=b[0]+(b[2]-b[0])/2,y=b[1]+(b[3]-b[1])/2;
        return x>=editor[2]||x<editor[0]||y>=editor[3]||y<editor[1];
    }
}
