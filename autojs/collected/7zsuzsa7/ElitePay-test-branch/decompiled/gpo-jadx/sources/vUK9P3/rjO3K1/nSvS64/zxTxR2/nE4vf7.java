package vUK9P3.rjO3K1.nSvS64.zxTxR2;

import java.util.List;
import vUK9P3.rjO3K1.oEnWf2;
import vUK9P3.rjO3K1.qHTYW2.fV5820;

/* JADX INFO: loaded from: classes2.dex */
final class nE4vf7 {
    private final int[] crossCheckStateCount;
    private final int height;
    private final fV5820 image;
    private final float moduleSize;
    private final List<oXpkm8> possibleCenters;
    private final oEnWf2 resultPointCallback;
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
    nE4vf7(vUK9P3.rjO3K1.qHTYW2.fV5820 r2, int r3, int r4, int r5, int r6, float r7, vUK9P3.rjO3K1.oEnWf2 r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.nE4vf7.<init>(vUK9P3.rjO3K1.qHTYW2.fV5820, int, int, int, int, float, vUK9P3.rjO3K1.oEnWf2):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.nE4vf7.centerFromEnd(int[], int):float");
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
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r9.image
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
            if (r6 < 0) goto L2b
            boolean r7 = r0.get(r11, r6)
            if (r7 == 0) goto L2b
            r7 = r2[r4]
            if (r7 <= r12) goto L24
            goto L2b
        L24:
            int r7 = r7 + 1
            r2[r4] = r7
            int r6 = r6 + (-1)
            goto L17
        L2b:
            r7 = 2143289344(0x7fc00000, float:NaN)
            if (r6 < 0) goto L9e
            r8 = r2[r4]
            if (r8 <= r12) goto L35
            goto L9e
        L35:
            if (r6 < 0) goto L49
            boolean r8 = r0.get(r11, r6)
            if (r8 != 0) goto L49
            r8 = r2[r3]
            if (r8 <= r12) goto L42
            goto L49
        L42:
            int r8 = r8 + 1
            r2[r3] = r8
            int r6 = r6 + (-1)
            goto L35
        L49:
            r6 = r2[r3]
            if (r6 <= r12) goto L4e
            return r7
        L4e:
            int r10 = r10 + r4
        L4f:
            if (r10 >= r1) goto L63
            boolean r6 = r0.get(r11, r10)
            if (r6 == 0) goto L63
            r6 = r2[r4]
            if (r6 <= r12) goto L5c
            goto L63
        L5c:
            int r6 = r6 + 1
            r2[r4] = r6
            int r10 = r10 + 1
            goto L4f
        L63:
            if (r10 == r1) goto L9e
            r6 = r2[r4]
            if (r6 <= r12) goto L6a
            goto L9e
        L6a:
            if (r10 >= r1) goto L7e
            boolean r6 = r0.get(r11, r10)
            if (r6 != 0) goto L7e
            r6 = r2[r5]
            if (r6 <= r12) goto L77
            goto L7e
        L77:
            int r6 = r6 + 1
            r2[r5] = r6
            int r10 = r10 + 1
            goto L6a
        L7e:
            r11 = r2[r5]
            if (r11 <= r12) goto L83
            return r7
        L83:
            r12 = r2[r3]
            r0 = r2[r4]
            int r12 = r12 + r0
            int r12 = r12 + r11
            int r12 = r12 - r13
            int r11 = java.lang.Math.abs(r12)
            int r11 = r11 * 5
            int r13 = r13 * r5
            if (r11 < r13) goto L94
            return r7
        L94:
            boolean r11 = r9.foundPatternCross(r2)
            if (r11 == 0) goto L9e
            float r7 = centerFromEnd(r2, r10)
        L9e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.nE4vf7.crossCheckVertical(int, int, int, int):float");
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
            if (r3 < r4) goto L12
            r6 = 1
            return r6
        L12:
            r4 = r6[r3]
            float r4 = (float) r4
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 < 0) goto L20
            return r2
        L20:
            int r3 = r3 + 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.nE4vf7.foundPatternCross(int[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 handlePossibleCenter(int[] r7, int r8, int r9) {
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
            if (r1 != 0) goto L5d
            r0 = r7[r0]
            r1 = r7[r2]
            int r0 = r0 + r1
            r7 = r7[r3]
            int r0 = r0 + r7
            float r7 = (float) r0
            r0 = 1077936128(0x40400000, float:3.0)
            float r7 = r7 / r0
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8> r0 = r6.possibleCenters
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L4c
            vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 r0 = new vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8
            r0.<init>(r9, r8, r7)
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8> r7 = r6.possibleCenters
            r7.add(r0)
            vUK9P3.rjO3K1.oEnWf2 r7 = r6.resultPointCallback
            if (r7 == 0) goto L5d
            r7.foundPossibleResultPoint(r0)
            goto L5d
        L4c:
            java.lang.Object r1 = r0.next()
            vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 r1 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8) r1
            boolean r2 = r1.aboutEquals(r7, r8, r9)
            if (r2 == 0) goto L34
            vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 r7 = r1.combineEstimate(r8, r9, r7)
            return r7
        L5d:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.nE4vf7.handlePossibleCenter(int[], int, int):vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 find() throws vUK9P3.rjO3K1.a1Rqz6 {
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
            if (r6 < r1) goto L2e
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8> r0 = r13.possibleCenters
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L29
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8> r0 = r13.possibleCenters
            java.lang.Object r0 = r0.get(r5)
            vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 r0 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8) r0
            return r0
        L29:
            vUK9P3.rjO3K1.a1Rqz6 r0 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r0
        L2e:
            r7 = r6 & 1
            r8 = 2
            if (r7 != 0) goto L37
            int r7 = r6 + 1
            int r7 = r7 / r8
            goto L3b
        L37:
            int r7 = r6 + 1
            int r7 = r7 / r8
            int r7 = -r7
        L3b:
            int r7 = r7 + r3
            r4[r5] = r5
            r9 = 1
            r4[r9] = r5
            r4[r8] = r5
            r10 = r0
        L44:
            if (r10 >= r2) goto L52
            vUK9P3.rjO3K1.qHTYW2.fV5820 r11 = r13.image
            boolean r11 = r11.get(r10, r7)
            if (r11 == 0) goto L4f
            goto L52
        L4f:
            int r10 = r10 + 1
            goto L44
        L52:
            r11 = r5
        L53:
            if (r10 < r2) goto L65
            boolean r8 = r13.foundPatternCross(r4)
            if (r8 == 0) goto L62
            vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 r7 = r13.handlePossibleCenter(r4, r7, r2)
            if (r7 == 0) goto L62
            return r7
        L62:
            int r6 = r6 + 1
            goto L16
        L65:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r12 = r13.image
            boolean r12 = r12.get(r10, r7)
            if (r12 == 0) goto L96
            if (r11 != r9) goto L75
            r12 = r4[r9]
            int r12 = r12 + r9
            r4[r9] = r12
            goto L9f
        L75:
            if (r11 != r8) goto L8e
            boolean r11 = r13.foundPatternCross(r4)
            if (r11 == 0) goto L84
            vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8 r11 = r13.handlePossibleCenter(r4, r7, r10)
            if (r11 == 0) goto L84
            return r11
        L84:
            r11 = r4[r8]
            r4[r5] = r11
            r4[r9] = r9
            r4[r8] = r5
            r11 = r9
            goto L9f
        L8e:
            int r11 = r11 + 1
            r12 = r4[r11]
            int r12 = r12 + r9
            r4[r11] = r12
            goto L9f
        L96:
            if (r11 != r9) goto L9a
            int r11 = r11 + 1
        L9a:
            r12 = r4[r11]
            int r12 = r12 + r9
            r4[r11] = r12
        L9f:
            int r10 = r10 + 1
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.nE4vf7.find():vUK9P3.rjO3K1.nSvS64.zxTxR2.oXpkm8");
    }
}
