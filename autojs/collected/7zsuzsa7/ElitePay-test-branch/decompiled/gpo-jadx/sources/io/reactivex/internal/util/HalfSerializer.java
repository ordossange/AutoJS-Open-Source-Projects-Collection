package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes2.dex */
public final class HalfSerializer {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private HalfSerializer() {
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> void onNext(org.reactivestreams.Subscriber<? super T> r2, T r3, java.util.concurrent.atomic.AtomicInteger r4, io.reactivex.internal.util.AtomicThrowable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.get()
            if (r0 != 0) goto L29
            r0 = 0
            r1 = 1
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L29
            r2.onNext(r3)
            int r3 = r4.decrementAndGet()
            if (r3 == 0) goto L29
            java.lang.Throwable r3 = r5.terminate()
            if (r3 == 0) goto L26
            r2.onError(r3)
            goto L29
        L26:
            r2.onComplete()
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.onNext(org.reactivestreams.Subscriber, java.lang.Object, java.util.concurrent.atomic.AtomicInteger, io.reactivex.internal.util.AtomicThrowable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void onError(org.reactivestreams.Subscriber<?> r1, java.lang.Throwable r2, java.util.concurrent.atomic.AtomicInteger r3, io.reactivex.internal.util.AtomicThrowable r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.addThrowable(r2)
            if (r0 == 0) goto L19
            int r2 = r3.getAndIncrement()
            if (r2 != 0) goto L1c
            java.lang.Throwable r2 = r4.terminate()
            r1.onError(r2)
            goto L1c
        L19:
            io.reactivex.plugins.RxJavaPlugins.onError(r2)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.onError(org.reactivestreams.Subscriber, java.lang.Throwable, java.util.concurrent.atomic.AtomicInteger, io.reactivex.internal.util.AtomicThrowable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void onComplete(org.reactivestreams.Subscriber<?> r1, java.util.concurrent.atomic.AtomicInteger r2, io.reactivex.internal.util.AtomicThrowable r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getAndIncrement()
            if (r2 != 0) goto L18
            java.lang.Throwable r2 = r3.terminate()
            if (r2 == 0) goto L15
            r1.onError(r2)
            goto L18
        L15:
            r1.onComplete()
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.onComplete(org.reactivestreams.Subscriber, java.util.concurrent.atomic.AtomicInteger, io.reactivex.internal.util.AtomicThrowable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> void onNext(io.reactivex.Observer<? super T> r2, T r3, java.util.concurrent.atomic.AtomicInteger r4, io.reactivex.internal.util.AtomicThrowable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.get()
            if (r0 != 0) goto L29
            r0 = 0
            r1 = 1
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L29
            r2.onNext(r3)
            int r3 = r4.decrementAndGet()
            if (r3 == 0) goto L29
            java.lang.Throwable r3 = r5.terminate()
            if (r3 == 0) goto L26
            r2.onError(r3)
            goto L29
        L26:
            r2.onComplete()
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.onNext(io.reactivex.Observer, java.lang.Object, java.util.concurrent.atomic.AtomicInteger, io.reactivex.internal.util.AtomicThrowable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void onError(io.reactivex.Observer<?> r1, java.lang.Throwable r2, java.util.concurrent.atomic.AtomicInteger r3, io.reactivex.internal.util.AtomicThrowable r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.addThrowable(r2)
            if (r0 == 0) goto L19
            int r2 = r3.getAndIncrement()
            if (r2 != 0) goto L1c
            java.lang.Throwable r2 = r4.terminate()
            r1.onError(r2)
            goto L1c
        L19:
            io.reactivex.plugins.RxJavaPlugins.onError(r2)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.onError(io.reactivex.Observer, java.lang.Throwable, java.util.concurrent.atomic.AtomicInteger, io.reactivex.internal.util.AtomicThrowable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void onComplete(io.reactivex.Observer<?> r1, java.util.concurrent.atomic.AtomicInteger r2, io.reactivex.internal.util.AtomicThrowable r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getAndIncrement()
            if (r2 != 0) goto L18
            java.lang.Throwable r2 = r3.terminate()
            if (r2 == 0) goto L15
            r1.onError(r2)
            goto L18
        L15:
            r1.onComplete()
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.HalfSerializer.onComplete(io.reactivex.Observer, java.util.concurrent.atomic.AtomicInteger, io.reactivex.internal.util.AtomicThrowable):void");
    }
}
