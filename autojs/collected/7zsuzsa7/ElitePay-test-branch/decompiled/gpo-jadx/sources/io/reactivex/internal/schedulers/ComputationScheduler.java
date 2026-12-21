package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ComputationScheduler extends Scheduler {
    private static final String KEY_COMPUTATION_PRIORITY = "rx2.computation-priority";
    static final String KEY_MAX_THREADS = "rx2.computation-threads";
    static final int MAX_THREADS;
    static final FixedSchedulerPool NONE;
    static final PoolWorker SHUTDOWN_WORKER;
    static final RxThreadFactory THREAD_FACTORY;
    private static final String THREAD_NAME_PREFIX = "RxComputationThreadPool";
    final AtomicReference<FixedSchedulerPool> pool;
    final ThreadFactory threadFactory;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int cap(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 <= 0) goto Lb
            if (r2 <= r1) goto La
            goto Lb
        La:
            r1 = r2
        Lb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.cap(int, int):int");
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
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            java.lang.String r1 = "rx2.computation-threads"
            r2 = 0
            java.lang.Integer r1 = java.lang.Integer.getInteger(r1, r2)
            int r1 = r1.intValue()
            int r0 = cap(r0, r1)
            io.reactivex.internal.schedulers.ComputationScheduler.MAX_THREADS = r0
            io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r0 = new io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker
            io.reactivex.internal.schedulers.RxThreadFactory r1 = new io.reactivex.internal.schedulers.RxThreadFactory
            java.lang.String r3 = "RxComputationShutdown"
            r1.<init>(r3)
            r0.<init>(r1)
            io.reactivex.internal.schedulers.ComputationScheduler.SHUTDOWN_WORKER = r0
            r0.dispose()
            java.lang.String r0 = "rx2.computation-priority"
            r1 = 5
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            r1 = 10
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            io.reactivex.internal.schedulers.RxThreadFactory r3 = new io.reactivex.internal.schedulers.RxThreadFactory
            java.lang.String r4 = "RxComputationThreadPool"
            r3.<init>(r4, r0, r1)
            io.reactivex.internal.schedulers.ComputationScheduler.THREAD_FACTORY = r3
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r0 = new io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool
            r0.<init>(r2, r3)
            io.reactivex.internal.schedulers.ComputationScheduler.NONE = r0
            r0.shutdown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.<clinit>():void");
    }

    static final class FixedSchedulerPool {
        final int cores;
        final PoolWorker[] eventLoops;
        long n;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FixedSchedulerPool(int r4, java.util.concurrent.ThreadFactory r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                r3.cores = r4
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker[] r0 = new io.reactivex.internal.schedulers.ComputationScheduler.PoolWorker[r4]
                r3.eventLoops = r0
                r0 = 0
            Lf:
                if (r0 >= r4) goto L1d
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker[] r1 = r3.eventLoops
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r2 = new io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker
                r2.<init>(r5)
                r1[r0] = r2
                int r0 = r0 + 1
                goto Lf
            L1d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool.<init>(int, java.util.concurrent.ThreadFactory):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public io.reactivex.internal.schedulers.ComputationScheduler.PoolWorker getEventLoop() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.cores
                if (r0 != 0) goto Lc
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r0 = io.reactivex.internal.schedulers.ComputationScheduler.SHUTDOWN_WORKER
                return r0
            Lc:
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker[] r1 = r6.eventLoops
                long r2 = r6.n
                r4 = 1
                long r4 = r4 + r2
                r6.n = r4
                long r4 = (long) r0
                long r2 = r2 % r4
                int r0 = (int) r2
                r0 = r1[r0]
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool.getEventLoop():io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void shutdown() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker[] r0 = r4.eventLoops
                int r1 = r0.length
                r2 = 0
            L9:
                if (r2 >= r1) goto L13
                r3 = r0[r2]
                r3.dispose()
                int r2 = r2 + 1
                goto L9
            L13:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool.shutdown():void");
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
    public ComputationScheduler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.schedulers.RxThreadFactory r0 = io.reactivex.internal.schedulers.ComputationScheduler.THREAD_FACTORY
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ComputationScheduler(java.util.concurrent.ThreadFactory r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.threadFactory = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r0 = io.reactivex.internal.schedulers.ComputationScheduler.NONE
            r2.<init>(r0)
            r1.pool = r2
            r1.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.<init>(java.util.concurrent.ThreadFactory):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.schedulers.ComputationScheduler$EventLoopWorker r0 = new io.reactivex.internal.schedulers.ComputationScheduler$EventLoopWorker
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool> r1 = r2.pool
            java.lang.Object r1 = r1.get()
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r1 = (io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool) r1
            io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r1 = r1.getEventLoop()
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.createWorker():io.reactivex.Scheduler$Worker");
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
    public io.reactivex.disposables.Disposable scheduleDirect(java.lang.Runnable r2, long r3, java.util.concurrent.TimeUnit r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool> r0 = r1.pool
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r0 = (io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool) r0
            io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r0 = r0.getEventLoop()
            io.reactivex.disposables.Disposable r2 = r0.scheduleDirect(r2, r3, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.scheduleDirect(java.lang.Runnable, long, java.util.concurrent.TimeUnit):io.reactivex.disposables.Disposable");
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
    public io.reactivex.disposables.Disposable schedulePeriodicallyDirect(java.lang.Runnable r9, long r10, long r12, java.util.concurrent.TimeUnit r14) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool> r0 = r8.pool
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r0 = (io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool) r0
            io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r1 = r0.getEventLoop()
            r2 = r9
            r3 = r10
            r5 = r12
            r7 = r14
            io.reactivex.disposables.Disposable r9 = r1.schedulePeriodicallyDirect(r2, r3, r5, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.schedulePeriodicallyDirect(java.lang.Runnable, long, long, java.util.concurrent.TimeUnit):io.reactivex.disposables.Disposable");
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
    public void start() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r0 = new io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool
            int r1 = io.reactivex.internal.schedulers.ComputationScheduler.MAX_THREADS
            java.util.concurrent.ThreadFactory r2 = r3.threadFactory
            r0.<init>(r1, r2)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool> r1 = r3.pool
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r2 = io.reactivex.internal.schedulers.ComputationScheduler.NONE
            boolean r1 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r1, r2, r0)
            if (r1 != 0) goto L1b
            r0.shutdown()
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.start():void");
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
    public void shutdown() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool> r0 = r3.pool
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r0 = (io.reactivex.internal.schedulers.ComputationScheduler.FixedSchedulerPool) r0
            io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool r1 = io.reactivex.internal.schedulers.ComputationScheduler.NONE
            if (r0 != r1) goto L12
            return
        L12:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.schedulers.ComputationScheduler$FixedSchedulerPool> r2 = r3.pool
            boolean r1 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
            if (r1 == 0) goto L5
            r0.shutdown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.shutdown():void");
    }

    static final class EventLoopWorker extends Scheduler.Worker {
        private final ListCompositeDisposable both;
        volatile boolean disposed;
        private final PoolWorker poolWorker;
        private final ListCompositeDisposable serial;
        private final CompositeDisposable timed;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EventLoopWorker(io.reactivex.internal.schedulers.ComputationScheduler.PoolWorker r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                r2.poolWorker = r3
                io.reactivex.internal.disposables.ListCompositeDisposable r3 = new io.reactivex.internal.disposables.ListCompositeDisposable
                r3.<init>()
                r2.serial = r3
                io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
                r0.<init>()
                r2.timed = r0
                io.reactivex.internal.disposables.ListCompositeDisposable r1 = new io.reactivex.internal.disposables.ListCompositeDisposable
                r1.<init>()
                r2.both = r1
                r1.add(r3)
                r1.add(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.EventLoopWorker.<init>(io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker):void");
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
                boolean r0 = r1.disposed
                if (r0 != 0) goto L11
                r0 = 1
                r1.disposed = r0
                io.reactivex.internal.disposables.ListCompositeDisposable r0 = r1.both
                r0.dispose()
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.EventLoopWorker.dispose():void");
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.EventLoopWorker.isDisposed():boolean");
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
        public io.reactivex.disposables.Disposable schedule(java.lang.Runnable r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r6.disposed
                if (r0 == 0) goto Lc
                io.reactivex.internal.disposables.EmptyDisposable r7 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE
                return r7
            Lc:
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r0 = r6.poolWorker
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
                io.reactivex.internal.disposables.ListCompositeDisposable r5 = r6.serial
                r2 = 0
                r1 = r7
                io.reactivex.internal.schedulers.ScheduledRunnable r7 = r0.scheduleActual(r1, r2, r4, r5)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.EventLoopWorker.schedule(java.lang.Runnable):io.reactivex.disposables.Disposable");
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
        public io.reactivex.disposables.Disposable schedule(java.lang.Runnable r7, long r8, java.util.concurrent.TimeUnit r10) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r6.disposed
                if (r0 == 0) goto Lc
                io.reactivex.internal.disposables.EmptyDisposable r7 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE
                return r7
            Lc:
                io.reactivex.internal.schedulers.ComputationScheduler$PoolWorker r0 = r6.poolWorker
                io.reactivex.disposables.CompositeDisposable r5 = r6.timed
                r1 = r7
                r2 = r8
                r4 = r10
                io.reactivex.internal.schedulers.ScheduledRunnable r7 = r0.scheduleActual(r1, r2, r4, r5)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.EventLoopWorker.schedule(java.lang.Runnable, long, java.util.concurrent.TimeUnit):io.reactivex.disposables.Disposable");
        }
    }

    static final class PoolWorker extends NewThreadWorker {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PoolWorker(java.util.concurrent.ThreadFactory r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ComputationScheduler.PoolWorker.<init>(java.util.concurrent.ThreadFactory):void");
        }
    }
}
