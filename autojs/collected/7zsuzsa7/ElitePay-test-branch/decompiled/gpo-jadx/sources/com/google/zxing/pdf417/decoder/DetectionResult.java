package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class DetectionResult {
    private static final int ADJUST_ROW_NUMBER_SKIP = 2;
    private final int barcodeColumnCount;
    private final BarcodeMetadata barcodeMetadata;
    private BoundingBox boundingBox;
    private final DetectionResultColumn[] detectionResultColumns;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DetectionResult(com.google.zxing.pdf417.decoder.BarcodeMetadata r2, com.google.zxing.pdf417.decoder.BoundingBox r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.barcodeMetadata = r2
            int r2 = r2.getColumnCount()
            r1.barcodeColumnCount = r2
            r1.boundingBox = r3
            int r2 = r2 + 2
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r2 = new com.google.zxing.pdf417.decoder.DetectionResultColumn[r2]
            r1.detectionResultColumns = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.<init>(com.google.zxing.pdf417.decoder.BarcodeMetadata, com.google.zxing.pdf417.decoder.BoundingBox):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.DetectionResultColumn[] getDetectionResultColumns() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r2.detectionResultColumns
            r1 = 0
            r0 = r0[r1]
            r2.adjustIndicatorColumnRowNumbers(r0)
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r2.detectionResultColumns
            int r1 = r2.barcodeColumnCount
            int r1 = r1 + 1
            r0 = r0[r1]
            r2.adjustIndicatorColumnRowNumbers(r0)
            r0 = 928(0x3a0, float:1.3E-42)
        L1a:
            int r1 = r2.adjustRowNumbers()
            if (r1 <= 0) goto L25
            if (r1 < r0) goto L23
            goto L25
        L23:
            r0 = r1
            goto L1a
        L25:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r2.detectionResultColumns
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.getDetectionResultColumns():com.google.zxing.pdf417.decoder.DetectionResultColumn[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustIndicatorColumnRowNumbers(com.google.zxing.pdf417.decoder.DetectionResultColumn r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Le
            com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r2 = (com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn) r2
            com.google.zxing.pdf417.decoder.BarcodeMetadata r0 = r1.barcodeMetadata
            r2.adjustCompleteIndicatorColumnRowNumbers(r0)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustIndicatorColumnRowNumbers(com.google.zxing.pdf417.decoder.DetectionResultColumn):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int adjustRowNumbers() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.adjustRowNumbersByRow()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            r2 = 1
            r3 = r2
        Lf:
            int r4 = r7.barcodeColumnCount
            int r4 = r4 + r2
            if (r3 >= r4) goto L34
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r4 = r7.detectionResultColumns
            r4 = r4[r3]
            com.google.zxing.pdf417.decoder.Codeword[] r4 = r4.getCodewords()
            r5 = r1
        L1d:
            int r6 = r4.length
            if (r5 >= r6) goto L31
            r6 = r4[r5]
            if (r6 != 0) goto L25
            goto L2e
        L25:
            boolean r6 = r6.hasValidRowNumber()
            if (r6 != 0) goto L2e
            r7.adjustRowNumbers(r3, r5, r4)
        L2e:
            int r5 = r5 + 1
            goto L1d
        L31:
            int r3 = r3 + 1
            goto Lf
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumbers():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int adjustRowNumbersByRow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.adjustRowNumbersFromBothRI()
            int r0 = r2.adjustRowNumbersFromLRI()
            int r1 = r2.adjustRowNumbersFromRRI()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumbersByRow():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustRowNumbersFromBothRI() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r7.detectionResultColumns
            r1 = 0
            r2 = r0[r1]
            if (r2 == 0) goto L6d
            int r3 = r7.barcodeColumnCount
            r4 = 1
            int r3 = r3 + r4
            r0 = r0[r3]
            if (r0 != 0) goto L15
            goto L6d
        L15:
            com.google.zxing.pdf417.decoder.Codeword[] r0 = r2.getCodewords()
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r2 = r7.detectionResultColumns
            int r3 = r7.barcodeColumnCount
            int r3 = r3 + r4
            r2 = r2[r3]
            com.google.zxing.pdf417.decoder.Codeword[] r2 = r2.getCodewords()
        L24:
            int r3 = r0.length
            if (r1 >= r3) goto L6d
            r3 = r0[r1]
            if (r3 == 0) goto L6a
            r5 = r2[r1]
            if (r5 == 0) goto L6a
            int r3 = r3.getRowNumber()
            r5 = r2[r1]
            int r5 = r5.getRowNumber()
            if (r3 != r5) goto L6a
            r3 = r4
        L3c:
            int r5 = r7.barcodeColumnCount
            if (r3 > r5) goto L6a
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r5 = r7.detectionResultColumns
            r5 = r5[r3]
            com.google.zxing.pdf417.decoder.Codeword[] r5 = r5.getCodewords()
            r5 = r5[r1]
            if (r5 != 0) goto L4d
            goto L67
        L4d:
            r6 = r0[r1]
            int r6 = r6.getRowNumber()
            r5.setRowNumber(r6)
            boolean r5 = r5.hasValidRowNumber()
            if (r5 != 0) goto L67
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r5 = r7.detectionResultColumns
            r5 = r5[r3]
            com.google.zxing.pdf417.decoder.Codeword[] r5 = r5.getCodewords()
            r6 = 0
            r5[r1] = r6
        L67:
            int r3 = r3 + 1
            goto L3c
        L6a:
            int r1 = r1 + 1
            goto L24
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumbersFromBothRI():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int adjustRowNumbersFromRRI() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r8.detectionResultColumns
            int r1 = r8.barcodeColumnCount
            int r2 = r1 + 1
            r2 = r0[r2]
            r3 = 0
            if (r2 != 0) goto L11
            return r3
        L11:
            int r1 = r1 + 1
            r0 = r0[r1]
            com.google.zxing.pdf417.decoder.Codeword[] r0 = r0.getCodewords()
            r1 = r3
            r2 = r1
        L1b:
            int r4 = r0.length
            if (r1 >= r4) goto L4f
            r4 = r0[r1]
            if (r4 != 0) goto L23
            goto L4c
        L23:
            int r4 = r4.getRowNumber()
            int r5 = r8.barcodeColumnCount
            int r5 = r5 + 1
            r6 = r3
        L2c:
            if (r5 <= 0) goto L4c
            r7 = 2
            if (r6 >= r7) goto L4c
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r7 = r8.detectionResultColumns
            r7 = r7[r5]
            com.google.zxing.pdf417.decoder.Codeword[] r7 = r7.getCodewords()
            r7 = r7[r1]
            if (r7 == 0) goto L49
            int r6 = adjustRowNumberIfValid(r4, r6, r7)
            boolean r7 = r7.hasValidRowNumber()
            if (r7 != 0) goto L49
            int r2 = r2 + 1
        L49:
            int r5 = r5 + (-1)
            goto L2c
        L4c:
            int r1 = r1 + 1
            goto L1b
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumbersFromRRI():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int adjustRowNumbersFromLRI() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r9.detectionResultColumns
            r1 = 0
            r0 = r0[r1]
            if (r0 != 0) goto Ld
            return r1
        Ld:
            com.google.zxing.pdf417.decoder.Codeword[] r0 = r0.getCodewords()
            r2 = r1
            r3 = r2
        L13:
            int r4 = r0.length
            if (r2 >= r4) goto L48
            r4 = r0[r2]
            if (r4 != 0) goto L1b
            goto L45
        L1b:
            int r4 = r4.getRowNumber()
            r5 = 1
            r7 = r1
            r6 = r5
        L22:
            int r8 = r9.barcodeColumnCount
            int r8 = r8 + r5
            if (r6 >= r8) goto L45
            r8 = 2
            if (r7 >= r8) goto L45
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r8 = r9.detectionResultColumns
            r8 = r8[r6]
            com.google.zxing.pdf417.decoder.Codeword[] r8 = r8.getCodewords()
            r8 = r8[r2]
            if (r8 == 0) goto L42
            int r7 = adjustRowNumberIfValid(r4, r7, r8)
            boolean r8 = r8.hasValidRowNumber()
            if (r8 != 0) goto L42
            int r3 = r3 + 1
        L42:
            int r6 = r6 + 1
            goto L22
        L45:
            int r2 = r2 + 1
            goto L13
        L48:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumbersFromLRI():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int adjustRowNumberIfValid(int r1, int r2, com.google.zxing.pdf417.decoder.Codeword r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L8
            return r2
        L8:
            boolean r0 = r3.hasValidRowNumber()
            if (r0 != 0) goto L1b
            boolean r0 = r3.isValidRowNumber(r1)
            if (r0 == 0) goto L19
            r3.setRowNumber(r1)
            r2 = 0
            goto L1b
        L19:
            int r2 = r2 + 1
        L1b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumberIfValid(int, int, com.google.zxing.pdf417.decoder.Codeword):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustRowNumbers(int r11, int r12, com.google.zxing.pdf417.decoder.Codeword[] r13) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r13[r12]
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r1 = r10.detectionResultColumns
            int r2 = r11 + (-1)
            r1 = r1[r2]
            com.google.zxing.pdf417.decoder.Codeword[] r1 = r1.getCodewords()
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r2 = r10.detectionResultColumns
            r3 = 1
            int r11 = r11 + r3
            r11 = r2[r11]
            if (r11 == 0) goto L1e
            com.google.zxing.pdf417.decoder.Codeword[] r11 = r11.getCodewords()
            goto L1f
        L1e:
            r11 = r1
        L1f:
            r2 = 14
            com.google.zxing.pdf417.decoder.Codeword[] r4 = new com.google.zxing.pdf417.decoder.Codeword[r2]
            r5 = r1[r12]
            r6 = 2
            r4[r6] = r5
            r5 = 3
            r7 = r11[r12]
            r4[r5] = r7
            r5 = 0
            if (r12 <= 0) goto L40
            int r7 = r12 + (-1)
            r8 = r13[r7]
            r4[r5] = r8
            r8 = 4
            r9 = r1[r7]
            r4[r8] = r9
            r8 = 5
            r7 = r11[r7]
            r4[r8] = r7
        L40:
            if (r12 <= r3) goto L56
            int r7 = r12 + (-2)
            r8 = r13[r7]
            r9 = 8
            r4[r9] = r8
            r8 = 10
            r9 = r1[r7]
            r4[r8] = r9
            r8 = 11
            r7 = r11[r7]
            r4[r8] = r7
        L56:
            int r7 = r13.length
            int r7 = r7 - r3
            if (r12 >= r7) goto L6a
            int r7 = r12 + 1
            r8 = r13[r7]
            r4[r3] = r8
            r3 = 6
            r8 = r1[r7]
            r4[r3] = r8
            r3 = 7
            r7 = r11[r7]
            r4[r3] = r7
        L6a:
            int r3 = r13.length
            int r3 = r3 - r6
            if (r12 >= r3) goto L81
            int r12 = r12 + r6
            r13 = r13[r12]
            r3 = 9
            r4[r3] = r13
            r13 = 12
            r1 = r1[r12]
            r4[r13] = r1
            r13 = 13
            r11 = r11[r12]
            r4[r13] = r11
        L81:
            if (r5 >= r2) goto L8f
            r11 = r4[r5]
            boolean r11 = adjustRowNumber(r0, r11)
            if (r11 == 0) goto L8c
            return
        L8c:
            int r5 = r5 + 1
            goto L81
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumbers(int, int, com.google.zxing.pdf417.decoder.Codeword[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean adjustRowNumber(com.google.zxing.pdf417.decoder.Codeword r3, com.google.zxing.pdf417.decoder.Codeword r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            boolean r1 = r4.hasValidRowNumber()
            if (r1 == 0) goto L22
            int r1 = r4.getBucket()
            int r2 = r3.getBucket()
            if (r1 != r2) goto L22
            int r4 = r4.getRowNumber()
            r3.setRowNumber(r4)
            r3 = 1
            return r3
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.adjustRowNumber(com.google.zxing.pdf417.decoder.Codeword, com.google.zxing.pdf417.decoder.Codeword):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getBarcodeColumnCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.barcodeColumnCount
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.getBarcodeColumnCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getBarcodeRowCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.BarcodeMetadata r0 = r1.barcodeMetadata
            int r0 = r0.getRowCount()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.getBarcodeRowCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getBarcodeECLevel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.BarcodeMetadata r0 = r1.barcodeMetadata
            int r0 = r0.getErrorCorrectionLevel()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.getBarcodeECLevel():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBoundingBox(com.google.zxing.pdf417.decoder.BoundingBox r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.boundingBox = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.setBoundingBox(com.google.zxing.pdf417.decoder.BoundingBox):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.BoundingBox getBoundingBox() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.BoundingBox r0 = r1.boundingBox
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.getBoundingBox():com.google.zxing.pdf417.decoder.BoundingBox");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setDetectionResultColumn(int r2, com.google.zxing.pdf417.decoder.DetectionResultColumn r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r1.detectionResultColumns
            r0[r2] = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.setDetectionResultColumn(int, com.google.zxing.pdf417.decoder.DetectionResultColumn):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.DetectionResultColumn getDetectionResultColumn(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r1.detectionResultColumns
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.getDetectionResultColumn(int):com.google.zxing.pdf417.decoder.DetectionResultColumn");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r0 = r7.detectionResultColumns
            r1 = 0
            r2 = r0[r1]
            if (r2 != 0) goto L12
            int r2 = r7.barcodeColumnCount
            int r2 = r2 + 1
            r2 = r0[r2]
        L12:
            java.util.Formatter r0 = new java.util.Formatter
            r0.<init>()
            r3 = r1
        L18:
            com.google.zxing.pdf417.decoder.Codeword[] r4 = r2.getCodewords()
            int r4 = r4.length
            if (r3 >= r4) goto L75
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "CW %3d:"
            r0.format(r5, r4)
            r4 = r1
        L2d:
            int r5 = r7.barcodeColumnCount
            int r5 = r5 + 2
            if (r4 >= r5) goto L6b
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r5 = r7.detectionResultColumns
            r5 = r5[r4]
            java.lang.String r6 = "    |   "
            if (r5 != 0) goto L41
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r0.format(r6, r5)
            goto L68
        L41:
            com.google.zxing.pdf417.decoder.Codeword[] r5 = r5.getCodewords()
            r5 = r5[r3]
            if (r5 != 0) goto L4f
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r0.format(r6, r5)
            goto L68
        L4f:
            int r6 = r5.getRowNumber()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r5 = r5.getValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r6, r5}
            java.lang.String r6 = " %3d|%3d"
            r0.format(r6, r5)
        L68:
            int r4 = r4 + 1
            goto L2d
        L6b:
            java.lang.String r4 = "%n"
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r0.format(r4, r5)
            int r3 = r3 + 1
            goto L18
        L75:
            java.lang.String r1 = r0.toString()
            r0.close()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DetectionResult.toString():java.lang.String");
    }
}
