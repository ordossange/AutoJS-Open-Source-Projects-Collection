package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable {
    protected static final FutureTask<Void> DISPOSED;
    protected static final FutureTask<Void> FINISHED;
    private static final long serialVersionUID = 1811839108042568751L;
    protected final Runnable runnable;
    protected Thread runner;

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
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            java.lang.Runnable r1 = io.reactivex.internal.functions.Functions.EMPTY_RUNNABLE
            r2 = 0
            r0.<init>(r1, r2)
            io.reactivex.internal.schedulers.AbstractDirectTask.FINISHED = r0
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            java.lang.Runnable r1 = io.reactivex.internal.functions.Functions.EMPTY_RUNNABLE
            r0.<init>(r1, r2)
            io.reactivex.internal.schedulers.AbstractDirectTask.DISPOSED = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.AbstractDirectTask.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AbstractDirectTask(java.lang.Runnable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.runnable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.AbstractDirectTask.<init>(java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.get()
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            java.util.concurrent.FutureTask<java.lang.Void> r1 = io.reactivex.internal.schedulers.AbstractDirectTask.FINISHED
            if (r0 == r1) goto L29
            java.util.concurrent.FutureTask<java.lang.Void> r1 = io.reactivex.internal.schedulers.AbstractDirectTask.DISPOSED
            if (r0 == r1) goto L29
            boolean r1 = r3.compareAndSet(r0, r1)
            if (r1 == 0) goto L29
            if (r0 == 0) goto L29
            java.lang.Thread r1 = r3.runner
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            if (r1 == r2) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            r0.cancel(r1)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.AbstractDirectTask.dispose():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.get()
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            java.util.concurrent.FutureTask<java.lang.Void> r1 = io.reactivex.internal.schedulers.AbstractDirectTask.FINISHED
            if (r0 == r1) goto L16
            java.util.concurrent.FutureTask<java.lang.Void> r1 = io.reactivex.internal.schedulers.AbstractDirectTask.DISPOSED
            if (r0 != r1) goto L14
            goto L16
        L14:
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.AbstractDirectTask.isDisposed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setFuture(java.util.concurrent.Future<?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.get()
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            java.util.concurrent.FutureTask<java.lang.Void> r1 = io.reactivex.internal.schedulers.AbstractDirectTask.FINISHED
            if (r0 != r1) goto L10
            goto L29
        L10:
            java.util.concurrent.FutureTask<java.lang.Void> r1 = io.reactivex.internal.schedulers.AbstractDirectTask.DISPOSED
            if (r0 != r1) goto L23
            java.lang.Thread r0 = r2.runner
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            if (r0 == r1) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            r3.cancel(r0)
            goto L29
        L23:
            boolean r0 = r2.compareAndSet(r0, r3)
            if (r0 == 0) goto L5
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.AbstractDirectTask.setFuture(java.util.concurrent.Future):void");
    }
}
