package org.greenrobot.eventbus;

import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public class HandlerPoster extends Handler implements Poster {
    private final EventBus eventBus;
    private boolean handlerActive;
    private final int maxMillisInsideHandleMessage;
    private final PendingPostQueue queue;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HandlerPoster(org.greenrobot.eventbus.EventBus r2, android.os.Looper r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3)
            r1.eventBus = r2
            r1.maxMillisInsideHandleMessage = r4
            org.greenrobot.eventbus.PendingPostQueue r2 = new org.greenrobot.eventbus.PendingPostQueue
            r2.<init>()
            r1.queue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.HandlerPoster.<init>(org.greenrobot.eventbus.EventBus, android.os.Looper, int):void");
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
            org.greenrobot.eventbus.PendingPostQueue r3 = r1.queue     // Catch: java.lang.Throwable -> L2b
            r3.enqueue(r2)     // Catch: java.lang.Throwable -> L2b
            boolean r2 = r1.handlerActive     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L29
            r2 = 1
            r1.handlerActive = r2     // Catch: java.lang.Throwable -> L2b
            android.os.Message r2 = r1.obtainMessage()     // Catch: java.lang.Throwable -> L2b
            boolean r2 = r1.sendMessage(r2)     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L21
            goto L29
        L21:
            org.greenrobot.eventbus.EventBusException r2 = new org.greenrobot.eventbus.EventBusException     // Catch: java.lang.Throwable -> L2b
            java.lang.String r3 = "Could not send handler message"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2b
            throw r2     // Catch: java.lang.Throwable -> L2b
        L29:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            return
        L2b:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.HandlerPoster.enqueue(org.greenrobot.eventbus.Subscription, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler
    public void handleMessage(android.os.Message r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = 0
            long r0 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L4b
        La:
            org.greenrobot.eventbus.PendingPostQueue r2 = r6.queue     // Catch: java.lang.Throwable -> L4b
            org.greenrobot.eventbus.PendingPost r2 = r2.poll()     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L24
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L4b
            org.greenrobot.eventbus.PendingPostQueue r2 = r6.queue     // Catch: java.lang.Throwable -> L21
            org.greenrobot.eventbus.PendingPost r2 = r2.poll()     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto L1f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            r6.handlerActive = r7
            return
        L1f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            goto L24
        L21:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            throw r0     // Catch: java.lang.Throwable -> L4b
        L24:
            org.greenrobot.eventbus.EventBus r3 = r6.eventBus     // Catch: java.lang.Throwable -> L4b
            r3.invokeSubscriber(r2)     // Catch: java.lang.Throwable -> L4b
            long r2 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L4b
            long r2 = r2 - r0
            int r4 = r6.maxMillisInsideHandleMessage     // Catch: java.lang.Throwable -> L4b
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L4b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto La
            android.os.Message r0 = r6.obtainMessage()     // Catch: java.lang.Throwable -> L4b
            boolean r0 = r6.sendMessage(r0)     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L43
            r7 = 1
            r6.handlerActive = r7
            return
        L43:
            org.greenrobot.eventbus.EventBusException r0 = new org.greenrobot.eventbus.EventBusException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "Could not send handler message"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L4b
            throw r0     // Catch: java.lang.Throwable -> L4b
        L4b:
            r0 = move-exception
            r6.handlerActive = r7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.HandlerPoster.handleMessage(android.os.Message):void");
    }
}
