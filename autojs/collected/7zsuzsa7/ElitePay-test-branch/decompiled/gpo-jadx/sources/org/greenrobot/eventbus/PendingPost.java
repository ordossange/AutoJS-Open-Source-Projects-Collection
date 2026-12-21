package org.greenrobot.eventbus;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class PendingPost {
    private static final List<PendingPost> pendingPostPool;
    Object event;
    PendingPost next;
    Subscription subscription;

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
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            org.greenrobot.eventbus.PendingPost.pendingPostPool = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPost.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PendingPost(java.lang.Object r2, org.greenrobot.eventbus.Subscription r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.event = r2
            r1.subscription = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPost.<init>(java.lang.Object, org.greenrobot.eventbus.Subscription):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static org.greenrobot.eventbus.PendingPost obtainPendingPost(org.greenrobot.eventbus.Subscription r2, java.lang.Object r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<org.greenrobot.eventbus.PendingPost> r0 = org.greenrobot.eventbus.PendingPost.pendingPostPool
            monitor-enter(r0)
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L26
            if (r1 <= 0) goto L1f
            int r1 = r1 + (-1)
            java.lang.Object r1 = r0.remove(r1)     // Catch: java.lang.Throwable -> L26
            org.greenrobot.eventbus.PendingPost r1 = (org.greenrobot.eventbus.PendingPost) r1     // Catch: java.lang.Throwable -> L26
            r1.event = r3     // Catch: java.lang.Throwable -> L26
            r1.subscription = r2     // Catch: java.lang.Throwable -> L26
            r2 = 0
            r1.next = r2     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            return r1
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            org.greenrobot.eventbus.PendingPost r0 = new org.greenrobot.eventbus.PendingPost
            r0.<init>(r3, r2)
            return r0
        L26:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPost.obtainPendingPost(org.greenrobot.eventbus.Subscription, java.lang.Object):org.greenrobot.eventbus.PendingPost");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void releasePendingPost(org.greenrobot.eventbus.PendingPost r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r3.event = r0
            r3.subscription = r0
            r3.next = r0
            java.util.List<org.greenrobot.eventbus.PendingPost> r0 = org.greenrobot.eventbus.PendingPost.pendingPostPool
            monitor-enter(r0)
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L1c
            r2 = 10000(0x2710, float:1.4013E-41)
            if (r1 >= r2) goto L1a
            r0.add(r3)     // Catch: java.lang.Throwable -> L1c
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            return
        L1c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.PendingPost.releasePendingPost(org.greenrobot.eventbus.PendingPost):void");
    }
}
