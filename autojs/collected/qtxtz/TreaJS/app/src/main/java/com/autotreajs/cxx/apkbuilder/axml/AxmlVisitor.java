package com.autotreajs.cxx.apkbuilder.axml;

public class AxmlVisitor extends NodeVisitor {

    public AxmlVisitor() {
    }

    public AxmlVisitor(NodeVisitor av) {
        super(av);
    }

    public void ns(String prefix, String uri, int ln) {
        if (nv != null && nv instanceof AxmlVisitor) {
            ((AxmlVisitor) nv).ns(prefix, uri, ln);
        }
    }
}
