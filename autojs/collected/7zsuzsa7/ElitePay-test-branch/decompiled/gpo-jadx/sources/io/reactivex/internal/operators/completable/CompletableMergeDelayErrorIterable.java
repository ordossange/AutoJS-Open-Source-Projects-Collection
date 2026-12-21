package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletableMergeDelayErrorIterable extends Completable {
    final Iterable<? extends CompletableSource> sources;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CompletableMergeDelayErrorIterable(java.lang.Iterable<? extends io.reactivex.CompletableSource> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.sources = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableMergeDelayErrorIterable.<init>(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Completable
    public void subscribeActual(io.reactivex.CompletableObserver r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r7.onSubscribe(r0)
            java.lang.Iterable<? extends io.reactivex.CompletableSource> r1 = r6.sources     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = "The source iterator returned is null"
            java.lang.Object r1 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r1, r2)     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r1 = (java.util.Iterator) r1     // Catch: java.lang.Throwable -> L7d
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r3 = 1
            r2.<init>(r3)
            io.reactivex.internal.util.AtomicThrowable r3 = new io.reactivex.internal.util.AtomicThrowable
            r3.<init>()
        L26:
            boolean r4 = r0.isDisposed()
            if (r4 == 0) goto L2d
            return
        L2d:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L62
            if (r4 != 0) goto L34
            goto L69
        L34:
            boolean r4 = r0.isDisposed()
            if (r4 == 0) goto L3b
            return
        L3b:
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r5 = "The iterator returned a null CompletableSource"
            java.lang.Object r4 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r4, r5)     // Catch: java.lang.Throwable -> L5a
            io.reactivex.CompletableSource r4 = (io.reactivex.CompletableSource) r4     // Catch: java.lang.Throwable -> L5a
            boolean r5 = r0.isDisposed()
            if (r5 == 0) goto L4e
            return
        L4e:
            r2.getAndIncrement()
            io.reactivex.internal.operators.completable.CompletableMergeDelayErrorArray$MergeInnerCompletableObserver r5 = new io.reactivex.internal.operators.completable.CompletableMergeDelayErrorArray$MergeInnerCompletableObserver
            r5.<init>(r7, r0, r3, r2)
            r4.subscribe(r5)
            goto L26
        L5a:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            r3.addThrowable(r0)
            goto L69
        L62:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            r3.addThrowable(r0)
        L69:
            int r0 = r2.decrementAndGet()
            if (r0 != 0) goto L7c
            java.lang.Throwable r0 = r3.terminate()
            if (r0 != 0) goto L79
            r7.onComplete()
            goto L7c
        L79:
            r7.onError(r0)
        L7c:
            return
        L7d:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            r7.onError(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableMergeDelayErrorIterable.subscribeActual(io.reactivex.CompletableObserver):void");
    }
}
