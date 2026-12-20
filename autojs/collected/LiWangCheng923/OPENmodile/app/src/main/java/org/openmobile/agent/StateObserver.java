package org.openmobile.agent;
public final class StateObserver {
    private long seq; private String pkg=""; private int window=-1;
    public synchronized long marker(){return seq;}
    public synchronized void scrolled(String p,int w){pkg=p;window=w;seq++;}
    public synchronized boolean after(long mark,String p){return seq>mark&&pkg.equals(p);}
}
