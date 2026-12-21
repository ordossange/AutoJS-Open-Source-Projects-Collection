package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements FlowableSubscriber<T>, Subscription, Disposable {
    private final Subscriber<? super T> actual;
    private volatile boolean cancelled;
    private final AtomicLong missedRequested;
    private QueueSubscription<T> qs;
    private final AtomicReference<Subscription> subscription;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void onStart() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.onStart():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.observers.BaseTestConsumer
    public /* bridge */ /* synthetic */ io.reactivex.observers.BaseTestConsumer assertNotSubscribed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber r0 = r1.assertNotSubscribed()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertNotSubscribed():io.reactivex.observers.BaseTestConsumer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.observers.BaseTestConsumer
    public /* bridge */ /* synthetic */ io.reactivex.observers.BaseTestConsumer assertSubscribed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber r0 = r1.assertSubscribed()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertSubscribed():io.reactivex.observers.BaseTestConsumer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> io.reactivex.subscribers.TestSubscriber<T> create() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber r0 = new io.reactivex.subscribers.TestSubscriber
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.create():io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> io.reactivex.subscribers.TestSubscriber<T> create(long r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber r0 = new io.reactivex.subscribers.TestSubscriber
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.create(long):io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> io.reactivex.subscribers.TestSubscriber<T> create(org.reactivestreams.Subscriber<? super T> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber r0 = new io.reactivex.subscribers.TestSubscriber
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.create(org.reactivestreams.Subscriber):io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TestSubscriber() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber$EmptySubscriber r0 = io.reactivex.subscribers.TestSubscriber.EmptySubscriber.INSTANCE
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TestSubscriber(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subscribers.TestSubscriber$EmptySubscriber r0 = io.reactivex.subscribers.TestSubscriber.EmptySubscriber.INSTANCE
            r1.<init>(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.<init>(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TestSubscriber(org.reactivestreams.Subscriber<? super T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.<init>(org.reactivestreams.Subscriber):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TestSubscriber(org.reactivestreams.Subscriber<? super T> r3, long r4) {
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
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L1f
            r2.actual = r3
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            r3.<init>()
            r2.subscription = r3
            java.util.concurrent.atomic.AtomicLong r3 = new java.util.concurrent.atomic.AtomicLong
            r3.<init>(r4)
            r2.missedRequested = r3
            return
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Negative initial request not allowed"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.<init>(org.reactivestreams.Subscriber, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(org.reactivestreams.Subscription r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r5.lastThread = r0
            if (r6 != 0) goto L1a
            java.util.List<java.lang.Throwable> r6 = r5.errors
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "onSubscribe received a null Subscription"
            r0.<init>(r1)
            r6.add(r0)
            return
        L1a:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r5.subscription
            r1 = 0
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r0, r1, r6)
            if (r0 != 0) goto L4a
            r6.cancel()
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r5.subscription
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.subscriptions.SubscriptionHelper r1 = io.reactivex.internal.subscriptions.SubscriptionHelper.CANCELLED
            if (r0 == r1) goto L49
            java.util.List<java.lang.Throwable> r0 = r5.errors
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onSubscribe received multiple subscriptions: "
            r2.<init>(r3)
            java.lang.StringBuilder r6 = r2.append(r6)
            java.lang.String r6 = r6.toString()
            r1.<init>(r6)
            r0.add(r1)
        L49:
            return
        L4a:
            int r0 = r5.initialFusionMode
            if (r0 == 0) goto L87
            boolean r0 = r6 instanceof io.reactivex.internal.fuseable.QueueSubscription
            if (r0 == 0) goto L87
            r0 = r6
            io.reactivex.internal.fuseable.QueueSubscription r0 = (io.reactivex.internal.fuseable.QueueSubscription) r0
            r5.qs = r0
            int r1 = r5.initialFusionMode
            int r0 = r0.requestFusion(r1)
            r5.establishedFusionMode = r0
            r1 = 1
            if (r0 != r1) goto L87
            r5.checkSubscriptionOnce = r1
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            r5.lastThread = r6
        L6a:
            io.reactivex.internal.fuseable.QueueSubscription<T> r6 = r5.qs     // Catch: java.lang.Throwable -> L80
            java.lang.Object r6 = r6.poll()     // Catch: java.lang.Throwable -> L80
            if (r6 == 0) goto L78
            java.util.List<T> r0 = r5.values     // Catch: java.lang.Throwable -> L80
            r0.add(r6)     // Catch: java.lang.Throwable -> L80
            goto L6a
        L78:
            long r0 = r5.completions     // Catch: java.lang.Throwable -> L80
            r2 = 1
            long r0 = r0 + r2
            r5.completions = r0     // Catch: java.lang.Throwable -> L80
            goto L86
        L80:
            r6 = move-exception
            java.util.List<java.lang.Throwable> r0 = r5.errors
            r0.add(r6)
        L86:
            return
        L87:
            org.reactivestreams.Subscriber<? super T> r0 = r5.actual
            r0.onSubscribe(r6)
            java.util.concurrent.atomic.AtomicLong r0 = r5.missedRequested
            r1 = 0
            long r3 = r0.getAndSet(r1)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L9b
            r6.request(r3)
        L9b:
            r5.onStart()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.onSubscribe(org.reactivestreams.Subscription):void");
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
    public void onNext(T r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.checkSubscriptionOnce
            if (r0 != 0) goto L20
            r0 = 1
            r3.checkSubscriptionOnce = r0
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r3.subscription
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L20
            java.util.List<java.lang.Throwable> r0 = r3.errors
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "onSubscribe not called in proper order"
            r1.<init>(r2)
            r0.add(r1)
        L20:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r3.lastThread = r0
            int r0 = r3.establishedFusionMode
            r1 = 2
            if (r0 != r1) goto L40
        L2b:
            io.reactivex.internal.fuseable.QueueSubscription<T> r4 = r3.qs     // Catch: java.lang.Throwable -> L39
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L39
            if (r4 == 0) goto L3f
            java.util.List<T> r0 = r3.values     // Catch: java.lang.Throwable -> L39
            r0.add(r4)     // Catch: java.lang.Throwable -> L39
            goto L2b
        L39:
            r4 = move-exception
            java.util.List<java.lang.Throwable> r0 = r3.errors
            r0.add(r4)
        L3f:
            return
        L40:
            java.util.List<T> r0 = r3.values
            r0.add(r4)
            if (r4 != 0) goto L53
            java.util.List<java.lang.Throwable> r0 = r3.errors
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "onNext received a null value"
            r1.<init>(r2)
            r0.add(r1)
        L53:
            org.reactivestreams.Subscriber<? super T> r0 = r3.actual
            r0.onNext(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.onNext(java.lang.Object):void");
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
    public void onError(java.lang.Throwable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.checkSubscriptionOnce
            if (r0 != 0) goto L20
            r0 = 1
            r3.checkSubscriptionOnce = r0
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r3.subscription
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L20
            java.util.List<java.lang.Throwable> r0 = r3.errors
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "onSubscribe not called in proper order"
            r1.<init>(r2)
            r0.add(r1)
        L20:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L44
            r3.lastThread = r0     // Catch: java.lang.Throwable -> L44
            java.util.List<java.lang.Throwable> r0 = r3.errors     // Catch: java.lang.Throwable -> L44
            r0.add(r4)     // Catch: java.lang.Throwable -> L44
            if (r4 != 0) goto L39
            java.util.List<java.lang.Throwable> r0 = r3.errors     // Catch: java.lang.Throwable -> L44
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "onError received a null Throwable"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L44
            r0.add(r1)     // Catch: java.lang.Throwable -> L44
        L39:
            org.reactivestreams.Subscriber<? super T> r0 = r3.actual     // Catch: java.lang.Throwable -> L44
            r0.onError(r4)     // Catch: java.lang.Throwable -> L44
            java.util.concurrent.CountDownLatch r4 = r3.done
            r4.countDown()
            return
        L44:
            r4 = move-exception
            java.util.concurrent.CountDownLatch r0 = r3.done
            r0.countDown()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.onError(java.lang.Throwable):void");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.checkSubscriptionOnce
            if (r0 != 0) goto L20
            r0 = 1
            r4.checkSubscriptionOnce = r0
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r4.subscription
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L20
            java.util.List<java.lang.Throwable> r0 = r4.errors
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "onSubscribe not called in proper order"
            r1.<init>(r2)
            r0.add(r1)
        L20:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L38
            r4.lastThread = r0     // Catch: java.lang.Throwable -> L38
            long r0 = r4.completions     // Catch: java.lang.Throwable -> L38
            r2 = 1
            long r0 = r0 + r2
            r4.completions = r0     // Catch: java.lang.Throwable -> L38
            org.reactivestreams.Subscriber<? super T> r0 = r4.actual     // Catch: java.lang.Throwable -> L38
            r0.onComplete()     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.CountDownLatch r0 = r4.done
            r0.countDown()
            return
        L38:
            r0 = move-exception
            java.util.concurrent.CountDownLatch r1 = r4.done
            r1.countDown()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.reactivestreams.Subscription
    public final void request(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r2.subscription
            java.util.concurrent.atomic.AtomicLong r1 = r2.missedRequested
            io.reactivex.internal.subscriptions.SubscriptionHelper.deferredRequest(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.request(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelled
            if (r0 != 0) goto L11
            r0 = 1
            r1.cancelled = r0
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r1.subscription
            io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r0)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean isCancelled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelled
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.isCancelled():boolean");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cancel()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.dispose():void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelled
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.isDisposed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean hasSubscription() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r1.subscription
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.hasSubscription():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.observers.BaseTestConsumer
    public final io.reactivex.subscribers.TestSubscriber<T> assertSubscribed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r1.subscription
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Le
            return r1
        Le:
            java.lang.String r0 = "Not subscribed!"
            java.lang.AssertionError r0 = r1.fail(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertSubscribed():io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.observers.BaseTestConsumer
    public final io.reactivex.subscribers.TestSubscriber<T> assertNotSubscribed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r1.subscription
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L1d
            java.util.List<java.lang.Throwable> r0 = r1.errors
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L16
            return r1
        L16:
            java.lang.String r0 = "Not subscribed but errors found"
            java.lang.AssertionError r0 = r1.fail(r0)
            throw r0
        L1d:
            java.lang.String r0 = "Subscribed!"
            java.lang.AssertionError r0 = r1.fail(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertNotSubscribed():io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final io.reactivex.subscribers.TestSubscriber<T> setInitialFusionMode(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.initialFusionMode = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.setInitialFusionMode(int):io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final io.reactivex.subscribers.TestSubscriber<T> assertFusionMode(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.establishedFusionMode
            if (r0 == r5) goto L3b
            io.reactivex.internal.fuseable.QueueSubscription<T> r1 = r4.qs
            if (r1 == 0) goto L34
            java.lang.AssertionError r1 = new java.lang.AssertionError
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Fusion mode different. Expected: "
            r2.<init>(r3)
            java.lang.String r5 = fusionModeToString(r5)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = ", actual: "
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r0 = fusionModeToString(r0)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
        L34:
            java.lang.String r5 = "Upstream is not fuseable"
            java.lang.AssertionError r5 = r4.fail(r5)
            throw r5
        L3b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertFusionMode(int):io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String fusionModeToString(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L29
            r0 = 1
            if (r2 == r0) goto L26
            r0 = 2
            if (r2 == r0) goto L23
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown("
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r0 = ")"
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        L23:
            java.lang.String r2 = "ASYNC"
            return r2
        L26:
            java.lang.String r2 = "SYNC"
            return r2
        L29:
            java.lang.String r2 = "NONE"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.fusionModeToString(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final io.reactivex.subscribers.TestSubscriber<T> assertFuseable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.fuseable.QueueSubscription<T> r0 = r2.qs
            if (r0 == 0) goto La
            return r2
        La:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "Upstream is not fuseable."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertFuseable():io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final io.reactivex.subscribers.TestSubscriber<T> assertNotFuseable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.fuseable.QueueSubscription<T> r0 = r2.qs
            if (r0 != 0) goto La
            return r2
        La:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "Upstream is fuseable."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertNotFuseable():io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final io.reactivex.subscribers.TestSubscriber<T> assertOf(io.reactivex.functions.Consumer<? super io.reactivex.subscribers.TestSubscriber<T>> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.accept(r1)     // Catch: java.lang.Throwable -> L9
            return r1
        L9:
            r2 = move-exception
            java.lang.RuntimeException r2 = io.reactivex.internal.util.ExceptionHelper.wrapOrThrow(r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.assertOf(io.reactivex.functions.Consumer):io.reactivex.subscribers.TestSubscriber");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final io.reactivex.subscribers.TestSubscriber<T> requestMore(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.request(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.requestMore(long):io.reactivex.subscribers.TestSubscriber");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class EmptySubscriber implements FlowableSubscriber<Object> {
        private static final /* synthetic */ EmptySubscriber[] $VALUES;
        public static final EmptySubscriber INSTANCE;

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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.onComplete():void");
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
        public void onError(java.lang.Throwable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.onError(java.lang.Throwable):void");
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
        public void onNext(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.onNext(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(org.reactivestreams.Subscription r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.onSubscribe(org.reactivestreams.Subscription):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private EmptySubscriber(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static io.reactivex.subscribers.TestSubscriber.EmptySubscriber valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<io.reactivex.subscribers.TestSubscriber$EmptySubscriber> r0 = io.reactivex.subscribers.TestSubscriber.EmptySubscriber.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                io.reactivex.subscribers.TestSubscriber$EmptySubscriber r1 = (io.reactivex.subscribers.TestSubscriber.EmptySubscriber) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.valueOf(java.lang.String):io.reactivex.subscribers.TestSubscriber$EmptySubscriber");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static io.reactivex.subscribers.TestSubscriber.EmptySubscriber[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subscribers.TestSubscriber$EmptySubscriber[] r0 = io.reactivex.subscribers.TestSubscriber.EmptySubscriber.$VALUES
                java.lang.Object r0 = r0.clone()
                io.reactivex.subscribers.TestSubscriber$EmptySubscriber[] r0 = (io.reactivex.subscribers.TestSubscriber.EmptySubscriber[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.values():io.reactivex.subscribers.TestSubscriber$EmptySubscriber[]");
        }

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
                io.reactivex.subscribers.TestSubscriber$EmptySubscriber r0 = new io.reactivex.subscribers.TestSubscriber$EmptySubscriber
                java.lang.String r1 = "INSTANCE"
                r2 = 0
                r0.<init>(r1, r2)
                io.reactivex.subscribers.TestSubscriber.EmptySubscriber.INSTANCE = r0
                io.reactivex.subscribers.TestSubscriber$EmptySubscriber[] r0 = new io.reactivex.subscribers.TestSubscriber.EmptySubscriber[]{r0}
                io.reactivex.subscribers.TestSubscriber.EmptySubscriber.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.TestSubscriber.EmptySubscriber.<clinit>():void");
        }
    }
}
