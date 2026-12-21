package com.google.zxing.qrcode.detector;

import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AlignmentPatternFinder {
    private final int[] crossCheckStateCount;
    private final int height;
    private final BitMatrix image;
    private final float moduleSize;
    private final List<AlignmentPattern> possibleCenters;
    private final ResultPointCallback resultPointCallback;
    private final int startX;
    private final int startY;
    private final int width;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AlignmentPatternFinder(com.google.zxing.common.BitMatrix r2, int r3, int r4, int r5, int r6, float r7, com.google.zxing.ResultPointCallback r8) {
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
            r0 = 5
            r2.<init>(r0)
            r1.possibleCenters = r2
            r1.startX = r3
            r1.startY = r4
            r1.width = r5
            r1.height = r6
            r1.moduleSize = r7
            r2 = 3
            int[] r2 = new int[r2]
            r1.crossCheckStateCount = r2
            r1.resultPointCallback = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.AlignmentPatternFinder.<init>(com.google.zxing.common.BitMatrix, int, int, int, int, float, com.google.zxing.ResultPointCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.qrcode.detector.AlignmentPattern find() throws com.google.zxing.NotFoundException {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r13.startX
            int r1 = r13.height
            int r2 = r13.width
            int r2 = r2 + r0
            int r3 = r13.startY
            int r4 = r1 / 2
            int r3 = r3 + r4
            r4 = 3
            int[] r4 = new int[r4]
            r5 = 0
            r6 = r5
        L16:
            if (r6 >= r1) goto L8b
            r7 = r6 & 1
            r8 = 2
            if (r7 != 0) goto L21
            int r7 = r6 + 1
            int r7 = r7 / r8
            goto L25
        L21:
            int r7 = r6 + 1
            int r7 = r7 / r8
            int r7 = -r7
        L25:
            int r7 = r7 + r3
            r4[r5] = r5
            r9 = 1
            r4[r9] = r5
            r4[r8] = r5
            r10 = r0
        L2e:
            if (r10 >= r2) goto L3b
            com.google.zxing.common.BitMatrix r11 = r13.image
            boolean r11 = r11.get(r10, r7)
            if (r11 != 0) goto L3b
            int r10 = r10 + 1
            goto L2e
        L3b:
            r11 = r5
        L3c:
            if (r10 >= r2) goto L7b
            com.google.zxing.common.BitMatrix r12 = r13.image
            boolean r12 = r12.get(r10, r7)
            if (r12 == 0) goto L6f
            if (r11 != r9) goto L4e
            r12 = r4[r11]
            int r12 = r12 + r9
            r4[r11] = r12
            goto L78
        L4e:
            if (r11 != r8) goto L67
            boolean r11 = r13.foundPatternCross(r4)
            if (r11 == 0) goto L5d
            com.google.zxing.qrcode.detector.AlignmentPattern r11 = r13.handlePossibleCenter(r4, r7, r10)
            if (r11 == 0) goto L5d
            return r11
        L5d:
            r11 = r4[r8]
            r4[r5] = r11
            r4[r9] = r9
            r4[r8] = r5
            r11 = r9
            goto L78
        L67:
            int r11 = r11 + 1
            r12 = r4[r11]
            int r12 = r12 + r9
            r4[r11] = r12
            goto L78
        L6f:
            if (r11 != r9) goto L73
            int r11 = r11 + 1
        L73:
            r12 = r4[r11]
            int r12 = r12 + r9
            r4[r11] = r12
        L78:
            int r10 = r10 + 1
            goto L3c
        L7b:
            boolean r8 = r13.foundPatternCross(r4)
            if (r8 == 0) goto L88
            com.google.zxing.qrcode.detector.AlignmentPattern r7 = r13.handlePossibleCenter(r4, r7, r2)
            if (r7 == 0) goto L88
            return r7
        L88:
            int r6 = r6 + 1
            goto L16
        L8b:
            java.util.List<com.google.zxing.qrcode.detector.AlignmentPattern> r0 = r13.possibleCenters
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L9c
            java.util.List<com.google.zxing.qrcode.detector.AlignmentPattern> r0 = r13.possibleCenters
            java.lang.Object r0 = r0.get(r5)
            com.google.zxing.qrcode.detector.AlignmentPattern r0 = (com.google.zxing.qrcode.detector.AlignmentPattern) r0
            return r0
        L9c:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.AlignmentPatternFinder.find():com.google.zxing.qrcode.detector.AlignmentPattern");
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
            r0 = 2
            r0 = r1[r0]
            int r2 = r2 - r0
            float r2 = (float) r2
            r0 = 1
            r1 = r1[r0]
            float r1 = (float) r1
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            float r2 = r2 - r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.AlignmentPatternFinder.centerFromEnd(int[], int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean foundPatternCross(int[] r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.moduleSize
            r1 = 1073741824(0x40000000, float:2.0)
            float r1 = r0 / r1
            r2 = 0
            r3 = r2
        Ld:
            r4 = 3
            if (r3 >= r4) goto L21
            r4 = r6[r3]
            float r4 = (float) r4
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 < 0) goto L1e
            return r2
        L1e:
            int r3 = r3 + 1
            goto Ld
        L21:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.AlignmentPatternFinder.foundPatternCross(int[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float crossCheckVertical(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r9.image
            int r1 = r0.getHeight()
            int[] r2 = r9.crossCheckStateCount
            r3 = 0
            r2[r3] = r3
            r4 = 1
            r2[r4] = r3
            r5 = 2
            r2[r5] = r3
            r6 = r10
        L17:
            if (r6 < 0) goto L2a
            boolean r7 = r0.get(r11, r6)
            if (r7 == 0) goto L2a
            r7 = r2[r4]
            if (r7 > r12) goto L2a
            int r7 = r7 + 1
            r2[r4] = r7
            int r6 = r6 + (-1)
            goto L17
        L2a:
            r7 = 2143289344(0x7fc00000, float:NaN)
            if (r6 < 0) goto L9a
            r8 = r2[r4]
            if (r8 <= r12) goto L34
            goto L9a
        L34:
            if (r6 < 0) goto L47
            boolean r8 = r0.get(r11, r6)
            if (r8 != 0) goto L47
            r8 = r2[r3]
            if (r8 > r12) goto L47
            int r8 = r8 + 1
            r2[r3] = r8
            int r6 = r6 + (-1)
            goto L34
        L47:
            r6 = r2[r3]
            if (r6 <= r12) goto L4c
            return r7
        L4c:
            int r10 = r10 + r4
        L4d:
            if (r10 >= r1) goto L60
            boolean r6 = r0.get(r11, r10)
            if (r6 == 0) goto L60
            r6 = r2[r4]
            if (r6 > r12) goto L60
            int r6 = r6 + 1
            r2[r4] = r6
            int r10 = r10 + 1
            goto L4d
        L60:
            if (r10 == r1) goto L9a
            r6 = r2[r4]
            if (r6 <= r12) goto L67
            goto L9a
        L67:
            if (r10 >= r1) goto L7a
            boolean r6 = r0.get(r11, r10)
            if (r6 != 0) goto L7a
            r6 = r2[r5]
            if (r6 > r12) goto L7a
            int r6 = r6 + 1
            r2[r5] = r6
            int r10 = r10 + 1
            goto L67
        L7a:
            r11 = r2[r5]
            if (r11 <= r12) goto L7f
            return r7
        L7f:
            r12 = r2[r3]
            r0 = r2[r4]
            int r12 = r12 + r0
            int r12 = r12 + r11
            int r12 = r12 - r13
            int r11 = java.lang.Math.abs(r12)
            int r11 = r11 * 5
            int r13 = r13 * r5
            if (r11 < r13) goto L90
            return r7
        L90:
            boolean r11 = r9.foundPatternCross(r2)
            if (r11 == 0) goto L9a
            float r7 = centerFromEnd(r2, r10)
        L9a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.AlignmentPatternFinder.crossCheckVertical(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.qrcode.detector.AlignmentPattern handlePossibleCenter(int[] r7, int r8, int r9) {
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
            float r9 = centerFromEnd(r7, r9)
            int r4 = (int) r9
            r5 = r7[r2]
            int r5 = r5 * r3
            float r8 = r6.crossCheckVertical(r8, r4, r5, r1)
            boolean r1 = java.lang.Float.isNaN(r8)
            if (r1 != 0) goto L5c
            r0 = r7[r0]
            r1 = r7[r2]
            int r0 = r0 + r1
            r7 = r7[r3]
            int r0 = r0 + r7
            float r7 = (float) r0
            r0 = 1077936128(0x40400000, float:3.0)
            float r7 = r7 / r0
            java.util.List<com.google.zxing.qrcode.detector.AlignmentPattern> r0 = r6.possibleCenters
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r0.next()
            com.google.zxing.qrcode.detector.AlignmentPattern r1 = (com.google.zxing.qrcode.detector.AlignmentPattern) r1
            boolean r2 = r1.aboutEquals(r7, r8, r9)
            if (r2 == 0) goto L34
            com.google.zxing.qrcode.detector.AlignmentPattern r7 = r1.combineEstimate(r8, r9, r7)
            return r7
        L4b:
            com.google.zxing.qrcode.detector.AlignmentPattern r0 = new com.google.zxing.qrcode.detector.AlignmentPattern
            r0.<init>(r9, r8, r7)
            java.util.List<com.google.zxing.qrcode.detector.AlignmentPattern> r7 = r6.possibleCenters
            r7.add(r0)
            com.google.zxing.ResultPointCallback r7 = r6.resultPointCallback
            if (r7 == 0) goto L5c
            r7.foundPossibleResultPoint(r0)
        L5c:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.AlignmentPatternFinder.handlePossibleCenter(int[], int, int):com.google.zxing.qrcode.detector.AlignmentPattern");
    }
}
