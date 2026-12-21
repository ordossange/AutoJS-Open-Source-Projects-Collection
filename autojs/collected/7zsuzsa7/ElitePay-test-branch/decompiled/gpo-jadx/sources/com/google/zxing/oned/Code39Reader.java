package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class Code39Reader extends OneDReader {
    private static final char[] ALPHABET;
    static final String ALPHABET_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%";
    private static final int ASTERISK_ENCODING;
    static final int[] CHARACTER_ENCODINGS;
    private final int[] counters;
    private final StringBuilder decodeRowResult;
    private final boolean extendedMode;
    private final boolean usingCheckDigit;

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
            java.lang.String r0 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%"
            char[] r0 = r0.toCharArray()
            com.google.zxing.oned.Code39Reader.ALPHABET = r0
            r0 = 44
            int[] r0 = new int[r0]
            r0 = {x001e: FILL_ARRAY_DATA , data: [52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 148, 168, 162, 138, 42} // fill-array
            com.google.zxing.oned.Code39Reader.CHARACTER_ENCODINGS = r0
            r1 = 39
            r0 = r0[r1]
            com.google.zxing.oned.Code39Reader.ASTERISK_ENCODING = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Code39Reader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Code39Reader(boolean r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.<init>(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Code39Reader(boolean r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.usingCheckDigit = r2
            r1.extendedMode = r3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 20
            r2.<init>(r3)
            r1.decodeRowResult = r2
            r2 = 9
            int[] r2 = new int[r2]
            r1.counters = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.<init>(boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDReader
    public com.google.zxing.Result decodeRow(int r12, com.google.zxing.common.BitArray r13, java.util.Map<com.google.zxing.DecodeHintType, ?> r14) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] findAsteriskPattern(com.google.zxing.common.BitArray r12, int[] r13) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.getSize()
            r1 = 0
            int r2 = r12.getNextSet(r1)
            int r3 = r13.length
            r5 = r1
            r6 = r5
            r4 = r2
        L12:
            if (r2 >= r0) goto L5e
            boolean r7 = r12.get(r2)
            r7 = r7 ^ r5
            r8 = 1
            if (r7 == 0) goto L22
            r7 = r13[r6]
            int r7 = r7 + r8
            r13[r6] = r7
            goto L5b
        L22:
            int r7 = r3 + (-1)
            if (r6 != r7) goto L55
            int r9 = toNarrowWidePattern(r13)
            int r10 = com.google.zxing.oned.Code39Reader.ASTERISK_ENCODING
            r11 = 2
            if (r9 != r10) goto L43
            int r9 = r2 - r4
            int r9 = r9 / r11
            int r9 = r4 - r9
            int r9 = java.lang.Math.max(r1, r9)
            boolean r9 = r12.isRange(r9, r4, r1)
            if (r9 == 0) goto L43
            int[] r12 = new int[]{r4, r2}
            return r12
        L43:
            r9 = r13[r1]
            r10 = r13[r8]
            int r9 = r9 + r10
            int r4 = r4 + r9
            int r9 = r3 + (-2)
            java.lang.System.arraycopy(r13, r11, r13, r1, r9)
            r13[r9] = r1
            r13[r7] = r1
            int r6 = r6 + (-1)
            goto L57
        L55:
            int r6 = r6 + 1
        L57:
            r13[r6] = r8
            r5 = r5 ^ 1
        L5b:
            int r2 = r2 + 1
            goto L12
        L5e:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.findAsteriskPattern(com.google.zxing.common.BitArray, int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int toNarrowWidePattern(int[] r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.length
            r1 = 0
            r2 = r1
        L8:
            int r3 = r10.length
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = r1
        Ld:
            if (r5 >= r3) goto L19
            r6 = r10[r5]
            if (r6 >= r4) goto L16
            if (r6 <= r2) goto L16
            r4 = r6
        L16:
            int r5 = r5 + 1
            goto Ld
        L19:
            r2 = r1
            r3 = r2
            r5 = r3
            r6 = r5
        L1d:
            if (r2 >= r0) goto L30
            r7 = r10[r2]
            if (r7 <= r4) goto L2d
            int r8 = r0 + (-1)
            int r8 = r8 - r2
            r9 = 1
            int r8 = r9 << r8
            r5 = r5 | r8
            int r3 = r3 + 1
            int r6 = r6 + r7
        L2d:
            int r2 = r2 + 1
            goto L1d
        L30:
            r2 = 3
            r7 = -1
            if (r3 != r2) goto L47
        L34:
            if (r1 >= r0) goto L46
            if (r3 <= 0) goto L46
            r2 = r10[r1]
            if (r2 <= r4) goto L43
            int r3 = r3 + (-1)
            int r2 = r2 * 2
            if (r2 < r6) goto L43
            return r7
        L43:
            int r1 = r1 + 1
            goto L34
        L46:
            return r5
        L47:
            if (r3 > r2) goto L4a
            return r7
        L4a:
            r2 = r4
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.toNarrowWidePattern(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static char patternToChar(int r3) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int[] r1 = com.google.zxing.oned.Code39Reader.CHARACTER_ENCODINGS
            int r2 = r1.length
            if (r0 >= r2) goto L17
            r1 = r1[r0]
            if (r1 != r3) goto L14
            char[] r3 = com.google.zxing.oned.Code39Reader.ALPHABET
            char r3 = r3[r0]
            return r3
        L14:
            int r0 = r0 + 1
            goto L6
        L17:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.patternToChar(int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String decodeExtended(java.lang.CharSequence r12) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r0) goto L89
            char r4 = r12.charAt(r3)
            r5 = 47
            r6 = 37
            r7 = 36
            r8 = 43
            if (r4 == r8) goto L2b
            if (r4 == r7) goto L2b
            if (r4 == r6) goto L2b
            if (r4 != r5) goto L27
            goto L2b
        L27:
            r1.append(r4)
            goto L81
        L2b:
            int r3 = r3 + 1
            char r9 = r12.charAt(r3)
            r10 = 90
            r11 = 65
            if (r4 == r7) goto L77
            if (r4 == r6) goto L5e
            if (r4 == r8) goto L52
            if (r4 == r5) goto L3f
            r4 = r2
            goto L7e
        L3f:
            if (r9 < r11) goto L48
            r4 = 79
            if (r9 > r4) goto L48
            int r9 = r9 + (-32)
            goto L7d
        L48:
            if (r9 != r10) goto L4d
            r4 = 58
            goto L7e
        L4d:
            com.google.zxing.FormatException r12 = com.google.zxing.FormatException.getFormatInstance()
            throw r12
        L52:
            if (r9 < r11) goto L59
            if (r9 > r10) goto L59
            int r9 = r9 + 32
            goto L7d
        L59:
            com.google.zxing.FormatException r12 = com.google.zxing.FormatException.getFormatInstance()
            throw r12
        L5e:
            if (r9 < r11) goto L67
            r4 = 69
            if (r9 > r4) goto L67
            int r9 = r9 + (-38)
            goto L7d
        L67:
            r4 = 70
            if (r9 < r4) goto L72
            r4 = 87
            if (r9 > r4) goto L72
            int r9 = r9 + (-11)
            goto L7d
        L72:
            com.google.zxing.FormatException r12 = com.google.zxing.FormatException.getFormatInstance()
            throw r12
        L77:
            if (r9 < r11) goto L84
            if (r9 > r10) goto L84
            int r9 = r9 + (-64)
        L7d:
            char r4 = (char) r9
        L7e:
            r1.append(r4)
        L81:
            int r3 = r3 + 1
            goto L10
        L84:
            com.google.zxing.FormatException r12 = com.google.zxing.FormatException.getFormatInstance()
            throw r12
        L89:
            java.lang.String r12 = r1.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Reader.decodeExtended(java.lang.CharSequence):java.lang.String");
    }
}
