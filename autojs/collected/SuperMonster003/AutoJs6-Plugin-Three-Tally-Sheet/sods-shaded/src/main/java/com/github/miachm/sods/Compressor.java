package com.github.miachm.sods;

import java.io.Closeable;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Replacement of the class of the same name in SODS 1.10.1 (roadmap D273): adds {@link #openEntry} and
 * {@link #closeEntry}, so that {@link OdsWritter} can write content.xml straight into the package instead of building it in
 * memory first. Everything else is unchanged.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D273): 新增 {@link #openEntry} 与 {@link #closeEntry}, 使 {@link OdsWritter} 能把
 * content.xml 直接写入文件包, 而不是先在内存中整体生成. 其余不变.
 */
class Compressor implements Closeable {
    private final ZipOutputStream out;

    Compressor(OutputStream o){
        this.out = new ZipOutputStream(o);
    }

    @Override
    public void close() throws IOException {
        out.close();
    }

    public void flush() throws IOException {
        out.flush();
    }

    void addEntry(byte[] data,String name) throws IOException {
        addEntry(data,name,false);
    }

    void addEntry(byte[] data,String name, boolean store) throws IOException {
        ZipEntry zipEntry = new ZipEntry(name);
        if (store) {
            applyStored(zipEntry, data);
        }
        out.putNextEntry(zipEntry);
        out.write(data);
        out.closeEntry();
    }

    void addStoredEntry(byte[] data, String name) throws IOException {
        ZipEntry zipEntry = new ZipEntry(name);
        applyStored(zipEntry, data);
        out.putNextEntry(zipEntry);
        out.write(data);
        out.closeEntry();
    }

    /**
     * Starts a deflated entry and returns a stream that writes into it; closing the stream only flushes it, the entry ends
     * with {@link #closeEntry}.
     * zh-CN: 开始一个压缩条目并返回写入该条目的流; 关闭该流只会刷新, 条目由 {@link #closeEntry} 结束.
     */
    OutputStream openEntry(String name) throws IOException {
        out.putNextEntry(new ZipEntry(name));
        return new FilterOutputStream(out) {
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                out.write(b, off, len);
            }

            @Override
            public void close() throws IOException {
                flush();
            }
        };
    }

    /** Ends the entry {@link #openEntry} started. zh-CN: 结束 {@link #openEntry} 开始的条目. */
    void closeEntry() throws IOException {
        out.closeEntry();
    }

    private static void applyStored(ZipEntry zipEntry, byte[] data) {
        CRC32 checksum = new CRC32();
        checksum.update(data);
        zipEntry.setCrc(checksum.getValue());
        zipEntry.setSize(data.length);
        zipEntry.setCompressedSize(data.length);
        zipEntry.setMethod(ZipEntry.STORED);
    }
}
