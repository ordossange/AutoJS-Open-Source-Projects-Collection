package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {
    static final Object DISPOSED;
    static final Object DONE;
    static final int FUTURE_INDEX = 1;
    static final int PARENT_INDEX = 0;
    static final int THREAD_INDEX = 2;
    private static final long serialVersionUID = -6120223772001106981L;
    final Runnable actual;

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
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            io.reactivex.internal.schedulers.ScheduledRunnable.DONE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ScheduledRunnable(java.lang.Runnable r2, io.reactivex.internal.disposables.DisposableContainer r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            r1.<init>(r0)
            r1.actual = r2
            r2 = 0
            r1.lazySet(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.<init>(java.lang.Runnable, io.reactivex.internal.disposables.DisposableContainer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.concurrent.Callable
    public java.lang.Object call() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.run()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.call():java.lang.Object");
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
    public void run() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r1 = 2
            r5.lazySet(r1, r0)
            r0 = 0
            r2 = 1
            r3 = 0
            java.lang.Runnable r4 = r5.actual     // Catch: java.lang.Throwable -> L16
            r4.run()     // Catch: java.lang.Throwable -> L16
            goto L1a
        L16:
            r4 = move-exception
            io.reactivex.plugins.RxJavaPlugins.onError(r4)     // Catch: java.lang.Throwable -> L45
        L1a:
            r5.lazySet(r1, r0)
            java.lang.Object r0 = r5.get(r3)
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r0 == r1) goto L34
            if (r0 == 0) goto L34
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r1 = r5.compareAndSet(r3, r0, r1)
            if (r1 == 0) goto L34
            io.reactivex.internal.disposables.DisposableContainer r0 = (io.reactivex.internal.disposables.DisposableContainer) r0
            r0.delete(r5)
        L34:
            java.lang.Object r0 = r5.get(r2)
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r0 == r1) goto L44
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r0 = r5.compareAndSet(r2, r0, r1)
            if (r0 == 0) goto L34
        L44:
            return
        L45:
            r4 = move-exception
            r5.lazySet(r1, r0)
            java.lang.Object r0 = r5.get(r3)
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r0 == r1) goto L60
            if (r0 == 0) goto L60
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r1 = r5.compareAndSet(r3, r0, r1)
            if (r1 == 0) goto L60
            io.reactivex.internal.disposables.DisposableContainer r0 = (io.reactivex.internal.disposables.DisposableContainer) r0
            r0.delete(r5)
        L60:
            java.lang.Object r0 = r5.get(r2)
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r0 == r1) goto L71
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r0 = r5.compareAndSet(r2, r0, r1)
            if (r0 != 0) goto L71
            goto L60
        L71:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.run():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFuture(java.util.concurrent.Future<?> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.Object r1 = r3.get(r0)
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            if (r1 != r2) goto Lf
            return
        Lf:
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r1 != r2) goto L24
            r1 = 2
            java.lang.Object r1 = r3.get(r1)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            if (r1 == r2) goto L1f
            goto L20
        L1f:
            r0 = 0
        L20:
            r4.cancel(r0)
            return
        L24:
            boolean r0 = r3.compareAndSet(r0, r1, r4)
            if (r0 == 0) goto L5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.setFuture(java.util.concurrent.Future):void");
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
    public void dispose() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.Object r1 = r5.get(r0)
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            r3 = 0
            if (r1 == r2) goto L2e
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r1 != r2) goto L14
            goto L2e
        L14:
            boolean r2 = r5.compareAndSet(r0, r1, r2)
            if (r2 == 0) goto L5
            if (r1 == 0) goto L2e
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1
            r2 = 2
            java.lang.Object r2 = r5.get(r2)
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            if (r2 == r4) goto L2a
            goto L2b
        L2a:
            r0 = r3
        L2b:
            r1.cancel(r0)
        L2e:
            java.lang.Object r0 = r5.get(r3)
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            if (r0 == r1) goto L48
            java.lang.Object r1 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r0 == r1) goto L48
            if (r0 != 0) goto L3d
            goto L48
        L3d:
            boolean r1 = r5.compareAndSet(r3, r0, r1)
            if (r1 == 0) goto L2e
            io.reactivex.internal.disposables.DisposableContainer r0 = (io.reactivex.internal.disposables.DisposableContainer) r0
            r0.delete(r5)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.dispose():void");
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
    public boolean isDisposed() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.Object r1 = r3.get(r0)
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r1 == r2) goto L14
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            if (r1 != r2) goto L13
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.isDisposed():boolean");
    }
}
