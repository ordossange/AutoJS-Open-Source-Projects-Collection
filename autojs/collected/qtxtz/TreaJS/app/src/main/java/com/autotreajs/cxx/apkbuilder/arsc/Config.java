package com.autotreajs.cxx.apkbuilder.arsc;

import java.util.Map;
import java.util.TreeMap;

public class Config {
    public final int entryCount;
    public final byte[] id;
    public Map<Integer, ResEntry> resources = new TreeMap<>();
    /* package */ int wChunkSize;
    /* package */ int wEntryStart;
    /* package */ int wPosition;

    public Config(byte[] id, int entryCount) {
        this.id = id;
        this.entryCount = entryCount;
    }
}
