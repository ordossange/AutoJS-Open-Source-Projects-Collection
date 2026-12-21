package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class FlowableRefCount<T> extends AbstractFlowableWithUpstream<T, T> {
    volatile CompositeDisposable baseDisposable;
    final ReentrantLock lock;
    final ConnectableFlowable<T> source;
    final AtomicInteger subscriptionCount;

    final class ConnectionSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
        private static final long serialVersionUID = 152064694420235350L;
        final CompositeDisposable currentBase;
        final AtomicLong requested;
        final Disposable resource;
        final Subscriber<? super T> subscriber;
        final /* synthetic */ FlowableRefCount this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ConnectionSubscriber(io.reactivex.internal.operators.flowable.FlowableRefCount r2, org.reactivestreams.Subscriber<? super T> r3, io.reactivex.disposables.CompositeDisposable r4, io.reactivex.disposables.Disposable r5) {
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
                r1.subscriber = r3
                r1.currentBase = r4
                r1.resource = r5
                java.util.concurrent.atomic.AtomicLong r2 = new java.util.concurrent.atomic.AtomicLong
                r2.<init>()
                r1.requested = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.<init>(io.reactivex.internal.operators.flowable.FlowableRefCount, org.reactivestreams.Subscriber, io.reactivex.disposables.CompositeDisposable, io.reactivex.disposables.Disposable):void");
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
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                io.reactivex.internal.subscriptions.SubscriptionHelper.deferredSetOnce(r1, r0, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.onSubscribe(org.reactivestreams.Subscription):void");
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
                r1.cleanup()
                org.reactivestreams.Subscriber<? super T> r0 = r1.subscriber
                r0.onError(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.onError(java.lang.Throwable):void");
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
                org.reactivestreams.Subscriber<? super T> r0 = r1.subscriber
                r0.onNext(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.onNext(java.lang.Object):void");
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
                r1.cleanup()
                org.reactivestreams.Subscriber<? super T> r0 = r1.subscriber
                r0.onComplete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.onComplete():void");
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
        public void request(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                io.reactivex.internal.subscriptions.SubscriptionHelper.deferredRequest(r1, r0, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.request(long):void");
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
                io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r1)
                io.reactivex.disposables.Disposable r0 = r1.resource
                r0.dispose()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void cleanup() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0
                java.util.concurrent.locks.ReentrantLock r0 = r0.lock
                r0.lock()
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L45
                io.reactivex.disposables.CompositeDisposable r0 = r0.baseDisposable     // Catch: java.lang.Throwable -> L45
                io.reactivex.disposables.CompositeDisposable r1 = r2.currentBase     // Catch: java.lang.Throwable -> L45
                if (r0 != r1) goto L3d
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L45
                io.reactivex.flowables.ConnectableFlowable<T> r0 = r0.source     // Catch: java.lang.Throwable -> L45
                boolean r0 = r0 instanceof io.reactivex.disposables.Disposable     // Catch: java.lang.Throwable -> L45
                if (r0 == 0) goto L25
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L45
                io.reactivex.flowables.ConnectableFlowable<T> r0 = r0.source     // Catch: java.lang.Throwable -> L45
                io.reactivex.disposables.Disposable r0 = (io.reactivex.disposables.Disposable) r0     // Catch: java.lang.Throwable -> L45
                r0.dispose()     // Catch: java.lang.Throwable -> L45
            L25:
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L45
                io.reactivex.disposables.CompositeDisposable r0 = r0.baseDisposable     // Catch: java.lang.Throwable -> L45
                r0.dispose()     // Catch: java.lang.Throwable -> L45
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L45
                io.reactivex.disposables.CompositeDisposable r1 = new io.reactivex.disposables.CompositeDisposable     // Catch: java.lang.Throwable -> L45
                r1.<init>()     // Catch: java.lang.Throwable -> L45
                r0.baseDisposable = r1     // Catch: java.lang.Throwable -> L45
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L45
                java.util.concurrent.atomic.AtomicInteger r0 = r0.subscriptionCount     // Catch: java.lang.Throwable -> L45
                r1 = 0
                r0.set(r1)     // Catch: java.lang.Throwable -> L45
            L3d:
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0
                java.util.concurrent.locks.ReentrantLock r0 = r0.lock
                r0.unlock()
                return
            L45:
                r0 = move-exception
                io.reactivex.internal.operators.flowable.FlowableRefCount r1 = r2.this$0
                java.util.concurrent.locks.ReentrantLock r1 = r1.lock
                r1.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.ConnectionSubscriber.cleanup():void");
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
    public FlowableRefCount(io.reactivex.flowables.ConnectableFlowable<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r1.baseDisposable = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            r1.subscriptionCount = r0
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            r1.lock = r0
            r1.source = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.<init>(io.reactivex.flowables.ConnectableFlowable):void");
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
    public void subscribeActual(org.reactivestreams.Subscriber<? super T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.ReentrantLock r0 = r2.lock
            r0.lock()
            java.util.concurrent.atomic.AtomicInteger r0 = r2.subscriptionCount
            int r0 = r0.incrementAndGet()
            r1 = 1
            if (r0 != r1) goto L3a
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            io.reactivex.flowables.ConnectableFlowable<T> r1 = r2.source     // Catch: java.lang.Throwable -> L2d
            io.reactivex.functions.Consumer r3 = r2.onSubscribe(r3, r0)     // Catch: java.lang.Throwable -> L2d
            r1.connect(r3)     // Catch: java.lang.Throwable -> L2d
            boolean r3 = r0.get()
            if (r3 == 0) goto L44
            java.util.concurrent.locks.ReentrantLock r3 = r2.lock
            r3.unlock()
            goto L44
        L2d:
            r3 = move-exception
            boolean r0 = r0.get()
            if (r0 == 0) goto L39
            java.util.concurrent.locks.ReentrantLock r0 = r2.lock
            r0.unlock()
        L39:
            throw r3
        L3a:
            io.reactivex.disposables.CompositeDisposable r0 = r2.baseDisposable     // Catch: java.lang.Throwable -> L45
            r2.doSubscribe(r3, r0)     // Catch: java.lang.Throwable -> L45
            java.util.concurrent.locks.ReentrantLock r3 = r2.lock
            r3.unlock()
        L44:
            return
        L45:
            r3 = move-exception
            java.util.concurrent.locks.ReentrantLock r0 = r2.lock
            r0.unlock()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.subscribeActual(org.reactivestreams.Subscriber):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private io.reactivex.functions.Consumer<io.reactivex.disposables.Disposable> onSubscribe(org.reactivestreams.Subscriber<? super T> r2, java.util.concurrent.atomic.AtomicBoolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.flowable.FlowableRefCount$DisposeConsumer r0 = new io.reactivex.internal.operators.flowable.FlowableRefCount$DisposeConsumer
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.onSubscribe(org.reactivestreams.Subscriber, java.util.concurrent.atomic.AtomicBoolean):io.reactivex.functions.Consumer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void doSubscribe(org.reactivestreams.Subscriber<? super T> r3, io.reactivex.disposables.CompositeDisposable r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.Disposable r0 = r2.disconnect(r4)
            io.reactivex.internal.operators.flowable.FlowableRefCount$ConnectionSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableRefCount$ConnectionSubscriber
            r1.<init>(r2, r3, r4, r0)
            r3.onSubscribe(r1)
            io.reactivex.flowables.ConnectableFlowable<T> r3 = r2.source
            r3.subscribe(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.doSubscribe(org.reactivestreams.Subscriber, io.reactivex.disposables.CompositeDisposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private io.reactivex.disposables.Disposable disconnect(io.reactivex.disposables.CompositeDisposable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.flowable.FlowableRefCount$DisposeTask r0 = new io.reactivex.internal.operators.flowable.FlowableRefCount$DisposeTask
            r0.<init>(r1, r2)
            io.reactivex.disposables.Disposable r2 = io.reactivex.disposables.Disposables.fromRunnable(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.disconnect(io.reactivex.disposables.CompositeDisposable):io.reactivex.disposables.Disposable");
    }

    final class DisposeConsumer implements Consumer<Disposable> {
        private final Subscriber<? super T> subscriber;
        final /* synthetic */ FlowableRefCount this$0;
        private final AtomicBoolean writeLocked;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.functions.Consumer
        public /* bridge */ /* synthetic */ void accept(io.reactivex.disposables.Disposable r2) throws java.lang.Exception {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.disposables.Disposable r2 = (io.reactivex.disposables.Disposable) r2
                r1.accept2(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.DisposeConsumer.accept(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DisposeConsumer(io.reactivex.internal.operators.flowable.FlowableRefCount r2, org.reactivestreams.Subscriber<? super T> r3, java.util.concurrent.atomic.AtomicBoolean r4) {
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
                r1.subscriber = r3
                r1.writeLocked = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.DisposeConsumer.<init>(io.reactivex.internal.operators.flowable.FlowableRefCount, org.reactivestreams.Subscriber, java.util.concurrent.atomic.AtomicBoolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
        public void accept2(io.reactivex.disposables.Disposable r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                io.reactivex.internal.operators.flowable.FlowableRefCount r1 = r3.this$0     // Catch: java.lang.Throwable -> L23
                io.reactivex.disposables.CompositeDisposable r1 = r1.baseDisposable     // Catch: java.lang.Throwable -> L23
                r1.add(r4)     // Catch: java.lang.Throwable -> L23
                io.reactivex.internal.operators.flowable.FlowableRefCount r4 = r3.this$0     // Catch: java.lang.Throwable -> L23
                org.reactivestreams.Subscriber<? super T> r1 = r3.subscriber     // Catch: java.lang.Throwable -> L23
                io.reactivex.disposables.CompositeDisposable r2 = r4.baseDisposable     // Catch: java.lang.Throwable -> L23
                r4.doSubscribe(r1, r2)     // Catch: java.lang.Throwable -> L23
                io.reactivex.internal.operators.flowable.FlowableRefCount r4 = r3.this$0
                java.util.concurrent.locks.ReentrantLock r4 = r4.lock
                r4.unlock()
                java.util.concurrent.atomic.AtomicBoolean r4 = r3.writeLocked
                r4.set(r0)
                return
            L23:
                r4 = move-exception
                io.reactivex.internal.operators.flowable.FlowableRefCount r1 = r3.this$0
                java.util.concurrent.locks.ReentrantLock r1 = r1.lock
                r1.unlock()
                java.util.concurrent.atomic.AtomicBoolean r1 = r3.writeLocked
                r1.set(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.DisposeConsumer.accept2(io.reactivex.disposables.Disposable):void");
        }
    }

    final class DisposeTask implements Runnable {
        private final CompositeDisposable current;
        final /* synthetic */ FlowableRefCount this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DisposeTask(io.reactivex.internal.operators.flowable.FlowableRefCount r2, io.reactivex.disposables.CompositeDisposable r3) {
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
                r1.current = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.DisposeTask.<init>(io.reactivex.internal.operators.flowable.FlowableRefCount, io.reactivex.disposables.CompositeDisposable):void");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0
                java.util.concurrent.locks.ReentrantLock r0 = r0.lock
                r0.lock()
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L47
                io.reactivex.disposables.CompositeDisposable r0 = r0.baseDisposable     // Catch: java.lang.Throwable -> L47
                io.reactivex.disposables.CompositeDisposable r1 = r2.current     // Catch: java.lang.Throwable -> L47
                if (r0 != r1) goto L3f
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L47
                java.util.concurrent.atomic.AtomicInteger r0 = r0.subscriptionCount     // Catch: java.lang.Throwable -> L47
                int r0 = r0.decrementAndGet()     // Catch: java.lang.Throwable -> L47
                if (r0 != 0) goto L3f
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L47
                io.reactivex.flowables.ConnectableFlowable<T> r0 = r0.source     // Catch: java.lang.Throwable -> L47
                boolean r0 = r0 instanceof io.reactivex.disposables.Disposable     // Catch: java.lang.Throwable -> L47
                if (r0 == 0) goto L2f
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L47
                io.reactivex.flowables.ConnectableFlowable<T> r0 = r0.source     // Catch: java.lang.Throwable -> L47
                io.reactivex.disposables.Disposable r0 = (io.reactivex.disposables.Disposable) r0     // Catch: java.lang.Throwable -> L47
                r0.dispose()     // Catch: java.lang.Throwable -> L47
            L2f:
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L47
                io.reactivex.disposables.CompositeDisposable r0 = r0.baseDisposable     // Catch: java.lang.Throwable -> L47
                r0.dispose()     // Catch: java.lang.Throwable -> L47
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0     // Catch: java.lang.Throwable -> L47
                io.reactivex.disposables.CompositeDisposable r1 = new io.reactivex.disposables.CompositeDisposable     // Catch: java.lang.Throwable -> L47
                r1.<init>()     // Catch: java.lang.Throwable -> L47
                r0.baseDisposable = r1     // Catch: java.lang.Throwable -> L47
            L3f:
                io.reactivex.internal.operators.flowable.FlowableRefCount r0 = r2.this$0
                java.util.concurrent.locks.ReentrantLock r0 = r0.lock
                r0.unlock()
                return
            L47:
                r0 = move-exception
                io.reactivex.internal.operators.flowable.FlowableRefCount r1 = r2.this$0
                java.util.concurrent.locks.ReentrantLock r1 = r1.lock
                r1.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.DisposeTask.run():void");
        }
    }
}
