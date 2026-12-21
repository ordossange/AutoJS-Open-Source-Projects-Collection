package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class ParallelFromPublisher<T> extends ParallelFlowable<T> {
    final int parallelism;
    final int prefetch;
    final Publisher<? extends T> source;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ParallelFromPublisher(org.reactivestreams.Publisher<? extends T> r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.source = r2
            r1.parallelism = r3
            r1.prefetch = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.<init>(org.reactivestreams.Publisher, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.parallelism
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.parallelism():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(org.reactivestreams.Subscriber<? super T>[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.validate(r4)
            if (r0 != 0) goto Lc
            return
        Lc:
            org.reactivestreams.Publisher<? extends T> r0 = r3.source
            io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher r1 = new io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher
            int r2 = r3.prefetch
            r1.<init>(r4, r2)
            r0.subscribe(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.subscribe(org.reactivestreams.Subscriber[]):void");
    }

    static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -4470634016609963609L;
        volatile boolean cancelled;
        volatile boolean done;
        final long[] emissions;
        Throwable error;
        int index;
        final int limit;
        final int prefetch;
        int produced;
        SimpleQueue<T> queue;
        final AtomicLongArray requests;
        Subscription s;
        int sourceMode;
        final AtomicInteger subscriberCount;
        final Subscriber<? super T>[] subscribers;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ParallelDispatcher(org.reactivestreams.Subscriber<? super T>[] r4, int r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r0.<init>()
                r3.subscriberCount = r0
                r3.subscribers = r4
                r3.prefetch = r5
                int r0 = r5 >> 2
                int r5 = r5 - r0
                r3.limit = r5
                int r4 = r4.length
                java.util.concurrent.atomic.AtomicLongArray r5 = new java.util.concurrent.atomic.AtomicLongArray
                int r0 = r4 + r4
                int r1 = r0 + 1
                r5.<init>(r1)
                r3.requests = r5
                long r1 = (long) r4
                r5.lazySet(r0, r1)
                long[] r4 = new long[r4]
                r3.emissions = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.<init>(org.reactivestreams.Subscriber[], int):void");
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
        public void onSubscribe(org.reactivestreams.Subscription r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.reactivestreams.Subscription r0 = r3.s
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r0, r4)
                if (r0 == 0) goto L4e
                r3.s = r4
                boolean r0 = r4 instanceof io.reactivex.internal.fuseable.QueueSubscription
                if (r0 == 0) goto L3c
                r0 = r4
                io.reactivex.internal.fuseable.QueueSubscription r0 = (io.reactivex.internal.fuseable.QueueSubscription) r0
                r1 = 3
                int r1 = r0.requestFusion(r1)
                r2 = 1
                if (r1 != r2) goto L2b
                r3.sourceMode = r1
                r3.queue = r0
                r3.done = r2
                r3.setupSubscribers()
                r3.drain()
                return
            L2b:
                r2 = 2
                if (r1 != r2) goto L3c
                r3.sourceMode = r1
                r3.queue = r0
                r3.setupSubscribers()
                int r0 = r3.prefetch
                long r0 = (long) r0
                r4.request(r0)
                return
            L3c:
                io.reactivex.internal.queue.SpscArrayQueue r0 = new io.reactivex.internal.queue.SpscArrayQueue
                int r1 = r3.prefetch
                r0.<init>(r1)
                r3.queue = r0
                r3.setupSubscribers()
                int r0 = r3.prefetch
                long r0 = (long) r0
                r4.request(r0)
            L4e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.onSubscribe(org.reactivestreams.Subscription):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setupSubscribers() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.reactivestreams.Subscriber<? super T>[] r0 = r6.subscribers
                int r1 = r0.length
                r2 = 0
            L9:
                if (r2 >= r1) goto L23
                boolean r3 = r6.cancelled
                if (r3 == 0) goto L10
                return
            L10:
                java.util.concurrent.atomic.AtomicInteger r3 = r6.subscriberCount
                int r4 = r2 + 1
                r3.lazySet(r4)
                r3 = r0[r2]
                io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher$RailSubscription r5 = new io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher$RailSubscription
                r5.<init>(r6, r2, r1)
                r3.onSubscribe(r5)
                r2 = r4
                goto L9
            L23:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.setupSubscribers():void");
        }

        final class RailSubscription implements Subscription {
            final int j;
            final int m;
            final /* synthetic */ ParallelDispatcher this$0;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            RailSubscription(io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher r2, int r3, int r4) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.this$0 = r2
                    r1.<init>()
                    r1.j = r3
                    r1.m = r4
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.RailSubscription.<init>(io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher, int, int):void");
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
            public void request(long r8) {
                /*
                    r7 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r8)
                    if (r0 == 0) goto L3d
                    io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher r0 = r7.this$0
                    java.util.concurrent.atomic.AtomicLongArray r0 = r0.requests
                Lf:
                    int r1 = r7.j
                    long r3 = r0.get(r1)
                    r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                    int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r1 != 0) goto L1f
                    return
                L1f:
                    long r5 = io.reactivex.internal.util.BackpressureHelper.addCap(r3, r8)
                    int r2 = r7.j
                    r1 = r0
                    boolean r1 = r1.compareAndSet(r2, r3, r5)
                    if (r1 == 0) goto Lf
                    io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher r8 = r7.this$0
                    java.util.concurrent.atomic.AtomicInteger r8 = r8.subscriberCount
                    int r8 = r8.get()
                    int r9 = r7.m
                    if (r8 != r9) goto L3d
                    io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher r8 = r7.this$0
                    r8.drain()
                L3d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.RailSubscription.request(long):void");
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
            public void cancel() {
                /*
                    r7 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher r0 = r7.this$0
                    java.util.concurrent.atomic.AtomicLongArray r1 = r0.requests
                    int r0 = r7.m
                    int r2 = r7.j
                    int r2 = r2 + r0
                    r3 = 0
                    r5 = 1
                    boolean r0 = r1.compareAndSet(r2, r3, r5)
                    if (r0 == 0) goto L20
                    io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher r0 = r7.this$0
                    int r1 = r7.m
                    int r1 = r1 + r1
                    r0.cancel(r1)
                L20:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.RailSubscription.cancel():void");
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
        @Override // org.reactivestreams.Subscriber
        public void onNext(T r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.sourceMode
                if (r0 != 0) goto L21
                io.reactivex.internal.fuseable.SimpleQueue<T> r0 = r1.queue
                boolean r2 = r0.offer(r2)
                if (r2 != 0) goto L21
                org.reactivestreams.Subscription r2 = r1.s
                r2.cancel()
                io.reactivex.exceptions.MissingBackpressureException r2 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r0 = "Queue is full?"
                r2.<init>(r0)
                r1.onError(r2)
                return
            L21:
                r1.drain()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.onNext(java.lang.Object):void");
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
                r1.error = r2
                r2 = 1
                r1.done = r2
                r1.drain()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.onError(java.lang.Throwable):void");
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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.done = r0
                r1.drain()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.onComplete():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void cancel(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicLongArray r0 = r4.requests
                long r0 = r0.decrementAndGet(r5)
                r2 = 0
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 != 0) goto L24
                r5 = 1
                r4.cancelled = r5
                org.reactivestreams.Subscription r5 = r4.s
                r5.cancel()
                int r5 = r4.getAndIncrement()
                if (r5 != 0) goto L24
                io.reactivex.internal.fuseable.SimpleQueue<T> r5 = r4.queue
                r5.clear()
            L24:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.cancel(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void drainAsync() {
            /*
                r18 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1 = r18
                io.reactivex.internal.fuseable.SimpleQueue<T> r0 = r1.queue
                org.reactivestreams.Subscriber<? super T>[] r2 = r1.subscribers
                java.util.concurrent.atomic.AtomicLongArray r3 = r1.requests
                long[] r4 = r1.emissions
                int r5 = r4.length
                int r6 = r1.index
                int r7 = r1.produced
                r8 = 1
                r9 = r8
            L16:
                r10 = 0
                r11 = r10
            L18:
                boolean r12 = r1.cancelled
                if (r12 == 0) goto L20
                r0.clear()
                return
            L20:
                boolean r12 = r1.done
                if (r12 == 0) goto L37
                java.lang.Throwable r13 = r1.error
                if (r13 == 0) goto L37
                r0.clear()
                int r0 = r2.length
            L2c:
                if (r10 >= r0) goto L36
                r3 = r2[r10]
                r3.onError(r13)
                int r10 = r10 + 1
                goto L2c
            L36:
                return
            L37:
                boolean r13 = r0.isEmpty()
                if (r12 == 0) goto L4b
                if (r13 == 0) goto L4b
                int r0 = r2.length
            L40:
                if (r10 >= r0) goto L4a
                r3 = r2[r10]
                r3.onComplete()
                int r10 = r10 + 1
                goto L40
            L4a:
                return
            L4b:
                if (r13 == 0) goto L4e
                goto La2
            L4e:
                long r12 = r3.get(r6)
                r14 = r4[r6]
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto L9a
                int r12 = r5 + r6
                long r12 = r3.get(r12)
                r16 = 0
                int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
                if (r12 != 0) goto L9a
                java.lang.Object r11 = r0.poll()     // Catch: java.lang.Throwable -> L84
                if (r11 != 0) goto L6b
                goto La2
            L6b:
                r12 = r2[r6]
                r12.onNext(r11)
                r11 = 1
                long r14 = r14 + r11
                r4[r6] = r14
                int r7 = r7 + 1
                int r11 = r1.limit
                if (r7 != r11) goto L82
                org.reactivestreams.Subscription r11 = r1.s
                long r12 = (long) r7
                r11.request(r12)
                r7 = r10
            L82:
                r11 = r10
                goto L9b
            L84:
                r0 = move-exception
                r3 = r0
                io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
                org.reactivestreams.Subscription r0 = r1.s
                r0.cancel()
                int r0 = r2.length
            L8f:
                if (r10 >= r0) goto L99
                r4 = r2[r10]
                r4.onError(r3)
                int r10 = r10 + 1
                goto L8f
            L99:
                return
            L9a:
                int r11 = r11 + r8
            L9b:
                int r6 = r6 + 1
                if (r6 != r5) goto La0
                r6 = r10
            La0:
                if (r11 != r5) goto L18
            La2:
                int r10 = r18.get()
                if (r10 != r9) goto Lb4
                r1.index = r6
                r1.produced = r7
                int r9 = -r9
                int r9 = r1.addAndGet(r9)
                if (r9 != 0) goto L16
                return
            Lb4:
                r9 = r10
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.drainAsync():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void drainSync() {
            /*
                r17 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1 = r17
                io.reactivex.internal.fuseable.SimpleQueue<T> r0 = r1.queue
                org.reactivestreams.Subscriber<? super T>[] r2 = r1.subscribers
                java.util.concurrent.atomic.AtomicLongArray r3 = r1.requests
                long[] r4 = r1.emissions
                int r5 = r4.length
                int r6 = r1.index
                r7 = 1
                r8 = r7
            L14:
                r9 = 0
                r10 = r9
            L16:
                boolean r11 = r1.cancelled
                if (r11 == 0) goto L1e
                r0.clear()
                return
            L1e:
                boolean r11 = r0.isEmpty()
                if (r11 == 0) goto L30
                int r0 = r2.length
            L25:
                if (r9 >= r0) goto L2f
                r3 = r2[r9]
                r3.onComplete()
                int r9 = r9 + 1
                goto L25
            L2f:
                return
            L30:
                long r11 = r3.get(r6)
                r13 = r4[r6]
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r11 == 0) goto L7a
                int r11 = r5 + r6
                long r11 = r3.get(r11)
                r15 = 0
                int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
                if (r11 != 0) goto L7a
                java.lang.Object r10 = r0.poll()     // Catch: java.lang.Throwable -> L64
                if (r10 != 0) goto L58
                int r0 = r2.length
            L4d:
                if (r9 >= r0) goto L57
                r3 = r2[r9]
                r3.onComplete()
                int r9 = r9 + 1
                goto L4d
            L57:
                return
            L58:
                r11 = r2[r6]
                r11.onNext(r10)
                r10 = 1
                long r13 = r13 + r10
                r4[r6] = r13
                r10 = r9
                goto L7b
            L64:
                r0 = move-exception
                r3 = r0
                io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
                org.reactivestreams.Subscription r0 = r1.s
                r0.cancel()
                int r0 = r2.length
            L6f:
                if (r9 >= r0) goto L79
                r4 = r2[r9]
                r4.onError(r3)
                int r9 = r9 + 1
                goto L6f
            L79:
                return
            L7a:
                int r10 = r10 + r7
            L7b:
                int r6 = r6 + 1
                if (r6 != r5) goto L80
                r6 = r9
            L80:
                if (r10 != r5) goto L16
                int r9 = r17.get()
                if (r9 != r8) goto L92
                r1.index = r6
                int r8 = -r8
                int r8 = r1.addAndGet(r8)
                if (r8 != 0) goto L14
                return
            L92:
                r8 = r9
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.drainSync():void");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.getAndIncrement()
                if (r0 == 0) goto Lc
                return
            Lc:
                int r0 = r2.sourceMode
                r1 = 1
                if (r0 != r1) goto L15
                r2.drainSync()
                goto L18
            L15:
                r2.drainAsync()
            L18:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.drain():void");
        }
    }
}
