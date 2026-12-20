package org.openmobile.agent;
public final class ResultVerifier {
    public static boolean opened(String expected,String observed){return expected.equals(observed);}
    public static boolean readable(String expected,String observed,int nodes){return expected.equals(observed)&&nodes>0;}
    public static boolean scrolled(StateObserver observer,long mark,String pkg,boolean changed){return changed&&observer.after(mark,pkg);}
}
