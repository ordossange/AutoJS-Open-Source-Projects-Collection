package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class FormatInformation {
    private static final int[] BITS_SET_IN_HALF_BYTE;
    private static final int[][] FORMAT_INFO_DECODE_LOOKUP;
    private static final int FORMAT_INFO_MASK_QR = 21522;
    private final byte dataMask;
    private final ErrorCorrectionLevel errorCorrectionLevel;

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
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FormatInformation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            int r0 = r2 >> 3
            r0 = r0 & 3
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r0 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.forBits(r0)
            r1.errorCorrectionLevel = r0
            r2 = r2 & 7
            byte r2 = (byte) r2
            r1.dataMask = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int numBitsDiffering(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = r2 ^ r3
            int[] r3 = com.google.zxing.qrcode.decoder.FormatInformation.BITS_SET_IN_HALF_BYTE
            r0 = r2 & 15
            r0 = r3[r0]
            int r1 = r2 >>> 4
            r1 = r1 & 15
            r1 = r3[r1]
            int r0 = r0 + r1
            int r1 = r2 >>> 8
            r1 = r1 & 15
            r1 = r3[r1]
            int r0 = r0 + r1
            int r1 = r2 >>> 12
            r1 = r1 & 15
            r1 = r3[r1]
            int r0 = r0 + r1
            int r1 = r2 >>> 16
            r1 = r1 & 15
            r1 = r3[r1]
            int r0 = r0 + r1
            int r1 = r2 >>> 20
            r1 = r1 & 15
            r1 = r3[r1]
            int r0 = r0 + r1
            int r1 = r2 >>> 24
            r1 = r1 & 15
            r1 = r3[r1]
            int r0 = r0 + r1
            int r2 = r2 >>> 28
            r2 = r2 & 15
            r2 = r3[r2]
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.numBitsDiffering(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.qrcode.decoder.FormatInformation decodeFormatInformation(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.FormatInformation r0 = doDecodeFormatInformation(r1, r2)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            r1 = r1 ^ 21522(0x5412, float:3.0159E-41)
            r2 = r2 ^ 21522(0x5412, float:3.0159E-41)
            com.google.zxing.qrcode.decoder.FormatInformation r1 = doDecodeFormatInformation(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.decodeFormatInformation(int, int):com.google.zxing.qrcode.decoder.FormatInformation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.qrcode.decoder.FormatInformation doDecodeFormatInformation(int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[][] r0 = com.google.zxing.qrcode.decoder.FormatInformation.FORMAT_INFO_DECODE_LOOKUP
            int r1 = r0.length
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            if (r4 >= r1) goto L3a
            r6 = r0[r4]
            r7 = r6[r3]
            r8 = 1
            if (r7 == r10) goto L32
            if (r7 != r11) goto L1a
            goto L32
        L1a:
            int r9 = numBitsDiffering(r10, r7)
            if (r9 >= r2) goto L23
            r5 = r6[r8]
            r2 = r9
        L23:
            if (r10 == r11) goto L2f
            int r7 = numBitsDiffering(r11, r7)
            if (r7 >= r2) goto L2f
            r2 = r6[r8]
            r5 = r2
            r2 = r7
        L2f:
            int r4 = r4 + 1
            goto Le
        L32:
            com.google.zxing.qrcode.decoder.FormatInformation r10 = new com.google.zxing.qrcode.decoder.FormatInformation
            r11 = r6[r8]
            r10.<init>(r11)
            return r10
        L3a:
            r10 = 3
            if (r2 > r10) goto L43
            com.google.zxing.qrcode.decoder.FormatInformation r10 = new com.google.zxing.qrcode.decoder.FormatInformation
            r10.<init>(r5)
            return r10
        L43:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.doDecodeFormatInformation(int, int):com.google.zxing.qrcode.decoder.FormatInformation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.qrcode.decoder.ErrorCorrectionLevel getErrorCorrectionLevel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r0 = r1.errorCorrectionLevel
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.getErrorCorrectionLevel():com.google.zxing.qrcode.decoder.ErrorCorrectionLevel");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte getDataMask() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte r0 = r1.dataMask
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.getDataMask():byte");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r0 = r2.errorCorrectionLevel
            int r0 = r0.ordinal()
            int r0 = r0 << 3
            byte r1 = r2.dataMask
            r0 = r0 | r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof com.google.zxing.qrcode.decoder.FormatInformation
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            com.google.zxing.qrcode.decoder.FormatInformation r4 = (com.google.zxing.qrcode.decoder.FormatInformation) r4
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r0 = r3.errorCorrectionLevel
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2 = r4.errorCorrectionLevel
            if (r0 != r2) goto L1a
            byte r0 = r3.dataMask
            byte r4 = r4.dataMask
            if (r0 != r4) goto L1a
            r1 = 1
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.FormatInformation.equals(java.lang.Object):boolean");
    }
}
