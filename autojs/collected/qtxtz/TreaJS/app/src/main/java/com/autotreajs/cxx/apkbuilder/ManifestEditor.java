package com.autotreajs.cxx.apkbuilder;

import com.autotreajs.cxx.apkbuilder.axml.AxmlReader;
import com.autotreajs.cxx.apkbuilder.axml.AxmlWriter;
import com.autotreajs.cxx.apkbuilder.axml.AxmlWriter.Attr;
import com.autotreajs.cxx.apkbuilder.axml.NodeVisitor;

import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class ManifestEditor {

    private static final String NS_ANDROID = "http://schemas.android.com/apk/res/android";
    private InputStream mManifestInputStream;
    private int mVersionCode = -1;
    private String mVersionName;
    private String mAppName;
    private String mPackageName;
    private byte[] mManifestData;

    public ManifestEditor(InputStream manifestInputStream) {
        mManifestInputStream = manifestInputStream;
    }

    public ManifestEditor setVersionCode(int versionCode) {
        mVersionCode = versionCode;
        return this;
    }

    public ManifestEditor setVersionName(String versionName) {
        mVersionName = versionName;
        return this;
    }

    public ManifestEditor setAppName(String appName) {
        mAppName = appName;
        return this;
    }

    public ManifestEditor setPackageName(String packageName) {
        mPackageName = packageName;
        return this;
    }

    public ManifestEditor commit() throws IOException {
        try {
            MutableAxmlWriter writer = new MutableAxmlWriter();
            AxmlReader reader = new AxmlReader(IOUtils.readFully(mManifestInputStream, mManifestInputStream.available()));
            reader.accept(writer);
            mManifestData = writer.toByteArray();
        } finally {
            mManifestInputStream.close();
        }
        return this;
    }

    public void writeTo(OutputStream manifestOutputStream) throws IOException {
        try {
            manifestOutputStream.write(mManifestData);
        } finally {
            manifestOutputStream.close();
        }
    }

    public void onAttr(Attr attr) {
        if ("package".equals(attr.name.data) && mPackageName != null && attr.value instanceof StringItem) {
            ((StringItem) attr.value).data = mPackageName;
            return;
        }
        if (attr.ns == null || !NS_ANDROID.equals(attr.ns.data)) {
            return;
        }
        if ("versionCode".equals(attr.name.data) && mVersionCode != -1) {
            attr.value = mVersionCode;
            return;
        }
        if ("versionName".equals(attr.name.data) && mVersionName != null && attr.value instanceof StringItem) {
            attr.value = new StringItem(mVersionName);
            ((StringItem) attr.value).data = mVersionName;
            return;
        }
        if ("label".equals(attr.name.data) && mAppName != null && attr.value instanceof StringItem) {
            ((StringItem) attr.value).data = mAppName;
        }
    }

    private class MutableAxmlWriter extends AxmlWriter {
        private class MutableNodeImpl extends NodeImpl {
            MutableNodeImpl(String ns, String name) {
                super(ns, name);
            }

            @Override
            protected void onAttr(Attr a) {
                ManifestEditor.this.onAttr(a);
                super.onAttr(a);
            }

            @Override
            public NodeVisitor child(String ns, String name) {
                NodeImpl child = new MutableNodeImpl(ns, name);
                this.children.add(child);
                return child;
            }
        }

        @Override
        public NodeVisitor child(String ns, String name) {
            NodeImpl first = new MutableNodeImpl(ns, name);
            this.firsts.add(first);
            return first;
        }
    }
}
