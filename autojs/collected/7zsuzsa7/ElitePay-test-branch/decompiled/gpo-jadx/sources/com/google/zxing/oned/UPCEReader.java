package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class UPCEReader extends UPCEANReader {
    private static final int[] MIDDLE_END_PATTERN;
    private static final int[][] NUMSYS_AND_CHECK_DIGIT_PATTERNS;
    private final int[] decodeMiddleCounters;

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
            r0 = 6
            int[] r0 = new int[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [1, 1, 1, 1, 1, 1} // fill-array
            com.google.zxing.oned.UPCEReader.MIDDLE_END_PATTERN = r0
            r0 = 10
            int[] r1 = new int[r0]
            r1 = {x0030: FILL_ARRAY_DATA , data: [56, 52, 50, 49, 44, 38, 35, 42, 41, 37} // fill-array
            int[] r0 = new int[r0]
            r0 = {x0048: FILL_ARRAY_DATA , data: [7, 11, 13, 14, 19, 25, 28, 21, 22, 26} // fill-array
            int[][] r0 = new int[][]{r1, r0}
            com.google.zxing.oned.UPCEReader.NUMSYS_AND_CHECK_DIGIT_PATTERNS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public UPCEReader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 4
            int[] r0 = new int[r0]
            r1.decodeMiddleCounters = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(com.google.zxing.common.BitArray r11, int[] r12, java.lang.StringBuilder r13) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r10.decodeMiddleCounters
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r3 = 3
            r0[r3] = r1
            int r3 = r11.getSize()
            r12 = r12[r2]
            r4 = r1
            r5 = r4
        L1b:
            r6 = 6
            if (r4 >= r6) goto L44
            if (r12 >= r3) goto L44
            int[][] r6 = com.google.zxing.oned.UPCEReader.L_AND_G_PATTERNS
            int r6 = decodeDigit(r11, r0, r12, r6)
            int r7 = r6 % 10
            int r7 = r7 + 48
            char r7 = (char) r7
            r13.append(r7)
            int r7 = r0.length
            r8 = r1
        L30:
            if (r8 >= r7) goto L38
            r9 = r0[r8]
            int r12 = r12 + r9
            int r8 = r8 + 1
            goto L30
        L38:
            r7 = 10
            if (r6 < r7) goto L41
            int r6 = 5 - r4
            int r6 = r2 << r6
            r5 = r5 | r6
        L41:
            int r4 = r4 + 1
            goto L1b
        L44:
            determineNumSysAndCheckDigit(r13, r5)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.decodeMiddle(com.google.zxing.common.BitArray, int[], java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    protected int[] decodeEnd(com.google.zxing.common.BitArray r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int[] r1 = com.google.zxing.oned.UPCEReader.MIDDLE_END_PATTERN
            int[] r3 = findGuardPattern(r3, r4, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.decodeEnd(com.google.zxing.common.BitArray, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    protected boolean checkChecksum(java.lang.String r2) throws com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = convertUPCEtoUPCA(r2)
            boolean r2 = super.checkChecksum(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.checkChecksum(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void determineNumSysAndCheckDigit(java.lang.StringBuilder r4, int r5) throws com.google.zxing.NotFoundException {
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
            r2 = 1
            if (r1 > r2) goto L2a
            r2 = r0
        Lb:
            r3 = 10
            if (r2 >= r3) goto L27
            int[][] r3 = com.google.zxing.oned.UPCEReader.NUMSYS_AND_CHECK_DIGIT_PATTERNS
            r3 = r3[r1]
            r3 = r3[r2]
            if (r5 != r3) goto L24
            int r1 = r1 + 48
            char r5 = (char) r1
            r4.insert(r0, r5)
            int r2 = r2 + 48
            char r5 = (char) r2
            r4.append(r5)
            return
        L24:
            int r2 = r2 + 1
            goto Lb
        L27:
            int r1 = r1 + 1
            goto L7
        L2a:
            com.google.zxing.NotFoundException r4 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.determineNumSysAndCheckDigit(java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    com.google.zxing.BarcodeFormat getBarcodeFormat() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.UPC_E
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.getBarcodeFormat():com.google.zxing.BarcodeFormat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String convertUPCEtoUPCA(java.lang.String r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 6
            char[] r0 = new char[r0]
            r1 = 1
            r2 = 7
            r3 = 0
            r10.getChars(r1, r2, r0, r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r4 = 12
            r1.<init>(r4)
            char r4 = r10.charAt(r3)
            r1.append(r4)
            r4 = 5
            char r5 = r0[r4]
            java.lang.String r6 = "00000"
            java.lang.String r7 = "0000"
            r8 = 3
            r9 = 2
            switch(r5) {
                case 48: goto L49;
                case 49: goto L49;
                case 50: goto L49;
                case 51: goto L3f;
                case 52: goto L32;
                default: goto L28;
            }
        L28:
            r1.append(r0, r3, r4)
            r1.append(r7)
            r1.append(r5)
            goto L55
        L32:
            r4 = 4
            r1.append(r0, r3, r4)
            r1.append(r6)
            char r0 = r0[r4]
            r1.append(r0)
            goto L55
        L3f:
            r1.append(r0, r3, r8)
            r1.append(r6)
            r1.append(r0, r8, r9)
            goto L55
        L49:
            r1.append(r0, r3, r9)
            r1.append(r5)
            r1.append(r7)
            r1.append(r0, r9, r8)
        L55:
            char r10 = r10.charAt(r2)
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEReader.convertUPCEtoUPCA(java.lang.String):java.lang.String");
    }
}
