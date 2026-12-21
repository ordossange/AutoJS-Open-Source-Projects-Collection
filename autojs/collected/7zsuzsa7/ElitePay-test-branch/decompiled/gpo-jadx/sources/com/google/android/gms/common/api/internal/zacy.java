package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Result;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zacy implements Runnable {
    final /* synthetic */ Result zaa;
    final /* synthetic */ zada zab;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zacy(com.google.android.gms.common.api.internal.zada r2, com.google.android.gms.common.api.Result r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zab = r2
            r1.zaa = r3
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacy.<init>(com.google.android.gms.common.api.internal.zada, com.google.android.gms.common.api.Result):void");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = 0
            java.lang.ThreadLocal<java.lang.Boolean> r2 = com.google.android.gms.common.api.internal.BasePendingResult.zaa     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            r2.set(r3)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.internal.zada r2 = r5.zab     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.ResultTransform r2 = com.google.android.gms.common.api.internal.zada.zaa(r2)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.ResultTransform r2 = (com.google.android.gms.common.api.ResultTransform) r2     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.Result r3 = r5.zaa     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.PendingResult r2 = r2.onSuccess(r3)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.internal.zada r3 = r5.zab     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.internal.zacz r4 = com.google.android.gms.common.api.internal.zada.zab(r3)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            com.google.android.gms.common.api.internal.zacz r3 = com.google.android.gms.common.api.internal.zada.zab(r3)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            android.os.Message r2 = r3.obtainMessage(r1, r2)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            r4.sendMessage(r2)     // Catch: java.lang.Throwable -> L57 java.lang.RuntimeException -> L59
            java.lang.ThreadLocal<java.lang.Boolean> r0 = com.google.android.gms.common.api.internal.BasePendingResult.zaa
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.set(r1)
            com.google.android.gms.common.api.internal.zada r0 = r5.zab
            com.google.android.gms.common.api.Result r1 = r5.zaa
            com.google.android.gms.common.api.internal.zada.zaf(r0, r1)
            com.google.android.gms.common.api.internal.zada r0 = r5.zab
            java.lang.ref.WeakReference r0 = com.google.android.gms.common.api.internal.zada.zae(r0)
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.GoogleApiClient r0 = (com.google.android.gms.common.api.GoogleApiClient) r0
            if (r0 == 0) goto L8a
        L51:
            com.google.android.gms.common.api.internal.zada r1 = r5.zab
            r0.zap(r1)
            return
        L57:
            r0 = move-exception
            goto L8b
        L59:
            r2 = move-exception
            com.google.android.gms.common.api.internal.zada r3 = r5.zab     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.common.api.internal.zacz r4 = com.google.android.gms.common.api.internal.zada.zab(r3)     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.common.api.internal.zacz r3 = com.google.android.gms.common.api.internal.zada.zab(r3)     // Catch: java.lang.Throwable -> L57
            android.os.Message r0 = r3.obtainMessage(r0, r2)     // Catch: java.lang.Throwable -> L57
            r4.sendMessage(r0)     // Catch: java.lang.Throwable -> L57
            java.lang.ThreadLocal<java.lang.Boolean> r0 = com.google.android.gms.common.api.internal.BasePendingResult.zaa
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.set(r1)
            com.google.android.gms.common.api.internal.zada r0 = r5.zab
            com.google.android.gms.common.api.Result r1 = r5.zaa
            com.google.android.gms.common.api.internal.zada.zaf(r0, r1)
            com.google.android.gms.common.api.internal.zada r0 = r5.zab
            java.lang.ref.WeakReference r0 = com.google.android.gms.common.api.internal.zada.zae(r0)
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.GoogleApiClient r0 = (com.google.android.gms.common.api.GoogleApiClient) r0
            if (r0 == 0) goto L8a
            goto L51
        L8a:
            return
        L8b:
            java.lang.ThreadLocal<java.lang.Boolean> r2 = com.google.android.gms.common.api.internal.BasePendingResult.zaa
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.set(r1)
            com.google.android.gms.common.api.internal.zada r1 = r5.zab
            com.google.android.gms.common.api.Result r2 = r5.zaa
            com.google.android.gms.common.api.internal.zada.zaf(r1, r2)
            com.google.android.gms.common.api.internal.zada r1 = r5.zab
            java.lang.ref.WeakReference r1 = com.google.android.gms.common.api.internal.zada.zae(r1)
            java.lang.Object r1 = r1.get()
            com.google.android.gms.common.api.GoogleApiClient r1 = (com.google.android.gms.common.api.GoogleApiClient) r1
            if (r1 != 0) goto Laa
            goto Laf
        Laa:
            com.google.android.gms.common.api.internal.zada r2 = r5.zab
            r1.zap(r2)
        Laf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacy.run():void");
    }
}
