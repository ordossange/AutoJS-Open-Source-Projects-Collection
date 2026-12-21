package io.reactivex.processors;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class AsyncProcessor<T> extends FlowableProcessor<T> {
    static final AsyncSubscription[] EMPTY;
    static final AsyncSubscription[] TERMINATED;
    Throwable error;
    final AtomicReference<AsyncSubscription<T>[]> subscribers;
    T value;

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
            r0 = 0
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = new io.reactivex.processors.AsyncProcessor.AsyncSubscription[r0]
            io.reactivex.processors.AsyncProcessor.EMPTY = r1
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r0 = new io.reactivex.processors.AsyncProcessor.AsyncSubscription[r0]
            io.reactivex.processors.AsyncProcessor.TERMINATED = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @io.reactivex.annotations.CheckReturnValue
    public static <T> io.reactivex.processors.AsyncProcessor<T> create() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.processors.AsyncProcessor r0 = new io.reactivex.processors.AsyncProcessor
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.create():io.reactivex.processors.AsyncProcessor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AsyncProcessor() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.EMPTY
            r0.<init>(r1)
            r2.subscribers = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(org.reactivestreams.Subscription r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L13
            r3.cancel()
            return
        L13:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.request(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.onSubscribe(org.reactivestreams.Subscription):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.reactivestreams.Subscriber
    public void onNext(T r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L10
            return
        L10:
            if (r3 != 0) goto L16
            r2.nullOnNext()
            return
        L16:
            r2.value = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.onNext(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void nullOnNext() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r5.value = r0
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "onNext called with null. Null values are generally not allowed in 2.x operators and sources."
            r0.<init>(r1)
            r5.error = r0
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r1 = r5.subscribers
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r2 = io.reactivex.processors.AsyncProcessor.TERMINATED
            java.lang.Object r1 = r1.getAndSet(r2)
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = (io.reactivex.processors.AsyncProcessor.AsyncSubscription[]) r1
            int r2 = r1.length
            r3 = 0
        L1d:
            if (r3 >= r2) goto L27
            r4 = r1[r3]
            r4.onError(r0)
            int r3 = r3 + 1
            goto L1d
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.nullOnNext():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.reactivestreams.Subscriber
    public void onError(java.lang.Throwable r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto Le
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "onError called with null. Null values are generally not allowed in 2.x operators and sources."
            r5.<init>(r0)
        Le:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r4.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L1c
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
            return
        L1c:
            r0 = 0
            r4.value = r0
            r4.error = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r4.subscribers
            java.lang.Object r0 = r0.getAndSet(r1)
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r0 = (io.reactivex.processors.AsyncProcessor.AsyncSubscription[]) r0
            int r1 = r0.length
            r2 = 0
        L2b:
            if (r2 >= r1) goto L35
            r3 = r0[r2]
            r3.onError(r5)
            int r2 = r2 + 1
            goto L2b
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.onError(java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r5.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L10
            return
        L10:
            T r0 = r5.value
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r2 = r5.subscribers
            java.lang.Object r1 = r2.getAndSet(r1)
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = (io.reactivex.processors.AsyncProcessor.AsyncSubscription[]) r1
            r2 = 0
            if (r0 != 0) goto L28
            int r0 = r1.length
        L1e:
            if (r2 >= r0) goto L33
            r3 = r1[r2]
            r3.onComplete()
            int r2 = r2 + 1
            goto L1e
        L28:
            int r3 = r1.length
        L29:
            if (r2 >= r3) goto L33
            r4 = r1[r2]
            r4.complete(r0)
            int r2 = r2 + 1
            goto L29
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r1.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r0 = (io.reactivex.processors.AsyncProcessor.AsyncSubscription[]) r0
            int r0 = r0.length
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.hasSubscribers():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L15
            java.lang.Throwable r0 = r2.error
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.hasThrowable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L15
            java.lang.Throwable r0 = r2.error
            if (r0 != 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.hasComplete():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.processors.FlowableProcessor
    public java.lang.Throwable getThrowable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L12
            java.lang.Throwable r0 = r2.error
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.getThrowable():java.lang.Throwable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Flowable
    protected void subscribeActual(org.reactivestreams.Subscriber<? super T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.processors.AsyncProcessor$AsyncSubscription r0 = new io.reactivex.processors.AsyncProcessor$AsyncSubscription
            r0.<init>(r3, r2)
            r3.onSubscribe(r0)
            boolean r1 = r2.add(r0)
            if (r1 == 0) goto L1d
            boolean r3 = r0.isCancelled()
            if (r3 == 0) goto L30
            r2.remove(r0)
            goto L30
        L1d:
            java.lang.Throwable r1 = r2.error
            if (r1 == 0) goto L25
            r3.onError(r1)
            goto L30
        L25:
            T r3 = r2.value
            if (r3 == 0) goto L2d
            r0.complete(r3)
            goto L30
        L2d:
            r0.onComplete()
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.subscribeActual(org.reactivestreams.Subscriber):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean add(io.reactivex.processors.AsyncProcessor.AsyncSubscription<T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r4.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r0 = (io.reactivex.processors.AsyncProcessor.AsyncSubscription[]) r0
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            r2 = 0
            if (r0 != r1) goto L13
            return r2
        L13:
            int r1 = r0.length
            int r3 = r1 + 1
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r3 = new io.reactivex.processors.AsyncProcessor.AsyncSubscription[r3]
            java.lang.System.arraycopy(r0, r2, r3, r2, r1)
            r3[r1] = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r1 = r4.subscribers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r3)
            if (r0 == 0) goto L5
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.add(io.reactivex.processors.AsyncProcessor$AsyncSubscription):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void remove(io.reactivex.processors.AsyncProcessor.AsyncSubscription<T> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r6.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r0 = (io.reactivex.processors.AsyncProcessor.AsyncSubscription[]) r0
            int r1 = r0.length
            if (r1 != 0) goto L11
            return
        L11:
            r2 = 0
            r3 = r2
        L13:
            if (r3 >= r1) goto L1d
            r4 = r0[r3]
            if (r4 != r7) goto L1a
            goto L1e
        L1a:
            int r3 = r3 + 1
            goto L13
        L1d:
            r3 = -1
        L1e:
            if (r3 >= 0) goto L21
            return
        L21:
            r4 = 1
            if (r1 != r4) goto L27
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.EMPTY
            goto L36
        L27:
            int r5 = r1 + (-1)
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r5 = new io.reactivex.processors.AsyncProcessor.AsyncSubscription[r5]
            java.lang.System.arraycopy(r0, r2, r5, r2, r3)
            int r2 = r3 + 1
            int r1 = r1 - r3
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r2, r5, r3, r1)
            r1 = r5
        L36:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r2 = r6.subscribers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
            if (r0 == 0) goto L5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.remove(io.reactivex.processors.AsyncProcessor$AsyncSubscription):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L15
            T r0 = r2.value
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.hasValue():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T getValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.processors.AsyncProcessor$AsyncSubscription<T>[]> r0 = r2.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.processors.AsyncProcessor$AsyncSubscription[] r1 = io.reactivex.processors.AsyncProcessor.TERMINATED
            if (r0 != r1) goto L12
            T r0 = r2.value
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.getValue():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Object[] getValues() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.getValue()
            r1 = 0
            if (r0 == 0) goto L12
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r0
            goto L14
        L12:
            java.lang.Object[] r2 = new java.lang.Object[r1]
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.getValues():java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T[] getValues(T[] r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r5.getValue()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L13
            int r0 = r6.length
            if (r0 == 0) goto L12
            r6[r2] = r1
        L12:
            return r6
        L13:
            int r3 = r6.length
            r4 = 1
            if (r3 != 0) goto L1b
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r4)
        L1b:
            r6[r2] = r0
            int r0 = r6.length
            if (r0 == r4) goto L22
            r6[r4] = r1
        L22:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.getValues(java.lang.Object[]):java.lang.Object[]");
    }

    static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncProcessor<T> parent;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AsyncSubscription(org.reactivestreams.Subscriber<? super T> r2, io.reactivex.processors.AsyncProcessor<T> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.parent = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.AsyncSubscription.<init>(org.reactivestreams.Subscriber, io.reactivex.processors.AsyncProcessor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = super.tryCancel()
                if (r0 == 0) goto L10
                io.reactivex.processors.AsyncProcessor<T> r0 = r1.parent
                r0.remove(r1)
            L10:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.AsyncSubscription.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void onComplete() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.isCancelled()
                if (r0 != 0) goto L10
                org.reactivestreams.Subscriber<? super T> r0 = r1.actual
                r0.onComplete()
            L10:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.AsyncSubscription.onComplete():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void onError(java.lang.Throwable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.isCancelled()
                if (r0 == 0) goto Lf
                io.reactivex.plugins.RxJavaPlugins.onError(r2)
                goto L14
            Lf:
                org.reactivestreams.Subscriber<? super T> r0 = r1.actual
                r0.onError(r2)
            L14:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.AsyncProcessor.AsyncSubscription.onError(java.lang.Throwable):void");
        }
    }
}
