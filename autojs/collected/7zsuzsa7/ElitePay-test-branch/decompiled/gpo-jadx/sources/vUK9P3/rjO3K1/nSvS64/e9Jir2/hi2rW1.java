package vUK9P3.rjO3K1.nSvS64.e9Jir2;

/* JADX INFO: loaded from: classes2.dex */
final class hi2rW1 {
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
    static {
        /*
            Method dump skipped, instruction units count: 1226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private hi2rW1() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void buildMatrix(vUK9P3.rjO3K1.qHTYW2.sZvA89 r1, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r2, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r3, int r4, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r5) throws vUK9P3.rjO3K1.wRtqD0 {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.buildMatrix(vUK9P3.rjO3K1.qHTYW2.sZvA89, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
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
            if (r1 >= r0) goto L15
            return r2
        L15:
            int r1 = findMSBSet(r2)
            int r1 = r1 - r0
            int r1 = r3 << r1
            r2 = r2 ^ r1
            goto Le
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Dn7R"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.calculateBCHCode(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void clearMatrix(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.clearMatrix(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void embedBasicPatterns(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r1, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r2) throws vUK9P3.rjO3K1.wRtqD0 {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedBasicPatterns(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedDarkDotAtLeftBottomCorner(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r3) throws vUK9P3.rjO3K1.wRtqD0 {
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
            vUK9P3.rjO3K1.wRtqD0 r3 = new vUK9P3.rjO3K1.wRtqD0
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedDarkDotAtLeftBottomCorner(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void embedDataBits(vUK9P3.rjO3K1.qHTYW2.sZvA89 r10, int r11, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r12) throws vUK9P3.rjO3K1.wRtqD0 {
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
            if (r0 > 0) goto L45
            int r11 = r10.getSize()
            if (r4 != r11) goto L1e
            return
        L1e:
            vUK9P3.rjO3K1.wRtqD0 r11 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Dn7W"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r12.<init>(r0)
            java.lang.StringBuilder r12 = r12.append(r4)
            r0 = 47
            java.lang.StringBuilder r12 = r12.append(r0)
            int r10 = r10.getSize()
            java.lang.StringBuilder r10 = r12.append(r10)
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L45:
            r6 = 6
            if (r0 != r6) goto L4a
            int r0 = r0 + (-1)
        L4a:
            if (r1 < 0) goto L84
            int r6 = r12.getHeight()
            if (r1 < r6) goto L53
            goto L84
        L53:
            r6 = r2
        L54:
            r7 = 2
            if (r6 < r7) goto L59
            int r1 = r1 + r5
            goto L4a
        L59:
            int r7 = r0 - r6
            byte r8 = r12.get(r7, r1)
            boolean r8 = isEmpty(r8)
            if (r8 != 0) goto L66
            goto L81
        L66:
            int r8 = r10.getSize()
            if (r4 >= r8) goto L73
            boolean r8 = r10.get(r4)
            int r4 = r4 + 1
            goto L74
        L73:
            r8 = r2
        L74:
            if (r11 == r3) goto L7e
            boolean r9 = vUK9P3.rjO3K1.nSvS64.e9Jir2.yor0K2.getDataMaskBit(r11, r7, r1)
            if (r9 == 0) goto L7e
            r8 = r8 ^ 1
        L7e:
            r12.set(r7, r1, r8)
        L81:
            int r6 = r6 + 1
            goto L54
        L84:
            int r5 = -r5
            int r1 = r1 + r5
            int r0 = r0 + (-2)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedDataBits(vUK9P3.rjO3K1.qHTYW2.sZvA89, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedHorizontalSeparationPattern(int r4, int r5, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r6) throws vUK9P3.rjO3K1.wRtqD0 {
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
            if (r1 < r2) goto Lc
            return
        Lc:
            int r2 = r4 + r1
            byte r3 = r6.get(r2, r5)
            boolean r3 = isEmpty(r3)
            if (r3 == 0) goto L1e
            r6.set(r2, r5, r0)
            int r1 = r1 + 1
            goto L7
        L1e:
            vUK9P3.rjO3K1.wRtqD0 r4 = new vUK9P3.rjO3K1.wRtqD0
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedHorizontalSeparationPattern(int, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedPositionAdjustmentPattern(int r8, int r9, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r10) {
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
            if (r1 < r2) goto Lb
            return
        Lb:
            int[][] r3 = vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.POSITION_ADJUSTMENT_PATTERN
            r3 = r3[r1]
            r4 = r0
        L10:
            if (r4 < r2) goto L15
            int r1 = r1 + 1
            goto L7
        L15:
            int r5 = r8 + r4
            int r6 = r9 + r1
            r7 = r3[r4]
            r10.set(r5, r6, r7)
            int r4 = r4 + 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedPositionAdjustmentPattern(int, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedPositionDetectionPattern(int r8, int r9, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r10) {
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
            if (r1 < r2) goto Lb
            return
        Lb:
            int[][] r3 = vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.POSITION_DETECTION_PATTERN
            r3 = r3[r1]
            r4 = r0
        L10:
            if (r4 < r2) goto L15
            int r1 = r1 + 1
            goto L7
        L15:
            int r5 = r8 + r4
            int r6 = r9 + r1
            r7 = r3[r4]
            r10.set(r5, r6, r7)
            int r4 = r4 + 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedPositionDetectionPattern(int, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedPositionDetectionPatternsAndSeparators(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r3) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[][] r0 = vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.POSITION_DETECTION_PATTERN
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedPositionDetectionPatternsAndSeparators(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedTimingPatterns(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r6) {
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
            if (r1 < r2) goto L10
            return
        L10:
            int r2 = r1 + 1
            int r3 = r2 % 2
            r4 = 6
            byte r5 = r6.get(r1, r4)
            boolean r5 = isEmpty(r5)
            if (r5 == 0) goto L22
            r6.set(r1, r4, r3)
        L22:
            byte r5 = r6.get(r4, r1)
            boolean r5 = isEmpty(r5)
            if (r5 == 0) goto L2f
            r6.set(r4, r1, r3)
        L2f:
            r1 = r2
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedTimingPatterns(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void embedTypeInfo(vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r5, int r6, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r7) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r0 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r0.<init>()
            makeTypeInfoBits(r5, r6, r0)
            r5 = 0
            r6 = r5
        Lf:
            int r1 = r0.getSize()
            if (r6 < r1) goto L16
            return
        L16:
            int r1 = r0.getSize()
            r2 = 1
            int r1 = r1 - r2
            int r1 = r1 - r6
            boolean r1 = r0.get(r1)
            int[][] r3 = vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.TYPE_INFO_COORDINATES
            r3 = r3[r6]
            r4 = r3[r5]
            r3 = r3[r2]
            r7.set(r4, r3, r1)
            r3 = 8
            if (r6 >= r3) goto L3a
            int r4 = r7.getWidth()
            int r4 = r4 - r6
            int r4 = r4 - r2
            r7.set(r4, r3, r1)
            goto L46
        L3a:
            int r2 = r7.getHeight()
            int r2 = r2 + (-7)
            int r4 = r6 + (-8)
            int r2 = r2 + r4
            r7.set(r3, r2, r1)
        L46:
            int r6 = r6 + 1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedTypeInfo(vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void embedVerticalSeparationPattern(int r4, int r5, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r6) throws vUK9P3.rjO3K1.wRtqD0 {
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
            if (r1 < r2) goto Lb
            return
        Lb:
            int r2 = r5 + r1
            byte r3 = r6.get(r4, r2)
            boolean r3 = isEmpty(r3)
            if (r3 == 0) goto L1d
            r6.set(r4, r2, r0)
            int r1 = r1 + 1
            goto L7
        L1d:
            vUK9P3.rjO3K1.wRtqD0 r4 = new vUK9P3.rjO3K1.wRtqD0
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.embedVerticalSeparationPattern(int, int, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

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
            int r1 = java.lang.Integer.numberOfLeadingZeros(r1)
            int r1 = 32 - r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.findMSBSet(int):int");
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
            return r1
        La:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.isEmpty(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void makeTypeInfoBits(vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r1, int r2, vUK9P3.rjO3K1.qHTYW2.sZvA89 r3) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7.isValidMaskPattern(r2)
            if (r0 == 0) goto L54
            int r1 = r1.getBits()
            int r1 = r1 << 3
            r1 = r1 | r2
            r2 = 5
            r3.appendBits(r1, r2)
            r2 = 1335(0x537, float:1.871E-42)
            int r1 = calculateBCHCode(r1, r2)
            r2 = 10
            r3.appendBits(r1, r2)
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r1 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r1.<init>()
            r2 = 21522(0x5412, float:3.0159E-41)
            r0 = 15
            r1.appendBits(r2, r0)
            r3.xor(r1)
            int r1 = r3.getSize()
            if (r1 != r0) goto L37
            return
        L37:
            vUK9P3.rjO3K1.wRtqD0 r1 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Dn7U"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.<init>(r0)
            int r3 = r3.getSize()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L54:
            vUK9P3.rjO3K1.wRtqD0 r1 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r2 = "Dn7f"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.makeTypeInfoBits(vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, int, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void makeVersionInfoBits(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r2, vUK9P3.rjO3K1.qHTYW2.sZvA89 r3) throws vUK9P3.rjO3K1.wRtqD0 {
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
            vUK9P3.rjO3K1.wRtqD0 r2 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Dn7G"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            int r3 = r3.getSize()
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.makeVersionInfoBits(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void maybeEmbedPositionAdjustmentPatterns(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r8, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.getVersionNumber()
            r1 = 2
            if (r0 >= r1) goto Ld
            return
        Ld:
            int r8 = r8.getVersionNumber()
            int r8 = r8 + (-1)
            int[][] r0 = vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE
            r8 = r0[r8]
            int r0 = r8.length
            r1 = 0
            r2 = r1
        L1a:
            if (r2 < r0) goto L1d
            return
        L1d:
            r3 = r8[r2]
            if (r3 < 0) goto L3e
            int r4 = r8.length
            r5 = r1
        L23:
            if (r5 < r4) goto L26
            goto L3e
        L26:
            r6 = r8[r5]
            if (r6 < 0) goto L3b
            byte r7 = r9.get(r6, r3)
            boolean r7 = isEmpty(r7)
            if (r7 == 0) goto L3b
            int r6 = r6 + (-2)
            int r7 = r3 + (-2)
            embedPositionAdjustmentPattern(r6, r7, r9)
        L3b:
            int r5 = r5 + 1
            goto L23
        L3e:
            int r2 = r2 + 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.maybeEmbedPositionAdjustmentPatterns(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void maybeEmbedVersionInfo(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r6, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r7) throws vUK9P3.rjO3K1.wRtqD0 {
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
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r0 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r0.<init>()
            makeVersionInfoBits(r6, r0)
            r6 = 0
            r1 = 17
            r2 = r6
        L19:
            r3 = 6
            if (r2 < r3) goto L1d
            return
        L1d:
            r3 = r6
        L1e:
            r4 = 3
            if (r3 < r4) goto L24
            int r2 = r2 + 1
            goto L19
        L24:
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
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.maybeEmbedVersionInfo(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):void");
    }
}
