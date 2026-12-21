package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes2.dex */
final class BackgroundPoster implements Runnable, Poster {
    private final EventBus eventBus;
    private volatile boolean executorRunning;
    private final PendingPostQueue queue;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BackgroundPoster(org.greenrobot.eventbus.EventBus r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.eventBus = r2
            org.greenrobot.eventbus.PendingPostQueue r2 = new org.greenrobot.eventbus.PendingPostQueue
            r2.<init>()
            r1.queue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.BackgroundPoster.<init>(org.greenrobot.eventbus.EventBus):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(org.greenrobot.eventbus.Subscription r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.PendingPost r2 = org.greenrobot.eventbus.PendingPost.obtainPendingPost(r2, r3)
            monitor-enter(r1)
            org.greenrobot.eventbus.PendingPostQueue r3 = r1.queue     // Catch: java.lang.Throwable -> L21
            r3.enqueue(r2)     // Catch: java.lang.Throwable -> L21
            boolean r2 = r1.executorRunning     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto L1f
            r2 = 1
            r1.executorRunning = r2     // Catch: java.lang.Throwable -> L21
            org.greenrobot.eventbus.EventBus r2 = r1.eventBus     // Catch: java.lang.Throwable -> L21
            java.util.concurrent.ExecutorService r2 = r2.getExecutorService()     // Catch: java.lang.Throwable -> L21
            r2.execute(r1)     // Catch: java.lang.Throwable -> L21
        L1f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            return
        L21:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.BackgroundPoster.enqueue(org.greenrobot.eventbus.Subscription, java.lang.Object):void");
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
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            org.greenrobot.eventbus.PendingPostQueue r1 = r6.queue     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L2c
            r2 = 1000(0x3e8, float:1.401E-42)
            org.greenrobot.eventbus.PendingPost r1 = r1.poll(r2)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L2c
            if (r1 != 0) goto L24
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L2c
            org.greenrobot.eventbus.PendingPostQueue r1 = r6.queue     // Catch: java.lang.Throwable -> L21
            org.greenrobot.eventbus.PendingPost r1 = r1.poll()     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L1f
            r6.executorRunning = r0     // Catch: java.lang.Throwable -> L21
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            r6.executorRunning = r0
            return
        L1f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            goto L24
        L21:
            r1 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            throw r1     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L2c
        L24:
            org.greenrobot.eventbus.EventBus r2 = r6.eventBus     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L2c
            r2.invokeSubscriber(r1)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L2c
            goto L5
        L2a:
            r1 = move-exception
            goto L56
        L2c:
            r1 = move-exception
            org.greenrobot.eventbus.EventBus r2 = r6.eventBus     // Catch: java.lang.Throwable -> L2a
            org.greenrobot.eventbus.Logger r2 = r2.getLogger()     // Catch: java.lang.Throwable -> L2a
            java.util.logging.Level r3 = java.util.logging.Level.WARNING     // Catch: java.lang.Throwable -> L2a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2a
            r4.<init>()     // Catch: java.lang.Throwable -> L2a
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Throwable -> L2a
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r5 = " was interruppted"
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L2a
            r2.log(r3, r4, r1)     // Catch: java.lang.Throwable -> L2a
            r6.executorRunning = r0
            return
        L56:
            r6.executorRunning = r0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.BackgroundPoster.run():void");
    }
}
