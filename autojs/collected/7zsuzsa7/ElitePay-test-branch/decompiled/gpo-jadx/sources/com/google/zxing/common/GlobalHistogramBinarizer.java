package com.google.zxing.common;

import com.google.zxing.Binarizer;

/* JADX INFO: loaded from: classes2.dex */
public class GlobalHistogramBinarizer extends Binarizer {
    private static final byte[] EMPTY;
    private static final int LUMINANCE_BITS = 5;
    private static final int LUMINANCE_BUCKETS = 32;
    private static final int LUMINANCE_SHIFT = 3;
    private final int[] buckets;
    private byte[] luminances;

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
            r0 = 0
            byte[] r0 = new byte[r0]
            com.google.zxing.common.GlobalHistogramBinarizer.EMPTY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GlobalHistogramBinarizer(com.google.zxing.LuminanceSource r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            byte[] r2 = com.google.zxing.common.GlobalHistogramBinarizer.EMPTY
            r1.luminances = r2
            r2 = 32
            int[] r2 = new int[r2]
            r1.buckets = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.<init>(com.google.zxing.LuminanceSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Binarizer
    public com.google.zxing.common.BitArray getBlackRow(int r11, com.google.zxing.common.BitArray r12) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.LuminanceSource r0 = r10.getLuminanceSource()
            int r1 = r0.getWidth()
            if (r12 == 0) goto L1a
            int r2 = r12.getSize()
            if (r2 >= r1) goto L16
            goto L1a
        L16:
            r12.clear()
            goto L1f
        L1a:
            com.google.zxing.common.BitArray r12 = new com.google.zxing.common.BitArray
            r12.<init>(r1)
        L1f:
            r10.initArrays(r1)
            byte[] r2 = r10.luminances
            byte[] r11 = r0.getRow(r11, r2)
            int[] r0 = r10.buckets
            r2 = 0
            r3 = r2
        L2c:
            r4 = 1
            if (r3 >= r1) goto L3d
            r5 = r11[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 >> 3
            r6 = r0[r5]
            int r6 = r6 + r4
            r0[r5] = r6
            int r3 = r3 + 1
            goto L2c
        L3d:
            int r0 = estimateBlackPoint(r0)
            r2 = r11[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = r11[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r5 = r4
            r9 = r3
            r3 = r2
            r2 = r9
        L4d:
            int r6 = r1 + (-1)
            if (r5 >= r6) goto L66
            int r6 = r5 + 1
            r7 = r11[r6]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r8 = r2 * 4
            int r8 = r8 - r3
            int r8 = r8 - r7
            int r8 = r8 / 2
            if (r8 >= r0) goto L62
            r12.set(r5)
        L62:
            r3 = r2
            r5 = r6
            r2 = r7
            goto L4d
        L66:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.getBlackRow(int, com.google.zxing.common.BitArray):com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Binarizer
    public com.google.zxing.common.BitMatrix getBlackMatrix() throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.LuminanceSource r0 = r12.getLuminanceSource()
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            com.google.zxing.common.BitMatrix r3 = new com.google.zxing.common.BitMatrix
            r3.<init>(r1, r2)
            r12.initArrays(r1)
            int[] r4 = r12.buckets
            r5 = 1
            r6 = r5
        L1d:
            r7 = 5
            if (r6 >= r7) goto L41
            int r8 = r2 * r6
            int r8 = r8 / r7
            byte[] r9 = r12.luminances
            byte[] r8 = r0.getRow(r8, r9)
            int r9 = r1 * 4
            int r9 = r9 / r7
            int r7 = r1 / 5
        L2e:
            if (r7 >= r9) goto L3e
            r10 = r8[r7]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 >> 3
            r11 = r4[r10]
            int r11 = r11 + r5
            r4[r10] = r11
            int r7 = r7 + 1
            goto L2e
        L3e:
            int r6 = r6 + 1
            goto L1d
        L41:
            int r4 = estimateBlackPoint(r4)
            byte[] r0 = r0.getMatrix()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r2) goto L63
            int r7 = r6 * r1
            r8 = r5
        L50:
            if (r8 >= r1) goto L60
            int r9 = r7 + r8
            r9 = r0[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            if (r9 >= r4) goto L5d
            r3.set(r8, r6)
        L5d:
            int r8 = r8 + 1
            goto L50
        L60:
            int r6 = r6 + 1
            goto L4b
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Binarizer
    public com.google.zxing.Binarizer createBinarizer(com.google.zxing.LuminanceSource r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.GlobalHistogramBinarizer r0 = new com.google.zxing.common.GlobalHistogramBinarizer
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.createBinarizer(com.google.zxing.LuminanceSource):com.google.zxing.Binarizer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initArrays(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r2.luminances
            int r0 = r0.length
            if (r0 >= r3) goto Le
            byte[] r3 = new byte[r3]
            r2.luminances = r3
        Le:
            r3 = 0
            r0 = r3
        L10:
            r1 = 32
            if (r0 >= r1) goto L1b
            int[] r1 = r2.buckets
            r1[r0] = r3
            int r0 = r0 + 1
            goto L10
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.initArrays(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int estimateBlackPoint(int[] r9) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
            r5 = r4
        Lb:
            if (r2 >= r0) goto L19
            r6 = r9[r2]
            if (r6 <= r3) goto L13
            r5 = r2
            r3 = r6
        L13:
            if (r6 <= r4) goto L16
            r4 = r6
        L16:
            int r2 = r2 + 1
            goto Lb
        L19:
            r2 = r1
            r3 = r2
        L1b:
            if (r1 >= r0) goto L2a
            int r6 = r1 - r5
            r7 = r9[r1]
            int r7 = r7 * r6
            int r7 = r7 * r6
            if (r7 <= r3) goto L27
            r2 = r1
            r3 = r7
        L27:
            int r1 = r1 + 1
            goto L1b
        L2a:
            if (r5 <= r2) goto L2d
            goto L30
        L2d:
            r8 = r5
            r5 = r2
            r2 = r8
        L30:
            int r1 = r5 - r2
            int r0 = r0 / 16
            if (r1 <= r0) goto L52
            int r0 = r5 + (-1)
            r1 = -1
            r3 = r1
            r1 = r0
        L3b:
            if (r0 <= r2) goto L4f
            int r6 = r0 - r2
            int r6 = r6 * r6
            int r7 = r5 - r0
            int r6 = r6 * r7
            r7 = r9[r0]
            int r7 = r4 - r7
            int r6 = r6 * r7
            if (r6 <= r3) goto L4c
            r1 = r0
            r3 = r6
        L4c:
            int r0 = r0 + (-1)
            goto L3b
        L4f:
            int r9 = r1 << 3
            return r9
        L52:
            com.google.zxing.NotFoundException r9 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GlobalHistogramBinarizer.estimateBlackPoint(int[]):int");
    }
}
