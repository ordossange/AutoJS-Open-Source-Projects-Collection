package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class PDF417CodewordDecoder {
    private static final float[][] RATIOS_TABLE;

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
            int[] r0 = com.google.zxing.pdf417.PDF417Common.SYMBOL_TABLE
            int r0 = r0.length
            r1 = 2
            int[] r1 = new int[r1]
            r2 = 1
            r3 = 8
            r1[r2] = r3
            r2 = 0
            r1[r2] = r0
            java.lang.Class r0 = java.lang.Float.TYPE
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r1)
            float[][] r0 = (float[][]) r0
            com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.RATIOS_TABLE = r0
            r0 = r2
        L1e:
            int[] r1 = com.google.zxing.pdf417.PDF417Common.SYMBOL_TABLE
            int r1 = r1.length
            if (r0 >= r1) goto L49
            int[] r1 = com.google.zxing.pdf417.PDF417Common.SYMBOL_TABLE
            r1 = r1[r0]
            r4 = r1 & 1
            r5 = r2
        L2a:
            if (r5 >= r3) goto L46
            r6 = 0
        L2d:
            r7 = r1 & 1
            if (r7 != r4) goto L37
            r7 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 + r7
            int r1 = r1 >> 1
            goto L2d
        L37:
            float[][] r4 = com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.RATIOS_TABLE
            r4 = r4[r0]
            int r8 = 7 - r5
            r9 = 1099431936(0x41880000, float:17.0)
            float r6 = r6 / r9
            r4[r8] = r6
            int r5 = r5 + 1
            r4 = r7
            goto L2a
        L46:
            int r0 = r0 + 1
            goto L1e
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PDF417CodewordDecoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getDecodedValue(int[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = sampleBitCounts(r2)
            int r0 = getDecodedCodewordValue(r0)
            r1 = -1
            if (r0 == r1) goto L11
            return r0
        L11:
            int r2 = getClosestDecodedValue(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.getDecodedValue(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] sampleBitCounts(int[] r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = com.google.zxing.pdf417.PDF417Common.getBitCountSum(r8)
            float r0 = (float) r0
            r1 = 8
            int[] r1 = new int[r1]
            r2 = 0
            r3 = r2
            r4 = r3
        L11:
            r5 = 17
            if (r2 >= r5) goto L34
            r5 = 1107820544(0x42080000, float:34.0)
            float r5 = r0 / r5
            float r6 = (float) r2
            float r6 = r6 * r0
            r7 = 1099431936(0x41880000, float:17.0)
            float r6 = r6 / r7
            float r5 = r5 + r6
            r6 = r8[r4]
            int r7 = r3 + r6
            float r7 = (float) r7
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 > 0) goto L2b
            int r3 = r3 + r6
            int r4 = r4 + 1
        L2b:
            r5 = r1[r4]
            int r5 = r5 + 1
            r1[r4] = r5
            int r2 = r2 + 1
            goto L11
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.sampleBitCounts(int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getDecodedCodewordValue(int[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = getBitValue(r2)
            int r0 = com.google.zxing.pdf417.PDF417Common.getCodeword(r2)
            r1 = -1
            if (r0 != r1) goto L11
            r2 = r1
        L11:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.getDecodedCodewordValue(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getBitValue(int[] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2 = 0
            r3 = r2
        L9:
            int r4 = r7.length
            if (r3 >= r4) goto L21
            r4 = r2
        Ld:
            r5 = r7[r3]
            if (r4 >= r5) goto L1e
            r5 = 1
            long r0 = r0 << r5
            int r6 = r3 % 2
            if (r6 != 0) goto L18
            goto L19
        L18:
            r5 = r2
        L19:
            long r5 = (long) r5
            long r0 = r0 | r5
            int r4 = r4 + 1
            goto Ld
        L1e:
            int r3 = r3 + 1
            goto L9
        L21:
            int r7 = (int) r0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.getBitValue(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getClosestDecodedValue(int[] r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = com.google.zxing.pdf417.PDF417Common.getBitCountSum(r10)
            r1 = 8
            float[] r2 = new float[r1]
            r3 = 0
            r4 = r3
        Lf:
            if (r4 >= r1) goto L1b
            r5 = r10[r4]
            float r5 = (float) r5
            float r6 = (float) r0
            float r5 = r5 / r6
            r2[r4] = r5
            int r4 = r4 + 1
            goto Lf
        L1b:
            r10 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r0 = -1
            r4 = r3
        L20:
            float[][] r5 = com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.RATIOS_TABLE
            int r6 = r5.length
            if (r4 >= r6) goto L47
            r5 = r5[r4]
            r6 = 0
            r7 = r3
        L29:
            if (r7 >= r1) goto L3a
            r8 = r5[r7]
            r9 = r2[r7]
            float r8 = r8 - r9
            float r8 = r8 * r8
            float r6 = r6 + r8
            int r8 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r8 < 0) goto L37
            goto L3a
        L37:
            int r7 = r7 + 1
            goto L29
        L3a:
            int r5 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r5 >= 0) goto L44
            int[] r10 = com.google.zxing.pdf417.PDF417Common.SYMBOL_TABLE
            r10 = r10[r4]
            r0 = r10
            r10 = r6
        L44:
            int r4 = r4 + 1
            goto L20
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.getClosestDecodedValue(int[]):int");
    }
}
