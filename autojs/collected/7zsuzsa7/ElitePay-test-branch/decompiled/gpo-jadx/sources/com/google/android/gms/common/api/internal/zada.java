package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zada<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
    private ResultTransform<? super R, ? extends Result> zaa;
    private zada<? extends Result> zab;
    private volatile ResultCallbacks<? super R> zac;
    private PendingResult<R> zad;
    private final Object zae;
    private Status zaf;
    private final WeakReference<GoogleApiClient> zag;
    private final zacz zah;
    private boolean zai;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zada(java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.zaa = r0
            r2.zab = r0
            r2.zac = r0
            r2.zad = r0
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r2.zae = r1
            r2.zaf = r0
            r0 = 0
            r2.zai = r0
            java.lang.String r0 = "GoogleApiClient reference must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3, r0)
            r2.zag = r3
            java.lang.Object r3 = r3.get()
            com.google.android.gms.common.api.GoogleApiClient r3 = (com.google.android.gms.common.api.GoogleApiClient) r3
            com.google.android.gms.common.api.internal.zacz r0 = new com.google.android.gms.common.api.internal.zacz
            if (r3 == 0) goto L33
            android.os.Looper r3 = r3.getLooper()
            goto L37
        L33:
            android.os.Looper r3 = android.os.Looper.getMainLooper()
        L37:
            r0.<init>(r2, r3)
            r2.zah = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.<init>(java.lang.ref.WeakReference):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.common.api.ResultTransform zaa(com.google.android.gms.common.api.internal.zada r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r1 = r1.zaa
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zaa(com.google.android.gms.common.api.internal.zada):com.google.android.gms.common.api.ResultTransform");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.common.api.internal.zacz zab(com.google.android.gms.common.api.internal.zada r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zacz r1 = r1.zah
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zab(com.google.android.gms.common.api.internal.zada):com.google.android.gms.common.api.internal.zacz");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.common.api.internal.zada zac(com.google.android.gms.common.api.internal.zada r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zada<? extends com.google.android.gms.common.api.Result> r1 = r1.zab
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zac(com.google.android.gms.common.api.internal.zada):com.google.android.gms.common.api.internal.zada");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.lang.Object zad(com.google.android.gms.common.api.internal.zada r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r1 = r1.zae
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zad(com.google.android.gms.common.api.internal.zada):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.lang.ref.WeakReference zae(com.google.android.gms.common.api.internal.zada r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r1 = r1.zag
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zae(com.google.android.gms.common.api.internal.zada):java.lang.ref.WeakReference");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zaf(com.google.android.gms.common.api.internal.zada r1, com.google.android.gms.common.api.Result r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            zan(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zaf(com.google.android.gms.common.api.internal.zada, com.google.android.gms.common.api.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zag(com.google.android.gms.common.api.internal.zada r1, com.google.android.gms.common.api.Status r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaj(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zag(com.google.android.gms.common.api.internal.zada, com.google.android.gms.common.api.Status):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zaj(com.google.android.gms.common.api.Status r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.zae
            monitor-enter(r0)
            r1.zaf = r2     // Catch: java.lang.Throwable -> Lf
            r1.zal(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zaj(com.google.android.gms.common.api.Status):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zak() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r0 = r2.zaa
            if (r0 != 0) goto Lf
            com.google.android.gms.common.api.ResultCallbacks<? super R extends com.google.android.gms.common.api.Result> r0 = r2.zac
            if (r0 == 0) goto Le
            goto Lf
        Le:
            return
        Lf:
            java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r0 = r2.zag
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.GoogleApiClient r0 = (com.google.android.gms.common.api.GoogleApiClient) r0
            boolean r1 = r2.zai
            if (r1 != 0) goto L27
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r1 = r2.zaa
            if (r1 == 0) goto L27
            if (r0 == 0) goto L27
            r0.zao(r2)
            r0 = 1
            r2.zai = r0
        L27:
            com.google.android.gms.common.api.Status r0 = r2.zaf
            if (r0 == 0) goto L2f
            r2.zal(r0)
            return
        L2f:
            com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result> r0 = r2.zad
            if (r0 == 0) goto L36
            r0.setResultCallback(r2)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zak():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zal(com.google.android.gms.common.api.Status r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.zae
            monitor-enter(r0)
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r1 = r2.zaa     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L24
            com.google.android.gms.common.api.Status r3 = r1.onFailure(r3)     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = "onFailure must not return null"
            java.lang.Object r3 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r3, r1)     // Catch: java.lang.Throwable -> L37
            com.google.android.gms.common.api.Status r3 = (com.google.android.gms.common.api.Status) r3     // Catch: java.lang.Throwable -> L37
            com.google.android.gms.common.api.internal.zada<? extends com.google.android.gms.common.api.Result> r1 = r2.zab     // Catch: java.lang.Throwable -> L37
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L37
            com.google.android.gms.common.api.internal.zada r1 = (com.google.android.gms.common.api.internal.zada) r1     // Catch: java.lang.Throwable -> L37
            r1.zaj(r3)     // Catch: java.lang.Throwable -> L37
            goto L35
        L24:
            boolean r1 = r2.zam()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L35
            com.google.android.gms.common.api.ResultCallbacks<? super R extends com.google.android.gms.common.api.Result> r1 = r2.zac     // Catch: java.lang.Throwable -> L37
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L37
            com.google.android.gms.common.api.ResultCallbacks r1 = (com.google.android.gms.common.api.ResultCallbacks) r1     // Catch: java.lang.Throwable -> L37
            r1.onFailure(r3)     // Catch: java.lang.Throwable -> L37
        L35:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            return
        L37:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zal(com.google.android.gms.common.api.Status):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean zam() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r0 = r2.zag
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.GoogleApiClient r0 = (com.google.android.gms.common.api.GoogleApiClient) r0
            com.google.android.gms.common.api.ResultCallbacks<? super R extends com.google.android.gms.common.api.Result> r1 = r2.zac
            if (r1 == 0) goto L15
            if (r0 == 0) goto L15
            r0 = 1
            return r0
        L15:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zam():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final void zan(com.google.android.gms.common.api.Result r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof com.google.android.gms.common.api.Releasable
            if (r0 == 0) goto L2b
            r0 = r2
            com.google.android.gms.common.api.Releasable r0 = (com.google.android.gms.common.api.Releasable) r0     // Catch: java.lang.RuntimeException -> L10
            r0.release()     // Catch: java.lang.RuntimeException -> L10
            return
        L10:
            r0 = move-exception
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r1.length()
            java.lang.String r1 = "Unable to release "
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r1.concat(r2)
            java.lang.String r1 = "TransformedResultImpl"
            android.util.Log.w(r1, r2, r0)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zan(com.google.android.gms.common.api.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.TransformedResult
    public final void andFinally(com.google.android.gms.common.api.ResultCallbacks<? super R> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r5.zae
            monitor-enter(r0)
            com.google.android.gms.common.api.ResultCallbacks<? super R extends com.google.android.gms.common.api.Result> r1 = r5.zac     // Catch: java.lang.Throwable -> L28
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L10
            r1 = r2
            goto L11
        L10:
            r1 = r3
        L11:
            java.lang.String r4 = "Cannot call andFinally() twice."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r4)     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r1 = r5.zaa     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L1b
            goto L1c
        L1b:
            r2 = r3
        L1c:
            java.lang.String r1 = "Cannot call then() and andFinally() on the same TransformedResult."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r1)     // Catch: java.lang.Throwable -> L28
            r5.zac = r6     // Catch: java.lang.Throwable -> L28
            r5.zak()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.andFinally(com.google.android.gms.common.api.ResultCallbacks):void");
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
    public final void onResult(R r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.zae
            monitor-enter(r0)
            com.google.android.gms.common.api.Status r1 = r4.getStatus()     // Catch: java.lang.Throwable -> L41
            boolean r1 = r1.isSuccess()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L35
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r1 = r3.zaa     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L23
            java.util.concurrent.ExecutorService r1 = com.google.android.gms.common.api.internal.zaco.zaa()     // Catch: java.lang.Throwable -> L41
            com.google.android.gms.common.api.internal.zacy r2 = new com.google.android.gms.common.api.internal.zacy     // Catch: java.lang.Throwable -> L41
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L41
            r1.submit(r2)     // Catch: java.lang.Throwable -> L41
            goto L3f
        L23:
            boolean r1 = r3.zam()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L3f
            com.google.android.gms.common.api.ResultCallbacks<? super R extends com.google.android.gms.common.api.Result> r1 = r3.zac     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L41
            com.google.android.gms.common.api.ResultCallbacks r1 = (com.google.android.gms.common.api.ResultCallbacks) r1     // Catch: java.lang.Throwable -> L41
            r1.onSuccess(r4)     // Catch: java.lang.Throwable -> L41
            goto L3f
        L35:
            com.google.android.gms.common.api.Status r1 = r4.getStatus()     // Catch: java.lang.Throwable -> L41
            r3.zaj(r1)     // Catch: java.lang.Throwable -> L41
            zan(r4)     // Catch: java.lang.Throwable -> L41
        L3f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L41
            return
        L41:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L41
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.onResult(com.google.android.gms.common.api.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.TransformedResult
    public final <S extends com.google.android.gms.common.api.Result> com.google.android.gms.common.api.TransformedResult<S> then(com.google.android.gms.common.api.ResultTransform<? super R, ? extends S> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r5.zae
            monitor-enter(r0)
            com.google.android.gms.common.api.ResultTransform<? super R extends com.google.android.gms.common.api.Result, ? extends com.google.android.gms.common.api.Result> r1 = r5.zaa     // Catch: java.lang.Throwable -> L31
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L10
            r1 = r2
            goto L11
        L10:
            r1 = r3
        L11:
            java.lang.String r4 = "Cannot call then() twice."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r4)     // Catch: java.lang.Throwable -> L31
            com.google.android.gms.common.api.ResultCallbacks<? super R extends com.google.android.gms.common.api.Result> r1 = r5.zac     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L1b
            goto L1c
        L1b:
            r2 = r3
        L1c:
            java.lang.String r1 = "Cannot call then() and andFinally() on the same TransformedResult."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r1)     // Catch: java.lang.Throwable -> L31
            r5.zaa = r6     // Catch: java.lang.Throwable -> L31
            com.google.android.gms.common.api.internal.zada r6 = new com.google.android.gms.common.api.internal.zada     // Catch: java.lang.Throwable -> L31
            java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r1 = r5.zag     // Catch: java.lang.Throwable -> L31
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L31
            r5.zab = r6     // Catch: java.lang.Throwable -> L31
            r5.zak()     // Catch: java.lang.Throwable -> L31
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            return r6
        L31:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.then(com.google.android.gms.common.api.ResultTransform):com.google.android.gms.common.api.TransformedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zah() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.zac = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zah():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zai(com.google.android.gms.common.api.PendingResult<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.zae
            monitor-enter(r0)
            r1.zad = r2     // Catch: java.lang.Throwable -> Lf
            r1.zak()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zada.zai(com.google.android.gms.common.api.PendingResult):void");
    }
}
