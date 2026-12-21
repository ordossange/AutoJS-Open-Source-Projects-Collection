package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableOperator;

/* JADX INFO: loaded from: classes2.dex */
public final class FlowableLift<R, T> extends AbstractFlowableWithUpstream<T, R> {
    final FlowableOperator<? extends R, ? super T> operator;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FlowableLift(io.reactivex.Flowable<T> r2, io.reactivex.FlowableOperator<? extends R, ? super T> r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableLift.<init>(io.reactivex.Flowable, io.reactivex.FlowableOperator):void");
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
    public void subscribeActual(org.reactivestreams.Subscriber<? super R> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Operator "
            io.reactivex.FlowableOperator<? extends R, ? super T> r1 = r2.operator     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            org.reactivestreams.Subscriber r3 = r1.apply(r3)     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            if (r3 == 0) goto L15
            io.reactivex.Flowable<T> r0 = r2.source     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            r0.subscribe(r3)     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            return
        L15:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            io.reactivex.FlowableOperator<? extends R, ? super T> r0 = r2.operator     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            java.lang.String r1 = " returned a null Subscriber"
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
            throw r3     // Catch: java.lang.Throwable -> L30 java.lang.NullPointerException -> L42
        L30:
            r3 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r3)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Actually not, but can't throw other exceptions due to RS"
            r0.<init>(r1)
            r0.initCause(r3)
            throw r0
        L42:
            r3 = move-exception
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableLift.subscribeActual(org.reactivestreams.Subscriber):void");
    }
}
