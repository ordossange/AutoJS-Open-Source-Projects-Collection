package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableOperator;

/* JADX INFO: loaded from: classes2.dex */
public final class ObservableLift<R, T> extends AbstractObservableWithUpstream<T, R> {
    final ObservableOperator<? extends R, ? super T> operator;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ObservableLift(io.reactivex.ObservableSource<T> r2, io.reactivex.ObservableOperator<? extends R, ? super T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.operator = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableLift.<init>(io.reactivex.ObservableSource, io.reactivex.ObservableOperator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observable
    public void subscribeActual(io.reactivex.Observer<? super R> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Operator "
            io.reactivex.ObservableOperator<? extends R, ? super T> r1 = r2.operator     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            io.reactivex.Observer r3 = r1.apply(r3)     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            io.reactivex.ObservableOperator<? extends R, ? super T> r0 = r2.operator     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            java.lang.String r1 = " returned a null Observer"
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            java.lang.Object r3 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r3, r0)     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            io.reactivex.Observer r3 = (io.reactivex.Observer) r3     // Catch: java.lang.Throwable -> L2e java.lang.NullPointerException -> L40
            io.reactivex.ObservableSource<T> r0 = r2.source
            r0.subscribe(r3)
            return
        L2e:
            r3 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r3)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Actually not, but can't throw other exceptions due to RS"
            r0.<init>(r1)
            r0.initCause(r3)
            throw r0
        L40:
            r3 = move-exception
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableLift.subscribeActual(io.reactivex.Observer):void");
    }
}
