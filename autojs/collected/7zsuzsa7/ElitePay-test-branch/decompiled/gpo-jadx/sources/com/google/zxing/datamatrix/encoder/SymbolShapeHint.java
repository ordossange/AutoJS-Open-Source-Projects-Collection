package com.google.zxing.datamatrix.encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SymbolShapeHint {
    private static final /* synthetic */ SymbolShapeHint[] $VALUES;
    public static final SymbolShapeHint FORCE_NONE;
    public static final SymbolShapeHint FORCE_RECTANGLE;
    public static final SymbolShapeHint FORCE_SQUARE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private SymbolShapeHint(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.SymbolShapeHint.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.datamatrix.encoder.SymbolShapeHint valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.datamatrix.encoder.SymbolShapeHint> r0 = com.google.zxing.datamatrix.encoder.SymbolShapeHint.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r1 = (com.google.zxing.datamatrix.encoder.SymbolShapeHint) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.SymbolShapeHint.valueOf(java.lang.String):com.google.zxing.datamatrix.encoder.SymbolShapeHint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.datamatrix.encoder.SymbolShapeHint[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.datamatrix.encoder.SymbolShapeHint[] r0 = com.google.zxing.datamatrix.encoder.SymbolShapeHint.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.datamatrix.encoder.SymbolShapeHint[] r0 = (com.google.zxing.datamatrix.encoder.SymbolShapeHint[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.SymbolShapeHint.values():com.google.zxing.datamatrix.encoder.SymbolShapeHint[]");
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
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r0 = new com.google.zxing.datamatrix.encoder.SymbolShapeHint
            java.lang.String r1 = "FORCE_NONE"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.zxing.datamatrix.encoder.SymbolShapeHint.FORCE_NONE = r0
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r1 = new com.google.zxing.datamatrix.encoder.SymbolShapeHint
            java.lang.String r2 = "FORCE_SQUARE"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.zxing.datamatrix.encoder.SymbolShapeHint.FORCE_SQUARE = r1
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r2 = new com.google.zxing.datamatrix.encoder.SymbolShapeHint
            java.lang.String r3 = "FORCE_RECTANGLE"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.zxing.datamatrix.encoder.SymbolShapeHint.FORCE_RECTANGLE = r2
            com.google.zxing.datamatrix.encoder.SymbolShapeHint[] r0 = new com.google.zxing.datamatrix.encoder.SymbolShapeHint[]{r0, r1, r2}
            com.google.zxing.datamatrix.encoder.SymbolShapeHint.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.SymbolShapeHint.<clinit>():void");
    }
}
