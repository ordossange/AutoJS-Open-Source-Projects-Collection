package io.reactivex.annotations;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class BackpressureKind {
    private static final /* synthetic */ BackpressureKind[] $VALUES;
    public static final BackpressureKind ERROR;
    public static final BackpressureKind FULL;
    public static final BackpressureKind NONE;
    public static final BackpressureKind PASS_THROUGH;
    public static final BackpressureKind SPECIAL;
    public static final BackpressureKind UNBOUNDED_IN;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private BackpressureKind(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.annotations.BackpressureKind.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.annotations.BackpressureKind valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<io.reactivex.annotations.BackpressureKind> r0 = io.reactivex.annotations.BackpressureKind.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            io.reactivex.annotations.BackpressureKind r1 = (io.reactivex.annotations.BackpressureKind) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.annotations.BackpressureKind.valueOf(java.lang.String):io.reactivex.annotations.BackpressureKind");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.annotations.BackpressureKind[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.annotations.BackpressureKind[] r0 = io.reactivex.annotations.BackpressureKind.$VALUES
            java.lang.Object r0 = r0.clone()
            io.reactivex.annotations.BackpressureKind[] r0 = (io.reactivex.annotations.BackpressureKind[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.annotations.BackpressureKind.values():io.reactivex.annotations.BackpressureKind[]");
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
            io.reactivex.annotations.BackpressureKind r0 = new io.reactivex.annotations.BackpressureKind
            java.lang.String r1 = "PASS_THROUGH"
            r2 = 0
            r0.<init>(r1, r2)
            io.reactivex.annotations.BackpressureKind.PASS_THROUGH = r0
            io.reactivex.annotations.BackpressureKind r1 = new io.reactivex.annotations.BackpressureKind
            java.lang.String r2 = "FULL"
            r3 = 1
            r1.<init>(r2, r3)
            io.reactivex.annotations.BackpressureKind.FULL = r1
            io.reactivex.annotations.BackpressureKind r2 = new io.reactivex.annotations.BackpressureKind
            java.lang.String r3 = "SPECIAL"
            r4 = 2
            r2.<init>(r3, r4)
            io.reactivex.annotations.BackpressureKind.SPECIAL = r2
            io.reactivex.annotations.BackpressureKind r3 = new io.reactivex.annotations.BackpressureKind
            java.lang.String r4 = "UNBOUNDED_IN"
            r5 = 3
            r3.<init>(r4, r5)
            io.reactivex.annotations.BackpressureKind.UNBOUNDED_IN = r3
            io.reactivex.annotations.BackpressureKind r4 = new io.reactivex.annotations.BackpressureKind
            java.lang.String r5 = "ERROR"
            r6 = 4
            r4.<init>(r5, r6)
            io.reactivex.annotations.BackpressureKind.ERROR = r4
            io.reactivex.annotations.BackpressureKind r5 = new io.reactivex.annotations.BackpressureKind
            java.lang.String r6 = "NONE"
            r7 = 5
            r5.<init>(r6, r7)
            io.reactivex.annotations.BackpressureKind.NONE = r5
            io.reactivex.annotations.BackpressureKind[] r0 = new io.reactivex.annotations.BackpressureKind[]{r0, r1, r2, r3, r4, r5}
            io.reactivex.annotations.BackpressureKind.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.annotations.BackpressureKind.<clinit>():void");
    }
}
