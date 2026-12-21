package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;

/* JADX INFO: loaded from: classes.dex */
public class Engine implements EngineJobListener, MemoryCache.ResourceRemovedListener, EngineResource.ResourceListener {
    private static final int JOB_POOL_SIZE = 150;
    private static final String TAG = "Engine";
    private static final boolean VERBOSE_IS_LOGGABLE;
    private final ActiveResources activeResources;
    private final MemoryCache cache;
    private final DecodeJobFactory decodeJobFactory;
    private final LazyDiskCacheProvider diskCacheProvider;
    private final EngineJobFactory engineJobFactory;
    private final Jobs jobs;
    private final EngineKeyFactory keyFactory;
    private final ResourceRecycler resourceRecycler;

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
            java.lang.String r0 = "Engine"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            com.bumptech.glide.load.engine.Engine.VERBOSE_IS_LOGGABLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Engine(com.bumptech.glide.load.engine.cache.MemoryCache r15, com.bumptech.glide.load.engine.cache.DiskCache.Factory r16, com.bumptech.glide.load.engine.executor.GlideExecutor r17, com.bumptech.glide.load.engine.executor.GlideExecutor r18, com.bumptech.glide.load.engine.executor.GlideExecutor r19, com.bumptech.glide.load.engine.executor.GlideExecutor r20, boolean r21) {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r11 = 0
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r13 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.<init>(com.bumptech.glide.load.engine.cache.MemoryCache, com.bumptech.glide.load.engine.cache.DiskCache$Factory, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Engine(com.bumptech.glide.load.engine.cache.MemoryCache r11, com.bumptech.glide.load.engine.cache.DiskCache.Factory r12, com.bumptech.glide.load.engine.executor.GlideExecutor r13, com.bumptech.glide.load.engine.executor.GlideExecutor r14, com.bumptech.glide.load.engine.executor.GlideExecutor r15, com.bumptech.glide.load.engine.executor.GlideExecutor r16, com.bumptech.glide.load.engine.Jobs r17, com.bumptech.glide.load.engine.EngineKeyFactory r18, com.bumptech.glide.load.engine.ActiveResources r19, com.bumptech.glide.load.engine.Engine.EngineJobFactory r20, com.bumptech.glide.load.engine.Engine.DecodeJobFactory r21, com.bumptech.glide.load.engine.ResourceRecycler r22, boolean r23) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r10
            r7 = r11
            r10.<init>()
            r6.cache = r7
            com.bumptech.glide.load.engine.Engine$LazyDiskCacheProvider r8 = new com.bumptech.glide.load.engine.Engine$LazyDiskCacheProvider
            r0 = r12
            r8.<init>(r12)
            r6.diskCacheProvider = r8
            if (r19 != 0) goto L1e
            com.bumptech.glide.load.engine.ActiveResources r0 = new com.bumptech.glide.load.engine.ActiveResources
            r1 = r23
            r0.<init>(r1)
            goto L20
        L1e:
            r0 = r19
        L20:
            r6.activeResources = r0
            r0.setListener(r10)
            if (r18 != 0) goto L2d
            com.bumptech.glide.load.engine.EngineKeyFactory r0 = new com.bumptech.glide.load.engine.EngineKeyFactory
            r0.<init>()
            goto L2f
        L2d:
            r0 = r18
        L2f:
            r6.keyFactory = r0
            if (r17 != 0) goto L39
            com.bumptech.glide.load.engine.Jobs r0 = new com.bumptech.glide.load.engine.Jobs
            r0.<init>()
            goto L3b
        L39:
            r0 = r17
        L3b:
            r6.jobs = r0
            if (r20 != 0) goto L4c
            com.bumptech.glide.load.engine.Engine$EngineJobFactory r9 = new com.bumptech.glide.load.engine.Engine$EngineJobFactory
            r0 = r9
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            goto L4e
        L4c:
            r9 = r20
        L4e:
            r6.engineJobFactory = r9
            if (r21 != 0) goto L58
            com.bumptech.glide.load.engine.Engine$DecodeJobFactory r0 = new com.bumptech.glide.load.engine.Engine$DecodeJobFactory
            r0.<init>(r8)
            goto L5a
        L58:
            r0 = r21
        L5a:
            r6.decodeJobFactory = r0
            if (r22 != 0) goto L64
            com.bumptech.glide.load.engine.ResourceRecycler r0 = new com.bumptech.glide.load.engine.ResourceRecycler
            r0.<init>()
            goto L66
        L64:
            r0 = r22
        L66:
            r6.resourceRecycler = r0
            r11.setResourceRemovedListener(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.<init>(com.bumptech.glide.load.engine.cache.MemoryCache, com.bumptech.glide.load.engine.cache.DiskCache$Factory, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.Jobs, com.bumptech.glide.load.engine.EngineKeyFactory, com.bumptech.glide.load.engine.ActiveResources, com.bumptech.glide.load.engine.Engine$EngineJobFactory, com.bumptech.glide.load.engine.Engine$DecodeJobFactory, com.bumptech.glide.load.engine.ResourceRecycler, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <R> com.bumptech.glide.load.engine.Engine.LoadStatus load(com.bumptech.glide.GlideContext r32, java.lang.Object r33, com.bumptech.glide.load.Key r34, int r35, int r36, java.lang.Class<?> r37, java.lang.Class<R> r38, com.bumptech.glide.Priority r39, com.bumptech.glide.load.engine.DiskCacheStrategy r40, java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r41, boolean r42, boolean r43, com.bumptech.glide.load.Options r44, boolean r45, boolean r46, boolean r47, boolean r48, com.bumptech.glide.request.ResourceCallback r49, java.util.concurrent.Executor r50) {
        /*
            r31 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r31
            r0 = r45
            r8 = r49
            r9 = r50
            monitor-enter(r31)
            boolean r10 = com.bumptech.glide.load.engine.Engine.VERBOSE_IS_LOGGABLE     // Catch: java.lang.Throwable -> Lc2
            if (r10 == 0) goto L17
            long r2 = com.bumptech.glide.util.LogTime.getLogTime()     // Catch: java.lang.Throwable -> Lc2
            goto L19
        L17:
            r2 = 0
        L19:
            r11 = r2
            com.bumptech.glide.load.engine.EngineKeyFactory r13 = r1.keyFactory     // Catch: java.lang.Throwable -> Lc2
            r14 = r33
            r15 = r34
            r16 = r35
            r17 = r36
            r18 = r41
            r19 = r37
            r20 = r38
            r21 = r44
            com.bumptech.glide.load.engine.EngineKey r13 = r13.buildKey(r14, r15, r16, r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lc2
            com.bumptech.glide.load.engine.EngineResource r2 = r1.loadFromActiveResources(r13, r0)     // Catch: java.lang.Throwable -> Lc2
            r3 = 0
            if (r2 == 0) goto L45
            com.bumptech.glide.load.DataSource r0 = com.bumptech.glide.load.DataSource.MEMORY_CACHE     // Catch: java.lang.Throwable -> Lc2
            r8.onResourceReady(r2, r0)     // Catch: java.lang.Throwable -> Lc2
            if (r10 == 0) goto L43
            java.lang.String r0 = "Loaded resource from active resources"
            logWithTimeAndKey(r0, r11, r13)     // Catch: java.lang.Throwable -> Lc2
        L43:
            monitor-exit(r31)
            return r3
        L45:
            com.bumptech.glide.load.engine.EngineResource r2 = r1.loadFromCache(r13, r0)     // Catch: java.lang.Throwable -> Lc2
            if (r2 == 0) goto L59
            com.bumptech.glide.load.DataSource r0 = com.bumptech.glide.load.DataSource.MEMORY_CACHE     // Catch: java.lang.Throwable -> Lc2
            r8.onResourceReady(r2, r0)     // Catch: java.lang.Throwable -> Lc2
            if (r10 == 0) goto L57
            java.lang.String r0 = "Loaded resource from cache"
            logWithTimeAndKey(r0, r11, r13)     // Catch: java.lang.Throwable -> Lc2
        L57:
            monitor-exit(r31)
            return r3
        L59:
            com.bumptech.glide.load.engine.Jobs r2 = r1.jobs     // Catch: java.lang.Throwable -> Lc2
            r15 = r48
            com.bumptech.glide.load.engine.EngineJob r2 = r2.get(r13, r15)     // Catch: java.lang.Throwable -> Lc2
            if (r2 == 0) goto L74
            r2.addCallback(r8, r9)     // Catch: java.lang.Throwable -> Lc2
            if (r10 == 0) goto L6d
            java.lang.String r0 = "Added to existing load"
            logWithTimeAndKey(r0, r11, r13)     // Catch: java.lang.Throwable -> Lc2
        L6d:
            com.bumptech.glide.load.engine.Engine$LoadStatus r0 = new com.bumptech.glide.load.engine.Engine$LoadStatus     // Catch: java.lang.Throwable -> Lc2
            r0.<init>(r1, r8, r2)     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r31)
            return r0
        L74:
            com.bumptech.glide.load.engine.Engine$EngineJobFactory r2 = r1.engineJobFactory     // Catch: java.lang.Throwable -> Lc2
            r3 = r13
            r4 = r45
            r5 = r46
            r6 = r47
            r7 = r48
            com.bumptech.glide.load.engine.EngineJob r0 = r2.build(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Lc2
            com.bumptech.glide.load.engine.Engine$DecodeJobFactory r14 = r1.decodeJobFactory     // Catch: java.lang.Throwable -> Lc2
            r15 = r32
            r16 = r33
            r17 = r13
            r18 = r34
            r19 = r35
            r20 = r36
            r21 = r37
            r22 = r38
            r23 = r39
            r24 = r40
            r25 = r41
            r26 = r42
            r27 = r43
            r28 = r48
            r29 = r44
            r30 = r0
            com.bumptech.glide.load.engine.DecodeJob r2 = r14.build(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)     // Catch: java.lang.Throwable -> Lc2
            com.bumptech.glide.load.engine.Jobs r3 = r1.jobs     // Catch: java.lang.Throwable -> Lc2
            r3.put(r13, r0)     // Catch: java.lang.Throwable -> Lc2
            r0.addCallback(r8, r9)     // Catch: java.lang.Throwable -> Lc2
            r0.start(r2)     // Catch: java.lang.Throwable -> Lc2
            if (r10 == 0) goto Lbb
            java.lang.String r2 = "Started new load"
            logWithTimeAndKey(r2, r11, r13)     // Catch: java.lang.Throwable -> Lc2
        Lbb:
            com.bumptech.glide.load.engine.Engine$LoadStatus r2 = new com.bumptech.glide.load.engine.Engine$LoadStatus     // Catch: java.lang.Throwable -> Lc2
            r2.<init>(r1, r8, r0)     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r31)
            return r2
        Lc2:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> Lc2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.load(com.bumptech.glide.GlideContext, java.lang.Object, com.bumptech.glide.load.Key, int, int, java.lang.Class, java.lang.Class, com.bumptech.glide.Priority, com.bumptech.glide.load.engine.DiskCacheStrategy, java.util.Map, boolean, boolean, com.bumptech.glide.load.Options, boolean, boolean, boolean, boolean, com.bumptech.glide.request.ResourceCallback, java.util.concurrent.Executor):com.bumptech.glide.load.engine.Engine$LoadStatus");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void logWithTimeAndKey(java.lang.String r1, long r2, com.bumptech.glide.load.Key r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r0 = " in "
            java.lang.StringBuilder r1 = r1.append(r0)
            double r2 = com.bumptech.glide.util.LogTime.getElapsedMillis(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "ms, key: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Engine"
            android.util.Log.v(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.logWithTimeAndKey(java.lang.String, long, com.bumptech.glide.load.Key):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.load.engine.EngineResource<?> loadFromActiveResources(com.bumptech.glide.load.Key r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r2 = 0
            return r2
        L9:
            com.bumptech.glide.load.engine.ActiveResources r3 = r1.activeResources
            com.bumptech.glide.load.engine.EngineResource r2 = r3.get(r2)
            if (r2 == 0) goto L14
            r2.acquire()
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.loadFromActiveResources(com.bumptech.glide.load.Key, boolean):com.bumptech.glide.load.engine.EngineResource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.load.engine.EngineResource<?> loadFromCache(com.bumptech.glide.load.Key r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r2 = 0
            return r2
        L9:
            com.bumptech.glide.load.engine.EngineResource r3 = r1.getEngineResourceFromCache(r2)
            if (r3 == 0) goto L17
            r3.acquire()
            com.bumptech.glide.load.engine.ActiveResources r0 = r1.activeResources
            r0.activate(r2, r3)
        L17:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.loadFromCache(com.bumptech.glide.load.Key, boolean):com.bumptech.glide.load.engine.EngineResource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.load.engine.EngineResource<?> getEngineResourceFromCache(com.bumptech.glide.load.Key r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.cache.MemoryCache r0 = r2.cache
            com.bumptech.glide.load.engine.Resource r3 = r0.remove(r3)
            if (r3 != 0) goto Lf
            r3 = 0
            goto L1d
        Lf:
            boolean r0 = r3 instanceof com.bumptech.glide.load.engine.EngineResource
            if (r0 == 0) goto L16
            com.bumptech.glide.load.engine.EngineResource r3 = (com.bumptech.glide.load.engine.EngineResource) r3
            goto L1d
        L16:
            com.bumptech.glide.load.engine.EngineResource r0 = new com.bumptech.glide.load.engine.EngineResource
            r1 = 1
            r0.<init>(r3, r1, r1)
            r3 = r0
        L1d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.getEngineResourceFromCache(com.bumptech.glide.load.Key):com.bumptech.glide.load.engine.EngineResource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void release(com.bumptech.glide.load.engine.Resource<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof com.bumptech.glide.load.engine.EngineResource
            if (r0 == 0) goto Lf
            com.bumptech.glide.load.engine.EngineResource r2 = (com.bumptech.glide.load.engine.EngineResource) r2
            r2.release()
            return
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot release anything but an EngineResource"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.release(com.bumptech.glide.load.engine.Resource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.EngineJobListener
    public synchronized void onEngineJobComplete(com.bumptech.glide.load.engine.EngineJob<?> r2, com.bumptech.glide.load.Key r3, com.bumptech.glide.load.engine.EngineResource<?> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            if (r4 == 0) goto L16
            r4.setResourceListener(r3, r1)     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r4.isCacheable()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L16
            com.bumptech.glide.load.engine.ActiveResources r0 = r1.activeResources     // Catch: java.lang.Throwable -> L1d
            r0.activate(r3, r4)     // Catch: java.lang.Throwable -> L1d
        L16:
            com.bumptech.glide.load.engine.Jobs r4 = r1.jobs     // Catch: java.lang.Throwable -> L1d
            r4.removeIfCurrent(r3, r2)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r1)
            return
        L1d:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.onEngineJobComplete(com.bumptech.glide.load.engine.EngineJob, com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineResource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.EngineJobListener
    public synchronized void onEngineJobCancelled(com.bumptech.glide.load.engine.EngineJob<?> r2, com.bumptech.glide.load.Key r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            com.bumptech.glide.load.engine.Jobs r0 = r1.jobs     // Catch: java.lang.Throwable -> Ld
            r0.removeIfCurrent(r3, r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.onEngineJobCancelled(com.bumptech.glide.load.engine.EngineJob, com.bumptech.glide.load.Key):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.cache.MemoryCache.ResourceRemovedListener
    public void onResourceRemoved(com.bumptech.glide.load.engine.Resource<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.ResourceRecycler r0 = r1.resourceRecycler
            r0.recycle(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.onResourceRemoved(com.bumptech.glide.load.engine.Resource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.EngineResource.ResourceListener
    public synchronized void onResourceReleased(com.bumptech.glide.load.Key r2, com.bumptech.glide.load.engine.EngineResource<?> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            com.bumptech.glide.load.engine.ActiveResources r0 = r1.activeResources     // Catch: java.lang.Throwable -> L1e
            r0.deactivate(r2)     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r3.isCacheable()     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L17
            com.bumptech.glide.load.engine.cache.MemoryCache r0 = r1.cache     // Catch: java.lang.Throwable -> L1e
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L1e
            goto L1c
        L17:
            com.bumptech.glide.load.engine.ResourceRecycler r2 = r1.resourceRecycler     // Catch: java.lang.Throwable -> L1e
            r2.recycle(r3)     // Catch: java.lang.Throwable -> L1e
        L1c:
            monitor-exit(r1)
            return
        L1e:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.onResourceReleased(com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineResource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clearDiskCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.Engine$LazyDiskCacheProvider r0 = r1.diskCacheProvider
            com.bumptech.glide.load.engine.cache.DiskCache r0 = r0.getDiskCache()
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.clearDiskCache():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void shutdown() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.Engine$EngineJobFactory r0 = r1.engineJobFactory
            r0.shutdown()
            com.bumptech.glide.load.engine.Engine$LazyDiskCacheProvider r0 = r1.diskCacheProvider
            r0.clearDiskCacheIfCreated()
            com.bumptech.glide.load.engine.ActiveResources r0 = r1.activeResources
            r0.shutdown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.shutdown():void");
    }

    public class LoadStatus {
        private final ResourceCallback cb;
        private final EngineJob<?> engineJob;
        final /* synthetic */ Engine this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LoadStatus(com.bumptech.glide.load.engine.Engine r2, com.bumptech.glide.request.ResourceCallback r3, com.bumptech.glide.load.engine.EngineJob<?> r4) {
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
                r1.engineJob = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.LoadStatus.<init>(com.bumptech.glide.load.engine.Engine, com.bumptech.glide.request.ResourceCallback, com.bumptech.glide.load.engine.EngineJob):void");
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
                com.bumptech.glide.load.engine.Engine r0 = r3.this$0
                monitor-enter(r0)
                com.bumptech.glide.load.engine.EngineJob<?> r1 = r3.engineJob     // Catch: java.lang.Throwable -> L11
                com.bumptech.glide.request.ResourceCallback r2 = r3.cb     // Catch: java.lang.Throwable -> L11
                r1.removeCallback(r2)     // Catch: java.lang.Throwable -> L11
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                return
            L11:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.LoadStatus.cancel():void");
        }
    }

    private static class LazyDiskCacheProvider implements DecodeJob.DiskCacheProvider {
        private volatile DiskCache diskCache;
        private final DiskCache.Factory factory;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LazyDiskCacheProvider(com.bumptech.glide.load.engine.cache.DiskCache.Factory r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.factory = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.LazyDiskCacheProvider.<init>(com.bumptech.glide.load.engine.cache.DiskCache$Factory):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        synchronized void clearDiskCacheIfCreated() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                monitor-enter(r1)
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r1.diskCache     // Catch: java.lang.Throwable -> L13
                if (r0 != 0) goto Lc
                monitor-exit(r1)
                return
            Lc:
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r1.diskCache     // Catch: java.lang.Throwable -> L13
                r0.clear()     // Catch: java.lang.Throwable -> L13
                monitor-exit(r1)
                return
            L13:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.LazyDiskCacheProvider.clearDiskCacheIfCreated():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.engine.DecodeJob.DiskCacheProvider
        public com.bumptech.glide.load.engine.cache.DiskCache getDiskCache() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r1.diskCache
                if (r0 != 0) goto L26
                monitor-enter(r1)
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r1.diskCache     // Catch: java.lang.Throwable -> L23
                if (r0 != 0) goto L16
                com.bumptech.glide.load.engine.cache.DiskCache$Factory r0 = r1.factory     // Catch: java.lang.Throwable -> L23
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r0.build()     // Catch: java.lang.Throwable -> L23
                r1.diskCache = r0     // Catch: java.lang.Throwable -> L23
            L16:
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r1.diskCache     // Catch: java.lang.Throwable -> L23
                if (r0 != 0) goto L21
                com.bumptech.glide.load.engine.cache.DiskCacheAdapter r0 = new com.bumptech.glide.load.engine.cache.DiskCacheAdapter     // Catch: java.lang.Throwable -> L23
                r0.<init>()     // Catch: java.lang.Throwable -> L23
                r1.diskCache = r0     // Catch: java.lang.Throwable -> L23
            L21:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
                goto L26
            L23:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
                throw r0
            L26:
                com.bumptech.glide.load.engine.cache.DiskCache r0 = r1.diskCache
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.LazyDiskCacheProvider.getDiskCache():com.bumptech.glide.load.engine.cache.DiskCache");
        }
    }

    static class DecodeJobFactory {
        private int creationOrder;
        final DecodeJob.DiskCacheProvider diskCacheProvider;
        final Pools.Pool<DecodeJob<?>> pool;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DecodeJobFactory(com.bumptech.glide.load.engine.DecodeJob.DiskCacheProvider r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                com.bumptech.glide.load.engine.Engine$DecodeJobFactory$1 r0 = new com.bumptech.glide.load.engine.Engine$DecodeJobFactory$1
                r0.<init>(r2)
                r1 = 150(0x96, float:2.1E-43)
                androidx.core.util.Pools$Pool r0 = com.bumptech.glide.util.pool.FactoryPools.threadSafe(r1, r0)
                r2.pool = r0
                r2.diskCacheProvider = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.DecodeJobFactory.<init>(com.bumptech.glide.load.engine.DecodeJob$DiskCacheProvider):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        <R> com.bumptech.glide.load.engine.DecodeJob<R> build(com.bumptech.glide.GlideContext r20, java.lang.Object r21, com.bumptech.glide.load.engine.EngineKey r22, com.bumptech.glide.load.Key r23, int r24, int r25, java.lang.Class<?> r26, java.lang.Class<R> r27, com.bumptech.glide.Priority r28, com.bumptech.glide.load.engine.DiskCacheStrategy r29, java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r30, boolean r31, boolean r32, boolean r33, com.bumptech.glide.load.Options r34, com.bumptech.glide.load.engine.DecodeJob.Callback<R> r35) {
            /*
                r19 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r19
                r2 = r20
                r3 = r21
                r4 = r22
                r5 = r23
                r6 = r24
                r7 = r25
                r8 = r26
                r9 = r27
                r10 = r28
                r11 = r29
                r12 = r30
                r13 = r31
                r14 = r32
                r15 = r33
                r16 = r34
                r17 = r35
                androidx.core.util.Pools$Pool<com.bumptech.glide.load.engine.DecodeJob<?>> r1 = r0.pool
                java.lang.Object r1 = r1.acquire()
                com.bumptech.glide.load.engine.DecodeJob r1 = (com.bumptech.glide.load.engine.DecodeJob) r1
                java.lang.Object r1 = com.bumptech.glide.util.Preconditions.checkNotNull(r1)
                com.bumptech.glide.load.engine.DecodeJob r1 = (com.bumptech.glide.load.engine.DecodeJob) r1
                r20 = r1
                int r1 = r0.creationOrder
                r18 = r1
                int r1 = r1 + 1
                r0.creationOrder = r1
                r1 = r20
                com.bumptech.glide.load.engine.DecodeJob r1 = r1.init(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.DecodeJobFactory.build(com.bumptech.glide.GlideContext, java.lang.Object, com.bumptech.glide.load.engine.EngineKey, com.bumptech.glide.load.Key, int, int, java.lang.Class, java.lang.Class, com.bumptech.glide.Priority, com.bumptech.glide.load.engine.DiskCacheStrategy, java.util.Map, boolean, boolean, boolean, com.bumptech.glide.load.Options, com.bumptech.glide.load.engine.DecodeJob$Callback):com.bumptech.glide.load.engine.DecodeJob");
        }
    }

    static class EngineJobFactory {
        final GlideExecutor animationExecutor;
        final GlideExecutor diskCacheExecutor;
        final EngineJobListener listener;
        final Pools.Pool<EngineJob<?>> pool;
        final GlideExecutor sourceExecutor;
        final GlideExecutor sourceUnlimitedExecutor;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EngineJobFactory(com.bumptech.glide.load.engine.executor.GlideExecutor r3, com.bumptech.glide.load.engine.executor.GlideExecutor r4, com.bumptech.glide.load.engine.executor.GlideExecutor r5, com.bumptech.glide.load.engine.executor.GlideExecutor r6, com.bumptech.glide.load.engine.EngineJobListener r7) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                com.bumptech.glide.load.engine.Engine$EngineJobFactory$1 r0 = new com.bumptech.glide.load.engine.Engine$EngineJobFactory$1
                r0.<init>(r2)
                r1 = 150(0x96, float:2.1E-43)
                androidx.core.util.Pools$Pool r0 = com.bumptech.glide.util.pool.FactoryPools.threadSafe(r1, r0)
                r2.pool = r0
                r2.diskCacheExecutor = r3
                r2.sourceExecutor = r4
                r2.sourceUnlimitedExecutor = r5
                r2.animationExecutor = r6
                r2.listener = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.EngineJobFactory.<init>(com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.executor.GlideExecutor, com.bumptech.glide.load.engine.EngineJobListener):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void shutdown() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.diskCacheExecutor
                com.bumptech.glide.util.Executors.shutdownAndAwaitTermination(r0)
                com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.sourceExecutor
                com.bumptech.glide.util.Executors.shutdownAndAwaitTermination(r0)
                com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.sourceUnlimitedExecutor
                com.bumptech.glide.util.Executors.shutdownAndAwaitTermination(r0)
                com.bumptech.glide.load.engine.executor.GlideExecutor r0 = r1.animationExecutor
                com.bumptech.glide.util.Executors.shutdownAndAwaitTermination(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.EngineJobFactory.shutdown():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        <R> com.bumptech.glide.load.engine.EngineJob<R> build(com.bumptech.glide.load.Key r8, boolean r9, boolean r10, boolean r11, boolean r12) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.util.Pools$Pool<com.bumptech.glide.load.engine.EngineJob<?>> r0 = r7.pool
                java.lang.Object r0 = r0.acquire()
                com.bumptech.glide.load.engine.EngineJob r0 = (com.bumptech.glide.load.engine.EngineJob) r0
                java.lang.Object r0 = com.bumptech.glide.util.Preconditions.checkNotNull(r0)
                r1 = r0
                com.bumptech.glide.load.engine.EngineJob r1 = (com.bumptech.glide.load.engine.EngineJob) r1
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r6 = r12
                com.bumptech.glide.load.engine.EngineJob r8 = r1.init(r2, r3, r4, r5, r6)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.EngineJobFactory.build(com.bumptech.glide.load.Key, boolean, boolean, boolean, boolean):com.bumptech.glide.load.engine.EngineJob");
        }
    }
}
