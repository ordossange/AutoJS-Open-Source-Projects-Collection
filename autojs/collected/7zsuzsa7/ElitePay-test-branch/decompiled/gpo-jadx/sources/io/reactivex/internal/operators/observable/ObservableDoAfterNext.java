package io.reactivex.internal.operators.observable;

import io.reactivex.functions.Consumer;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class ObservableDoAfterNext<T> extends AbstractObservableWithUpstream<T, T> {
    final Consumer<? super T> onAfterNext;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ObservableDoAfterNext(io.reactivex.ObservableSource<T> r2, io.reactivex.functions.Consumer<? super T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.onAfterNext = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDoAfterNext.<init>(io.reactivex.ObservableSource, io.reactivex.functions.Consumer):void");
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
    protected void subscribeActual(io.reactivex.Observer<? super T> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.ObservableSource<T> r0 = r3.source
            io.reactivex.internal.operators.observable.ObservableDoAfterNext$DoAfterObserver r1 = new io.reactivex.internal.operators.observable.ObservableDoAfterNext$DoAfterObserver
            io.reactivex.functions.Consumer<? super T> r2 = r3.onAfterNext
            r1.<init>(r4, r2)
            r0.subscribe(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDoAfterNext.subscribeActual(io.reactivex.Observer):void");
    }

    static final class DoAfterObserver<T> extends BasicFuseableObserver<T, T> {
        final Consumer<? super T> onAfterNext;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DoAfterObserver(io.reactivex.Observer<? super T> r2, io.reactivex.functions.Consumer<? super T> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.onAfterNext = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDoAfterNext.DoAfterObserver.<init>(io.reactivex.Observer, io.reactivex.functions.Consumer):void");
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
        public void onNext(T r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.Observer<? super R> r0 = r1.actual
                r0.onNext(r2)
                int r0 = r1.sourceMode
                if (r0 != 0) goto L18
                io.reactivex.functions.Consumer<? super T> r0 = r1.onAfterNext     // Catch: java.lang.Throwable -> L14
                r0.accept(r2)     // Catch: java.lang.Throwable -> L14
                goto L18
            L14:
                r2 = move-exception
                r1.fail(r2)
            L18:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDoAfterNext.DoAfterObserver.onNext(java.lang.Object):void");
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDoAfterNext.DoAfterObserver.requestFusion(int):int");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.fuseable.QueueDisposable<T> r0 = r2.qs
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L12
                io.reactivex.functions.Consumer<? super T> r1 = r2.onAfterNext
                r1.accept(r0)
            L12:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableDoAfterNext.DoAfterObserver.poll():java.lang.Object");
        }
    }
}
