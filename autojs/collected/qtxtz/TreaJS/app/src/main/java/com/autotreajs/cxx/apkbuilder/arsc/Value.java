package com.autotreajs.cxx.apkbuilder.arsc;

public class Value {
    public final int data;
    public final int type;
    public String raw;

    public Value(int type, int data, String raw) {
        this.type = type;
        this.data = data;
        this.raw = raw;
    }

    @Override
    public String toString() {
        if (type == 3) {
            return raw;
        }
        return String.format("{t=0x%02x d=0x%08x}", type, data);
    }
}
