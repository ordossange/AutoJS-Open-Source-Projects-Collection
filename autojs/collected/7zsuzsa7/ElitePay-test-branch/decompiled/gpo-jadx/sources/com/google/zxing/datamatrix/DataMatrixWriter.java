package com.google.zxing.datamatrix;

import com.google.zxing.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class DataMatrixWriter implements Writer {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DataMatrixWriter() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixWriter.<init>():void");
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
    public com.google.zxing.common.BitMatrix encode(java.lang.String r7, com.google.zxing.BarcodeFormat r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int):com.google.zxing.common.BitMatrix");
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
    public com.google.zxing.common.BitMatrix encode(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5, java.util.Map<com.google.zxing.EncodeHintType, ?> r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L98
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.DATA_MATRIX
            if (r3 != r0) goto L83
            if (r4 < 0) goto L64
            if (r5 < 0) goto L64
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r3 = com.google.zxing.datamatrix.encoder.SymbolShapeHint.FORCE_NONE
            r4 = 0
            if (r6 == 0) goto L3d
            com.google.zxing.EncodeHintType r5 = com.google.zxing.EncodeHintType.DATA_MATRIX_SHAPE
            java.lang.Object r5 = r6.get(r5)
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r5 = (com.google.zxing.datamatrix.encoder.SymbolShapeHint) r5
            if (r5 == 0) goto L23
            r3 = r5
        L23:
            com.google.zxing.EncodeHintType r5 = com.google.zxing.EncodeHintType.MIN_SIZE
            java.lang.Object r5 = r6.get(r5)
            com.google.zxing.Dimension r5 = (com.google.zxing.Dimension) r5
            if (r5 == 0) goto L2e
            goto L2f
        L2e:
            r5 = r4
        L2f:
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.MAX_SIZE
            java.lang.Object r6 = r6.get(r0)
            com.google.zxing.Dimension r6 = (com.google.zxing.Dimension) r6
            if (r6 == 0) goto L3a
            goto L3b
        L3a:
            r6 = r4
        L3b:
            r4 = r5
            goto L3e
        L3d:
            r6 = r4
        L3e:
            java.lang.String r2 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.encodeHighLevel(r2, r3, r4, r6)
            int r5 = r2.length()
            r0 = 1
            com.google.zxing.datamatrix.encoder.SymbolInfo r3 = com.google.zxing.datamatrix.encoder.SymbolInfo.lookup(r5, r3, r4, r6, r0)
            java.lang.String r2 = com.google.zxing.datamatrix.encoder.ErrorCorrection.encodeECC200(r2, r3)
            com.google.zxing.datamatrix.encoder.DefaultPlacement r4 = new com.google.zxing.datamatrix.encoder.DefaultPlacement
            int r5 = r3.getSymbolDataWidth()
            int r6 = r3.getSymbolDataHeight()
            r4.<init>(r2, r5, r6)
            r4.place()
            com.google.zxing.common.BitMatrix r2 = encodeLowLevel(r4, r3)
            return r2
        L64:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Requested dimensions are too small: "
            r3.<init>(r6)
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = 120(0x78, float:1.68E-43)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L83:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Can only encode DATA_MATRIX, but got "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L98:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Found empty contents"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix encodeLowLevel(com.google.zxing.datamatrix.encoder.DefaultPlacement r12, com.google.zxing.datamatrix.encoder.SymbolInfo r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r13.getSymbolDataWidth()
            int r1 = r13.getSymbolDataHeight()
            com.google.zxing.qrcode.encoder.ByteMatrix r2 = new com.google.zxing.qrcode.encoder.ByteMatrix
            int r3 = r13.getSymbolWidth()
            int r4 = r13.getSymbolHeight()
            r2.<init>(r3, r4)
            r3 = 0
            r4 = r3
            r5 = r4
        L1d:
            if (r4 >= r1) goto L91
            int r6 = r13.matrixHeight
            int r6 = r4 % r6
            r7 = 1
            if (r6 != 0) goto L3e
            r6 = r3
            r8 = r6
        L28:
            int r9 = r13.getSymbolWidth()
            if (r6 >= r9) goto L3c
            int r9 = r6 % 2
            if (r9 != 0) goto L34
            r9 = r7
            goto L35
        L34:
            r9 = r3
        L35:
            r2.set(r8, r5, r9)
            int r8 = r8 + r7
            int r6 = r6 + 1
            goto L28
        L3c:
            int r5 = r5 + 1
        L3e:
            r6 = r3
            r8 = r6
        L40:
            if (r6 >= r0) goto L70
            int r9 = r13.matrixWidth
            int r9 = r6 % r9
            if (r9 != 0) goto L4d
            r2.set(r8, r5, r7)
            int r8 = r8 + 1
        L4d:
            boolean r9 = r12.getBit(r6, r4)
            r2.set(r8, r5, r9)
            int r9 = r8 + 1
            int r10 = r13.matrixWidth
            int r10 = r6 % r10
            int r11 = r13.matrixWidth
            int r11 = r11 - r7
            if (r10 != r11) goto L6c
            int r10 = r4 % 2
            if (r10 != 0) goto L65
            r10 = r7
            goto L66
        L65:
            r10 = r3
        L66:
            r2.set(r9, r5, r10)
            int r8 = r8 + 2
            goto L6d
        L6c:
            r8 = r9
        L6d:
            int r6 = r6 + 1
            goto L40
        L70:
            int r6 = r5 + 1
            int r8 = r13.matrixHeight
            int r8 = r4 % r8
            int r9 = r13.matrixHeight
            int r9 = r9 - r7
            if (r8 != r9) goto L8d
            r8 = r3
            r9 = r8
        L7d:
            int r10 = r13.getSymbolWidth()
            if (r8 >= r10) goto L8a
            r2.set(r9, r6, r7)
            int r9 = r9 + r7
            int r8 = r8 + 1
            goto L7d
        L8a:
            int r5 = r5 + 2
            goto L8e
        L8d:
            r5 = r6
        L8e:
            int r4 = r4 + 1
            goto L1d
        L91:
            com.google.zxing.common.BitMatrix r12 = convertByteMatrixToBitMatrix(r2)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixWriter.encodeLowLevel(com.google.zxing.datamatrix.encoder.DefaultPlacement, com.google.zxing.datamatrix.encoder.SymbolInfo):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix convertByteMatrixToBitMatrix(com.google.zxing.qrcode.encoder.ByteMatrix r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.getWidth()
            int r1 = r8.getHeight()
            com.google.zxing.common.BitMatrix r2 = new com.google.zxing.common.BitMatrix
            r2.<init>(r0, r1)
            r2.clear()
            r3 = 0
            r4 = r3
        L17:
            if (r4 >= r0) goto L2c
            r5 = r3
        L1a:
            if (r5 >= r1) goto L29
            byte r6 = r8.get(r4, r5)
            r7 = 1
            if (r6 != r7) goto L26
            r2.set(r4, r5)
        L26:
            int r5 = r5 + 1
            goto L1a
        L29:
            int r4 = r4 + 1
            goto L17
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixWriter.convertByteMatrixToBitMatrix(com.google.zxing.qrcode.encoder.ByteMatrix):com.google.zxing.common.BitMatrix");
    }
}
