package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.util.LinkedArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> {
    final AtomicBoolean once;
    final CacheState<T> state;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FlowableCache(io.reactivex.Flowable<T> r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState r0 = new io.reactivex.internal.operators.flowable.FlowableCache$CacheState
            r0.<init>(r2, r3)
            r1.state = r0
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r2.<init>()
            r1.once = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.<init>(io.reactivex.Flowable, int):void");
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
            io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription r0 = new io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r1 = r2.state
            r0.<init>(r3, r1)
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r1 = r2.state
            r1.addChild(r0)
            r3.onSubscribe(r0)
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.once
            boolean r3 = r3.get()
            if (r3 != 0) goto L2b
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.once
            r0 = 0
            r1 = 1
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L2b
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r3 = r2.state
            r3.connect()
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.subscribeActual(org.reactivestreams.Subscriber):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isConnected() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r0 = r1.state
            boolean r0 = r0.isConnected
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.isConnected():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasSubscribers() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r0 = r1.state
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r0 = r0.subscribers
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r0 = (io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[]) r0
            int r0 = r0.length
            if (r0 == 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.hasSubscribers():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int cachedEventCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r0 = r1.state
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.cachedEventCount():int");
    }

    static final class CacheState<T> extends LinkedArrayList implements FlowableSubscriber<T> {
        static final ReplaySubscription[] EMPTY;
        static final ReplaySubscription[] TERMINATED;
        final AtomicReference<Subscription> connection;
        volatile boolean isConnected;
        final Flowable<T> source;
        boolean sourceDone;
        final AtomicReference<ReplaySubscription<T>[]> subscribers;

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
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r1 = new io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[r0]
                io.reactivex.internal.operators.flowable.FlowableCache.CacheState.EMPTY = r1
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r0 = new io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[r0]
                io.reactivex.internal.operators.flowable.FlowableCache.CacheState.TERMINATED = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CacheState(io.reactivex.Flowable<T> r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r3)
                java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
                r3.<init>()
                r1.connection = r3
                r1.source = r2
                java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r3 = io.reactivex.internal.operators.flowable.FlowableCache.CacheState.EMPTY
                r2.<init>(r3)
                r1.subscribers = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.<init>(io.reactivex.Flowable, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void addChild(io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription<T> r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r0 = r4.subscribers
                java.lang.Object r0 = r0.get()
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r0 = (io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[]) r0
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r1 = io.reactivex.internal.operators.flowable.FlowableCache.CacheState.TERMINATED
                if (r0 != r1) goto L12
                return
            L12:
                int r1 = r0.length
                int r2 = r1 + 1
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r2 = new io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[r2]
                r3 = 0
                java.lang.System.arraycopy(r0, r3, r2, r3, r1)
                r2[r1] = r5
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r1 = r4.subscribers
                boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r2)
                if (r0 == 0) goto L5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.addChild(io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void removeChild(io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription<T> r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r0 = r6.subscribers
                java.lang.Object r0 = r0.get()
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r0 = (io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[]) r0
                int r1 = r0.length
                if (r1 != 0) goto L11
                return
            L11:
                r2 = 0
                r3 = r2
            L13:
                if (r3 >= r1) goto L21
                r4 = r0[r3]
                boolean r4 = r4.equals(r7)
                if (r4 == 0) goto L1e
                goto L22
            L1e:
                int r3 = r3 + 1
                goto L13
            L21:
                r3 = -1
            L22:
                if (r3 >= 0) goto L25
                return
            L25:
                r4 = 1
                if (r1 != r4) goto L2b
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r1 = io.reactivex.internal.operators.flowable.FlowableCache.CacheState.EMPTY
                goto L3a
            L2b:
                int r5 = r1 + (-1)
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r5 = new io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[r5]
                java.lang.System.arraycopy(r0, r2, r5, r2, r3)
                int r2 = r3 + 1
                int r1 = r1 - r3
                int r1 = r1 - r4
                java.lang.System.arraycopy(r0, r2, r5, r3, r1)
                r1 = r5
            L3a:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r2 = r6.subscribers
                boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
                if (r0 == 0) goto L5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.removeChild(io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription):void");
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
        public void onSubscribe(org.reactivestreams.Subscription r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r2.connection
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.setOnce(r0, r3)
                if (r0 == 0) goto L15
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r3.request(r0)
            L15:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.onSubscribe(org.reactivestreams.Subscription):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void connect() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.Flowable<T> r0 = r1.source
                r0.subscribe(r1)
                r0 = 1
                r1.isConnected = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.connect():void");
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
                boolean r0 = r3.sourceDone
                if (r0 != 0) goto L24
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.next(r4)
                r3.add(r4)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r4 = r3.subscribers
                java.lang.Object r4 = r4.get()
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r4 = (io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[]) r4
                int r0 = r4.length
                r1 = 0
            L1a:
                if (r1 >= r0) goto L24
                r2 = r4[r1]
                r2.replay()
                int r1 = r1 + 1
                goto L1a
            L24:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.onNext(java.lang.Object):void");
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
                boolean r0 = r3.sourceDone
                if (r0 != 0) goto L2e
                r0 = 1
                r3.sourceDone = r0
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.error(r4)
                r3.add(r4)
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r4 = r3.connection
                io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r4)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r4 = r3.subscribers
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r0 = io.reactivex.internal.operators.flowable.FlowableCache.CacheState.TERMINATED
                java.lang.Object r4 = r4.getAndSet(r0)
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r4 = (io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[]) r4
                int r0 = r4.length
                r1 = 0
            L24:
                if (r1 >= r0) goto L31
                r2 = r4[r1]
                r2.replay()
                int r1 = r1 + 1
                goto L24
            L2e:
                io.reactivex.plugins.RxJavaPlugins.onError(r4)
            L31:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.onError(java.lang.Throwable):void");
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
                boolean r0 = r4.sourceDone
                if (r0 != 0) goto L2e
                r0 = 1
                r4.sourceDone = r0
                java.lang.Object r0 = io.reactivex.internal.util.NotificationLite.complete()
                r4.add(r0)
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r4.connection
                io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r0)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription<T>[]> r0 = r4.subscribers
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r1 = io.reactivex.internal.operators.flowable.FlowableCache.CacheState.TERMINATED
                java.lang.Object r0 = r0.getAndSet(r1)
                io.reactivex.internal.operators.flowable.FlowableCache$ReplaySubscription[] r0 = (io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription[]) r0
                int r1 = r0.length
                r2 = 0
            L24:
                if (r2 >= r1) goto L2e
                r3 = r0[r2]
                r3.replay()
                int r2 = r2 + 1
                goto L24
            L2e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.CacheState.onComplete():void");
        }
    }

    static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {
        private static final long CANCELLED = -1;
        private static final long serialVersionUID = -2557562030197141021L;
        final Subscriber<? super T> child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        int index;
        final AtomicLong requested;
        final CacheState<T> state;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ReplaySubscription(org.reactivestreams.Subscriber<? super T> r2, io.reactivex.internal.operators.flowable.FlowableCache.CacheState<T> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.child = r2
                r1.state = r3
                java.util.concurrent.atomic.AtomicLong r2 = new java.util.concurrent.atomic.AtomicLong
                r2.<init>()
                r1.requested = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription.<init>(org.reactivestreams.Subscriber, io.reactivex.internal.operators.flowable.FlowableCache$CacheState):void");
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
        public void request(long r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r6)
                if (r0 == 0) goto L27
            Lb:
                java.util.concurrent.atomic.AtomicLong r0 = r5.requested
                long r0 = r0.get()
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L18
                return
            L18:
                long r2 = io.reactivex.internal.util.BackpressureHelper.addCap(r0, r6)
                java.util.concurrent.atomic.AtomicLong r4 = r5.requested
                boolean r0 = r4.compareAndSet(r0, r2)
                if (r0 == 0) goto Lb
                r5.replay()
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription.request(long):void");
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
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicLong r0 = r5.requested
                r1 = -1
                long r3 = r0.getAndSet(r1)
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 == 0) goto L16
                io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r0 = r5.state
                r0.removeChild(r5)
            L16:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void replay() {
            /*
                r21 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r21
                int r1 = r21.getAndIncrement()
                if (r1 == 0) goto Le
                return
            Le:
                org.reactivestreams.Subscriber<? super T> r1 = r0.child
                java.util.concurrent.atomic.AtomicLong r2 = r0.requested
                r3 = 1
                r4 = r3
            L14:
                long r5 = r2.get()
                r7 = 0
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 >= 0) goto L1f
                return
            L1f:
                io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r9 = r0.state
                int r9 = r9.size()
                if (r9 == 0) goto L9d
                java.lang.Object[] r10 = r0.currentBuffer
                if (r10 != 0) goto L33
                io.reactivex.internal.operators.flowable.FlowableCache$CacheState<T> r10 = r0.state
                java.lang.Object[] r10 = r10.head()
                r0.currentBuffer = r10
            L33:
                int r11 = r10.length
                int r11 = r11 - r3
                int r12 = r0.index
                int r13 = r0.currentIndexInBuffer
                r14 = 0
                r15 = r14
            L3b:
                r16 = -1
                if (r12 >= r9) goto L6a
                int r18 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r18 <= 0) goto L6a
                long r18 = r2.get()
                int r16 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
                if (r16 != 0) goto L4c
                return
            L4c:
                if (r13 != r11) goto L55
                r10 = r10[r11]
                java.lang.Object[] r10 = (java.lang.Object[]) r10
                java.lang.Object[] r10 = (java.lang.Object[]) r10
                r13 = r14
            L55:
                r3 = r10[r13]
                boolean r3 = io.reactivex.internal.util.NotificationLite.accept(r3, r1)
                if (r3 == 0) goto L5e
                return
            L5e:
                int r13 = r13 + 1
                int r12 = r12 + 1
                r16 = 1
                long r5 = r5 - r16
                int r15 = r15 + 1
                r3 = 1
                goto L3b
            L6a:
                long r19 = r2.get()
                int r3 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
                if (r3 != 0) goto L73
                return
            L73:
                int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r3 != 0) goto L91
                r3 = r10[r13]
                boolean r5 = io.reactivex.internal.util.NotificationLite.isComplete(r3)
                if (r5 == 0) goto L83
                r1.onComplete()
                return
            L83:
                boolean r5 = io.reactivex.internal.util.NotificationLite.isError(r3)
                if (r5 == 0) goto L91
                java.lang.Throwable r2 = io.reactivex.internal.util.NotificationLite.getError(r3)
                r1.onError(r2)
                return
            L91:
                if (r15 == 0) goto L97
                long r5 = (long) r15
                io.reactivex.internal.util.BackpressureHelper.producedCancel(r2, r5)
            L97:
                r0.index = r12
                r0.currentIndexInBuffer = r13
                r0.currentBuffer = r10
            L9d:
                int r3 = -r4
                int r4 = r0.addAndGet(r3)
                if (r4 != 0) goto La5
                return
            La5:
                r3 = 1
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCache.ReplaySubscription.replay():void");
        }
    }
}
