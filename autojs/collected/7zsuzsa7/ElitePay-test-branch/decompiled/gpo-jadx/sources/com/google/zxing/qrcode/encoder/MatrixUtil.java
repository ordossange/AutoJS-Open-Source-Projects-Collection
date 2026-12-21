package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class MatrixUtil {
    private static final int[][] POSITION_ADJUSTMENT_PATTERN;
    private static final int[][] POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE;
    private static final int[][] POSITION_DETECTION_PATTERN;
    private static final int[][] TYPE_INFO_COORDINATES;
    private static final int TYPE_INFO_MASK_PATTERN = 21522;
    private static final int TYPE_INFO_POLY = 1335;
    private static final int VERSION_INFO_POLY = 7973;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int findMSBSet(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r1 == 0) goto Ld
            int r1 = r1 >>> 1
            int r0 = r0 + 1
            goto L6
        Ld:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.findMSBSet(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isEmpty(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r1 != r0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.isEmpty(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MatrixUtil() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.<init>():void");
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
            Method dump skipped, instruction units count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void clearMatrix(com.google.zxing.qrcode.encoder.ByteMatrix r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1.clear(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.clearMatrix(com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void buildMatrix(com.google.zxing.common.BitArray r1, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2, com.google.zxing.qrcode.decoder.Version r3, int r4, com.google.zxing.qrcode.encoder.ByteMatrix r5) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            clearMatrix(r5)
            embedBasicPatterns(r3, r5)
            embedTypeInfo(r2, r4, r5)
            maybeEmbedVersionInfo(r3, r5)
            embedDataBits(r1, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.buildMatrix(com.google.zxing.common.BitArray, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, com.google.zxing.qrcode.decoder.Version, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void embedBasicPatterns(com.google.zxing.qrcode.decoder.Version r1, com.google.zxing.qrcode.encoder.ByteMatrix r2) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            embedPositionDetectionPatternsAndSeparators(r2)
            embedDarkDotAtLeftBottomCorner(r2)
            maybeEmbedPositionAdjustmentPatterns(r1, r2)
            embedTimingPatterns(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedBasicPatterns(com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void embedTypeInfo(com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r5, int r6, com.google.zxing.qrcode.encoder.ByteMatrix r7) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>()
            makeTypeInfoBits(r5, r6, r0)
            r5 = 0
            r6 = r5
        Lf:
            int r1 = r0.getSize()
            if (r6 >= r1) goto L48
            int r1 = r0.getSize()
            r2 = 1
            int r1 = r1 - r2
            int r1 = r1 - r6
            boolean r1 = r0.get(r1)
            int[][] r3 = com.google.zxing.qrcode.encoder.MatrixUtil.TYPE_INFO_COORDINATES
            r3 = r3[r6]
            r4 = r3[r5]
            r3 = r3[r2]
            r7.set(r4, r3, r1)
            r3 = 8
            if (r6 >= r3) goto L39
            int r4 = r7.getWidth()
            int r4 = r4 - r6
            int r4 = r4 - r2
            r7.set(r4, r3, r1)
            goto L45
        L39:
            int r2 = r7.getHeight()
            int r2 = r2 + (-7)
            int r4 = r6 + (-8)
            int r2 = r2 + r4
            r7.set(r3, r2, r1)
        L45:
            int r6 = r6 + 1
            goto Lf
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedTypeInfo(com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void maybeEmbedVersionInfo(com.google.zxing.qrcode.decoder.Version r6, com.google.zxing.qrcode.encoder.ByteMatrix r7) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getVersionNumber()
            r1 = 7
            if (r0 >= r1) goto Ld
            return
        Ld:
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>()
            makeVersionInfoBits(r6, r0)
            r6 = 0
            r1 = 17
            r2 = r6
        L19:
            r3 = 6
            if (r2 >= r3) goto L40
            r3 = r6
        L1d:
            r4 = 3
            if (r3 >= r4) goto L3d
            boolean r4 = r0.get(r1)
            int r1 = r1 + (-1)
            int r5 = r7.getHeight()
            int r5 = r5 + (-11)
            int r5 = r5 + r3
            r7.set(r2, r5, r4)
            int r5 = r7.getHeight()
            int r5 = r5 + (-11)
            int r5 = r5 + r3
            r7.set(r5, r2, r4)
            int r3 = r3 + 1
            goto L1d
        L3d:
            int r2 = r2 + 1
            goto L19
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.maybeEmbedVersionInfo(com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void embedDataBits(com.google.zxing.common.BitArray r10, int r11, com.google.zxing.qrcode.encoder.ByteMatrix r12) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.getWidth()
            int r0 = r0 + (-1)
            int r1 = r12.getHeight()
            int r1 = r1 + (-1)
            r2 = 0
            r3 = -1
            r4 = r2
            r5 = r3
        L15:
            if (r0 <= 0) goto L5a
            r6 = 6
            if (r0 != r6) goto L1c
            int r0 = r0 + (-1)
        L1c:
            if (r1 < 0) goto L55
            int r6 = r12.getHeight()
            if (r1 >= r6) goto L55
            r6 = r2
        L25:
            r7 = 2
            if (r6 >= r7) goto L53
            int r7 = r0 - r6
            byte r8 = r12.get(r7, r1)
            boolean r8 = isEmpty(r8)
            if (r8 != 0) goto L35
            goto L50
        L35:
            int r8 = r10.getSize()
            if (r4 >= r8) goto L42
            boolean r8 = r10.get(r4)
            int r4 = r4 + 1
            goto L43
        L42:
            r8 = r2
        L43:
            if (r11 == r3) goto L4d
            boolean r9 = com.google.zxing.qrcode.encoder.MaskUtil.getDataMaskBit(r11, r7, r1)
            if (r9 == 0) goto L4d
            r8 = r8 ^ 1
        L4d:
            r12.set(r7, r1, r8)
        L50:
            int r6 = r6 + 1
            goto L25
        L53:
            int r1 = r1 + r5
            goto L1c
        L55:
            int r5 = -r5
            int r1 = r1 + r5
            int r0 = r0 + (-2)
            goto L15
        L5a:
            int r11 = r10.getSize()
            if (r4 != r11) goto L61
            return
        L61:
            com.google.zxing.WriterException r11 = new com.google.zxing.WriterException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Not all bits consumed: "
            r12.<init>(r0)
            java.lang.StringBuilder r12 = r12.append(r4)
            r0 = 47
            java.lang.StringBuilder r12 = r12.append(r0)
            int r10 = r10.getSize()
            java.lang.StringBuilder r10 = r12.append(r10)
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedDataBits(com.google.zxing.common.BitArray, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int calculateBCHCode(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1e
            int r0 = findMSBSet(r3)
            int r1 = r0 + (-1)
            int r2 = r2 << r1
        Le:
            int r1 = findMSBSet(r2)
            if (r1 < r0) goto L1d
            int r1 = findMSBSet(r2)
            int r1 = r1 - r0
            int r1 = r3 << r1
            r2 = r2 ^ r1
            goto Le
        L1d:
            return r2
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "0 polynomial"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.calculateBCHCode(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void makeTypeInfoBits(com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r1, int r2, com.google.zxing.common.BitArray r3) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.zxing.qrcode.encoder.QRCode.isValidMaskPattern(r2)
            if (r0 == 0) goto L50
            int r1 = r1.getBits()
            int r1 = r1 << 3
            r1 = r1 | r2
            r2 = 5
            r3.appendBits(r1, r2)
            r2 = 1335(0x537, float:1.871E-42)
            int r1 = calculateBCHCode(r1, r2)
            r2 = 10
            r3.appendBits(r1, r2)
            com.google.zxing.common.BitArray r1 = new com.google.zxing.common.BitArray
            r1.<init>()
            r2 = 21522(0x5412, float:3.0159E-41)
            r0 = 15
            r1.appendBits(r2, r0)
            r3.xor(r1)
            int r1 = r3.getSize()
            if (r1 != r0) goto L37
            return
        L37:
            com.google.zxing.WriterException r1 = new com.google.zxing.WriterException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "should not happen but we got: "
            r2.<init>(r0)
            int r3 = r3.getSize()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L50:
            com.google.zxing.WriterException r1 = new com.google.zxing.WriterException
            java.lang.String r2 = "Invalid mask pattern"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.makeTypeInfoBits(com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, int, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void makeVersionInfoBits(com.google.zxing.qrcode.decoder.Version r2, com.google.zxing.common.BitArray r3) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getVersionNumber()
            r1 = 6
            r3.appendBits(r0, r1)
            int r2 = r2.getVersionNumber()
            r0 = 7973(0x1f25, float:1.1173E-41)
            int r2 = calculateBCHCode(r2, r0)
            r0 = 12
            r3.appendBits(r2, r0)
            int r2 = r3.getSize()
            r0 = 18
            if (r2 != r0) goto L25
            return
        L25:
            com.google.zxing.WriterException r2 = new com.google.zxing.WriterException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "should not happen but we got: "
            r0.<init>(r1)
            int r3 = r3.getSize()
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.makeVersionInfoBits(com.google.zxing.qrcode.decoder.Version, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedTimingPatterns(com.google.zxing.qrcode.encoder.ByteMatrix r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            r1 = r0
        L8:
            int r2 = r6.getWidth()
            int r2 = r2 - r0
            if (r1 >= r2) goto L30
            int r2 = r1 + 1
            int r3 = r2 % 2
            r4 = 6
            byte r5 = r6.get(r1, r4)
            boolean r5 = isEmpty(r5)
            if (r5 == 0) goto L21
            r6.set(r1, r4, r3)
        L21:
            byte r5 = r6.get(r4, r1)
            boolean r5 = isEmpty(r5)
            if (r5 == 0) goto L2e
            r6.set(r4, r1, r3)
        L2e:
            r1 = r2
            goto L8
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedTimingPatterns(com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedDarkDotAtLeftBottomCorner(com.google.zxing.qrcode.encoder.ByteMatrix r3) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getHeight()
            r1 = 8
            int r0 = r0 - r1
            byte r0 = r3.get(r1, r0)
            if (r0 == 0) goto L1c
            int r0 = r3.getHeight()
            int r0 = r0 - r1
            r2 = 1
            r3.set(r1, r0, r2)
            return
        L1c:
            com.google.zxing.WriterException r3 = new com.google.zxing.WriterException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedDarkDotAtLeftBottomCorner(com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedHorizontalSeparationPattern(int r4, int r5, com.google.zxing.qrcode.encoder.ByteMatrix r6) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 8
            if (r1 >= r2) goto L23
            int r2 = r4 + r1
            byte r3 = r6.get(r2, r5)
            boolean r3 = isEmpty(r3)
            if (r3 == 0) goto L1d
            r6.set(r2, r5, r0)
            int r1 = r1 + 1
            goto L7
        L1d:
            com.google.zxing.WriterException r4 = new com.google.zxing.WriterException
            r4.<init>()
            throw r4
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedHorizontalSeparationPattern(int, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedVerticalSeparationPattern(int r4, int r5, com.google.zxing.qrcode.encoder.ByteMatrix r6) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 7
            if (r1 >= r2) goto L22
            int r2 = r5 + r1
            byte r3 = r6.get(r4, r2)
            boolean r3 = isEmpty(r3)
            if (r3 == 0) goto L1c
            r6.set(r4, r2, r0)
            int r1 = r1 + 1
            goto L7
        L1c:
            com.google.zxing.WriterException r4 = new com.google.zxing.WriterException
            r4.<init>()
            throw r4
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedVerticalSeparationPattern(int, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedPositionAdjustmentPattern(int r7, int r8, com.google.zxing.qrcode.encoder.ByteMatrix r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 5
            if (r1 >= r2) goto L20
            r3 = r0
        Lb:
            if (r3 >= r2) goto L1d
            int r4 = r7 + r3
            int r5 = r8 + r1
            int[][] r6 = com.google.zxing.qrcode.encoder.MatrixUtil.POSITION_ADJUSTMENT_PATTERN
            r6 = r6[r1]
            r6 = r6[r3]
            r9.set(r4, r5, r6)
            int r3 = r3 + 1
            goto Lb
        L1d:
            int r1 = r1 + 1
            goto L7
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedPositionAdjustmentPattern(int, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedPositionDetectionPattern(int r7, int r8, com.google.zxing.qrcode.encoder.ByteMatrix r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 7
            if (r1 >= r2) goto L20
            r3 = r0
        Lb:
            if (r3 >= r2) goto L1d
            int r4 = r7 + r3
            int r5 = r8 + r1
            int[][] r6 = com.google.zxing.qrcode.encoder.MatrixUtil.POSITION_DETECTION_PATTERN
            r6 = r6[r1]
            r6 = r6[r3]
            r9.set(r4, r5, r6)
            int r3 = r3 + 1
            goto Lb
        L1d:
            int r1 = r1 + 1
            goto L7
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedPositionDetectionPattern(int, int, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedPositionDetectionPatternsAndSeparators(com.google.zxing.qrcode.encoder.ByteMatrix r3) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[][] r0 = com.google.zxing.qrcode.encoder.MatrixUtil.POSITION_DETECTION_PATTERN
            r1 = 0
            r0 = r0[r1]
            int r0 = r0.length
            embedPositionDetectionPattern(r1, r1, r3)
            int r2 = r3.getWidth()
            int r2 = r2 - r0
            embedPositionDetectionPattern(r2, r1, r3)
            int r2 = r3.getWidth()
            int r2 = r2 - r0
            embedPositionDetectionPattern(r1, r2, r3)
            r0 = 7
            embedHorizontalSeparationPattern(r1, r0, r3)
            int r2 = r3.getWidth()
            int r2 = r2 + (-8)
            embedHorizontalSeparationPattern(r2, r0, r3)
            int r2 = r3.getWidth()
            int r2 = r2 + (-8)
            embedHorizontalSeparationPattern(r1, r2, r3)
            embedVerticalSeparationPattern(r0, r1, r3)
            int r2 = r3.getHeight()
            int r2 = r2 + (-8)
            embedVerticalSeparationPattern(r2, r1, r3)
            int r1 = r3.getHeight()
            int r1 = r1 - r0
            embedVerticalSeparationPattern(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.embedPositionDetectionPatternsAndSeparators(com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void maybeEmbedPositionAdjustmentPatterns(com.google.zxing.qrcode.decoder.Version r7, com.google.zxing.qrcode.encoder.ByteMatrix r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getVersionNumber()
            r1 = 2
            if (r0 >= r1) goto Ld
            return
        Ld:
            int r7 = r7.getVersionNumber()
            int r7 = r7 + (-1)
            int[][] r0 = com.google.zxing.qrcode.encoder.MatrixUtil.POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE
            r7 = r0[r7]
            int r0 = r7.length
            r1 = 0
            r2 = r1
        L1a:
            if (r2 >= r0) goto L40
            r3 = r1
        L1d:
            if (r3 >= r0) goto L3d
            r4 = r7[r2]
            r5 = r7[r3]
            r6 = -1
            if (r5 == r6) goto L3a
            if (r4 != r6) goto L29
            goto L3a
        L29:
            byte r6 = r8.get(r5, r4)
            boolean r6 = isEmpty(r6)
            if (r6 == 0) goto L3a
            int r5 = r5 + (-2)
            int r4 = r4 + (-2)
            embedPositionAdjustmentPattern(r5, r4, r8)
        L3a:
            int r3 = r3 + 1
            goto L1d
        L3d:
            int r2 = r2 + 1
            goto L1a
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MatrixUtil.maybeEmbedPositionAdjustmentPatterns(com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.encoder.ByteMatrix):void");
    }
}
