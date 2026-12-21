package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {
    private static final Object HAS_NEXT;
    static final int MAX_LOOK_AHEAD_STEP;
    AtomicReferenceArray<Object> consumerBuffer;
    final AtomicLong consumerIndex;
    final int consumerMask;
    AtomicReferenceArray<Object> producerBuffer;
    final AtomicLong producerIndex;
    long producerLookAhead;
    int producerLookAheadStep;
    final int producerMask;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int calcDirectOffset(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.calcDirectOffset(int):int");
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
            java.lang.String r0 = "jctools.spsc.max.lookahead.step"
            r1 = 4096(0x1000, float:5.74E-42)
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            io.reactivex.internal.queue.SpscLinkedArrayQueue.MAX_LOOK_AHEAD_STEP = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            io.reactivex.internal.queue.SpscLinkedArrayQueue.HAS_NEXT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SpscLinkedArrayQueue(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r3.producerIndex = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r3.consumerIndex = r0
            r0 = 8
            int r4 = java.lang.Math.max(r0, r4)
            int r4 = io.reactivex.internal.util.Pow2.roundToPowerOfTwo(r4)
            int r0 = r4 + (-1)
            java.util.concurrent.atomic.AtomicReferenceArray r1 = new java.util.concurrent.atomic.AtomicReferenceArray
            int r2 = r4 + 1
            r1.<init>(r2)
            r3.producerBuffer = r1
            r3.producerMask = r0
            r3.adjustLookAheadStep(r4)
            r3.consumerBuffer = r1
            r3.consumerMask = r0
            int r4 = r4 + (-2)
            long r0 = (long) r4
            r3.producerLookAhead = r0
            r0 = 0
            r3.soProducerIndex(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r11 == 0) goto L56
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r1 = r10.producerBuffer
            long r3 = r10.lpProducerIndex()
            int r0 = r10.producerMask
            int r5 = calcWrappedOffset(r3, r0)
            long r6 = r10.producerLookAhead
            int r2 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r2 >= 0) goto L20
            r0 = r10
            r2 = r11
            boolean r11 = r0.writeToQueue(r1, r2, r3, r5)
            return r11
        L20:
            int r2 = r10.producerLookAheadStep
            long r6 = (long) r2
            long r6 = r6 + r3
            int r2 = calcWrappedOffset(r6, r0)
            java.lang.Object r2 = lvElement(r1, r2)
            r8 = 1
            if (r2 != 0) goto L3a
            long r6 = r6 - r8
            r10.producerLookAhead = r6
            r0 = r10
            r2 = r11
            boolean r11 = r0.writeToQueue(r1, r2, r3, r5)
            return r11
        L3a:
            long r8 = r8 + r3
            int r2 = calcWrappedOffset(r8, r0)
            java.lang.Object r2 = lvElement(r1, r2)
            if (r2 != 0) goto L4c
            r0 = r10
            r2 = r11
            boolean r11 = r0.writeToQueue(r1, r2, r3, r5)
            return r11
        L4c:
            long r6 = (long) r0
            r0 = r10
            r2 = r3
            r4 = r5
            r5 = r11
            r0.resize(r1, r2, r4, r5, r6)
            r11 = 1
            return r11
        L56:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException
            java.lang.String r0 = "Null is not a valid element"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.offer(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean writeToQueue(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r2, T r3, long r4, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            soElement(r2, r6, r3)
            r2 = 1
            long r4 = r4 + r2
            r1.soProducerIndex(r4)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.writeToQueue(java.util.concurrent.atomic.AtomicReferenceArray, java.lang.Object, long, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resize(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r5, long r6, int r8, T r9, long r10) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = new java.util.concurrent.atomic.AtomicReferenceArray
            r1.<init>(r0)
            r4.producerBuffer = r1
            long r10 = r10 + r6
            r2 = 1
            long r10 = r10 - r2
            r4.producerLookAhead = r10
            soElement(r1, r8, r9)
            r4.soNext(r5, r1)
            java.lang.Object r9 = io.reactivex.internal.queue.SpscLinkedArrayQueue.HAS_NEXT
            soElement(r5, r8, r9)
            long r6 = r6 + r2
            r4.soProducerIndex(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.resize(java.util.concurrent.atomic.AtomicReferenceArray, long, int, java.lang.Object, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void soNext(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r2, java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.length()
            int r0 = r0 + (-1)
            int r0 = calcDirectOffset(r0)
            soElement(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.soNext(java.util.concurrent.atomic.AtomicReferenceArray, java.util.concurrent.atomic.AtomicReferenceArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> lvNext(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.length()
            int r0 = r0 + (-1)
            int r0 = calcDirectOffset(r0)
            java.lang.Object r2 = lvElement(r2, r0)
            java.util.concurrent.atomic.AtomicReferenceArray r2 = (java.util.concurrent.atomic.AtomicReferenceArray) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.lvNext(java.util.concurrent.atomic.AtomicReferenceArray):java.util.concurrent.atomic.AtomicReferenceArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    public T poll() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r0 = r8.consumerBuffer
            long r1 = r8.lpConsumerIndex()
            int r3 = r8.consumerMask
            int r4 = calcWrappedOffset(r1, r3)
            java.lang.Object r5 = lvElement(r0, r4)
            java.lang.Object r6 = io.reactivex.internal.queue.SpscLinkedArrayQueue.HAS_NEXT
            if (r5 != r6) goto L1b
            r6 = 1
            goto L1c
        L1b:
            r6 = 0
        L1c:
            r7 = 0
            if (r5 == 0) goto L2b
            if (r6 != 0) goto L2b
            soElement(r0, r4, r7)
            r3 = 1
            long r1 = r1 + r3
            r8.soConsumerIndex(r1)
            return r5
        L2b:
            if (r6 == 0) goto L36
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r8.lvNext(r0)
            java.lang.Object r0 = r8.newBufferPoll(r0, r1, r3)
            return r0
        L36:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.poll():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private T newBufferPoll(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r4, long r5, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.consumerBuffer = r4
            int r7 = calcWrappedOffset(r5, r7)
            java.lang.Object r0 = lvElement(r4, r7)
            if (r0 == 0) goto L1b
            r1 = 0
            soElement(r4, r7, r1)
            r1 = 1
            long r5 = r5 + r1
            r3.soConsumerIndex(r5)
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.newBufferPoll(java.util.concurrent.atomic.AtomicReferenceArray, long, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T peek() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r0 = r6.consumerBuffer
            long r1 = r6.lpConsumerIndex()
            int r3 = r6.consumerMask
            int r4 = calcWrappedOffset(r1, r3)
            java.lang.Object r4 = lvElement(r0, r4)
            java.lang.Object r5 = io.reactivex.internal.queue.SpscLinkedArrayQueue.HAS_NEXT
            if (r4 != r5) goto L22
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.lvNext(r0)
            java.lang.Object r0 = r6.newBufferPeek(r0, r1, r3)
            return r0
        L22:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.peek():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private T newBufferPeek(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r2, long r3, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.consumerBuffer = r2
            int r3 = calcWrappedOffset(r3, r5)
            java.lang.Object r2 = lvElement(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.newBufferPeek(java.util.concurrent.atomic.AtomicReferenceArray, long, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.poll()
            if (r0 != 0) goto L5
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L12
            goto L5
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int size() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r6.lvConsumerIndex()
        L9:
            long r2 = r6.lvProducerIndex()
            long r4 = r6.lvConsumerIndex()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L18
            long r2 = r2 - r4
            int r0 = (int) r2
            return r0
        L18:
            r0 = r4
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.lvProducerIndex()
            long r2 = r4.lvConsumerIndex()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustLookAheadStep(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 / 4
            int r0 = io.reactivex.internal.queue.SpscLinkedArrayQueue.MAX_LOOK_AHEAD_STEP
            int r2 = java.lang.Math.min(r2, r0)
            r1.producerLookAheadStep = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.adjustLookAheadStep(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long lvProducerIndex() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r2.producerIndex
            long r0 = r0.get()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.lvProducerIndex():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long lvConsumerIndex() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r2.consumerIndex
            long r0 = r0.get()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.lvConsumerIndex():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long lpProducerIndex() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r2.producerIndex
            long r0 = r0.get()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.lpProducerIndex():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long lpConsumerIndex() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r2.consumerIndex
            long r0 = r0.get()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.lpConsumerIndex():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void soProducerIndex(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r1.producerIndex
            r0.lazySet(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.soProducerIndex(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void soConsumerIndex(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r1.consumerIndex
            r0.lazySet(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.soConsumerIndex(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int calcWrappedOffset(long r1, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = (int) r1
            r1 = r1 & r3
            int r1 = calcDirectOffset(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.calcWrappedOffset(long, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void soElement(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r1, int r2, java.lang.Object r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.lazySet(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.soElement(java.util.concurrent.atomic.AtomicReferenceArray, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <E> java.lang.Object lvElement(java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r1 = r1.get(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.lvElement(java.util.concurrent.atomic.AtomicReferenceArray, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T r9, T r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r0 = r8.producerBuffer
            long r1 = r8.lvProducerIndex()
            int r3 = r8.producerMask
            r4 = 2
            long r4 = r4 + r1
            int r6 = calcWrappedOffset(r4, r3)
            java.lang.Object r6 = lvElement(r0, r6)
            if (r6 != 0) goto L2a
            int r1 = calcWrappedOffset(r1, r3)
            int r2 = r1 + 1
            soElement(r0, r2, r10)
            soElement(r0, r1, r9)
            r8.soProducerIndex(r4)
            goto L4c
        L2a:
            int r6 = r0.length()
            java.util.concurrent.atomic.AtomicReferenceArray r7 = new java.util.concurrent.atomic.AtomicReferenceArray
            r7.<init>(r6)
            r8.producerBuffer = r7
            int r1 = calcWrappedOffset(r1, r3)
            int r2 = r1 + 1
            soElement(r7, r2, r10)
            soElement(r7, r1, r9)
            r8.soNext(r0, r7)
            java.lang.Object r9 = io.reactivex.internal.queue.SpscLinkedArrayQueue.HAS_NEXT
            soElement(r0, r1, r9)
            r8.soProducerIndex(r4)
        L4c:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.SpscLinkedArrayQueue.offer(java.lang.Object, java.lang.Object):boolean");
    }
}
