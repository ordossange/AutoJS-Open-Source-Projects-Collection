package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class CodaBarReader extends OneDReader {
    static final char[] ALPHABET;
    private static final String ALPHABET_STRING = "0123456789-$:/.+ABCD";
    static final int[] CHARACTER_ENCODINGS;
    private static final float MAX_ACCEPTABLE = 2.0f;
    private static final int MIN_CHARACTER_LENGTH = 3;
    private static final float PADDING = 1.5f;
    private static final char[] STARTEND_ENCODING;
    private int counterLength;
    private int[] counters;
    private final StringBuilder decodeRowResult;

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
            java.lang.String r0 = "0123456789-$:/.+ABCD"
            char[] r0 = r0.toCharArray()
            com.google.zxing.oned.CodaBarReader.ALPHABET = r0
            r0 = 20
            int[] r0 = new int[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14} // fill-array
            com.google.zxing.oned.CodaBarReader.CHARACTER_ENCODINGS = r0
            r0 = 4
            char[] r0 = new char[r0]
            r0 = {x004c: FILL_ARRAY_DATA , data: [65, 66, 67, 68} // fill-array
            com.google.zxing.oned.CodaBarReader.STARTEND_ENCODING = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CodaBarReader() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 20
            r0.<init>(r1)
            r2.decodeRowResult = r0
            r0 = 80
            int[] r0 = new int[r0]
            r2.counters = r0
            r0 = 0
            r2.counterLength = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.<init>():void");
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
    public com.google.zxing.Result decodeRow(int r11, com.google.zxing.common.BitArray r12, java.util.Map<com.google.zxing.DecodeHintType, ?> r13) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void validatePattern(int r18) throws com.google.zxing.NotFoundException {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            r1 = 4
            int[] r2 = new int[r1]
            r3 = 0
            r2[r3] = r3
            r4 = 1
            r2[r4] = r3
            r5 = 2
            r2[r5] = r3
            r6 = 3
            r2[r6] = r3
            int[] r7 = new int[r1]
            r7[r3] = r3
            r7[r4] = r3
            r7[r5] = r3
            r7[r6] = r3
            java.lang.StringBuilder r6 = r0.decodeRowResult
            int r6 = r6.length()
            int r6 = r6 - r4
            r9 = r18
            r8 = r3
        L2a:
            int[] r10 = com.google.zxing.oned.CodaBarReader.CHARACTER_ENCODINGS
            java.lang.StringBuilder r11 = r0.decodeRowResult
            char r11 = r11.charAt(r8)
            r10 = r10[r11]
            r11 = 6
            r12 = r11
        L36:
            if (r12 < 0) goto L52
            r13 = r12 & 1
            r14 = r10 & 1
            int r14 = r14 * r5
            int r13 = r13 + r14
            r14 = r2[r13]
            int[] r15 = r0.counters
            int r16 = r9 + r12
            r15 = r15[r16]
            int r14 = r14 + r15
            r2[r13] = r14
            r14 = r7[r13]
            int r14 = r14 + r4
            r7[r13] = r14
            int r10 = r10 >> r4
            int r12 = r12 + (-1)
            goto L36
        L52:
            if (r8 < r6) goto Lbc
            float[] r10 = new float[r1]
            float[] r12 = new float[r1]
            r1 = r3
        L59:
            if (r1 >= r5) goto L82
            r4 = 0
            r12[r1] = r4
            int r4 = r1 + 2
            r8 = r2[r1]
            float r8 = (float) r8
            r9 = r7[r1]
            float r9 = (float) r9
            float r8 = r8 / r9
            r9 = r2[r4]
            float r13 = (float) r9
            r14 = r7[r4]
            float r15 = (float) r14
            float r13 = r13 / r15
            float r8 = r8 + r13
            r13 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r13
            r12[r4] = r8
            r10[r1] = r8
            float r8 = (float) r9
            float r8 = r8 * r13
            r9 = 1069547520(0x3fc00000, float:1.5)
            float r8 = r8 + r9
            float r9 = (float) r14
            float r8 = r8 / r9
            r10[r4] = r8
            int r1 = r1 + 1
            goto L59
        L82:
            r1 = r18
        L84:
            int[] r2 = com.google.zxing.oned.CodaBarReader.CHARACTER_ENCODINGS
            java.lang.StringBuilder r4 = r0.decodeRowResult
            char r4 = r4.charAt(r3)
            r2 = r2[r4]
            r4 = r11
        L8f:
            if (r4 < 0) goto Lb4
            r7 = r4 & 1
            r8 = r2 & 1
            int r8 = r8 * r5
            int r7 = r7 + r8
            int[] r8 = r0.counters
            int r9 = r1 + r4
            r8 = r8[r9]
            float r8 = (float) r8
            r9 = r12[r7]
            int r9 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r9 < 0) goto Laf
            r7 = r10[r7]
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 > 0) goto Laf
            int r2 = r2 >> 1
            int r4 = r4 + (-1)
            goto L8f
        Laf:
            com.google.zxing.NotFoundException r1 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r1
        Lb4:
            if (r3 < r6) goto Lb7
            return
        Lb7:
            int r1 = r1 + 8
            int r3 = r3 + 1
            goto L84
        Lbc:
            int r9 = r9 + 8
            int r8 = r8 + 1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.validatePattern(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setCounters(com.google.zxing.common.BitArray r7) throws com.google.zxing.NotFoundException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r6.counterLength = r0
            int r1 = r7.getNextUnset(r0)
            int r2 = r7.getSize()
            if (r1 >= r2) goto L2d
            r3 = 1
            r4 = r3
        L14:
            if (r1 >= r2) goto L29
            boolean r5 = r7.get(r1)
            r5 = r5 ^ r4
            if (r5 == 0) goto L20
            int r0 = r0 + 1
            goto L26
        L20:
            r6.counterAppend(r0)
            r4 = r4 ^ 1
            r0 = r3
        L26:
            int r1 = r1 + 1
            goto L14
        L29:
            r6.counterAppend(r0)
            return
        L2d:
            com.google.zxing.NotFoundException r7 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.setCounters(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void counterAppend(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r3.counters
            int r1 = r3.counterLength
            r0[r1] = r4
            int r1 = r1 + 1
            r3.counterLength = r1
            int r4 = r0.length
            if (r1 < r4) goto L1c
            int r4 = r1 * 2
            int[] r4 = new int[r4]
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            r3.counters = r4
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.counterAppend(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int findStartPattern() throws com.google.zxing.NotFoundException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = r0
        L7:
            int r2 = r5.counterLength
            if (r1 >= r2) goto L3c
            int r2 = r5.toNarrowWidePattern(r1)
            r3 = -1
            if (r2 == r3) goto L39
            char[] r3 = com.google.zxing.oned.CodaBarReader.STARTEND_ENCODING
            char[] r4 = com.google.zxing.oned.CodaBarReader.ALPHABET
            char r2 = r4[r2]
            boolean r2 = arrayContains(r3, r2)
            if (r2 == 0) goto L39
            r2 = 0
            r3 = r1
        L20:
            int r4 = r1 + 7
            if (r3 >= r4) goto L2c
            int[] r4 = r5.counters
            r4 = r4[r3]
            int r2 = r2 + r4
            int r3 = r3 + 1
            goto L20
        L2c:
            if (r1 == r0) goto L38
            int[] r3 = r5.counters
            int r4 = r1 + (-1)
            r3 = r3[r4]
            int r2 = r2 / 2
            if (r3 < r2) goto L39
        L38:
            return r1
        L39:
            int r1 = r1 + 2
            goto L7
        L3c:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.findStartPattern():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean arrayContains(char[] r4, char r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 == 0) goto L15
            int r1 = r4.length
            r2 = r0
        La:
            if (r2 >= r1) goto L15
            char r3 = r4[r2]
            if (r3 != r5) goto L12
            r4 = 1
            return r4
        L12:
            int r2 = r2 + 1
            goto La
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.arrayContains(char[], char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int toNarrowWidePattern(int r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11 + 7
            int r1 = r10.counterLength
            r2 = -1
            if (r0 < r1) goto Ld
            return r2
        Ld:
            int[] r1 = r10.counters
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            r5 = r11
            r6 = r3
            r7 = r4
        L16:
            if (r5 >= r0) goto L23
            r8 = r1[r5]
            if (r8 >= r6) goto L1d
            r6 = r8
        L1d:
            if (r8 <= r7) goto L20
            r7 = r8
        L20:
            int r5 = r5 + 2
            goto L16
        L23:
            int r6 = r6 + r7
            int r6 = r6 / 2
            int r5 = r11 + 1
            r7 = r4
        L29:
            if (r5 >= r0) goto L36
            r8 = r1[r5]
            if (r8 >= r3) goto L30
            r3 = r8
        L30:
            if (r8 <= r7) goto L33
            r7 = r8
        L33:
            int r5 = r5 + 2
            goto L29
        L36:
            int r3 = r3 + r7
            int r3 = r3 / 2
            r0 = 128(0x80, float:1.8E-43)
            r5 = r4
            r7 = r5
        L3d:
            r8 = 7
            if (r5 >= r8) goto L53
            r8 = r5 & 1
            if (r8 != 0) goto L46
            r8 = r6
            goto L47
        L46:
            r8 = r3
        L47:
            int r0 = r0 >> 1
            int r9 = r11 + r5
            r9 = r1[r9]
            if (r9 <= r8) goto L50
            r7 = r7 | r0
        L50:
            int r5 = r5 + 1
            goto L3d
        L53:
            int[] r11 = com.google.zxing.oned.CodaBarReader.CHARACTER_ENCODINGS
            int r0 = r11.length
            if (r4 >= r0) goto L60
            r11 = r11[r4]
            if (r11 != r7) goto L5d
            return r4
        L5d:
            int r4 = r4 + 1
            goto L53
        L60:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarReader.toNarrowWidePattern(int):int");
    }
}
