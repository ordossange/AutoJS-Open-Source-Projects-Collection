package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class DecodedBitStreamParser {
    private static final char[] ALPHANUMERIC_CHARS;
    private static final int GB2312_SUBSET = 1;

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
            r0 = 45
            char[] r0 = new char[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 32, 36, 37, 42, 43, 45, 46, 47, 58} // fill-array
            com.google.zxing.qrcode.decoder.DecodedBitStreamParser.ALPHANUMERIC_CHARS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.<clinit>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.DecoderResult decode(byte[] r17, com.google.zxing.qrcode.decoder.Version r18, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r19, java.util.Map<com.google.zxing.DecodeHintType, ?> r20) throws com.google.zxing.FormatException {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decode(byte[], com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeHanziSegment(com.google.zxing.common.BitSource r4, java.lang.StringBuilder r5, int r6) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 * 13
            int r1 = r4.available()
            if (r0 > r1) goto L50
            int r0 = r6 * 2
            byte[] r0 = new byte[r0]
            r1 = 0
        L12:
            if (r6 <= 0) goto L40
            r2 = 13
            int r2 = r4.readBits(r2)
            int r3 = r2 / 96
            int r3 = r3 << 8
            int r2 = r2 % 96
            r2 = r2 | r3
            r3 = 959(0x3bf, float:1.344E-42)
            if (r2 >= r3) goto L29
            r3 = 41377(0xa1a1, float:5.7982E-41)
            goto L2c
        L29:
            r3 = 42657(0xa6a1, float:5.9775E-41)
        L2c:
            int r2 = r2 + r3
            int r3 = r2 >> 8
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r0[r1] = r3
            int r3 = r1 + 1
            r2 = r2 & 255(0xff, float:3.57E-43)
            byte r2 = (byte) r2
            r0[r3] = r2
            int r1 = r1 + 2
            int r6 = r6 + (-1)
            goto L12
        L40:
            java.lang.String r4 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L4b
            java.lang.String r6 = "GB2312"
            r4.<init>(r0, r6)     // Catch: java.io.UnsupportedEncodingException -> L4b
            r5.append(r4)     // Catch: java.io.UnsupportedEncodingException -> L4b
            return
        L4b:
            com.google.zxing.FormatException r4 = com.google.zxing.FormatException.getFormatInstance()
            throw r4
        L50:
            com.google.zxing.FormatException r4 = com.google.zxing.FormatException.getFormatInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decodeHanziSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeKanjiSegment(com.google.zxing.common.BitSource r4, java.lang.StringBuilder r5, int r6) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 * 13
            int r1 = r4.available()
            if (r0 > r1) goto L4c
            int r0 = r6 * 2
            byte[] r0 = new byte[r0]
            r1 = 0
        L12:
            if (r6 <= 0) goto L3c
            r2 = 13
            int r2 = r4.readBits(r2)
            int r3 = r2 / 192
            int r3 = r3 << 8
            int r2 = r2 % 192
            r2 = r2 | r3
            r3 = 7936(0x1f00, float:1.1121E-41)
            if (r2 >= r3) goto L29
            r3 = 33088(0x8140, float:4.6366E-41)
            goto L2c
        L29:
            r3 = 49472(0xc140, float:6.9325E-41)
        L2c:
            int r2 = r2 + r3
            int r3 = r2 >> 8
            byte r3 = (byte) r3
            r0[r1] = r3
            int r3 = r1 + 1
            byte r2 = (byte) r2
            r0[r3] = r2
            int r1 = r1 + 2
            int r6 = r6 + (-1)
            goto L12
        L3c:
            java.lang.String r4 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L47
            java.lang.String r6 = "SJIS"
            r4.<init>(r0, r6)     // Catch: java.io.UnsupportedEncodingException -> L47
            r5.append(r4)     // Catch: java.io.UnsupportedEncodingException -> L47
            return
        L47:
            com.google.zxing.FormatException r4 = com.google.zxing.FormatException.getFormatInstance()
            throw r4
        L4c:
            com.google.zxing.FormatException r4 = com.google.zxing.FormatException.getFormatInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decodeKanjiSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeByteSegment(com.google.zxing.common.BitSource r3, java.lang.StringBuilder r4, int r5, com.google.zxing.common.CharacterSetECI r6, java.util.Collection<byte[]> r7, java.util.Map<com.google.zxing.DecodeHintType, ?> r8) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 * 8
            int r1 = r3.available()
            if (r0 > r1) goto L3a
            byte[] r0 = new byte[r5]
            r1 = 0
        L10:
            if (r1 >= r5) goto L1e
            r2 = 8
            int r2 = r3.readBits(r2)
            byte r2 = (byte) r2
            r0[r1] = r2
            int r1 = r1 + 1
            goto L10
        L1e:
            if (r6 != 0) goto L25
            java.lang.String r3 = com.google.zxing.common.StringUtils.guessEncoding(r0, r8)
            goto L29
        L25:
            java.lang.String r3 = r6.name()
        L29:
            java.lang.String r5 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L35
            r5.<init>(r0, r3)     // Catch: java.io.UnsupportedEncodingException -> L35
            r4.append(r5)     // Catch: java.io.UnsupportedEncodingException -> L35
            r7.add(r0)
            return
        L35:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L3a:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decodeByteSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder, int, com.google.zxing.common.CharacterSetECI, java.util.Collection, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static char toAlphaNumericChar(int r2) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = com.google.zxing.qrcode.decoder.DecodedBitStreamParser.ALPHANUMERIC_CHARS
            int r1 = r0.length
            if (r2 >= r1) goto Ld
            char r2 = r0[r2]
            return r2
        Ld:
            com.google.zxing.FormatException r2 = com.google.zxing.FormatException.getFormatInstance()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.toAlphaNumericChar(int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeAlphanumericSegment(com.google.zxing.common.BitSource r3, java.lang.StringBuilder r4, int r5, boolean r6) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length()
        L9:
            r1 = 1
            if (r5 <= r1) goto L32
            int r1 = r3.available()
            r2 = 11
            if (r1 < r2) goto L2d
            int r1 = r3.readBits(r2)
            int r2 = r1 / 45
            char r2 = toAlphaNumericChar(r2)
            r4.append(r2)
            int r1 = r1 % 45
            char r1 = toAlphaNumericChar(r1)
            r4.append(r1)
            int r5 = r5 + (-2)
            goto L9
        L2d:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L32:
            if (r5 != r1) goto L4c
            int r5 = r3.available()
            r2 = 6
            if (r5 < r2) goto L47
            int r3 = r3.readBits(r2)
            char r3 = toAlphaNumericChar(r3)
            r4.append(r3)
            goto L4c
        L47:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L4c:
            if (r6 == 0) goto L77
        L4e:
            int r3 = r4.length()
            if (r0 >= r3) goto L77
            char r3 = r4.charAt(r0)
            r5 = 37
            if (r3 != r5) goto L74
            int r3 = r4.length()
            int r3 = r3 - r1
            if (r0 >= r3) goto L6f
            int r3 = r0 + 1
            char r6 = r4.charAt(r3)
            if (r6 != r5) goto L6f
            r4.deleteCharAt(r3)
            goto L74
        L6f:
            r3 = 29
            r4.setCharAt(r0, r3)
        L74:
            int r0 = r0 + 1
            goto L4e
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decodeAlphanumericSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeNumericSegment(com.google.zxing.common.BitSource r3, java.lang.StringBuilder r4, int r5) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            r1 = 10
            if (r5 < r0) goto L41
            int r0 = r3.available()
            if (r0 < r1) goto L3c
            int r0 = r3.readBits(r1)
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r2) goto L37
            int r2 = r0 / 100
            char r2 = toAlphaNumericChar(r2)
            r4.append(r2)
            int r2 = r0 / 10
            int r2 = r2 % r1
            char r1 = toAlphaNumericChar(r2)
            r4.append(r1)
            int r0 = r0 % 10
            char r0 = toAlphaNumericChar(r0)
            r4.append(r0)
            int r5 = r5 + (-3)
            goto L5
        L37:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L3c:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L41:
            r0 = 2
            if (r5 != r0) goto L6f
            int r5 = r3.available()
            r0 = 7
            if (r5 < r0) goto L6a
            int r3 = r3.readBits(r0)
            r5 = 100
            if (r3 >= r5) goto L65
            int r5 = r3 / 10
            char r5 = toAlphaNumericChar(r5)
            r4.append(r5)
            int r3 = r3 % r1
            char r3 = toAlphaNumericChar(r3)
            r4.append(r3)
            goto L91
        L65:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L6a:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L6f:
            r0 = 1
            if (r5 != r0) goto L91
            int r5 = r3.available()
            r0 = 4
            if (r5 < r0) goto L8c
            int r3 = r3.readBits(r0)
            if (r3 >= r1) goto L87
            char r3 = toAlphaNumericChar(r3)
            r4.append(r3)
            goto L91
        L87:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L8c:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decodeNumericSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int parseECIValue(com.google.zxing.common.BitSource r4) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            int r1 = r4.readBits(r0)
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L12
            r4 = r1 & 127(0x7f, float:1.78E-43)
            return r4
        L12:
            r2 = r1 & 192(0xc0, float:2.69E-43)
            r3 = 128(0x80, float:1.8E-43)
            if (r2 != r3) goto L22
            int r4 = r4.readBits(r0)
            r1 = r1 & 63
            int r0 = r1 << 8
            r4 = r4 | r0
            return r4
        L22:
            r0 = r1 & 224(0xe0, float:3.14E-43)
            r2 = 192(0xc0, float:2.69E-43)
            if (r0 != r2) goto L34
            r0 = 16
            int r4 = r4.readBits(r0)
            r1 = r1 & 31
            int r0 = r1 << 16
            r4 = r4 | r0
            return r4
        L34:
            com.google.zxing.FormatException r4 = com.google.zxing.FormatException.getFormatInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DecodedBitStreamParser.parseECIValue(com.google.zxing.common.BitSource):int");
    }
}
