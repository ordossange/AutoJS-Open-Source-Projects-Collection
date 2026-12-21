package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class TestScheduler extends Scheduler {
    long counter;
    final Queue<TimedRunnable> queue;
    volatile long time;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TestScheduler() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.concurrent.PriorityBlockingQueue r0 = new java.util.concurrent.PriorityBlockingQueue
            r1 = 11
            r0.<init>(r1)
            r2.queue = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.<init>():void");
    }

    static final class TimedRunnable implements Comparable<TimedRunnable> {
        final long count;
        final Runnable run;
        final TestWorker scheduler;
        final long time;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(io.reactivex.schedulers.TestScheduler.TimedRunnable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.schedulers.TestScheduler$TimedRunnable r2 = (io.reactivex.schedulers.TestScheduler.TimedRunnable) r2
                int r2 = r1.compareTo2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TimedRunnable.compareTo(java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TimedRunnable(io.reactivex.schedulers.TestScheduler.TestWorker r2, long r3, java.lang.Runnable r5, long r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.time = r3
                r1.run = r5
                r1.scheduler = r2
                r1.count = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TimedRunnable.<init>(io.reactivex.schedulers.TestScheduler$TestWorker, long, java.lang.Runnable, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.time
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                java.lang.Runnable r1 = r2.run
                java.lang.String r1 = r1.toString()
                java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
                java.lang.String r1 = "TimedRunnable(time = %d, run = %s)"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TimedRunnable.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(io.reactivex.schedulers.TestScheduler.TimedRunnable r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r5.time
                long r2 = r6.time
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto L16
                long r0 = r5.count
                long r2 = r6.count
                int r6 = io.reactivex.internal.functions.ObjectHelper.compare(r0, r2)
                return r6
            L16:
                int r6 = io.reactivex.internal.functions.ObjectHelper.compare(r0, r2)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TimedRunnable.compareTo2(io.reactivex.schedulers.TestScheduler$TimedRunnable):int");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Scheduler
    public long now(java.util.concurrent.TimeUnit r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r3.time
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r4.convert(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.now(java.util.concurrent.TimeUnit):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void advanceTimeBy(long r3, java.util.concurrent.TimeUnit r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.time
            long r3 = r5.toNanos(r3)
            long r0 = r0 + r3
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.NANOSECONDS
            r2.advanceTimeTo(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.advanceTimeBy(long, java.util.concurrent.TimeUnit):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void advanceTimeTo(long r2, java.util.concurrent.TimeUnit r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r2 = r4.toNanos(r2)
            r1.triggerActions(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.advanceTimeTo(long, java.util.concurrent.TimeUnit):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void triggerActions() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.time
            r2.triggerActions(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.triggerActions():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void triggerActions(long r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Queue<io.reactivex.schedulers.TestScheduler$TimedRunnable> r0 = r5.queue
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            java.util.Queue<io.reactivex.schedulers.TestScheduler$TimedRunnable> r0 = r5.queue
            java.lang.Object r0 = r0.peek()
            io.reactivex.schedulers.TestScheduler$TimedRunnable r0 = (io.reactivex.schedulers.TestScheduler.TimedRunnable) r0
            long r1 = r0.time
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 <= 0) goto L1c
            goto L3c
        L1c:
            long r1 = r0.time
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            long r1 = r5.time
            goto L29
        L27:
            long r1 = r0.time
        L29:
            r5.time = r1
            java.util.Queue<io.reactivex.schedulers.TestScheduler$TimedRunnable> r1 = r5.queue
            r1.remove()
            io.reactivex.schedulers.TestScheduler$TestWorker r1 = r0.scheduler
            boolean r1 = r1.disposed
            if (r1 != 0) goto L5
            java.lang.Runnable r0 = r0.run
            r0.run()
            goto L5
        L3c:
            r5.time = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.triggerActions(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Scheduler
    public io.reactivex.Scheduler.Worker createWorker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.schedulers.TestScheduler$TestWorker r0 = new io.reactivex.schedulers.TestScheduler$TestWorker
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.createWorker():io.reactivex.Scheduler$Worker");
    }

    final class TestWorker extends Scheduler.Worker {
        volatile boolean disposed;
        final /* synthetic */ TestScheduler this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TestWorker(io.reactivex.schedulers.TestScheduler r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.<init>(io.reactivex.schedulers.TestScheduler):void");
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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.disposed = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.dispose():void");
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
                boolean r0 = r1.disposed
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.isDisposed():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.Scheduler.Worker
        public io.reactivex.disposables.Disposable schedule(java.lang.Runnable r9, long r10, java.util.concurrent.TimeUnit r12) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r8.disposed
                if (r0 == 0) goto Lc
                io.reactivex.internal.disposables.EmptyDisposable r9 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE
                return r9
            Lc:
                io.reactivex.schedulers.TestScheduler$TimedRunnable r7 = new io.reactivex.schedulers.TestScheduler$TimedRunnable
                io.reactivex.schedulers.TestScheduler r0 = r8.this$0
                long r0 = r0.time
                long r10 = r12.toNanos(r10)
                long r2 = r0 + r10
                io.reactivex.schedulers.TestScheduler r10 = r8.this$0
                long r5 = r10.counter
                r11 = 1
                long r11 = r11 + r5
                r10.counter = r11
                r0 = r7
                r1 = r8
                r4 = r9
                r0.<init>(r1, r2, r4, r5)
                io.reactivex.schedulers.TestScheduler r9 = r8.this$0
                java.util.Queue<io.reactivex.schedulers.TestScheduler$TimedRunnable> r9 = r9.queue
                r9.add(r7)
                io.reactivex.schedulers.TestScheduler$TestWorker$QueueRemove r9 = new io.reactivex.schedulers.TestScheduler$TestWorker$QueueRemove
                r9.<init>(r8, r7)
                io.reactivex.disposables.Disposable r9 = io.reactivex.disposables.Disposables.fromRunnable(r9)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.schedule(java.lang.Runnable, long, java.util.concurrent.TimeUnit):io.reactivex.disposables.Disposable");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.Scheduler.Worker
        public io.reactivex.disposables.Disposable schedule(java.lang.Runnable r9) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r8.disposed
                if (r0 == 0) goto Lc
                io.reactivex.internal.disposables.EmptyDisposable r9 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE
                return r9
            Lc:
                io.reactivex.schedulers.TestScheduler$TimedRunnable r7 = new io.reactivex.schedulers.TestScheduler$TimedRunnable
                io.reactivex.schedulers.TestScheduler r0 = r8.this$0
                long r5 = r0.counter
                r1 = 1
                long r1 = r1 + r5
                r0.counter = r1
                r2 = 0
                r0 = r7
                r1 = r8
                r4 = r9
                r0.<init>(r1, r2, r4, r5)
                io.reactivex.schedulers.TestScheduler r9 = r8.this$0
                java.util.Queue<io.reactivex.schedulers.TestScheduler$TimedRunnable> r9 = r9.queue
                r9.add(r7)
                io.reactivex.schedulers.TestScheduler$TestWorker$QueueRemove r9 = new io.reactivex.schedulers.TestScheduler$TestWorker$QueueRemove
                r9.<init>(r8, r7)
                io.reactivex.disposables.Disposable r9 = io.reactivex.disposables.Disposables.fromRunnable(r9)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.schedule(java.lang.Runnable):io.reactivex.disposables.Disposable");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.Scheduler.Worker
        public long now(java.util.concurrent.TimeUnit r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.schedulers.TestScheduler r0 = r2.this$0
                long r0 = r0.now(r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.now(java.util.concurrent.TimeUnit):long");
        }

        final class QueueRemove implements Runnable {
            final /* synthetic */ TestWorker this$1;
            final TimedRunnable timedAction;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            QueueRemove(io.reactivex.schedulers.TestScheduler.TestWorker r2, io.reactivex.schedulers.TestScheduler.TimedRunnable r3) {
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
                    r1.timedAction = r3
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.QueueRemove.<init>(io.reactivex.schedulers.TestScheduler$TestWorker, io.reactivex.schedulers.TestScheduler$TimedRunnable):void");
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
                    io.reactivex.schedulers.TestScheduler$TestWorker r0 = r2.this$1
                    io.reactivex.schedulers.TestScheduler r0 = r0.this$0
                    java.util.Queue<io.reactivex.schedulers.TestScheduler$TimedRunnable> r0 = r0.queue
                    io.reactivex.schedulers.TestScheduler$TimedRunnable r1 = r2.timedAction
                    r0.remove(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.schedulers.TestScheduler.TestWorker.QueueRemove.run():void");
            }
        }
    }
}
