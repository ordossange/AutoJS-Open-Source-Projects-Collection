package com.google.zxing.aztec.detector;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes.dex */
public final class Detector {
    private static final int[] EXPECTED_CORNER_BITS;
    private boolean compact;
    private final BitMatrix image;
    private int nbCenterLayers;
    private int nbDataBlocks;
    private int nbLayers;
    private int shift;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Detector(com.google.zxing.common.BitMatrix r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.image = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.aztec.AztecDetectorResult detect() throws com.google.zxing.NotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.aztec.AztecDetectorResult r0 = r1.detect(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.detect():com.google.zxing.aztec.AztecDetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.aztec.AztecDetectorResult detect(boolean r14) throws com.google.zxing.NotFoundException {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.detector.Detector$Point r0 = r13.getMatrixCenter()
            com.google.zxing.ResultPoint[] r6 = r13.getBullsEyeCorners(r0)
            if (r14 == 0) goto L19
            r0 = 0
            r1 = r6[r0]
            r2 = 2
            r3 = r6[r2]
            r6[r0] = r3
            r6[r2] = r1
        L19:
            r13.extractParameters(r6)
            com.google.zxing.common.BitMatrix r1 = r13.image
            int r0 = r13.shift
            int r2 = r0 % 4
            r2 = r6[r2]
            int r3 = r0 + 1
            int r3 = r3 % 4
            r3 = r6[r3]
            int r4 = r0 + 2
            int r4 = r4 % 4
            r4 = r6[r4]
            int r0 = r0 + 3
            int r0 = r0 % 4
            r5 = r6[r0]
            r0 = r13
            com.google.zxing.common.BitMatrix r8 = r0.sampleGrid(r1, r2, r3, r4, r5)
            com.google.zxing.ResultPoint[] r9 = r13.getMatrixCornerPoints(r6)
            com.google.zxing.aztec.AztecDetectorResult r0 = new com.google.zxing.aztec.AztecDetectorResult
            boolean r10 = r13.compact
            int r11 = r13.nbDataBlocks
            int r12 = r13.nbLayers
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.detect(boolean):com.google.zxing.aztec.AztecDetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void extractParameters(com.google.zxing.ResultPoint[] r9) throws com.google.zxing.NotFoundException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r9[r0]
            boolean r1 = r8.isValid(r1)
            if (r1 == 0) goto L9e
            r1 = 1
            r2 = r9[r1]
            boolean r2 = r8.isValid(r2)
            if (r2 == 0) goto L9e
            r2 = 2
            r3 = r9[r2]
            boolean r3 = r8.isValid(r3)
            if (r3 == 0) goto L9e
            r3 = 3
            r4 = r9[r3]
            boolean r4 = r8.isValid(r4)
            if (r4 == 0) goto L9e
            int r4 = r8.nbCenterLayers
            int r4 = r4 * r2
            r5 = r9[r0]
            r6 = r9[r1]
            int r5 = r8.sampleLine(r5, r6, r4)
            r6 = r9[r1]
            r7 = r9[r2]
            int r6 = r8.sampleLine(r6, r7, r4)
            r2 = r9[r2]
            r7 = r9[r3]
            int r2 = r8.sampleLine(r2, r7, r4)
            r3 = r9[r3]
            r9 = r9[r0]
            int r9 = r8.sampleLine(r3, r9, r4)
            int[] r9 = new int[]{r5, r6, r2, r9}
            int r2 = getRotation(r9, r4)
            r8.shift = r2
            r2 = 0
        L58:
            r4 = 4
            if (r0 >= r4) goto L7e
            int r5 = r8.shift
            int r5 = r5 + r0
            int r5 = r5 % r4
            r4 = r9[r5]
            boolean r5 = r8.compact
            if (r5 == 0) goto L6d
            r5 = 7
            long r2 = r2 << r5
            int r4 = r4 >> 1
            r4 = r4 & 127(0x7f, float:1.78E-43)
            long r4 = (long) r4
            goto L7a
        L6d:
            r5 = 10
            long r2 = r2 << r5
            int r5 = r4 >> 2
            r5 = r5 & 992(0x3e0, float:1.39E-42)
            int r4 = r4 >> 1
            r4 = r4 & 31
            int r5 = r5 + r4
            long r4 = (long) r5
        L7a:
            long r2 = r2 + r4
            int r0 = r0 + 1
            goto L58
        L7e:
            boolean r9 = r8.compact
            int r9 = getCorrectedParameterData(r2, r9)
            boolean r0 = r8.compact
            if (r0 == 0) goto L93
            int r0 = r9 >> 6
            int r0 = r0 + r1
            r8.nbLayers = r0
            r9 = r9 & 63
            int r9 = r9 + r1
            r8.nbDataBlocks = r9
            goto L9d
        L93:
            int r0 = r9 >> 11
            int r0 = r0 + r1
            r8.nbLayers = r0
            r9 = r9 & 2047(0x7ff, float:2.868E-42)
            int r9 = r9 + r1
            r8.nbDataBlocks = r9
        L9d:
            return
        L9e:
            com.google.zxing.NotFoundException r9 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.extractParameters(com.google.zxing.ResultPoint[]):void");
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
            r0 = 2107(0x83b, float:2.953E-42)
            r1 = 1799(0x707, float:2.521E-42)
            r2 = 3808(0xee0, float:5.336E-42)
            r3 = 476(0x1dc, float:6.67E-43)
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.zxing.aztec.detector.Detector.EXPECTED_CORNER_BITS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getRotation(int[] r6, int r7) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 0
            r2 = r1
            r3 = r2
        L9:
            r4 = 2
            if (r2 >= r0) goto L1d
            r5 = r6[r2]
            int r4 = r7 + (-2)
            int r4 = r5 >> r4
            int r4 = r4 << 1
            r5 = r5 & 1
            int r4 = r4 + r5
            int r3 = r3 << 3
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L9
        L1d:
            r6 = r3 & 1
            int r6 = r6 << 11
            int r7 = r3 >> 1
            int r6 = r6 + r7
        L24:
            r7 = 4
            if (r1 >= r7) goto L36
            int[] r7 = com.google.zxing.aztec.detector.Detector.EXPECTED_CORNER_BITS
            r7 = r7[r1]
            r7 = r7 ^ r6
            int r7 = java.lang.Integer.bitCount(r7)
            if (r7 > r4) goto L33
            return r1
        L33:
            int r1 = r1 + 1
            goto L24
        L36:
            com.google.zxing.NotFoundException r6 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getRotation(int[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getCorrectedParameterData(long r5, boolean r7) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            if (r7 == 0) goto Lb
            r7 = 7
            r1 = 2
            goto Le
        Lb:
            r7 = 10
            r1 = r0
        Le:
            int r2 = r7 - r1
            int[] r3 = new int[r7]
            int r7 = r7 + (-1)
        L14:
            if (r7 < 0) goto L1f
            int r4 = (int) r5
            r4 = r4 & 15
            r3[r7] = r4
            long r5 = r5 >> r0
            int r7 = r7 + (-1)
            goto L14
        L1f:
            com.google.zxing.common.reedsolomon.ReedSolomonDecoder r5 = new com.google.zxing.common.reedsolomon.ReedSolomonDecoder     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L36
            com.google.zxing.common.reedsolomon.GenericGF r6 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_PARAM     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L36
            r5.<init>(r6)     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L36
            r5.decode(r3, r2)     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L36
            r5 = 0
            r6 = r5
        L2b:
            if (r5 >= r1) goto L35
            int r6 = r6 << 4
            r7 = r3[r5]
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto L2b
        L35:
            return r6
        L36:
            com.google.zxing.NotFoundException r5 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getCorrectedParameterData(long, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint[] getBullsEyeCorners(com.google.zxing.aztec.detector.Detector.Point r15) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getBullsEyeCorners(com.google.zxing.aztec.detector.Detector$Point):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.aztec.detector.Detector.Point getMatrixCenter() {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getMatrixCenter():com.google.zxing.aztec.detector.Detector$Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint[] getMatrixCornerPoints(com.google.zxing.ResultPoint[] r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.nbCenterLayers
            int r0 = r0 * 2
            float r0 = (float) r0
            int r1 = r2.getDimension()
            float r1 = (float) r1
            com.google.zxing.ResultPoint[] r3 = expandSquare(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getMatrixCornerPoints(com.google.zxing.ResultPoint[]):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.common.BitMatrix sampleGrid(com.google.zxing.common.BitMatrix r21, com.google.zxing.ResultPoint r22, com.google.zxing.ResultPoint r23, com.google.zxing.ResultPoint r24, com.google.zxing.ResultPoint r25) throws com.google.zxing.NotFoundException {
        /*
            r20 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r21
            com.google.zxing.common.GridSampler r0 = com.google.zxing.common.GridSampler.getInstance()
            int r4 = r20.getDimension()
            r3 = r4
            r2 = r4
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r6 = r4 / r5
            r15 = r20
            int r8 = r15.nbCenterLayers
            float r4 = (float) r8
            float r5 = r6 - r4
            r7 = r5
            r4 = r5
            r10 = r5
            float r8 = (float) r8
            float r6 = r6 + r8
            r8 = r6
            r9 = r6
            r11 = r6
            float r12 = r22.getX()
            float r13 = r22.getY()
            float r14 = r23.getX()
            float r16 = r23.getY()
            r15 = r16
            float r16 = r24.getX()
            float r17 = r24.getY()
            float r18 = r25.getX()
            float r19 = r25.getY()
            com.google.zxing.common.BitMatrix r0 = r0.sampleGrid(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.sampleGrid(com.google.zxing.common.BitMatrix, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int sampleLine(com.google.zxing.ResultPoint r8, com.google.zxing.ResultPoint r9, int r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = distance(r8, r9)
            float r1 = (float) r10
            float r1 = r0 / r1
            float r2 = r8.getX()
            float r3 = r8.getY()
            float r4 = r9.getX()
            float r5 = r8.getX()
            float r4 = r4 - r5
            float r4 = r4 * r1
            float r4 = r4 / r0
            float r9 = r9.getY()
            float r8 = r8.getY()
            float r9 = r9 - r8
            float r1 = r1 * r9
            float r1 = r1 / r0
            r8 = 0
            r9 = r8
        L2c:
            if (r8 >= r10) goto L4e
            com.google.zxing.common.BitMatrix r0 = r7.image
            float r5 = (float) r8
            float r6 = r5 * r4
            float r6 = r6 + r2
            int r6 = com.google.zxing.common.detector.MathUtils.round(r6)
            float r5 = r5 * r1
            float r5 = r5 + r3
            int r5 = com.google.zxing.common.detector.MathUtils.round(r5)
            boolean r0 = r0.get(r6, r5)
            if (r0 == 0) goto L4b
            int r0 = r10 - r8
            r5 = 1
            int r0 = r0 - r5
            int r0 = r5 << r0
            r9 = r9 | r0
        L4b:
            int r8 = r8 + 1
            goto L2c
        L4e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.sampleLine(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isWhiteOrBlackRectangle(com.google.zxing.aztec.detector.Detector.Point r3, com.google.zxing.aztec.detector.Detector.Point r4, com.google.zxing.aztec.detector.Detector.Point r5, com.google.zxing.aztec.detector.Detector.Point r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.detector.Detector$Point r0 = new com.google.zxing.aztec.detector.Detector$Point
            int r1 = r3.getX()
            int r1 = r1 + (-3)
            int r3 = r3.getY()
            int r3 = r3 + 3
            r0.<init>(r1, r3)
            com.google.zxing.aztec.detector.Detector$Point r3 = new com.google.zxing.aztec.detector.Detector$Point
            int r1 = r4.getX()
            int r1 = r1 + (-3)
            int r4 = r4.getY()
            int r4 = r4 + (-3)
            r3.<init>(r1, r4)
            com.google.zxing.aztec.detector.Detector$Point r4 = new com.google.zxing.aztec.detector.Detector$Point
            int r1 = r5.getX()
            int r1 = r1 + 3
            int r5 = r5.getY()
            int r5 = r5 + (-3)
            r4.<init>(r1, r5)
            com.google.zxing.aztec.detector.Detector$Point r5 = new com.google.zxing.aztec.detector.Detector$Point
            int r1 = r6.getX()
            int r1 = r1 + 3
            int r6 = r6.getY()
            int r6 = r6 + 3
            r5.<init>(r1, r6)
            int r6 = r2.getColor(r5, r0)
            r1 = 0
            if (r6 != 0) goto L51
            return r1
        L51:
            int r0 = r2.getColor(r0, r3)
            if (r0 == r6) goto L58
            return r1
        L58:
            int r3 = r2.getColor(r3, r4)
            if (r3 == r6) goto L5f
            return r1
        L5f:
            int r3 = r2.getColor(r4, r5)
            if (r3 != r6) goto L66
            r1 = 1
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.isWhiteOrBlackRectangle(com.google.zxing.aztec.detector.Detector$Point, com.google.zxing.aztec.detector.Detector$Point, com.google.zxing.aztec.detector.Detector$Point, com.google.zxing.aztec.detector.Detector$Point):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getColor(com.google.zxing.aztec.detector.Detector.Point r11, com.google.zxing.aztec.detector.Detector.Point r12) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = distance(r11, r12)
            int r1 = r12.getX()
            int r2 = r11.getX()
            int r1 = r1 - r2
            float r1 = (float) r1
            float r1 = r1 / r0
            int r12 = r12.getY()
            int r2 = r11.getY()
            int r12 = r12 - r2
            float r12 = (float) r12
            float r12 = r12 / r0
            int r2 = r11.getX()
            float r2 = (float) r2
            int r3 = r11.getY()
            float r3 = (float) r3
            com.google.zxing.common.BitMatrix r4 = r10.image
            int r5 = r11.getX()
            int r11 = r11.getY()
            boolean r11 = r4.get(r5, r11)
            r4 = 0
            r5 = r4
            r6 = r5
        L3a:
            float r7 = (float) r5
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L56
            float r2 = r2 + r1
            float r3 = r3 + r12
            com.google.zxing.common.BitMatrix r7 = r10.image
            int r8 = com.google.zxing.common.detector.MathUtils.round(r2)
            int r9 = com.google.zxing.common.detector.MathUtils.round(r3)
            boolean r7 = r7.get(r8, r9)
            if (r7 == r11) goto L53
            int r6 = r6 + 1
        L53:
            int r5 = r5 + 1
            goto L3a
        L56:
            float r12 = (float) r6
            float r12 = r12 / r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            int r1 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r1 <= 0) goto L67
            r1 = 1063675494(0x3f666666, float:0.9)
            int r1 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r1 >= 0) goto L67
            return r4
        L67:
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r0 = 1
            if (r12 > 0) goto L6d
            r4 = r0
        L6d:
            if (r4 != r11) goto L70
            goto L71
        L70:
            r0 = -1
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getColor(com.google.zxing.aztec.detector.Detector$Point, com.google.zxing.aztec.detector.Detector$Point):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.aztec.detector.Detector.Point getFirstDifferent(com.google.zxing.aztec.detector.Detector.Point r3, boolean r4, int r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getX()
            int r0 = r0 + r5
            int r3 = r3.getY()
        Le:
            int r3 = r3 + r6
            boolean r1 = r2.isValid(r0, r3)
            if (r1 == 0) goto L1f
            com.google.zxing.common.BitMatrix r1 = r2.image
            boolean r1 = r1.get(r0, r3)
            if (r1 != r4) goto L1f
            int r0 = r0 + r5
            goto Le
        L1f:
            int r0 = r0 - r5
            int r3 = r3 - r6
        L21:
            boolean r1 = r2.isValid(r0, r3)
            if (r1 == 0) goto L31
            com.google.zxing.common.BitMatrix r1 = r2.image
            boolean r1 = r1.get(r0, r3)
            if (r1 != r4) goto L31
            int r0 = r0 + r5
            goto L21
        L31:
            int r0 = r0 - r5
        L32:
            boolean r5 = r2.isValid(r0, r3)
            if (r5 == 0) goto L42
            com.google.zxing.common.BitMatrix r5 = r2.image
            boolean r5 = r5.get(r0, r3)
            if (r5 != r4) goto L42
            int r3 = r3 + r6
            goto L32
        L42:
            int r3 = r3 - r6
            com.google.zxing.aztec.detector.Detector$Point r4 = new com.google.zxing.aztec.detector.Detector$Point
            r4.<init>(r0, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getFirstDifferent(com.google.zxing.aztec.detector.Detector$Point, boolean, int, int):com.google.zxing.aztec.detector.Detector$Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.ResultPoint[] expandSquare(com.google.zxing.ResultPoint[] r10, float r11, float r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 * r0
            float r12 = r12 / r11
            r11 = 0
            r1 = r10[r11]
            float r1 = r1.getX()
            r2 = 2
            r3 = r10[r2]
            float r3 = r3.getX()
            float r1 = r1 - r3
            r3 = r10[r11]
            float r3 = r3.getY()
            r4 = r10[r2]
            float r4 = r4.getY()
            float r3 = r3 - r4
            r4 = r10[r11]
            float r4 = r4.getX()
            r5 = r10[r2]
            float r5 = r5.getX()
            float r4 = r4 + r5
            float r4 = r4 / r0
            r5 = r10[r11]
            float r5 = r5.getY()
            r6 = r10[r2]
            float r6 = r6.getY()
            float r5 = r5 + r6
            float r5 = r5 / r0
            com.google.zxing.ResultPoint r6 = new com.google.zxing.ResultPoint
            float r1 = r1 * r12
            float r7 = r4 + r1
            float r3 = r3 * r12
            float r8 = r5 + r3
            r6.<init>(r7, r8)
            com.google.zxing.ResultPoint r7 = new com.google.zxing.ResultPoint
            float r4 = r4 - r1
            float r5 = r5 - r3
            r7.<init>(r4, r5)
            r1 = 1
            r3 = r10[r1]
            float r3 = r3.getX()
            r4 = 3
            r5 = r10[r4]
            float r5 = r5.getX()
            float r3 = r3 - r5
            r5 = r10[r1]
            float r5 = r5.getY()
            r8 = r10[r4]
            float r8 = r8.getY()
            float r5 = r5 - r8
            r8 = r10[r1]
            float r8 = r8.getX()
            r9 = r10[r4]
            float r9 = r9.getX()
            float r8 = r8 + r9
            float r8 = r8 / r0
            r9 = r10[r1]
            float r9 = r9.getY()
            r10 = r10[r4]
            float r10 = r10.getY()
            float r9 = r9 + r10
            float r9 = r9 / r0
            com.google.zxing.ResultPoint r10 = new com.google.zxing.ResultPoint
            float r3 = r3 * r12
            float r0 = r8 + r3
            float r12 = r12 * r5
            float r5 = r9 + r12
            r10.<init>(r0, r5)
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r8 = r8 - r3
            float r9 = r9 - r12
            r0.<init>(r8, r9)
            r12 = 4
            com.google.zxing.ResultPoint[] r12 = new com.google.zxing.ResultPoint[r12]
            r12[r11] = r6
            r12[r1] = r10
            r12[r2] = r7
            r12[r4] = r0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.expandSquare(com.google.zxing.ResultPoint[], float, float):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isValid(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L1b
            com.google.zxing.common.BitMatrix r0 = r1.image
            int r0 = r0.getWidth()
            if (r2 >= r0) goto L1b
            if (r3 <= 0) goto L1b
            com.google.zxing.common.BitMatrix r2 = r1.image
            int r2 = r2.getHeight()
            if (r3 >= r2) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.isValid(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isValid(com.google.zxing.ResultPoint r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.getX()
            int r0 = com.google.zxing.common.detector.MathUtils.round(r0)
            float r2 = r2.getY()
            int r2 = com.google.zxing.common.detector.MathUtils.round(r2)
            boolean r2 = r1.isValid(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.isValid(com.google.zxing.ResultPoint):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float distance(com.google.zxing.aztec.detector.Detector.Point r2, com.google.zxing.aztec.detector.Detector.Point r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getX()
            int r2 = r2.getY()
            int r1 = r3.getX()
            int r3 = r3.getY()
            float r2 = com.google.zxing.common.detector.MathUtils.distance(r0, r2, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.distance(com.google.zxing.aztec.detector.Detector$Point, com.google.zxing.aztec.detector.Detector$Point):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float distance(com.google.zxing.ResultPoint r2, com.google.zxing.ResultPoint r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.getX()
            float r2 = r2.getY()
            float r1 = r3.getX()
            float r3 = r3.getY()
            float r2 = com.google.zxing.common.detector.MathUtils.distance(r0, r2, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.distance(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getDimension() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.compact
            r1 = 4
            if (r0 == 0) goto L10
            int r0 = r3.nbLayers
            int r0 = r0 * r1
            int r0 = r0 + 11
            return r0
        L10:
            int r0 = r3.nbLayers
            if (r0 > r1) goto L18
            int r0 = r0 * r1
            int r0 = r0 + 15
            return r0
        L18:
            int r2 = r0 * 4
            int r0 = r0 - r1
            int r0 = r0 / 8
            int r0 = r0 + 1
            int r0 = r0 * 2
            int r2 = r2 + r0
            int r2 = r2 + 15
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.getDimension():int");
    }

    static final class Point {
        private final int x;
        private final int y;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        com.google.zxing.ResultPoint toResultPoint() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
                int r1 = r3.getX()
                float r1 = (float) r1
                int r2 = r3.getY()
                float r2 = (float) r2
                r0.<init>(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.Point.toResultPoint():com.google.zxing.ResultPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Point(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.x = r2
                r1.y = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.Point.<init>(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getX() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.x
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.Point.getX():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getY() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.y
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.Point.getY():int");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                int r1 = r2.x
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 32
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.y
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 62
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.detector.Detector.Point.toString():java.lang.String");
        }
    }
}
