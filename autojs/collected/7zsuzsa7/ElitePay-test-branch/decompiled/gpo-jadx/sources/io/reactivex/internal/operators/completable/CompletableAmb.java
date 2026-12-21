package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletableAmb extends Completable {
    private final CompletableSource[] sources;
    private final Iterable<? extends CompletableSource> sourcesIterable;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CompletableAmb(io.reactivex.CompletableSource[] r2, java.lang.Iterable<? extends io.reactivex.CompletableSource> r3) {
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
            r1.sourcesIterable = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableAmb.<init>(io.reactivex.CompletableSource[], java.lang.Iterable):void");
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
    public void subscribeActual(io.reactivex.CompletableObserver r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.CompletableSource[] r0 = r10.sources
            java.lang.String r1 = "One of the sources is null"
            r2 = 0
            if (r0 != 0) goto L48
            r0 = 8
            io.reactivex.CompletableSource[] r0 = new io.reactivex.CompletableSource[r0]
            java.lang.Iterable<? extends io.reactivex.CompletableSource> r3 = r10.sourcesIterable     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L40
            r4 = r2
        L17:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L49
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L40
            io.reactivex.CompletableSource r5 = (io.reactivex.CompletableSource) r5     // Catch: java.lang.Throwable -> L40
            if (r5 != 0) goto L2e
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L40
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L40
            io.reactivex.internal.disposables.EmptyDisposable.error(r0, r11)     // Catch: java.lang.Throwable -> L40
            return
        L2e:
            int r6 = r0.length     // Catch: java.lang.Throwable -> L40
            if (r4 != r6) goto L3a
            int r6 = r4 >> 2
            int r6 = r6 + r4
            io.reactivex.CompletableSource[] r6 = new io.reactivex.CompletableSource[r6]     // Catch: java.lang.Throwable -> L40
            java.lang.System.arraycopy(r0, r2, r6, r2, r4)     // Catch: java.lang.Throwable -> L40
            r0 = r6
        L3a:
            int r6 = r4 + 1
            r0[r4] = r5     // Catch: java.lang.Throwable -> L40
            r4 = r6
            goto L17
        L40:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            io.reactivex.internal.disposables.EmptyDisposable.error(r0, r11)
            return
        L48:
            int r4 = r0.length
        L49:
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r11.onSubscribe(r3)
            java.util.concurrent.atomic.AtomicBoolean r5 = new java.util.concurrent.atomic.AtomicBoolean
            r5.<init>()
            io.reactivex.internal.operators.completable.CompletableAmb$Amb r6 = new io.reactivex.internal.operators.completable.CompletableAmb$Amb
            r6.<init>(r5, r3, r11)
            r7 = r2
        L5c:
            if (r7 >= r4) goto L86
            r8 = r0[r7]
            boolean r9 = r3.isDisposed()
            if (r9 == 0) goto L67
            return
        L67:
            if (r8 != 0) goto L80
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            r1 = 1
            boolean r1 = r5.compareAndSet(r2, r1)
            if (r1 == 0) goto L7c
            r3.dispose()
            r11.onError(r0)
            goto L7f
        L7c:
            io.reactivex.plugins.RxJavaPlugins.onError(r0)
        L7f:
            return
        L80:
            r8.subscribe(r6)
            int r7 = r7 + 1
            goto L5c
        L86:
            if (r4 != 0) goto L8b
            r11.onComplete()
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableAmb.subscribeActual(io.reactivex.CompletableObserver):void");
    }

    static final class Amb implements CompletableObserver {
        private final AtomicBoolean once;
        private final CompletableObserver s;
        private final CompositeDisposable set;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Amb(java.util.concurrent.atomic.AtomicBoolean r2, io.reactivex.disposables.CompositeDisposable r3, io.reactivex.CompletableObserver r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.once = r2
                r1.set = r3
                r1.s = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableAmb.Amb.<init>(java.util.concurrent.atomic.AtomicBoolean, io.reactivex.disposables.CompositeDisposable, io.reactivex.CompletableObserver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicBoolean r0 = r3.once
                r1 = 0
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                if (r0 == 0) goto L19
                io.reactivex.disposables.CompositeDisposable r0 = r3.set
                r0.dispose()
                io.reactivex.CompletableObserver r0 = r3.s
                r0.onComplete()
            L19:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableAmb.Amb.onComplete():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.CompletableObserver
        public void onError(java.lang.Throwable r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.atomic.AtomicBoolean r0 = r3.once
                r1 = 0
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                if (r0 == 0) goto L1a
                io.reactivex.disposables.CompositeDisposable r0 = r3.set
                r0.dispose()
                io.reactivex.CompletableObserver r0 = r3.s
                r0.onError(r4)
                goto L1d
            L1a:
                io.reactivex.plugins.RxJavaPlugins.onError(r4)
            L1d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableAmb.Amb.onError(java.lang.Throwable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.CompletableObserver
        public void onSubscribe(io.reactivex.disposables.Disposable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.disposables.CompositeDisposable r0 = r1.set
                r0.add(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableAmb.Amb.onSubscribe(io.reactivex.disposables.Disposable):void");
        }
    }
}
