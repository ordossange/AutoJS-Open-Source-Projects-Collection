package org.greenrobot.eventbus.meta;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractSubscriberInfo implements SubscriberInfo {
    private final boolean shouldCheckSuperclass;
    private final Class subscriberClass;
    private final Class<? extends SubscriberInfo> superSubscriberInfoClass;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected AbstractSubscriberInfo(java.lang.Class r2, java.lang.Class<? extends org.greenrobot.eventbus.meta.SubscriberInfo> r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.subscriberClass = r2
            r1.superSubscriberInfoClass = r3
            r1.shouldCheckSuperclass = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.<init>(java.lang.Class, java.lang.Class, boolean):void");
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
    public java.lang.Class getSubscriberClass() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r1.subscriberClass
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.getSubscriberClass():java.lang.Class");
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
    public org.greenrobot.eventbus.meta.SubscriberInfo getSuperSubscriberInfo() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<? extends org.greenrobot.eventbus.meta.SubscriberInfo> r0 = r2.superSubscriberInfoClass
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.IllegalAccessException -> L12 java.lang.InstantiationException -> L19
            org.greenrobot.eventbus.meta.SubscriberInfo r0 = (org.greenrobot.eventbus.meta.SubscriberInfo) r0     // Catch: java.lang.IllegalAccessException -> L12 java.lang.InstantiationException -> L19
            return r0
        L12:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L19:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.getSuperSubscriberInfo():org.greenrobot.eventbus.meta.SubscriberInfo");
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
    public boolean shouldCheckSuperclass() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.shouldCheckSuperclass
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.shouldCheckSuperclass():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.greenrobot.eventbus.SubscriberMethod createSubscriberMethod(java.lang.String r7, java.lang.Class<?> r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.ThreadMode r3 = org.greenrobot.eventbus.ThreadMode.POSTING
            r4 = 0
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            org.greenrobot.eventbus.SubscriberMethod r7 = r0.createSubscriberMethod(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.createSubscriberMethod(java.lang.String, java.lang.Class):org.greenrobot.eventbus.SubscriberMethod");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.greenrobot.eventbus.SubscriberMethod createSubscriberMethod(java.lang.String r7, java.lang.Class<?> r8, org.greenrobot.eventbus.ThreadMode r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            org.greenrobot.eventbus.SubscriberMethod r7 = r0.createSubscriberMethod(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.createSubscriberMethod(java.lang.String, java.lang.Class, org.greenrobot.eventbus.ThreadMode):org.greenrobot.eventbus.SubscriberMethod");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.greenrobot.eventbus.SubscriberMethod createSubscriberMethod(java.lang.String r10, java.lang.Class<?> r11, org.greenrobot.eventbus.ThreadMode r12, int r13, boolean r14) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r9.subscriberClass     // Catch: java.lang.NoSuchMethodException -> L1c
            r1 = 1
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L1c
            r2 = 0
            r1[r2] = r11     // Catch: java.lang.NoSuchMethodException -> L1c
            java.lang.reflect.Method r4 = ucu082.y1W6L6.hAAsG3.f6ISi2(r0, r10, r1)     // Catch: java.lang.NoSuchMethodException -> L1c
            org.greenrobot.eventbus.SubscriberMethod r10 = new org.greenrobot.eventbus.SubscriberMethod     // Catch: java.lang.NoSuchMethodException -> L1c
            r3 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.NoSuchMethodException -> L1c
            return r10
        L1c:
            r10 = move-exception
            org.greenrobot.eventbus.EventBusException r11 = new org.greenrobot.eventbus.EventBusException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Could not find subscriber method in "
            r12.<init>(r13)
            java.lang.Class r13 = r9.subscriberClass
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r13 = ". Maybe a missing ProGuard rule?"
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.meta.AbstractSubscriberInfo.createSubscriberMethod(java.lang.String, java.lang.Class, org.greenrobot.eventbus.ThreadMode, int, boolean):org.greenrobot.eventbus.SubscriberMethod");
    }
}
