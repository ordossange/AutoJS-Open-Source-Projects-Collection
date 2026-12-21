package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes2.dex */
final class PendingPostQueue {
    private PendingPost head;
    private PendingPost tail;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    PendingPostQueue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPostQueue.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void enqueue(org.greenrobot.eventbus.PendingPost r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            if (r2 == 0) goto L28
            org.greenrobot.eventbus.PendingPost r0 = r1.tail     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L11
            r0.next = r2     // Catch: java.lang.Throwable -> L26
            r1.tail = r2     // Catch: java.lang.Throwable -> L26
            goto L19
        L11:
            org.greenrobot.eventbus.PendingPost r0 = r1.head     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L1e
            r1.tail = r2     // Catch: java.lang.Throwable -> L26
            r1.head = r2     // Catch: java.lang.Throwable -> L26
        L19:
            r1.notifyAll()     // Catch: java.lang.Throwable -> L26
            monitor-exit(r1)
            return
        L1e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = "Head present, but no tail"
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L26
            throw r2     // Catch: java.lang.Throwable -> L26
        L26:
            r2 = move-exception
            goto L30
        L28:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = "null cannot be enqueued"
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L26
            throw r2     // Catch: java.lang.Throwable -> L26
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L26
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPostQueue.enqueue(org.greenrobot.eventbus.PendingPost):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized org.greenrobot.eventbus.PendingPost poll() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            org.greenrobot.eventbus.PendingPost r0 = r2.head     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L13
            org.greenrobot.eventbus.PendingPost r1 = r0.next     // Catch: java.lang.Throwable -> L15
            r2.head = r1     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L13
            r1 = 0
            r2.tail = r1     // Catch: java.lang.Throwable -> L15
        L13:
            monitor-exit(r2)
            return r0
        L15:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPostQueue.poll():org.greenrobot.eventbus.PendingPost");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized org.greenrobot.eventbus.PendingPost poll(int r3) throws java.lang.InterruptedException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            org.greenrobot.eventbus.PendingPost r0 = r2.head     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto Le
            long r0 = (long) r3     // Catch: java.lang.Throwable -> L14
            r2.wait(r0)     // Catch: java.lang.Throwable -> L14
        Le:
            org.greenrobot.eventbus.PendingPost r3 = r2.poll()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            return r3
        L14:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPostQueue.poll(int):org.greenrobot.eventbus.PendingPost");
    }
}
