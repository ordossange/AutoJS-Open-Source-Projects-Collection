package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class zabg {
    private final zabf zaa;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected zabg(com.google.android.gms.common.api.internal.zabf r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zaa = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabg.<init>(com.google.android.gms.common.api.internal.zabf):void");
    }

    protected abstract void zaa();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zab(com.google.android.gms.common.api.internal.zabi r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = com.google.android.gms.common.api.internal.zabi.zah(r3)
            r0.lock()
            com.google.android.gms.common.api.internal.zabf r0 = com.google.android.gms.common.api.internal.zabi.zag(r3)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.common.api.internal.zabf r1 = r2.zaa     // Catch: java.lang.Throwable -> L24
            if (r0 == r1) goto L1c
            java.util.concurrent.locks.Lock r3 = com.google.android.gms.common.api.internal.zabi.zah(r3)
        L18:
            r3.unlock()
            return
        L1c:
            r2.zaa()     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.locks.Lock r3 = com.google.android.gms.common.api.internal.zabi.zah(r3)
            goto L18
        L24:
            r0 = move-exception
            java.util.concurrent.locks.Lock r3 = com.google.android.gms.common.api.internal.zabi.zah(r3)
            r3.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabg.zab(com.google.android.gms.common.api.internal.zabi):void");
    }
}
