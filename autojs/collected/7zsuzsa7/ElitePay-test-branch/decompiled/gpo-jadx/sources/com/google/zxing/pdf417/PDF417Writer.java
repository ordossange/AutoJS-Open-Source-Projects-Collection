package com.google.zxing.pdf417;

import com.google.zxing.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class PDF417Writer implements Writer {
    static final int DEFAULT_ERROR_CORRECTION_LEVEL = 2;
    static final int WHITE_SPACE = 30;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PDF417Writer() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r8, com.google.zxing.BarcodeFormat r9, int r10, int r11, java.util.Map<com.google.zxing.EncodeHintType, ?> r12) throws com.google.zxing.WriterException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.PDF_417
            if (r9 != r0) goto La9
            com.google.zxing.pdf417.encoder.PDF417 r1 = new com.google.zxing.pdf417.encoder.PDF417
            r1.<init>()
            r9 = 30
            r0 = 2
            if (r12 == 0) goto L9f
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.PDF417_COMPACT
            boolean r2 = r12.containsKey(r2)
            if (r2 == 0) goto L2a
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.PDF417_COMPACT
            java.lang.Object r2 = r12.get(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r1.setCompact(r2)
        L2a:
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.PDF417_COMPACTION
            boolean r2 = r12.containsKey(r2)
            if (r2 == 0) goto L3d
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.PDF417_COMPACTION
            java.lang.Object r2 = r12.get(r2)
            com.google.zxing.pdf417.encoder.Compaction r2 = (com.google.zxing.pdf417.encoder.Compaction) r2
            r1.setCompaction(r2)
        L3d:
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.PDF417_DIMENSIONS
            boolean r2 = r12.containsKey(r2)
            if (r2 == 0) goto L60
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.PDF417_DIMENSIONS
            java.lang.Object r2 = r12.get(r2)
            com.google.zxing.pdf417.encoder.Dimensions r2 = (com.google.zxing.pdf417.encoder.Dimensions) r2
            int r3 = r2.getMaxCols()
            int r4 = r2.getMinCols()
            int r5 = r2.getMaxRows()
            int r2 = r2.getMinRows()
            r1.setDimensions(r3, r4, r5, r2)
        L60:
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.MARGIN
            boolean r2 = r12.containsKey(r2)
            if (r2 == 0) goto L74
            com.google.zxing.EncodeHintType r9 = com.google.zxing.EncodeHintType.MARGIN
            java.lang.Object r9 = r12.get(r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
        L74:
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            boolean r2 = r12.containsKey(r2)
            if (r2 == 0) goto L88
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            java.lang.Object r0 = r12.get(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L88:
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.CHARACTER_SET
            boolean r2 = r12.containsKey(r2)
            if (r2 == 0) goto L9f
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.CHARACTER_SET
            java.lang.Object r12 = r12.get(r2)
            java.lang.String r12 = (java.lang.String) r12
            java.nio.charset.Charset r12 = java.nio.charset.Charset.forName(r12)
            r1.setEncoding(r12)
        L9f:
            r6 = r9
            r3 = r0
            r2 = r8
            r4 = r10
            r5 = r11
            com.google.zxing.common.BitMatrix r8 = bitMatrixFromEncoder(r1, r2, r3, r4, r5, r6)
            return r8
        La9:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Can only encode PDF_417, but got "
            r10.<init>(r11)
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r7, com.google.zxing.BarcodeFormat r8, int r9, int r10) throws com.google.zxing.WriterException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            com.google.zxing.common.BitMatrix r7 = r0.encode(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417 r4, java.lang.String r5, int r6, int r7, int r8, int r9) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.generateBarcodeLogic(r5, r6)
            com.google.zxing.pdf417.encoder.BarcodeMatrix r5 = r4.getBarcodeMatrix()
            r6 = 1
            r0 = 4
            byte[][] r5 = r5.getScaledMatrix(r6, r0)
            r0 = 0
            if (r8 <= r7) goto L17
            r1 = r6
            goto L18
        L17:
            r1 = r0
        L18:
            r2 = r5[r0]
            int r2 = r2.length
            int r3 = r5.length
            if (r2 >= r3) goto L20
            r2 = r6
            goto L21
        L20:
            r2 = r0
        L21:
            r1 = r1 ^ r2
            if (r1 == 0) goto L2a
            byte[][] r5 = rotateArray(r5)
            r1 = r6
            goto L2b
        L2a:
            r1 = r0
        L2b:
            r0 = r5[r0]
            int r0 = r0.length
            int r7 = r7 / r0
            int r0 = r5.length
            int r8 = r8 / r0
            if (r7 >= r8) goto L34
            goto L35
        L34:
            r7 = r8
        L35:
            if (r7 <= r6) goto L4c
            com.google.zxing.pdf417.encoder.BarcodeMatrix r4 = r4.getBarcodeMatrix()
            int r5 = r7 * 4
            byte[][] r4 = r4.getScaledMatrix(r7, r5)
            if (r1 == 0) goto L47
            byte[][] r4 = rotateArray(r4)
        L47:
            com.google.zxing.common.BitMatrix r4 = bitMatrixFrombitArray(r4, r9)
            return r4
        L4c:
            com.google.zxing.common.BitMatrix r4 = bitMatrixFrombitArray(r5, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417, java.lang.String, int, int, int, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix bitMatrixFrombitArray(byte[][] r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            r1 = 0
            r2 = r7[r1]
            int r2 = r2.length
            int r3 = r8 * 2
            int r2 = r2 + r3
            int r4 = r7.length
            int r4 = r4 + r3
            r0.<init>(r2, r4)
            r0.clear()
            int r2 = r0.getHeight()
            int r2 = r2 - r8
            r3 = 1
            int r2 = r2 - r3
            r4 = r1
        L1e:
            int r5 = r7.length
            if (r4 >= r5) goto L3a
            r5 = r1
        L22:
            r6 = r7[r1]
            int r6 = r6.length
            if (r5 >= r6) goto L35
            r6 = r7[r4]
            r6 = r6[r5]
            if (r6 != r3) goto L32
            int r6 = r5 + r8
            r0.set(r6, r2)
        L32:
            int r5 = r5 + 1
            goto L22
        L35:
            int r4 = r4 + 1
            int r2 = r2 + (-1)
            goto L1e
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.bitMatrixFrombitArray(byte[][], int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[][] rotateArray(byte[][] r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r8[r0]
            int r1 = r1.length
            int r2 = r8.length
            r3 = 2
            int[] r3 = new int[r3]
            r4 = 1
            r3[r4] = r2
            r3[r0] = r1
            java.lang.Class r1 = java.lang.Byte.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r3)
            byte[][] r1 = (byte[][]) r1
            r2 = r0
        L1b:
            int r3 = r8.length
            if (r2 >= r3) goto L35
            int r3 = r8.length
            int r3 = r3 - r2
            int r3 = r3 - r4
            r5 = r0
        L22:
            r6 = r8[r0]
            int r6 = r6.length
            if (r5 >= r6) goto L32
            r6 = r1[r5]
            r7 = r8[r2]
            r7 = r7[r5]
            r6[r3] = r7
            int r5 = r5 + 1
            goto L22
        L32:
            int r2 = r2 + 1
            goto L1b
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.rotateArray(byte[][]):byte[][]");
    }
}
