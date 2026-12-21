package okhttp3.internal.http2;

import java.io.Closeable;
import java.util.logging.Logger;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes2.dex */
final class Http2Writer implements Closeable {
    private static final Logger logger;
    private final boolean client;
    private boolean closed;
    private final Buffer hpackBuffer;
    final Hpack.Writer hpackWriter;
    private int maxFrameSize;
    private final BufferedSink sink;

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
            okhttp3.internal.http2.Http2Writer.logger = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Http2Writer(okio.BufferedSink r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.sink = r2
            r1.client = r3
            okio.Buffer r2 = new okio.Buffer
            r2.<init>()
            r1.hpackBuffer = r2
            okhttp3.internal.http2.Hpack$Writer r3 = new okhttp3.internal.http2.Hpack$Writer
            r3.<init>(r2)
            r1.hpackWriter = r3
            r2 = 16384(0x4000, float:2.2959E-41)
            r1.maxFrameSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.<init>(okio.BufferedSink, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void connectionPreface() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.closed     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L3f
            boolean r0 = r3.client     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L10
            monitor-exit(r3)
            return
        L10:
            java.util.logging.Logger r0 = okhttp3.internal.http2.Http2Writer.logger     // Catch: java.lang.Throwable -> L47
            java.util.logging.Level r1 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> L47
            boolean r1 = r0.isLoggable(r1)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L2d
            java.lang.String r1 = ">> CONNECTION %s"
            okio.ByteString r2 = okhttp3.internal.http2.Http2.CONNECTION_PREFACE     // Catch: java.lang.Throwable -> L47
            java.lang.String r2 = r2.hex()     // Catch: java.lang.Throwable -> L47
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = okhttp3.internal.Util.format(r1, r2)     // Catch: java.lang.Throwable -> L47
            r0.fine(r1)     // Catch: java.lang.Throwable -> L47
        L2d:
            okio.BufferedSink r0 = r3.sink     // Catch: java.lang.Throwable -> L47
            okio.ByteString r1 = okhttp3.internal.http2.Http2.CONNECTION_PREFACE     // Catch: java.lang.Throwable -> L47
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Throwable -> L47
            r0.write(r1)     // Catch: java.lang.Throwable -> L47
            okio.BufferedSink r0 = r3.sink     // Catch: java.lang.Throwable -> L47
            r0.flush()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r3)
            return
        L3f:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = "closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L47
            throw r0     // Catch: java.lang.Throwable -> L47
        L47:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.connectionPreface():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void applyAndAckSettings(okhttp3.internal.http2.Settings r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.closed     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L2f
            int r0 = r2.maxFrameSize     // Catch: java.lang.Throwable -> L37
            int r0 = r3.getMaxFrameSize(r0)     // Catch: java.lang.Throwable -> L37
            r2.maxFrameSize = r0     // Catch: java.lang.Throwable -> L37
            int r0 = r3.getHeaderTableSize()     // Catch: java.lang.Throwable -> L37
            r1 = -1
            if (r0 == r1) goto L22
            okhttp3.internal.http2.Hpack$Writer r0 = r2.hpackWriter     // Catch: java.lang.Throwable -> L37
            int r3 = r3.getHeaderTableSize()     // Catch: java.lang.Throwable -> L37
            r0.setHeaderTableSizeSetting(r3)     // Catch: java.lang.Throwable -> L37
        L22:
            r3 = 4
            r0 = 1
            r1 = 0
            r2.frameHeader(r1, r1, r3, r0)     // Catch: java.lang.Throwable -> L37
            okio.BufferedSink r3 = r2.sink     // Catch: java.lang.Throwable -> L37
            r3.flush()     // Catch: java.lang.Throwable -> L37
            monitor-exit(r2)
            return
        L2f:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = "closed"
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L37
            throw r3     // Catch: java.lang.Throwable -> L37
        L37:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.applyAndAckSettings(okhttp3.internal.http2.Settings):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void pushPromise(int r8, int r9, java.util.List<okhttp3.internal.http2.Header> r10) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r7)
            boolean r0 = r7.closed     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto L44
            okhttp3.internal.http2.Hpack$Writer r0 = r7.hpackWriter     // Catch: java.lang.Throwable -> L4c
            r0.writeHeaders(r10)     // Catch: java.lang.Throwable -> L4c
            okio.Buffer r10 = r7.hpackBuffer     // Catch: java.lang.Throwable -> L4c
            long r0 = r10.size()     // Catch: java.lang.Throwable -> L4c
            int r10 = r7.maxFrameSize     // Catch: java.lang.Throwable -> L4c
            r2 = 4
            int r10 = r10 - r2
            long r3 = (long) r10     // Catch: java.lang.Throwable -> L4c
            long r3 = java.lang.Math.min(r3, r0)     // Catch: java.lang.Throwable -> L4c
            int r10 = (int) r3     // Catch: java.lang.Throwable -> L4c
            long r3 = (long) r10     // Catch: java.lang.Throwable -> L4c
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 != 0) goto L26
            r6 = r2
            goto L27
        L26:
            r6 = 0
        L27:
            int r10 = r10 + r2
            r2 = 5
            r7.frameHeader(r8, r10, r2, r6)     // Catch: java.lang.Throwable -> L4c
            okio.BufferedSink r10 = r7.sink     // Catch: java.lang.Throwable -> L4c
            r2 = 2147483647(0x7fffffff, float:NaN)
            r9 = r9 & r2
            r10.writeInt(r9)     // Catch: java.lang.Throwable -> L4c
            okio.BufferedSink r9 = r7.sink     // Catch: java.lang.Throwable -> L4c
            okio.Buffer r10 = r7.hpackBuffer     // Catch: java.lang.Throwable -> L4c
            r9.write(r10, r3)     // Catch: java.lang.Throwable -> L4c
            if (r5 <= 0) goto L42
            long r0 = r0 - r3
            r7.writeContinuationFrames(r8, r0)     // Catch: java.lang.Throwable -> L4c
        L42:
            monitor-exit(r7)
            return
        L44:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L4c
            java.lang.String r9 = "closed"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L4c
            throw r8     // Catch: java.lang.Throwable -> L4c
        L4c:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.pushPromise(int, int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void flush() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.closed     // Catch: java.lang.Throwable -> L19
            if (r0 != 0) goto L11
            okio.BufferedSink r0 = r2.sink     // Catch: java.lang.Throwable -> L19
            r0.flush()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)
            return
        L11:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L19
            java.lang.String r1 = "closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L19
            throw r0     // Catch: java.lang.Throwable -> L19
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.flush():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void synStream(boolean r2, int r3, int r4, java.util.List<okhttp3.internal.http2.Header> r5) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r4 = r1.closed     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto Lf
            r1.headers(r2, r3, r5)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        Lf:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = "closed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L17
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.synStream(boolean, int, int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void synReply(boolean r2, int r3, java.util.List<okhttp3.internal.http2.Header> r4) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.closed     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto Lf
            r1.headers(r2, r3, r4)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        Lf:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = "closed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L17
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.synReply(boolean, int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void headers(int r2, java.util.List<okhttp3.internal.http2.Header> r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.closed     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L10
            r0 = 0
            r1.headers(r0, r2, r3)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r1)
            return
        L10:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = "closed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L18
            throw r2     // Catch: java.lang.Throwable -> L18
        L18:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.headers(int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void rstStream(int r4, okhttp3.internal.http2.ErrorCode r5) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.closed     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L29
            int r0 = r5.httpCode     // Catch: java.lang.Throwable -> L31
            r1 = -1
            if (r0 == r1) goto L23
            r0 = 3
            r1 = 0
            r2 = 4
            r3.frameHeader(r4, r2, r0, r1)     // Catch: java.lang.Throwable -> L31
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L31
            int r5 = r5.httpCode     // Catch: java.lang.Throwable -> L31
            r4.writeInt(r5)     // Catch: java.lang.Throwable -> L31
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L31
            r4.flush()     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)
            return
        L23:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L31
            r4.<init>()     // Catch: java.lang.Throwable -> L31
            throw r4     // Catch: java.lang.Throwable -> L31
        L29:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L31
            throw r4     // Catch: java.lang.Throwable -> L31
        L31:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.rstStream(int, okhttp3.internal.http2.ErrorCode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int maxDataLength() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.maxFrameSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.maxDataLength():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void data(boolean r2, int r3, okio.Buffer r4, int r5) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.closed     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L15
            if (r2 == 0) goto Lf
            r2 = 1
            byte r2 = (byte) r2     // Catch: java.lang.Throwable -> L1d
            goto L10
        Lf:
            r2 = 0
        L10:
            r1.dataFrame(r3, r2, r4, r5)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r1)
            return
        L15:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = "closed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1d
            throw r2     // Catch: java.lang.Throwable -> L1d
        L1d:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.data(boolean, int, okio.Buffer, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void dataFrame(int r3, byte r4, okio.Buffer r5, int r6) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.frameHeader(r3, r6, r0, r4)
            if (r6 <= 0) goto L11
            okio.BufferedSink r3 = r2.sink
            long r0 = (long) r6
            r3.write(r5, r0)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.dataFrame(int, byte, okio.Buffer, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void settings(okhttp3.internal.http2.Settings r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            boolean r0 = r4.closed     // Catch: java.lang.Throwable -> L4a
            if (r0 != 0) goto L42
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L4a
            int r0 = r0 * 6
            r1 = 0
            r2 = 4
            r4.frameHeader(r1, r0, r2, r1)     // Catch: java.lang.Throwable -> L4a
        L15:
            r0 = 10
            if (r1 >= r0) goto L3b
            boolean r0 = r5.isSet(r1)     // Catch: java.lang.Throwable -> L4a
            if (r0 != 0) goto L20
            goto L38
        L20:
            if (r1 != r2) goto L24
            r0 = 3
            goto L2a
        L24:
            r0 = 7
            if (r1 != r0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            okio.BufferedSink r3 = r4.sink     // Catch: java.lang.Throwable -> L4a
            r3.writeShort(r0)     // Catch: java.lang.Throwable -> L4a
            okio.BufferedSink r0 = r4.sink     // Catch: java.lang.Throwable -> L4a
            int r3 = r5.get(r1)     // Catch: java.lang.Throwable -> L4a
            r0.writeInt(r3)     // Catch: java.lang.Throwable -> L4a
        L38:
            int r1 = r1 + 1
            goto L15
        L3b:
            okio.BufferedSink r5 = r4.sink     // Catch: java.lang.Throwable -> L4a
            r5.flush()     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r4)
            return
        L42:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = "closed"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L4a
            throw r5     // Catch: java.lang.Throwable -> L4a
        L4a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.settings(okhttp3.internal.http2.Settings):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void ping(boolean r4, int r5, int r6) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.closed     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L22
            r0 = 0
            r1 = 8
            r2 = 6
            r3.frameHeader(r0, r1, r2, r4)     // Catch: java.lang.Throwable -> L2a
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L2a
            r4.writeInt(r5)     // Catch: java.lang.Throwable -> L2a
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L2a
            r4.writeInt(r6)     // Catch: java.lang.Throwable -> L2a
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L2a
            r4.flush()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r3)
            return
        L22:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L2a
            throw r4     // Catch: java.lang.Throwable -> L2a
        L2a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.ping(boolean, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void goAway(int r4, okhttp3.internal.http2.ErrorCode r5, byte[] r6) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.closed     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L3b
            int r0 = r5.httpCode     // Catch: java.lang.Throwable -> L43
            r1 = -1
            r2 = 0
            if (r0 == r1) goto L32
            int r0 = r6.length     // Catch: java.lang.Throwable -> L43
            int r0 = r0 + 8
            r1 = 7
            r3.frameHeader(r2, r0, r1, r2)     // Catch: java.lang.Throwable -> L43
            okio.BufferedSink r0 = r3.sink     // Catch: java.lang.Throwable -> L43
            r0.writeInt(r4)     // Catch: java.lang.Throwable -> L43
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L43
            int r5 = r5.httpCode     // Catch: java.lang.Throwable -> L43
            r4.writeInt(r5)     // Catch: java.lang.Throwable -> L43
            int r4 = r6.length     // Catch: java.lang.Throwable -> L43
            if (r4 <= 0) goto L2b
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L43
            r4.write(r6)     // Catch: java.lang.Throwable -> L43
        L2b:
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L43
            r4.flush()     // Catch: java.lang.Throwable -> L43
            monitor-exit(r3)
            return
        L32:
            java.lang.String r4 = "errorCode.httpCode == -1"
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L43
            java.lang.IllegalArgumentException r4 = okhttp3.internal.http2.Http2.illegalArgument(r4, r5)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L3b:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L43:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.goAway(int, okhttp3.internal.http2.ErrorCode, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void windowUpdate(int r4, long r5) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.closed     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto L3a
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L2b
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L2b
            r0 = 8
            r1 = 0
            r2 = 4
            r3.frameHeader(r4, r2, r0, r1)     // Catch: java.lang.Throwable -> L42
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L42
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L42
            r4.writeInt(r5)     // Catch: java.lang.Throwable -> L42
            okio.BufferedSink r4 = r3.sink     // Catch: java.lang.Throwable -> L42
            r4.flush()     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)
            return
        L2b:
            java.lang.String r4 = "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s"
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L42
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L42
            java.lang.IllegalArgumentException r4 = okhttp3.internal.http2.Http2.illegalArgument(r4, r5)     // Catch: java.lang.Throwable -> L42
            throw r4     // Catch: java.lang.Throwable -> L42
        L3a:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L42
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L42
            throw r4     // Catch: java.lang.Throwable -> L42
        L42:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.windowUpdate(int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void frameHeader(int r3, int r4, byte r5, byte r6) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.logging.Logger r0 = okhttp3.internal.http2.Http2Writer.logger
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            boolean r1 = r0.isLoggable(r1)
            if (r1 == 0) goto L17
            r1 = 0
            java.lang.String r1 = okhttp3.internal.http2.Http2.frameLog(r1, r3, r4, r5, r6)
            r0.fine(r1)
        L17:
            int r0 = r2.maxFrameSize
            if (r4 > r0) goto L4c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r3
            if (r0 != 0) goto L3d
            okio.BufferedSink r0 = r2.sink
            writeMedium(r0, r4)
            okio.BufferedSink r4 = r2.sink
            r5 = r5 & 255(0xff, float:3.57E-43)
            r4.writeByte(r5)
            okio.BufferedSink r4 = r2.sink
            r5 = r6 & 255(0xff, float:3.57E-43)
            r4.writeByte(r5)
            okio.BufferedSink r4 = r2.sink
            r5 = 2147483647(0x7fffffff, float:NaN)
            r3 = r3 & r5
            r4.writeInt(r3)
            return
        L3d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "reserved bit set: %s"
            java.lang.IllegalArgumentException r3 = okhttp3.internal.http2.Http2.illegalArgument(r4, r3)
            throw r3
        L4c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            java.lang.String r4 = "FRAME_SIZE_ERROR length > %d: %d"
            java.lang.IllegalArgumentException r3 = okhttp3.internal.http2.Http2.illegalArgument(r4, r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.frameHeader(int, int, byte, byte):void");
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
    public synchronized void close() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 1
            r1.closed = r0     // Catch: java.lang.Throwable -> L10
            okio.BufferedSink r0 = r1.sink     // Catch: java.lang.Throwable -> L10
            r0.close()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void writeMedium(okio.BufferedSink r1, int r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2 >>> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.writeByte(r0)
            int r0 = r2 >>> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.writeByte(r0)
            r2 = r2 & 255(0xff, float:3.57E-43)
            r1.writeByte(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.writeMedium(okio.BufferedSink, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeContinuationFrames(int r6, long r7) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 <= 0) goto L29
            int r2 = r5.maxFrameSize
            long r2 = (long) r2
            long r2 = java.lang.Math.min(r2, r7)
            int r2 = (int) r2
            long r3 = (long) r2
            long r7 = r7 - r3
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r1 = 9
            r5.frameHeader(r6, r2, r1, r0)
            okio.BufferedSink r0 = r5.sink
            okio.Buffer r1 = r5.hpackBuffer
            r0.write(r1, r3)
            goto L5
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.writeContinuationFrames(int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void headers(boolean r7, int r8, java.util.List<okhttp3.internal.http2.Header> r9) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.closed
            if (r0 != 0) goto L3b
            okhttp3.internal.http2.Hpack$Writer r0 = r6.hpackWriter
            r0.writeHeaders(r9)
            okio.Buffer r9 = r6.hpackBuffer
            long r0 = r9.size()
            int r9 = r6.maxFrameSize
            long r2 = (long) r9
            long r2 = java.lang.Math.min(r2, r0)
            int r9 = (int) r2
            long r2 = (long) r9
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L23
            r5 = 4
            goto L24
        L23:
            r5 = 0
        L24:
            if (r7 == 0) goto L29
            r7 = r5 | 1
            byte r5 = (byte) r7
        L29:
            r7 = 1
            r6.frameHeader(r8, r9, r7, r5)
            okio.BufferedSink r7 = r6.sink
            okio.Buffer r9 = r6.hpackBuffer
            r7.write(r9, r2)
            if (r4 <= 0) goto L3a
            long r0 = r0 - r2
            r6.writeContinuationFrames(r8, r0)
        L3a:
            return
        L3b:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "closed"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Writer.headers(boolean, int, java.util.List):void");
    }
}
