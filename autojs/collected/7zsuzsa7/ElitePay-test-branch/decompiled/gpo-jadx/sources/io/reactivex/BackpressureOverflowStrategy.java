package io.reactivex;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class BackpressureOverflowStrategy {
    private static final /* synthetic */ BackpressureOverflowStrategy[] $VALUES;
    public static final BackpressureOverflowStrategy DROP_LATEST;
    public static final BackpressureOverflowStrategy DROP_OLDEST;
    public static final BackpressureOverflowStrategy ERROR;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private BackpressureOverflowStrategy(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureOverflowStrategy.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.BackpressureOverflowStrategy valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<io.reactivex.BackpressureOverflowStrategy> r0 = io.reactivex.BackpressureOverflowStrategy.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            io.reactivex.BackpressureOverflowStrategy r1 = (io.reactivex.BackpressureOverflowStrategy) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureOverflowStrategy.valueOf(java.lang.String):io.reactivex.BackpressureOverflowStrategy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.BackpressureOverflowStrategy[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.BackpressureOverflowStrategy[] r0 = io.reactivex.BackpressureOverflowStrategy.$VALUES
            java.lang.Object r0 = r0.clone()
            io.reactivex.BackpressureOverflowStrategy[] r0 = (io.reactivex.BackpressureOverflowStrategy[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureOverflowStrategy.values():io.reactivex.BackpressureOverflowStrategy[]");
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
            io.reactivex.BackpressureOverflowStrategy r0 = new io.reactivex.BackpressureOverflowStrategy
            java.lang.String r1 = "ERROR"
            r2 = 0
            r0.<init>(r1, r2)
            io.reactivex.BackpressureOverflowStrategy.ERROR = r0
            io.reactivex.BackpressureOverflowStrategy r1 = new io.reactivex.BackpressureOverflowStrategy
            java.lang.String r2 = "DROP_OLDEST"
            r3 = 1
            r1.<init>(r2, r3)
            io.reactivex.BackpressureOverflowStrategy.DROP_OLDEST = r1
            io.reactivex.BackpressureOverflowStrategy r2 = new io.reactivex.BackpressureOverflowStrategy
            java.lang.String r3 = "DROP_LATEST"
            r4 = 2
            r2.<init>(r3, r4)
            io.reactivex.BackpressureOverflowStrategy.DROP_LATEST = r2
            io.reactivex.BackpressureOverflowStrategy[] r0 = new io.reactivex.BackpressureOverflowStrategy[]{r0, r1, r2}
            io.reactivex.BackpressureOverflowStrategy.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureOverflowStrategy.<clinit>():void");
    }
}
