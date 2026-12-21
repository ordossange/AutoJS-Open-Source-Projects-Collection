package io.reactivex.internal.operators.observable;

import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class ObservableDistinctUntilChanged<T, K> extends AbstractObservableWithUpstream<T, T> {
    final BiPredicate<? super K, ? super K> comparer;
    final Function<? super T, K> keySelector;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ObservableDistinctUntilChanged(io.reactivex.ObservableSource<T> r2, io.reactivex.functions.Function<? super T, K> r3, io.reactivex.functions.BiPredicate<? super K, ? super K> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.keySelector = r3
            r1.comparer = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged.<init>(io.reactivex.ObservableSource, io.reactivex.functions.Function, io.reactivex.functions.BiPredicate):void");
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
    protected void subscribeActual(io.reactivex.Observer<? super T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.ObservableSource<T> r0 = r4.source
            io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged$DistinctUntilChangedObserver r1 = new io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged$DistinctUntilChangedObserver
            io.reactivex.functions.Function<? super T, K> r2 = r4.keySelector
            io.reactivex.functions.BiPredicate<? super K, ? super K> r3 = r4.comparer
            r1.<init>(r5, r2, r3)
            r0.subscribe(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged.subscribeActual(io.reactivex.Observer):void");
    }

    static final class DistinctUntilChangedObserver<T, K> extends BasicFuseableObserver<T, T> {
        final BiPredicate<? super K, ? super K> comparer;
        boolean hasValue;
        final Function<? super T, K> keySelector;
        K last;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DistinctUntilChangedObserver(io.reactivex.Observer<? super T> r2, io.reactivex.functions.Function<? super T, K> r3, io.reactivex.functions.BiPredicate<? super K, ? super K> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.keySelector = r3
                r1.comparer = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged.DistinctUntilChangedObserver.<init>(io.reactivex.Observer, io.reactivex.functions.Function, io.reactivex.functions.BiPredicate):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.Observer
        public void onNext(T r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.done
                if (r0 == 0) goto La
                return
            La:
                int r0 = r3.sourceMode
                if (r0 == 0) goto L14
                io.reactivex.Observer<? super R> r0 = r3.actual
                r0.onNext(r4)
                return
            L14:
                io.reactivex.functions.Function<? super T, K> r0 = r3.keySelector     // Catch: java.lang.Throwable -> L36
                java.lang.Object r0 = r0.apply(r4)     // Catch: java.lang.Throwable -> L36
                boolean r1 = r3.hasValue     // Catch: java.lang.Throwable -> L36
                if (r1 == 0) goto L2b
                io.reactivex.functions.BiPredicate<? super K, ? super K> r1 = r3.comparer     // Catch: java.lang.Throwable -> L36
                K r2 = r3.last     // Catch: java.lang.Throwable -> L36
                boolean r1 = r1.test(r2, r0)     // Catch: java.lang.Throwable -> L36
                r3.last = r0     // Catch: java.lang.Throwable -> L36
                if (r1 == 0) goto L30
                return
            L2b:
                r1 = 1
                r3.hasValue = r1     // Catch: java.lang.Throwable -> L36
                r3.last = r0     // Catch: java.lang.Throwable -> L36
            L30:
                io.reactivex.Observer<? super R> r0 = r3.actual
                r0.onNext(r4)
                return
            L36:
                r4 = move-exception
                r3.fail(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged.DistinctUntilChangedObserver.onNext(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.transitiveBoundaryFusion(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged.DistinctUntilChangedObserver.requestFusion(int):int");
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
        public T poll() throws java.lang.Exception {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.fuseable.QueueDisposable<T> r0 = r4.qs
                java.lang.Object r0 = r0.poll()
                if (r0 != 0) goto Lf
                r0 = 0
                return r0
            Lf:
                io.reactivex.functions.Function<? super T, K> r1 = r4.keySelector
                java.lang.Object r1 = r1.apply(r0)
                boolean r2 = r4.hasValue
                if (r2 != 0) goto L1f
                r2 = 1
                r4.hasValue = r2
                r4.last = r1
                return r0
            L1f:
                io.reactivex.functions.BiPredicate<? super K, ? super K> r2 = r4.comparer
                K r3 = r4.last
                boolean r2 = r2.test(r3, r1)
                if (r2 != 0) goto L2c
                r4.last = r1
                return r0
            L2c:
                r4.last = r1
                goto L5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDistinctUntilChanged.DistinctUntilChangedObserver.poll():java.lang.Object");
        }
    }
}
