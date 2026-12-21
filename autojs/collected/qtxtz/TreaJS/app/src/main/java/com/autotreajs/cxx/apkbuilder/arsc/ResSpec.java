package com.autotreajs.cxx.apkbuilder.arsc;

public class ResSpec {
    public final int id;
    public int flags;
    public String name;

    public ResSpec(int id) {
        this.id = id;
    }

    public void updateName(String s) {
        String name = this.name;
        if (name == null) {
            this.name = s;
        } else if (!s.equals(name)) {
            throw new RuntimeException();
        }
    }
}
