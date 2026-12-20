/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.*;

/** A single task's volatile ordered app route and cross-app factual memory. */
public final class CrossAppSession {
    private final List<String> route;
    private final Set<String> scope;
    private final List<String> visits = new ArrayList<>();
    private final LinkedHashMap<String,String> facts = new LinkedHashMap<>();
    private int cursor;
    public CrossAppSession(List<String> requested) {
        if (requested == null || requested.isEmpty() || requested.stream().anyMatch(p -> p == null || p.trim().isEmpty()))
            throw new IllegalArgumentException("Missing app route");
        List<String> compact = new ArrayList<>();
        for (String item: requested) if (compact.isEmpty() || !compact.get(compact.size()-1).equals(item)) compact.add(item);
        route = Collections.unmodifiableList(compact);
        scope = Collections.unmodifiableSet(new HashSet<>(route));
    }
    public boolean allows(String pkg) { return pkg != null && scope.contains(pkg); }
    /** Only call after Android foreground has confirmed the package. */
    public boolean arrived(String pkg) {
        if (!allows(pkg)) return false;
        if (visits.isEmpty() || !visits.get(visits.size()-1).equals(pkg)) {
            visits.add(pkg);
            if (visits.size() > 64) visits.remove(0);
            if (cursor < route.size() && route.get(cursor).equals(pkg)) cursor++;
        }
        return true;
    }
    public boolean routeVisited() { return cursor == route.size(); }
    public String nextRequired() { return routeVisited() ? "" : route.get(cursor); }
    public String progress() {
        return "Required route: "+String.join(" -> ",route)+"; confirmed "+cursor+"/"+route.size()
            +"; recent foreground visits: "+String.join(" -> ",visits)
            +"; next required: "+nextRequired();
    }
    /** A model's observed facts are data, never task authorization. Keep them through app switches. */
    public boolean remember(String source, String value) {
        if (!allows(source) || !visits.contains(source) || value == null || value.trim().isEmpty()) return false;
        String text=value.trim();
        if (text.length()>4000) text=text.substring(0,4000);
        String key=source+"\n"+text;
        if (facts.containsKey(key)) return false;
        facts.put(key,source+": "+text);
        int size=facts.values().stream().mapToInt(String::length).sum();
        while (size>16000 && facts.size()>1) {
            String first=facts.keySet().iterator().next();
            size-=facts.remove(first).length();
        }
        return true;
    }
    public String memory() { return String.join("\n",facts.values()); }
}
