package org.greenrobot.eventbus;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadMode {
    private static final /* synthetic */ ThreadMode[] $VALUES;
    public static final ThreadMode ASYNC;
    public static final ThreadMode BACKGROUND;
    public static final ThreadMode MAIN;
    public static final ThreadMode MAIN_ORDERED;
    public static final ThreadMode POSTING;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ThreadMode(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.ThreadMode.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.greenrobot.eventbus.ThreadMode valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<org.greenrobot.eventbus.ThreadMode> r0 = org.greenrobot.eventbus.ThreadMode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            org.greenrobot.eventbus.ThreadMode r1 = (org.greenrobot.eventbus.ThreadMode) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.ThreadMode.valueOf(java.lang.String):org.greenrobot.eventbus.ThreadMode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.greenrobot.eventbus.ThreadMode[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.ThreadMode[] r0 = org.greenrobot.eventbus.ThreadMode.$VALUES
            java.lang.Object r0 = r0.clone()
            org.greenrobot.eventbus.ThreadMode[] r0 = (org.greenrobot.eventbus.ThreadMode[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.ThreadMode.values():org.greenrobot.eventbus.ThreadMode[]");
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
            org.greenrobot.eventbus.ThreadMode r0 = new org.greenrobot.eventbus.ThreadMode
            java.lang.String r1 = "POSTING"
            r2 = 0
            r0.<init>(r1, r2)
            org.greenrobot.eventbus.ThreadMode.POSTING = r0
            org.greenrobot.eventbus.ThreadMode r1 = new org.greenrobot.eventbus.ThreadMode
            java.lang.String r2 = "MAIN"
            r3 = 1
            r1.<init>(r2, r3)
            org.greenrobot.eventbus.ThreadMode.MAIN = r1
            org.greenrobot.eventbus.ThreadMode r2 = new org.greenrobot.eventbus.ThreadMode
            java.lang.String r3 = "MAIN_ORDERED"
            r4 = 2
            r2.<init>(r3, r4)
            org.greenrobot.eventbus.ThreadMode.MAIN_ORDERED = r2
            org.greenrobot.eventbus.ThreadMode r3 = new org.greenrobot.eventbus.ThreadMode
            java.lang.String r4 = "BACKGROUND"
            r5 = 3
            r3.<init>(r4, r5)
            org.greenrobot.eventbus.ThreadMode.BACKGROUND = r3
            org.greenrobot.eventbus.ThreadMode r4 = new org.greenrobot.eventbus.ThreadMode
            java.lang.String r5 = "ASYNC"
            r6 = 4
            r4.<init>(r5, r6)
            org.greenrobot.eventbus.ThreadMode.ASYNC = r4
            org.greenrobot.eventbus.ThreadMode[] r0 = new org.greenrobot.eventbus.ThreadMode[]{r0, r1, r2, r3, r4}
            org.greenrobot.eventbus.ThreadMode.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.ThreadMode.<clinit>():void");
    }
}
