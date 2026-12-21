package com.google.zxing.pdf417.encoder;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
final class PDF417HighLevelEncoder {
    private static final int BYTE_COMPACTION = 1;
    private static final Charset DEFAULT_ENCODING;
    private static final int ECI_CHARSET = 927;
    private static final int ECI_GENERAL_PURPOSE = 926;
    private static final int ECI_USER_DEFINED = 925;
    private static final int LATCH_TO_BYTE = 924;
    private static final int LATCH_TO_BYTE_PADDED = 901;
    private static final int LATCH_TO_NUMERIC = 902;
    private static final int LATCH_TO_TEXT = 900;
    private static final byte[] MIXED;
    private static final int NUMERIC_COMPACTION = 2;
    private static final byte[] PUNCTUATION;
    private static final int SHIFT_TO_BYTE = 913;
    private static final int SUBMODE_ALPHA = 0;
    private static final int SUBMODE_LOWER = 1;
    private static final int SUBMODE_MIXED = 2;
    private static final int SUBMODE_PUNCTUATION = 3;
    private static final int TEXT_COMPACTION = 0;
    private static final byte[] TEXT_MIXED_RAW;
    private static final byte[] TEXT_PUNCTUATION_RAW;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isAlphaLower(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            if (r1 == r0) goto L14
            r0 = 97
            if (r1 < r0) goto L12
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 > r0) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.isAlphaLower(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isAlphaUpper(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            if (r1 == r0) goto L14
            r0 = 65
            if (r1 < r0) goto L12
            r0 = 90
            if (r1 > r0) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.isAlphaUpper(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isDigit(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 48
            if (r1 < r0) goto Lf
            r0 = 57
            if (r1 > r0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.isDigit(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isText(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 9
            if (r1 == r0) goto L1c
            r0 = 10
            if (r1 == r0) goto L1c
            r0 = 13
            if (r1 == r0) goto L1c
            r0 = 32
            if (r1 < r0) goto L1a
            r0 = 126(0x7e, float:1.77E-43)
            if (r1 > r0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            goto L1d
        L1c:
            r1 = 1
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.isText(char):boolean");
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
            r0 = 30
            byte[] r1 = new byte[r0]
            r1 = {x0056: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0} // fill-array
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_MIXED_RAW = r1
            byte[] r0 = new byte[r0]
            r0 = {x006a: FILL_ARRAY_DATA , data: [59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0} // fill-array
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_PUNCTUATION_RAW = r0
            r0 = 128(0x80, float:1.8E-43)
            byte[] r1 = new byte[r0]
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.MIXED = r1
            byte[] r0 = new byte[r0]
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.DEFAULT_ENCODING = r0
            r0 = -1
            java.util.Arrays.fill(r1, r0)
            r1 = 0
            r2 = r1
        L2d:
            byte[] r3 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_MIXED_RAW
            int r4 = r3.length
            if (r2 >= r4) goto L3e
            r3 = r3[r2]
            if (r3 <= 0) goto L3a
            byte[] r4 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.MIXED
            r4[r3] = r2
        L3a:
            int r2 = r2 + 1
            byte r2 = (byte) r2
            goto L2d
        L3e:
            byte[] r2 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION
            java.util.Arrays.fill(r2, r0)
        L43:
            byte[] r0 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_PUNCTUATION_RAW
            int r2 = r0.length
            if (r1 >= r2) goto L54
            r0 = r0[r1]
            if (r0 <= 0) goto L50
            byte[] r2 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION
            r2[r0] = r1
        L50:
            int r1 = r1 + 1
            byte r1 = (byte) r1
            goto L43
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PDF417HighLevelEncoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String encodeHighLevel(java.lang.String r10, com.google.zxing.pdf417.encoder.Compaction r11, java.nio.charset.Charset r12) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r10.length()
            r0.<init>(r1)
            if (r12 != 0) goto L13
            java.nio.charset.Charset r12 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.DEFAULT_ENCODING
            goto L2c
        L13:
            java.nio.charset.Charset r1 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.DEFAULT_ENCODING
            boolean r1 = r1.equals(r12)
            if (r1 != 0) goto L2c
            java.lang.String r1 = r12.name()
            com.google.zxing.common.CharacterSetECI r1 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByName(r1)
            if (r1 == 0) goto L2c
            int r1 = r1.getValue()
            encodingECI(r1, r0)
        L2c:
            int r1 = r10.length()
            com.google.zxing.pdf417.encoder.Compaction r2 = com.google.zxing.pdf417.encoder.Compaction.TEXT
            r3 = 0
            if (r11 != r2) goto L3a
            encodeText(r10, r3, r1, r0, r3)
            goto La8
        L3a:
            com.google.zxing.pdf417.encoder.Compaction r2 = com.google.zxing.pdf417.encoder.Compaction.BYTE
            r4 = 1
            if (r11 != r2) goto L49
            byte[] r10 = r10.getBytes(r12)
            int r11 = r10.length
            encodeBinary(r10, r3, r11, r4, r0)
            goto La8
        L49:
            com.google.zxing.pdf417.encoder.Compaction r2 = com.google.zxing.pdf417.encoder.Compaction.NUMERIC
            r5 = 902(0x386, float:1.264E-42)
            if (r11 != r2) goto L56
            r0.append(r5)
            encodeNumeric(r10, r3, r1, r0)
            goto La8
        L56:
            r11 = r3
            r2 = r11
            r6 = r2
        L59:
            if (r11 >= r1) goto La8
            int r7 = determineConsecutiveDigitCount(r10, r11)
            r8 = 13
            if (r7 < r8) goto L6e
            r0.append(r5)
            encodeNumeric(r10, r11, r7, r0)
            int r11 = r11 + r7
            r2 = 2
            r6 = r2
            r2 = r3
            goto L59
        L6e:
            int r8 = determineConsecutiveTextCount(r10, r11)
            r9 = 5
            if (r8 >= r9) goto L99
            if (r7 != r1) goto L78
            goto L99
        L78:
            int r7 = determineConsecutiveBinaryCount(r10, r11, r12)
            if (r7 != 0) goto L7f
            r7 = r4
        L7f:
            int r7 = r7 + r11
            java.lang.String r11 = r10.substring(r11, r7)
            byte[] r11 = r11.getBytes(r12)
            int r8 = r11.length
            if (r8 != r4) goto L91
            if (r6 != 0) goto L91
            encodeBinary(r11, r3, r4, r3, r0)
            goto L97
        L91:
            int r2 = r11.length
            encodeBinary(r11, r3, r2, r6, r0)
            r2 = r3
            r6 = r4
        L97:
            r11 = r7
            goto L59
        L99:
            if (r6 == 0) goto La2
            r2 = 900(0x384, float:1.261E-42)
            r0.append(r2)
            r2 = r3
            r6 = r2
        La2:
            int r2 = encodeText(r10, r11, r8, r0, r2)
            int r11 = r11 + r8
            goto L59
        La8:
            java.lang.String r10 = r0.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeHighLevel(java.lang.String, com.google.zxing.pdf417.encoder.Compaction, java.nio.charset.Charset):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int encodeText(java.lang.CharSequence r16, int r17, int r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeText(java.lang.CharSequence, int, int, java.lang.StringBuilder, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void encodeBinary(byte[] r10, int r11, int r12, int r13, java.lang.StringBuilder r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r12 != r0) goto L10
            if (r13 != 0) goto L10
            r13 = 913(0x391, float:1.28E-42)
            r14.append(r13)
            goto L1f
        L10:
            int r13 = r12 % 6
            if (r13 != 0) goto L1a
            r13 = 924(0x39c, float:1.295E-42)
            r14.append(r13)
            goto L1f
        L1a:
            r13 = 901(0x385, float:1.263E-42)
            r14.append(r13)
        L1f:
            r13 = 6
            if (r12 < r13) goto L5b
            r0 = 5
            char[] r1 = new char[r0]
            r2 = r11
        L26:
            int r3 = r11 + r12
            int r3 = r3 - r2
            if (r3 < r13) goto L5c
            r3 = 0
            r4 = 0
            r6 = r3
        L2f:
            if (r6 >= r13) goto L3f
            r7 = 8
            long r4 = r4 << r7
            int r7 = r2 + r6
            r7 = r10[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            long r7 = (long) r7
            long r4 = r4 + r7
            int r6 = r6 + 1
            goto L2f
        L3f:
            if (r3 >= r0) goto L4d
            r6 = 900(0x384, double:4.447E-321)
            long r8 = r4 % r6
            int r8 = (int) r8
            char r8 = (char) r8
            r1[r3] = r8
            long r4 = r4 / r6
            int r3 = r3 + 1
            goto L3f
        L4d:
            r3 = 4
        L4e:
            if (r3 < 0) goto L58
            char r4 = r1[r3]
            r14.append(r4)
            int r3 = r3 + (-1)
            goto L4e
        L58:
            int r2 = r2 + 6
            goto L26
        L5b:
            r2 = r11
        L5c:
            int r13 = r11 + r12
            if (r2 >= r13) goto L6b
            r13 = r10[r2]
            r13 = r13 & 255(0xff, float:3.57E-43)
            char r13 = (char) r13
            r14.append(r13)
            int r2 = r2 + 1
            goto L5c
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void encodeNumeric(java.lang.String r9, int r10, int r11, java.lang.StringBuilder r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r11 / 3
            int r1 = r1 + 1
            r0.<init>(r1)
            r1 = 900(0x384, double:4.447E-321)
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            r2 = 0
            java.math.BigInteger r2 = java.math.BigInteger.valueOf(r2)
            r3 = 0
            r4 = r3
        L1c:
            if (r4 >= r11) goto L6f
            r0.setLength(r3)
            r5 = 44
            int r6 = r11 - r4
            int r5 = java.lang.Math.min(r5, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "1"
            r6.<init>(r7)
            int r7 = r10 + r4
            int r8 = r7 + r5
            java.lang.String r7 = r9.substring(r7, r8)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.math.BigInteger r7 = new java.math.BigInteger
            r7.<init>(r6)
        L45:
            java.math.BigInteger r6 = r7.mod(r1)
            int r6 = r6.intValue()
            char r6 = (char) r6
            r0.append(r6)
            java.math.BigInteger r7 = r7.divide(r1)
            boolean r6 = r7.equals(r2)
            if (r6 == 0) goto L45
            int r6 = r0.length()
            int r6 = r6 + (-1)
        L61:
            if (r6 < 0) goto L6d
            char r7 = r0.charAt(r6)
            r12.append(r7)
            int r6 = r6 + (-1)
            goto L61
        L6d:
            int r4 = r4 + r5
            goto L1c
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeNumeric(java.lang.String, int, int, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isMixed(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.MIXED
            r1 = r0[r1]
            r0 = -1
            if (r1 == r0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.isMixed(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isPunctuation(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION
            r1 = r0[r1]
            r0 = -1
            if (r1 == r0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.isPunctuation(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int determineConsecutiveDigitCount(java.lang.CharSequence r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length()
            r1 = 0
            if (r5 >= r0) goto L23
            char r2 = r4.charAt(r5)
        L10:
            boolean r3 = isDigit(r2)
            if (r3 == 0) goto L23
            if (r5 >= r0) goto L23
            int r1 = r1 + 1
            int r5 = r5 + 1
            if (r5 >= r0) goto L10
            char r2 = r4.charAt(r5)
            goto L10
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.determineConsecutiveDigitCount(java.lang.CharSequence, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int determineConsecutiveTextCount(java.lang.CharSequence r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length()
            r1 = r7
        La:
            if (r1 >= r0) goto L3e
            char r2 = r6.charAt(r1)
            r3 = 0
        L11:
            r4 = 13
            if (r3 >= r4) goto L28
            boolean r5 = isDigit(r2)
            if (r5 == 0) goto L28
            if (r1 >= r0) goto L28
            int r3 = r3 + 1
            int r1 = r1 + 1
            if (r1 >= r0) goto L11
            char r2 = r6.charAt(r1)
            goto L11
        L28:
            if (r3 < r4) goto L2d
            int r1 = r1 - r7
            int r1 = r1 - r3
            return r1
        L2d:
            if (r3 <= 0) goto L30
            goto La
        L30:
            char r2 = r6.charAt(r1)
            boolean r2 = isText(r2)
            if (r2 != 0) goto L3b
            goto L3e
        L3b:
            int r1 = r1 + 1
            goto La
        L3e:
            int r1 = r1 - r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.determineConsecutiveTextCount(java.lang.CharSequence, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int determineConsecutiveBinaryCount(java.lang.String r5, int r6, java.nio.charset.Charset r7) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.charset.CharsetEncoder r7 = r7.newEncoder()
            int r0 = r5.length()
            r1 = r6
        Le:
            if (r1 >= r0) goto L61
            char r2 = r5.charAt(r1)
            r3 = 0
        L15:
            r4 = 13
            if (r3 >= r4) goto L2b
            boolean r2 = isDigit(r2)
            if (r2 == 0) goto L2b
            int r3 = r3 + 1
            int r2 = r1 + r3
            if (r2 < r0) goto L26
            goto L2b
        L26:
            char r2 = r5.charAt(r2)
            goto L15
        L2b:
            if (r3 < r4) goto L2f
            int r1 = r1 - r6
            return r1
        L2f:
            char r2 = r5.charAt(r1)
            boolean r3 = r7.canEncode(r2)
            if (r3 == 0) goto L3c
            int r1 = r1 + 1
            goto Le
        L3c:
            com.google.zxing.WriterException r5 = new com.google.zxing.WriterException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Non-encodable character detected: "
            r6.<init>(r7)
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.String r7 = " (Unicode: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r2)
            r7 = 41
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L61:
            int r1 = r1 - r6
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.determineConsecutiveBinaryCount(java.lang.String, int, java.nio.charset.Charset):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void encodingECI(int r2, java.lang.StringBuilder r3) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 900(0x384, float:1.261E-42)
            if (r2 < 0) goto L15
            if (r2 >= r0) goto L15
            r0 = 927(0x39f, float:1.299E-42)
            r3.append(r0)
            char r2 = (char) r2
            r3.append(r2)
            goto L3c
        L15:
            r1 = 810900(0xc5f94, float:1.136313E-39)
            if (r2 >= r1) goto L2d
            r1 = 926(0x39e, float:1.298E-42)
            r3.append(r1)
            int r1 = r2 / 900
            int r1 = r1 + (-1)
            char r1 = (char) r1
            r3.append(r1)
            int r2 = r2 % r0
            char r2 = (char) r2
            r3.append(r2)
            goto L3c
        L2d:
            r0 = 811800(0xc6318, float:1.137574E-39)
            if (r2 >= r0) goto L3d
            r0 = 925(0x39d, float:1.296E-42)
            r3.append(r0)
            int r1 = r1 - r2
            char r2 = (char) r1
            r3.append(r2)
        L3c:
            return
        L3d:
            com.google.zxing.WriterException r3 = new com.google.zxing.WriterException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ECI number not in valid range from 0..811799, but was "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void");
    }
}
