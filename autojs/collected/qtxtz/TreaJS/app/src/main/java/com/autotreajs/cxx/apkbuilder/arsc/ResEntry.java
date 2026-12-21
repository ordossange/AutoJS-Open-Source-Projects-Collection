package com.autotreajs.cxx.apkbuilder.arsc;

public class ResEntry {
    public final int flag;
    public final ResSpec spec;
    public Object value;
    /* package */ int wOffset;

    public ResEntry(int flag, ResSpec spec) {
        this.flag = flag;
        this.spec = spec;
    }
}
