package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class Code93Reader extends OneDReader {
    private static final char[] ALPHABET;
    private static final String ALPHABET_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";
    private static final int ASTERISK_ENCODING;
    private static final int[] CHARACTER_ENCODINGS;
    private final int[] counters;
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
            java.lang.String r0 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*"
            char[] r0 = r0.toCharArray()
            com.google.zxing.oned.Code93Reader.ALPHABET = r0
            r0 = 48
            int[] r0 = new int[r0]
            r0 = {x001e: FILL_ARRAY_DATA , data: [276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350} // fill-array
            com.google.zxing.oned.Code93Reader.CHARACTER_ENCODINGS = r0
            r1 = 47
            r0 = r0[r1]
            com.google.zxing.oned.Code93Reader.ASTERISK_ENCODING = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Code93Reader() {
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
            r0 = 6
            int[] r0 = new int[r0]
            r2.counters = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.<init>():void");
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
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r14 = r11.findAsteriskPattern(r13)
            r0 = 1
            r1 = r14[r0]
            int r1 = r13.getNextSet(r1)
            int r2 = r13.getSize()
            int[] r3 = r11.counters
            r4 = 0
            java.util.Arrays.fill(r3, r4)
            java.lang.StringBuilder r5 = r11.decodeRowResult
            r5.setLength(r4)
        L1f:
            recordPattern(r13, r1, r3)
            int r6 = toPattern(r3)
            if (r6 < 0) goto La7
            char r6 = patternToChar(r6)
            r5.append(r6)
            int r7 = r3.length
            r9 = r1
            r8 = r4
        L32:
            if (r8 >= r7) goto L3a
            r10 = r3[r8]
            int r9 = r9 + r10
            int r8 = r8 + 1
            goto L32
        L3a:
            int r7 = r13.getNextSet(r9)
            r8 = 42
            if (r6 != r8) goto La4
            int r6 = r5.length()
            int r6 = r6 - r0
            r5.deleteCharAt(r6)
            int r6 = r3.length
            r8 = r4
            r9 = r8
        L4d:
            if (r8 >= r6) goto L55
            r10 = r3[r8]
            int r9 = r9 + r10
            int r8 = r8 + 1
            goto L4d
        L55:
            if (r7 == r2) goto L9f
            boolean r13 = r13.get(r7)
            if (r13 == 0) goto L9f
            int r13 = r5.length()
            r2 = 2
            if (r13 < r2) goto L9a
            checkChecksums(r5)
            int r13 = r5.length()
            int r13 = r13 - r2
            r5.setLength(r13)
            java.lang.String r13 = decodeExtended(r5)
            r3 = r14[r0]
            r14 = r14[r4]
            int r3 = r3 + r14
            float r14 = (float) r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r14 = r14 / r3
            float r1 = (float) r1
            float r5 = (float) r9
            float r5 = r5 / r3
            float r1 = r1 + r5
            com.google.zxing.Result r3 = new com.google.zxing.Result
            com.google.zxing.ResultPoint[] r2 = new com.google.zxing.ResultPoint[r2]
            com.google.zxing.ResultPoint r5 = new com.google.zxing.ResultPoint
            float r12 = (float) r12
            r5.<init>(r14, r12)
            r2[r4] = r5
            com.google.zxing.ResultPoint r14 = new com.google.zxing.ResultPoint
            r14.<init>(r1, r12)
            r2[r0] = r14
            com.google.zxing.BarcodeFormat r12 = com.google.zxing.BarcodeFormat.CODE_93
            r14 = 0
            r3.<init>(r13, r14, r2, r12)
            return r3
        L9a:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        L9f:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        La4:
            r1 = r7
            goto L1f
        La7:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findAsteriskPattern(com.google.zxing.common.BitArray r13) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r13.getSize()
            r1 = 0
            int r2 = r13.getNextSet(r1)
            int[] r3 = r12.counters
            java.util.Arrays.fill(r3, r1)
            int[] r3 = r12.counters
            int r4 = r3.length
            r6 = r1
            r7 = r6
            r5 = r2
        L19:
            if (r2 >= r0) goto L56
            boolean r8 = r13.get(r2)
            r8 = r8 ^ r6
            r9 = 1
            if (r8 == 0) goto L29
            r8 = r3[r7]
            int r8 = r8 + r9
            r3[r7] = r8
            goto L53
        L29:
            int r8 = r4 + (-1)
            if (r7 != r8) goto L4d
            int r10 = toPattern(r3)
            int r11 = com.google.zxing.oned.Code93Reader.ASTERISK_ENCODING
            if (r10 != r11) goto L3a
            int[] r13 = new int[]{r5, r2}
            return r13
        L3a:
            r10 = r3[r1]
            r11 = r3[r9]
            int r10 = r10 + r11
            int r5 = r5 + r10
            int r10 = r4 + (-2)
            r11 = 2
            java.lang.System.arraycopy(r3, r11, r3, r1, r10)
            r3[r10] = r1
            r3[r8] = r1
            int r7 = r7 + (-1)
            goto L4f
        L4d:
            int r7 = r7 + 1
        L4f:
            r3[r7] = r9
            r6 = r6 ^ 1
        L53:
            int r2 = r2 + 1
            goto L19
        L56:
            com.google.zxing.NotFoundException r13 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.findAsteriskPattern(com.google.zxing.common.BitArray):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int toPattern(int[] r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length
            int r1 = r8.length
            r2 = 0
            r3 = r2
            r4 = r3
        La:
            if (r3 >= r1) goto L12
            r5 = r8[r3]
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto La
        L12:
            r1 = r2
            r3 = r1
        L14:
            if (r1 >= r0) goto L3c
            r5 = r8[r1]
            float r5 = (float) r5
            r6 = 1091567616(0x41100000, float:9.0)
            float r5 = r5 * r6
            float r6 = (float) r4
            float r5 = r5 / r6
            int r5 = java.lang.Math.round(r5)
            r6 = 1
            if (r5 < r6) goto L3a
            r7 = 4
            if (r5 <= r7) goto L29
            goto L3a
        L29:
            r7 = r1 & 1
            if (r7 != 0) goto L36
            r7 = r2
        L2e:
            if (r7 >= r5) goto L37
            int r3 = r3 << 1
            r3 = r3 | r6
            int r7 = r7 + 1
            goto L2e
        L36:
            int r3 = r3 << r5
        L37:
            int r1 = r1 + 1
            goto L14
        L3a:
            r8 = -1
            return r8
        L3c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.toPattern(int[]):int");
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
            int[] r1 = com.google.zxing.oned.Code93Reader.CHARACTER_ENCODINGS
            int r2 = r1.length
            if (r0 >= r2) goto L17
            r1 = r1[r0]
            if (r1 != r3) goto L14
            char[] r3 = com.google.zxing.oned.Code93Reader.ALPHABET
            char r3 = r3[r0]
            return r3
        L14:
            int r0 = r0 + 1
            goto L6
        L17:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.patternToChar(int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String decodeExtended(java.lang.CharSequence r9) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r0) goto La4
            char r4 = r9.charAt(r3)
            r5 = 97
            if (r4 < r5) goto L9d
            r5 = 100
            if (r4 > r5) goto L9d
            int r5 = r0 + (-1)
            if (r3 >= r5) goto L98
            int r3 = r3 + 1
            char r5 = r9.charAt(r3)
            r6 = 79
            r7 = 90
            r8 = 65
            switch(r4) {
                case 97: goto L87;
                case 98: goto L51;
                case 99: goto L40;
                case 100: goto L34;
                default: goto L31;
            }
        L31:
            r4 = r2
            goto L94
        L34:
            if (r5 < r8) goto L3b
            if (r5 > r7) goto L3b
            int r5 = r5 + 32
            goto L8d
        L3b:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L40:
            if (r5 < r8) goto L47
            if (r5 > r6) goto L47
            int r5 = r5 + (-32)
            goto L8d
        L47:
            if (r5 != r7) goto L4c
            r4 = 58
            goto L94
        L4c:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L51:
            if (r5 < r8) goto L5a
            r4 = 69
            if (r5 > r4) goto L5a
            int r5 = r5 + (-38)
            goto L8d
        L5a:
            r4 = 70
            if (r5 < r4) goto L65
            r4 = 74
            if (r5 > r4) goto L65
            int r5 = r5 + (-11)
            goto L8d
        L65:
            r4 = 75
            if (r5 < r4) goto L6e
            if (r5 > r6) goto L6e
            int r5 = r5 + 16
            goto L8d
        L6e:
            r4 = 80
            if (r5 < r4) goto L79
            r4 = 83
            if (r5 > r4) goto L79
            int r5 = r5 + 43
            goto L8d
        L79:
            r4 = 84
            if (r5 < r4) goto L82
            if (r5 > r7) goto L82
            r4 = 127(0x7f, float:1.78E-43)
            goto L94
        L82:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L87:
            if (r5 < r8) goto L8f
            if (r5 > r7) goto L8f
            int r5 = r5 + (-64)
        L8d:
            char r4 = (char) r5
            goto L94
        L8f:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L94:
            r1.append(r4)
            goto La0
        L98:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L9d:
            r1.append(r4)
        La0:
            int r3 = r3 + 1
            goto L10
        La4:
            java.lang.String r9 = r1.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.decodeExtended(java.lang.CharSequence):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void checkChecksums(java.lang.CharSequence r3) throws com.google.zxing.ChecksumException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length()
            int r1 = r0 + (-2)
            r2 = 20
            checkOneChecksum(r3, r1, r2)
            int r0 = r0 + (-1)
            r1 = 15
            checkOneChecksum(r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.checkChecksums(java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void checkOneChecksum(java.lang.CharSequence r6, int r7, int r8) throws com.google.zxing.ChecksumException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7 + (-1)
            r1 = 1
            r2 = 0
            r3 = r1
        La:
            if (r0 < 0) goto L1f
            java.lang.String r4 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*"
            char r5 = r6.charAt(r0)
            int r4 = r4.indexOf(r5)
            int r4 = r4 * r3
            int r2 = r2 + r4
            int r3 = r3 + r1
            if (r3 <= r8) goto L1c
            r3 = r1
        L1c:
            int r0 = r0 + (-1)
            goto La
        L1f:
            char r6 = r6.charAt(r7)
            char[] r7 = com.google.zxing.oned.Code93Reader.ALPHABET
            int r2 = r2 % 47
            char r7 = r7[r2]
            if (r6 != r7) goto L2c
            return
        L2c:
            com.google.zxing.ChecksumException r6 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.checkOneChecksum(java.lang.CharSequence, int, int):void");
    }
}
