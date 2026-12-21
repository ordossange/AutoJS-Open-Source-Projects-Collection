package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleZipIterable<T, R> extends Single<R> {
    final Iterable<? extends SingleSource<? extends T>> sources;
    final Function<? super Object[], ? extends R> zipper;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SingleZipIterable(java.lang.Iterable<? extends io.reactivex.SingleSource<? extends T>> r2, io.reactivex.functions.Function<? super java.lang.Object[], ? extends R> r3) {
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
            r1.zipper = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleZipIterable.<init>(java.lang.Iterable, io.reactivex.functions.Function):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Single
    protected void subscribeActual(io.reactivex.SingleObserver<? super R> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            io.reactivex.SingleSource[] r0 = new io.reactivex.SingleSource[r0]
            java.lang.Iterable<? extends io.reactivex.SingleSource<? extends T>> r1 = r6.sources     // Catch: java.lang.Throwable -> L7a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L7a
            r2 = 0
            r3 = r2
        L11:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L7a
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L7a
            io.reactivex.SingleSource r4 = (io.reactivex.SingleSource) r4     // Catch: java.lang.Throwable -> L7a
            if (r4 != 0) goto L2a
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = "One of the sources is null"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L7a
            io.reactivex.internal.disposables.EmptyDisposable.error(r0, r7)     // Catch: java.lang.Throwable -> L7a
            return
        L2a:
            int r5 = r0.length     // Catch: java.lang.Throwable -> L7a
            if (r3 != r5) goto L36
            int r5 = r3 >> 2
            int r5 = r5 + r3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r5)     // Catch: java.lang.Throwable -> L7a
            io.reactivex.SingleSource[] r0 = (io.reactivex.SingleSource[]) r0     // Catch: java.lang.Throwable -> L7a
        L36:
            int r5 = r3 + 1
            r0[r3] = r4     // Catch: java.lang.Throwable -> L7a
            r3 = r5
            goto L11
        L3c:
            if (r3 != 0) goto L47
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            io.reactivex.internal.disposables.EmptyDisposable.error(r0, r7)
            return
        L47:
            r1 = 1
            if (r3 != r1) goto L5a
            r0 = r0[r2]
            io.reactivex.internal.operators.single.SingleMap$MapSingleObserver r1 = new io.reactivex.internal.operators.single.SingleMap$MapSingleObserver
            io.reactivex.internal.operators.single.SingleZipIterable$SingletonArrayFunc r2 = new io.reactivex.internal.operators.single.SingleZipIterable$SingletonArrayFunc
            r2.<init>(r6)
            r1.<init>(r7, r2)
            r0.subscribe(r1)
            return
        L5a:
            io.reactivex.internal.operators.single.SingleZipArray$ZipCoordinator r1 = new io.reactivex.internal.operators.single.SingleZipArray$ZipCoordinator
            io.reactivex.functions.Function<? super java.lang.Object[], ? extends R> r4 = r6.zipper
            r1.<init>(r7, r3, r4)
            r7.onSubscribe(r1)
        L64:
            if (r2 >= r3) goto L79
            boolean r7 = r1.isDisposed()
            if (r7 == 0) goto L6d
            return
        L6d:
            r7 = r0[r2]
            io.reactivex.internal.operators.single.SingleZipArray$ZipSingleObserver<T>[] r4 = r1.observers
            r4 = r4[r2]
            r7.subscribe(r4)
            int r2 = r2 + 1
            goto L64
        L79:
            return
        L7a:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            io.reactivex.internal.disposables.EmptyDisposable.error(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleZipIterable.subscribeActual(io.reactivex.SingleObserver):void");
    }

    final class SingletonArrayFunc implements Function<T, R> {
        final /* synthetic */ SingleZipIterable this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SingletonArrayFunc(io.reactivex.internal.operators.single.SingleZipIterable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleZipIterable.SingletonArrayFunc.<init>(io.reactivex.internal.operators.single.SingleZipIterable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.functions.Function
        public R apply(T r2) throws java.lang.Exception {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.single.SingleZipIterable r0 = r1.this$0
                io.reactivex.functions.Function<? super java.lang.Object[], ? extends R> r0 = r0.zipper
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                java.lang.Object r2 = r0.apply(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleZipIterable.SingletonArrayFunc.apply(java.lang.Object):java.lang.Object");
        }
    }
}
