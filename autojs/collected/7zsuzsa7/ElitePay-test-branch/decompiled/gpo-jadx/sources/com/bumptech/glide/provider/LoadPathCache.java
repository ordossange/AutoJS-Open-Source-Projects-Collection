package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.util.MultiClassKey;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class LoadPathCache {
    private static final LoadPath<?, ?, ?> NO_PATHS_SIGNAL;
    private final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> cache;
    private final AtomicReference<MultiClassKey> keyRef;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LoadPathCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            r1.cache = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.keyRef = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.LoadPathCache.<init>():void");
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
            com.bumptech.glide.load.engine.LoadPath r6 = new com.bumptech.glide.load.engine.LoadPath
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            com.bumptech.glide.load.engine.DecodePath r0 = new com.bumptech.glide.load.engine.DecodePath
            java.lang.Class<java.lang.Object> r8 = java.lang.Object.class
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            java.util.List r11 = java.util.Collections.emptyList()
            com.bumptech.glide.load.resource.transcode.UnitTranscoder r12 = new com.bumptech.glide.load.resource.transcode.UnitTranscoder
            r12.<init>()
            r13 = 0
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            java.util.List r4 = java.util.Collections.singletonList(r0)
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            com.bumptech.glide.provider.LoadPathCache.NO_PATHS_SIGNAL = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.LoadPathCache.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEmptyLoadPath(com.bumptech.glide.load.engine.LoadPath<?, ?, ?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.LoadPath<?, ?, ?> r0 = com.bumptech.glide.provider.LoadPathCache.NO_PATHS_SIGNAL
            boolean r2 = r0.equals(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.LoadPathCache.isEmptyLoadPath(com.bumptech.glide.load.engine.LoadPath):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.LoadPath<Data, TResource, Transcode> get(java.lang.Class<Data> r2, java.lang.Class<TResource> r3, java.lang.Class<Transcode> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.MultiClassKey r2 = r1.getKey(r2, r3, r4)
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, com.bumptech.glide.load.engine.LoadPath<?, ?, ?>> r3 = r1.cache
            monitor-enter(r3)
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, com.bumptech.glide.load.engine.LoadPath<?, ?, ?>> r4 = r1.cache     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L1b
            com.bumptech.glide.load.engine.LoadPath r4 = (com.bumptech.glide.load.engine.LoadPath) r4     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            java.util.concurrent.atomic.AtomicReference<com.bumptech.glide.util.MultiClassKey> r3 = r1.keyRef
            r3.set(r2)
            return r4
        L1b:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.LoadPathCache.get(java.lang.Class, java.lang.Class, java.lang.Class):com.bumptech.glide.load.engine.LoadPath");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void put(java.lang.Class<?> r4, java.lang.Class<?> r5, java.lang.Class<?> r6, com.bumptech.glide.load.engine.LoadPath<?, ?, ?> r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, com.bumptech.glide.load.engine.LoadPath<?, ?, ?>> r0 = r3.cache
            monitor-enter(r0)
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, com.bumptech.glide.load.engine.LoadPath<?, ?, ?>> r1 = r3.cache     // Catch: java.lang.Throwable -> L19
            com.bumptech.glide.util.MultiClassKey r2 = new com.bumptech.glide.util.MultiClassKey     // Catch: java.lang.Throwable -> L19
            r2.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L19
            if (r7 == 0) goto L12
            goto L14
        L12:
            com.bumptech.glide.load.engine.LoadPath<?, ?, ?> r7 = com.bumptech.glide.provider.LoadPathCache.NO_PATHS_SIGNAL     // Catch: java.lang.Throwable -> L19
        L14:
            r1.put(r2, r7)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L19:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.LoadPathCache.put(java.lang.Class, java.lang.Class, java.lang.Class, com.bumptech.glide.load.engine.LoadPath):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.util.MultiClassKey getKey(java.lang.Class<?> r3, java.lang.Class<?> r4, java.lang.Class<?> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<com.bumptech.glide.util.MultiClassKey> r0 = r2.keyRef
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            com.bumptech.glide.util.MultiClassKey r0 = (com.bumptech.glide.util.MultiClassKey) r0
            if (r0 != 0) goto L15
            com.bumptech.glide.util.MultiClassKey r0 = new com.bumptech.glide.util.MultiClassKey
            r0.<init>()
        L15:
            r0.set(r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.LoadPathCache.getKey(java.lang.Class, java.lang.Class, java.lang.Class):com.bumptech.glide.util.MultiClassKey");
    }
}
