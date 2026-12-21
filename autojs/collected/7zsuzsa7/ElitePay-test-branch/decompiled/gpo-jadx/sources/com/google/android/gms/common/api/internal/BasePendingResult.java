package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ICancelToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {
    static final ThreadLocal<Boolean> zaa;
    public static final /* synthetic */ int zad = 0;
    private zas mResultGuardian;
    protected final CallbackHandler<R> zab;
    protected final WeakReference<GoogleApiClient> zac;
    private final Object zae;
    private final CountDownLatch zaf;
    private final ArrayList<PendingResult.StatusListener> zag;
    private ResultCallback<? super R> zah;
    private final AtomicReference<zadb> zai;
    private R zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;
    private ICancelToken zao;
    private volatile zada<R> zap;
    private boolean zaq;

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
            com.google.android.gms.common.api.internal.zaq r0 = new com.google.android.gms.common.api.internal.zaq
            r0.<init>()
            com.google.android.gms.common.api.internal.BasePendingResult.zaa = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    BasePendingResult() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.zae = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.zaf = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.zag = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.zai = r0
            r0 = 0
            r2.zaq = r0
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler r0 = new com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.zab = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r1 = 0
            r0.<init>(r1)
            r2.zac = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final R zaa() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.zae
            monitor-enter(r0)
            boolean r1 = r4.zal     // Catch: java.lang.Throwable -> L3c
            r2 = 1
            r1 = r1 ^ r2
            java.lang.String r3 = "Result has already been consumed."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r3)     // Catch: java.lang.Throwable -> L3c
            boolean r1 = r4.isReady()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = "Result is not ready."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r3)     // Catch: java.lang.Throwable -> L3c
            R extends com.google.android.gms.common.api.Result r1 = r4.zaj     // Catch: java.lang.Throwable -> L3c
            r3 = 0
            r4.zaj = r3     // Catch: java.lang.Throwable -> L3c
            r4.zah = r3     // Catch: java.lang.Throwable -> L3c
            r4.zal = r2     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.atomic.AtomicReference<com.google.android.gms.common.api.internal.zadb> r0 = r4.zai
            java.lang.Object r0 = r0.getAndSet(r3)
            com.google.android.gms.common.api.internal.zadb r0 = (com.google.android.gms.common.api.internal.zadb) r0
            if (r0 == 0) goto L35
            com.google.android.gms.common.api.internal.zadc r0 = r0.zaa
            java.util.Set<com.google.android.gms.common.api.internal.BasePendingResult<?>> r0 = r0.zab
            r0.remove(r4)
        L35:
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            com.google.android.gms.common.api.Result r0 = (com.google.android.gms.common.api.Result) r0
            return r0
        L3c:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zaa():com.google.android.gms.common.api.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zab(R r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.zaj = r5
            com.google.android.gms.common.api.Status r5 = r5.getStatus()
            r4.zak = r5
            r5 = 0
            r4.zao = r5
            java.util.concurrent.CountDownLatch r0 = r4.zaf
            r0.countDown()
            boolean r0 = r4.zam
            if (r0 == 0) goto L1c
            r4.zah = r5
            goto L3d
        L1c:
            com.google.android.gms.common.api.ResultCallback<? super R extends com.google.android.gms.common.api.Result> r0 = r4.zah
            if (r0 != 0) goto L2e
            R extends com.google.android.gms.common.api.Result r0 = r4.zaj
            boolean r0 = r0 instanceof com.google.android.gms.common.api.Releasable
            if (r0 == 0) goto L3d
            com.google.android.gms.common.api.internal.zas r0 = new com.google.android.gms.common.api.internal.zas
            r0.<init>(r4, r5)
            r4.mResultGuardian = r0
            goto L3d
        L2e:
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler<R extends com.google.android.gms.common.api.Result> r5 = r4.zab
            r1 = 2
            r5.removeMessages(r1)
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler<R extends com.google.android.gms.common.api.Result> r5 = r4.zab
            com.google.android.gms.common.api.Result r1 = r4.zaa()
            r5.zaa(r0, r1)
        L3d:
            java.util.ArrayList<com.google.android.gms.common.api.PendingResult$StatusListener> r5 = r4.zag
            int r0 = r5.size()
            r1 = 0
        L44:
            if (r1 >= r0) goto L54
            java.lang.Object r2 = r5.get(r1)
            com.google.android.gms.common.api.PendingResult$StatusListener r2 = (com.google.android.gms.common.api.PendingResult.StatusListener) r2
            com.google.android.gms.common.api.Status r3 = r4.zak
            r2.onComplete(r3)
            int r1 = r1 + 1
            goto L44
        L54:
            java.util.ArrayList<com.google.android.gms.common.api.PendingResult$StatusListener> r5 = r4.zag
            r5.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zab(com.google.android.gms.common.api.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.common.api.Result zaj(com.google.android.gms.common.api.internal.BasePendingResult r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            R extends com.google.android.gms.common.api.Result r1 = r1.zaj
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zaj(com.google.android.gms.common.api.internal.BasePendingResult):com.google.android.gms.common.api.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void zal(com.google.android.gms.common.api.Result r2) {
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
            java.lang.String r1 = "BasePendingResult"
            android.util.Log.w(r1, r2, r0)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zal(com.google.android.gms.common.api.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final void addStatusListener(com.google.android.gms.common.api.PendingResult.StatusListener r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            java.lang.String r1 = "Callback cannot be null."
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0, r1)
            java.lang.Object r0 = r2.zae
            monitor-enter(r0)
            boolean r1 = r2.isReady()     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L1e
            com.google.android.gms.common.api.Status r1 = r2.zak     // Catch: java.lang.Throwable -> L25
            r3.onComplete(r1)     // Catch: java.lang.Throwable -> L25
            goto L23
        L1e:
            java.util.ArrayList<com.google.android.gms.common.api.PendingResult$StatusListener> r1 = r2.zag     // Catch: java.lang.Throwable -> L25
            r1.add(r3)     // Catch: java.lang.Throwable -> L25
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
            return
        L25:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.addStatusListener(com.google.android.gms.common.api.PendingResult$StatusListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final R await() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "await must not be called on the UI thread"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)
            boolean r0 = r3.zal
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "Result has already been consumed"
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r2)
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r0 = r3.zap
            if (r0 != 0) goto L18
            goto L19
        L18:
            r1 = 0
        L19:
            java.lang.String r0 = "Cannot await if then() has been called."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r0)
            java.util.concurrent.CountDownLatch r0 = r3.zaf     // Catch: java.lang.InterruptedException -> L24
            r0.await()     // Catch: java.lang.InterruptedException -> L24
            goto L29
        L24:
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.RESULT_INTERRUPTED
            r3.forceFailureUnlessReady(r0)
        L29:
            boolean r0 = r3.isReady()
            java.lang.String r1 = "Result is not ready."
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r1)
            com.google.android.gms.common.api.Result r0 = r3.zaa()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.await():com.google.android.gms.common.api.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public void cancel() {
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
            boolean r1 = r2.zam     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L2b
            boolean r1 = r2.zal     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L11
            goto L2b
        L11:
            com.google.android.gms.common.internal.ICancelToken r1 = r2.zao     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L18
            r1.cancel()     // Catch: android.os.RemoteException -> L18 java.lang.Throwable -> L2d
        L18:
            R extends com.google.android.gms.common.api.Result r1 = r2.zaj     // Catch: java.lang.Throwable -> L2d
            zal(r1)     // Catch: java.lang.Throwable -> L2d
            r1 = 1
            r2.zam = r1     // Catch: java.lang.Throwable -> L2d
            com.google.android.gms.common.api.Status r1 = com.google.android.gms.common.api.Status.RESULT_CANCELED     // Catch: java.lang.Throwable -> L2d
            com.google.android.gms.common.api.Result r1 = r2.createFailedResult(r1)     // Catch: java.lang.Throwable -> L2d
            r2.zab(r1)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            return
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            return
        L2d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.cancel():void");
    }

    protected abstract R createFailedResult(Status status);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public final void forceFailureUnlessReady(com.google.android.gms.common.api.Status r3) {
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
            boolean r1 = r2.isReady()     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L18
            com.google.android.gms.common.api.Result r3 = r2.createFailedResult(r3)     // Catch: java.lang.Throwable -> L1a
            r2.setResult(r3)     // Catch: java.lang.Throwable -> L1a
            r3 = 1
            r2.zan = r3     // Catch: java.lang.Throwable -> L1a
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return
        L1a:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.forceFailureUnlessReady(com.google.android.gms.common.api.Status):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final boolean isCanceled() {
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
            boolean r1 = r2.zam     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.isCanceled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean isReady() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CountDownLatch r0 = r4.zaf
            long r0 = r0.getCount()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L13
            r0 = 1
            return r0
        L13:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.isReady():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void setCancelToken(com.google.android.gms.common.internal.ICancelToken r2) {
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
            r1.zao = r2     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.setCancelToken(com.google.android.gms.common.internal.ICancelToken):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(com.google.android.gms.common.api.ResultCallback<? super R> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.zae
            monitor-enter(r0)
            if (r5 != 0) goto Lf
            r5 = 0
            r4.zah = r5     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            return
        Lf:
            boolean r1 = r4.zal     // Catch: java.lang.Throwable -> L3f
            r2 = 1
            r1 = r1 ^ r2
            java.lang.String r3 = "Result has already been consumed."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r3)     // Catch: java.lang.Throwable -> L3f
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r1 = r4.zap     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L1d
            goto L1e
        L1d:
            r2 = 0
        L1e:
            java.lang.String r1 = "Cannot set callbacks if then() has been called."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r1)     // Catch: java.lang.Throwable -> L3f
            boolean r1 = r4.isCanceled()     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L2b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            return
        L2b:
            boolean r1 = r4.isReady()     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L3b
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler<R extends com.google.android.gms.common.api.Result> r1 = r4.zab     // Catch: java.lang.Throwable -> L3f
            com.google.android.gms.common.api.Result r2 = r4.zaa()     // Catch: java.lang.Throwable -> L3f
            r1.zaa(r5, r2)     // Catch: java.lang.Throwable -> L3f
            goto L3d
        L3b:
            r4.zah = r5     // Catch: java.lang.Throwable -> L3f
        L3d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            return
        L3f:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.setResultCallback(com.google.android.gms.common.api.ResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final <S extends com.google.android.gms.common.api.Result> com.google.android.gms.common.api.TransformedResult<S> then(com.google.android.gms.common.api.ResultTransform<? super R, ? extends S> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.zal
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "Result has already been consumed."
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r2)
            java.lang.Object r0 = r5.zae
            monitor-enter(r0)
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r2 = r5.zap     // Catch: java.lang.Throwable -> L59
            r3 = 0
            if (r2 != 0) goto L18
            r2 = r1
            goto L19
        L18:
            r2 = r3
        L19:
            java.lang.String r4 = "Cannot call then() twice."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r4)     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.ResultCallback<? super R extends com.google.android.gms.common.api.Result> r2 = r5.zah     // Catch: java.lang.Throwable -> L59
            if (r2 != 0) goto L23
            r3 = r1
        L23:
            java.lang.String r2 = "Cannot call then() if callbacks are set."
            com.google.android.gms.common.internal.Preconditions.checkState(r3, r2)     // Catch: java.lang.Throwable -> L59
            boolean r2 = r5.zam     // Catch: java.lang.Throwable -> L59
            r2 = r2 ^ r1
            java.lang.String r3 = "Cannot call then() if result was canceled."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r3)     // Catch: java.lang.Throwable -> L59
            r5.zaq = r1     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.internal.zada r1 = new com.google.android.gms.common.api.internal.zada     // Catch: java.lang.Throwable -> L59
            java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r2 = r5.zac     // Catch: java.lang.Throwable -> L59
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L59
            r5.zap = r1     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r1 = r5.zap     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.TransformedResult r6 = r1.then(r6)     // Catch: java.lang.Throwable -> L59
            boolean r1 = r5.isReady()     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L53
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler<R extends com.google.android.gms.common.api.Result> r1 = r5.zab     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r2 = r5.zap     // Catch: java.lang.Throwable -> L59
            com.google.android.gms.common.api.Result r3 = r5.zaa()     // Catch: java.lang.Throwable -> L59
            r1.zaa(r2, r3)     // Catch: java.lang.Throwable -> L59
            goto L57
        L53:
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r1 = r5.zap     // Catch: java.lang.Throwable -> L59
            r5.zah = r1     // Catch: java.lang.Throwable -> L59
        L57:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            return r6
        L59:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.then(com.google.android.gms.common.api.ResultTransform):com.google.android.gms.common.api.TransformedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zak() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.zaq
            r1 = 1
            if (r0 != 0) goto L1a
            java.lang.ThreadLocal<java.lang.Boolean> r0 = com.google.android.gms.common.api.internal.BasePendingResult.zaa
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L19
            goto L1a
        L19:
            r1 = 0
        L1a:
            r2.zaq = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zak():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zam() {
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
            java.lang.ref.WeakReference<com.google.android.gms.common.api.GoogleApiClient> r1 = r2.zac     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.common.api.GoogleApiClient r1 = (com.google.android.gms.common.api.GoogleApiClient) r1     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L16
            boolean r1 = r2.zaq     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L19
        L16:
            r2.cancel()     // Catch: java.lang.Throwable -> L1f
        L19:
            boolean r1 = r2.isCanceled()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return r1
        L1f:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zam():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zan(com.google.android.gms.common.api.internal.zadb r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<com.google.android.gms.common.api.internal.zadb> r0 = r1.zai
            r0.set(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.zan(com.google.android.gms.common.api.internal.zadb):void");
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class CallbackHandler<R extends Result> extends com.google.android.gms.internal.base.zaq {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public CallbackHandler() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                r1.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.CallbackHandler.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.what
                r1 = 1
                if (r0 == r1) goto L37
                r1 = 2
                if (r0 == r1) goto L2d
                int r3 = r3.what
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 45
                r0.<init>(r1)
                java.lang.String r1 = "Don't know how to handle message: "
                r0.append(r1)
                r0.append(r3)
                java.lang.Exception r3 = new java.lang.Exception
                r3.<init>()
                java.lang.String r1 = "BasePendingResult"
                java.lang.String r0 = r0.toString()
                android.util.Log.wtf(r1, r0, r3)
                return
            L2d:
                java.lang.Object r3 = r3.obj
                com.google.android.gms.common.api.internal.BasePendingResult r3 = (com.google.android.gms.common.api.internal.BasePendingResult) r3
                com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.RESULT_TIMEOUT
                r3.forceFailureUnlessReady(r0)
                return
            L37:
                java.lang.Object r3 = r3.obj
                android.util.Pair r3 = (android.util.Pair) r3
                java.lang.Object r0 = r3.first
                com.google.android.gms.common.api.ResultCallback r0 = (com.google.android.gms.common.api.ResultCallback) r0
                java.lang.Object r3 = r3.second
                com.google.android.gms.common.api.Result r3 = (com.google.android.gms.common.api.Result) r3
                r0.onResult(r3)     // Catch: java.lang.RuntimeException -> L47
                return
            L47:
                r0 = move-exception
                com.google.android.gms.common.api.internal.BasePendingResult.zal(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.CallbackHandler.handleMessage(android.os.Message):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final void zaa(com.google.android.gms.common.api.ResultCallback<? super R> r2, R r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = com.google.android.gms.common.api.internal.BasePendingResult.zad
                java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
                com.google.android.gms.common.api.ResultCallback r2 = (com.google.android.gms.common.api.ResultCallback) r2
                android.util.Pair r0 = new android.util.Pair
                r0.<init>(r2, r3)
                r2 = 1
                android.os.Message r2 = r1.obtainMessage(r2, r0)
                r1.sendMessage(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.CallbackHandler.zaa(com.google.android.gms.common.api.ResultCallback, com.google.android.gms.common.api.Result):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public CallbackHandler(android.os.Looper r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.CallbackHandler.<init>(android.os.Looper):void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setResult(R r4) {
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
            boolean r1 = r3.zan     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L2c
            boolean r1 = r3.zam     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L2c
            r3.isReady()     // Catch: java.lang.Throwable -> L31
            boolean r1 = r3.isReady()     // Catch: java.lang.Throwable -> L31
            r1 = r1 ^ 1
            java.lang.String r2 = "Results have already been set"
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r2)     // Catch: java.lang.Throwable -> L31
            boolean r1 = r3.zal     // Catch: java.lang.Throwable -> L31
            r1 = r1 ^ 1
            java.lang.String r2 = "Result has already been consumed"
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r2)     // Catch: java.lang.Throwable -> L31
            r3.zab(r4)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            return
        L2c:
            zal(r4)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            return
        L31:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.setResult(com.google.android.gms.common.api.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    protected BasePendingResult(android.os.Looper r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.zae = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.zaf = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.zag = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.zai = r0
            r0 = 0
            r2.zaq = r0
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler r0 = new com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler
            r0.<init>(r3)
            r2.zab = r0
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r0 = 0
            r3.<init>(r0)
            r2.zac = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.<init>(android.os.Looper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final R await(long r4, java.util.concurrent.TimeUnit r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L10
            java.lang.String r0 = "await must not be called on the UI thread when time is greater than zero."
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)
        L10:
            boolean r0 = r3.zal
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "Result has already been consumed."
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r2)
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r0 = r3.zap
            if (r0 != 0) goto L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            java.lang.String r0 = "Cannot await if then() has been called."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r0)
            java.util.concurrent.CountDownLatch r0 = r3.zaf     // Catch: java.lang.InterruptedException -> L32
            boolean r4 = r0.await(r4, r6)     // Catch: java.lang.InterruptedException -> L32
            if (r4 != 0) goto L37
            com.google.android.gms.common.api.Status r4 = com.google.android.gms.common.api.Status.RESULT_TIMEOUT     // Catch: java.lang.InterruptedException -> L32
            r3.forceFailureUnlessReady(r4)     // Catch: java.lang.InterruptedException -> L32
            goto L37
        L32:
            com.google.android.gms.common.api.Status r4 = com.google.android.gms.common.api.Status.RESULT_INTERRUPTED
            r3.forceFailureUnlessReady(r4)
        L37:
            boolean r4 = r3.isReady()
            java.lang.String r5 = "Result is not ready."
            com.google.android.gms.common.internal.Preconditions.checkState(r4, r5)
            com.google.android.gms.common.api.Result r4 = r3.zaa()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.await(long, java.util.concurrent.TimeUnit):com.google.android.gms.common.api.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(com.google.android.gms.common.api.ResultCallback<? super R> r5, long r6, java.util.concurrent.TimeUnit r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.zae
            monitor-enter(r0)
            if (r5 != 0) goto Lf
            r5 = 0
            r4.zah = r5     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            return
        Lf:
            boolean r1 = r4.zal     // Catch: java.lang.Throwable -> L4d
            r2 = 1
            r1 = r1 ^ r2
            java.lang.String r3 = "Result has already been consumed."
            com.google.android.gms.common.internal.Preconditions.checkState(r1, r3)     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.common.api.internal.zada<R extends com.google.android.gms.common.api.Result> r1 = r4.zap     // Catch: java.lang.Throwable -> L4d
            if (r1 != 0) goto L1d
            goto L1e
        L1d:
            r2 = 0
        L1e:
            java.lang.String r1 = "Cannot set callbacks if then() has been called."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r1)     // Catch: java.lang.Throwable -> L4d
            boolean r1 = r4.isCanceled()     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L2b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            return
        L2b:
            boolean r1 = r4.isReady()     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L3b
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler<R extends com.google.android.gms.common.api.Result> r6 = r4.zab     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.common.api.Result r7 = r4.zaa()     // Catch: java.lang.Throwable -> L4d
            r6.zaa(r5, r7)     // Catch: java.lang.Throwable -> L4d
            goto L4b
        L3b:
            r4.zah = r5     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler<R extends com.google.android.gms.common.api.Result> r5 = r4.zab     // Catch: java.lang.Throwable -> L4d
            long r6 = r8.toMillis(r6)     // Catch: java.lang.Throwable -> L4d
            r8 = 2
            android.os.Message r8 = r5.obtainMessage(r8, r4)     // Catch: java.lang.Throwable -> L4d
            r5.sendMessageDelayed(r8, r6)     // Catch: java.lang.Throwable -> L4d
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            return
        L4d:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.setResultCallback(com.google.android.gms.common.api.ResultCallback, long, java.util.concurrent.TimeUnit):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected BasePendingResult(com.google.android.gms.common.api.GoogleApiClient r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.zae = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.zaf = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.zag = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.zai = r0
            r0 = 0
            r2.zaq = r0
            if (r3 == 0) goto L2f
            android.os.Looper r0 = r3.getLooper()
            goto L33
        L2f:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
        L33:
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler r1 = new com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler
            r1.<init>(r0)
            r2.zab = r1
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r2.zac = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.<init>(com.google.android.gms.common.api.GoogleApiClient):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected BasePendingResult(com.google.android.gms.common.api.internal.BasePendingResult.CallbackHandler<R> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.zae = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.zaf = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.zag = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.zai = r0
            r0 = 0
            r2.zaq = r0
            java.lang.String r0 = "CallbackHandler must not be null"
            java.lang.Object r3 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r3, r0)
            com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler r3 = (com.google.android.gms.common.api.internal.BasePendingResult.CallbackHandler) r3
            r2.zab = r3
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r0 = 0
            r3.<init>(r0)
            r2.zac = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.BasePendingResult.<init>(com.google.android.gms.common.api.internal.BasePendingResult$CallbackHandler):void");
    }
}
