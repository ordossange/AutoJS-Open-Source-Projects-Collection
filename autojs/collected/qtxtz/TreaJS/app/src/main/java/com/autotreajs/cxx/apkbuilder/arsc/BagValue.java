package com.autotreajs.cxx.apkbuilder.arsc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BagValue {
    public final int parent;
    public List<Map.Entry<Integer, Value>> map = new ArrayList<>();

    public BagValue(int parent) {
        this.parent = parent;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("{BagValue parent=0x%08x", parent));
        for (Map.Entry<Integer, Value> e : map) {
            sb.append(String.format(" 0x%08x=%s", e.getKey(), e.getValue()));
        }
        return sb.append("}").toString();
    }
}
