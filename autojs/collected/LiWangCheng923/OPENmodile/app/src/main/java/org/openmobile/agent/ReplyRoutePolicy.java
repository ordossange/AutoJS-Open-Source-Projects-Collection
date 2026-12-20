/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.*;

/** Deterministic app priority; uncertain multi-app probes never authorize a send. */
public final class ReplyRoutePolicy {
    private ReplyRoutePolicy(){}
    public static final String FOUND="found", ABSENT="absent", AMBIGUOUS="ambiguous", UNKNOWN="unknown";
    public static final class Route {
        public final List<String> apps; public final boolean conflict; public final String reason;
        Route(Collection<String> p,boolean c,String r){apps=new ArrayList<>(p);conflict=c;reason=r;}
    }
    private static Route one(Collection<String> list,String reason,Set<String> installed,Set<String> allowed){
        LinkedHashSet<String> match=new LinkedHashSet<>();
        for(String p:list)if(installed.contains(p)&&allowed.contains(p))match.add(p);
        if(new HashSet<>(list).size()>1 && !reason.equals("search"))return new Route(match,true,reason);
        return new Route(match,false,reason);
    }
    public static Route resolve(String explicit,boolean ambiguous,Collection<String> saved,Collection<String> history,String preferred,Set<String> installed,Set<String> allowed){
        if(ambiguous)return new Route(Collections.emptyList(),true,"explicit_conflict");
        if(explicit!=null&&!explicit.isEmpty())return one(Collections.singleton(explicit),"explicit",installed,installed);
        // A saved mapping that is unavailable must not silently redirect a message to another app.
        if(saved!=null&&!saved.isEmpty())return one(saved,"saved",installed,allowed);
        if(history!=null&&!history.isEmpty())return one(history,"history",installed,allowed);
        if(preferred!=null&&!preferred.isEmpty())return one(Collections.singleton(preferred),"default",installed,allowed);
        return new Route(one(allowed,"search",installed,allowed).apps,false,"search");
    }
    /** All search probes must have a conclusive absence except exactly one found. */
    public static String chooseProbe(Map<String,String> probes){
        String chosen=null;
        for(Map.Entry<String,String> e:probes.entrySet()){
            if(FOUND.equals(e.getValue())){if(chosen!=null)return null;chosen=e.getKey();}
            else if(!ABSENT.equals(e.getValue()))return null;
        }
        return chosen;
    }
}
