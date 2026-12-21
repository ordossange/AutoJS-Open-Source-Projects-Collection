package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes2.dex */
public final class Encoder {
    private static final int[] ALPHANUMERIC_TABLE;
    static final String DEFAULT_BYTE_MODE_ENCODING = "ISO-8859-1";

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
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.<clinit>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int calculateMaskPenalty(com.google.zxing.qrcode.encoder.ByteMatrix r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule1(r2)
            int r1 = com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule2(r2)
            int r0 = r0 + r1
            int r1 = com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule3(r2)
            int r0 = r0 + r1
            int r2 = com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule4(r2)
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.calculateMaskPenalty(com.google.zxing.qrcode.encoder.ByteMatrix):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.encoder.QRCode encode(java.lang.String r1, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.qrcode.encoder.QRCode r1 = encode(r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.encode(java.lang.String, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel):com.google.zxing.qrcode.encoder.QRCode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.encoder.QRCode encode(java.lang.String r4, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r5, java.util.Map<com.google.zxing.EncodeHintType, ?> r6) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto L9
            r6 = 0
            goto L11
        L9:
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.CHARACTER_SET
            java.lang.Object r6 = r6.get(r0)
            java.lang.String r6 = (java.lang.String) r6
        L11:
            java.lang.String r0 = "ISO-8859-1"
            if (r6 != 0) goto L16
            r6 = r0
        L16:
            com.google.zxing.qrcode.decoder.Mode r1 = chooseMode(r4, r6)
            com.google.zxing.common.BitArray r2 = new com.google.zxing.common.BitArray
            r2.<init>()
            com.google.zxing.qrcode.decoder.Mode r3 = com.google.zxing.qrcode.decoder.Mode.BYTE
            if (r1 != r3) goto L32
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L32
            com.google.zxing.common.CharacterSetECI r0 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByName(r6)
            if (r0 == 0) goto L32
            appendECI(r0, r2)
        L32:
            appendModeInfo(r1, r2)
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>()
            appendBytes(r4, r1, r0, r6)
            int r6 = r2.getSize()
            r3 = 1
            com.google.zxing.qrcode.decoder.Version r3 = com.google.zxing.qrcode.decoder.Version.getVersionForNumber(r3)
            int r3 = r1.getCharacterCountBits(r3)
            int r6 = r6 + r3
            int r3 = r0.getSize()
            int r6 = r6 + r3
            com.google.zxing.qrcode.decoder.Version r6 = chooseVersion(r6, r5)
            int r3 = r2.getSize()
            int r6 = r1.getCharacterCountBits(r6)
            int r3 = r3 + r6
            int r6 = r0.getSize()
            int r3 = r3 + r6
            com.google.zxing.qrcode.decoder.Version r6 = chooseVersion(r3, r5)
            com.google.zxing.common.BitArray r3 = new com.google.zxing.common.BitArray
            r3.<init>()
            r3.appendBitArray(r2)
            com.google.zxing.qrcode.decoder.Mode r2 = com.google.zxing.qrcode.decoder.Mode.BYTE
            if (r1 != r2) goto L77
            int r4 = r0.getSizeInBytes()
            goto L7b
        L77:
            int r4 = r4.length()
        L7b:
            appendLengthInfo(r4, r6, r1, r3)
            r3.appendBitArray(r0)
            com.google.zxing.qrcode.decoder.Version$ECBlocks r4 = r6.getECBlocksForLevel(r5)
            int r0 = r6.getTotalCodewords()
            int r2 = r4.getTotalECCodewords()
            int r0 = r0 - r2
            terminateBits(r0, r3)
            int r2 = r6.getTotalCodewords()
            int r4 = r4.getNumBlocks()
            com.google.zxing.common.BitArray r4 = interleaveWithECBytes(r3, r2, r0, r4)
            com.google.zxing.qrcode.encoder.QRCode r0 = new com.google.zxing.qrcode.encoder.QRCode
            r0.<init>()
            r0.setECLevel(r5)
            r0.setMode(r1)
            r0.setVersion(r6)
            int r1 = r6.getDimensionForVersion()
            com.google.zxing.qrcode.encoder.ByteMatrix r2 = new com.google.zxing.qrcode.encoder.ByteMatrix
            r2.<init>(r1, r1)
            int r1 = chooseMaskPattern(r4, r5, r6, r2)
            r0.setMaskPattern(r1)
            com.google.zxing.qrcode.encoder.MatrixUtil.buildMatrix(r4, r5, r6, r1, r2)
            r0.setMatrix(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.encode(java.lang.String, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):com.google.zxing.qrcode.encoder.QRCode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getAlphanumericCode(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.zxing.qrcode.encoder.Encoder.ALPHANUMERIC_TABLE
            int r1 = r0.length
            if (r2 >= r1) goto Ld
            r2 = r0[r2]
            return r2
        Ld:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.getAlphanumericCode(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.Mode chooseMode(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.qrcode.decoder.Mode r1 = chooseMode(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.chooseMode(java.lang.String):com.google.zxing.qrcode.decoder.Mode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.qrcode.decoder.Mode chooseMode(java.lang.String r5, java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Shift_JIS"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L19
            boolean r5 = isOnlyDoubleByteKanji(r5)
            if (r5 == 0) goto L16
            com.google.zxing.qrcode.decoder.Mode r5 = com.google.zxing.qrcode.decoder.Mode.KANJI
            goto L18
        L16:
            com.google.zxing.qrcode.decoder.Mode r5 = com.google.zxing.qrcode.decoder.Mode.BYTE
        L18:
            return r5
        L19:
            r6 = 0
            r0 = r6
            r1 = r0
        L1c:
            int r2 = r5.length()
            if (r6 >= r2) goto L3f
            char r2 = r5.charAt(r6)
            r3 = 48
            r4 = 1
            if (r2 < r3) goto L31
            r3 = 57
            if (r2 > r3) goto L31
            r1 = r4
            goto L39
        L31:
            int r0 = getAlphanumericCode(r2)
            r2 = -1
            if (r0 == r2) goto L3c
            r0 = r4
        L39:
            int r6 = r6 + 1
            goto L1c
        L3c:
            com.google.zxing.qrcode.decoder.Mode r5 = com.google.zxing.qrcode.decoder.Mode.BYTE
            return r5
        L3f:
            if (r0 == 0) goto L44
            com.google.zxing.qrcode.decoder.Mode r5 = com.google.zxing.qrcode.decoder.Mode.ALPHANUMERIC
            return r5
        L44:
            if (r1 == 0) goto L49
            com.google.zxing.qrcode.decoder.Mode r5 = com.google.zxing.qrcode.decoder.Mode.NUMERIC
            return r5
        L49:
            com.google.zxing.qrcode.decoder.Mode r5 = com.google.zxing.qrcode.decoder.Mode.BYTE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.chooseMode(java.lang.String, java.lang.String):com.google.zxing.qrcode.decoder.Mode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isOnlyDoubleByteKanji(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = "Shift_JIS"
            byte[] r5 = r5.getBytes(r1)     // Catch: java.io.UnsupportedEncodingException -> L30
            int r1 = r5.length
            int r2 = r1 % 2
            if (r2 == 0) goto L12
            return r0
        L12:
            r2 = r0
        L13:
            if (r2 >= r1) goto L2e
            r3 = r5[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 129(0x81, float:1.81E-43)
            if (r3 < r4) goto L21
            r4 = 159(0x9f, float:2.23E-43)
            if (r3 <= r4) goto L2a
        L21:
            r4 = 224(0xe0, float:3.14E-43)
            if (r3 < r4) goto L2d
            r4 = 235(0xeb, float:3.3E-43)
            if (r3 <= r4) goto L2a
            goto L2d
        L2a:
            int r2 = r2 + 2
            goto L13
        L2d:
            return r0
        L2e:
            r5 = 1
            return r5
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.isOnlyDoubleByteKanji(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int chooseMaskPattern(com.google.zxing.common.BitArray r4, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r5, com.google.zxing.qrcode.decoder.Version r6, com.google.zxing.qrcode.encoder.ByteMatrix r7) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = -1
            r2 = 0
        La:
            r3 = 8
            if (r2 >= r3) goto L1c
            com.google.zxing.qrcode.encoder.MatrixUtil.buildMatrix(r4, r5, r6, r2, r7)
            int r3 = calculateMaskPenalty(r7)
            if (r3 >= r0) goto L19
            r1 = r2
            r0 = r3
        L19:
            int r2 = r2 + 1
            goto La
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.chooseMaskPattern(com.google.zxing.common.BitArray, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.encoder.ByteMatrix):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.qrcode.decoder.Version chooseVersion(int r4, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r5) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
        L6:
            r1 = 40
            if (r0 > r1) goto L25
            com.google.zxing.qrcode.decoder.Version r1 = com.google.zxing.qrcode.decoder.Version.getVersionForNumber(r0)
            int r2 = r1.getTotalCodewords()
            com.google.zxing.qrcode.decoder.Version$ECBlocks r3 = r1.getECBlocksForLevel(r5)
            int r3 = r3.getTotalECCodewords()
            int r2 = r2 - r3
            int r3 = r4 + 7
            int r3 = r3 / 8
            if (r2 < r3) goto L22
            return r1
        L22:
            int r0 = r0 + 1
            goto L6
        L25:
            com.google.zxing.WriterException r4 = new com.google.zxing.WriterException
            java.lang.String r5 = "Data too big"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.chooseVersion(int, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel):com.google.zxing.qrcode.decoder.Version");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void terminateBits(int r4, com.google.zxing.common.BitArray r5) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4 * 8
            int r1 = r5.getSize()
            if (r1 > r0) goto L55
            r1 = 0
            r2 = r1
        Lf:
            r3 = 4
            if (r2 >= r3) goto L1e
            int r3 = r5.getSize()
            if (r3 >= r0) goto L1e
            r5.appendBit(r1)
            int r2 = r2 + 1
            goto Lf
        L1e:
            int r2 = r5.getSize()
            r2 = r2 & 7
            r3 = 8
            if (r2 <= 0) goto L30
        L28:
            if (r2 >= r3) goto L30
            r5.appendBit(r1)
            int r2 = r2 + 1
            goto L28
        L30:
            int r2 = r5.getSizeInBytes()
            int r4 = r4 - r2
        L35:
            if (r1 >= r4) goto L46
            r2 = r1 & 1
            if (r2 != 0) goto L3e
            r2 = 236(0xec, float:3.31E-43)
            goto L40
        L3e:
            r2 = 17
        L40:
            r5.appendBits(r2, r3)
            int r1 = r1 + 1
            goto L35
        L46:
            int r4 = r5.getSize()
            if (r4 != r0) goto L4d
            return
        L4d:
            com.google.zxing.WriterException r4 = new com.google.zxing.WriterException
            java.lang.String r5 = "Bits size does not equal capacity"
            r4.<init>(r5)
            throw r4
        L55:
            com.google.zxing.WriterException r4 = new com.google.zxing.WriterException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "data bits cannot fit in the QR Code"
            r1.<init>(r2)
            int r5 = r5.getSize()
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = " > "
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.terminateBits(int, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void getNumDataBytesAndNumECBytesForBlockID(int r6, int r7, int r8, int r9, int[] r10, int[] r11) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 >= r8) goto L48
            int r0 = r6 % r8
            int r1 = r8 - r0
            int r2 = r6 / r8
            int r3 = r2 + 1
            int r7 = r7 / r8
            int r4 = r7 + 1
            int r2 = r2 - r7
            int r3 = r3 - r4
            if (r2 != r3) goto L40
            int r5 = r1 + r0
            if (r8 != r5) goto L38
            int r8 = r7 + r2
            int r8 = r8 * r1
            int r5 = r4 + r3
            int r5 = r5 * r0
            int r8 = r8 + r5
            if (r6 != r8) goto L30
            r6 = 0
            if (r9 >= r1) goto L2b
            r10[r6] = r7
            r11[r6] = r2
            goto L2f
        L2b:
            r10[r6] = r4
            r11[r6] = r3
        L2f:
            return
        L30:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Total bytes mismatch"
            r6.<init>(r7)
            throw r6
        L38:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "RS blocks mismatch"
            r6.<init>(r7)
            throw r6
        L40:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "EC bytes mismatch"
            r6.<init>(r7)
            throw r6
        L48:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Block ID too large"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.getNumDataBytesAndNumECBytesForBlockID(int, int, int, int, int[], int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.BitArray interleaveWithECBytes(com.google.zxing.common.BitArray r17, int r18, int r19, int r20) throws com.google.zxing.WriterException {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.interleaveWithECBytes(com.google.zxing.common.BitArray, int, int, int):com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static byte[] generateECBytes(byte[] r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            int r1 = r0 + r6
            int[] r1 = new int[r1]
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r0) goto L17
            r4 = r5[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r1[r3] = r4
            int r3 = r3 + 1
            goto Lc
        L17:
            com.google.zxing.common.reedsolomon.ReedSolomonEncoder r5 = new com.google.zxing.common.reedsolomon.ReedSolomonEncoder
            com.google.zxing.common.reedsolomon.GenericGF r3 = com.google.zxing.common.reedsolomon.GenericGF.QR_CODE_FIELD_256
            r5.<init>(r3)
            r5.encode(r1, r6)
            byte[] r5 = new byte[r6]
        L23:
            if (r2 >= r6) goto L2f
            int r3 = r0 + r2
            r3 = r1[r3]
            byte r3 = (byte) r3
            r5[r2] = r3
            int r2 = r2 + 1
            goto L23
        L2f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.generateECBytes(byte[], int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendModeInfo(com.google.zxing.qrcode.decoder.Mode r1, com.google.zxing.common.BitArray r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.getBits()
            r0 = 4
            r2.appendBits(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendModeInfo(com.google.zxing.qrcode.decoder.Mode, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendLengthInfo(int r1, com.google.zxing.qrcode.decoder.Version r2, com.google.zxing.qrcode.decoder.Mode r3, com.google.zxing.common.BitArray r4) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r3.getCharacterCountBits(r2)
            r3 = 1
            int r0 = r3 << r2
            if (r1 >= r0) goto L12
            r4.appendBits(r1, r2)
            return
        L12:
            com.google.zxing.WriterException r2 = new com.google.zxing.WriterException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r4 = " is bigger than "
            java.lang.StringBuilder r1 = r1.append(r4)
            int r0 = r0 - r3
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendLengthInfo(int, com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.decoder.Mode, com.google.zxing.common.BitArray):void");
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.encoder.Encoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$qrcode$decoder$Mode;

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
                com.google.zxing.qrcode.decoder.Mode[] r0 = com.google.zxing.qrcode.decoder.Mode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.zxing.qrcode.encoder.Encoder.AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode = r0
                com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.NUMERIC     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.zxing.qrcode.encoder.Encoder.AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.ALPHANUMERIC     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.zxing.qrcode.encoder.Encoder.AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.BYTE     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.zxing.qrcode.encoder.Encoder.AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.KANJI     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.AnonymousClass1.<clinit>():void");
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
    static void appendBytes(java.lang.String r2, com.google.zxing.qrcode.decoder.Mode r3, com.google.zxing.common.BitArray r4, java.lang.String r5) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.zxing.qrcode.encoder.Encoder.AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L3a
            r1 = 2
            if (r0 == r1) goto L36
            r1 = 3
            if (r0 == r1) goto L32
            r5 = 4
            if (r0 != r5) goto L1d
            appendKanjiBytes(r2, r4)
            goto L3d
        L1d:
            com.google.zxing.WriterException r2 = new com.google.zxing.WriterException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid mode: "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L32:
            append8BitBytes(r2, r4, r5)
            goto L3d
        L36:
            appendAlphanumericBytes(r2, r4)
            goto L3d
        L3a:
            appendNumericBytes(r2, r4)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendBytes(java.lang.String, com.google.zxing.qrcode.decoder.Mode, com.google.zxing.common.BitArray, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendNumericBytes(java.lang.CharSequence r6, com.google.zxing.common.BitArray r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length()
            r1 = 0
        La:
            if (r1 >= r0) goto L49
            char r2 = r6.charAt(r1)
            int r2 = r2 + (-48)
            int r3 = r1 + 2
            if (r3 >= r0) goto L31
            int r4 = r1 + 1
            char r4 = r6.charAt(r4)
            int r4 = r4 + (-48)
            char r3 = r6.charAt(r3)
            int r3 = r3 + (-48)
            int r2 = r2 * 100
            r5 = 10
            int r4 = r4 * r5
            int r2 = r2 + r4
            int r2 = r2 + r3
            r7.appendBits(r2, r5)
            int r1 = r1 + 3
            goto La
        L31:
            int r1 = r1 + 1
            if (r1 >= r0) goto L44
            char r1 = r6.charAt(r1)
            int r1 = r1 + (-48)
            int r2 = r2 * 10
            int r2 = r2 + r1
            r1 = 7
            r7.appendBits(r2, r1)
            r1 = r3
            goto La
        L44:
            r3 = 4
            r7.appendBits(r2, r3)
            goto La
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendNumericBytes(java.lang.CharSequence, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendAlphanumericBytes(java.lang.CharSequence r5, com.google.zxing.common.BitArray r6) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length()
            r1 = 0
        La:
            if (r1 >= r0) goto L42
            char r2 = r5.charAt(r1)
            int r2 = getAlphanumericCode(r2)
            r3 = -1
            if (r2 == r3) goto L3c
            int r4 = r1 + 1
            if (r4 >= r0) goto L36
            char r4 = r5.charAt(r4)
            int r4 = getAlphanumericCode(r4)
            if (r4 == r3) goto L30
            int r2 = r2 * 45
            int r2 = r2 + r4
            r3 = 11
            r6.appendBits(r2, r3)
            int r1 = r1 + 2
            goto La
        L30:
            com.google.zxing.WriterException r5 = new com.google.zxing.WriterException
            r5.<init>()
            throw r5
        L36:
            r1 = 6
            r6.appendBits(r2, r1)
            r1 = r4
            goto La
        L3c:
            com.google.zxing.WriterException r5 = new com.google.zxing.WriterException
            r5.<init>()
            throw r5
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendAlphanumericBytes(java.lang.CharSequence, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void append8BitBytes(java.lang.String r3, com.google.zxing.common.BitArray r4, java.lang.String r5) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r3 = r3.getBytes(r5)     // Catch: java.io.UnsupportedEncodingException -> L18
            int r5 = r3.length
            r0 = 0
        Lb:
            if (r0 >= r5) goto L17
            r1 = r3[r0]
            r2 = 8
            r4.appendBits(r1, r2)
            int r0 = r0 + 1
            goto Lb
        L17:
            return
        L18:
            r3 = move-exception
            com.google.zxing.WriterException r4 = new com.google.zxing.WriterException
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.append8BitBytes(java.lang.String, com.google.zxing.common.BitArray, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendKanjiBytes(java.lang.String r6, com.google.zxing.common.BitArray r7) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L52
            int r0 = r6.length
            r1 = 0
        Ld:
            if (r1 >= r0) goto L51
            r2 = r6[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            r3 = 33088(0x8140, float:4.6366E-41)
            r4 = -1
            if (r2 < r3) goto L29
            r5 = 40956(0x9ffc, float:5.7392E-41)
            if (r2 > r5) goto L29
        L27:
            int r2 = r2 - r3
            goto L38
        L29:
            r3 = 57408(0xe040, float:8.0446E-41)
            if (r2 < r3) goto L37
            r3 = 60351(0xebbf, float:8.457E-41)
            if (r2 > r3) goto L37
            r3 = 49472(0xc140, float:6.9325E-41)
            goto L27
        L37:
            r2 = r4
        L38:
            if (r2 == r4) goto L49
            int r3 = r2 >> 8
            int r3 = r3 * 192
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r2 = 13
            r7.appendBits(r3, r2)
            int r1 = r1 + 2
            goto Ld
        L49:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Invalid byte sequence"
            r6.<init>(r7)
            throw r6
        L51:
            return
        L52:
            r6 = move-exception
            com.google.zxing.WriterException r7 = new com.google.zxing.WriterException
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendKanjiBytes(java.lang.String, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void appendECI(com.google.zxing.common.CharacterSetECI r2, com.google.zxing.common.BitArray r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.Mode r0 = com.google.zxing.qrcode.decoder.Mode.ECI
            int r0 = r0.getBits()
            r1 = 4
            r3.appendBits(r0, r1)
            int r2 = r2.getValue()
            r0 = 8
            r3.appendBits(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.appendECI(com.google.zxing.common.CharacterSetECI, com.google.zxing.common.BitArray):void");
    }
}
