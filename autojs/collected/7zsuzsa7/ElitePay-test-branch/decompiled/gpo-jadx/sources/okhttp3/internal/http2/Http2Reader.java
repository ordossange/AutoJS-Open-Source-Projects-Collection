package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;
import okhttp3.internal.http2.Hpack;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
final class Http2Reader implements Closeable {
    static final Logger logger;
    private final boolean client;
    private final ContinuationSource continuation;
    final Hpack.Reader hpackReader;
    private final BufferedSource source;

    interface Handler {
        void ackSettings();

        void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j);

        void data(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        void goAway(int i, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z, int i, int i2, List<Header> list);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, List<Header> list) throws IOException;

        void rstStream(int i, ErrorCode errorCode);

        void settings(boolean z, Settings settings);

        void windowUpdate(int i, long j);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<okhttp3.internal.http2.Http2> r0 = okhttp3.internal.http2.Http2.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            okhttp3.internal.http2.Http2Reader.logger = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Http2Reader(okio.BufferedSource r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.source = r2
            r1.client = r3
            okhttp3.internal.http2.Http2Reader$ContinuationSource r3 = new okhttp3.internal.http2.Http2Reader$ContinuationSource
            r3.<init>(r2)
            r1.continuation = r3
            okhttp3.internal.http2.Hpack$Reader r2 = new okhttp3.internal.http2.Hpack$Reader
            r0 = 4096(0x1000, float:5.74E-42)
            r2.<init>(r0, r3)
            r1.hpackReader = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.<init>(okio.BufferedSource, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void readConnectionPreface(okhttp3.internal.http2.Http2Reader.Handler r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.client
            if (r0 == 0) goto L1b
            r0 = 1
            boolean r4 = r3.nextFrame(r0, r4)
            if (r4 == 0) goto L11
            goto L4b
        L11:
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r0 = "Required SETTINGS preface not received"
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r0, r4)
            throw r4
        L1b:
            okio.BufferedSource r4 = r3.source
            okio.ByteString r0 = okhttp3.internal.http2.Http2.CONNECTION_PREFACE
            int r0 = r0.size()
            long r0 = (long) r0
            okio.ByteString r4 = r4.readByteString(r0)
            java.util.logging.Logger r0 = okhttp3.internal.http2.Http2Reader.logger
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            boolean r1 = r0.isLoggable(r1)
            if (r1 == 0) goto L43
            java.lang.String r1 = r4.hex()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "<< CONNECTION %s"
            java.lang.String r1 = okhttp3.internal.Util.format(r2, r1)
            r0.fine(r1)
        L43:
            okio.ByteString r0 = okhttp3.internal.http2.Http2.CONNECTION_PREFACE
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L4c
        L4b:
            return
        L4c:
            java.lang.String r4 = r4.utf8()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r0 = "Expected a connection header but was %s"
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r0, r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readConnectionPreface(okhttp3.internal.http2.Http2Reader$Handler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean nextFrame(boolean r7, okhttp3.internal.http2.Http2Reader.Handler r8) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.BufferedSource r0 = r6.source     // Catch: java.io.IOException -> L98
            r1 = 9
            r0.require(r1)     // Catch: java.io.IOException -> L98
            okio.BufferedSource r0 = r6.source
            int r0 = readMedium(r0)
            if (r0 < 0) goto L89
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r0 > r1) goto L89
            okio.BufferedSource r1 = r6.source
            byte r1 = r1.readByte()
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            if (r7 == 0) goto L36
            r7 = 4
            if (r1 != r7) goto L27
            goto L36
        L27:
            java.lang.Byte r7 = java.lang.Byte.valueOf(r1)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "Expected a SETTINGS frame but was %s"
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r8, r7)
            throw r7
        L36:
            okio.BufferedSource r7 = r6.source
            byte r7 = r7.readByte()
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            okio.BufferedSource r2 = r6.source
            int r2 = r2.readInt()
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2 = r2 & r3
            java.util.logging.Logger r3 = okhttp3.internal.http2.Http2Reader.logger
            java.util.logging.Level r4 = java.util.logging.Level.FINE
            boolean r4 = r3.isLoggable(r4)
            r5 = 1
            if (r4 == 0) goto L5b
            java.lang.String r4 = okhttp3.internal.http2.Http2.frameLog(r5, r2, r0, r1, r7)
            r3.fine(r4)
        L5b:
            switch(r1) {
                case 0: goto L85;
                case 1: goto L81;
                case 2: goto L7d;
                case 3: goto L79;
                case 4: goto L75;
                case 5: goto L71;
                case 6: goto L6d;
                case 7: goto L69;
                case 8: goto L65;
                default: goto L5e;
            }
        L5e:
            okio.BufferedSource r7 = r6.source
            long r0 = (long) r0
            r7.skip(r0)
            goto L88
        L65:
            r6.readWindowUpdate(r8, r0, r7, r2)
            goto L88
        L69:
            r6.readGoAway(r8, r0, r7, r2)
            goto L88
        L6d:
            r6.readPing(r8, r0, r7, r2)
            goto L88
        L71:
            r6.readPushPromise(r8, r0, r7, r2)
            goto L88
        L75:
            r6.readSettings(r8, r0, r7, r2)
            goto L88
        L79:
            r6.readRstStream(r8, r0, r7, r2)
            goto L88
        L7d:
            r6.readPriority(r8, r0, r7, r2)
            goto L88
        L81:
            r6.readHeaders(r8, r0, r7, r2)
            goto L88
        L85:
            r6.readData(r8, r0, r7, r2)
        L88:
            return r5
        L89:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "FRAME_SIZE_ERROR: %s"
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r8, r7)
            throw r7
        L98:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.nextFrame(boolean, okhttp3.internal.http2.Http2Reader$Handler):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readHeaders(okhttp3.internal.http2.Http2Reader.Handler r4, int r5, byte r6, int r7) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r7 == 0) goto L32
            r1 = r6 & 1
            if (r1 == 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r0
        Lf:
            r2 = r6 & 8
            if (r2 == 0) goto L1c
            okio.BufferedSource r0 = r3.source
            byte r0 = r0.readByte()
            r0 = r0 & 255(0xff, float:3.57E-43)
            short r0 = (short) r0
        L1c:
            r2 = r6 & 32
            if (r2 == 0) goto L25
            r3.readPriority(r4, r7)
            int r5 = r5 + (-5)
        L25:
            int r5 = lengthWithoutPadding(r5, r6, r0)
            java.util.List r5 = r3.readHeaderBlock(r5, r0, r6, r7)
            r6 = -1
            r4.headers(r1, r7, r6, r5)
            return
        L32:
            java.lang.String r4 = "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readHeaders(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<okhttp3.internal.http2.Header> readHeaderBlock(int r2, short r3, byte r4, int r5) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Reader$ContinuationSource r0 = r1.continuation
            r0.left = r2
            r0.length = r2
            okhttp3.internal.http2.Http2Reader$ContinuationSource r2 = r1.continuation
            r2.padding = r3
            okhttp3.internal.http2.Http2Reader$ContinuationSource r2 = r1.continuation
            r2.flags = r4
            okhttp3.internal.http2.Http2Reader$ContinuationSource r2 = r1.continuation
            r2.streamId = r5
            okhttp3.internal.http2.Hpack$Reader r2 = r1.hpackReader
            r2.readHeaders()
            okhttp3.internal.http2.Hpack$Reader r2 = r1.hpackReader
            java.util.List r2 = r2.getAndResetHeaderList()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readHeaderBlock(int, short, byte, int):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readData(okhttp3.internal.http2.Http2Reader.Handler r4, int r5, byte r6, int r7) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r2 = r6 & 32
            if (r2 != 0) goto L2e
            r2 = r6 & 8
            if (r2 == 0) goto L1e
            okio.BufferedSource r1 = r3.source
            byte r1 = r1.readByte()
            r1 = r1 & 255(0xff, float:3.57E-43)
            short r1 = (short) r1
        L1e:
            int r5 = lengthWithoutPadding(r5, r6, r1)
            okio.BufferedSource r6 = r3.source
            r4.data(r0, r7, r6, r5)
            okio.BufferedSource r4 = r3.source
            long r5 = (long) r1
            r4.skip(r5)
            return
        L2e:
            java.lang.String r4 = "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"
            java.lang.Object[] r5 = new java.lang.Object[r1]
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readData(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readPriority(okhttp3.internal.http2.Http2Reader.Handler r2, int r3, byte r4, int r5) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 5
            if (r3 != r4) goto L18
            if (r5 == 0) goto Le
            r1.readPriority(r2, r5)
            return
        Le:
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "TYPE_PRIORITY streamId == 0"
            java.io.IOException r2 = okhttp3.internal.http2.Http2.ioException(r3, r2)
            throw r2
        L18:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "TYPE_PRIORITY length: %d != 5"
            java.io.IOException r2 = okhttp3.internal.http2.Http2.ioException(r3, r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readPriority(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readPriority(okhttp3.internal.http2.Http2Reader.Handler r5, int r6) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.BufferedSource r0 = r4.source
            int r0 = r0.readInt()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            r2 = 1
            if (r1 == 0) goto L13
            r1 = r2
            goto L14
        L13:
            r1 = 0
        L14:
            r3 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r3
            okio.BufferedSource r3 = r4.source
            byte r3 = r3.readByte()
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r5.priority(r6, r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readPriority(okhttp3.internal.http2.Http2Reader$Handler, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readRstStream(okhttp3.internal.http2.Http2Reader.Handler r2, int r3, byte r4, int r5) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 4
            if (r3 != r4) goto L33
            if (r5 == 0) goto L29
            okio.BufferedSource r3 = r1.source
            int r3 = r3.readInt()
            okhttp3.internal.http2.ErrorCode r4 = okhttp3.internal.http2.ErrorCode.fromHttp2(r3)
            if (r4 == 0) goto L1a
            r2.rstStream(r5, r4)
            return
        L1a:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "TYPE_RST_STREAM unexpected error code: %d"
            java.io.IOException r2 = okhttp3.internal.http2.Http2.ioException(r3, r2)
            throw r2
        L29:
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "TYPE_RST_STREAM streamId == 0"
            java.io.IOException r2 = okhttp3.internal.http2.Http2.ioException(r3, r2)
            throw r2
        L33:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "TYPE_RST_STREAM length: %d != 4"
            java.io.IOException r2 = okhttp3.internal.http2.Http2.ioException(r3, r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readRstStream(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readSettings(okhttp3.internal.http2.Http2Reader.Handler r7, int r8, byte r9, int r10) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r10 != 0) goto L8f
            r10 = 1
            r9 = r9 & r10
            if (r9 == 0) goto L1b
            if (r8 != 0) goto L12
            r7.ackSettings()
            return
        L12:
            java.lang.String r7 = "FRAME_SIZE_ERROR ack frame should be empty!"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r7, r8)
            throw r7
        L1b:
            int r9 = r8 % 6
            if (r9 != 0) goto L80
            okhttp3.internal.http2.Settings r9 = new okhttp3.internal.http2.Settings
            r9.<init>()
            r1 = r0
        L25:
            if (r1 >= r8) goto L7c
            okio.BufferedSource r2 = r6.source
            short r2 = r2.readShort()
            okio.BufferedSource r3 = r6.source
            int r3 = r3.readInt()
            r4 = 2
            if (r2 == r4) goto L68
            r4 = 3
            r5 = 4
            if (r2 == r4) goto L66
            if (r2 == r5) goto L59
            r4 = 5
            if (r2 == r4) goto L40
            goto L76
        L40:
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r3 < r4) goto L4a
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            if (r3 > r4) goto L4a
            goto L76
        L4a:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s"
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r8, r7)
            throw r7
        L59:
            if (r3 < 0) goto L5d
            r2 = 7
            goto L76
        L5d:
            java.lang.String r7 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r7, r8)
            throw r7
        L66:
            r2 = r5
            goto L76
        L68:
            if (r3 == 0) goto L76
            if (r3 != r10) goto L6d
            goto L76
        L6d:
            java.lang.String r7 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r7, r8)
            throw r7
        L76:
            r9.set(r2, r3)
            int r1 = r1 + 6
            goto L25
        L7c:
            r7.settings(r0, r9)
            return
        L80:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "TYPE_SETTINGS length %% 6 != 0: %s"
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r8, r7)
            throw r7
        L8f:
            java.lang.String r7 = "TYPE_SETTINGS streamId != 0"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.io.IOException r7 = okhttp3.internal.http2.Http2.ioException(r7, r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readSettings(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readPushPromise(okhttp3.internal.http2.Http2Reader.Handler r4, int r5, byte r6, int r7) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r7 == 0) goto L2d
            r1 = r6 & 8
            if (r1 == 0) goto L15
            okio.BufferedSource r0 = r3.source
            byte r0 = r0.readByte()
            r0 = r0 & 255(0xff, float:3.57E-43)
            short r0 = (short) r0
        L15:
            okio.BufferedSource r1 = r3.source
            int r1 = r1.readInt()
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r2
            int r5 = r5 + (-4)
            int r5 = lengthWithoutPadding(r5, r6, r0)
            java.util.List r5 = r3.readHeaderBlock(r5, r0, r6, r7)
            r4.pushPromise(r7, r1, r5)
            return
        L2d:
            java.lang.String r4 = "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readPushPromise(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readPing(okhttp3.internal.http2.Http2Reader.Handler r3, int r4, byte r5, int r6) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            if (r4 != r0) goto L2a
            r4 = 0
            if (r6 != 0) goto L21
            okio.BufferedSource r6 = r2.source
            int r6 = r6.readInt()
            okio.BufferedSource r0 = r2.source
            int r0 = r0.readInt()
            r1 = 1
            r5 = r5 & r1
            if (r5 == 0) goto L1d
            r4 = r1
        L1d:
            r3.ping(r4, r6, r0)
            return
        L21:
            java.lang.String r3 = "TYPE_PING streamId != 0"
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.io.IOException r3 = okhttp3.internal.http2.Http2.ioException(r3, r4)
            throw r3
        L2a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "TYPE_PING length != 8: %s"
            java.io.IOException r3 = okhttp3.internal.http2.Http2.ioException(r4, r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readPing(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readGoAway(okhttp3.internal.http2.Http2Reader.Handler r4, int r5, byte r6, int r7) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = 8
            if (r5 < r6) goto L46
            if (r7 != 0) goto L3c
            okio.BufferedSource r7 = r3.source
            int r7 = r7.readInt()
            okio.BufferedSource r0 = r3.source
            int r0 = r0.readInt()
            int r5 = r5 - r6
            okhttp3.internal.http2.ErrorCode r6 = okhttp3.internal.http2.ErrorCode.fromHttp2(r0)
            if (r6 == 0) goto L2d
            okio.ByteString r0 = okio.ByteString.EMPTY
            if (r5 <= 0) goto L29
            okio.BufferedSource r0 = r3.source
            long r1 = (long) r5
            okio.ByteString r0 = r0.readByteString(r1)
        L29:
            r4.goAway(r7, r6, r0)
            return
        L2d:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "TYPE_GOAWAY unexpected error code: %d"
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r5, r4)
            throw r4
        L3c:
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "TYPE_GOAWAY streamId != 0"
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r5, r4)
            throw r4
        L46:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "TYPE_GOAWAY length < 8: %s"
            java.io.IOException r4 = okhttp3.internal.http2.Http2.ioException(r5, r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readGoAway(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readWindowUpdate(okhttp3.internal.http2.Http2Reader.Handler r3, int r4, byte r5, int r6) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 4
            if (r4 != r5) goto L2c
            okio.BufferedSource r4 = r2.source
            int r4 = r4.readInt()
            long r4 = (long) r4
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = r4 & r0
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 == 0) goto L1d
            r3.windowUpdate(r6, r4)
            return
        L1d:
            java.lang.Long r3 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "windowSizeIncrement was 0"
            java.io.IOException r3 = okhttp3.internal.http2.Http2.ioException(r4, r3)
            throw r3
        L2c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "TYPE_WINDOW_UPDATE length !=4: %s"
            java.io.IOException r3 = okhttp3.internal.http2.Http2.ioException(r4, r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readWindowUpdate(okhttp3.internal.http2.Http2Reader$Handler, int, byte, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.BufferedSource r0 = r1.source
            r0.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.close():void");
    }

    static final class ContinuationSource implements Source {
        byte flags;
        int left;
        int length;
        short padding;
        private final BufferedSource source;
        int streamId;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.ContinuationSource.close():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ContinuationSource(okio.BufferedSource r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.source = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.ContinuationSource.<init>(okio.BufferedSource):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Source
        public long read(okio.Buffer r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.left
                r1 = -1
                if (r0 != 0) goto L21
                okio.BufferedSource r0 = r6.source
                short r3 = r6.padding
                long r3 = (long) r3
                r0.skip(r3)
                r0 = 0
                r6.padding = r0
                byte r0 = r6.flags
                r0 = r0 & 4
                if (r0 == 0) goto L1d
                return r1
            L1d:
                r6.readContinuationHeader()
                goto L5
            L21:
                okio.BufferedSource r3 = r6.source
                long r4 = (long) r0
                long r8 = java.lang.Math.min(r8, r4)
                long r7 = r3.read(r7, r8)
                int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r9 != 0) goto L31
                return r1
            L31:
                int r9 = r6.left
                long r0 = (long) r9
                long r0 = r0 - r7
                int r9 = (int) r0
                r6.left = r9
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.ContinuationSource.read(okio.Buffer, long):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Source
        public okio.Timeout timeout() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.BufferedSource r0 = r1.source
                okio.Timeout r0 = r0.timeout()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.ContinuationSource.timeout():okio.Timeout");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void readContinuationHeader() throws java.io.IOException {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r7.streamId
                okio.BufferedSource r1 = r7.source
                int r1 = okhttp3.internal.http2.Http2Reader.readMedium(r1)
                r7.left = r1
                r7.length = r1
                okio.BufferedSource r1 = r7.source
                byte r1 = r1.readByte()
                r1 = r1 & 255(0xff, float:3.57E-43)
                byte r1 = (byte) r1
                okio.BufferedSource r2 = r7.source
                byte r2 = r2.readByte()
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                r7.flags = r2
                java.util.logging.Logger r2 = okhttp3.internal.http2.Http2Reader.logger
                java.util.logging.Level r3 = java.util.logging.Level.FINE
                boolean r2 = r2.isLoggable(r3)
                if (r2 == 0) goto L3f
                java.util.logging.Logger r2 = okhttp3.internal.http2.Http2Reader.logger
                int r3 = r7.streamId
                int r4 = r7.length
                byte r5 = r7.flags
                r6 = 1
                java.lang.String r3 = okhttp3.internal.http2.Http2.frameLog(r6, r3, r4, r1, r5)
                r2.fine(r3)
            L3f:
                okio.BufferedSource r2 = r7.source
                int r2 = r2.readInt()
                r3 = 2147483647(0x7fffffff, float:NaN)
                r2 = r2 & r3
                r7.streamId = r2
                r3 = 9
                if (r1 != r3) goto L5c
                if (r2 != r0) goto L52
                return
            L52:
                r0 = 0
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.String r1 = "TYPE_CONTINUATION streamId changed"
                java.io.IOException r0 = okhttp3.internal.http2.Http2.ioException(r1, r0)
                throw r0
            L5c:
                java.lang.Byte r0 = java.lang.Byte.valueOf(r1)
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.String r1 = "%s != TYPE_CONTINUATION"
                java.io.IOException r0 = okhttp3.internal.http2.Http2.ioException(r1, r0)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.ContinuationSource.readContinuationHeader():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int readMedium(okio.BufferedSource r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte r0 = r2.readByte()
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 16
            byte r1 = r2.readByte()
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            byte r2 = r2.readByte()
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readMedium(okio.BufferedSource):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int lengthWithoutPadding(int r1, byte r2, short r3) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = r2 & 8
            if (r2 == 0) goto Lb
            int r1 = r1 + (-1)
        Lb:
            if (r3 > r1) goto L10
            int r1 = r1 - r3
            short r1 = (short) r1
            return r1
        L10:
            java.lang.Short r2 = java.lang.Short.valueOf(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.String r2 = "PROTOCOL_ERROR padding %s > remaining length %s"
            java.io.IOException r1 = okhttp3.internal.http2.Http2.ioException(r2, r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.lengthWithoutPadding(int, byte, short):int");
    }
}
