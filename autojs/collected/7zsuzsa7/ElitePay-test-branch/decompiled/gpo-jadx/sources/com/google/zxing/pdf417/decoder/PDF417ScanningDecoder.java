package com.google.zxing.pdf417.decoder;

import com.google.zxing.pdf417.decoder.ec.ErrorCorrection;

/* JADX INFO: loaded from: classes2.dex */
public final class PDF417ScanningDecoder {
    private static final int CODEWORD_SKEW_SIZE = 2;
    private static final int MAX_EC_CODEWORDS = 512;
    private static final int MAX_ERRORS = 3;
    private static final ErrorCorrection errorCorrection;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean checkCodewordSkew(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 + (-2)
            if (r2 > r1) goto Lf
            int r3 = r3 + 2
            if (r1 > r3) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.checkCodewordSkew(int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getNumberOfECCodeWords(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            int r1 = r0 << r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getNumberOfECCodeWords(int):int");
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
            com.google.zxing.pdf417.decoder.ec.ErrorCorrection r0 = new com.google.zxing.pdf417.decoder.ec.ErrorCorrection
            r0.<init>()
            com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.errorCorrection = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PDF417ScanningDecoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.common.DecoderResult decode(com.google.zxing.common.BitMatrix r22, com.google.zxing.ResultPoint r23, com.google.zxing.ResultPoint r24, com.google.zxing.ResultPoint r25, com.google.zxing.ResultPoint r26, int r27, int r28) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.decode(com.google.zxing.common.BitMatrix, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int, int):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.pdf417.decoder.DetectionResult merge(com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r2, com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r3) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto Lb
            if (r3 != 0) goto Lb
            return r0
        Lb:
            com.google.zxing.pdf417.decoder.BarcodeMetadata r1 = getBarcodeMetadata(r2, r3)
            if (r1 != 0) goto L12
            return r0
        L12:
            com.google.zxing.pdf417.decoder.BoundingBox r2 = adjustBoundingBox(r2)
            com.google.zxing.pdf417.decoder.BoundingBox r3 = adjustBoundingBox(r3)
            com.google.zxing.pdf417.decoder.BoundingBox r2 = com.google.zxing.pdf417.decoder.BoundingBox.merge(r2, r3)
            com.google.zxing.pdf417.decoder.DetectionResult r3 = new com.google.zxing.pdf417.decoder.DetectionResult
            r3.<init>(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.merge(com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn, com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn):com.google.zxing.pdf417.decoder.DetectionResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.pdf417.decoder.BoundingBox adjustBoundingBox(com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r8) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 != 0) goto L9
            return r0
        L9:
            int[] r1 = r8.getRowHeights()
            if (r1 != 0) goto L10
            return r0
        L10:
            int r0 = getMax(r1)
            int r2 = r1.length
            r3 = 0
            r4 = r3
            r5 = r4
        L18:
            if (r4 >= r2) goto L25
            r6 = r1[r4]
            int r7 = r0 - r6
            int r5 = r5 + r7
            if (r6 <= 0) goto L22
            goto L25
        L22:
            int r4 = r4 + 1
            goto L18
        L25:
            com.google.zxing.pdf417.decoder.Codeword[] r2 = r8.getCodewords()
            r4 = r3
        L2a:
            if (r5 <= 0) goto L35
            r6 = r2[r4]
            if (r6 != 0) goto L35
            int r5 = r5 + (-1)
            int r4 = r4 + 1
            goto L2a
        L35:
            int r4 = r1.length
            int r4 = r4 + (-1)
        L38:
            if (r4 < 0) goto L45
            r6 = r1[r4]
            int r7 = r0 - r6
            int r3 = r3 + r7
            if (r6 <= 0) goto L42
            goto L45
        L42:
            int r4 = r4 + (-1)
            goto L38
        L45:
            int r0 = r2.length
            int r0 = r0 + (-1)
        L48:
            if (r3 <= 0) goto L53
            r1 = r2[r0]
            if (r1 != 0) goto L53
            int r3 = r3 + (-1)
            int r0 = r0 + (-1)
            goto L48
        L53:
            com.google.zxing.pdf417.decoder.BoundingBox r0 = r8.getBoundingBox()
            boolean r8 = r8.isLeft()
            com.google.zxing.pdf417.decoder.BoundingBox r8 = r0.addMissingRows(r5, r3, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.adjustBoundingBox(com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn):com.google.zxing.pdf417.decoder.BoundingBox");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getMax(int[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            r1 = -1
            r2 = 0
        L8:
            if (r2 >= r0) goto L13
            r3 = r4[r2]
            int r1 = java.lang.Math.max(r1, r3)
            int r2 = r2 + 1
            goto L8
        L13:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getMax(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.pdf417.decoder.BarcodeMetadata getBarcodeMetadata(com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r3, com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 == 0) goto L38
            com.google.zxing.pdf417.decoder.BarcodeMetadata r3 = r3.getBarcodeMetadata()
            if (r3 != 0) goto Lf
            goto L38
        Lf:
            if (r4 == 0) goto L37
            com.google.zxing.pdf417.decoder.BarcodeMetadata r4 = r4.getBarcodeMetadata()
            if (r4 != 0) goto L18
            goto L37
        L18:
            int r1 = r3.getColumnCount()
            int r2 = r4.getColumnCount()
            if (r1 == r2) goto L37
            int r1 = r3.getErrorCorrectionLevel()
            int r2 = r4.getErrorCorrectionLevel()
            if (r1 == r2) goto L37
            int r1 = r3.getRowCount()
            int r4 = r4.getRowCount()
            if (r1 == r4) goto L37
            return r0
        L37:
            return r3
        L38:
            if (r4 != 0) goto L3b
            goto L3f
        L3b:
            com.google.zxing.pdf417.decoder.BarcodeMetadata r0 = r4.getBarcodeMetadata()
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getBarcodeMetadata(com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn, com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn):com.google.zxing.pdf417.decoder.BarcodeMetadata");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn getRowIndicatorColumn(com.google.zxing.common.BitMatrix r15, com.google.zxing.pdf417.decoder.BoundingBox r16, com.google.zxing.ResultPoint r17, boolean r18, int r19, int r20) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8 = r18
            com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn r9 = new com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn
            r10 = r16
            r9.<init>(r10, r8)
            r0 = 0
            r11 = r0
        L10:
            r0 = 2
            if (r11 >= r0) goto L59
            if (r11 != 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = -1
        L18:
            r12 = r0
            float r0 = r17.getX()
            int r0 = (int) r0
            float r1 = r17.getY()
            int r1 = (int) r1
            r13 = r0
            r14 = r1
        L25:
            int r0 = r16.getMaxY()
            if (r14 > r0) goto L56
            int r0 = r16.getMinY()
            if (r14 < r0) goto L56
            r1 = 0
            int r2 = r15.getWidth()
            r0 = r15
            r3 = r18
            r4 = r13
            r5 = r14
            r6 = r19
            r7 = r20
            com.google.zxing.pdf417.decoder.Codeword r0 = detectCodeword(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto L54
            r9.setCodeword(r14, r0)
            if (r8 == 0) goto L4f
            int r0 = r0.getStartX()
            goto L53
        L4f:
            int r0 = r0.getEndX()
        L53:
            r13 = r0
        L54:
            int r14 = r14 + r12
            goto L25
        L56:
            int r11 = r11 + 1
            goto L10
        L59:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getRowIndicatorColumn(com.google.zxing.common.BitMatrix, com.google.zxing.pdf417.decoder.BoundingBox, com.google.zxing.ResultPoint, boolean, int, int):com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void adjustCodewordCount(com.google.zxing.pdf417.decoder.DetectionResult r5, com.google.zxing.pdf417.decoder.BarcodeValue[][] r6) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r6[r0]
            r2 = 1
            r1 = r1[r2]
            int[] r1 = r1.getValue()
            int r3 = r5.getBarcodeColumnCount()
            int r4 = r5.getBarcodeRowCount()
            int r3 = r3 * r4
            int r5 = r5.getBarcodeECLevel()
            int r5 = getNumberOfECCodeWords(r5)
            int r3 = r3 - r5
            int r5 = r1.length
            if (r5 != 0) goto L37
            if (r3 < r2) goto L32
            r5 = 928(0x3a0, float:1.3E-42)
            if (r3 > r5) goto L32
            r5 = r6[r0]
            r5 = r5[r2]
            r5.setValue(r3)
            goto L42
        L32:
            com.google.zxing.NotFoundException r5 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r5
        L37:
            r5 = r1[r0]
            if (r5 == r3) goto L42
            r5 = r6[r0]
            r5 = r5[r2]
            r5.setValue(r3)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.adjustCodewordCount(com.google.zxing.pdf417.decoder.DetectionResult, com.google.zxing.pdf417.decoder.BarcodeValue[][]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.DecoderResult createDecoderResult(com.google.zxing.pdf417.decoder.DetectionResult r12) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException, com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.BarcodeValue[][] r0 = createBarcodeMatrix(r12)
            adjustCodewordCount(r12, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r12.getBarcodeRowCount()
            int r3 = r12.getBarcodeColumnCount()
            int r2 = r2 * r3
            int[] r2 = new int[r2]
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = 0
            r6 = r5
        L28:
            int r7 = r12.getBarcodeRowCount()
            if (r6 >= r7) goto L68
            r7 = r5
        L2f:
            int r8 = r12.getBarcodeColumnCount()
            if (r7 >= r8) goto L65
            r8 = r0[r6]
            int r9 = r7 + 1
            r8 = r8[r9]
            int[] r8 = r8.getValue()
            int r10 = r12.getBarcodeColumnCount()
            int r10 = r10 * r6
            int r10 = r10 + r7
            int r7 = r8.length
            if (r7 != 0) goto L50
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r1.add(r7)
            goto L63
        L50:
            int r7 = r8.length
            r11 = 1
            if (r7 != r11) goto L59
            r7 = r8[r5]
            r2[r10] = r7
            goto L63
        L59:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r4.add(r7)
            r3.add(r8)
        L63:
            r7 = r9
            goto L2f
        L65:
            int r6 = r6 + 1
            goto L28
        L68:
            int r0 = r3.size()
            int[][] r6 = new int[r0][]
        L6e:
            if (r5 >= r0) goto L7b
            java.lang.Object r7 = r3.get(r5)
            int[] r7 = (int[]) r7
            r6[r5] = r7
            int r5 = r5 + 1
            goto L6e
        L7b:
            int r12 = r12.getBarcodeECLevel()
            int[] r0 = com.google.zxing.pdf417.PDF417Common.toIntArray(r1)
            int[] r1 = com.google.zxing.pdf417.PDF417Common.toIntArray(r4)
            com.google.zxing.common.DecoderResult r12 = createDecoderResultFromAmbiguousValues(r12, r2, r0, r1, r6)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.createDecoderResult(com.google.zxing.pdf417.decoder.DetectionResult):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.DecoderResult createDecoderResultFromAmbiguousValues(int r8, int[] r9, int[] r10, int[] r11, int[][] r12) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.length
            int[] r1 = new int[r0]
            r2 = 100
        La:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L4c
            r2 = 0
            r4 = r2
        L10:
            if (r4 >= r0) goto L1f
            r5 = r11[r4]
            r6 = r12[r4]
            r7 = r1[r4]
            r6 = r6[r7]
            r9[r5] = r6
            int r4 = r4 + 1
            goto L10
        L1f:
            com.google.zxing.common.DecoderResult r8 = decodeCodewords(r9, r8, r10)     // Catch: com.google.zxing.ChecksumException -> L24
            return r8
        L24:
            if (r0 == 0) goto L47
            r4 = r2
        L27:
            if (r4 >= r0) goto L45
            r5 = r1[r4]
            r6 = r12[r4]
            int r6 = r6.length
            int r6 = r6 + (-1)
            if (r5 >= r6) goto L37
            int r5 = r5 + 1
            r1[r4] = r5
            goto L45
        L37:
            r1[r4] = r2
            int r5 = r0 + (-1)
            if (r4 == r5) goto L40
            int r4 = r4 + 1
            goto L27
        L40:
            com.google.zxing.ChecksumException r8 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r8
        L45:
            r2 = r3
            goto La
        L47:
            com.google.zxing.ChecksumException r8 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r8
        L4c:
            com.google.zxing.ChecksumException r8 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.createDecoderResultFromAmbiguousValues(int, int[], int[], int[], int[][]):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.pdf417.decoder.BarcodeValue[][] createBarcodeMatrix(com.google.zxing.pdf417.decoder.DetectionResult r11) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.getBarcodeRowCount()
            int r1 = r11.getBarcodeColumnCount()
            r2 = 2
            int r1 = r1 + r2
            int[] r2 = new int[r2]
            r3 = 1
            r2[r3] = r1
            r1 = 0
            r2[r1] = r0
            java.lang.Class<com.google.zxing.pdf417.decoder.BarcodeValue> r0 = com.google.zxing.pdf417.decoder.BarcodeValue.class
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r2)
            com.google.zxing.pdf417.decoder.BarcodeValue[][] r0 = (com.google.zxing.pdf417.decoder.BarcodeValue[][]) r0
            r2 = r1
        L20:
            int r3 = r0.length
            if (r2 >= r3) goto L36
            r3 = r1
        L24:
            r4 = r0[r2]
            int r5 = r4.length
            if (r3 >= r5) goto L33
            com.google.zxing.pdf417.decoder.BarcodeValue r5 = new com.google.zxing.pdf417.decoder.BarcodeValue
            r5.<init>()
            r4[r3] = r5
            int r3 = r3 + 1
            goto L24
        L33:
            int r2 = r2 + 1
            goto L20
        L36:
            com.google.zxing.pdf417.decoder.DetectionResultColumn[] r11 = r11.getDetectionResultColumns()
            int r2 = r11.length
            r3 = r1
            r4 = r3
        L3d:
            if (r3 >= r2) goto L71
            r5 = r11[r3]
            if (r5 == 0) goto L6c
            com.google.zxing.pdf417.decoder.Codeword[] r5 = r5.getCodewords()
            int r6 = r5.length
            r7 = r1
        L49:
            if (r7 >= r6) goto L6c
            r8 = r5[r7]
            if (r8 == 0) goto L69
            int r9 = r8.getRowNumber()
            if (r9 < 0) goto L69
            int r10 = r0.length
            if (r9 >= r10) goto L64
            r9 = r0[r9]
            r9 = r9[r4]
            int r8 = r8.getValue()
            r9.setValue(r8)
            goto L69
        L64:
            com.google.zxing.FormatException r11 = com.google.zxing.FormatException.getFormatInstance()
            throw r11
        L69:
            int r7 = r7 + 1
            goto L49
        L6c:
            int r4 = r4 + 1
            int r3 = r3 + 1
            goto L3d
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.createBarcodeMatrix(com.google.zxing.pdf417.decoder.DetectionResult):com.google.zxing.pdf417.decoder.BarcodeValue[][]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isValidBarcodeColumn(com.google.zxing.pdf417.decoder.DetectionResult r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L10
            int r1 = r1.getBarcodeColumnCount()
            r0 = 1
            int r1 = r1 + r0
            if (r2 > r1) goto L10
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.isValidBarcodeColumn(com.google.zxing.pdf417.decoder.DetectionResult, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getStartColumn(com.google.zxing.pdf417.decoder.DetectionResult r6, int r7, int r8, boolean r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 == 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = -1
        La:
            int r1 = r7 - r0
            boolean r2 = isValidBarcodeColumn(r6, r1)
            if (r2 == 0) goto L1b
            com.google.zxing.pdf417.decoder.DetectionResultColumn r2 = r6.getDetectionResultColumn(r1)
            com.google.zxing.pdf417.decoder.Codeword r2 = r2.getCodeword(r8)
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L2a
            if (r9 == 0) goto L25
            int r6 = r2.getEndX()
            goto L29
        L25:
            int r6 = r2.getStartX()
        L29:
            return r6
        L2a:
            com.google.zxing.pdf417.decoder.DetectionResultColumn r2 = r6.getDetectionResultColumn(r7)
            com.google.zxing.pdf417.decoder.Codeword r2 = r2.getCodewordNearby(r8)
            if (r2 == 0) goto L40
            if (r9 == 0) goto L3b
            int r6 = r2.getStartX()
            goto L3f
        L3b:
            int r6 = r2.getEndX()
        L3f:
            return r6
        L40:
            boolean r3 = isValidBarcodeColumn(r6, r1)
            if (r3 == 0) goto L4e
            com.google.zxing.pdf417.decoder.DetectionResultColumn r1 = r6.getDetectionResultColumn(r1)
            com.google.zxing.pdf417.decoder.Codeword r2 = r1.getCodewordNearby(r8)
        L4e:
            if (r2 == 0) goto L5c
            if (r9 == 0) goto L57
            int r6 = r2.getEndX()
            goto L5b
        L57:
            int r6 = r2.getStartX()
        L5b:
            return r6
        L5c:
            r8 = 0
            r1 = r8
        L5e:
            int r7 = r7 - r0
            boolean r2 = isValidBarcodeColumn(r6, r7)
            if (r2 == 0) goto L93
            com.google.zxing.pdf417.decoder.DetectionResultColumn r2 = r6.getDetectionResultColumn(r7)
            com.google.zxing.pdf417.decoder.Codeword[] r2 = r2.getCodewords()
            int r3 = r2.length
            r4 = r8
        L6f:
            if (r4 >= r3) goto L90
            r5 = r2[r4]
            if (r5 == 0) goto L8d
            if (r9 == 0) goto L7c
            int r6 = r5.getEndX()
            goto L80
        L7c:
            int r6 = r5.getStartX()
        L80:
            int r0 = r0 * r1
            int r7 = r5.getEndX()
            int r8 = r5.getStartX()
            int r7 = r7 - r8
            int r0 = r0 * r7
            int r6 = r6 + r0
            return r6
        L8d:
            int r4 = r4 + 1
            goto L6f
        L90:
            int r1 = r1 + 1
            goto L5e
        L93:
            com.google.zxing.pdf417.decoder.BoundingBox r6 = r6.getBoundingBox()
            if (r9 == 0) goto L9e
            int r6 = r6.getMinX()
            goto La2
        L9e:
            int r6 = r6.getMaxX()
        La2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getStartColumn(com.google.zxing.pdf417.decoder.DetectionResult, int, int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.pdf417.decoder.Codeword detectCodeword(com.google.zxing.common.BitMatrix r7, int r8, int r9, boolean r10, int r11, int r12, int r13, int r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r11 = adjustCodewordStartColumn(r7, r8, r9, r10, r11, r12)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            int[] r7 = getModuleBitCount(r0, r1, r2, r3, r4, r5)
            r8 = 0
            if (r7 != 0) goto L17
            return r8
        L17:
            int r9 = com.google.zxing.pdf417.PDF417Common.getBitCountSum(r7)
            if (r10 == 0) goto L20
            int r10 = r11 + r9
            goto L3e
        L20:
            r10 = 0
        L21:
            int r12 = r7.length
            int r12 = r12 / 2
            if (r10 >= r12) goto L39
            r12 = r7[r10]
            int r0 = r7.length
            int r0 = r0 + (-1)
            int r0 = r0 - r10
            r0 = r7[r0]
            r7[r10] = r0
            int r0 = r7.length
            int r0 = r0 + (-1)
            int r0 = r0 - r10
            r7[r0] = r12
            int r10 = r10 + 1
            goto L21
        L39:
            int r10 = r11 - r9
            r6 = r11
            r11 = r10
            r10 = r6
        L3e:
            boolean r9 = checkCodewordSkew(r9, r13, r14)
            if (r9 != 0) goto L45
            return r8
        L45:
            int r7 = com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.getDecodedValue(r7)
            int r9 = com.google.zxing.pdf417.PDF417Common.getCodeword(r7)
            r12 = -1
            if (r9 != r12) goto L51
            return r8
        L51:
            com.google.zxing.pdf417.decoder.Codeword r8 = new com.google.zxing.pdf417.decoder.Codeword
            int r7 = getCodewordBucketNumber(r7)
            r8.<init>(r11, r10, r7, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.detectCodeword(com.google.zxing.common.BitMatrix, int, int, boolean, int, int, int, int):com.google.zxing.pdf417.decoder.Codeword");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] getModuleBitCount(com.google.zxing.common.BitMatrix r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto Le
            r3 = r2
            goto Lf
        Le:
            r3 = -1
        Lf:
            r4 = 0
            r5 = r10
        L11:
            if (r10 == 0) goto L15
            if (r11 < r9) goto L19
        L15:
            if (r10 != 0) goto L2d
            if (r11 < r8) goto L2d
        L19:
            if (r4 >= r0) goto L2d
            boolean r6 = r7.get(r11, r12)
            if (r6 != r5) goto L28
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto L11
        L28:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto L11
        L2d:
            if (r4 == r0) goto L3d
            if (r10 == 0) goto L33
            if (r11 == r9) goto L37
        L33:
            if (r10 != 0) goto L3b
            if (r11 != r8) goto L3b
        L37:
            r7 = 7
            if (r4 != r7) goto L3b
            goto L3d
        L3b:
            r7 = 0
            return r7
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getModuleBitCount(com.google.zxing.common.BitMatrix, int, int, boolean, int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int adjustCodewordStartColumn(com.google.zxing.common.BitMatrix r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 == 0) goto L9
            r0 = -1
            goto La
        L9:
            r0 = 1
        La:
            r1 = 0
            r2 = r9
        Lc:
            r3 = 2
            if (r1 >= r3) goto L2e
        Lf:
            if (r8 == 0) goto L13
            if (r2 >= r6) goto L17
        L13:
            if (r8 != 0) goto L28
            if (r2 >= r7) goto L28
        L17:
            boolean r4 = r5.get(r2, r10)
            if (r8 != r4) goto L28
            int r4 = r9 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L26
            return r9
        L26:
            int r2 = r2 + r0
            goto Lf
        L28:
            int r0 = -r0
            r8 = r8 ^ 1
            int r1 = r1 + 1
            goto Lc
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.adjustCodewordStartColumn(com.google.zxing.common.BitMatrix, int, int, boolean, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.DecoderResult decodeCodewords(int[] r2, int r3, int[] r4) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.length
            if (r0 == 0) goto L2c
            int r0 = r3 + 1
            r1 = 1
            int r0 = r1 << r0
            int r1 = correctErrors(r2, r4, r0)
            verifyCodewordCount(r2, r0)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            com.google.zxing.common.DecoderResult r2 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decode(r2, r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r2.setErrorsCorrected(r3)
            int r3 = r4.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.setErasures(r3)
            return r2
        L2c:
            com.google.zxing.FormatException r2 = com.google.zxing.FormatException.getFormatInstance()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.decodeCodewords(int[], int, int[]):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int correctErrors(int[] r2, int[] r3, int r4) throws com.google.zxing.ChecksumException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Le
            int r0 = r3.length
            int r1 = r4 / 2
            int r1 = r1 + 3
            if (r0 > r1) goto L1b
        Le:
            if (r4 < 0) goto L1b
            r0 = 512(0x200, float:7.17E-43)
            if (r4 > r0) goto L1b
            com.google.zxing.pdf417.decoder.ec.ErrorCorrection r0 = com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.errorCorrection
            int r2 = r0.decode(r2, r4, r3)
            return r2
        L1b:
            com.google.zxing.ChecksumException r2 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.correctErrors(int[], int[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void verifyCodewordCount(int[] r3, int r4) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length
            r1 = 4
            if (r0 < r1) goto L24
            r0 = 0
            r1 = r3[r0]
            int r2 = r3.length
            if (r1 > r2) goto L1f
            if (r1 != 0) goto L1e
            int r1 = r3.length
            if (r4 >= r1) goto L19
            int r1 = r3.length
            int r1 = r1 - r4
            r3[r0] = r1
            goto L1e
        L19:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L1e:
            return
        L1f:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L24:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.verifyCodewordCount(int[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] getBitCountForCodeword(int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            int[] r0 = new int[r0]
            r1 = 0
            r2 = 7
        Lb:
            r3 = r4 & 1
            if (r3 == r1) goto L15
            int r2 = r2 + (-1)
            if (r2 >= 0) goto L14
            return r0
        L14:
            r1 = r3
        L15:
            r3 = r0[r2]
            int r3 = r3 + 1
            r0[r2] = r3
            int r4 = r4 >> 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getBitCountForCodeword(int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getCodewordBucketNumber(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r1 = getBitCountForCodeword(r1)
            int r1 = getCodewordBucketNumber(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getCodewordBucketNumber(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getCodewordBucketNumber(int[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r0 = r2[r0]
            r1 = 2
            r1 = r2[r1]
            int r0 = r0 - r1
            r1 = 4
            r1 = r2[r1]
            int r0 = r0 + r1
            r1 = 6
            r2 = r2[r1]
            int r0 = r0 - r2
            int r0 = r0 + 9
            int r0 = r0 % 9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.getCodewordBucketNumber(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String toString(com.google.zxing.pdf417.decoder.BarcodeValue[][] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Formatter r0 = new java.util.Formatter
            r0.<init>()
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r7.length
            if (r2 >= r3) goto L5f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "Row %2d: "
            r0.format(r4, r3)
            r3 = r1
        L1d:
            r4 = r7[r2]
            int r5 = r4.length
            if (r3 >= r5) goto L55
            r4 = r4[r3]
            int[] r5 = r4.getValue()
            int r5 = r5.length
            if (r5 != 0) goto L35
            r4 = 0
            r5 = r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.String r5 = "        "
            r0.format(r5, r4)
            goto L52
        L35:
            int[] r5 = r4.getValue()
            r5 = r5[r1]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int[] r6 = r4.getValue()
            r6 = r6[r1]
            java.lang.Integer r4 = r4.getConfidence(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "%4d(%2d)"
            r0.format(r5, r4)
        L52:
            int r3 = r3 + 1
            goto L1d
        L55:
            java.lang.String r3 = "%n"
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r0.format(r3, r4)
            int r2 = r2 + 1
            goto Lc
        L5f:
            java.lang.String r7 = r0.toString()
            r0.close()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.toString(com.google.zxing.pdf417.decoder.BarcodeValue[][]):java.lang.String");
    }
}
