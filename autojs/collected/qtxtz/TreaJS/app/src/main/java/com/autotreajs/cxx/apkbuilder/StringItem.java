package com.autotreajs.cxx.apkbuilder;

public class StringItem {
    public String data;
    public int dataOffset;
    public int index;

    public StringItem() {
        super();
    }

    public StringItem(String data) {
        super();
        this.data = data;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StringItem other = (StringItem) obj;
        if (data == null) return other.data == null;
        return data.equals(other.data);
    }

    @Override
    public int hashCode() {
        return 31 + ((data == null) ? 0 : data.hashCode());
    }

    @Override
    public String toString() {
        return String.format("S%04d %s", index, data);
    }
}
