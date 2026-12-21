package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zaal implements BaseGmsClient.ConnectionProgressReportCallbacks {
    private final WeakReference<zaaw> zaa;
    private final Api<?> zab;
    private final boolean zac;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zaal(com.google.android.gms.common.api.internal.zaaw r2, com.google.android.gms.common.api.Api<?> r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.zaa = r0
            r1.zab = r3
            r1.zac = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaal.<init>(com.google.android.gms.common.api.internal.zaaw, com.google.android.gms.common.api.Api, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ boolean zaa(com.google.android.gms.common.api.internal.zaal r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.zac
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaal.zaa(com.google.android.gms.common.api.internal.zaal):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void onReportServiceBinding(com.google.android.gms.common.ConnectionResult r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference<com.google.android.gms.common.api.internal.zaaw> r0 = r4.zaa
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.internal.zaaw r0 = (com.google.android.gms.common.api.internal.zaaw) r0
            if (r0 != 0) goto L10
            return
        L10:
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.google.android.gms.common.api.internal.zabi r2 = com.google.android.gms.common.api.internal.zaaw.zak(r0)
            com.google.android.gms.common.api.internal.zabe r2 = r2.zag
            android.os.Looper r2 = r2.getLooper()
            r3 = 0
            if (r1 != r2) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = r3
        L24:
            java.lang.String r2 = "onReportServiceBinding must be called on the GoogleApiClient handler thread"
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r2)
            java.util.concurrent.locks.Lock r1 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
            r1.lock()
            boolean r1 = com.google.android.gms.common.api.internal.zaaw.zaw(r0, r3)     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L3e
            java.util.concurrent.locks.Lock r5 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
        L3a:
            r5.unlock()
            return
        L3e:
            boolean r1 = r5.isSuccess()     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L4b
            com.google.android.gms.common.api.Api<?> r1 = r4.zab     // Catch: java.lang.Throwable -> L59
            boolean r2 = r4.zac     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.internal.zaaw.zat(r0, r5, r1, r2)     // Catch: java.lang.Throwable -> L59
        L4b:
            boolean r5 = com.google.android.gms.common.api.internal.zaaw.zax(r0)     // Catch: java.lang.Throwable -> L59
            if (r5 == 0) goto L54
            com.google.android.gms.common.api.internal.zaaw.zau(r0)     // Catch: java.lang.Throwable -> L59
        L54:
            java.util.concurrent.locks.Lock r5 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
            goto L3a
        L59:
            r5 = move-exception
            java.util.concurrent.locks.Lock r0 = com.google.android.gms.common.api.internal.zaaw.zap(r0)
            r0.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaal.onReportServiceBinding(com.google.android.gms.common.ConnectionResult):void");
    }
}
