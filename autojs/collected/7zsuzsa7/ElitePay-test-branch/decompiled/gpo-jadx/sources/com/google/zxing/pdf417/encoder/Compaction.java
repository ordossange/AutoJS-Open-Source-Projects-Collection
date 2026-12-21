package com.google.zxing.pdf417.encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class Compaction {
    private static final /* synthetic */ Compaction[] $VALUES;
    public static final Compaction AUTO;
    public static final Compaction BYTE;
    public static final Compaction NUMERIC;
    public static final Compaction TEXT;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Compaction(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.Compaction.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.pdf417.encoder.Compaction valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.pdf417.encoder.Compaction> r0 = com.google.zxing.pdf417.encoder.Compaction.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.pdf417.encoder.Compaction r1 = (com.google.zxing.pdf417.encoder.Compaction) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.Compaction.valueOf(java.lang.String):com.google.zxing.pdf417.encoder.Compaction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.pdf417.encoder.Compaction[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.encoder.Compaction[] r0 = com.google.zxing.pdf417.encoder.Compaction.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.pdf417.encoder.Compaction[] r0 = (com.google.zxing.pdf417.encoder.Compaction[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.Compaction.values():com.google.zxing.pdf417.encoder.Compaction[]");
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
            com.google.zxing.pdf417.encoder.Compaction r0 = new com.google.zxing.pdf417.encoder.Compaction
            java.lang.String r1 = "AUTO"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.zxing.pdf417.encoder.Compaction.AUTO = r0
            com.google.zxing.pdf417.encoder.Compaction r1 = new com.google.zxing.pdf417.encoder.Compaction
            java.lang.String r2 = "TEXT"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.zxing.pdf417.encoder.Compaction.TEXT = r1
            com.google.zxing.pdf417.encoder.Compaction r2 = new com.google.zxing.pdf417.encoder.Compaction
            java.lang.String r3 = "BYTE"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.zxing.pdf417.encoder.Compaction.BYTE = r2
            com.google.zxing.pdf417.encoder.Compaction r3 = new com.google.zxing.pdf417.encoder.Compaction
            java.lang.String r4 = "NUMERIC"
            r5 = 3
            r3.<init>(r4, r5)
            com.google.zxing.pdf417.encoder.Compaction.NUMERIC = r3
            com.google.zxing.pdf417.encoder.Compaction[] r0 = new com.google.zxing.pdf417.encoder.Compaction[]{r0, r1, r2, r3}
            com.google.zxing.pdf417.encoder.Compaction.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.Compaction.<clinit>():void");
    }
}
