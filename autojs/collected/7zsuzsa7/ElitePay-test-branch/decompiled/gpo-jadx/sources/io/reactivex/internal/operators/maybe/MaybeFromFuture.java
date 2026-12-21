package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class MaybeFromFuture<T> extends Maybe<T> {
    final Future<? extends T> future;
    final long timeout;
    final TimeUnit unit;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MaybeFromFuture(java.util.concurrent.Future<? extends T> r2, long r3, java.util.concurrent.TimeUnit r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.future = r2
            r1.timeout = r3
            r1.unit = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybeFromFuture.<init>(java.util.concurrent.Future, long, java.util.concurrent.TimeUnit):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Maybe
    protected void subscribeActual(io.reactivex.MaybeObserver<? super T> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.Disposable r0 = io.reactivex.disposables.Disposables.empty()
            r6.onSubscribe(r0)
            boolean r1 = r0.isDisposed()
            if (r1 != 0) goto L5d
            long r1 = r5.timeout     // Catch: java.util.concurrent.TimeoutException -> L39 java.util.concurrent.ExecutionException -> L44 java.lang.InterruptedException -> L53
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L21
            java.util.concurrent.Future<? extends T> r1 = r5.future     // Catch: java.util.concurrent.TimeoutException -> L39 java.util.concurrent.ExecutionException -> L44 java.lang.InterruptedException -> L53
            java.lang.Object r1 = r1.get()     // Catch: java.util.concurrent.TimeoutException -> L39 java.util.concurrent.ExecutionException -> L44 java.lang.InterruptedException -> L53
            goto L29
        L21:
            java.util.concurrent.Future<? extends T> r3 = r5.future     // Catch: java.util.concurrent.TimeoutException -> L39 java.util.concurrent.ExecutionException -> L44 java.lang.InterruptedException -> L53
            java.util.concurrent.TimeUnit r4 = r5.unit     // Catch: java.util.concurrent.TimeoutException -> L39 java.util.concurrent.ExecutionException -> L44 java.lang.InterruptedException -> L53
            java.lang.Object r1 = r3.get(r1, r4)     // Catch: java.util.concurrent.TimeoutException -> L39 java.util.concurrent.ExecutionException -> L44 java.lang.InterruptedException -> L53
        L29:
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L5d
            if (r1 != 0) goto L35
            r6.onComplete()
            goto L5d
        L35:
            r6.onSuccess(r1)
            goto L5d
        L39:
            r1 = move-exception
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L43
            r6.onError(r1)
        L43:
            return
        L44:
            r1 = move-exception
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L52
            java.lang.Throwable r0 = r1.getCause()
            r6.onError(r0)
        L52:
            return
        L53:
            r1 = move-exception
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L5d
            r6.onError(r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybeFromFuture.subscribeActual(io.reactivex.MaybeObserver):void");
    }
}
