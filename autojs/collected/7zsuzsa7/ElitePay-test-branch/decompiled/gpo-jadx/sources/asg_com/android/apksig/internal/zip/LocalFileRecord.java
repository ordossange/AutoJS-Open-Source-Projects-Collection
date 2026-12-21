package asg_com.android.apksig.internal.zip;

import asg_com.android.apksig.internal.util.ByteBufferSink;
import asg_com.android.apksig.util.DataSink;
import asg_com.android.apksig.util.DataSource;
import asg_com.android.apksig.zip.ZipFormatException;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes5.dex */
public class LocalFileRecord {
    private static final int COMPRESSED_SIZE_OFFSET = 18;
    private static final int CRC32_OFFSET = 14;
    private static final int DATA_DESCRIPTOR_SIGNATURE = 134695760;
    private static final int DATA_DESCRIPTOR_SIZE_BYTES_WITHOUT_SIGNATURE = 12;
    private static final ByteBuffer EMPTY_BYTE_BUFFER = ByteBuffer.allocate(0);
    private static final int EXTRA_LENGTH_OFFSET = 28;
    private static final int GP_FLAGS_OFFSET = 6;
    private static final int HEADER_SIZE_BYTES = 30;
    private static final int NAME_LENGTH_OFFSET = 26;
    private static final int NAME_OFFSET = 30;
    private static final int RECORD_SIGNATURE = 67324752;
    private static final int UNCOMPRESSED_SIZE_OFFSET = 22;
    private final boolean mDataCompressed;
    private final long mDataSize;
    private final int mDataStartOffset;
    private final ByteBuffer mExtra;
    private final String mName;
    private final int mNameSizeBytes;
    private final long mSize;
    private final long mStartOffsetInArchive;
    private final long mUncompressedDataSize;

    private LocalFileRecord(String name, int nameSizeBytes, ByteBuffer extra, long startOffsetInArchive, long size, int dataStartOffset, long dataSize, boolean dataCompressed, long uncompressedDataSize) {
        this.mName = name;
        this.mNameSizeBytes = nameSizeBytes;
        this.mExtra = extra;
        this.mStartOffsetInArchive = startOffsetInArchive;
        this.mSize = size;
        this.mDataStartOffset = dataStartOffset;
        this.mDataSize = dataSize;
        this.mDataCompressed = dataCompressed;
        this.mUncompressedDataSize = uncompressedDataSize;
    }

    public String getName() {
        return this.mName;
    }

    public ByteBuffer getExtra() {
        return this.mExtra.capacity() > 0 ? this.mExtra.slice() : this.mExtra;
    }

    public int getExtraFieldStartOffsetInsideRecord() {
        return this.mNameSizeBytes + 30;
    }

    public long getStartOffsetInArchive() {
        return this.mStartOffsetInArchive;
    }

    public int getDataStartOffsetInRecord() {
        return this.mDataStartOffset;
    }

    public long getSize() {
        return this.mSize;
    }

    public boolean isDataCompressed() {
        return this.mDataCompressed;
    }

    public static LocalFileRecord getRecord(DataSource apk, CentralDirectoryRecord cdRecord, long cdStartOffset) throws ZipFormatException, IOException {
        return getRecord(apk, cdRecord, cdStartOffset, true, true);
    }

    private static LocalFileRecord getRecord(DataSource apk, CentralDirectoryRecord cdRecord, long cdStartOffset, boolean extraFieldContentsNeeded, boolean dataDescriptorIncluded) throws ZipFormatException, IOException {
        DataSource dataSource;
        ByteBuffer byteBuffer;
        long j;
        String name = cdRecord.getName();
        int nameSizeBytes = cdRecord.getNameSizeBytes();
        int i = nameSizeBytes + 30;
        long localFileHeaderOffset = cdRecord.getLocalFileHeaderOffset();
        long j2 = ((long) i) + localFileHeaderOffset;
        if (j2 > cdStartOffset) {
            throw new ZipFormatException("Local File Header of " + name + " extends beyond start of Central Directory. LFH end: " + j2 + ", CD start: " + cdStartOffset);
        }
        try {
            ByteBuffer byteBuffer2 = apk.getByteBuffer(localFileHeaderOffset, i);
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            int i2 = byteBuffer2.getInt();
            if (i2 != RECORD_SIGNATURE) {
                throw new ZipFormatException("Not a Local File Header record for entry " + name + ". Signature: 0x" + Long.toHexString(((long) i2) & 4294967295L));
            }
            int i3 = byteBuffer2.getShort(6) & 8;
            boolean z = i3 != 0;
            boolean z2 = (cdRecord.getGpFlags() & 8) != 0;
            if (z != z2) {
                throw new ZipFormatException("Data Descriptor presence mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + z + ", CD: " + z2);
            }
            long crc32 = cdRecord.getCrc32();
            long compressedSize = cdRecord.getCompressedSize();
            long uncompressedSize = cdRecord.getUncompressedSize();
            if (!z) {
                long unsignedInt32 = ZipUtils.getUnsignedInt32(byteBuffer2, 14);
                if (unsignedInt32 != crc32) {
                    throw new ZipFormatException("CRC-32 mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + unsignedInt32 + ", CD: " + crc32);
                }
                long unsignedInt322 = ZipUtils.getUnsignedInt32(byteBuffer2, 18);
                if (unsignedInt322 != compressedSize) {
                    throw new ZipFormatException("Compressed size mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + unsignedInt322 + ", CD: " + compressedSize);
                }
                long unsignedInt323 = ZipUtils.getUnsignedInt32(byteBuffer2, 22);
                if (unsignedInt323 != uncompressedSize) {
                    throw new ZipFormatException("Uncompressed size mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + unsignedInt323 + ", CD: " + uncompressedSize);
                }
            }
            int unsignedInt16 = ZipUtils.getUnsignedInt16(byteBuffer2, 26);
            if (unsignedInt16 > nameSizeBytes) {
                throw new ZipFormatException("Name mismatch between Local File Header and Central Directory for entry" + name + ". LFH: " + unsignedInt16 + " bytes, CD: " + nameSizeBytes + " bytes");
            }
            String name2 = CentralDirectoryRecord.getName(byteBuffer2, 30, unsignedInt16);
            if (!name.equals(name2)) {
                throw new ZipFormatException("Name mismatch between Local File Header and Central Directory. LFH: \"" + name2 + "\", CD: \"" + name + "\"");
            }
            int unsignedInt162 = ZipUtils.getUnsignedInt16(byteBuffer2, 28);
            long j3 = localFileHeaderOffset + 30 + ((long) unsignedInt16);
            long j4 = ((long) unsignedInt162) + j3;
            boolean z3 = cdRecord.getCompressionMethod() != 0;
            long j5 = z3 ? compressedSize : uncompressedSize;
            long j6 = j4 + j5;
            if (j6 > cdStartOffset) {
                throw new ZipFormatException("Local File Header data of " + name + " overlaps with Central Directory. LFH data start: " + j4 + ", LFH data end: " + j6 + ", CD start: " + cdStartOffset);
            }
            ByteBuffer byteBuffer3 = EMPTY_BYTE_BUFFER;
            if (!extraFieldContentsNeeded || unsignedInt162 <= 0) {
                dataSource = apk;
                byteBuffer = byteBuffer3;
            } else {
                dataSource = apk;
                byteBuffer = dataSource.getByteBuffer(j3, unsignedInt162);
            }
            if (!dataDescriptorIncluded || i3 == 0) {
                j = uncompressedSize;
            } else {
                long j7 = 12 + j6;
                j = uncompressedSize;
                if (j7 > cdStartOffset) {
                    throw new ZipFormatException("Data Descriptor of " + name + " overlaps with Central Directory. Data Descriptor end: " + j6 + ", CD start: " + cdStartOffset);
                }
                ByteBuffer byteBuffer4 = dataSource.getByteBuffer(j6, 4);
                byteBuffer4.order(ByteOrder.LITTLE_ENDIAN);
                if (byteBuffer4.getInt() == DATA_DESCRIPTOR_SIGNATURE) {
                    j7 = 16 + j6;
                    if (j7 > cdStartOffset) {
                        throw new ZipFormatException("Data Descriptor of " + name + " overlaps with Central Directory. Data Descriptor end: " + j6 + ", CD start: " + cdStartOffset);
                    }
                }
                j6 = j7;
            }
            return new LocalFileRecord(name, nameSizeBytes, byteBuffer, localFileHeaderOffset, j6 - localFileHeaderOffset, unsignedInt16 + 30 + unsignedInt162, j5, z3, j);
        } catch (IOException e) {
            throw new IOException("Failed to read Local File Header of " + name, e);
        }
    }

    public long outputRecord(DataSource sourceApk, DataSink output) throws IOException {
        long size = getSize();
        sourceApk.feed(getStartOffsetInArchive(), size, output);
        return size;
    }

    public long outputRecordWithModifiedExtra(DataSource sourceApk, ByteBuffer extra, DataSink output) throws IOException {
        long startOffsetInArchive = getStartOffsetInArchive();
        int extraFieldStartOffsetInsideRecord = getExtraFieldStartOffsetInsideRecord();
        int iRemaining = extra.remaining();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(extraFieldStartOffsetInsideRecord + iRemaining);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        sourceApk.copyTo(startOffsetInArchive, extraFieldStartOffsetInsideRecord, byteBufferAllocate);
        byteBufferAllocate.put(extra.slice());
        byteBufferAllocate.flip();
        ZipUtils.setUnsignedInt16(byteBufferAllocate, 28, iRemaining);
        long jRemaining = byteBufferAllocate.remaining();
        output.consume(byteBufferAllocate);
        long size = getSize();
        int i = this.mDataStartOffset;
        long j = size - ((long) i);
        sourceApk.feed(startOffsetInArchive + ((long) i), j, output);
        return jRemaining + j;
    }

    public static long outputRecordWithDeflateCompressedData(String name, int lastModifiedTime, int lastModifiedDate, byte[] compressedData, long crc32, long uncompressedSize, DataSink output) throws IOException {
        byte[] bytes = name.getBytes(StandardCharsets.UTF_8);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 30);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(RECORD_SIGNATURE);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, 20);
        byteBufferAllocate.putShort(ZipUtils.GP_FLAG_EFS);
        byteBufferAllocate.putShort((short) 8);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, lastModifiedTime);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, lastModifiedDate);
        ZipUtils.putUnsignedInt32(byteBufferAllocate, crc32);
        ZipUtils.putUnsignedInt32(byteBufferAllocate, compressedData.length);
        ZipUtils.putUnsignedInt32(byteBufferAllocate, uncompressedSize);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, bytes.length);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, 0);
        byteBufferAllocate.put(bytes);
        if (byteBufferAllocate.hasRemaining()) {
            throw new RuntimeException("pos: " + byteBufferAllocate.position() + ", limit: " + byteBufferAllocate.limit());
        }
        byteBufferAllocate.flip();
        long jRemaining = byteBufferAllocate.remaining();
        output.consume(byteBufferAllocate);
        long length = jRemaining + ((long) compressedData.length);
        output.consume(compressedData, 0, compressedData.length);
        return length;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: IOException -> 0x008a, TryCatch #0 {IOException -> 0x008a, blocks: (B:3:0x000b, B:25:0x0082, B:20:0x0060, B:22:0x0068, B:23:0x0080, B:24:0x0081, B:5:0x000f, B:9:0x0026, B:18:0x005e, B:17:0x005b), top: B:34:0x000b, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081 A[Catch: IOException -> 0x008a, TryCatch #0 {IOException -> 0x008a, blocks: (B:3:0x000b, B:25:0x0082, B:20:0x0060, B:22:0x0068, B:23:0x0080, B:24:0x0081, B:5:0x000f, B:9:0x0026, B:18:0x005e, B:17:0x005b), top: B:34:0x000b, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void outputUncompressedData(asg_com.android.apksig.util.DataSource r13, asg_com.android.apksig.util.DataSink r14) throws asg_com.android.apksig.zip.ZipFormatException, java.io.IOException {
        /*
            r12 = this;
            java.lang.String r0 = "Unexpected size of uncompressed data of "
            java.lang.String r1 = "Data of entry "
            long r2 = r12.mStartOffsetInArchive
            int r4 = r12.mDataStartOffset
            long r4 = (long) r4
            long r7 = r2 + r4
            boolean r2 = r12.mDataCompressed     // Catch: java.io.IOException -> L8a
            if (r2 == 0) goto L82
            asg_com.android.apksig.internal.zip.LocalFileRecord$InflateSinkAdapter r2 = new asg_com.android.apksig.internal.zip.LocalFileRecord$InflateSinkAdapter     // Catch: java.io.IOException -> L5f
            r3 = 0
            r2.<init>(r14)     // Catch: java.io.IOException -> L5f
            long r9 = r12.mDataSize     // Catch: java.lang.Throwable -> L55
            r6 = r13
            r11 = r2
            r6.feed(r7, r9, r11)     // Catch: java.lang.Throwable -> L55
            long r13 = r2.getOutputByteCount()     // Catch: java.lang.Throwable -> L55
            long r3 = r12.mUncompressedDataSize     // Catch: java.lang.Throwable -> L55
            int r5 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r5 != 0) goto L2a
            r2.close()     // Catch: java.io.IOException -> L5f
            goto L89
        L2a:
            asg_com.android.apksig.zip.ZipFormatException r3 = new asg_com.android.apksig.zip.ZipFormatException     // Catch: java.lang.Throwable -> L55
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = r12.mName     // Catch: java.lang.Throwable -> L55
            r4.append(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = ". Expected: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L55
            long r5 = r12.mUncompressedDataSize     // Catch: java.lang.Throwable -> L55
            r4.append(r5)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = " bytes, actual: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L55
            r4.append(r13)     // Catch: java.lang.Throwable -> L55
            java.lang.String r13 = " bytes"
            r4.append(r13)     // Catch: java.lang.Throwable -> L55
            java.lang.String r13 = r4.toString()     // Catch: java.lang.Throwable -> L55
            r3.<init>(r13)     // Catch: java.lang.Throwable -> L55
            throw r3     // Catch: java.lang.Throwable -> L55
        L55:
            r13 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L5a
            goto L5e
        L5a:
            r14 = move-exception
            r13.addSuppressed(r14)     // Catch: java.io.IOException -> L5f
        L5e:
            throw r13     // Catch: java.io.IOException -> L5f
        L5f:
            r13 = move-exception
            java.lang.Throwable r14 = r13.getCause()     // Catch: java.io.IOException -> L8a
            boolean r14 = r14 instanceof java.util.zip.DataFormatException     // Catch: java.io.IOException -> L8a
            if (r14 == 0) goto L81
            asg_com.android.apksig.zip.ZipFormatException r14 = new asg_com.android.apksig.zip.ZipFormatException     // Catch: java.io.IOException -> L8a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L8a
            r0.<init>(r1)     // Catch: java.io.IOException -> L8a
            java.lang.String r1 = r12.mName     // Catch: java.io.IOException -> L8a
            r0.append(r1)     // Catch: java.io.IOException -> L8a
            java.lang.String r1 = " malformed"
            r0.append(r1)     // Catch: java.io.IOException -> L8a
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L8a
            r14.<init>(r0, r13)     // Catch: java.io.IOException -> L8a
            throw r14     // Catch: java.io.IOException -> L8a
        L81:
            throw r13     // Catch: java.io.IOException -> L8a
        L82:
            long r9 = r12.mDataSize     // Catch: java.io.IOException -> L8a
            r6 = r13
            r11 = r14
            r6.feed(r7, r9, r11)     // Catch: java.io.IOException -> L8a
        L89:
            return
        L8a:
            r13 = move-exception
            java.io.IOException r14 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to read data of "
            r0.<init>(r1)
            boolean r1 = r12.mDataCompressed
            if (r1 == 0) goto L9b
            java.lang.String r1 = "compressed"
            goto L9d
        L9b:
            java.lang.String r1 = "uncompressed"
        L9d:
            r0.append(r1)
            java.lang.String r1 = " entry "
            r0.append(r1)
            java.lang.String r1 = r12.mName
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0, r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: asg_com.android.apksig.internal.zip.LocalFileRecord.outputUncompressedData(asg_com.android.apksig.util.DataSource, asg_com.android.apksig.util.DataSink):void");
    }

    public static void outputUncompressedData(DataSource source, CentralDirectoryRecord cdRecord, long cdStartOffsetInArchive, DataSink sink) throws ZipFormatException, IOException {
        getRecord(source, cdRecord, cdStartOffsetInArchive, false, false).outputUncompressedData(source, sink);
    }

    public static byte[] getUncompressedData(DataSource source, CentralDirectoryRecord cdRecord, long cdStartOffsetInArchive) throws IOException, ZipFormatException {
        if (cdRecord.getUncompressedSize() > 2147483647L) {
            throw new IOException(cdRecord.getName() + " too large: " + cdRecord.getUncompressedSize());
        }
        try {
            byte[] bArr = new byte[(int) cdRecord.getUncompressedSize()];
            outputUncompressedData(source, cdRecord, cdStartOffsetInArchive, new ByteBufferSink(ByteBuffer.wrap(bArr)));
            return bArr;
        } catch (OutOfMemoryError e) {
            throw new IOException(cdRecord.getName() + " too large: " + cdRecord.getUncompressedSize(), e);
        }
    }

    private static class InflateSinkAdapter implements DataSink, Closeable {
        private boolean mClosed;
        private final DataSink mDelegate;
        private Inflater mInflater;
        private byte[] mInputBuffer;
        private byte[] mOutputBuffer;
        private long mOutputByteCount;

        private InflateSinkAdapter(DataSink delegate) {
            this.mInflater = new Inflater(true);
            this.mDelegate = delegate;
        }

        @Override // asg_com.android.apksig.util.DataSink
        public void consume(byte[] buf, int offset, int length) throws IOException {
            checkNotClosed();
            this.mInflater.setInput(buf, offset, length);
            if (this.mOutputBuffer == null) {
                this.mOutputBuffer = new byte[65536];
            }
            while (!this.mInflater.finished()) {
                try {
                    int iInflate = this.mInflater.inflate(this.mOutputBuffer);
                    if (iInflate == 0) {
                        return;
                    }
                    this.mDelegate.consume(this.mOutputBuffer, 0, iInflate);
                    this.mOutputByteCount += (long) iInflate;
                } catch (DataFormatException e) {
                    throw new IOException("Failed to inflate data", e);
                }
            }
        }

        @Override // asg_com.android.apksig.util.DataSink
        public void consume(ByteBuffer buf) throws IOException {
            checkNotClosed();
            if (buf.hasArray()) {
                consume(buf.array(), buf.arrayOffset() + buf.position(), buf.remaining());
                buf.position(buf.limit());
                return;
            }
            if (this.mInputBuffer == null) {
                this.mInputBuffer = new byte[65536];
            }
            while (buf.hasRemaining()) {
                int iMin = Math.min(buf.remaining(), this.mInputBuffer.length);
                buf.get(this.mInputBuffer, 0, iMin);
                consume(this.mInputBuffer, 0, iMin);
            }
        }

        public long getOutputByteCount() {
            return this.mOutputByteCount;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mClosed = true;
            this.mInputBuffer = null;
            this.mOutputBuffer = null;
            Inflater inflater = this.mInflater;
            if (inflater != null) {
                inflater.end();
                this.mInflater = null;
            }
        }

        private void checkNotClosed() {
            if (this.mClosed) {
                throw new IllegalStateException("Closed");
            }
        }
    }
}
