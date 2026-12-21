package com.trello.rxlifecycle2;

/* JADX INFO: loaded from: classes2.dex */
public class RxLifecycle {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private RxLifecycle() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "No instances"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.RxLifecycle.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @javax.annotation.Nonnull
    @javax.annotation.CheckReturnValue
    public static <T, R> com.trello.rxlifecycle2.LifecycleTransformer<T> bindUntilEvent(@javax.annotation.Nonnull io.reactivex.Observable<R> r1, @javax.annotation.Nonnull R r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "lifecycle == null"
            com.trello.rxlifecycle2.internal.Preconditions.checkNotNull(r1, r0)
            java.lang.String r0 = "event == null"
            com.trello.rxlifecycle2.internal.Preconditions.checkNotNull(r2, r0)
            io.reactivex.Observable r1 = takeUntilEvent(r1, r2)
            com.trello.rxlifecycle2.LifecycleTransformer r1 = bind(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.RxLifecycle.bindUntilEvent(io.reactivex.Observable, java.lang.Object):com.trello.rxlifecycle2.LifecycleTransformer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <R> io.reactivex.Observable<R> takeUntilEvent(io.reactivex.Observable<R> r1, R r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.trello.rxlifecycle2.RxLifecycle$1 r0 = new com.trello.rxlifecycle2.RxLifecycle$1
            r0.<init>(r2)
            io.reactivex.Observable r1 = r1.filter(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.RxLifecycle.takeUntilEvent(io.reactivex.Observable, java.lang.Object):io.reactivex.Observable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @javax.annotation.Nonnull
    @javax.annotation.CheckReturnValue
    public static <T, R> com.trello.rxlifecycle2.LifecycleTransformer<T> bind(@javax.annotation.Nonnull io.reactivex.Observable<R> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.trello.rxlifecycle2.LifecycleTransformer r0 = new com.trello.rxlifecycle2.LifecycleTransformer
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.RxLifecycle.bind(io.reactivex.Observable):com.trello.rxlifecycle2.LifecycleTransformer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @javax.annotation.Nonnull
    @javax.annotation.CheckReturnValue
    public static <T, R> com.trello.rxlifecycle2.LifecycleTransformer<T> bind(@javax.annotation.Nonnull io.reactivex.Observable<R> r1, @javax.annotation.Nonnull io.reactivex.functions.Function<R, R> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "lifecycle == null"
            com.trello.rxlifecycle2.internal.Preconditions.checkNotNull(r1, r0)
            java.lang.String r0 = "correspondingEvents == null"
            com.trello.rxlifecycle2.internal.Preconditions.checkNotNull(r2, r0)
            io.reactivex.Observable r1 = r1.share()
            io.reactivex.Observable r1 = takeUntilCorrespondingEvent(r1, r2)
            com.trello.rxlifecycle2.LifecycleTransformer r1 = bind(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.RxLifecycle.bind(io.reactivex.Observable, io.reactivex.functions.Function):com.trello.rxlifecycle2.LifecycleTransformer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <R> io.reactivex.Observable<java.lang.Boolean> takeUntilCorrespondingEvent(io.reactivex.Observable<R> r3, io.reactivex.functions.Function<R, R> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            io.reactivex.Observable r2 = r3.take(r0)
            io.reactivex.Observable r4 = r2.map(r4)
            io.reactivex.Observable r3 = r3.skip(r0)
            com.trello.rxlifecycle2.RxLifecycle$2 r0 = new com.trello.rxlifecycle2.RxLifecycle$2
            r0.<init>()
            io.reactivex.Observable r3 = io.reactivex.Observable.combineLatest(r4, r3, r0)
            io.reactivex.functions.Function<java.lang.Throwable, java.lang.Boolean> r4 = com.trello.rxlifecycle2.Functions.RESUME_FUNCTION
            io.reactivex.Observable r3 = r3.onErrorReturn(r4)
            io.reactivex.functions.Predicate<java.lang.Boolean> r4 = com.trello.rxlifecycle2.Functions.SHOULD_COMPLETE
            io.reactivex.Observable r3 = r3.filter(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.RxLifecycle.takeUntilCorrespondingEvent(io.reactivex.Observable, io.reactivex.functions.Function):io.reactivex.Observable");
    }
}
