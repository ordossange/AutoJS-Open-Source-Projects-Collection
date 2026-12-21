package com.google.zxing.qrcode.detector;

import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FinderPatternFinder {
    private static final int CENTER_QUORUM = 2;
    protected static final int MAX_MODULES = 57;
    protected static final int MIN_SKIP = 3;
    private final int[] crossCheckStateCount;
    private boolean hasSkipped;
    private final BitMatrix image;
    private final List<FinderPattern> possibleCenters;
    private final ResultPointCallback resultPointCallback;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FinderPatternFinder(com.google.zxing.common.BitMatrix r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FinderPatternFinder(com.google.zxing.common.BitMatrix r2, com.google.zxing.ResultPointCallback r3) {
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
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.possibleCenters = r2
            r2 = 5
            int[] r2 = new int[r2]
            r1.crossCheckStateCount = r2
            r1.resultPointCallback = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.<init>(com.google.zxing.common.BitMatrix, com.google.zxing.ResultPointCallback):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.getImage():com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.util.List<com.google.zxing.qrcode.detector.FinderPattern> getPossibleCenters() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r0 = r1.possibleCenters
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.getPossibleCenters():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final com.google.zxing.qrcode.detector.FinderPatternInfo find(java.util.Map<com.google.zxing.DecodeHintType, ?> r15) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.find(java.util.Map):com.google.zxing.qrcode.detector.FinderPatternInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float centerFromEnd(int[] r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            r0 = r1[r0]
            int r2 = r2 - r0
            r0 = 3
            r0 = r1[r0]
            int r2 = r2 - r0
            float r2 = (float) r2
            r0 = 2
            r1 = r1[r0]
            float r1 = (float) r1
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            float r2 = r2 - r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.centerFromEnd(int[], int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static boolean foundPatternCross(int[] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
            r2 = r1
        L8:
            r3 = 5
            if (r1 >= r3) goto L14
            r3 = r7[r1]
            if (r3 != 0) goto L10
            return r0
        L10:
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L8
        L14:
            r1 = 7
            if (r2 >= r1) goto L18
            return r0
        L18:
            float r1 = (float) r2
            r2 = 1088421888(0x40e00000, float:7.0)
            float r1 = r1 / r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r2 = r1 / r2
            r3 = r7[r0]
            float r3 = (float) r3
            float r3 = r1 - r3
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L69
            r3 = 1
            r4 = r7[r3]
            float r4 = (float) r4
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L69
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r1 * r4
            r6 = 2
            r6 = r7[r6]
            float r6 = (float) r6
            float r5 = r5 - r6
            float r5 = java.lang.Math.abs(r5)
            float r4 = r4 * r2
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 >= 0) goto L69
            r4 = 3
            r4 = r7[r4]
            float r4 = (float) r4
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L69
            r4 = 4
            r7 = r7[r4]
            float r7 = (float) r7
            float r1 = r1 - r7
            float r7 = java.lang.Math.abs(r1)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 >= 0) goto L69
            r0 = r3
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.foundPatternCross(int[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] getCrossCheckStateCount() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r3.crossCheckStateCount
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r2 = 2
            r0[r2] = r1
            r2 = 3
            r0[r2] = r1
            r2 = 4
            r0[r2] = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.getCrossCheckStateCount():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean crossCheckDiagonal(int r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.crossCheckDiagonal(int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float crossCheckVertical(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r10.image
            int r1 = r0.getHeight()
            int[] r2 = r10.getCrossCheckStateCount()
            r3 = r11
        L10:
            r4 = 2
            r5 = 1
            if (r3 < 0) goto L22
            boolean r6 = r0.get(r12, r3)
            if (r6 == 0) goto L22
            r6 = r2[r4]
            int r6 = r6 + r5
            r2[r4] = r6
            int r3 = r3 + (-1)
            goto L10
        L22:
            r6 = 2143289344(0x7fc00000, float:NaN)
            if (r3 >= 0) goto L27
            return r6
        L27:
            if (r3 < 0) goto L3a
            boolean r7 = r0.get(r12, r3)
            if (r7 != 0) goto L3a
            r7 = r2[r5]
            if (r7 > r13) goto L3a
            int r7 = r7 + 1
            r2[r5] = r7
            int r3 = r3 + (-1)
            goto L27
        L3a:
            if (r3 < 0) goto Lc4
            r7 = r2[r5]
            if (r7 <= r13) goto L42
            goto Lc4
        L42:
            r7 = 0
            if (r3 < 0) goto L56
            boolean r8 = r0.get(r12, r3)
            if (r8 == 0) goto L56
            r8 = r2[r7]
            if (r8 > r13) goto L56
            int r8 = r8 + 1
            r2[r7] = r8
            int r3 = r3 + (-1)
            goto L42
        L56:
            r3 = r2[r7]
            if (r3 <= r13) goto L5b
            return r6
        L5b:
            int r11 = r11 + r5
        L5c:
            if (r11 >= r1) goto L6c
            boolean r3 = r0.get(r12, r11)
            if (r3 == 0) goto L6c
            r3 = r2[r4]
            int r3 = r3 + r5
            r2[r4] = r3
            int r11 = r11 + 1
            goto L5c
        L6c:
            if (r11 != r1) goto L6f
            return r6
        L6f:
            r3 = 3
            if (r11 >= r1) goto L83
            boolean r8 = r0.get(r12, r11)
            if (r8 != 0) goto L83
            r8 = r2[r3]
            if (r8 >= r13) goto L83
            int r8 = r8 + 1
            r2[r3] = r8
            int r11 = r11 + 1
            goto L6f
        L83:
            if (r11 == r1) goto Lc4
            r8 = r2[r3]
            if (r8 < r13) goto L8a
            goto Lc4
        L8a:
            r8 = 4
            if (r11 >= r1) goto L9e
            boolean r9 = r0.get(r12, r11)
            if (r9 == 0) goto L9e
            r9 = r2[r8]
            if (r9 >= r13) goto L9e
            int r9 = r9 + 1
            r2[r8] = r9
            int r11 = r11 + 1
            goto L8a
        L9e:
            r12 = r2[r8]
            if (r12 < r13) goto La3
            return r6
        La3:
            r13 = r2[r7]
            r0 = r2[r5]
            int r13 = r13 + r0
            r0 = r2[r4]
            int r13 = r13 + r0
            r0 = r2[r3]
            int r13 = r13 + r0
            int r13 = r13 + r12
            int r13 = r13 - r14
            int r12 = java.lang.Math.abs(r13)
            int r12 = r12 * 5
            int r14 = r14 * r4
            if (r12 < r14) goto Lba
            return r6
        Lba:
            boolean r12 = foundPatternCross(r2)
            if (r12 == 0) goto Lc4
            float r6 = centerFromEnd(r2, r11)
        Lc4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.crossCheckVertical(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float crossCheckHorizontal(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r10.image
            int r1 = r0.getWidth()
            int[] r2 = r10.getCrossCheckStateCount()
            r3 = r11
        L10:
            r4 = 2
            r5 = 1
            if (r3 < 0) goto L22
            boolean r6 = r0.get(r3, r12)
            if (r6 == 0) goto L22
            r6 = r2[r4]
            int r6 = r6 + r5
            r2[r4] = r6
            int r3 = r3 + (-1)
            goto L10
        L22:
            r6 = 2143289344(0x7fc00000, float:NaN)
            if (r3 >= 0) goto L27
            return r6
        L27:
            if (r3 < 0) goto L3a
            boolean r7 = r0.get(r3, r12)
            if (r7 != 0) goto L3a
            r7 = r2[r5]
            if (r7 > r13) goto L3a
            int r7 = r7 + 1
            r2[r5] = r7
            int r3 = r3 + (-1)
            goto L27
        L3a:
            if (r3 < 0) goto Lc3
            r7 = r2[r5]
            if (r7 <= r13) goto L42
            goto Lc3
        L42:
            r7 = 0
            if (r3 < 0) goto L56
            boolean r8 = r0.get(r3, r12)
            if (r8 == 0) goto L56
            r8 = r2[r7]
            if (r8 > r13) goto L56
            int r8 = r8 + 1
            r2[r7] = r8
            int r3 = r3 + (-1)
            goto L42
        L56:
            r3 = r2[r7]
            if (r3 <= r13) goto L5b
            return r6
        L5b:
            int r11 = r11 + r5
        L5c:
            if (r11 >= r1) goto L6c
            boolean r3 = r0.get(r11, r12)
            if (r3 == 0) goto L6c
            r3 = r2[r4]
            int r3 = r3 + r5
            r2[r4] = r3
            int r11 = r11 + 1
            goto L5c
        L6c:
            if (r11 != r1) goto L6f
            return r6
        L6f:
            r3 = 3
            if (r11 >= r1) goto L83
            boolean r8 = r0.get(r11, r12)
            if (r8 != 0) goto L83
            r8 = r2[r3]
            if (r8 >= r13) goto L83
            int r8 = r8 + 1
            r2[r3] = r8
            int r11 = r11 + 1
            goto L6f
        L83:
            if (r11 == r1) goto Lc3
            r8 = r2[r3]
            if (r8 < r13) goto L8a
            goto Lc3
        L8a:
            r8 = 4
            if (r11 >= r1) goto L9e
            boolean r9 = r0.get(r11, r12)
            if (r9 == 0) goto L9e
            r9 = r2[r8]
            if (r9 >= r13) goto L9e
            int r9 = r9 + 1
            r2[r8] = r9
            int r11 = r11 + 1
            goto L8a
        L9e:
            r12 = r2[r8]
            if (r12 < r13) goto La3
            return r6
        La3:
            r13 = r2[r7]
            r0 = r2[r5]
            int r13 = r13 + r0
            r0 = r2[r4]
            int r13 = r13 + r0
            r0 = r2[r3]
            int r13 = r13 + r0
            int r13 = r13 + r12
            int r13 = r13 - r14
            int r12 = java.lang.Math.abs(r13)
            int r12 = r12 * 5
            if (r12 < r14) goto Lb9
            return r6
        Lb9:
            boolean r12 = foundPatternCross(r2)
            if (r12 == 0) goto Lc3
            float r6 = centerFromEnd(r2, r11)
        Lc3:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.crossCheckHorizontal(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final boolean handlePossibleCenter(int[] r7, int r8, int r9, boolean r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r7[r0]
            r2 = 1
            r3 = r7[r2]
            int r1 = r1 + r3
            r3 = 2
            r4 = r7[r3]
            int r1 = r1 + r4
            r4 = 3
            r4 = r7[r4]
            int r1 = r1 + r4
            r4 = 4
            r4 = r7[r4]
            int r1 = r1 + r4
            float r9 = centerFromEnd(r7, r9)
            int r9 = (int) r9
            r4 = r7[r3]
            float r8 = r6.crossCheckVertical(r8, r9, r4, r1)
            boolean r4 = java.lang.Float.isNaN(r8)
            if (r4 != 0) goto L7a
            int r4 = (int) r8
            r5 = r7[r3]
            float r9 = r6.crossCheckHorizontal(r9, r4, r5, r1)
            boolean r5 = java.lang.Float.isNaN(r9)
            if (r5 != 0) goto L7a
            if (r10 == 0) goto L41
            int r10 = (int) r9
            r7 = r7[r3]
            boolean r7 = r6.crossCheckDiagonal(r4, r10, r7, r1)
            if (r7 == 0) goto L7a
        L41:
            float r7 = (float) r1
            r10 = 1088421888(0x40e00000, float:7.0)
            float r7 = r7 / r10
        L45:
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r10 = r6.possibleCenters
            int r10 = r10.size()
            if (r0 >= r10) goto L68
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r10 = r6.possibleCenters
            java.lang.Object r10 = r10.get(r0)
            com.google.zxing.qrcode.detector.FinderPattern r10 = (com.google.zxing.qrcode.detector.FinderPattern) r10
            boolean r1 = r10.aboutEquals(r7, r8, r9)
            if (r1 == 0) goto L65
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r1 = r6.possibleCenters
            com.google.zxing.qrcode.detector.FinderPattern r7 = r10.combineEstimate(r8, r9, r7)
            r1.set(r0, r7)
            goto L79
        L65:
            int r0 = r0 + 1
            goto L45
        L68:
            com.google.zxing.qrcode.detector.FinderPattern r10 = new com.google.zxing.qrcode.detector.FinderPattern
            r10.<init>(r9, r8, r7)
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r7 = r6.possibleCenters
            r7.add(r10)
            com.google.zxing.ResultPointCallback r7 = r6.resultPointCallback
            if (r7 == 0) goto L79
            r7.foundPossibleResultPoint(r10)
        L79:
            return r2
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.handlePossibleCenter(int[], int, int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int findRowSkip() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r0 = r7.possibleCenters
            int r0 = r0.size()
            r1 = 0
            r2 = 1
            if (r0 > r2) goto L10
            return r1
        L10:
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r0 = r7.possibleCenters
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        L17:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L4e
            java.lang.Object r4 = r0.next()
            com.google.zxing.qrcode.detector.FinderPattern r4 = (com.google.zxing.qrcode.detector.FinderPattern) r4
            int r5 = r4.getCount()
            r6 = 2
            if (r5 < r6) goto L17
            if (r3 != 0) goto L2e
            r3 = r4
            goto L17
        L2e:
            r7.hasSkipped = r2
            float r0 = r3.getX()
            float r1 = r4.getX()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            float r1 = r3.getY()
            float r2 = r4.getY()
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 - r1
            int r0 = (int) r0
            int r0 = r0 / r6
            return r0
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.findRowSkip():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean haveMultiplyConfirmedCenters() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r0 = r9.possibleCenters
            int r0 = r0.size()
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r1 = r9.possibleCenters
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = 0
            r4 = r2
            r5 = r3
        L15:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L30
            java.lang.Object r6 = r1.next()
            com.google.zxing.qrcode.detector.FinderPattern r6 = (com.google.zxing.qrcode.detector.FinderPattern) r6
            int r7 = r6.getCount()
            r8 = 2
            if (r7 < r8) goto L15
            int r4 = r4 + 1
            float r6 = r6.getEstimatedModuleSize()
            float r5 = r5 + r6
            goto L15
        L30:
            r1 = 3
            if (r4 >= r1) goto L34
            return r2
        L34:
            float r0 = (float) r0
            float r0 = r5 / r0
            java.util.List<com.google.zxing.qrcode.detector.FinderPattern> r1 = r9.possibleCenters
            java.util.Iterator r1 = r1.iterator()
        L3d:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L54
            java.lang.Object r4 = r1.next()
            com.google.zxing.qrcode.detector.FinderPattern r4 = (com.google.zxing.qrcode.detector.FinderPattern) r4
            float r4 = r4.getEstimatedModuleSize()
            float r4 = r4 - r0
            float r4 = java.lang.Math.abs(r4)
            float r3 = r3 + r4
            goto L3d
        L54:
            r0 = 1028443341(0x3d4ccccd, float:0.05)
            float r5 = r5 * r0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L5d
            r2 = 1
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.haveMultiplyConfirmedCenters():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.qrcode.detector.FinderPattern[] selectBestPatterns() throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.selectBestPatterns():com.google.zxing.qrcode.detector.FinderPattern[]");
    }

    private static final class FurthestFromAverageComparator implements Comparator<FinderPattern>, Serializable {
        private final float average;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ FurthestFromAverageComparator(float r2, com.google.zxing.qrcode.detector.FinderPatternFinder.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.FurthestFromAverageComparator.<init>(float, com.google.zxing.qrcode.detector.FinderPatternFinder$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.google.zxing.qrcode.detector.FinderPattern r2, com.google.zxing.qrcode.detector.FinderPattern r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.qrcode.detector.FinderPattern r2 = (com.google.zxing.qrcode.detector.FinderPattern) r2
                com.google.zxing.qrcode.detector.FinderPattern r3 = (com.google.zxing.qrcode.detector.FinderPattern) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.FurthestFromAverageComparator.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private FurthestFromAverageComparator(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.average = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.FurthestFromAverageComparator.<init>(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(com.google.zxing.qrcode.detector.FinderPattern r2, com.google.zxing.qrcode.detector.FinderPattern r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r3 = r3.getEstimatedModuleSize()
                float r0 = r1.average
                float r3 = r3 - r0
                float r3 = java.lang.Math.abs(r3)
                float r2 = r2.getEstimatedModuleSize()
                float r0 = r1.average
                float r2 = r2 - r0
                float r2 = java.lang.Math.abs(r2)
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 >= 0) goto L21
                r2 = -1
                goto L28
            L21:
                int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r2 != 0) goto L27
                r2 = 0
                goto L28
            L27:
                r2 = 1
            L28:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.FurthestFromAverageComparator.compare2(com.google.zxing.qrcode.detector.FinderPattern, com.google.zxing.qrcode.detector.FinderPattern):int");
        }
    }

    private static final class CenterComparator implements Comparator<FinderPattern>, Serializable {
        private final float average;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ CenterComparator(float r2, com.google.zxing.qrcode.detector.FinderPatternFinder.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.CenterComparator.<init>(float, com.google.zxing.qrcode.detector.FinderPatternFinder$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.google.zxing.qrcode.detector.FinderPattern r2, com.google.zxing.qrcode.detector.FinderPattern r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.qrcode.detector.FinderPattern r2 = (com.google.zxing.qrcode.detector.FinderPattern) r2
                com.google.zxing.qrcode.detector.FinderPattern r3 = (com.google.zxing.qrcode.detector.FinderPattern) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.CenterComparator.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private CenterComparator(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.average = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.CenterComparator.<init>(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(com.google.zxing.qrcode.detector.FinderPattern r3, com.google.zxing.qrcode.detector.FinderPattern r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.getCount()
                int r1 = r3.getCount()
                if (r0 != r1) goto L33
                float r4 = r4.getEstimatedModuleSize()
                float r0 = r2.average
                float r4 = r4 - r0
                float r4 = java.lang.Math.abs(r4)
                float r3 = r3.getEstimatedModuleSize()
                float r0 = r2.average
                float r3 = r3 - r0
                float r3 = java.lang.Math.abs(r3)
                int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                if (r0 >= 0) goto L2b
                r3 = 1
                goto L32
            L2b:
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                if (r3 != 0) goto L31
                r3 = 0
                goto L32
            L31:
                r3 = -1
            L32:
                return r3
            L33:
                int r4 = r4.getCount()
                int r3 = r3.getCount()
                int r4 = r4 - r3
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.CenterComparator.compare2(com.google.zxing.qrcode.detector.FinderPattern, com.google.zxing.qrcode.detector.FinderPattern):int");
        }
    }
}
