package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class zaav implements Runnable {
    final /* synthetic */ zaaw zab;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zaav(com.google.android.gms.common.api.internal.zaaw r2, com.google.android.gms.common.api.internal.zaau r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zab = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaav.<init>(com.google.android.gms.common.api.internal.zaaw, com.google.android.gms.common.api.internal.zaau):void");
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
    public final void run() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zaaw r0 = r2.zab
            java.util.concurrent.locks.Lock r0 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
            r0.lock()
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2a
            if (r0 == 0) goto L1e
            com.google.android.gms.common.api.internal.zaaw r0 = r2.zab
            java.util.concurrent.locks.Lock r0 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
        L1a:
            r0.unlock()
            return
        L1e:
            r2.zaa()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2a
            com.google.android.gms.common.api.internal.zaaw r0 = r2.zab
            java.util.concurrent.locks.Lock r0 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
            goto L1a
        L28:
            r0 = move-exception
            goto L3b
        L2a:
            r0 = move-exception
            com.google.android.gms.common.api.internal.zaaw r1 = r2.zab     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.common.api.internal.zabi r1 = com.google.android.gms.common.api.internal.zaaw.zak(r1)     // Catch: java.lang.Throwable -> L28
            r1.zam(r0)     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.common.api.internal.zaaw r0 = r2.zab
            java.util.concurrent.locks.Lock r0 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
            goto L1a
        L3b:
            com.google.android.gms.common.api.internal.zaaw r1 = r2.zab
            java.util.concurrent.locks.Lock r1 = com.google.android.gms.common.api.internal.zaaw.zap(r1)
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaav.run():void");
    }

    protected abstract void zaa();
}
