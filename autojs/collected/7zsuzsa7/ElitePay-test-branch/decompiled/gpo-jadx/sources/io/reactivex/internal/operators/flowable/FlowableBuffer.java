package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.BooleanSupplier;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, C> {
    final Callable<C> bufferSupplier;
    final int size;
    final int skip;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FlowableBuffer(io.reactivex.Flowable<T> r2, int r3, int r4, java.util.concurrent.Callable<C> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.size = r3
            r1.skip = r4
            r1.bufferSupplier = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.<init>(io.reactivex.Flowable, int, int, java.util.concurrent.Callable):void");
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
    public void subscribeActual(org.reactivestreams.Subscriber<? super C> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.size
            int r1 = r5.skip
            if (r0 != r1) goto L1a
            io.reactivex.Flowable<T> r0 = r5.source
            io.reactivex.internal.operators.flowable.FlowableBuffer$PublisherBufferExactSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableBuffer$PublisherBufferExactSubscriber
            int r2 = r5.size
            java.util.concurrent.Callable<C extends java.util.Collection<? super T>> r3 = r5.bufferSupplier
            r1.<init>(r6, r2, r3)
            r0.subscribe(r1)
            goto L3d
        L1a:
            if (r1 <= r0) goto L2d
            io.reactivex.Flowable<T> r0 = r5.source
            io.reactivex.internal.operators.flowable.FlowableBuffer$PublisherBufferSkipSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableBuffer$PublisherBufferSkipSubscriber
            int r2 = r5.size
            int r3 = r5.skip
            java.util.concurrent.Callable<C extends java.util.Collection<? super T>> r4 = r5.bufferSupplier
            r1.<init>(r6, r2, r3, r4)
            r0.subscribe(r1)
            goto L3d
        L2d:
            io.reactivex.Flowable<T> r0 = r5.source
            io.reactivex.internal.operators.flowable.FlowableBuffer$PublisherBufferOverlappingSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableBuffer$PublisherBufferOverlappingSubscriber
            int r2 = r5.size
            int r3 = r5.skip
            java.util.concurrent.Callable<C extends java.util.Collection<? super T>> r4 = r5.bufferSupplier
            r1.<init>(r6, r2, r3, r4)
            r0.subscribe(r1)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.subscribeActual(org.reactivestreams.Subscriber):void");
    }

    static final class PublisherBufferExactSubscriber<T, C extends Collection<? super T>> implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super C> actual;
        C buffer;
        final Callable<C> bufferSupplier;
        boolean done;
        int index;
        Subscription s;
        final int size;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PublisherBufferExactSubscriber(org.reactivestreams.Subscriber<? super C> r2, int r3, java.util.concurrent.Callable<C> r4) {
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
                r1.size = r3
                r1.bufferSupplier = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.<init>(org.reactivestreams.Subscriber, int, java.util.concurrent.Callable):void");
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
        public void request(long r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r4)
                if (r0 == 0) goto L17
                org.reactivestreams.Subscription r0 = r3.s
                int r1 = r3.size
                long r1 = (long) r1
                long r4 = io.reactivex.internal.util.BackpressureHelper.multiplyCap(r4, r1)
                r0.request(r4)
            L17:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.request(long):void");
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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.reactivestreams.Subscription r0 = r1.s
                r0.cancel()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.cancel():void");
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
                org.reactivestreams.Subscription r0 = r1.s
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r0, r2)
                if (r0 == 0) goto L14
                r1.s = r2
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r2 = r1.actual
                r2.onSubscribe(r1)
            L14:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.onSubscribe(org.reactivestreams.Subscription):void");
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
                boolean r0 = r2.done
                if (r0 == 0) goto La
                return
            La:
                C extends java.util.Collection<? super T> r0 = r2.buffer
                if (r0 != 0) goto L2a
                java.util.concurrent.Callable<C extends java.util.Collection<? super T>> r0 = r2.bufferSupplier     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r0 = r0.call()     // Catch: java.lang.Throwable -> L1f
                java.lang.String r1 = "The bufferSupplier returned a null buffer"
                java.lang.Object r0 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r0, r1)     // Catch: java.lang.Throwable -> L1f
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L1f
                r2.buffer = r0
                goto L2a
            L1f:
                r3 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
                r2.cancel()
                r2.onError(r3)
                return
            L2a:
                r0.add(r3)
                int r3 = r2.index
                int r3 = r3 + 1
                int r1 = r2.size
                if (r3 != r1) goto L41
                r3 = 0
                r2.index = r3
                r3 = 0
                r2.buffer = r3
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r3 = r2.actual
                r3.onNext(r0)
                goto L43
            L41:
                r2.index = r3
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.onNext(java.lang.Object):void");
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
                boolean r0 = r1.done
                if (r0 == 0) goto Ld
                io.reactivex.plugins.RxJavaPlugins.onError(r2)
                return
            Ld:
                r0 = 1
                r1.done = r0
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r0 = r1.actual
                r0.onError(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.onError(java.lang.Throwable):void");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.done
                if (r0 == 0) goto La
                return
            La:
                r0 = 1
                r2.done = r0
                C extends java.util.Collection<? super T> r0 = r2.buffer
                if (r0 == 0) goto L1c
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L1c
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r1 = r2.actual
                r1.onNext(r0)
            L1c:
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r0 = r2.actual
                r0.onComplete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferExactSubscriber.onComplete():void");
        }
    }

    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        private static final long serialVersionUID = -5616169793639412593L;
        final Subscriber<? super C> actual;
        C buffer;
        final Callable<C> bufferSupplier;
        boolean done;
        int index;
        Subscription s;
        final int size;
        final int skip;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PublisherBufferSkipSubscriber(org.reactivestreams.Subscriber<? super C> r2, int r3, int r4, java.util.concurrent.Callable<C> r5) {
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
                r1.size = r3
                r1.skip = r4
                r1.bufferSupplier = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.<init>(org.reactivestreams.Subscriber, int, int, java.util.concurrent.Callable):void");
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
        public void request(long r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r7)
                if (r0 == 0) goto L43
                int r0 = r6.get()
                if (r0 != 0) goto L37
                r0 = 0
                r1 = 1
                boolean r0 = r6.compareAndSet(r0, r1)
                if (r0 == 0) goto L37
                int r0 = r6.size
                long r0 = (long) r0
                long r0 = io.reactivex.internal.util.BackpressureHelper.multiplyCap(r7, r0)
                int r2 = r6.skip
                int r3 = r6.size
                int r2 = r2 - r3
                long r2 = (long) r2
                r4 = 1
                long r7 = r7 - r4
                long r7 = io.reactivex.internal.util.BackpressureHelper.multiplyCap(r2, r7)
                org.reactivestreams.Subscription r2 = r6.s
                long r7 = io.reactivex.internal.util.BackpressureHelper.addCap(r0, r7)
                r2.request(r7)
                goto L43
            L37:
                org.reactivestreams.Subscription r0 = r6.s
                int r1 = r6.skip
                long r1 = (long) r1
                long r7 = io.reactivex.internal.util.BackpressureHelper.multiplyCap(r1, r7)
                r0.request(r7)
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.request(long):void");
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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.reactivestreams.Subscription r0 = r1.s
                r0.cancel()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.cancel():void");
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
                org.reactivestreams.Subscription r0 = r1.s
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r0, r2)
                if (r0 == 0) goto L14
                r1.s = r2
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r2 = r1.actual
                r2.onSubscribe(r1)
            L14:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.onSubscribe(org.reactivestreams.Subscription):void");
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
                boolean r0 = r3.done
                if (r0 == 0) goto La
                return
            La:
                C extends java.util.Collection<? super T> r0 = r3.buffer
                int r1 = r3.index
                int r2 = r1 + 1
                if (r1 != 0) goto L2e
                java.util.concurrent.Callable<C extends java.util.Collection<? super T>> r0 = r3.bufferSupplier     // Catch: java.lang.Throwable -> L23
                java.lang.Object r0 = r0.call()     // Catch: java.lang.Throwable -> L23
                java.lang.String r1 = "The bufferSupplier returned a null buffer"
                java.lang.Object r0 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r0, r1)     // Catch: java.lang.Throwable -> L23
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L23
                r3.buffer = r0
                goto L2e
            L23:
                r4 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r4)
                r3.cancel()
                r3.onError(r4)
                return
            L2e:
                if (r0 == 0) goto L43
                r0.add(r4)
                int r4 = r0.size()
                int r1 = r3.size
                if (r4 != r1) goto L43
                r4 = 0
                r3.buffer = r4
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r4 = r3.actual
                r4.onNext(r0)
            L43:
                int r4 = r3.skip
                if (r2 != r4) goto L48
                r2 = 0
            L48:
                r3.index = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.onNext(java.lang.Object):void");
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
                boolean r0 = r1.done
                if (r0 == 0) goto Ld
                io.reactivex.plugins.RxJavaPlugins.onError(r2)
                return
            Ld:
                r0 = 1
                r1.done = r0
                r0 = 0
                r1.buffer = r0
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r0 = r1.actual
                r0.onError(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.onError(java.lang.Throwable):void");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.done
                if (r0 == 0) goto La
                return
            La:
                r0 = 1
                r2.done = r0
                C extends java.util.Collection<? super T> r0 = r2.buffer
                r1 = 0
                r2.buffer = r1
                if (r0 == 0) goto L19
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r1 = r2.actual
                r1.onNext(r0)
            L19:
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r0 = r2.actual
                r0.onComplete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferSkipSubscriber.onComplete():void");
        }
    }

    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements FlowableSubscriber<T>, Subscription, BooleanSupplier {
        private static final long serialVersionUID = -7370244972039324525L;
        final Subscriber<? super C> actual;
        final Callable<C> bufferSupplier;
        final ArrayDeque<C> buffers;
        volatile boolean cancelled;
        boolean done;
        int index;
        final AtomicBoolean once;
        long produced;
        Subscription s;
        final int size;
        final int skip;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PublisherBufferOverlappingSubscriber(org.reactivestreams.Subscriber<? super C> r2, int r3, int r4, java.util.concurrent.Callable<C> r5) {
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
                r1.size = r3
                r1.skip = r4
                r1.bufferSupplier = r5
                java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
                r2.<init>()
                r1.once = r2
                java.util.ArrayDeque r2 = new java.util.ArrayDeque
                r2.<init>()
                r1.buffers = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.<init>(org.reactivestreams.Subscriber, int, int, java.util.concurrent.Callable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.functions.BooleanSupplier
        public boolean getAsBoolean() {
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.getAsBoolean():boolean");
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
                if (r0 == 0) goto L4e
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r3 = r7.actual
                java.util.ArrayDeque<C extends java.util.Collection<? super T>> r4 = r7.buffers
                r1 = r8
                r5 = r7
                r6 = r7
                boolean r0 = io.reactivex.internal.util.QueueDrainHelper.postCompleteRequest(r1, r3, r4, r5, r6)
                if (r0 == 0) goto L19
                return
            L19:
                java.util.concurrent.atomic.AtomicBoolean r0 = r7.once
                boolean r0 = r0.get()
                if (r0 != 0) goto L42
                java.util.concurrent.atomic.AtomicBoolean r0 = r7.once
                r1 = 0
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                if (r0 == 0) goto L42
                int r0 = r7.skip
                long r0 = (long) r0
                r2 = 1
                long r8 = r8 - r2
                long r8 = io.reactivex.internal.util.BackpressureHelper.multiplyCap(r0, r8)
                int r0 = r7.size
                long r0 = (long) r0
                long r8 = io.reactivex.internal.util.BackpressureHelper.addCap(r0, r8)
                org.reactivestreams.Subscription r0 = r7.s
                r0.request(r8)
                goto L4e
            L42:
                int r0 = r7.skip
                long r0 = (long) r0
                long r8 = io.reactivex.internal.util.BackpressureHelper.multiplyCap(r0, r8)
                org.reactivestreams.Subscription r0 = r7.s
                r0.request(r8)
            L4e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.request(long):void");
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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.cancelled = r0
                org.reactivestreams.Subscription r0 = r1.s
                r0.cancel()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.cancel():void");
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
                org.reactivestreams.Subscription r0 = r1.s
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r0, r2)
                if (r0 == 0) goto L14
                r1.s = r2
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r2 = r1.actual
                r2.onSubscribe(r1)
            L14:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.onSubscribe(org.reactivestreams.Subscription):void");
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
        public void onNext(T r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r7.done
                if (r0 == 0) goto La
                return
            La:
                java.util.ArrayDeque<C extends java.util.Collection<? super T>> r0 = r7.buffers
                int r1 = r7.index
                int r2 = r1 + 1
                if (r1 != 0) goto L2f
                java.util.concurrent.Callable<C extends java.util.Collection<? super T>> r1 = r7.bufferSupplier     // Catch: java.lang.Throwable -> L24
                java.lang.Object r1 = r1.call()     // Catch: java.lang.Throwable -> L24
                java.lang.String r3 = "The bufferSupplier returned a null buffer"
                java.lang.Object r1 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r1, r3)     // Catch: java.lang.Throwable -> L24
                java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L24
                r0.offer(r1)
                goto L2f
            L24:
                r8 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r8)
                r7.cancel()
                r7.onError(r8)
                return
            L2f:
                java.lang.Object r1 = r0.peek()
                java.util.Collection r1 = (java.util.Collection) r1
                if (r1 == 0) goto L53
                int r3 = r1.size()
                int r3 = r3 + 1
                int r4 = r7.size
                if (r3 != r4) goto L53
                r0.poll()
                r1.add(r8)
                long r3 = r7.produced
                r5 = 1
                long r3 = r3 + r5
                r7.produced = r3
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r3 = r7.actual
                r3.onNext(r1)
            L53:
                java.util.Iterator r0 = r0.iterator()
            L57:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L67
                java.lang.Object r1 = r0.next()
                java.util.Collection r1 = (java.util.Collection) r1
                r1.add(r8)
                goto L57
            L67:
                int r8 = r7.skip
                if (r2 != r8) goto L6c
                r2 = 0
            L6c:
                r7.index = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.onNext(java.lang.Object):void");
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
                boolean r0 = r1.done
                if (r0 == 0) goto Ld
                io.reactivex.plugins.RxJavaPlugins.onError(r2)
                return
            Ld:
                r0 = 1
                r1.done = r0
                java.util.ArrayDeque<C extends java.util.Collection<? super T>> r0 = r1.buffers
                r0.clear()
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r0 = r1.actual
                r0.onError(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.onError(java.lang.Throwable):void");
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
                boolean r0 = r4.done
                if (r0 == 0) goto La
                return
            La:
                r0 = 1
                r4.done = r0
                long r0 = r4.produced
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L18
                io.reactivex.internal.util.BackpressureHelper.produced(r4, r0)
            L18:
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r0 = r4.actual
                java.util.ArrayDeque<C extends java.util.Collection<? super T>> r1 = r4.buffers
                io.reactivex.internal.util.QueueDrainHelper.postComplete(r0, r1, r4, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBuffer.PublisherBufferOverlappingSubscriber.onComplete():void");
        }
    }
}
