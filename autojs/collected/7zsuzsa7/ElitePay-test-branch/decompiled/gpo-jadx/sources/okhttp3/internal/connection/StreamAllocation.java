package okhttp3.internal.connection;

import java.lang.ref.WeakReference;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.Route;
import okhttp3.internal.http.HttpCodec;

/* JADX INFO: loaded from: classes2.dex */
public final class StreamAllocation {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Address address;
    private final Object callStackTrace;
    private boolean canceled;
    private HttpCodec codec;
    private RealConnection connection;
    private final ConnectionPool connectionPool;
    private int refusedStreamCount;
    private boolean released;
    private Route route;
    private final RouteSelector routeSelector;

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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StreamAllocation(okhttp3.ConnectionPool r2, okhttp3.Address r3, java.lang.Object r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.connectionPool = r2
            r1.address = r3
            okhttp3.internal.connection.RouteSelector r2 = new okhttp3.internal.connection.RouteSelector
            okhttp3.internal.connection.RouteDatabase r0 = r1.routeDatabase()
            r2.<init>(r3, r0)
            r1.routeSelector = r2
            r1.callStackTrace = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.<init>(okhttp3.ConnectionPool, okhttp3.Address, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.internal.http.HttpCodec newStream(okhttp3.OkHttpClient r7, boolean r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r7.connectTimeoutMillis()
            int r2 = r7.readTimeoutMillis()
            int r3 = r7.writeTimeoutMillis()
            boolean r4 = r7.retryOnConnectionFailure()
            r0 = r6
            r5 = r8
            okhttp3.internal.connection.RealConnection r8 = r0.findHealthyConnection(r1, r2, r3, r4, r5)     // Catch: java.io.IOException -> L29
            okhttp3.internal.http.HttpCodec r7 = r8.newCodec(r7, r6)     // Catch: java.io.IOException -> L29
            okhttp3.ConnectionPool r8 = r6.connectionPool     // Catch: java.io.IOException -> L29
            monitor-enter(r8)     // Catch: java.io.IOException -> L29
            r6.codec = r7     // Catch: java.lang.Throwable -> L26
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L26
            return r7
        L26:
            r7 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L26
            throw r7     // Catch: java.io.IOException -> L29
        L29:
            r7 = move-exception
            okhttp3.internal.connection.RouteException r8 = new okhttp3.internal.connection.RouteException
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.newStream(okhttp3.OkHttpClient, boolean):okhttp3.internal.http.HttpCodec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.internal.connection.RealConnection findHealthyConnection(int r4, int r5, int r6, boolean r7, boolean r8) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.connection.RealConnection r0 = r3.findConnection(r4, r5, r6, r7)
            okhttp3.ConnectionPool r1 = r3.connectionPool
            monitor-enter(r1)
            int r2 = r0.successCount     // Catch: java.lang.Throwable -> L1e
            if (r2 != 0) goto L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            return r0
        L12:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            boolean r1 = r0.isHealthy(r8)
            if (r1 != 0) goto L1d
            r3.noNewStreams()
            goto L5
        L1d:
            return r0
        L1e:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.findHealthyConnection(int, int, int, boolean, boolean):okhttp3.internal.connection.RealConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.internal.connection.RealConnection findConnection(int r5, int r6, int r7, boolean r8) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionPool r0 = r4.connectionPool
            monitor-enter(r0)
            boolean r1 = r4.released     // Catch: java.lang.Throwable -> La6
            if (r1 != 0) goto L9e
            okhttp3.internal.http.HttpCodec r1 = r4.codec     // Catch: java.lang.Throwable -> La6
            if (r1 != 0) goto L96
            boolean r1 = r4.canceled     // Catch: java.lang.Throwable -> La6
            if (r1 != 0) goto L8e
            okhttp3.internal.connection.RealConnection r1 = r4.connection     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L1e
            boolean r2 = r1.noNewStreams     // Catch: java.lang.Throwable -> La6
            if (r2 != 0) goto L1e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            return r1
        L1e:
            okhttp3.internal.Internal r1 = okhttp3.internal.Internal.instance     // Catch: java.lang.Throwable -> La6
            okhttp3.ConnectionPool r2 = r4.connectionPool     // Catch: java.lang.Throwable -> La6
            okhttp3.Address r3 = r4.address     // Catch: java.lang.Throwable -> La6
            r1.get(r2, r3, r4)     // Catch: java.lang.Throwable -> La6
            okhttp3.internal.connection.RealConnection r1 = r4.connection     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L2d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            return r1
        L2d:
            okhttp3.Route r1 = r4.route     // Catch: java.lang.Throwable -> La6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            if (r1 != 0) goto L38
            okhttp3.internal.connection.RouteSelector r0 = r4.routeSelector
            okhttp3.Route r1 = r0.next()
        L38:
            okhttp3.ConnectionPool r2 = r4.connectionPool
            monitor-enter(r2)
            r4.route = r1     // Catch: java.lang.Throwable -> L8b
            r0 = 0
            r4.refusedStreamCount = r0     // Catch: java.lang.Throwable -> L8b
            okhttp3.internal.connection.RealConnection r0 = new okhttp3.internal.connection.RealConnection     // Catch: java.lang.Throwable -> L8b
            okhttp3.ConnectionPool r3 = r4.connectionPool     // Catch: java.lang.Throwable -> L8b
            r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L8b
            r4.acquire(r0)     // Catch: java.lang.Throwable -> L8b
            boolean r1 = r4.canceled     // Catch: java.lang.Throwable -> L8b
            if (r1 != 0) goto L83
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8b
            r0.connect(r5, r6, r7, r8)
            okhttp3.internal.connection.RouteDatabase r5 = r4.routeDatabase()
            okhttp3.Route r6 = r0.route()
            r5.connected(r6)
            okhttp3.ConnectionPool r5 = r4.connectionPool
            monitor-enter(r5)
            okhttp3.internal.Internal r6 = okhttp3.internal.Internal.instance     // Catch: java.lang.Throwable -> L80
            okhttp3.ConnectionPool r7 = r4.connectionPool     // Catch: java.lang.Throwable -> L80
            r6.put(r7, r0)     // Catch: java.lang.Throwable -> L80
            boolean r6 = r0.isMultiplexed()     // Catch: java.lang.Throwable -> L80
            if (r6 == 0) goto L7a
            okhttp3.internal.Internal r6 = okhttp3.internal.Internal.instance     // Catch: java.lang.Throwable -> L80
            okhttp3.ConnectionPool r7 = r4.connectionPool     // Catch: java.lang.Throwable -> L80
            okhttp3.Address r8 = r4.address     // Catch: java.lang.Throwable -> L80
            java.net.Socket r6 = r6.deduplicate(r7, r8, r4)     // Catch: java.lang.Throwable -> L80
            okhttp3.internal.connection.RealConnection r0 = r4.connection     // Catch: java.lang.Throwable -> L80
            goto L7b
        L7a:
            r6 = 0
        L7b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            okhttp3.internal.Util.closeQuietly(r6)
            return r0
        L80:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            throw r6
        L83:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L8b
            java.lang.String r6 = "Canceled"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L8b
            throw r5     // Catch: java.lang.Throwable -> L8b
        L8b:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8b
            throw r5
        L8e:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> La6
            java.lang.String r6 = "Canceled"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> La6
            throw r5     // Catch: java.lang.Throwable -> La6
        L96:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La6
            java.lang.String r6 = "codec != null"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> La6
            throw r5     // Catch: java.lang.Throwable -> La6
        L9e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La6
            java.lang.String r6 = "released"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> La6
            throw r5     // Catch: java.lang.Throwable -> La6
        La6:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.findConnection(int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void streamFinished(boolean r4, okhttp3.internal.http.HttpCodec r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "expected "
            okhttp3.ConnectionPool r1 = r3.connectionPool
            monitor-enter(r1)
            if (r5 == 0) goto L24
            okhttp3.internal.http.HttpCodec r2 = r3.codec     // Catch: java.lang.Throwable -> L43
            if (r5 != r2) goto L24
            r5 = 1
            if (r4 != 0) goto L1a
            okhttp3.internal.connection.RealConnection r0 = r3.connection     // Catch: java.lang.Throwable -> L43
            int r2 = r0.successCount     // Catch: java.lang.Throwable -> L43
            int r2 = r2 + r5
            r0.successCount = r2     // Catch: java.lang.Throwable -> L43
        L1a:
            r0 = 0
            java.net.Socket r4 = r3.deallocate(r4, r0, r5)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            okhttp3.internal.Util.closeQuietly(r4)
            return
        L24:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L43
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L43
            okhttp3.internal.http.HttpCodec r0 = r3.codec     // Catch: java.lang.Throwable -> L43
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = " but was "
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.StringBuilder r5 = r0.append(r5)     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L43
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L43:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.streamFinished(boolean, okhttp3.internal.http.HttpCodec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.internal.http.HttpCodec codec() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionPool r0 = r2.connectionPool
            monitor-enter(r0)
            okhttp3.internal.http.HttpCodec r1 = r2.codec     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.codec():okhttp3.internal.http.HttpCodec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.internal.connection.RouteDatabase routeDatabase() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.Internal r0 = okhttp3.internal.Internal.instance
            okhttp3.ConnectionPool r1 = r2.connectionPool
            okhttp3.internal.connection.RouteDatabase r0 = r0.routeDatabase(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.routeDatabase():okhttp3.internal.connection.RouteDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized okhttp3.internal.connection.RealConnection connection() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            okhttp3.internal.connection.RealConnection r0 = r1.connection     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.connection():okhttp3.internal.connection.RealConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void release() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionPool r0 = r3.connectionPool
            monitor-enter(r0)
            r1 = 1
            r2 = 0
            java.net.Socket r1 = r3.deallocate(r2, r1, r2)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            okhttp3.internal.Util.closeQuietly(r1)
            return
        L13:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.release():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void noNewStreams() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionPool r0 = r3.connectionPool
            monitor-enter(r0)
            r1 = 1
            r2 = 0
            java.net.Socket r1 = r3.deallocate(r1, r2, r2)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            okhttp3.internal.Util.closeQuietly(r1)
            return
        L13:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.noNewStreams():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.net.Socket deallocate(boolean r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 == 0) goto La
            r1.codec = r0
        La:
            r4 = 1
            if (r3 == 0) goto Lf
            r1.released = r4
        Lf:
            okhttp3.internal.connection.RealConnection r3 = r1.connection
            if (r3 == 0) goto L53
            if (r2 == 0) goto L17
            r3.noNewStreams = r4
        L17:
            okhttp3.internal.http.HttpCodec r2 = r1.codec
            if (r2 != 0) goto L53
            boolean r2 = r1.released
            if (r2 != 0) goto L25
            okhttp3.internal.connection.RealConnection r2 = r1.connection
            boolean r2 = r2.noNewStreams
            if (r2 == 0) goto L53
        L25:
            okhttp3.internal.connection.RealConnection r2 = r1.connection
            r1.release(r2)
            okhttp3.internal.connection.RealConnection r2 = r1.connection
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r2 = r2.allocations
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L4f
            okhttp3.internal.connection.RealConnection r2 = r1.connection
            long r3 = java.lang.System.nanoTime()
            r2.idleAtNanos = r3
            okhttp3.internal.Internal r2 = okhttp3.internal.Internal.instance
            okhttp3.ConnectionPool r3 = r1.connectionPool
            okhttp3.internal.connection.RealConnection r4 = r1.connection
            boolean r2 = r2.connectionBecameIdle(r3, r4)
            if (r2 == 0) goto L4f
            okhttp3.internal.connection.RealConnection r2 = r1.connection
            java.net.Socket r2 = r2.socket()
            goto L50
        L4f:
            r2 = r0
        L50:
            r1.connection = r0
            r0 = r2
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.deallocate(boolean, boolean, boolean):java.net.Socket");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancel() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionPool r0 = r3.connectionPool
            monitor-enter(r0)
            r1 = 1
            r3.canceled = r1     // Catch: java.lang.Throwable -> L1c
            okhttp3.internal.http.HttpCodec r1 = r3.codec     // Catch: java.lang.Throwable -> L1c
            okhttp3.internal.connection.RealConnection r2 = r3.connection     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L16
            r1.cancel()
            goto L1b
        L16:
            if (r2 == 0) goto L1b
            r2.cancel()
        L1b:
            return
        L1c:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void streamFailed(java.io.IOException r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionPool r0 = r6.connectionPool
            monitor-enter(r0)
            boolean r1 = r7 instanceof okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L56
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L29
            okhttp3.internal.http2.StreamResetException r7 = (okhttp3.internal.http2.StreamResetException) r7     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r1 = r7.errorCode     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r5 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L56
            if (r1 != r5) goto L1c
            int r1 = r6.refusedStreamCount     // Catch: java.lang.Throwable -> L56
            int r1 = r1 + r3
            r6.refusedStreamCount = r1     // Catch: java.lang.Throwable -> L56
        L1c:
            okhttp3.internal.http2.ErrorCode r7 = r7.errorCode     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L56
            if (r7 != r1) goto L26
            int r7 = r6.refusedStreamCount     // Catch: java.lang.Throwable -> L56
            if (r7 <= r3) goto L4c
        L26:
            r6.route = r2     // Catch: java.lang.Throwable -> L56
            goto L4a
        L29:
            okhttp3.internal.connection.RealConnection r1 = r6.connection     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L4c
            boolean r1 = r1.isMultiplexed()     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L37
            boolean r1 = r7 instanceof okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L4c
        L37:
            okhttp3.internal.connection.RealConnection r1 = r6.connection     // Catch: java.lang.Throwable -> L56
            int r1 = r1.successCount     // Catch: java.lang.Throwable -> L56
            if (r1 != 0) goto L4a
            okhttp3.Route r1 = r6.route     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L48
            if (r7 == 0) goto L48
            okhttp3.internal.connection.RouteSelector r5 = r6.routeSelector     // Catch: java.lang.Throwable -> L56
            r5.connectFailed(r1, r7)     // Catch: java.lang.Throwable -> L56
        L48:
            r6.route = r2     // Catch: java.lang.Throwable -> L56
        L4a:
            r7 = r3
            goto L4d
        L4c:
            r7 = r4
        L4d:
            java.net.Socket r7 = r6.deallocate(r7, r4, r3)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.Util.closeQuietly(r7)
            return
        L56:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.streamFailed(java.io.IOException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void acquire(okhttp3.internal.connection.RealConnection r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.connection.RealConnection r0 = r2.connection
            if (r0 != 0) goto L18
            r2.connection = r3
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r3 = r3.allocations
            okhttp3.internal.connection.StreamAllocation$StreamAllocationReference r0 = new okhttp3.internal.connection.StreamAllocation$StreamAllocationReference
            java.lang.Object r1 = r2.callStackTrace
            r0.<init>(r2, r1)
            r3.add(r0)
            return
        L18:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.acquire(okhttp3.internal.connection.RealConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void release(okhttp3.internal.connection.RealConnection r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r0 = r4.allocations
            int r0 = r0.size()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L25
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r2 = r4.allocations
            java.lang.Object r2 = r2.get(r1)
            java.lang.ref.Reference r2 = (java.lang.ref.Reference) r2
            java.lang.Object r2 = r2.get()
            if (r2 != r3) goto L22
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r4 = r4.allocations
            r4.remove(r1)
            return
        L22:
            int r1 = r1 + 1
            goto Lc
        L25:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.release(okhttp3.internal.connection.RealConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.net.Socket releaseAndAcquire(okhttp3.internal.connection.RealConnection r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http.HttpCodec r0 = r3.codec
            if (r0 != 0) goto L2b
            okhttp3.internal.connection.RealConnection r0 = r3.connection
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r0 = r0.allocations
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L2b
            okhttp3.internal.connection.RealConnection r0 = r3.connection
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r0 = r0.allocations
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.net.Socket r1 = r3.deallocate(r1, r2, r2)
            r3.connection = r4
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r4 = r4.allocations
            r4.add(r0)
            return r1
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.releaseAndAcquire(okhttp3.internal.connection.RealConnection):java.net.Socket");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasMoreRoutes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Route r0 = r1.route
            if (r0 != 0) goto L14
            okhttp3.internal.connection.RouteSelector r0 = r1.routeSelector
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.hasMoreRoutes():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.connection.RealConnection r0 = r1.connection()
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.toString()
            goto L16
        L10:
            okhttp3.Address r0 = r1.address
            java.lang.String r0 = r0.toString()
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.toString():java.lang.String");
    }

    public static final class StreamAllocationReference extends WeakReference<StreamAllocation> {
        public final Object callStackTrace;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        StreamAllocationReference(okhttp3.internal.connection.StreamAllocation r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.callStackTrace = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.StreamAllocationReference.<init>(okhttp3.internal.connection.StreamAllocation, java.lang.Object):void");
        }
    }
}
