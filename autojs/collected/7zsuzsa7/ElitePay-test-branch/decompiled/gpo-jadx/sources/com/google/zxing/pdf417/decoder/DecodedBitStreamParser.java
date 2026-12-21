package com.google.zxing.pdf417.decoder;

import java.math.BigInteger;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
final class DecodedBitStreamParser {
    private static final int AL = 28;
    private static final int AS = 27;
    private static final int BEGIN_MACRO_PDF417_CONTROL_BLOCK = 928;
    private static final int BEGIN_MACRO_PDF417_OPTIONAL_FIELD = 923;
    private static final int BYTE_COMPACTION_MODE_LATCH = 901;
    private static final int BYTE_COMPACTION_MODE_LATCH_6 = 924;
    private static final Charset DEFAULT_ENCODING;
    private static final int ECI_CHARSET = 927;
    private static final int ECI_GENERAL_PURPOSE = 926;
    private static final int ECI_USER_DEFINED = 925;
    private static final BigInteger[] EXP900;
    private static final int LL = 27;
    private static final int MACRO_PDF417_TERMINATOR = 922;
    private static final int MAX_NUMERIC_CODEWORDS = 15;
    private static final char[] MIXED_CHARS;
    private static final int ML = 28;
    private static final int MODE_SHIFT_TO_BYTE_COMPACTION_MODE = 913;
    private static final int NUMBER_OF_SEQUENCE_CODEWORDS = 2;
    private static final int NUMERIC_COMPACTION_MODE_LATCH = 902;
    private static final int PAL = 29;
    private static final int PL = 25;
    private static final int PS = 29;
    private static final char[] PUNCT_CHARS;
    private static final int TEXT_COMPACTION_MODE_LATCH = 900;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class Mode {
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode ALPHA;
        public static final Mode ALPHA_SHIFT;
        public static final Mode LOWER;
        public static final Mode MIXED;
        public static final Mode PUNCT;
        public static final Mode PUNCT_SHIFT;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Mode(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode> r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = (com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.valueOf(java.lang.String):com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode[] r0 = (com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.values():com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode[]");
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
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r0 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode
                java.lang.String r1 = "ALPHA"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA = r0
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode
                java.lang.String r2 = "LOWER"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.LOWER = r1
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r2 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode
                java.lang.String r3 = "MIXED"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.MIXED = r2
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode
                java.lang.String r4 = "PUNCT"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT = r3
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r4 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode
                java.lang.String r5 = "ALPHA_SHIFT"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA_SHIFT = r4
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r5 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode
                java.lang.String r6 = "PUNCT_SHIFT"
                r7 = 5
                r5.<init>(r6, r7)
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT_SHIFT = r5
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode[] r0 = new com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode[]{r0, r1, r2, r3, r4, r5}
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.<clinit>():void");
        }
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
            r0 = 29
            char[] r0 = new char[r0]
            r0 = {x0048: FILL_ARRAY_DATA , data: [59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39} // fill-array
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser.PUNCT_CHARS = r0
            r0 = 25
            char[] r0 = new char[r0]
            r0 = {x006a: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94} // fill-array
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser.MIXED_CHARS = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser.DEFAULT_ENCODING = r0
            r0 = 16
            java.math.BigInteger[] r0 = new java.math.BigInteger[r0]
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser.EXP900 = r0
            r1 = 0
            java.math.BigInteger r2 = java.math.BigInteger.ONE
            r0[r1] = r2
            r1 = 900(0x384, double:4.447E-321)
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            r2 = 1
            r0[r2] = r1
            r0 = 2
        L34:
            java.math.BigInteger[] r2 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.EXP900
            int r3 = r2.length
            if (r0 >= r3) goto L46
            int r3 = r0 + (-1)
            r3 = r2[r3]
            java.math.BigInteger r3 = r3.multiply(r1)
            r2[r0] = r3
            int r0 = r0 + 1
            goto L34
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DecodedBitStreamParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.DecoderResult decode(int[] r7, java.lang.String r8) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r7.length
            r2 = 2
            int r1 = r1 * r2
            r0.<init>(r1)
            java.nio.charset.Charset r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.DEFAULT_ENCODING
            r3 = 1
            r3 = r7[r3]
            com.google.zxing.pdf417.PDF417ResultMetadata r4 = new com.google.zxing.pdf417.PDF417ResultMetadata
            r4.<init>()
        L17:
            r5 = 0
            r5 = r7[r5]
            if (r2 >= r5) goto L79
            r5 = 913(0x391, float:1.28E-42)
            if (r3 == r5) goto L60
            switch(r3) {
                case 900: goto L5b;
                case 901: goto L56;
                case 902: goto L51;
                default: goto L23;
            }
        L23:
            switch(r3) {
                case 922: goto L4c;
                case 923: goto L4c;
                case 924: goto L56;
                case 925: goto L49;
                case 926: goto L46;
                case 927: goto L32;
                case 928: goto L2d;
                default: goto L26;
            }
        L26:
            int r2 = r2 + (-1)
            int r2 = textCompaction(r7, r2, r0)
            goto L69
        L2d:
            int r2 = decodeMacroBlock(r7, r2, r4)
            goto L69
        L32:
            int r1 = r2 + 1
            r2 = r7[r2]
            com.google.zxing.common.CharacterSetECI r2 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByValue(r2)
            java.lang.String r2 = r2.name()
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            r6 = r2
            r2 = r1
            r1 = r6
            goto L69
        L46:
            int r2 = r2 + 2
            goto L69
        L49:
            int r2 = r2 + 1
            goto L69
        L4c:
            com.google.zxing.FormatException r7 = com.google.zxing.FormatException.getFormatInstance()
            throw r7
        L51:
            int r2 = numericCompaction(r7, r2, r0)
            goto L69
        L56:
            int r2 = byteCompaction(r3, r7, r1, r2, r0)
            goto L69
        L5b:
            int r2 = textCompaction(r7, r2, r0)
            goto L69
        L60:
            int r3 = r2 + 1
            r2 = r7[r2]
            char r2 = (char) r2
            r0.append(r2)
            r2 = r3
        L69:
            int r3 = r7.length
            if (r2 >= r3) goto L74
            int r3 = r2 + 1
            r2 = r7[r2]
            r6 = r3
            r3 = r2
            r2 = r6
            goto L17
        L74:
            com.google.zxing.FormatException r7 = com.google.zxing.FormatException.getFormatInstance()
            throw r7
        L79:
            int r7 = r0.length()
            if (r7 == 0) goto L8d
            com.google.zxing.common.DecoderResult r7 = new com.google.zxing.common.DecoderResult
            java.lang.String r0 = r0.toString()
            r1 = 0
            r7.<init>(r1, r0, r1, r8)
            r7.setOther(r4)
            return r7
        L8d:
            com.google.zxing.FormatException r7 = com.google.zxing.FormatException.getFormatInstance()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decode(int[], java.lang.String):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int decodeMacroBlock(int[] r9, int r10, com.google.zxing.pdf417.PDF417ResultMetadata r11) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10 + 2
            r1 = 0
            r2 = r9[r1]
            if (r0 > r2) goto L7b
            r0 = 2
            int[] r2 = new int[r0]
            r3 = r1
        L10:
            if (r3 >= r0) goto L1b
            r4 = r9[r10]
            r2[r3] = r4
            int r3 = r3 + 1
            int r10 = r10 + 1
            goto L10
        L1b:
            java.lang.String r0 = decodeBase900toBase10(r2, r0)
            int r0 = java.lang.Integer.parseInt(r0)
            r11.setSegmentIndex(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r10 = textCompaction(r9, r10, r0)
            java.lang.String r0 = r0.toString()
            r11.setFileId(r0)
            r0 = r9[r10]
            r2 = 923(0x39b, float:1.293E-42)
            r3 = 922(0x39a, float:1.292E-42)
            r4 = 1
            if (r0 != r2) goto L73
            int r10 = r10 + 1
            r0 = r9[r1]
            int r0 = r0 - r10
            int[] r0 = new int[r0]
            r2 = r1
            r5 = r2
        L48:
            r6 = r9[r1]
            if (r10 >= r6) goto L6b
            if (r2 != 0) goto L6b
            int r6 = r10 + 1
            r7 = r9[r10]
            r8 = 900(0x384, float:1.261E-42)
            if (r7 >= r8) goto L5d
            int r10 = r5 + 1
            r0[r5] = r7
            r5 = r10
            r10 = r6
            goto L48
        L5d:
            if (r7 != r3) goto L66
            r11.setLastSegment(r4)
            int r10 = r10 + 2
            r2 = r4
            goto L48
        L66:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L6b:
            int[] r9 = java.util.Arrays.copyOf(r0, r5)
            r11.setOptionalData(r9)
            goto L7a
        L73:
            if (r0 != r3) goto L7a
            r11.setLastSegment(r4)
            int r10 = r10 + 1
        L7a:
            return r10
        L7b:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decodeMacroBlock(int[], int, com.google.zxing.pdf417.PDF417ResultMetadata):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int textCompaction(int[] r9, int r10, java.lang.StringBuilder r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r9[r0]
            int r2 = r1 - r10
            int r2 = r2 * 2
            int[] r2 = new int[r2]
            int r1 = r1 - r10
            int r1 = r1 * 2
            int[] r1 = new int[r1]
            r3 = r0
            r4 = r3
        L15:
            r5 = r9[r0]
            if (r10 >= r5) goto L53
            if (r3 != 0) goto L53
            int r5 = r10 + 1
            r6 = r9[r10]
            r7 = 900(0x384, float:1.261E-42)
            if (r6 >= r7) goto L30
            int r10 = r6 / 30
            r2[r4] = r10
            int r10 = r4 + 1
            int r6 = r6 % 30
            r2[r10] = r6
            int r4 = r4 + 2
            goto L3e
        L30:
            r8 = 913(0x391, float:1.28E-42)
            if (r6 == r8) goto L48
            r8 = 928(0x3a0, float:1.3E-42)
            if (r6 == r8) goto L46
            switch(r6) {
                case 900: goto L40;
                case 901: goto L46;
                case 902: goto L46;
                default: goto L3b;
            }
        L3b:
            switch(r6) {
                case 922: goto L46;
                case 923: goto L46;
                case 924: goto L46;
                default: goto L3e;
            }
        L3e:
            r10 = r5
            goto L15
        L40:
            int r10 = r4 + 1
            r2[r4] = r7
            r4 = r10
            goto L3e
        L46:
            r3 = 1
            goto L15
        L48:
            r2[r4] = r8
            int r10 = r10 + 2
            r5 = r9[r5]
            r1[r4] = r5
            int r4 = r4 + 1
            goto L15
        L53:
            decodeTextCompaction(r2, r1, r4, r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.textCompaction(int[], int, java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeTextCompaction(int[] r16, int[] r17, int r18, java.lang.StringBuilder r19) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decodeTextCompaction(int[], int[], int, java.lang.StringBuilder):void");
    }

    /* JADX INFO: renamed from: com.google.zxing.pdf417.decoder.DecodedBitStreamParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode;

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
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode = r0
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.LOWER     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.MIXED     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L43
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA_SHIFT     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L4e
                com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT_SHIFT     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int byteCompaction(int r20, int[] r21, java.nio.charset.Charset r22, int r23, java.lang.StringBuilder r24) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.byteCompaction(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int numericCompaction(int[] r8, int r9, java.lang.StringBuilder r10) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 15
            int[] r0 = new int[r0]
            r1 = 0
            r2 = r1
            r3 = r2
        Lc:
            r4 = r8[r1]
            if (r9 >= r4) goto L50
            if (r2 != 0) goto L50
            int r5 = r9 + 1
            r6 = r8[r9]
            r7 = 1
            if (r5 != r4) goto L1a
            r2 = r7
        L1a:
            r4 = 900(0x384, float:1.261E-42)
            if (r6 >= r4) goto L24
            r0[r3] = r6
            int r3 = r3 + 1
        L22:
            r9 = r5
            goto L3b
        L24:
            if (r6 == r4) goto L3a
            r4 = 901(0x385, float:1.263E-42)
            if (r6 == r4) goto L3a
            r4 = 924(0x39c, float:1.295E-42)
            if (r6 == r4) goto L3a
            r4 = 928(0x3a0, float:1.3E-42)
            if (r6 == r4) goto L3a
            r4 = 923(0x39b, float:1.293E-42)
            if (r6 == r4) goto L3a
            r4 = 922(0x39a, float:1.292E-42)
            if (r6 != r4) goto L22
        L3a:
            r2 = r7
        L3b:
            int r4 = r3 % 15
            if (r4 == 0) goto L45
            r4 = 902(0x386, float:1.264E-42)
            if (r6 == r4) goto L45
            if (r2 == 0) goto Lc
        L45:
            if (r3 <= 0) goto Lc
            java.lang.String r3 = decodeBase900toBase10(r0, r3)
            r10.append(r3)
            r3 = r1
            goto Lc
        L50:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.numericCompaction(int[], int, java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String decodeBase900toBase10(int[] r6, int r7) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigInteger r0 = java.math.BigInteger.ZERO
            r1 = 0
            r2 = r1
        L9:
            r3 = 1
            if (r2 >= r7) goto L25
            java.math.BigInteger[] r4 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.EXP900
            int r5 = r7 - r2
            int r5 = r5 - r3
            r3 = r4[r5]
            r4 = r6[r2]
            long r4 = (long) r4
            java.math.BigInteger r4 = java.math.BigInteger.valueOf(r4)
            java.math.BigInteger r3 = r3.multiply(r4)
            java.math.BigInteger r0 = r0.add(r3)
            int r2 = r2 + 1
            goto L9
        L25:
            java.lang.String r6 = r0.toString()
            char r7 = r6.charAt(r1)
            r0 = 49
            if (r7 != r0) goto L36
            java.lang.String r6 = r6.substring(r3)
            return r6
        L36:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decodeBase900toBase10(int[], int):java.lang.String");
    }
}
