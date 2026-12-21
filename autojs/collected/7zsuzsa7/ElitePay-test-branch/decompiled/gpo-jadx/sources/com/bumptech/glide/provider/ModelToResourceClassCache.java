package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class ModelToResourceClassCache {
    private final ArrayMap<MultiClassKey, List<Class<?>>> registeredResourceClassCache;
    private final AtomicReference<MultiClassKey> resourceClassKeyRef;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ModelToResourceClassCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.resourceClassKeyRef = r0
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            r1.registeredResourceClassCache = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ModelToResourceClassCache.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.Class<?>> get(java.lang.Class<?> r3, java.lang.Class<?> r4, java.lang.Class<?> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<com.bumptech.glide.util.MultiClassKey> r0 = r2.resourceClassKeyRef
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            com.bumptech.glide.util.MultiClassKey r0 = (com.bumptech.glide.util.MultiClassKey) r0
            if (r0 != 0) goto L16
            com.bumptech.glide.util.MultiClassKey r0 = new com.bumptech.glide.util.MultiClassKey
            r0.<init>(r3, r4, r5)
            goto L19
        L16:
            r0.set(r3, r4, r5)
        L19:
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, java.util.List<java.lang.Class<?>>> r3 = r2.registeredResourceClassCache
            monitor-enter(r3)
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, java.util.List<java.lang.Class<?>>> r4 = r2.registeredResourceClassCache     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.Throwable -> L2b
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            java.util.concurrent.atomic.AtomicReference<com.bumptech.glide.util.MultiClassKey> r3 = r2.resourceClassKeyRef
            r3.set(r0)
            return r4
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ModelToResourceClassCache.get(java.lang.Class, java.lang.Class, java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void put(java.lang.Class<?> r4, java.lang.Class<?> r5, java.lang.Class<?> r6, java.util.List<java.lang.Class<?>> r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, java.util.List<java.lang.Class<?>>> r0 = r3.registeredResourceClassCache
            monitor-enter(r0)
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, java.util.List<java.lang.Class<?>>> r1 = r3.registeredResourceClassCache     // Catch: java.lang.Throwable -> L14
            com.bumptech.glide.util.MultiClassKey r2 = new com.bumptech.glide.util.MultiClassKey     // Catch: java.lang.Throwable -> L14
            r2.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L14
            r1.put(r2, r7)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ModelToResourceClassCache.put(java.lang.Class, java.lang.Class, java.lang.Class, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clear() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, java.util.List<java.lang.Class<?>>> r0 = r2.registeredResourceClassCache
            monitor-enter(r0)
            androidx.collection.ArrayMap<com.bumptech.glide.util.MultiClassKey, java.util.List<java.lang.Class<?>>> r1 = r2.registeredResourceClassCache     // Catch: java.lang.Throwable -> Lf
            r1.clear()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ModelToResourceClassCache.clear():void");
    }
}
