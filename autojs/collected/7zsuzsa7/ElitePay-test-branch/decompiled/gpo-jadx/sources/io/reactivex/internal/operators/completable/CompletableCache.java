package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletableCache extends Completable implements CompletableObserver {
    static final InnerCompletableCache[] EMPTY;
    static final InnerCompletableCache[] TERMINATED;
    Throwable error;
    final AtomicReference<InnerCompletableCache[]> observers;
    final AtomicBoolean once;
    final CompletableSource source;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.onSubscribe(io.reactivex.disposables.Disposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r1 = new io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[r0]
            io.reactivex.internal.operators.completable.CompletableCache.EMPTY = r1
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r0 = new io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[r0]
            io.reactivex.internal.operators.completable.CompletableCache.TERMINATED = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CompletableCache(io.reactivex.CompletableSource r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.source = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r0 = io.reactivex.internal.operators.completable.CompletableCache.EMPTY
            r2.<init>(r0)
            r1.observers = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r2.<init>()
            r1.once = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.<init>(io.reactivex.CompletableSource):void");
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
    protected void subscribeActual(io.reactivex.CompletableObserver r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache r0 = new io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache
            r0.<init>(r2, r3)
            r3.onSubscribe(r0)
            boolean r1 = r2.add(r0)
            if (r1 == 0) goto L2c
            boolean r3 = r0.isDisposed()
            if (r3 == 0) goto L1c
            r2.remove(r0)
        L1c:
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.once
            r0 = 0
            r1 = 1
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L37
            io.reactivex.CompletableSource r3 = r2.source
            r3.subscribe(r2)
            goto L37
        L2c:
            java.lang.Throwable r0 = r2.error
            if (r0 == 0) goto L34
            r3.onError(r0)
            goto L37
        L34:
            r3.onComplete()
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.subscribeActual(io.reactivex.CompletableObserver):void");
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
    public void onError(java.lang.Throwable r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.error = r6
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[]> r0 = r5.observers
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r1 = io.reactivex.internal.operators.completable.CompletableCache.TERMINATED
            java.lang.Object r0 = r0.getAndSet(r1)
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r0 = (io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[]) r0
            int r1 = r0.length
            r2 = 0
        L13:
            if (r2 >= r1) goto L25
            r3 = r0[r2]
            boolean r4 = r3.get()
            if (r4 != 0) goto L22
            io.reactivex.CompletableObserver r3 = r3.actual
            r3.onError(r6)
        L22:
            int r2 = r2 + 1
            goto L13
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.onError(java.lang.Throwable):void");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[]> r0 = r5.observers
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r1 = io.reactivex.internal.operators.completable.CompletableCache.TERMINATED
            java.lang.Object r0 = r0.getAndSet(r1)
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r0 = (io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[]) r0
            int r1 = r0.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L23
            r3 = r0[r2]
            boolean r4 = r3.get()
            if (r4 != 0) goto L20
            io.reactivex.CompletableObserver r3 = r3.actual
            r3.onComplete()
        L20:
            int r2 = r2 + 1
            goto L11
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean add(io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[]> r0 = r4.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r0 = (io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[]) r0
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r1 = io.reactivex.internal.operators.completable.CompletableCache.TERMINATED
            r2 = 0
            if (r0 != r1) goto L13
            return r2
        L13:
            int r1 = r0.length
            int r3 = r1 + 1
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r3 = new io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[r3]
            java.lang.System.arraycopy(r0, r2, r3, r2, r1)
            r3[r1] = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[]> r1 = r4.observers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r3)
            if (r0 == 0) goto L5
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.add(io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void remove(io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[]> r0 = r6.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r0 = (io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[]) r0
            int r1 = r0.length
            if (r1 != 0) goto L11
            return
        L11:
            r2 = 0
            r3 = r2
        L13:
            if (r3 >= r1) goto L1d
            r4 = r0[r3]
            if (r4 != r7) goto L1a
            goto L1e
        L1a:
            int r3 = r3 + 1
            goto L13
        L1d:
            r3 = -1
        L1e:
            if (r3 >= 0) goto L21
            return
        L21:
            r4 = 1
            if (r1 != r4) goto L27
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r1 = io.reactivex.internal.operators.completable.CompletableCache.EMPTY
            goto L36
        L27:
            int r5 = r1 + (-1)
            io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[] r5 = new io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache[r5]
            java.lang.System.arraycopy(r0, r2, r5, r2, r3)
            int r2 = r3 + 1
            int r1 = r1 - r3
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r2, r5, r3, r1)
            r1 = r5
        L36:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache[]> r2 = r6.observers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
            if (r0 == 0) goto L5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.remove(io.reactivex.internal.operators.completable.CompletableCache$InnerCompletableCache):void");
    }

    final class InnerCompletableCache extends AtomicBoolean implements Disposable {
        private static final long serialVersionUID = 8943152917179642732L;
        final CompletableObserver actual;
        final /* synthetic */ CompletableCache this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        InnerCompletableCache(io.reactivex.internal.operators.completable.CompletableCache r2, io.reactivex.CompletableObserver r3) {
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
                r1.actual = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache.<init>(io.reactivex.internal.operators.completable.CompletableCache, io.reactivex.CompletableObserver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.get()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache.isDisposed():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1 = 1
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L12
                io.reactivex.internal.operators.completable.CompletableCache r0 = r2.this$0
                r0.remove(r2)
            L12:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.completable.CompletableCache.InnerCompletableCache.dispose():void");
        }
    }
}
