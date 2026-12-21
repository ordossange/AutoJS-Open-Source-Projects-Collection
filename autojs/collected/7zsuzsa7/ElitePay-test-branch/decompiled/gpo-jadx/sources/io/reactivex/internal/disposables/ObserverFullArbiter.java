package io.reactivex.internal.disposables;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class ObserverFullArbiter<T> extends FullArbiterPad1 implements Disposable {
    final Observer<? super T> actual;
    volatile boolean cancelled;
    final SpscLinkedArrayQueue<Object> queue;
    Disposable resource;
    volatile Disposable s;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ObserverFullArbiter(io.reactivex.Observer<? super T> r2, io.reactivex.disposables.Disposable r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.actual = r2
            r1.resource = r3
            io.reactivex.internal.queue.SpscLinkedArrayQueue r2 = new io.reactivex.internal.queue.SpscLinkedArrayQueue
            r2.<init>(r4)
            r1.queue = r2
            io.reactivex.internal.disposables.EmptyDisposable r2 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE
            r1.s = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.<init>(io.reactivex.Observer, io.reactivex.disposables.Disposable, int):void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelled
            if (r0 != 0) goto Lf
            r0 = 1
            r1.cancelled = r0
            r1.disposeResource()
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.dispose():void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.Disposable r0 = r1.resource
            if (r0 == 0) goto Le
            boolean r0 = r0.isDisposed()
            goto L10
        Le:
            boolean r0 = r1.cancelled
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.isDisposed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void disposeResource() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.Disposable r0 = r2.resource
            r1 = 0
            r2.resource = r1
            if (r0 == 0) goto Lf
            r0.dispose()
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.disposeResource():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean setDisposable(io.reactivex.disposables.Disposable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.cancelled
            if (r0 == 0) goto Lb
            r3 = 0
            return r3
        Lb:
            io.reactivex.internal.queue.SpscLinkedArrayQueue<java.lang.Object> r0 = r2.queue
            io.reactivex.disposables.Disposable r1 = r2.s
            java.lang.Object r3 = io.reactivex.internal.util.NotificationLite.disposable(r3)
            r0.offer(r1, r3)
            r2.drain()
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.setDisposable(io.reactivex.disposables.Disposable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean onNext(T r2, io.reactivex.disposables.Disposable r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelled
            if (r0 == 0) goto Lb
            r2 = 0
            return r2
        Lb:
            io.reactivex.internal.queue.SpscLinkedArrayQueue<java.lang.Object> r0 = r1.queue
            java.lang.Object r2 = io.reactivex.internal.util.NotificationLite.next(r2)
            r0.offer(r3, r2)
            r1.drain()
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.onNext(java.lang.Object, io.reactivex.disposables.Disposable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onError(java.lang.Throwable r2, io.reactivex.disposables.Disposable r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelled
            if (r0 == 0) goto Ld
            io.reactivex.plugins.RxJavaPlugins.onError(r2)
            return
        Ld:
            io.reactivex.internal.queue.SpscLinkedArrayQueue<java.lang.Object> r0 = r1.queue
            java.lang.Object r2 = io.reactivex.internal.util.NotificationLite.error(r2)
            r0.offer(r3, r2)
            r1.drain()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.onError(java.lang.Throwable, io.reactivex.disposables.Disposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onComplete(io.reactivex.disposables.Disposable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.queue.SpscLinkedArrayQueue<java.lang.Object> r0 = r2.queue
            java.lang.Object r1 = io.reactivex.internal.util.NotificationLite.complete()
            r0.offer(r3, r1)
            r2.drain()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.onComplete(io.reactivex.disposables.Disposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void drain() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicInteger r0 = r7.wip
            int r0 = r0.getAndIncrement()
            if (r0 == 0) goto Le
            return
        Le:
            io.reactivex.internal.queue.SpscLinkedArrayQueue<java.lang.Object> r0 = r7.queue
            io.reactivex.Observer<? super T> r1 = r7.actual
            r2 = 1
            r3 = r2
        L14:
            java.lang.Object r4 = r0.poll()
            if (r4 != 0) goto L24
            java.util.concurrent.atomic.AtomicInteger r4 = r7.wip
            int r3 = -r3
            int r3 = r4.addAndGet(r3)
            if (r3 != 0) goto L14
            return
        L24:
            java.lang.Object r5 = r0.poll()
            io.reactivex.disposables.Disposable r6 = r7.s
            if (r4 != r6) goto L14
            boolean r4 = io.reactivex.internal.util.NotificationLite.isDisposable(r5)
            if (r4 == 0) goto L46
            io.reactivex.disposables.Disposable r4 = io.reactivex.internal.util.NotificationLite.getDisposable(r5)
            io.reactivex.disposables.Disposable r5 = r7.s
            r5.dispose()
            boolean r5 = r7.cancelled
            if (r5 != 0) goto L42
            r7.s = r4
            goto L14
        L42:
            r4.dispose()
            goto L14
        L46:
            boolean r4 = io.reactivex.internal.util.NotificationLite.isError(r5)
            if (r4 == 0) goto L64
            r0.clear()
            r7.disposeResource()
            java.lang.Throwable r4 = io.reactivex.internal.util.NotificationLite.getError(r5)
            boolean r5 = r7.cancelled
            if (r5 != 0) goto L60
            r7.cancelled = r2
            r1.onError(r4)
            goto L14
        L60:
            io.reactivex.plugins.RxJavaPlugins.onError(r4)
            goto L14
        L64:
            boolean r4 = io.reactivex.internal.util.NotificationLite.isComplete(r5)
            if (r4 == 0) goto L7a
            r0.clear()
            r7.disposeResource()
            boolean r4 = r7.cancelled
            if (r4 != 0) goto L14
            r7.cancelled = r2
            r1.onComplete()
            goto L14
        L7a:
            java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.getValue(r5)
            r1.onNext(r4)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ObserverFullArbiter.drain():void");
    }
}
