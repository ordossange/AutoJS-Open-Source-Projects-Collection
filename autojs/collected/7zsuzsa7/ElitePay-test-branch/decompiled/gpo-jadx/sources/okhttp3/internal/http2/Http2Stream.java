package okhttp3.internal.http2;

import java.util.List;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public final class Http2Stream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    long bytesLeftInWriteWindow;
    final Http2Connection connection;
    ErrorCode errorCode;
    private boolean hasResponseHeaders;
    final int id;
    final StreamTimeout readTimeout;
    private final List<Header> requestHeaders;
    private List<Header> responseHeaders;
    final FramingSink sink;
    private final FramingSource source;
    long unacknowledgedBytesRead;
    final StreamTimeout writeTimeout;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Http2Stream(int r3, okhttp3.internal.http2.Http2Connection r4, boolean r5, boolean r6, java.util.List<okhttp3.internal.http2.Header> r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.unacknowledgedBytesRead = r0
            okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = new okhttp3.internal.http2.Http2Stream$StreamTimeout
            r0.<init>(r2)
            r2.readTimeout = r0
            okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = new okhttp3.internal.http2.Http2Stream$StreamTimeout
            r0.<init>(r2)
            r2.writeTimeout = r0
            r0 = 0
            r2.errorCode = r0
            if (r4 == 0) goto L52
            if (r7 == 0) goto L4a
            r2.id = r3
            r2.connection = r4
            okhttp3.internal.http2.Settings r3 = r4.peerSettings
            int r3 = r3.getInitialWindowSize()
            long r0 = (long) r3
            r2.bytesLeftInWriteWindow = r0
            okhttp3.internal.http2.Http2Stream$FramingSource r3 = new okhttp3.internal.http2.Http2Stream$FramingSource
            okhttp3.internal.http2.Settings r4 = r4.okHttpSettings
            int r4 = r4.getInitialWindowSize()
            long r0 = (long) r4
            r3.<init>(r2, r0)
            r2.source = r3
            okhttp3.internal.http2.Http2Stream$FramingSink r4 = new okhttp3.internal.http2.Http2Stream$FramingSink
            r4.<init>(r2)
            r2.sink = r4
            r3.finished = r6
            r4.finished = r5
            r2.requestHeaders = r7
            return
        L4a:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "requestHeaders == null"
            r3.<init>(r4)
            throw r3
        L52:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "connection == null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.<init>(int, okhttp3.internal.http2.Http2Connection, boolean, boolean, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.id
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.getId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean isOpen() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            okhttp3.internal.http2.ErrorCode r0 = r2.errorCode     // Catch: java.lang.Throwable -> L2e
            r1 = 0
            if (r0 == 0) goto Ld
            monitor-exit(r2)
            return r1
        Ld:
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.finished     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L19
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.closed     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L2b
        L19:
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.finished     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L25
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.closed     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L2b
        L25:
            boolean r0 = r2.hasResponseHeaders     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L2b
            monitor-exit(r2)
            return r1
        L2b:
            monitor-exit(r2)
            r0 = 1
            return r0
        L2e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.isOpen():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLocallyInitiated() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.id
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = r2
        Lf:
            okhttp3.internal.http2.Http2Connection r3 = r4.connection
            boolean r3 = r3.client
            if (r3 != r0) goto L16
            goto L17
        L16:
            r1 = r2
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.isLocallyInitiated():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.internal.http2.Http2Connection getConnection() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Connection r0 = r1.connection
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.getConnection():okhttp3.internal.http2.Http2Connection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<okhttp3.internal.http2.Header> getRequestHeaders() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<okhttp3.internal.http2.Header> r0 = r1.requestHeaders
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.getRequestHeaders():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized java.util.List<okhttp3.internal.http2.Header> takeResponseHeaders() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.isLocallyInitiated()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L3a
            okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r2.readTimeout     // Catch: java.lang.Throwable -> L42
            r0.enter()     // Catch: java.lang.Throwable -> L42
        L11:
            java.util.List<okhttp3.internal.http2.Header> r0 = r2.responseHeaders     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto L1d
            okhttp3.internal.http2.ErrorCode r0 = r2.errorCode     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto L1d
            r2.waitForIo()     // Catch: java.lang.Throwable -> L33
            goto L11
        L1d:
            okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r2.readTimeout     // Catch: java.lang.Throwable -> L42
            r0.exitAndThrowIfTimedOut()     // Catch: java.lang.Throwable -> L42
            java.util.List<okhttp3.internal.http2.Header> r0 = r2.responseHeaders     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L2b
            r1 = 0
            r2.responseHeaders = r1     // Catch: java.lang.Throwable -> L42
            monitor-exit(r2)
            return r0
        L2b:
            okhttp3.internal.http2.StreamResetException r0 = new okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L42
            okhttp3.internal.http2.ErrorCode r1 = r2.errorCode     // Catch: java.lang.Throwable -> L42
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L42
            throw r0     // Catch: java.lang.Throwable -> L42
        L33:
            r0 = move-exception
            okhttp3.internal.http2.Http2Stream$StreamTimeout r1 = r2.readTimeout     // Catch: java.lang.Throwable -> L42
            r1.exitAndThrowIfTimedOut()     // Catch: java.lang.Throwable -> L42
            throw r0     // Catch: java.lang.Throwable -> L42
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "servers cannot read response headers"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L42
            throw r0     // Catch: java.lang.Throwable -> L42
        L42:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.takeResponseHeaders():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized okhttp3.internal.http2.ErrorCode getErrorCode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            okhttp3.internal.http2.ErrorCode r0 = r1.errorCode     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.getErrorCode():okhttp3.internal.http2.ErrorCode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sendResponseHeaders(java.util.List<okhttp3.internal.http2.Header> r3, boolean r4) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L26
            monitor-enter(r2)
            r0 = 1
            r2.hasResponseHeaders = r0     // Catch: java.lang.Throwable -> L23
            if (r4 != 0) goto L12
            okhttp3.internal.http2.Http2Stream$FramingSink r4 = r2.sink     // Catch: java.lang.Throwable -> L23
            r4.finished = r0     // Catch: java.lang.Throwable -> L23
            goto L13
        L12:
            r0 = 0
        L13:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            okhttp3.internal.http2.Http2Connection r4 = r2.connection
            int r1 = r2.id
            r4.writeSynReply(r1, r0, r3)
            if (r0 == 0) goto L22
            okhttp3.internal.http2.Http2Connection r3 = r2.connection
            r3.flush()
        L22:
            return
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "responseHeaders == null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.sendResponseHeaders(java.util.List, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Timeout readTimeout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r1.readTimeout
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.readTimeout():okio.Timeout");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Timeout writeTimeout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r1.writeTimeout
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.writeTimeout():okio.Timeout");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Source getSource() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r1.source
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.getSource():okio.Source");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Sink getSink() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.hasResponseHeaders     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L19
            boolean r0 = r2.isLocallyInitiated()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L11
            goto L19
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = "reply before requesting the sink"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1d
            throw r0     // Catch: java.lang.Throwable -> L1d
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink
            return r0
        L1d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.getSink():okio.Sink");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void close(okhttp3.internal.http2.ErrorCode r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.closeInternal(r3)
            if (r0 != 0) goto Lc
            return
        Lc:
            okhttp3.internal.http2.Http2Connection r0 = r2.connection
            int r1 = r2.id
            r0.writeSynReset(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.close(okhttp3.internal.http2.ErrorCode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void closeLater(okhttp3.internal.http2.ErrorCode r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.closeInternal(r3)
            if (r0 != 0) goto Lc
            return
        Lc:
            okhttp3.internal.http2.Http2Connection r0 = r2.connection
            int r1 = r2.id
            r0.writeSynResetLater(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.closeLater(okhttp3.internal.http2.ErrorCode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean closeInternal(okhttp3.internal.http2.ErrorCode r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            okhttp3.internal.http2.ErrorCode r0 = r2.errorCode     // Catch: java.lang.Throwable -> L2a
            r1 = 0
            if (r0 == 0) goto Ld
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            return r1
        Ld:
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.finished     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L1b
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.finished     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L1b
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            return r1
        L1b:
            r2.errorCode = r3     // Catch: java.lang.Throwable -> L2a
            r2.notifyAll()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            okhttp3.internal.http2.Http2Connection r3 = r2.connection
            int r0 = r2.id
            r3.removeStream(r0)
            r3 = 1
            return r3
        L2a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.closeInternal(okhttp3.internal.http2.ErrorCode):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void receiveHeaders(java.util.List<okhttp3.internal.http2.Header> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            r0 = 1
            r3.hasResponseHeaders = r0     // Catch: java.lang.Throwable -> L35
            java.util.List<okhttp3.internal.http2.Header> r1 = r3.responseHeaders     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L17
            r3.responseHeaders = r4     // Catch: java.lang.Throwable -> L35
            boolean r0 = r3.isOpen()     // Catch: java.lang.Throwable -> L35
            r3.notifyAll()     // Catch: java.lang.Throwable -> L35
            goto L2a
        L17:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L35
            r1.<init>()     // Catch: java.lang.Throwable -> L35
            java.util.List<okhttp3.internal.http2.Header> r2 = r3.responseHeaders     // Catch: java.lang.Throwable -> L35
            r1.addAll(r2)     // Catch: java.lang.Throwable -> L35
            r2 = 0
            r1.add(r2)     // Catch: java.lang.Throwable -> L35
            r1.addAll(r4)     // Catch: java.lang.Throwable -> L35
            r3.responseHeaders = r1     // Catch: java.lang.Throwable -> L35
        L2a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L34
            okhttp3.internal.http2.Http2Connection r4 = r3.connection
            int r0 = r3.id
            r4.removeStream(r0)
        L34:
            return
        L35:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.receiveHeaders(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void receiveData(okio.BufferedSource r4, int r5) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r3.source
            long r1 = (long) r5
            r0.receive(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.receiveData(okio.BufferedSource, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void receiveFin() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L1d
            r1 = 1
            r0.finished = r1     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r2.isOpen()     // Catch: java.lang.Throwable -> L1d
            r2.notifyAll()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1c
            okhttp3.internal.http2.Http2Connection r0 = r2.connection
            int r1 = r2.id
            r0.removeStream(r1)
        L1c:
            return
        L1d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.receiveFin():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void receiveRstStream(okhttp3.internal.http2.ErrorCode r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            okhttp3.internal.http2.ErrorCode r0 = r1.errorCode     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto Lf
            r1.errorCode = r2     // Catch: java.lang.Throwable -> L11
            r1.notifyAll()     // Catch: java.lang.Throwable -> L11
        Lf:
            monitor-exit(r1)
            return
        L11:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.receiveRstStream(okhttp3.internal.http2.ErrorCode):void");
    }

    private final class FramingSource implements Source {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        boolean closed;
        boolean finished;
        private final long maxByteCount;
        private final Buffer readBuffer;
        private final Buffer receiveBuffer;
        final /* synthetic */ Http2Stream this$0;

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
                java.lang.Class<okhttp3.internal.http2.Http2Stream> r0 = okhttp3.internal.http2.Http2Stream.class
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FramingSource(okhttp3.internal.http2.Http2Stream r2, long r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                okio.Buffer r2 = new okio.Buffer
                r2.<init>()
                r1.receiveBuffer = r2
                okio.Buffer r2 = new okio.Buffer
                r2.<init>()
                r1.readBuffer = r2
                r1.maxByteCount = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.<init>(okhttp3.internal.http2.Http2Stream, long):void");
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
        public long read(okio.Buffer r8, long r9) throws java.io.IOException {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r2 < 0) goto La1
                okhttp3.internal.http2.Http2Stream r2 = r7.this$0
                monitor-enter(r2)
                r7.waitUntilReadable()     // Catch: java.lang.Throwable -> L9e
                r7.checkNotClosed()     // Catch: java.lang.Throwable -> L9e
                okio.Buffer r3 = r7.readBuffer     // Catch: java.lang.Throwable -> L9e
                long r3 = r3.size()     // Catch: java.lang.Throwable -> L9e
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 != 0) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L9e
                r8 = -1
                return r8
            L22:
                okio.Buffer r3 = r7.readBuffer     // Catch: java.lang.Throwable -> L9e
                long r4 = r3.size()     // Catch: java.lang.Throwable -> L9e
                long r9 = java.lang.Math.min(r9, r4)     // Catch: java.lang.Throwable -> L9e
                long r8 = r3.read(r8, r9)     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r10 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                long r3 = r10.unacknowledgedBytesRead     // Catch: java.lang.Throwable -> L9e
                long r3 = r3 + r8
                r10.unacknowledgedBytesRead = r3     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r10 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                long r3 = r10.unacknowledgedBytesRead     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r10 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Connection r10 = r10.connection     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Settings r10 = r10.okHttpSettings     // Catch: java.lang.Throwable -> L9e
                int r10 = r10.getInitialWindowSize()     // Catch: java.lang.Throwable -> L9e
                int r10 = r10 / 2
                long r5 = (long) r10     // Catch: java.lang.Throwable -> L9e
                int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r10 < 0) goto L5f
                okhttp3.internal.http2.Http2Stream r10 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Connection r10 = r10.connection     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r3 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                int r3 = r3.id     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r4 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                long r4 = r4.unacknowledgedBytesRead     // Catch: java.lang.Throwable -> L9e
                r10.writeWindowUpdateLater(r3, r4)     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r10 = r7.this$0     // Catch: java.lang.Throwable -> L9e
                r10.unacknowledgedBytesRead = r0     // Catch: java.lang.Throwable -> L9e
            L5f:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L9e
                okhttp3.internal.http2.Http2Stream r10 = r7.this$0
                okhttp3.internal.http2.Http2Connection r10 = r10.connection
                monitor-enter(r10)
                okhttp3.internal.http2.Http2Stream r2 = r7.this$0     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Connection r2 = r2.connection     // Catch: java.lang.Throwable -> L9b
                long r3 = r2.unacknowledgedBytesRead     // Catch: java.lang.Throwable -> L9b
                long r3 = r3 + r8
                r2.unacknowledgedBytesRead = r3     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Stream r2 = r7.this$0     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Connection r2 = r2.connection     // Catch: java.lang.Throwable -> L9b
                long r2 = r2.unacknowledgedBytesRead     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Stream r4 = r7.this$0     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Connection r4 = r4.connection     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Settings r4 = r4.okHttpSettings     // Catch: java.lang.Throwable -> L9b
                int r4 = r4.getInitialWindowSize()     // Catch: java.lang.Throwable -> L9b
                int r4 = r4 / 2
                long r4 = (long) r4     // Catch: java.lang.Throwable -> L9b
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto L99
                okhttp3.internal.http2.Http2Stream r2 = r7.this$0     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Connection r2 = r2.connection     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Stream r3 = r7.this$0     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Connection r3 = r3.connection     // Catch: java.lang.Throwable -> L9b
                long r3 = r3.unacknowledgedBytesRead     // Catch: java.lang.Throwable -> L9b
                r5 = 0
                r2.writeWindowUpdateLater(r5, r3)     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Stream r2 = r7.this$0     // Catch: java.lang.Throwable -> L9b
                okhttp3.internal.http2.Http2Connection r2 = r2.connection     // Catch: java.lang.Throwable -> L9b
                r2.unacknowledgedBytesRead = r0     // Catch: java.lang.Throwable -> L9b
            L99:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L9b
                return r8
            L9b:
                r8 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L9b
                throw r8
            L9e:
                r8 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L9e
                throw r8
            La1:
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "byteCount < 0: "
                r0.<init>(r1)
                java.lang.StringBuilder r9 = r0.append(r9)
                java.lang.String r9 = r9.toString()
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.read(okio.Buffer, long):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void waitUntilReadable() throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r4.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r0.readTimeout
                r0.enter()
            Lc:
                okio.Buffer r0 = r4.readBuffer     // Catch: java.lang.Throwable -> L34
                long r0 = r0.size()     // Catch: java.lang.Throwable -> L34
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L2c
                boolean r0 = r4.finished     // Catch: java.lang.Throwable -> L34
                if (r0 != 0) goto L2c
                boolean r0 = r4.closed     // Catch: java.lang.Throwable -> L34
                if (r0 != 0) goto L2c
                okhttp3.internal.http2.Http2Stream r0 = r4.this$0     // Catch: java.lang.Throwable -> L34
                okhttp3.internal.http2.ErrorCode r0 = r0.errorCode     // Catch: java.lang.Throwable -> L34
                if (r0 != 0) goto L2c
                okhttp3.internal.http2.Http2Stream r0 = r4.this$0     // Catch: java.lang.Throwable -> L34
                r0.waitForIo()     // Catch: java.lang.Throwable -> L34
                goto Lc
            L2c:
                okhttp3.internal.http2.Http2Stream r0 = r4.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r0.readTimeout
                r0.exitAndThrowIfTimedOut()
                return
            L34:
                r0 = move-exception
                okhttp3.internal.http2.Http2Stream r1 = r4.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r1 = r1.readTimeout
                r1.exitAndThrowIfTimedOut()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.waitUntilReadable():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void receive(okio.BufferedSource r10, long r11) throws java.io.IOException {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r2 <= 0) goto L6e
                okhttp3.internal.http2.Http2Stream r2 = r9.this$0
                monitor-enter(r2)
                boolean r3 = r9.finished     // Catch: java.lang.Throwable -> L6b
                okio.Buffer r4 = r9.readBuffer     // Catch: java.lang.Throwable -> L6b
                long r4 = r4.size()     // Catch: java.lang.Throwable -> L6b
                long r4 = r4 + r11
                long r6 = r9.maxByteCount     // Catch: java.lang.Throwable -> L6b
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                r5 = 1
                r6 = 0
                if (r4 <= 0) goto L21
                r4 = r5
                goto L22
            L21:
                r4 = r6
            L22:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L6b
                if (r4 == 0) goto L30
                r10.skip(r11)
                okhttp3.internal.http2.Http2Stream r10 = r9.this$0
                okhttp3.internal.http2.ErrorCode r11 = okhttp3.internal.http2.ErrorCode.FLOW_CONTROL_ERROR
                r10.closeLater(r11)
                return
            L30:
                if (r3 == 0) goto L36
                r10.skip(r11)
                return
            L36:
                okio.Buffer r2 = r9.receiveBuffer
                long r2 = r10.read(r2, r11)
                r7 = -1
                int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r4 == 0) goto L65
                long r11 = r11 - r2
                okhttp3.internal.http2.Http2Stream r2 = r9.this$0
                monitor-enter(r2)
                okio.Buffer r3 = r9.readBuffer     // Catch: java.lang.Throwable -> L62
                long r3 = r3.size()     // Catch: java.lang.Throwable -> L62
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 != 0) goto L51
                goto L52
            L51:
                r5 = r6
            L52:
                okio.Buffer r0 = r9.readBuffer     // Catch: java.lang.Throwable -> L62
                okio.Buffer r1 = r9.receiveBuffer     // Catch: java.lang.Throwable -> L62
                r0.writeAll(r1)     // Catch: java.lang.Throwable -> L62
                if (r5 == 0) goto L60
                okhttp3.internal.http2.Http2Stream r0 = r9.this$0     // Catch: java.lang.Throwable -> L62
                r0.notifyAll()     // Catch: java.lang.Throwable -> L62
            L60:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L62
                goto L5
            L62:
                r10 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L62
                throw r10
            L65:
                java.io.EOFException r10 = new java.io.EOFException
                r10.<init>()
                throw r10
            L6b:
                r10 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L6b
                throw r10
            L6e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.receive(okio.BufferedSource, long):void");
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
                okhttp3.internal.http2.Http2Stream r0 = r1.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r0.readTimeout
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.timeout():okio.Timeout");
        }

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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r2.this$0
                monitor-enter(r0)
                r1 = 1
                r2.closed = r1     // Catch: java.lang.Throwable -> L1c
                okio.Buffer r1 = r2.readBuffer     // Catch: java.lang.Throwable -> L1c
                r1.clear()     // Catch: java.lang.Throwable -> L1c
                okhttp3.internal.http2.Http2Stream r1 = r2.this$0     // Catch: java.lang.Throwable -> L1c
                r1.notifyAll()     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
                okhttp3.internal.http2.Http2Stream r0 = r2.this$0
                r0.cancelStreamIfNecessary()
                return
            L1c:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.close():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void checkNotClosed() throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.closed
                if (r0 != 0) goto L1a
                okhttp3.internal.http2.Http2Stream r0 = r2.this$0
                okhttp3.internal.http2.ErrorCode r0 = r0.errorCode
                if (r0 != 0) goto L10
                return
            L10:
                okhttp3.internal.http2.StreamResetException r0 = new okhttp3.internal.http2.StreamResetException
                okhttp3.internal.http2.Http2Stream r1 = r2.this$0
                okhttp3.internal.http2.ErrorCode r1 = r1.errorCode
                r0.<init>(r1)
                throw r0
            L1a:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r1 = "stream closed"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.checkNotClosed():void");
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
    void cancelStreamIfNecessary() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.finished     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L20
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.closed     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L20
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.finished     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L1e
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.closed     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L20
        L1e:
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            boolean r1 = r2.isOpen()     // Catch: java.lang.Throwable -> L38
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2e
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.CANCEL
            r2.close(r0)
            goto L37
        L2e:
            if (r1 != 0) goto L37
            okhttp3.internal.http2.Http2Connection r0 = r2.connection
            int r1 = r2.id
            r0.removeStream(r1)
        L37:
            return
        L38:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.cancelStreamIfNecessary():void");
    }

    final class FramingSink implements Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final long EMIT_BUFFER_SIZE = 16384;
        boolean closed;
        boolean finished;
        private final Buffer sendBuffer;
        final /* synthetic */ Http2Stream this$0;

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
                java.lang.Class<okhttp3.internal.http2.Http2Stream> r0 = okhttp3.internal.http2.Http2Stream.class
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FramingSink(okhttp3.internal.http2.Http2Stream r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                okio.Buffer r2 = new okio.Buffer
                r2.<init>()
                r1.sendBuffer = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.<init>(okhttp3.internal.http2.Http2Stream):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink
        public void write(okio.Buffer r3, long r4) throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Buffer r0 = r2.sendBuffer
                r0.write(r3, r4)
            La:
                okio.Buffer r3 = r2.sendBuffer
                long r3 = r3.size()
                r0 = 16384(0x4000, double:8.095E-320)
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 < 0) goto L1b
                r3 = 0
                r2.emitFrame(r3)
                goto La
            L1b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.write(okio.Buffer, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void emitFrame(boolean r12) throws java.io.IOException {
            /*
                r11 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r11.this$0
                monitor-enter(r0)
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream$StreamTimeout r1 = r1.writeTimeout     // Catch: java.lang.Throwable -> L8d
                r1.enter()     // Catch: java.lang.Throwable -> L8d
            Lf:
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L84
                long r1 = r1.bytesLeftInWriteWindow     // Catch: java.lang.Throwable -> L84
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 > 0) goto L2d
                boolean r1 = r11.finished     // Catch: java.lang.Throwable -> L84
                if (r1 != 0) goto L2d
                boolean r1 = r11.closed     // Catch: java.lang.Throwable -> L84
                if (r1 != 0) goto L2d
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L84
                okhttp3.internal.http2.ErrorCode r1 = r1.errorCode     // Catch: java.lang.Throwable -> L84
                if (r1 != 0) goto L2d
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L84
                r1.waitForIo()     // Catch: java.lang.Throwable -> L84
                goto Lf
            L2d:
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream$StreamTimeout r1 = r1.writeTimeout     // Catch: java.lang.Throwable -> L8d
                r1.exitAndThrowIfTimedOut()     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L8d
                r1.checkOutNotClosed()     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L8d
                long r1 = r1.bytesLeftInWriteWindow     // Catch: java.lang.Throwable -> L8d
                okio.Buffer r3 = r11.sendBuffer     // Catch: java.lang.Throwable -> L8d
                long r3 = r3.size()     // Catch: java.lang.Throwable -> L8d
                long r9 = java.lang.Math.min(r1, r3)     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L8d
                long r2 = r1.bytesLeftInWriteWindow     // Catch: java.lang.Throwable -> L8d
                long r2 = r2 - r9
                r1.bytesLeftInWriteWindow = r2     // Catch: java.lang.Throwable -> L8d
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream r0 = r11.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r0.writeTimeout
                r0.enter()
                okhttp3.internal.http2.Http2Stream r0 = r11.this$0     // Catch: java.lang.Throwable -> L7b
                okhttp3.internal.http2.Http2Connection r5 = r0.connection     // Catch: java.lang.Throwable -> L7b
                okhttp3.internal.http2.Http2Stream r0 = r11.this$0     // Catch: java.lang.Throwable -> L7b
                int r6 = r0.id     // Catch: java.lang.Throwable -> L7b
                if (r12 == 0) goto L6c
                okio.Buffer r12 = r11.sendBuffer     // Catch: java.lang.Throwable -> L7b
                long r0 = r12.size()     // Catch: java.lang.Throwable -> L7b
                int r12 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r12 != 0) goto L6c
                r12 = 1
                goto L6d
            L6c:
                r12 = 0
            L6d:
                r7 = r12
                okio.Buffer r8 = r11.sendBuffer     // Catch: java.lang.Throwable -> L7b
                r5.writeData(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L7b
                okhttp3.internal.http2.Http2Stream r12 = r11.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r12 = r12.writeTimeout
                r12.exitAndThrowIfTimedOut()
                return
            L7b:
                r12 = move-exception
                okhttp3.internal.http2.Http2Stream r0 = r11.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r0.writeTimeout
                r0.exitAndThrowIfTimedOut()
                throw r12
            L84:
                r12 = move-exception
                okhttp3.internal.http2.Http2Stream r1 = r11.this$0     // Catch: java.lang.Throwable -> L8d
                okhttp3.internal.http2.Http2Stream$StreamTimeout r1 = r1.writeTimeout     // Catch: java.lang.Throwable -> L8d
                r1.exitAndThrowIfTimedOut()     // Catch: java.lang.Throwable -> L8d
                throw r12     // Catch: java.lang.Throwable -> L8d
            L8d:
                r12 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.emitFrame(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink, java.io.Flushable
        public void flush() throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r4.this$0
                monitor-enter(r0)
                okhttp3.internal.http2.Http2Stream r1 = r4.this$0     // Catch: java.lang.Throwable -> L27
                r1.checkOutNotClosed()     // Catch: java.lang.Throwable -> L27
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            Le:
                okio.Buffer r0 = r4.sendBuffer
                long r0 = r0.size()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L26
                r0 = 0
                r4.emitFrame(r0)
                okhttp3.internal.http2.Http2Stream r0 = r4.this$0
                okhttp3.internal.http2.Http2Connection r0 = r0.connection
                r0.flush()
                goto Le
            L26:
                return
            L27:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.flush():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink
        public okio.Timeout timeout() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r1.this$0
                okhttp3.internal.http2.Http2Stream$StreamTimeout r0 = r0.writeTimeout
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.timeout():okio.Timeout");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r8.this$0
                monitor-enter(r0)
                boolean r1 = r8.closed     // Catch: java.lang.Throwable -> L57
                if (r1 == 0) goto Le
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
                return
            Le:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
                okhttp3.internal.http2.Http2Stream r0 = r8.this$0
                okhttp3.internal.http2.Http2Stream$FramingSink r0 = r0.sink
                boolean r0 = r0.finished
                r1 = 1
                if (r0 != 0) goto L41
                okio.Buffer r0 = r8.sendBuffer
                long r2 = r0.size()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L32
            L24:
                okio.Buffer r0 = r8.sendBuffer
                long r2 = r0.size()
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L41
                r8.emitFrame(r1)
                goto L24
            L32:
                okhttp3.internal.http2.Http2Stream r0 = r8.this$0
                okhttp3.internal.http2.Http2Connection r2 = r0.connection
                okhttp3.internal.http2.Http2Stream r0 = r8.this$0
                int r3 = r0.id
                r5 = 0
                r6 = 0
                r4 = 1
                r2.writeData(r3, r4, r5, r6)
            L41:
                okhttp3.internal.http2.Http2Stream r2 = r8.this$0
                monitor-enter(r2)
                r8.closed = r1     // Catch: java.lang.Throwable -> L54
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L54
                okhttp3.internal.http2.Http2Stream r0 = r8.this$0
                okhttp3.internal.http2.Http2Connection r0 = r0.connection
                r0.flush()
                okhttp3.internal.http2.Http2Stream r0 = r8.this$0
                r0.cancelStreamIfNecessary()
                return
            L54:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L54
                throw r0
            L57:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.close():void");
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
    void addBytesToWriteWindow(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.bytesLeftInWriteWindow
            long r0 = r0 + r3
            r2.bytesLeftInWriteWindow = r0
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L13
            r2.notifyAll()
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.addBytesToWriteWindow(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void checkOutNotClosed() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink
            boolean r0 = r0.closed
            if (r0 != 0) goto L26
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink
            boolean r0 = r0.finished
            if (r0 != 0) goto L1e
            okhttp3.internal.http2.ErrorCode r0 = r2.errorCode
            if (r0 != 0) goto L16
            return
        L16:
            okhttp3.internal.http2.StreamResetException r0 = new okhttp3.internal.http2.StreamResetException
            okhttp3.internal.http2.ErrorCode r1 = r2.errorCode
            r0.<init>(r1)
            throw r0
        L1e:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "stream finished"
            r0.<init>(r1)
            throw r0
        L26:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "stream closed"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.checkOutNotClosed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void waitForIo() throws java.io.InterruptedIOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.wait()     // Catch: java.lang.InterruptedException -> L9
            return
        L9:
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.waitForIo():void");
    }

    class StreamTimeout extends AsyncTimeout {
        final /* synthetic */ Http2Stream this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        StreamTimeout(okhttp3.internal.http2.Http2Stream r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.StreamTimeout.<init>(okhttp3.internal.http2.Http2Stream):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.AsyncTimeout
        protected void timedOut() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Stream r0 = r2.this$0
                okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.CANCEL
                r0.closeLater(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.StreamTimeout.timedOut():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.AsyncTimeout
        protected java.io.IOException newTimeoutException(java.io.IOException r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.net.SocketTimeoutException r0 = new java.net.SocketTimeoutException
                java.lang.String r1 = "timeout"
                r0.<init>(r1)
                if (r3 == 0) goto L11
                r0.initCause(r3)
            L11:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.StreamTimeout.newTimeoutException(java.io.IOException):java.io.IOException");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void exitAndThrowIfTimedOut() throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.exit()
                if (r0 != 0) goto Lc
                return
            Lc:
                r0 = 0
                java.io.IOException r0 = r1.newTimeoutException(r0)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.StreamTimeout.exitAndThrowIfTimedOut():void");
        }
    }
}
