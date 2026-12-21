package com.autotreajs.cxx.apkbuilder.axml;

public abstract class NodeVisitor {

    public static final int TYPE_FIRST_INT = 0x10;
    public static final int TYPE_INT_BOOLEAN = 0x12;
    public static final int TYPE_INT_HEX = 0x11;
    public static final int TYPE_REFERENCE = 0x01;
    public static final int TYPE_STRING = 0x03;
    protected NodeVisitor nv;

    public NodeVisitor() {
    }

    public NodeVisitor(NodeVisitor nv) {
        this.nv = nv;
    }

    public void attr(String ns, String name, int resourceId, int type, Object obj) {
        if (nv != null) {
            nv.attr(ns, name, resourceId, type, obj);
        }
    }

    public NodeVisitor child(String ns, String name) {
        if (nv != null) {
            return nv.child(ns, name);
        }
        return null;
    }

    public void end() {
        if (nv != null) {
            nv.end();
        }
    }

    public void line(int ln) {
        if (nv != null) {
            nv.line(ln);
        }
    }

    public void text(int lineNumber, String value) {
        if (nv != null) {
            nv.text(lineNumber, value);
        }
    }
}
