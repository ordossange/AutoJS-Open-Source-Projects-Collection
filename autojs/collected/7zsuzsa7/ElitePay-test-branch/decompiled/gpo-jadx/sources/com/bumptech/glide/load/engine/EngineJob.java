package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {
    private static final EngineResourceFactory DEFAULT_FACTORY;
    private final GlideExecutor animationExecutor;
    final ResourceCallbacksAndExecutors cbs;
    DataSource dataSource;
    private DecodeJob<R> decodeJob;
    private final GlideExecutor diskCacheExecutor;
    EngineResource<?> engineResource;
    private final EngineResourceFactory engineResourceFactory;
    GlideException exception;
    private boolean hasLoadFailed;
    private boolean hasResource;
    private boolean isCacheable;
    private volatile boolean isCancelled;
    private Key key;
    private final EngineJobListener listener;
    private boolean onlyRetrieveFromCache;
    private final AtomicInteger pendingCallbacks;
    private final Pools.Pool<EngineJob<?>> pool;
    private Resource<?> resource;
    private final GlideExecutor sourceExecutor;
    private final GlideExecutor sourceUnlimitedExecutor;
    private final StateVerifier stateVerifier;
    private boolean useAnimationPool;
    private boolean useUnlimitedSourceGeneratorPool;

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
            com.bumptech.glide.load.engine.EngineJob$EngineResourceFactory r0 = new com.bumptech.glide.load.engine.EngineJob$EngineResourceFactory
            r0.<init>()
            com.bumptech.glide.load.engine.EngineJob.DEFAULT_FACTORY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EngineJob(com.bumptech.glide.load.engine.executor.GlideExecutor r9, com.bumptech.glide.load.engine.executor.GlideExecutor r10, com.bumptech.glide.load.engine.executor.GlideExecutor r11, com.bumptech.glide.load.engine.executor.GlideExecutor r12, com.bumptech.glide.load.engine.EngineJobListener r13, androidx.core.util.Pools.Pool<com.bumptech.glide.load.engine.EngineJob<?>> r14) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.EngineJob$EngineResourceFactory r7 = com.bumptech.glide.load.engine.EngineJob.DEFAULT_FACTORY
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.<init>(com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.EngineJobListener, androidx.core.util.Pools$Pool):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EngineJob(com.bumptech.glide.load.engine.executor.GlideExecutor r2, com.bumptech.glide.load.engine.executor.GlideExecutor r3, com.bumptech.glide.load.engine.executor.GlideExecutor r4, com.bumptech.glide.load.engine.executor.GlideExecutor r5, com.bumptech.glide.load.engine.EngineJobListener r6, androidx.core.util.Pools.Pool<com.bumptech.glide.load.engine.EngineJob<?>> r7, com.bumptech.glide.load.engine.EngineJob.EngineResourceFactory r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = new com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors
            r0.<init>()
            r1.cbs = r0
            com.bumptech.glide.util.pool.StateVerifier r0 = com.bumptech.glide.util.pool.StateVerifier.newInstance()
            r1.stateVerifier = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            r1.pendingCallbacks = r0
            r1.diskCacheExecutor = r2
            r1.sourceExecutor = r3
            r1.sourceUnlimitedExecutor = r4
            r1.animationExecutor = r5
            r1.listener = r6
            r1.pool = r7
            r1.engineResourceFactory = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.<init>(com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.EngineJobListener, androidx.core.util.Pools$Pool, com.bumptech.glide.load.engine.EngineJob$EngineResourceFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized com.bumptech.glide.load.engine.EngineJob<R> init(com.bumptech.glide.load.Key r2, boolean r3, boolean r4, boolean r5, boolean r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.key = r2     // Catch: java.lang.Throwable -> L12
            r1.isCacheable = r3     // Catch: java.lang.Throwable -> L12
            r1.useUnlimitedSourceGeneratorPool = r4     // Catch: java.lang.Throwable -> L12
            r1.useAnimationPool = r5     // Catch: java.lang.Throwable -> L12
            r1.onlyRetrieveFromCache = r6     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return r1
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.init(com.bumptech.glide.load.Key, boolean, boolean, boolean, boolean):com.bumptech.glide.load.engine.EngineJob");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void start(com.bumptech.glide.load.engine.DecodeJob<R> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.decodeJob = r2     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r2.willDecodeFromCache()     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L11
            com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.diskCacheExecutor     // Catch: java.lang.Throwable -> L1a
            goto L15
        L11:
            com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.getActiveSourceExecutor()     // Catch: java.lang.Throwable -> L1a
        L15:
            r0.execute(r2)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r1)
            return
        L1a:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.start(com.bumptech.glide.load.engine.DecodeJob):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void addCallback(com.bumptech.glide.request.ResourceCallback r3, java.util.concurrent.Executor r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.bumptech.glide.util.pool.StateVerifier r0 = r2.stateVerifier     // Catch: java.lang.Throwable -> L3b
            r0.throwIfRecycled()     // Catch: java.lang.Throwable -> L3b
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = r2.cbs     // Catch: java.lang.Throwable -> L3b
            r0.add(r3, r4)     // Catch: java.lang.Throwable -> L3b
            boolean r0 = r2.hasResource     // Catch: java.lang.Throwable -> L3b
            r1 = 1
            if (r0 == 0) goto L21
            r2.incrementPendingCallbacks(r1)     // Catch: java.lang.Throwable -> L3b
            com.bumptech.glide.load.engine.EngineJob$CallResourceReady r0 = new com.bumptech.glide.load.engine.EngineJob$CallResourceReady     // Catch: java.lang.Throwable -> L3b
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L3b
            r4.execute(r0)     // Catch: java.lang.Throwable -> L3b
            goto L39
        L21:
            boolean r0 = r2.hasLoadFailed     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L31
            r2.incrementPendingCallbacks(r1)     // Catch: java.lang.Throwable -> L3b
            com.bumptech.glide.load.engine.EngineJob$CallLoadFailed r0 = new com.bumptech.glide.load.engine.EngineJob$CallLoadFailed     // Catch: java.lang.Throwable -> L3b
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L3b
            r4.execute(r0)     // Catch: java.lang.Throwable -> L3b
            goto L39
        L31:
            boolean r3 = r2.isCancelled     // Catch: java.lang.Throwable -> L3b
            r3 = r3 ^ r1
            java.lang.String r4 = "Cannot add callbacks to a cancelled EngineJob"
            com.bumptech.glide.util.Preconditions.checkArgument(r3, r4)     // Catch: java.lang.Throwable -> L3b
        L39:
            monitor-exit(r2)
            return
        L3b:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3b
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.addCallback(com.bumptech.glide.request.ResourceCallback, java.util.concurrent.Executor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void callCallbackOnResourceReady(com.bumptech.glide.request.ResourceCallback r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.bumptech.glide.load.engine.EngineResource<?> r0 = r2.engineResource     // Catch: java.lang.Throwable -> Lf
            com.bumptech.glide.load.DataSource r1 = r2.dataSource     // Catch: java.lang.Throwable -> Lf
            r3.onResourceReady(r0, r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return
        Lf:
            r3 = move-exception
            com.bumptech.glide.load.engine.CallbackException r0 = new com.bumptech.glide.load.engine.CallbackException     // Catch: java.lang.Throwable -> L16
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L16
            throw r0     // Catch: java.lang.Throwable -> L16
        L16:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.callCallbackOnResourceReady(com.bumptech.glide.request.ResourceCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void callCallbackOnLoadFailed(com.bumptech.glide.request.ResourceCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            com.bumptech.glide.load.engine.GlideException r0 = r1.exception     // Catch: java.lang.Throwable -> Ld
            r2.onLoadFailed(r0)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            com.bumptech.glide.load.engine.CallbackException r0 = new com.bumptech.glide.load.engine.CallbackException     // Catch: java.lang.Throwable -> L14
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L14
            throw r0     // Catch: java.lang.Throwable -> L14
        L14:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.callCallbackOnLoadFailed(com.bumptech.glide.request.ResourceCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void removeCallback(com.bumptech.glide.request.ResourceCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            com.bumptech.glide.util.pool.StateVerifier r0 = r1.stateVerifier     // Catch: java.lang.Throwable -> L30
            r0.throwIfRecycled()     // Catch: java.lang.Throwable -> L30
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = r1.cbs     // Catch: java.lang.Throwable -> L30
            r0.remove(r2)     // Catch: java.lang.Throwable -> L30
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r2 = r1.cbs     // Catch: java.lang.Throwable -> L30
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L2e
            r1.cancel()     // Catch: java.lang.Throwable -> L30
            boolean r2 = r1.hasResource     // Catch: java.lang.Throwable -> L30
            if (r2 != 0) goto L23
            boolean r2 = r1.hasLoadFailed     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L2e
        L23:
            java.util.concurrent.atomic.AtomicInteger r2 = r1.pendingCallbacks     // Catch: java.lang.Throwable -> L30
            int r2 = r2.get()     // Catch: java.lang.Throwable -> L30
            if (r2 != 0) goto L2e
            r1.release()     // Catch: java.lang.Throwable -> L30
        L2e:
            monitor-exit(r1)
            return
        L30:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.removeCallback(com.bumptech.glide.request.ResourceCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean onlyRetrieveFromCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.onlyRetrieveFromCache
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.onlyRetrieveFromCache():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.load.engine.executor.GlideExecutor getActiveSourceExecutor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.useUnlimitedSourceGeneratorPool
            if (r0 == 0) goto Lc
            com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.sourceUnlimitedExecutor
            goto L15
        Lc:
            boolean r0 = r1.useAnimationPool
            if (r0 == 0) goto L13
            com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.animationExecutor
            goto L15
        L13:
            com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.sourceExecutor
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.getActiveSourceExecutor():com.bumptech.glide.load.engine.executor.GlideExecutor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void cancel() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isDone()
            if (r0 == 0) goto Lc
            return
        Lc:
            r0 = 1
            r2.isCancelled = r0
            com.bumptech.glide.load.engine.DecodeJob<R> r0 = r2.decodeJob
            r0.cancel()
            com.bumptech.glide.load.engine.EngineJobListener r0 = r2.listener
            com.bumptech.glide.load.Key r1 = r2.key
            r0.onEngineJobCancelled(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized boolean isCancelled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.isCancelled     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.isCancelled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isDone() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasLoadFailed
            if (r0 != 0) goto L14
            boolean r0 = r1.hasResource
            if (r0 != 0) goto L14
            boolean r0 = r1.isCancelled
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.isDone():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void notifyCallbacksOfResult() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            com.bumptech.glide.util.pool.StateVerifier r0 = r4.stateVerifier     // Catch: java.lang.Throwable -> L7d
            r0.throwIfRecycled()     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r4.isCancelled     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L19
            com.bumptech.glide.load.engine.Resource<?> r0 = r4.resource     // Catch: java.lang.Throwable -> L7d
            r0.recycle()     // Catch: java.lang.Throwable -> L7d
            r4.release()     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7d
            return
        L19:
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = r4.cbs     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L75
            boolean r0 = r4.hasResource     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L6d
            com.bumptech.glide.load.engine.EngineJob$EngineResourceFactory r0 = r4.engineResourceFactory     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.engine.Resource<?> r1 = r4.resource     // Catch: java.lang.Throwable -> L7d
            boolean r2 = r4.isCacheable     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.engine.EngineResource r0 = r0.build(r1, r2)     // Catch: java.lang.Throwable -> L7d
            r4.engineResource = r0     // Catch: java.lang.Throwable -> L7d
            r0 = 1
            r4.hasResource = r0     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r1 = r4.cbs     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r1 = r1.copy()     // Catch: java.lang.Throwable -> L7d
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L7d
            int r2 = r2 + r0
            r4.incrementPendingCallbacks(r2)     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.Key r0 = r4.key     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.engine.EngineResource<?> r2 = r4.engineResource     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7d
            com.bumptech.glide.load.engine.EngineJobListener r3 = r4.listener
            r3.onEngineJobComplete(r4, r0, r2)
            java.util.Iterator r0 = r1.iterator()
        L50:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r1 = r0.next()
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r1 = (com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor) r1
            java.util.concurrent.Executor r2 = r1.executor
            com.bumptech.glide.load.engine.EngineJob$CallResourceReady r3 = new com.bumptech.glide.load.engine.EngineJob$CallResourceReady
            com.bumptech.glide.request.ResourceCallback r1 = r1.cb
            r3.<init>(r4, r1)
            r2.execute(r3)
            goto L50
        L69:
            r4.decrementPendingCallbacks()
            return
        L6d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = "Already have resource"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L7d
            throw r0     // Catch: java.lang.Throwable -> L7d
        L75:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = "Received a resource without any callbacks to notify"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L7d
            throw r0     // Catch: java.lang.Throwable -> L7d
        L7d:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.notifyCallbacksOfResult():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void incrementPendingCallbacks(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.isDone()     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = "Not yet complete!"
            com.bumptech.glide.util.Preconditions.checkArgument(r0, r1)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.atomic.AtomicInteger r0 = r2.pendingCallbacks     // Catch: java.lang.Throwable -> L20
            int r3 = r0.getAndAdd(r3)     // Catch: java.lang.Throwable -> L20
            if (r3 != 0) goto L1e
            com.bumptech.glide.load.engine.EngineResource<?> r3 = r2.engineResource     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L1e
            r3.acquire()     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r2)
            return
        L20:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.incrementPendingCallbacks(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void decrementPendingCallbacks() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            com.bumptech.glide.util.pool.StateVerifier r0 = r3.stateVerifier     // Catch: java.lang.Throwable -> L32
            r0.throwIfRecycled()     // Catch: java.lang.Throwable -> L32
            boolean r0 = r3.isDone()     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "Not yet complete!"
            com.bumptech.glide.util.Preconditions.checkArgument(r0, r1)     // Catch: java.lang.Throwable -> L32
            java.util.concurrent.atomic.AtomicInteger r0 = r3.pendingCallbacks     // Catch: java.lang.Throwable -> L32
            int r0 = r0.decrementAndGet()     // Catch: java.lang.Throwable -> L32
            if (r0 < 0) goto L1e
            r1 = 1
            goto L1f
        L1e:
            r1 = 0
        L1f:
            java.lang.String r2 = "Can't decrement below 0"
            com.bumptech.glide.util.Preconditions.checkArgument(r1, r2)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L30
            com.bumptech.glide.load.engine.EngineResource<?> r0 = r3.engineResource     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L2d
            r0.release()     // Catch: java.lang.Throwable -> L32
        L2d:
            r3.release()     // Catch: java.lang.Throwable -> L32
        L30:
            monitor-exit(r3)
            return
        L32:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.decrementPendingCallbacks():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void release() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            com.bumptech.glide.load.Key r0 = r3.key     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L2f
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = r3.cbs     // Catch: java.lang.Throwable -> L35
            r0.clear()     // Catch: java.lang.Throwable -> L35
            r0 = 0
            r3.key = r0     // Catch: java.lang.Throwable -> L35
            r3.engineResource = r0     // Catch: java.lang.Throwable -> L35
            r3.resource = r0     // Catch: java.lang.Throwable -> L35
            r1 = 0
            r3.hasLoadFailed = r1     // Catch: java.lang.Throwable -> L35
            r3.isCancelled = r1     // Catch: java.lang.Throwable -> L35
            r3.hasResource = r1     // Catch: java.lang.Throwable -> L35
            com.bumptech.glide.load.engine.DecodeJob<R> r2 = r3.decodeJob     // Catch: java.lang.Throwable -> L35
            r2.release(r1)     // Catch: java.lang.Throwable -> L35
            r3.decodeJob = r0     // Catch: java.lang.Throwable -> L35
            r3.exception = r0     // Catch: java.lang.Throwable -> L35
            r3.dataSource = r0     // Catch: java.lang.Throwable -> L35
            androidx.core.util.Pools$Pool<com.bumptech.glide.load.engine.EngineJob<?>> r0 = r3.pool     // Catch: java.lang.Throwable -> L35
            r0.release(r3)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r3)
            return
        L2f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L35
            r0.<init>()     // Catch: java.lang.Throwable -> L35
            throw r0     // Catch: java.lang.Throwable -> L35
        L35:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.release():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void onResourceReady(com.bumptech.glide.load.engine.Resource<R> r2, com.bumptech.glide.load.DataSource r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.resource = r2     // Catch: java.lang.Throwable -> Lf
            r1.dataSource = r3     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            r1.notifyCallbacksOfResult()
            return
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.onResourceReady(com.bumptech.glide.load.engine.Resource, com.bumptech.glide.load.DataSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void onLoadFailed(com.bumptech.glide.load.engine.GlideException r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.exception = r2     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            r1.notifyCallbacksOfException()
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.onLoadFailed(com.bumptech.glide.load.engine.GlideException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void reschedule(com.bumptech.glide.load.engine.DecodeJob<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.getActiveSourceExecutor()
            r0.execute(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.reschedule(com.bumptech.glide.load.engine.DecodeJob):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void notifyCallbacksOfException() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            com.bumptech.glide.util.pool.StateVerifier r0 = r4.stateVerifier     // Catch: java.lang.Throwable -> L6b
            r0.throwIfRecycled()     // Catch: java.lang.Throwable -> L6b
            boolean r0 = r4.isCancelled     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L14
            r4.release()     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            return
        L14:
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = r4.cbs     // Catch: java.lang.Throwable -> L6b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L63
            boolean r0 = r4.hasLoadFailed     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L5b
            r0 = 1
            r4.hasLoadFailed = r0     // Catch: java.lang.Throwable -> L6b
            com.bumptech.glide.load.Key r1 = r4.key     // Catch: java.lang.Throwable -> L6b
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r2 = r4.cbs     // Catch: java.lang.Throwable -> L6b
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r2 = r2.copy()     // Catch: java.lang.Throwable -> L6b
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L6b
            int r3 = r3 + r0
            r4.incrementPendingCallbacks(r3)     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            com.bumptech.glide.load.engine.EngineJobListener r0 = r4.listener
            r3 = 0
            r0.onEngineJobComplete(r4, r1, r3)
            java.util.Iterator r0 = r2.iterator()
        L3e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L57
            java.lang.Object r1 = r0.next()
            com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r1 = (com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor) r1
            java.util.concurrent.Executor r2 = r1.executor
            com.bumptech.glide.load.engine.EngineJob$CallLoadFailed r3 = new com.bumptech.glide.load.engine.EngineJob$CallLoadFailed
            com.bumptech.glide.request.ResourceCallback r1 = r1.cb
            r3.<init>(r4, r1)
            r2.execute(r3)
            goto L3e
        L57:
            r4.decrementPendingCallbacks()
            return
        L5b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "Already failed once"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L6b
            throw r0     // Catch: java.lang.Throwable -> L6b
        L63:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "Received an exception without any callbacks to notify"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L6b
            throw r0     // Catch: java.lang.Throwable -> L6b
        L6b:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.notifyCallbacksOfException():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public com.bumptech.glide.util.pool.StateVerifier getVerifier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.pool.StateVerifier r0 = r1.stateVerifier
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.getVerifier():com.bumptech.glide.util.pool.StateVerifier");
    }

    private class CallLoadFailed implements Runnable {
        private final ResourceCallback cb;
        final /* synthetic */ EngineJob this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CallLoadFailed(com.bumptech.glide.load.engine.EngineJob r2, com.bumptech.glide.request.ResourceCallback r3) {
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
                r1.cb = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.CallLoadFailed.<init>(com.bumptech.glide.load.engine.EngineJob, com.bumptech.glide.request.ResourceCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.EngineJob r0 = r3.this$0
                monitor-enter(r0)
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L22
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r1 = r1.cbs     // Catch: java.lang.Throwable -> L22
                com.bumptech.glide.request.ResourceCallback r2 = r3.cb     // Catch: java.lang.Throwable -> L22
                boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L22
                if (r1 == 0) goto L1b
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L22
                com.bumptech.glide.request.ResourceCallback r2 = r3.cb     // Catch: java.lang.Throwable -> L22
                r1.callCallbackOnLoadFailed(r2)     // Catch: java.lang.Throwable -> L22
            L1b:
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L22
                r1.decrementPendingCallbacks()     // Catch: java.lang.Throwable -> L22
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
                return
            L22:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.CallLoadFailed.run():void");
        }
    }

    private class CallResourceReady implements Runnable {
        private final ResourceCallback cb;
        final /* synthetic */ EngineJob this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CallResourceReady(com.bumptech.glide.load.engine.EngineJob r2, com.bumptech.glide.request.ResourceCallback r3) {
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
                r1.cb = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.CallResourceReady.<init>(com.bumptech.glide.load.engine.EngineJob, com.bumptech.glide.request.ResourceCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.EngineJob r0 = r3.this$0
                monitor-enter(r0)
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r1 = r1.cbs     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.request.ResourceCallback r2 = r3.cb     // Catch: java.lang.Throwable -> L30
                boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L30
                if (r1 == 0) goto L29
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.load.engine.EngineResource<?> r1 = r1.engineResource     // Catch: java.lang.Throwable -> L30
                r1.acquire()     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.request.ResourceCallback r2 = r3.cb     // Catch: java.lang.Throwable -> L30
                r1.callCallbackOnResourceReady(r2)     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L30
                com.bumptech.glide.request.ResourceCallback r2 = r3.cb     // Catch: java.lang.Throwable -> L30
                r1.removeCallback(r2)     // Catch: java.lang.Throwable -> L30
            L29:
                com.bumptech.glide.load.engine.EngineJob r1 = r3.this$0     // Catch: java.lang.Throwable -> L30
                r1.decrementPendingCallbacks()     // Catch: java.lang.Throwable -> L30
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L30:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.CallResourceReady.run():void");
        }
    }

    static final class ResourceCallbacksAndExecutors implements Iterable<ResourceCallbackAndExecutor> {
        private final List<ResourceCallbackAndExecutor> callbacksAndExecutors;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ResourceCallbacksAndExecutors() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 2
                r0.<init>(r1)
                r2.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ResourceCallbacksAndExecutors(java.util.List<com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.callbacksAndExecutors = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.<init>(java.util.List):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void add(com.bumptech.glide.request.ResourceCallback r3, java.util.concurrent.Executor r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r2.callbacksAndExecutors
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r1 = new com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor
                r1.<init>(r3, r4)
                r0.add(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.add(com.bumptech.glide.request.ResourceCallback, java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void remove(com.bumptech.glide.request.ResourceCallback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r1.callbacksAndExecutors
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r2 = defaultCallbackAndExecutor(r2)
                r0.remove(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.remove(com.bumptech.glide.request.ResourceCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean contains(com.bumptech.glide.request.ResourceCallback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r1.callbacksAndExecutors
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r2 = defaultCallbackAndExecutor(r2)
                boolean r2 = r0.contains(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.contains(com.bumptech.glide.request.ResourceCallback):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean isEmpty() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r1.callbacksAndExecutors
                boolean r0 = r0.isEmpty()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.isEmpty():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int size() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r1.callbacksAndExecutors
                int r0 = r0.size()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.size():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void clear() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r1.callbacksAndExecutors
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.clear():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors copy() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors r0 = new com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors
                java.util.ArrayList r1 = new java.util.ArrayList
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r2 = r3.callbacksAndExecutors
                r1.<init>(r2)
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.copy():com.bumptech.glide.load.engine.EngineJob$ResourceCallbacksAndExecutors");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor defaultCallbackAndExecutor(com.bumptech.glide.request.ResourceCallback r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r0 = new com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor
                java.util.concurrent.Executor r1 = com.bumptech.glide.util.Executors.directExecutor()
                r0.<init>(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.defaultCallbackAndExecutor(com.bumptech.glide.request.ResourceCallback):com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Iterable
        public java.util.Iterator<com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor> iterator() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor> r0 = r1.callbacksAndExecutors
                java.util.Iterator r0 = r0.iterator()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbacksAndExecutors.iterator():java.util.Iterator");
        }
    }

    static final class ResourceCallbackAndExecutor {
        final ResourceCallback cb;
        final Executor executor;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ResourceCallbackAndExecutor(com.bumptech.glide.request.ResourceCallback r2, java.util.concurrent.Executor r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.cb = r2
                r1.executor = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor.<init>(com.bumptech.glide.request.ResourceCallback, java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2 instanceof com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor
                if (r0 == 0) goto L14
                com.bumptech.glide.load.engine.EngineJob$ResourceCallbackAndExecutor r2 = (com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor) r2
                com.bumptech.glide.request.ResourceCallback r0 = r1.cb
                com.bumptech.glide.request.ResourceCallback r2 = r2.cb
                boolean r2 = r0.equals(r2)
                return r2
            L14:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.request.ResourceCallback r0 = r1.cb
                int r0 = r0.hashCode()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.ResourceCallbackAndExecutor.hashCode():int");
        }
    }

    static class EngineResourceFactory {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EngineResourceFactory() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.EngineResourceFactory.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public <R> com.bumptech.glide.load.engine.EngineResource<R> build(com.bumptech.glide.load.engine.Resource<R> r3, boolean r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.EngineResource r0 = new com.bumptech.glide.load.engine.EngineResource
                r1 = 1
                r0.<init>(r3, r4, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineJob.EngineResourceFactory.build(com.bumptech.glide.load.engine.Resource, boolean):com.bumptech.glide.load.engine.EngineResource");
        }
    }
}
