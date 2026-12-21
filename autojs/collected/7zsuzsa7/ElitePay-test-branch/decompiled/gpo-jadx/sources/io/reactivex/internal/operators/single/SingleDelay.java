package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleDelay<T> extends Single<T> {
    final Scheduler scheduler;
    final SingleSource<? extends T> source;
    final long time;
    final TimeUnit unit;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SingleDelay(io.reactivex.SingleSource<? extends T> r2, long r3, java.util.concurrent.TimeUnit r5, io.reactivex.Scheduler r6) {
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
            r1.time = r3
            r1.unit = r5
            r1.scheduler = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.<init>(io.reactivex.SingleSource, long, java.util.concurrent.TimeUnit, io.reactivex.Scheduler):void");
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
    protected void subscribeActual(io.reactivex.SingleObserver<? super T> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.disposables.SequentialDisposable r0 = new io.reactivex.internal.disposables.SequentialDisposable
            r0.<init>()
            r4.onSubscribe(r0)
            io.reactivex.SingleSource<? extends T> r1 = r3.source
            io.reactivex.internal.operators.single.SingleDelay$Delay r2 = new io.reactivex.internal.operators.single.SingleDelay$Delay
            r2.<init>(r3, r0, r4)
            r1.subscribe(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.subscribeActual(io.reactivex.SingleObserver):void");
    }

    final class Delay implements SingleObserver<T> {
        final SingleObserver<? super T> s;
        private final SequentialDisposable sd;
        final /* synthetic */ SingleDelay this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Delay(io.reactivex.internal.operators.single.SingleDelay r2, io.reactivex.internal.disposables.SequentialDisposable r3, io.reactivex.SingleObserver<? super T> r4) {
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
                r1.sd = r3
                r1.s = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.<init>(io.reactivex.internal.operators.single.SingleDelay, io.reactivex.internal.disposables.SequentialDisposable, io.reactivex.SingleObserver):void");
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
                io.reactivex.internal.disposables.SequentialDisposable r0 = r1.sd
                r0.replace(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.onSubscribe(io.reactivex.disposables.Disposable):void");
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
        public void onSuccess(T r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.disposables.SequentialDisposable r0 = r5.sd
                io.reactivex.internal.operators.single.SingleDelay r1 = r5.this$0
                io.reactivex.Scheduler r1 = r1.scheduler
                io.reactivex.internal.operators.single.SingleDelay$Delay$OnSuccess r2 = new io.reactivex.internal.operators.single.SingleDelay$Delay$OnSuccess
                r2.<init>(r5, r6)
                io.reactivex.internal.operators.single.SingleDelay r6 = r5.this$0
                long r3 = r6.time
                io.reactivex.internal.operators.single.SingleDelay r6 = r5.this$0
                java.util.concurrent.TimeUnit r6 = r6.unit
                io.reactivex.disposables.Disposable r6 = r1.scheduleDirect(r2, r3, r6)
                r0.replace(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.onSuccess(java.lang.Object):void");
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
        public void onError(java.lang.Throwable r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.disposables.SequentialDisposable r0 = r5.sd
                io.reactivex.internal.operators.single.SingleDelay r1 = r5.this$0
                io.reactivex.Scheduler r1 = r1.scheduler
                io.reactivex.internal.operators.single.SingleDelay$Delay$OnError r2 = new io.reactivex.internal.operators.single.SingleDelay$Delay$OnError
                r2.<init>(r5, r6)
                io.reactivex.internal.operators.single.SingleDelay r6 = r5.this$0
                java.util.concurrent.TimeUnit r6 = r6.unit
                r3 = 0
                io.reactivex.disposables.Disposable r6 = r1.scheduleDirect(r2, r3, r6)
                r0.replace(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.onError(java.lang.Throwable):void");
        }

        final class OnSuccess implements Runnable {
            final /* synthetic */ Delay this$1;
            private final T value;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            OnSuccess(io.reactivex.internal.operators.single.SingleDelay.Delay r2, T r3) {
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
                    r1.value = r3
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.OnSuccess.<init>(io.reactivex.internal.operators.single.SingleDelay$Delay, java.lang.Object):void");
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
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    io.reactivex.internal.operators.single.SingleDelay$Delay r0 = r2.this$1
                    io.reactivex.SingleObserver<? super T> r0 = r0.s
                    T r1 = r2.value
                    r0.onSuccess(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.OnSuccess.run():void");
            }
        }

        final class OnError implements Runnable {
            private final Throwable e;
            final /* synthetic */ Delay this$1;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            OnError(io.reactivex.internal.operators.single.SingleDelay.Delay r2, java.lang.Throwable r3) {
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
                    r1.e = r3
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.OnError.<init>(io.reactivex.internal.operators.single.SingleDelay$Delay, java.lang.Throwable):void");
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
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    io.reactivex.internal.operators.single.SingleDelay$Delay r0 = r2.this$1
                    io.reactivex.SingleObserver<? super T> r0 = r0.s
                    java.lang.Throwable r1 = r2.e
                    r0.onError(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleDelay.Delay.OnError.run():void");
            }
        }
    }
}
