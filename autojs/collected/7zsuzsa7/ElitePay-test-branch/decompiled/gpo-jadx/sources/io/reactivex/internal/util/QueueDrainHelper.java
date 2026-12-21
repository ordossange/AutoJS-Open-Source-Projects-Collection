package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes2.dex */
public final class QueueDrainHelper {
    static final long COMPLETED_MASK = Long.MIN_VALUE;
    static final long REQUESTED_MASK = Long.MAX_VALUE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private QueueDrainHelper() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No instances!"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T, U> void drainMaxLoop(io.reactivex.internal.fuseable.SimplePlainQueue<T> r10, org.reactivestreams.Subscriber<? super U> r11, boolean r12, io.reactivex.disposables.Disposable r13, io.reactivex.internal.util.QueueDrain<T, U> r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = r0
        L7:
            boolean r2 = r14.done()
            java.lang.Object r8 = r10.poll()
            if (r8 != 0) goto L13
            r9 = r0
            goto L15
        L13:
            r3 = 0
            r9 = r3
        L15:
            r3 = r9
            r4 = r11
            r5 = r12
            r6 = r10
            r7 = r14
            boolean r2 = checkTerminated(r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto L26
            if (r13 == 0) goto L25
            r13.dispose()
        L25:
            return
        L26:
            if (r9 == 0) goto L30
            int r1 = -r1
            int r1 = r14.leave(r1)
            if (r1 != 0) goto L7
            return
        L30:
            long r2 = r14.requested()
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L4f
            boolean r4 = r14.accept(r11, r8)
            if (r4 == 0) goto L7
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L7
            r2 = 1
            r14.produced(r2)
            goto L7
        L4f:
            r10.clear()
            if (r13 == 0) goto L57
            r13.dispose()
        L57:
            io.reactivex.exceptions.MissingBackpressureException r10 = new io.reactivex.exceptions.MissingBackpressureException
            java.lang.String r12 = "Could not emit value due to lack of requests."
            r10.<init>(r12)
            r11.onError(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.drainMaxLoop(io.reactivex.internal.fuseable.SimplePlainQueue, org.reactivestreams.Subscriber, boolean, io.reactivex.disposables.Disposable, io.reactivex.internal.util.QueueDrain):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T, U> boolean checkTerminated(boolean r2, boolean r3, org.reactivestreams.Subscriber<?> r4, boolean r5, io.reactivex.internal.fuseable.SimpleQueue<?> r6, io.reactivex.internal.util.QueueDrain<T, U> r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7.cancelled()
            r1 = 1
            if (r0 == 0) goto L10
            r6.clear()
            return r1
        L10:
            if (r2 == 0) goto L37
            if (r5 == 0) goto L24
            if (r3 == 0) goto L37
            java.lang.Throwable r2 = r7.error()
            if (r2 == 0) goto L20
            r4.onError(r2)
            goto L23
        L20:
            r4.onComplete()
        L23:
            return r1
        L24:
            java.lang.Throwable r2 = r7.error()
            if (r2 == 0) goto L31
            r6.clear()
            r4.onError(r2)
            return r1
        L31:
            if (r3 == 0) goto L37
            r4.onComplete()
            return r1
        L37:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.checkTerminated(boolean, boolean, org.reactivestreams.Subscriber, boolean, io.reactivex.internal.fuseable.SimpleQueue, io.reactivex.internal.util.QueueDrain):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T, U> void drainLoop(io.reactivex.internal.fuseable.SimplePlainQueue<T> r11, io.reactivex.Observer<? super U> r12, boolean r13, io.reactivex.disposables.Disposable r14, io.reactivex.internal.util.ObservableQueueDrain<T, U> r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = r0
        L7:
            boolean r2 = r15.done()
            boolean r3 = r11.isEmpty()
            r4 = r12
            r5 = r13
            r6 = r11
            r7 = r14
            r8 = r15
            boolean r2 = checkTerminated(r2, r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L1b
            return
        L1b:
            boolean r3 = r15.done()
            java.lang.Object r2 = r11.poll()
            if (r2 != 0) goto L27
            r10 = r0
            goto L29
        L27:
            r4 = 0
            r10 = r4
        L29:
            r4 = r10
            r5 = r12
            r6 = r13
            r7 = r11
            r8 = r14
            r9 = r15
            boolean r3 = checkTerminated(r3, r4, r5, r6, r7, r8, r9)
            if (r3 == 0) goto L36
            return
        L36:
            if (r10 == 0) goto L40
            int r1 = -r1
            int r1 = r15.leave(r1)
            if (r1 != 0) goto L7
            return
        L40:
            r15.accept(r12, r2)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.drainLoop(io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.Observer, boolean, io.reactivex.disposables.Disposable, io.reactivex.internal.util.ObservableQueueDrain):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T, U> boolean checkTerminated(boolean r2, boolean r3, io.reactivex.Observer<?> r4, boolean r5, io.reactivex.internal.fuseable.SimpleQueue<?> r6, io.reactivex.disposables.Disposable r7, io.reactivex.internal.util.ObservableQueueDrain<T, U> r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.cancelled()
            r1 = 1
            if (r0 == 0) goto L13
            r6.clear()
            r7.dispose()
            return r1
        L13:
            if (r2 == 0) goto L43
            if (r5 == 0) goto L2a
            if (r3 == 0) goto L43
            r7.dispose()
            java.lang.Throwable r2 = r8.error()
            if (r2 == 0) goto L26
            r4.onError(r2)
            goto L29
        L26:
            r4.onComplete()
        L29:
            return r1
        L2a:
            java.lang.Throwable r2 = r8.error()
            if (r2 == 0) goto L3a
            r6.clear()
            r7.dispose()
            r4.onError(r2)
            return r1
        L3a:
            if (r3 == 0) goto L43
            r7.dispose()
            r4.onComplete()
            return r1
        L43:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.checkTerminated(boolean, boolean, io.reactivex.Observer, boolean, io.reactivex.internal.fuseable.SimpleQueue, io.reactivex.disposables.Disposable, io.reactivex.internal.util.ObservableQueueDrain):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> io.reactivex.internal.fuseable.SimpleQueue<T> createQueue(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 >= 0) goto Le
            io.reactivex.internal.queue.SpscLinkedArrayQueue r0 = new io.reactivex.internal.queue.SpscLinkedArrayQueue
            int r1 = -r1
            r0.<init>(r1)
            return r0
        Le:
            io.reactivex.internal.queue.SpscArrayQueue r0 = new io.reactivex.internal.queue.SpscArrayQueue
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.createQueue(int):io.reactivex.internal.fuseable.SimpleQueue");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void request(org.reactivestreams.Subscription r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 >= 0) goto Ld
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto Le
        Ld:
            long r0 = (long) r3
        Le:
            r2.request(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.request(org.reactivestreams.Subscription, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> boolean postCompleteRequest(long r14, org.reactivestreams.Subscriber<? super T> r16, java.util.Queue<T> r17, java.util.concurrent.atomic.AtomicLong r18, io.reactivex.functions.BooleanSupplier r19) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r14
        L6:
            long r2 = r18.get()
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r4 = r4 & r2
            r6 = -9223372036854775808
            long r8 = r2 & r6
            long r4 = io.reactivex.internal.util.BackpressureHelper.addCap(r4, r14)
            long r4 = r4 | r8
            r12 = r18
            boolean r4 = r12.compareAndSet(r2, r4)
            if (r4 == 0) goto L6
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L34
            long r8 = r0 | r6
            r10 = r16
            r11 = r17
            r12 = r18
            r13 = r19
            postCompleteDrain(r8, r10, r11, r12, r13)
            r0 = 1
            return r0
        L34:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.postCompleteRequest(long, org.reactivestreams.Subscriber, java.util.Queue, java.util.concurrent.atomic.AtomicLong, io.reactivex.functions.BooleanSupplier):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isCancelled(io.reactivex.functions.BooleanSupplier r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.getAsBoolean()     // Catch: java.lang.Throwable -> La
            return r1
        La:
            r1 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r1)
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.isCancelled(io.reactivex.functions.BooleanSupplier):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static <T> boolean postCompleteDrain(long r8, org.reactivestreams.Subscriber<? super T> r10, java.util.Queue<T> r11, java.util.concurrent.atomic.AtomicLong r12, io.reactivex.functions.BooleanSupplier r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -9223372036854775808
            long r2 = r8 & r0
        L9:
            int r4 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            r5 = 1
            if (r4 == 0) goto L26
            boolean r4 = isCancelled(r13)
            if (r4 == 0) goto L15
            return r5
        L15:
            java.lang.Object r4 = r11.poll()
            if (r4 != 0) goto L1f
            r10.onComplete()
            return r5
        L1f:
            r10.onNext(r4)
            r4 = 1
            long r2 = r2 + r4
            goto L9
        L26:
            boolean r8 = isCancelled(r13)
            if (r8 == 0) goto L2d
            return r5
        L2d:
            boolean r8 = r11.isEmpty()
            if (r8 == 0) goto L37
            r10.onComplete()
            return r5
        L37:
            long r8 = r12.get()
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 != 0) goto L9
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r2 = r2 & r8
            long r2 = -r2
            long r2 = r12.addAndGet(r2)
            long r8 = r8 & r2
            r4 = 0
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L53
            r8 = 0
            return r8
        L53:
            long r8 = r2 & r0
            r6 = r8
            r8 = r2
            r2 = r6
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.postCompleteDrain(long, org.reactivestreams.Subscriber, java.util.Queue, java.util.concurrent.atomic.AtomicLong, io.reactivex.functions.BooleanSupplier):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> void postComplete(org.reactivestreams.Subscriber<? super T> r14, java.util.Queue<T> r15, java.util.concurrent.atomic.AtomicLong r16, io.reactivex.functions.BooleanSupplier r17) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r15.isEmpty()
            if (r0 == 0) goto Lf
            r14.onComplete()
            return
        Lf:
            long r1 = r16.get()
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            boolean r0 = postCompleteDrain(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L20
            return
        L20:
            long r0 = r16.get()
            r2 = -9223372036854775808
            long r4 = r0 & r2
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L2f
            return
        L2f:
            long r8 = r0 | r2
            r2 = r16
            boolean r3 = r2.compareAndSet(r0, r8)
            if (r3 == 0) goto L20
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 == 0) goto L46
            r10 = r14
            r11 = r15
            r12 = r16
            r13 = r17
            postCompleteDrain(r8, r10, r11, r12, r13)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.postComplete(org.reactivestreams.Subscriber, java.util.Queue, java.util.concurrent.atomic.AtomicLong, io.reactivex.functions.BooleanSupplier):void");
    }
}
