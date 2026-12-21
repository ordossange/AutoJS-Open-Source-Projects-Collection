package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionArbiter extends AtomicInteger implements Subscription {
    private static final long serialVersionUID = -2189523197179400958L;
    Subscription actual;
    volatile boolean cancelled;
    final AtomicLong missedProduced;
    final AtomicLong missedRequested;
    final AtomicReference<Subscription> missedSubscription;
    long requested;
    protected boolean unbounded;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SubscriptionArbiter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.missedSubscription = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.missedRequested = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.missedProduced = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setSubscription(org.reactivestreams.Subscription r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.cancelled
            if (r0 == 0) goto Ld
            r5.cancel()
            return
        Ld:
            java.lang.String r0 = "s is null"
            io.reactivex.internal.functions.ObjectHelper.requireNonNull(r5, r0)
            int r0 = r4.get()
            if (r0 != 0) goto L3e
            r0 = 0
            r1 = 1
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L3e
            org.reactivestreams.Subscription r0 = r4.actual
            if (r0 == 0) goto L27
            r0.cancel()
        L27:
            r4.actual = r5
            long r0 = r4.requested
            int r2 = r4.decrementAndGet()
            if (r2 == 0) goto L34
            r4.drainLoop()
        L34:
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3d
            r5.request(r0)
        L3d:
            return
        L3e:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r0 = r4.missedSubscription
            java.lang.Object r5 = r0.getAndSet(r5)
            org.reactivestreams.Subscription r5 = (org.reactivestreams.Subscription) r5
            if (r5 == 0) goto L4b
            r5.cancel()
        L4b:
            r4.drain()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.setSubscription(org.reactivestreams.Subscription):void");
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
    public final void request(long r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r7)
            if (r0 == 0) goto L4e
            boolean r0 = r6.unbounded
            if (r0 == 0) goto L10
            return
        L10:
            int r0 = r6.get()
            if (r0 != 0) goto L46
            r0 = 0
            r1 = 1
            boolean r0 = r6.compareAndSet(r0, r1)
            if (r0 == 0) goto L46
            long r2 = r6.requested
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L35
            long r2 = io.reactivex.internal.util.BackpressureHelper.addCap(r2, r7)
            r6.requested = r2
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L35
            r6.unbounded = r1
        L35:
            org.reactivestreams.Subscription r0 = r6.actual
            int r1 = r6.decrementAndGet()
            if (r1 == 0) goto L40
            r6.drainLoop()
        L40:
            if (r0 == 0) goto L45
            r0.request(r7)
        L45:
            return
        L46:
            java.util.concurrent.atomic.AtomicLong r0 = r6.missedRequested
            io.reactivex.internal.util.BackpressureHelper.add(r0, r7)
            r6.drain()
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.request(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void produced(long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.unbounded
            if (r0 == 0) goto La
            return
        La:
            int r0 = r4.get()
            if (r0 != 0) goto L3b
            r0 = 0
            r1 = 1
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L3b
            long r0 = r4.requested
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L30
            long r0 = r0 - r5
            r5 = 0
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 >= 0) goto L2e
            io.reactivex.internal.subscriptions.SubscriptionHelper.reportMoreProduced(r0)
            r0 = r5
        L2e:
            r4.requested = r0
        L30:
            int r5 = r4.decrementAndGet()
            if (r5 != 0) goto L37
            return
        L37:
            r4.drainLoop()
            return
        L3b:
            java.util.concurrent.atomic.AtomicLong r0 = r4.missedProduced
            io.reactivex.internal.util.BackpressureHelper.add(r0, r5)
            r4.drain()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.produced(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancel() {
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
            r1.drain()
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void drain() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getAndIncrement()
            if (r0 == 0) goto Lc
            return
        Lc:
            r1.drainLoop()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.drain():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void drainLoop() {
        /*
            r19 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r19
            r1 = 1
            r2 = 0
            r4 = 0
            r5 = r2
            r7 = r4
        Ld:
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r8 = r0.missedSubscription
            java.lang.Object r8 = r8.get()
            org.reactivestreams.Subscription r8 = (org.reactivestreams.Subscription) r8
            if (r8 == 0) goto L1f
            java.util.concurrent.atomic.AtomicReference<org.reactivestreams.Subscription> r8 = r0.missedSubscription
            java.lang.Object r8 = r8.getAndSet(r4)
            org.reactivestreams.Subscription r8 = (org.reactivestreams.Subscription) r8
        L1f:
            java.util.concurrent.atomic.AtomicLong r9 = r0.missedRequested
            long r9 = r9.get()
            int r11 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r11 == 0) goto L2f
            java.util.concurrent.atomic.AtomicLong r9 = r0.missedRequested
            long r9 = r9.getAndSet(r2)
        L2f:
            java.util.concurrent.atomic.AtomicLong r11 = r0.missedProduced
            long r11 = r11.get()
            int r13 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r13 == 0) goto L3f
            java.util.concurrent.atomic.AtomicLong r11 = r0.missedProduced
            long r11 = r11.getAndSet(r2)
        L3f:
            org.reactivestreams.Subscription r13 = r0.actual
            boolean r14 = r0.cancelled
            if (r14 == 0) goto L52
            if (r13 == 0) goto L4c
            r13.cancel()
            r0.actual = r4
        L4c:
            if (r8 == 0) goto L8e
            r8.cancel()
            goto L8e
        L52:
            long r14 = r0.requested
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r18 == 0) goto L70
            long r14 = io.reactivex.internal.util.BackpressureHelper.addCap(r14, r9)
            int r16 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r16 == 0) goto L6e
            long r14 = r14 - r11
            int r11 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r11 >= 0) goto L6e
            io.reactivex.internal.subscriptions.SubscriptionHelper.reportMoreProduced(r14)
            r14 = r2
        L6e:
            r0.requested = r14
        L70:
            if (r8 == 0) goto L83
            if (r13 == 0) goto L77
            r13.cancel()
        L77:
            r0.actual = r8
            int r9 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r9 == 0) goto L8e
            long r5 = io.reactivex.internal.util.BackpressureHelper.addCap(r5, r14)
            r7 = r8
            goto L8e
        L83:
            if (r13 == 0) goto L8e
            int r8 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r8 == 0) goto L8e
            long r5 = io.reactivex.internal.util.BackpressureHelper.addCap(r5, r9)
            r7 = r13
        L8e:
            int r1 = -r1
            int r1 = r0.addAndGet(r1)
            if (r1 != 0) goto Ld
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 == 0) goto L9c
            r7.request(r5)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.drainLoop():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean isUnbounded() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.unbounded
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.isUnbounded():boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscriptions.SubscriptionArbiter.isCancelled():boolean");
    }
}
