package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zabb implements ResultCallback<Status> {
    final /* synthetic */ StatusPendingResult zaa;
    final /* synthetic */ boolean zab;
    final /* synthetic */ GoogleApiClient zac;
    final /* synthetic */ zabe zad;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zabb(com.google.android.gms.common.api.internal.zabe r2, com.google.android.gms.common.api.internal.StatusPendingResult r3, boolean r4, com.google.android.gms.common.api.GoogleApiClient r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zad = r2
            r1.zaa = r3
            r1.zab = r4
            r1.zac = r5
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabb.<init>(com.google.android.gms.common.api.internal.zabe, com.google.android.gms.common.api.internal.StatusPendingResult, boolean, com.google.android.gms.common.api.GoogleApiClient):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.ResultCallback
    public final /* bridge */ /* synthetic */ void onResult(com.google.android.gms.common.api.Result r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.Status r2 = (com.google.android.gms.common.api.Status) r2
            com.google.android.gms.common.api.internal.zabe r0 = r1.zad
            android.content.Context r0 = com.google.android.gms.common.api.internal.zabe.zae(r0)
            com.google.android.gms.auth.api.signin.internal.Storage r0 = com.google.android.gms.auth.api.signin.internal.Storage.getInstance(r0)
            r0.zac()
            boolean r0 = r2.isSuccess()
            if (r0 == 0) goto L2a
            com.google.android.gms.common.api.internal.zabe r0 = r1.zad
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L2a
            com.google.android.gms.common.api.internal.zabe r0 = r1.zad
            r0.disconnect()
            r0.connect()
        L2a:
            com.google.android.gms.common.api.internal.StatusPendingResult r0 = r1.zaa
            r0.setResult(r2)
            boolean r2 = r1.zab
            if (r2 == 0) goto L38
            com.google.android.gms.common.api.GoogleApiClient r2 = r1.zac
            r2.disconnect()
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabb.onResult(com.google.android.gms.common.api.Result):void");
    }
}
