package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zab implements PendingResult.StatusListener {
    final /* synthetic */ Batch zaa;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zab(com.google.android.gms.common.api.Batch r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaa = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.zab.<init>(com.google.android.gms.common.api.Batch):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void onComplete(com.google.android.gms.common.api.Status r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.Batch r0 = r4.zaa
            java.lang.Object r0 = com.google.android.gms.common.api.Batch.zab(r0)
            monitor-enter(r0)
            com.google.android.gms.common.api.Batch r1 = r4.zaa     // Catch: java.lang.Throwable -> L6b
            boolean r1 = r1.isCanceled()     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            return
        L16:
            boolean r1 = r5.isCanceled()     // Catch: java.lang.Throwable -> L6b
            r2 = 1
            if (r1 == 0) goto L23
            com.google.android.gms.common.api.Batch r5 = r4.zaa     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.common.api.Batch.zad(r5, r2)     // Catch: java.lang.Throwable -> L6b
            goto L2e
        L23:
            boolean r5 = r5.isSuccess()     // Catch: java.lang.Throwable -> L6b
            if (r5 != 0) goto L2e
            com.google.android.gms.common.api.Batch r5 = r4.zaa     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.common.api.Batch.zac(r5, r2)     // Catch: java.lang.Throwable -> L6b
        L2e:
            com.google.android.gms.common.api.Batch r5 = r4.zaa     // Catch: java.lang.Throwable -> L6b
            int r1 = com.google.android.gms.common.api.Batch.zaa(r5)     // Catch: java.lang.Throwable -> L6b
            int r1 = r1 + (-1)
            com.google.android.gms.common.api.Batch.zae(r5, r1)     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.common.api.Batch r5 = r4.zaa     // Catch: java.lang.Throwable -> L6b
            int r1 = com.google.android.gms.common.api.Batch.zaa(r5)     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L69
            boolean r1 = com.google.android.gms.common.api.Batch.zah(r5)     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L4b
            com.google.android.gms.common.api.Batch.zaf(r5)     // Catch: java.lang.Throwable -> L6b
            goto L69
        L4b:
            boolean r5 = com.google.android.gms.common.api.Batch.zag(r5)     // Catch: java.lang.Throwable -> L6b
            if (r5 == 0) goto L59
            com.google.android.gms.common.api.Status r5 = new com.google.android.gms.common.api.Status     // Catch: java.lang.Throwable -> L6b
            r1 = 13
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L6b
            goto L5b
        L59:
            com.google.android.gms.common.api.Status r5 = com.google.android.gms.common.api.Status.RESULT_SUCCESS     // Catch: java.lang.Throwable -> L6b
        L5b:
            com.google.android.gms.common.api.Batch r1 = r4.zaa     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.common.api.BatchResult r2 = new com.google.android.gms.common.api.BatchResult     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.common.api.PendingResult[] r3 = com.google.android.gms.common.api.Batch.zai(r1)     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r5, r3)     // Catch: java.lang.Throwable -> L6b
            r1.setResult(r2)     // Catch: java.lang.Throwable -> L6b
        L69:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            return
        L6b:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.zab.onComplete(com.google.android.gms.common.api.Status):void");
    }
}
