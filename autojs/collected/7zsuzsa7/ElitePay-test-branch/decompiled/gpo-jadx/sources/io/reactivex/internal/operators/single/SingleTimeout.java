package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleTimeout<T> extends Single<T> {
    final SingleSource<? extends T> other;
    final Scheduler scheduler;
    final SingleSource<T> source;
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
    public SingleTimeout(io.reactivex.SingleSource<T> r2, long r3, java.util.concurrent.TimeUnit r5, io.reactivex.Scheduler r6, io.reactivex.SingleSource<? extends T> r7) {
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
            r1.timeout = r3
            r1.unit = r5
            r1.scheduler = r6
            r1.other = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.<init>(io.reactivex.SingleSource, long, java.util.concurrent.TimeUnit, io.reactivex.Scheduler, io.reactivex.SingleSource):void");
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
    protected void subscribeActual(io.reactivex.SingleObserver<? super T> r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r8.onSubscribe(r0)
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>()
            io.reactivex.Scheduler r2 = r7.scheduler
            io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose r3 = new io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose
            r3.<init>(r7, r1, r0, r8)
            long r4 = r7.timeout
            java.util.concurrent.TimeUnit r6 = r7.unit
            io.reactivex.disposables.Disposable r2 = r2.scheduleDirect(r3, r4, r6)
            r0.add(r2)
            io.reactivex.SingleSource<T> r2 = r7.source
            io.reactivex.internal.operators.single.SingleTimeout$TimeoutObserver r3 = new io.reactivex.internal.operators.single.SingleTimeout$TimeoutObserver
            r3.<init>(r7, r1, r0, r8)
            r2.subscribe(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.subscribeActual(io.reactivex.SingleObserver):void");
    }

    final class TimeoutDispose implements Runnable {
        private final AtomicBoolean once;
        final SingleObserver<? super T> s;
        final CompositeDisposable set;
        final /* synthetic */ SingleTimeout this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TimeoutDispose(io.reactivex.internal.operators.single.SingleTimeout r2, java.util.concurrent.atomic.AtomicBoolean r3, io.reactivex.disposables.CompositeDisposable r4, io.reactivex.SingleObserver<? super T> r5) {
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
                r1.once = r3
                r1.set = r4
                r1.s = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose.<init>(io.reactivex.internal.operators.single.SingleTimeout, java.util.concurrent.atomic.AtomicBoolean, io.reactivex.disposables.CompositeDisposable, io.reactivex.SingleObserver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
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
                if (r0 == 0) goto L36
                io.reactivex.internal.operators.single.SingleTimeout r0 = r3.this$0
                io.reactivex.SingleSource<? extends T> r0 = r0.other
                if (r0 == 0) goto L27
                io.reactivex.disposables.CompositeDisposable r0 = r3.set
                r0.clear()
                io.reactivex.internal.operators.single.SingleTimeout r0 = r3.this$0
                io.reactivex.SingleSource<? extends T> r0 = r0.other
                io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose$TimeoutObserver r1 = new io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose$TimeoutObserver
                r1.<init>(r3)
                r0.subscribe(r1)
                goto L36
            L27:
                io.reactivex.disposables.CompositeDisposable r0 = r3.set
                r0.dispose()
                io.reactivex.SingleObserver<? super T> r0 = r3.s
                java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
                r1.<init>()
                r0.onError(r1)
            L36:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose.run():void");
        }

        final class TimeoutObserver implements SingleObserver<T> {
            final /* synthetic */ TimeoutDispose this$1;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            TimeoutObserver(io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.this$1 = r2
                    r1.<init>()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose.TimeoutObserver.<init>(io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // io.reactivex.SingleObserver
            public void onError(java.lang.Throwable r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose r0 = r1.this$1
                    io.reactivex.disposables.CompositeDisposable r0 = r0.set
                    r0.dispose()
                    io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose r0 = r1.this$1
                    io.reactivex.SingleObserver<? super T> r0 = r0.s
                    r0.onError(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose.TimeoutObserver.onError(java.lang.Throwable):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // io.reactivex.SingleObserver
            public void onSubscribe(io.reactivex.disposables.Disposable r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose r0 = r1.this$1
                    io.reactivex.disposables.CompositeDisposable r0 = r0.set
                    r0.add(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose.TimeoutObserver.onSubscribe(io.reactivex.disposables.Disposable):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // io.reactivex.SingleObserver
            public void onSuccess(T r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose r0 = r1.this$1
                    io.reactivex.disposables.CompositeDisposable r0 = r0.set
                    r0.dispose()
                    io.reactivex.internal.operators.single.SingleTimeout$TimeoutDispose r0 = r1.this$1
                    io.reactivex.SingleObserver<? super T> r0 = r0.s
                    r0.onSuccess(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutDispose.TimeoutObserver.onSuccess(java.lang.Object):void");
            }
        }
    }

    final class TimeoutObserver implements SingleObserver<T> {
        private final AtomicBoolean once;
        private final SingleObserver<? super T> s;
        private final CompositeDisposable set;
        final /* synthetic */ SingleTimeout this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TimeoutObserver(io.reactivex.internal.operators.single.SingleTimeout r2, java.util.concurrent.atomic.AtomicBoolean r3, io.reactivex.disposables.CompositeDisposable r4, io.reactivex.SingleObserver<? super T> r5) {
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
                r1.once = r3
                r1.set = r4
                r1.s = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutObserver.<init>(io.reactivex.internal.operators.single.SingleTimeout, java.util.concurrent.atomic.AtomicBoolean, io.reactivex.disposables.CompositeDisposable, io.reactivex.SingleObserver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.SingleObserver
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
                if (r0 == 0) goto L19
                io.reactivex.disposables.CompositeDisposable r0 = r3.set
                r0.dispose()
                io.reactivex.SingleObserver<? super T> r0 = r3.s
                r0.onError(r4)
            L19:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutObserver.onError(java.lang.Throwable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.SingleObserver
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutObserver.onSubscribe(io.reactivex.disposables.Disposable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.SingleObserver
        public void onSuccess(T r4) {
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
                io.reactivex.SingleObserver<? super T> r0 = r3.s
                r0.onSuccess(r4)
            L19:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleTimeout.TimeoutObserver.onSuccess(java.lang.Object):void");
        }
    }
}
