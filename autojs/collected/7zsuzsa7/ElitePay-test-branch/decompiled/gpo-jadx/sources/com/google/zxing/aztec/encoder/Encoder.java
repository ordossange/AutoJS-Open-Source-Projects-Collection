package com.google.zxing.aztec.encoder;

/* JADX INFO: loaded from: classes.dex */
public final class Encoder {
    public static final int DEFAULT_AZTEC_LAYERS = 0;
    public static final int DEFAULT_EC_PERCENT = 33;
    private static final int MAX_NB_BITS = 32;
    private static final int MAX_NB_BITS_COMPACT = 4;
    private static final int[] WORD_SIZE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int totalBitsInLayer(int r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto La
            r2 = 88
            goto Lc
        La:
            r2 = 112(0x70, float:1.57E-43)
        Lc:
            int r0 = r1 * 16
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.totalBitsInLayer(int, boolean):int");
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
            r0 = 33
            int[] r0 = new int[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12} // fill-array
            com.google.zxing.aztec.encoder.Encoder.WORD_SIZE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Encoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.aztec.encoder.AztecCode encode(byte[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 33
            r1 = 0
            com.google.zxing.aztec.encoder.AztecCode r2 = encode(r2, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.encode(byte[]):com.google.zxing.aztec.encoder.AztecCode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.aztec.encoder.AztecCode encode(byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.encode(byte[], int, int):com.google.zxing.aztec.encoder.AztecCode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void drawBullsEye(com.google.zxing.common.BitMatrix r4, int r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 >= r6) goto L21
            int r1 = r5 - r0
            r2 = r1
        Lb:
            int r3 = r5 + r0
            if (r2 > r3) goto L1e
            r4.set(r2, r1)
            r4.set(r2, r3)
            r4.set(r1, r2)
            r4.set(r3, r2)
            int r2 = r2 + 1
            goto Lb
        L1e:
            int r0 = r0 + 2
            goto L6
        L21:
            int r0 = r5 - r6
            r4.set(r0, r0)
            int r1 = r0 + 1
            r4.set(r1, r0)
            r4.set(r0, r1)
            int r5 = r5 + r6
            r4.set(r5, r0)
            r4.set(r5, r1)
            int r6 = r5 + (-1)
            r4.set(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.drawBullsEye(com.google.zxing.common.BitMatrix, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.BitArray generateModeMessage(boolean r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>()
            r1 = 4
            if (r2 == 0) goto L20
            int r3 = r3 + (-1)
            r2 = 2
            r0.appendBits(r3, r2)
            int r4 = r4 + (-1)
            r2 = 6
            r0.appendBits(r4, r2)
            r2 = 28
            com.google.zxing.common.BitArray r2 = generateCheckWords(r0, r2, r1)
            goto L33
        L20:
            int r3 = r3 + (-1)
            r2 = 5
            r0.appendBits(r3, r2)
            int r4 = r4 + (-1)
            r2 = 11
            r0.appendBits(r4, r2)
            r2 = 40
            com.google.zxing.common.BitArray r2 = generateCheckWords(r0, r2, r1)
        L33:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.generateModeMessage(boolean, int, int):com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void drawModeMessage(com.google.zxing.common.BitMatrix r2, boolean r3, int r4, com.google.zxing.common.BitArray r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r4 / 2
            r0 = 0
            if (r3 == 0) goto L45
        La:
            r3 = 7
            if (r0 >= r3) goto L84
            int r3 = r4 + (-3)
            int r3 = r3 + r0
            boolean r1 = r5.get(r0)
            if (r1 == 0) goto L1b
            int r1 = r4 + (-5)
            r2.set(r3, r1)
        L1b:
            int r1 = r0 + 7
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L28
            int r1 = r4 + 5
            r2.set(r1, r3)
        L28:
            int r1 = 20 - r0
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L35
            int r1 = r4 + 5
            r2.set(r3, r1)
        L35:
            int r1 = 27 - r0
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L42
            int r1 = r4 + (-5)
            r2.set(r1, r3)
        L42:
            int r0 = r0 + 1
            goto La
        L45:
            r3 = 10
            if (r0 >= r3) goto L84
            int r3 = r4 + (-5)
            int r3 = r3 + r0
            int r1 = r0 / 5
            int r3 = r3 + r1
            boolean r1 = r5.get(r0)
            if (r1 == 0) goto L5a
            int r1 = r4 + (-7)
            r2.set(r3, r1)
        L5a:
            int r1 = r0 + 10
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L67
            int r1 = r4 + 7
            r2.set(r1, r3)
        L67:
            int r1 = 29 - r0
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L74
            int r1 = r4 + 7
            r2.set(r3, r1)
        L74:
            int r1 = 39 - r0
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L81
            int r1 = r4 + (-7)
            r2.set(r1, r3)
        L81:
            int r0 = r0 + 1
            goto L45
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.drawModeMessage(com.google.zxing.common.BitMatrix, boolean, int, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitArray generateCheckWords(com.google.zxing.common.BitArray r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getSize()
            int r0 = r0 / r5
            com.google.zxing.common.reedsolomon.ReedSolomonEncoder r1 = new com.google.zxing.common.reedsolomon.ReedSolomonEncoder
            com.google.zxing.common.reedsolomon.GenericGF r2 = getGF(r5)
            r1.<init>(r2)
            int r2 = r4 / r5
            int[] r3 = bitsToWords(r3, r5, r2)
            int r2 = r2 - r0
            r1.encode(r3, r2)
            int r4 = r4 % r5
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>()
            r1 = 0
            r0.appendBits(r1, r4)
            int r4 = r3.length
        L28:
            if (r1 >= r4) goto L32
            r2 = r3[r1]
            r0.appendBits(r2, r5)
            int r1 = r1 + 1
            goto L28
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.generateCheckWords(com.google.zxing.common.BitArray, int, int):com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] bitsToWords(com.google.zxing.common.BitArray r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r9 = new int[r9]
            int r0 = r7.getSize()
            int r0 = r0 / r8
            r1 = 0
            r2 = r1
        Le:
            if (r2 >= r0) goto L2e
            r3 = r1
            r4 = r3
        L12:
            if (r3 >= r8) goto L29
            int r5 = r2 * r8
            int r5 = r5 + r3
            boolean r5 = r7.get(r5)
            if (r5 == 0) goto L24
            int r5 = r8 - r3
            r6 = 1
            int r5 = r5 - r6
            int r5 = r6 << r5
            goto L25
        L24:
            r5 = r1
        L25:
            r4 = r4 | r5
            int r3 = r3 + 1
            goto L12
        L29:
            r9[r2] = r4
            int r2 = r2 + 1
            goto Le
        L2e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.bitsToWords(com.google.zxing.common.BitArray, int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.reedsolomon.GenericGF getGF(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            if (r3 == r0) goto L38
            r0 = 6
            if (r3 == r0) goto L35
            r0 = 8
            if (r3 == r0) goto L32
            r0 = 10
            if (r3 == r0) goto L2f
            r0 = 12
            if (r3 != r0) goto L1a
            com.google.zxing.common.reedsolomon.GenericGF r3 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_12
            return r3
        L1a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported word size "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L2f:
            com.google.zxing.common.reedsolomon.GenericGF r3 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_10
            return r3
        L32:
            com.google.zxing.common.reedsolomon.GenericGF r3 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_8
            return r3
        L35:
            com.google.zxing.common.reedsolomon.GenericGF r3 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_6
            return r3
        L38:
            com.google.zxing.common.reedsolomon.GenericGF r3 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_PARAM
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.getGF(int):com.google.zxing.common.reedsolomon.GenericGF");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.BitArray stuffBits(com.google.zxing.common.BitArray r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>()
            int r1 = r9.getSize()
            r2 = 1
            int r3 = r2 << r10
            int r3 = r3 + (-2)
            r4 = 0
            r5 = r4
        L15:
            if (r5 >= r1) goto L45
            r6 = r4
            r7 = r6
        L19:
            if (r6 >= r10) goto L2e
            int r8 = r5 + r6
            if (r8 >= r1) goto L25
            boolean r8 = r9.get(r8)
            if (r8 == 0) goto L2b
        L25:
            int r8 = r10 + (-1)
            int r8 = r8 - r6
            int r8 = r2 << r8
            r7 = r7 | r8
        L2b:
            int r6 = r6 + 1
            goto L19
        L2e:
            r6 = r7 & r3
            if (r6 != r3) goto L38
            r0.appendBits(r6, r10)
        L35:
            int r5 = r5 + (-1)
            goto L43
        L38:
            if (r6 != 0) goto L40
            r6 = r7 | 1
            r0.appendBits(r6, r10)
            goto L35
        L40:
            r0.appendBits(r7, r10)
        L43:
            int r5 = r5 + r10
            goto L15
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.Encoder.stuffBits(com.google.zxing.common.BitArray, int):com.google.zxing.common.BitArray");
    }
}
