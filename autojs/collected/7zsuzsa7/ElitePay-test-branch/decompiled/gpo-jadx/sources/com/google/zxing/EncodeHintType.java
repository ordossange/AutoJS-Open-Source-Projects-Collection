package com.google.zxing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class EncodeHintType {
    private static final /* synthetic */ EncodeHintType[] $VALUES;
    public static final EncodeHintType AZTEC_LAYERS;
    public static final EncodeHintType CHARACTER_SET;
    public static final EncodeHintType DATA_MATRIX_SHAPE;
    public static final EncodeHintType ERROR_CORRECTION;
    public static final EncodeHintType MARGIN;

    @Deprecated
    public static final EncodeHintType MAX_SIZE;

    @Deprecated
    public static final EncodeHintType MIN_SIZE;
    public static final EncodeHintType PDF417_COMPACT;
    public static final EncodeHintType PDF417_COMPACTION;
    public static final EncodeHintType PDF417_DIMENSIONS;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private EncodeHintType(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.EncodeHintType.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.EncodeHintType valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.EncodeHintType> r0 = com.google.zxing.EncodeHintType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.EncodeHintType r1 = (com.google.zxing.EncodeHintType) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.EncodeHintType.valueOf(java.lang.String):com.google.zxing.EncodeHintType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.EncodeHintType[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.EncodeHintType[] r0 = com.google.zxing.EncodeHintType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.EncodeHintType[] r0 = (com.google.zxing.EncodeHintType[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.EncodeHintType.values():com.google.zxing.EncodeHintType[]");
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
            com.google.zxing.EncodeHintType r0 = new com.google.zxing.EncodeHintType
            java.lang.String r1 = "ERROR_CORRECTION"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.zxing.EncodeHintType.ERROR_CORRECTION = r0
            com.google.zxing.EncodeHintType r1 = new com.google.zxing.EncodeHintType
            java.lang.String r2 = "CHARACTER_SET"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.zxing.EncodeHintType.CHARACTER_SET = r1
            com.google.zxing.EncodeHintType r2 = new com.google.zxing.EncodeHintType
            java.lang.String r3 = "DATA_MATRIX_SHAPE"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.zxing.EncodeHintType.DATA_MATRIX_SHAPE = r2
            com.google.zxing.EncodeHintType r3 = new com.google.zxing.EncodeHintType
            java.lang.String r4 = "MIN_SIZE"
            r5 = 3
            r3.<init>(r4, r5)
            com.google.zxing.EncodeHintType.MIN_SIZE = r3
            com.google.zxing.EncodeHintType r4 = new com.google.zxing.EncodeHintType
            java.lang.String r5 = "MAX_SIZE"
            r6 = 4
            r4.<init>(r5, r6)
            com.google.zxing.EncodeHintType.MAX_SIZE = r4
            com.google.zxing.EncodeHintType r5 = new com.google.zxing.EncodeHintType
            java.lang.String r6 = "MARGIN"
            r7 = 5
            r5.<init>(r6, r7)
            com.google.zxing.EncodeHintType.MARGIN = r5
            com.google.zxing.EncodeHintType r6 = new com.google.zxing.EncodeHintType
            java.lang.String r7 = "PDF417_COMPACT"
            r8 = 6
            r6.<init>(r7, r8)
            com.google.zxing.EncodeHintType.PDF417_COMPACT = r6
            com.google.zxing.EncodeHintType r7 = new com.google.zxing.EncodeHintType
            java.lang.String r8 = "PDF417_COMPACTION"
            r9 = 7
            r7.<init>(r8, r9)
            com.google.zxing.EncodeHintType.PDF417_COMPACTION = r7
            com.google.zxing.EncodeHintType r8 = new com.google.zxing.EncodeHintType
            java.lang.String r9 = "PDF417_DIMENSIONS"
            r10 = 8
            r8.<init>(r9, r10)
            com.google.zxing.EncodeHintType.PDF417_DIMENSIONS = r8
            com.google.zxing.EncodeHintType r9 = new com.google.zxing.EncodeHintType
            java.lang.String r10 = "AZTEC_LAYERS"
            r11 = 9
            r9.<init>(r10, r11)
            com.google.zxing.EncodeHintType.AZTEC_LAYERS = r9
            com.google.zxing.EncodeHintType[] r0 = new com.google.zxing.EncodeHintType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            com.google.zxing.EncodeHintType.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.EncodeHintType.<clinit>():void");
    }
}
