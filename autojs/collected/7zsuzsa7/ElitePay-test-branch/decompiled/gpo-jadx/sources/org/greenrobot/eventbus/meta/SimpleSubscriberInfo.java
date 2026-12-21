package org.greenrobot.eventbus.meta;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleSubscriberInfo extends AbstractSubscriberInfo {
    private final SubscriberMethodInfo[] methodInfos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SimpleSubscriberInfo(java.lang.Class r2, boolean r3, org.greenrobot.eventbus.meta.SubscriberMethodInfo[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0, r3)
            r1.methodInfos = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.SimpleSubscriberInfo.<init>(java.lang.Class, boolean, org.greenrobot.eventbus.meta.SubscriberMethodInfo[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.eventbus.meta.SubscriberInfo
    public synchronized org.greenrobot.eventbus.SubscriberMethod[] getSubscriberMethods() {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r10)
            org.greenrobot.eventbus.meta.SubscriberMethodInfo[] r0 = r10.methodInfos     // Catch: java.lang.Throwable -> L28
            int r0 = r0.length     // Catch: java.lang.Throwable -> L28
            org.greenrobot.eventbus.SubscriberMethod[] r1 = new org.greenrobot.eventbus.SubscriberMethod[r0]     // Catch: java.lang.Throwable -> L28
            r2 = 0
        Lc:
            if (r2 >= r0) goto L26
            org.greenrobot.eventbus.meta.SubscriberMethodInfo[] r3 = r10.methodInfos     // Catch: java.lang.Throwable -> L28
            r3 = r3[r2]     // Catch: java.lang.Throwable -> L28
            java.lang.String r5 = r3.methodName     // Catch: java.lang.Throwable -> L28
            java.lang.Class<?> r6 = r3.eventType     // Catch: java.lang.Throwable -> L28
            org.greenrobot.eventbus.ThreadMode r7 = r3.threadMode     // Catch: java.lang.Throwable -> L28
            int r8 = r3.priority     // Catch: java.lang.Throwable -> L28
            boolean r9 = r3.sticky     // Catch: java.lang.Throwable -> L28
            r4 = r10
            org.greenrobot.eventbus.SubscriberMethod r3 = r4.createSubscriberMethod(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L28
            r1[r2] = r3     // Catch: java.lang.Throwable -> L28
            int r2 = r2 + 1
            goto Lc
        L26:
            monitor-exit(r10)
            return r1
        L28:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L28
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.SimpleSubscriberInfo.getSubscriberMethods():org.greenrobot.eventbus.SubscriberMethod[]");
    }
}
