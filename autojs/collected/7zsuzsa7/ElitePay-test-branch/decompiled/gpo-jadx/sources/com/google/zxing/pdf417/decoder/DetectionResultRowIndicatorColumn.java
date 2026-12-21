package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {
    private final boolean isLeft;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DetectionResultRowIndicatorColumn(com.google.zxing.pdf417.decoder.BoundingBox r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.isLeft = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.<init>(com.google.zxing.pdf417.decoder.BoundingBox, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setRowNumbers() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.Codeword[] r0 = r4.getCodewords()
            int r1 = r0.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L17
            r3 = r0[r2]
            if (r3 == 0) goto L14
            r3.setRowNumberAsRowIndicatorColumn()
        L14:
            int r2 = r2 + 1
            goto Lb
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.setRowNumbers():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int adjustCompleteIndicatorColumnRowNumbers(com.google.zxing.pdf417.decoder.BarcodeMetadata r15) {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.Codeword[] r0 = r14.getCodewords()
            r14.setRowNumbers()
            r14.removeIncorrectCodewords(r0, r15)
            com.google.zxing.pdf417.decoder.BoundingBox r1 = r14.getBoundingBox()
            boolean r2 = r14.isLeft
            if (r2 == 0) goto L1c
            com.google.zxing.ResultPoint r2 = r1.getTopLeft()
            goto L20
        L1c:
            com.google.zxing.ResultPoint r2 = r1.getTopRight()
        L20:
            boolean r3 = r14.isLeft
            if (r3 == 0) goto L29
            com.google.zxing.ResultPoint r1 = r1.getBottomLeft()
            goto L2d
        L29:
            com.google.zxing.ResultPoint r1 = r1.getBottomRight()
        L2d:
            float r2 = r2.getY()
            int r2 = (int) r2
            int r2 = r14.imageRowToCodewordIndex(r2)
            float r1 = r1.getY()
            int r1 = (int) r1
            int r1 = r14.imageRowToCodewordIndex(r1)
            int r3 = r1 - r2
            float r3 = (float) r3
            int r4 = r15.getRowCount()
            float r4 = (float) r4
            float r3 = r3 / r4
            r4 = 0
            r5 = 1
            r6 = -1
            r7 = r4
            r8 = r5
        L4d:
            if (r2 >= r1) goto La5
            r9 = r0[r2]
            if (r9 != 0) goto L54
            goto La2
        L54:
            int r10 = r9.getRowNumber()
            int r10 = r10 - r6
            if (r10 != 0) goto L5e
            int r7 = r7 + 1
            goto La2
        L5e:
            if (r10 != r5) goto L6a
            int r8 = java.lang.Math.max(r8, r7)
            int r6 = r9.getRowNumber()
        L68:
            r7 = r5
            goto La2
        L6a:
            r11 = 0
            if (r10 < 0) goto La0
            int r12 = r9.getRowNumber()
            int r13 = r15.getRowCount()
            if (r12 >= r13) goto La0
            if (r10 <= r2) goto L7a
            goto La0
        L7a:
            r12 = 2
            if (r8 <= r12) goto L80
            int r12 = r8 + (-2)
            int r10 = r10 * r12
        L80:
            if (r10 < r2) goto L84
            r12 = r5
            goto L85
        L84:
            r12 = r4
        L85:
            r13 = r5
        L86:
            if (r13 > r10) goto L96
            if (r12 != 0) goto L96
            int r12 = r2 - r13
            r12 = r0[r12]
            if (r12 == 0) goto L92
            r12 = r5
            goto L93
        L92:
            r12 = r4
        L93:
            int r13 = r13 + 1
            goto L86
        L96:
            if (r12 == 0) goto L9b
            r0[r2] = r11
            goto La2
        L9b:
            int r6 = r9.getRowNumber()
            goto L68
        La0:
            r0[r2] = r11
        La2:
            int r2 = r2 + 1
            goto L4d
        La5:
            double r0 = (double) r3
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r0 = r0 + r2
            int r15 = (int) r0
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.adjustCompleteIndicatorColumnRowNumbers(com.google.zxing.pdf417.decoder.BarcodeMetadata):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int[] getRowHeights() throws com.google.zxing.FormatException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.BarcodeMetadata r0 = r7.getBarcodeMetadata()
            if (r0 != 0) goto Ld
            r0 = 0
            return r0
        Ld:
            r7.adjustIncompleteIndicatorColumnRowNumbers(r0)
            int r0 = r0.getRowCount()
            int[] r1 = new int[r0]
            com.google.zxing.pdf417.decoder.Codeword[] r2 = r7.getCodewords()
            int r3 = r2.length
            r4 = 0
        L1c:
            if (r4 >= r3) goto L37
            r5 = r2[r4]
            if (r5 == 0) goto L34
            int r5 = r5.getRowNumber()
            if (r5 >= r0) goto L2f
            r6 = r1[r5]
            int r6 = r6 + 1
            r1[r5] = r6
            goto L34
        L2f:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        L34:
            int r4 = r4 + 1
            goto L1c
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.getRowHeights():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int adjustIncompleteIndicatorColumnRowNumbers(com.google.zxing.pdf417.decoder.BarcodeMetadata r12) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.BoundingBox r0 = r11.getBoundingBox()
            boolean r1 = r11.isLeft
            if (r1 == 0) goto L12
            com.google.zxing.ResultPoint r1 = r0.getTopLeft()
            goto L16
        L12:
            com.google.zxing.ResultPoint r1 = r0.getTopRight()
        L16:
            boolean r2 = r11.isLeft
            if (r2 == 0) goto L1f
            com.google.zxing.ResultPoint r0 = r0.getBottomLeft()
            goto L23
        L1f:
            com.google.zxing.ResultPoint r0 = r0.getBottomRight()
        L23:
            float r1 = r1.getY()
            int r1 = (int) r1
            int r1 = r11.imageRowToCodewordIndex(r1)
            float r0 = r0.getY()
            int r0 = (int) r0
            int r0 = r11.imageRowToCodewordIndex(r0)
            int r2 = r0 - r1
            float r2 = (float) r2
            int r3 = r12.getRowCount()
            float r3 = (float) r3
            float r2 = r2 / r3
            com.google.zxing.pdf417.decoder.Codeword[] r3 = r11.getCodewords()
            r4 = 1
            r5 = -1
            r6 = 0
            r7 = r4
        L46:
            if (r1 >= r0) goto L7c
            r8 = r3[r1]
            if (r8 != 0) goto L4d
            goto L79
        L4d:
            r8.setRowNumberAsRowIndicatorColumn()
            int r9 = r8.getRowNumber()
            int r9 = r9 - r5
            if (r9 != 0) goto L5a
            int r6 = r6 + 1
            goto L79
        L5a:
            if (r9 != r4) goto L66
            int r7 = java.lang.Math.max(r7, r6)
            int r5 = r8.getRowNumber()
        L64:
            r6 = r4
            goto L79
        L66:
            int r9 = r8.getRowNumber()
            int r10 = r12.getRowCount()
            if (r9 < r10) goto L74
            r8 = 0
            r3[r1] = r8
            goto L79
        L74:
            int r5 = r8.getRowNumber()
            goto L64
        L79:
            int r1 = r1 + 1
            goto L46
        L7c:
            double r0 = (double) r2
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r0 = r0 + r2
            int r12 = (int) r0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.adjustIncompleteIndicatorColumnRowNumbers(com.google.zxing.pdf417.decoder.BarcodeMetadata):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.BarcodeMetadata getBarcodeMetadata() {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.Codeword[] r0 = r13.getCodewords()
            com.google.zxing.pdf417.decoder.BarcodeValue r1 = new com.google.zxing.pdf417.decoder.BarcodeValue
            r1.<init>()
            com.google.zxing.pdf417.decoder.BarcodeValue r2 = new com.google.zxing.pdf417.decoder.BarcodeValue
            r2.<init>()
            com.google.zxing.pdf417.decoder.BarcodeValue r3 = new com.google.zxing.pdf417.decoder.BarcodeValue
            r3.<init>()
            com.google.zxing.pdf417.decoder.BarcodeValue r4 = new com.google.zxing.pdf417.decoder.BarcodeValue
            r4.<init>()
            int r5 = r0.length
            r6 = 0
            r7 = r6
        L20:
            r8 = 1
            r9 = 3
            if (r7 >= r5) goto L5f
            r10 = r0[r7]
            if (r10 != 0) goto L29
            goto L5c
        L29:
            r10.setRowNumberAsRowIndicatorColumn()
            int r11 = r10.getValue()
            int r11 = r11 % 30
            int r10 = r10.getRowNumber()
            boolean r12 = r13.isLeft
            if (r12 != 0) goto L3c
            int r10 = r10 + 2
        L3c:
            int r10 = r10 % r9
            if (r10 == 0) goto L56
            if (r10 == r8) goto L4b
            r8 = 2
            if (r10 == r8) goto L45
            goto L5c
        L45:
            int r11 = r11 + 1
            r1.setValue(r11)
            goto L5c
        L4b:
            int r8 = r11 / 3
            r4.setValue(r8)
            int r11 = r11 % 3
            r3.setValue(r11)
            goto L5c
        L56:
            int r11 = r11 * 3
            int r11 = r11 + r8
            r2.setValue(r11)
        L5c:
            int r7 = r7 + 1
            goto L20
        L5f:
            int[] r5 = r1.getValue()
            int r5 = r5.length
            if (r5 == 0) goto Lc5
            int[] r5 = r2.getValue()
            int r5 = r5.length
            if (r5 == 0) goto Lc5
            int[] r5 = r3.getValue()
            int r5 = r5.length
            if (r5 == 0) goto Lc5
            int[] r5 = r4.getValue()
            int r5 = r5.length
            if (r5 == 0) goto Lc5
            int[] r5 = r1.getValue()
            r5 = r5[r6]
            if (r5 < r8) goto Lc5
            int[] r5 = r2.getValue()
            r5 = r5[r6]
            int[] r7 = r3.getValue()
            r7 = r7[r6]
            int r5 = r5 + r7
            if (r5 < r9) goto Lc5
            int[] r5 = r2.getValue()
            r5 = r5[r6]
            int[] r7 = r3.getValue()
            r7 = r7[r6]
            int r5 = r5 + r7
            r7 = 90
            if (r5 <= r7) goto La4
            goto Lc5
        La4:
            com.google.zxing.pdf417.decoder.BarcodeMetadata r5 = new com.google.zxing.pdf417.decoder.BarcodeMetadata
            int[] r1 = r1.getValue()
            r1 = r1[r6]
            int[] r2 = r2.getValue()
            r2 = r2[r6]
            int[] r3 = r3.getValue()
            r3 = r3[r6]
            int[] r4 = r4.getValue()
            r4 = r4[r6]
            r5.<init>(r1, r2, r3, r4)
            r13.removeIncorrectCodewords(r0, r5)
            return r5
        Lc5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.getBarcodeMetadata():com.google.zxing.pdf417.decoder.BarcodeMetadata");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void removeIncorrectCodewords(com.google.zxing.pdf417.decoder.Codeword[] r6, com.google.zxing.pdf417.decoder.BarcodeMetadata r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r6.length
            if (r0 >= r1) goto L5f
            r1 = r6[r0]
            if (r1 != 0) goto Le
            goto L5c
        Le:
            int r2 = r1.getValue()
            int r2 = r2 % 30
            int r1 = r1.getRowNumber()
            int r3 = r7.getRowCount()
            r4 = 0
            if (r1 <= r3) goto L22
            r6[r0] = r4
            goto L5c
        L22:
            boolean r3 = r5.isLeft
            if (r3 != 0) goto L28
            int r1 = r1 + 2
        L28:
            int r1 = r1 % 3
            r3 = 1
            if (r1 == 0) goto L51
            if (r1 == r3) goto L3e
            r3 = 2
            if (r1 == r3) goto L33
            goto L5c
        L33:
            int r2 = r2 + 1
            int r1 = r7.getColumnCount()
            if (r2 == r1) goto L5c
            r6[r0] = r4
            goto L5c
        L3e:
            int r1 = r2 / 3
            int r3 = r7.getErrorCorrectionLevel()
            if (r1 != r3) goto L4e
            int r2 = r2 % 3
            int r1 = r7.getRowCountLowerPart()
            if (r2 == r1) goto L5c
        L4e:
            r6[r0] = r4
            goto L5c
        L51:
            int r2 = r2 * 3
            int r2 = r2 + r3
            int r1 = r7.getRowCountUpperPart()
            if (r2 == r1) goto L5c
            r6[r0] = r4
        L5c:
            int r0 = r0 + 1
            goto L6
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.removeIncorrectCodewords(com.google.zxing.pdf417.decoder.Codeword[], com.google.zxing.pdf417.decoder.BarcodeMetadata):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isLeft() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isLeft
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.isLeft():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.pdf417.decoder.DetectionResultColumn
    public java.lang.String toString() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IsLeft: "
            r0.<init>(r1)
            boolean r1 = r2.isLeft
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 10
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = super.toString()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn.toString():java.lang.String");
    }
}
