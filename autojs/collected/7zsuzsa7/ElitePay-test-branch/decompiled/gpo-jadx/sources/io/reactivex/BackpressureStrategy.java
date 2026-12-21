package io.reactivex;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class BackpressureStrategy {
    private static final /* synthetic */ BackpressureStrategy[] $VALUES;
    public static final BackpressureStrategy BUFFER;
    public static final BackpressureStrategy DROP;
    public static final BackpressureStrategy ERROR;
    public static final BackpressureStrategy LATEST;
    public static final BackpressureStrategy MISSING;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private BackpressureStrategy(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureStrategy.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.BackpressureStrategy valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<io.reactivex.BackpressureStrategy> r0 = io.reactivex.BackpressureStrategy.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            io.reactivex.BackpressureStrategy r1 = (io.reactivex.BackpressureStrategy) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureStrategy.valueOf(java.lang.String):io.reactivex.BackpressureStrategy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.BackpressureStrategy[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.BackpressureStrategy[] r0 = io.reactivex.BackpressureStrategy.$VALUES
            java.lang.Object r0 = r0.clone()
            io.reactivex.BackpressureStrategy[] r0 = (io.reactivex.BackpressureStrategy[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureStrategy.values():io.reactivex.BackpressureStrategy[]");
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
            io.reactivex.BackpressureStrategy r0 = new io.reactivex.BackpressureStrategy
            java.lang.String r1 = "MISSING"
            r2 = 0
            r0.<init>(r1, r2)
            io.reactivex.BackpressureStrategy.MISSING = r0
            io.reactivex.BackpressureStrategy r1 = new io.reactivex.BackpressureStrategy
            java.lang.String r2 = "ERROR"
            r3 = 1
            r1.<init>(r2, r3)
            io.reactivex.BackpressureStrategy.ERROR = r1
            io.reactivex.BackpressureStrategy r2 = new io.reactivex.BackpressureStrategy
            java.lang.String r3 = "BUFFER"
            r4 = 2
            r2.<init>(r3, r4)
            io.reactivex.BackpressureStrategy.BUFFER = r2
            io.reactivex.BackpressureStrategy r3 = new io.reactivex.BackpressureStrategy
            java.lang.String r4 = "DROP"
            r5 = 3
            r3.<init>(r4, r5)
            io.reactivex.BackpressureStrategy.DROP = r3
            io.reactivex.BackpressureStrategy r4 = new io.reactivex.BackpressureStrategy
            java.lang.String r5 = "LATEST"
            r6 = 4
            r4.<init>(r5, r6)
            io.reactivex.BackpressureStrategy.LATEST = r4
            io.reactivex.BackpressureStrategy[] r0 = new io.reactivex.BackpressureStrategy[]{r0, r1, r2, r3, r4}
            io.reactivex.BackpressureStrategy.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.BackpressureStrategy.<clinit>():void");
    }
}
