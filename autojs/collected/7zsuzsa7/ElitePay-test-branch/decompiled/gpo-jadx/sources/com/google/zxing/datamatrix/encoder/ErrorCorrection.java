package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
public final class ErrorCorrection {
    private static final int[] ALOG;
    private static final int[][] FACTORS;
    private static final int[] FACTOR_SETS;
    private static final int[] LOG;
    private static final int MODULO_VALUE = 301;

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
            Method dump skipped, instruction units count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ErrorCorrection() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String encodeECC200(java.lang.String r11, com.google.zxing.datamatrix.encoder.SymbolInfo r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.length()
            int r1 = r12.getDataCapacity()
            if (r0 != r1) goto La6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r12.getDataCapacity()
            int r2 = r12.getErrorCodewords()
            int r1 = r1 + r2
            r0.<init>(r1)
            r0.append(r11)
            int r1 = r12.getInterleavedBlockCount()
            r2 = 1
            if (r1 != r2) goto L34
            int r12 = r12.getErrorCodewords()
            java.lang.String r11 = createECCBlock(r11, r12)
            r0.append(r11)
            goto La1
        L34:
            int r2 = r0.capacity()
            r0.setLength(r2)
            int[] r2 = new int[r1]
            int[] r3 = new int[r1]
            int[] r4 = new int[r1]
            r5 = 0
            r6 = r5
        L43:
            if (r6 >= r1) goto L62
            int r7 = r6 + 1
            int r8 = r12.getDataLengthForInterleavedBlock(r7)
            r2[r6] = r8
            int r8 = r12.getErrorLengthForInterleavedBlock(r7)
            r3[r6] = r8
            r4[r6] = r5
            if (r6 <= 0) goto L60
            int r8 = r6 + (-1)
            r8 = r4[r8]
            r9 = r2[r6]
            int r8 = r8 + r9
            r4[r6] = r8
        L60:
            r6 = r7
            goto L43
        L62:
            r4 = r5
        L63:
            if (r4 >= r1) goto La1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r7 = r2[r4]
            r6.<init>(r7)
            r7 = r4
        L6d:
            int r8 = r12.getDataCapacity()
            if (r7 >= r8) goto L7c
            char r8 = r11.charAt(r7)
            r6.append(r8)
            int r7 = r7 + r1
            goto L6d
        L7c:
            java.lang.String r6 = r6.toString()
            r7 = r3[r4]
            java.lang.String r6 = createECCBlock(r6, r7)
            r7 = r4
            r8 = r5
        L88:
            r9 = r3[r4]
            int r9 = r9 * r1
            if (r7 >= r9) goto L9e
            int r9 = r12.getDataCapacity()
            int r9 = r9 + r7
            int r10 = r8 + 1
            char r8 = r6.charAt(r8)
            r0.setCharAt(r9, r8)
            int r7 = r7 + r1
            r8 = r10
            goto L88
        L9e:
            int r4 = r4 + 1
            goto L63
        La1:
            java.lang.String r11 = r0.toString()
            return r11
        La6:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "The number of codewords does not match the selected symbol"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.encodeECC200(java.lang.String, com.google.zxing.datamatrix.encoder.SymbolInfo):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String createECCBlock(java.lang.CharSequence r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = r2.length()
            java.lang.String r2 = createECCBlock(r2, r0, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.createECCBlock(java.lang.CharSequence, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String createECCBlock(java.lang.CharSequence r11, int r12, int r13, int r14) {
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
            int[] r2 = com.google.zxing.datamatrix.encoder.ErrorCorrection.FACTOR_SETS
            int r3 = r2.length
            if (r1 >= r3) goto L14
            r2 = r2[r1]
            if (r2 != r14) goto L11
            goto L15
        L11:
            int r1 = r1 + 1
            goto L7
        L14:
            r1 = -1
        L15:
            if (r1 < 0) goto L8a
            int[][] r2 = com.google.zxing.datamatrix.encoder.ErrorCorrection.FACTORS
            r1 = r2[r1]
            char[] r2 = new char[r14]
            r3 = r0
        L1e:
            if (r3 >= r14) goto L25
            r2[r3] = r0
            int r3 = r3 + 1
            goto L1e
        L25:
            r3 = r12
        L26:
            int r4 = r12 + r13
            if (r3 >= r4) goto L76
            int r4 = r14 + (-1)
            char r5 = r2[r4]
            char r6 = r11.charAt(r3)
            r5 = r5 ^ r6
        L33:
            if (r4 <= 0) goto L5a
            if (r5 == 0) goto L51
            r6 = r1[r4]
            if (r6 == 0) goto L51
            int r7 = r4 + (-1)
            char r7 = r2[r7]
            int[] r8 = com.google.zxing.datamatrix.encoder.ErrorCorrection.ALOG
            int[] r9 = com.google.zxing.datamatrix.encoder.ErrorCorrection.LOG
            r10 = r9[r5]
            r6 = r9[r6]
            int r10 = r10 + r6
            int r10 = r10 % 255
            r6 = r8[r10]
            r6 = r6 ^ r7
            char r6 = (char) r6
            r2[r4] = r6
            goto L57
        L51:
            int r6 = r4 + (-1)
            char r6 = r2[r6]
            r2[r4] = r6
        L57:
            int r4 = r4 + (-1)
            goto L33
        L5a:
            if (r5 == 0) goto L71
            r4 = r1[r0]
            if (r4 == 0) goto L71
            int[] r6 = com.google.zxing.datamatrix.encoder.ErrorCorrection.ALOG
            int[] r7 = com.google.zxing.datamatrix.encoder.ErrorCorrection.LOG
            r5 = r7[r5]
            r4 = r7[r4]
            int r5 = r5 + r4
            int r5 = r5 % 255
            r4 = r6[r5]
            char r4 = (char) r4
            r2[r0] = r4
            goto L73
        L71:
            r2[r0] = r0
        L73:
            int r3 = r3 + 1
            goto L26
        L76:
            char[] r11 = new char[r14]
        L78:
            if (r0 >= r14) goto L85
            int r12 = r14 - r0
            int r12 = r12 + (-1)
            char r12 = r2[r12]
            r11[r0] = r12
            int r0 = r0 + 1
            goto L78
        L85:
            java.lang.String r11 = java.lang.String.valueOf(r11)
            return r11
        L8a:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Illegal number of error correction codewords specified: "
            r12.<init>(r13)
            java.lang.StringBuilder r12 = r12.append(r14)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.createECCBlock(java.lang.CharSequence, int, int, int):java.lang.String");
    }
}
