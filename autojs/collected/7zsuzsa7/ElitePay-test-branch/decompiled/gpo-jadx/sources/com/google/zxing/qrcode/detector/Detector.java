package com.google.zxing.qrcode.detector;

import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes2.dex */
public class Detector {
    private final BitMatrix image;
    private ResultPointCallback resultPointCallback;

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.common.BitMatrix getImage() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r1.image
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.getImage():com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.ResultPointCallback getResultPointCallback() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.ResultPointCallback r0 = r1.resultPointCallback
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.getResultPointCallback():com.google.zxing.ResultPointCallback");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DetectorResult detect() throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.common.DetectorResult r0 = r1.detect(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.detect():com.google.zxing.common.DetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final com.google.zxing.common.DetectorResult detect(java.util.Map<com.google.zxing.DecodeHintType, ?> r4) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r0 = 0
            goto L11
        L9:
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r0 = r4.get(r0)
            com.google.zxing.ResultPointCallback r0 = (com.google.zxing.ResultPointCallback) r0
        L11:
            r3.resultPointCallback = r0
            com.google.zxing.qrcode.detector.FinderPatternFinder r0 = new com.google.zxing.qrcode.detector.FinderPatternFinder
            com.google.zxing.common.BitMatrix r1 = r3.image
            com.google.zxing.ResultPointCallback r2 = r3.resultPointCallback
            r0.<init>(r1, r2)
            com.google.zxing.qrcode.detector.FinderPatternInfo r4 = r0.find(r4)
            com.google.zxing.common.DetectorResult r4 = r3.processFinderPatternInfo(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.detect(java.util.Map):com.google.zxing.common.DetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.common.DetectorResult processFinderPatternInfo(com.google.zxing.qrcode.detector.FinderPatternInfo r11) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.detector.FinderPattern r0 = r11.getTopLeft()
            com.google.zxing.qrcode.detector.FinderPattern r1 = r11.getTopRight()
            com.google.zxing.qrcode.detector.FinderPattern r11 = r11.getBottomLeft()
            float r2 = r10.calculateModuleSize(r0, r1, r11)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 < 0) goto La3
            int r4 = computeDimension(r0, r1, r11, r2)
            com.google.zxing.qrcode.decoder.Version r5 = com.google.zxing.qrcode.decoder.Version.getProvisionalVersionForDimension(r4)
            int r6 = r5.getDimensionForVersion()
            int r6 = r6 + (-7)
            int[] r5 = r5.getAlignmentPatternCenters()
            int r5 = r5.length
            r7 = 4
            if (r5 <= 0) goto L78
            float r5 = r1.getX()
            float r8 = r0.getX()
            float r5 = r5 - r8
            float r8 = r11.getX()
            float r5 = r5 + r8
            float r8 = r1.getY()
            float r9 = r0.getY()
            float r8 = r8 - r9
            float r9 = r11.getY()
            float r8 = r8 + r9
            r9 = 1077936128(0x40400000, float:3.0)
            float r6 = (float) r6
            float r9 = r9 / r6
            float r3 = r3 - r9
            float r6 = r0.getX()
            float r9 = r0.getX()
            float r5 = r5 - r9
            float r5 = r5 * r3
            float r6 = r6 + r5
            int r5 = (int) r6
            float r6 = r0.getY()
            float r9 = r0.getY()
            float r8 = r8 - r9
            float r3 = r3 * r8
            float r6 = r6 + r3
            int r3 = (int) r6
            r6 = r7
        L6b:
            r8 = 16
            if (r6 > r8) goto L78
            float r8 = (float) r6
            com.google.zxing.qrcode.detector.AlignmentPattern r2 = r10.findAlignmentInRegion(r2, r5, r3, r8)     // Catch: com.google.zxing.NotFoundException -> L75
            goto L79
        L75:
            int r6 = r6 << 1
            goto L6b
        L78:
            r2 = 0
        L79:
            com.google.zxing.common.PerspectiveTransform r3 = createTransform(r0, r1, r11, r2, r4)
            com.google.zxing.common.BitMatrix r5 = r10.image
            com.google.zxing.common.BitMatrix r3 = sampleGrid(r5, r3, r4)
            r4 = 3
            r5 = 2
            r6 = 0
            r8 = 1
            if (r2 != 0) goto L92
            com.google.zxing.ResultPoint[] r2 = new com.google.zxing.ResultPoint[r4]
            r2[r6] = r11
            r2[r8] = r0
            r2[r5] = r1
            goto L9d
        L92:
            com.google.zxing.ResultPoint[] r7 = new com.google.zxing.ResultPoint[r7]
            r7[r6] = r11
            r7[r8] = r0
            r7[r5] = r1
            r7[r4] = r2
            r2 = r7
        L9d:
            com.google.zxing.common.DetectorResult r11 = new com.google.zxing.common.DetectorResult
            r11.<init>(r3, r2)
            return r11
        La3:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.processFinderPatternInfo(com.google.zxing.qrcode.detector.FinderPatternInfo):com.google.zxing.common.DetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.PerspectiveTransform createTransform(com.google.zxing.ResultPoint r18, com.google.zxing.ResultPoint r19, com.google.zxing.ResultPoint r20, com.google.zxing.ResultPoint r21, int r22) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r22
            float r0 = (float) r0
            r1 = 1080033280(0x40600000, float:3.5)
            float r9 = r0 - r1
            if (r21 == 0) goto L1e
            float r0 = r21.getX()
            float r1 = r21.getY()
            r2 = 1077936128(0x40400000, float:3.0)
            float r2 = r9 - r2
            r14 = r0
            r15 = r1
            r7 = r2
            goto L3d
        L1e:
            float r0 = r19.getX()
            float r1 = r18.getX()
            float r0 = r0 - r1
            float r1 = r20.getX()
            float r0 = r0 + r1
            float r1 = r19.getY()
            float r2 = r18.getY()
            float r1 = r1 - r2
            float r2 = r20.getY()
            float r1 = r1 + r2
            r14 = r0
            r15 = r1
            r7 = r9
        L3d:
            float r10 = r18.getX()
            float r11 = r18.getY()
            float r12 = r19.getX()
            float r13 = r19.getY()
            float r16 = r20.getX()
            float r17 = r20.getY()
            r2 = 1080033280(0x40600000, float:3.5)
            r3 = 1080033280(0x40600000, float:3.5)
            r5 = 1080033280(0x40600000, float:3.5)
            r8 = 1080033280(0x40600000, float:3.5)
            r4 = r9
            r6 = r7
            com.google.zxing.common.PerspectiveTransform r0 = com.google.zxing.common.PerspectiveTransform.quadrilateralToQuadrilateral(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.createTransform(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int):com.google.zxing.common.PerspectiveTransform");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix sampleGrid(com.google.zxing.common.BitMatrix r1, com.google.zxing.common.PerspectiveTransform r2, int r3) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.GridSampler r0 = com.google.zxing.common.GridSampler.getInstance()
            com.google.zxing.common.BitMatrix r1 = r0.sampleGrid(r1, r3, r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.sampleGrid(com.google.zxing.common.BitMatrix, com.google.zxing.common.PerspectiveTransform, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int computeDimension(com.google.zxing.ResultPoint r1, com.google.zxing.ResultPoint r2, com.google.zxing.ResultPoint r3, float r4) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r2 = com.google.zxing.ResultPoint.distance(r1, r2)
            float r2 = r2 / r4
            int r2 = com.google.zxing.common.detector.MathUtils.round(r2)
            float r1 = com.google.zxing.ResultPoint.distance(r1, r3)
            float r1 = r1 / r4
            int r1 = com.google.zxing.common.detector.MathUtils.round(r1)
            int r2 = r2 + r1
            r1 = 2
            int r2 = r2 / r1
            int r3 = r2 + 7
            r4 = r3 & 3
            if (r4 == 0) goto L2e
            if (r4 == r1) goto L2b
            r1 = 3
            if (r4 == r1) goto L26
            goto L30
        L26:
            com.google.zxing.NotFoundException r1 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r1
        L2b:
            int r3 = r2 + 6
            goto L30
        L2e:
            int r3 = r2 + 8
        L30:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.computeDimension(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final float calculateModuleSize(com.google.zxing.ResultPoint r2, com.google.zxing.ResultPoint r3, com.google.zxing.ResultPoint r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r3 = r1.calculateModuleSizeOneWay(r2, r3)
            float r2 = r1.calculateModuleSizeOneWay(r2, r4)
            float r3 = r3 + r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.calculateModuleSize(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float calculateModuleSizeOneWay(com.google.zxing.ResultPoint r5, com.google.zxing.ResultPoint r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.getX()
            int r0 = (int) r0
            float r1 = r5.getY()
            int r1 = (int) r1
            float r2 = r6.getX()
            int r2 = (int) r2
            float r3 = r6.getY()
            int r3 = (int) r3
            float r0 = r4.sizeOfBlackWhiteBlackRunBothWays(r0, r1, r2, r3)
            float r1 = r6.getX()
            int r1 = (int) r1
            float r6 = r6.getY()
            int r6 = (int) r6
            float r2 = r5.getX()
            int r2 = (int) r2
            float r5 = r5.getY()
            int r5 = (int) r5
            float r5 = r4.sizeOfBlackWhiteBlackRunBothWays(r1, r6, r2, r5)
            boolean r6 = java.lang.Float.isNaN(r0)
            r1 = 1088421888(0x40e00000, float:7.0)
            if (r6 == 0) goto L3f
            float r5 = r5 / r1
            return r5
        L3f:
            boolean r6 = java.lang.Float.isNaN(r5)
            if (r6 == 0) goto L47
            float r0 = r0 / r1
            return r0
        L47:
            float r0 = r0 + r5
            r5 = 1096810496(0x41600000, float:14.0)
            float r0 = r0 / r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.calculateModuleSizeOneWay(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float sizeOfBlackWhiteBlackRunBothWays(int r6, int r7, int r8, int r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.sizeOfBlackWhiteBlackRun(r6, r7, r8, r9)
            int r8 = r8 - r6
            int r8 = r6 - r8
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r8 >= 0) goto L18
            float r3 = (float) r6
            int r8 = r6 - r8
            float r8 = (float) r8
            float r3 = r3 / r8
            r8 = r1
            goto L37
        L18:
            com.google.zxing.common.BitMatrix r3 = r5.image
            int r3 = r3.getWidth()
            if (r8 < r3) goto L36
            com.google.zxing.common.BitMatrix r3 = r5.image
            int r3 = r3.getWidth()
            int r3 = r3 + (-1)
            int r3 = r3 - r6
            float r3 = (float) r3
            int r8 = r8 - r6
            float r8 = (float) r8
            float r3 = r3 / r8
            com.google.zxing.common.BitMatrix r8 = r5.image
            int r8 = r8.getWidth()
            int r8 = r8 + (-1)
            goto L37
        L36:
            r3 = r2
        L37:
            float r4 = (float) r7
            int r9 = r9 - r7
            float r9 = (float) r9
            float r9 = r9 * r3
            float r9 = r4 - r9
            int r9 = (int) r9
            if (r9 >= 0) goto L45
            int r9 = r7 - r9
            float r9 = (float) r9
            float r4 = r4 / r9
            goto L66
        L45:
            com.google.zxing.common.BitMatrix r1 = r5.image
            int r1 = r1.getHeight()
            if (r9 < r1) goto L64
            com.google.zxing.common.BitMatrix r1 = r5.image
            int r1 = r1.getHeight()
            int r1 = r1 + (-1)
            int r1 = r1 - r7
            float r1 = (float) r1
            int r9 = r9 - r7
            float r9 = (float) r9
            float r4 = r1 / r9
            com.google.zxing.common.BitMatrix r9 = r5.image
            int r9 = r9.getHeight()
            int r1 = r9 + (-1)
            goto L66
        L64:
            r1 = r9
            r4 = r2
        L66:
            float r9 = (float) r6
            int r8 = r8 - r6
            float r8 = (float) r8
            float r8 = r8 * r4
            float r9 = r9 + r8
            int r8 = (int) r9
            float r6 = r5.sizeOfBlackWhiteBlackRun(r6, r7, r8, r1)
            float r0 = r0 + r6
            float r0 = r0 - r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.sizeOfBlackWhiteBlackRunBothWays(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float sizeOfBlackWhiteBlackRun(int r18, int r19, int r20, int r21) {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r21 - r19
            int r0 = java.lang.Math.abs(r0)
            int r1 = r20 - r18
            int r1 = java.lang.Math.abs(r1)
            r3 = 1
            if (r0 <= r1) goto L16
            r0 = r3
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 == 0) goto L22
            r4 = r18
            r1 = r19
            r6 = r20
            r5 = r21
            goto L2a
        L22:
            r1 = r18
            r4 = r19
            r5 = r20
            r6 = r21
        L2a:
            int r7 = r5 - r1
            int r7 = java.lang.Math.abs(r7)
            int r8 = r6 - r4
            int r8 = java.lang.Math.abs(r8)
            int r9 = -r7
            r10 = 2
            int r9 = r9 / r10
            r11 = -1
            if (r1 >= r5) goto L3e
            r12 = r3
            goto L3f
        L3e:
            r12 = r11
        L3f:
            if (r4 >= r6) goto L42
            r11 = r3
        L42:
            int r5 = r5 + r12
            r13 = r1
            r14 = r4
            r15 = 0
        L46:
            if (r13 == r5) goto L86
            if (r0 == 0) goto L4c
            r2 = r14
            goto L4d
        L4c:
            r2 = r13
        L4d:
            if (r0 == 0) goto L51
            r10 = r13
            goto L52
        L51:
            r10 = r14
        L52:
            if (r15 != r3) goto L5c
            r16 = r0
            r0 = r3
            r19 = r5
            r3 = r17
            goto L63
        L5c:
            r3 = r17
            r16 = r0
            r19 = r5
            r0 = 0
        L63:
            com.google.zxing.common.BitMatrix r5 = r3.image
            boolean r2 = r5.get(r2, r10)
            if (r0 != r2) goto L75
            r0 = 2
            if (r15 != r0) goto L73
            float r0 = com.google.zxing.common.detector.MathUtils.distance(r13, r14, r1, r4)
            return r0
        L73:
            int r15 = r15 + 1
        L75:
            int r9 = r9 + r8
            if (r9 <= 0) goto L7e
            if (r14 != r6) goto L7c
            r0 = 2
            goto L8b
        L7c:
            int r14 = r14 + r11
            int r9 = r9 - r7
        L7e:
            int r13 = r13 + r12
            r5 = r19
            r0 = r16
            r3 = 1
            r10 = 2
            goto L46
        L86:
            r3 = r17
            r19 = r5
            r0 = r10
        L8b:
            if (r15 != r0) goto L94
            r5 = r19
            float r0 = com.google.zxing.common.detector.MathUtils.distance(r5, r6, r1, r4)
            return r0
        L94:
            r0 = 2143289344(0x7fc00000, float:NaN)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.sizeOfBlackWhiteBlackRun(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.qrcode.detector.AlignmentPattern findAlignmentInRegion(float r11, int r12, int r13, float r14) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r14 = r14 * r11
            int r14 = (int) r14
            int r0 = r12 - r14
            r1 = 0
            int r4 = java.lang.Math.max(r1, r0)
            com.google.zxing.common.BitMatrix r0 = r10.image
            int r0 = r0.getWidth()
            int r0 = r0 + (-1)
            int r12 = r12 + r14
            int r12 = java.lang.Math.min(r0, r12)
            int r6 = r12 - r4
            float r12 = (float) r6
            r0 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 * r11
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r12 < 0) goto L54
            int r12 = r13 - r14
            int r5 = java.lang.Math.max(r1, r12)
            com.google.zxing.common.BitMatrix r12 = r10.image
            int r12 = r12.getHeight()
            int r12 = r12 + (-1)
            int r13 = r13 + r14
            int r12 = java.lang.Math.min(r12, r13)
            int r7 = r12 - r5
            float r12 = (float) r7
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r12 < 0) goto L4f
            com.google.zxing.qrcode.detector.AlignmentPatternFinder r12 = new com.google.zxing.qrcode.detector.AlignmentPatternFinder
            com.google.zxing.common.BitMatrix r3 = r10.image
            com.google.zxing.ResultPointCallback r9 = r10.resultPointCallback
            r2 = r12
            r8 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            com.google.zxing.qrcode.detector.AlignmentPattern r11 = r12.find()
            return r11
        L4f:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L54:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.Detector.findAlignmentInRegion(float, int, int, float):com.google.zxing.qrcode.detector.AlignmentPattern");
    }
}
