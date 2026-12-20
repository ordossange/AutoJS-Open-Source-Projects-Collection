package org.openmobile.agent;
import java.util.*;
public final class SemanticMatcher {
    public static final class Candidate {
        public final String id, label, type;
        public final boolean enabled, scrollable;
        public Candidate(String id,String label,String type,boolean enabled,boolean scrollable){
            this.id=id;this.label=label;this.type=type;this.enabled=enabled;this.scrollable=scrollable;
        }
    }
    public static int select(List<Candidate> nodes, Candidate previous) {
        int best=-1, score=-1; boolean tie=false;
        for(int i=0;i<nodes.size();i++){
            Candidate c=nodes.get(i);
            if(!c.enabled || !c.scrollable)continue;
            int s=0;
            if(previous!=null){
                if(!previous.id.isEmpty() && previous.id.equals(c.id))s+=8;
                if(!previous.label.isEmpty() && previous.label.equals(c.label))s+=4;
                if(previous.type.equals(c.type))s+=2;
            }
            if(s>score){best=i;score=s;tie=false;}
            else if(s==score)tie=true;
        }
        return tie || (previous != null && score < 4 && nodes.stream().filter(c -> c.enabled && c.scrollable).count() > 1) ? -1 : best;
    }
}
