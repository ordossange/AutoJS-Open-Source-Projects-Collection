package com.google.zxing.maxicode.decoder;

import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;

/* JADX INFO: loaded from: classes2.dex */
public final class Decoder {
    private static final int ALL = 0;
    private static final int EVEN = 1;
    private static final int ODD = 2;
    private final ReedSolomonDecoder rsDecoder;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Decoder() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.zxing.common.reedsolomon.ReedSolomonDecoder r0 = new com.google.zxing.common.reedsolomon.ReedSolomonDecoder
            com.google.zxing.common.reedsolomon.GenericGF r1 = com.google.zxing.common.reedsolomon.GenericGF.MAXICODE_FIELD_64
            r0.<init>(r1)
            r2.rsDecoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.Decoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(com.google.zxing.common.BitMatrix r2) throws com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.common.DecoderResult r2 = r1.decode(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.Decoder.decode(com.google.zxing.common.BitMatrix):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(com.google.zxing.common.BitMatrix r8, java.util.Map<com.google.zxing.DecodeHintType, ?> r9) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.maxicode.decoder.BitMatrixParser r9 = new com.google.zxing.maxicode.decoder.BitMatrixParser
            r9.<init>(r8)
            byte[] r8 = r9.readCodewords()
            r4 = 10
            r5 = 0
            r2 = 0
            r3 = 10
            r0 = r7
            r1 = r8
            r0.correctErrors(r1, r2, r3, r4, r5)
            r9 = 0
            r0 = r8[r9]
            r6 = r0 & 15
            r0 = 2
            if (r6 == r0) goto L44
            r0 = 3
            if (r6 == r0) goto L44
            r0 = 4
            if (r6 == r0) goto L44
            r0 = 5
            if (r6 != r0) goto L3f
            r4 = 56
            r5 = 1
            r2 = 20
            r3 = 68
            r0 = r7
            r1 = r8
            r0.correctErrors(r1, r2, r3, r4, r5)
            r5 = 2
            r0.correctErrors(r1, r2, r3, r4, r5)
            r0 = 78
            byte[] r0 = new byte[r0]
            goto L58
        L3f:
            com.google.zxing.FormatException r8 = com.google.zxing.FormatException.getFormatInstance()
            throw r8
        L44:
            r4 = 40
            r5 = 1
            r2 = 20
            r3 = 84
            r0 = r7
            r1 = r8
            r0.correctErrors(r1, r2, r3, r4, r5)
            r5 = 2
            r0.correctErrors(r1, r2, r3, r4, r5)
            r0 = 94
            byte[] r0 = new byte[r0]
        L58:
            r1 = 10
            java.lang.System.arraycopy(r8, r9, r0, r9, r1)
            int r9 = r0.length
            int r9 = r9 - r1
            r2 = 20
            java.lang.System.arraycopy(r8, r2, r0, r1, r9)
            com.google.zxing.common.DecoderResult r8 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.decode(r0, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.Decoder.decode(com.google.zxing.common.BitMatrix, java.util.Map):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void correctErrors(byte[] r8, int r9, int r10, int r11, int r12) throws com.google.zxing.ChecksumException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10 + r11
            if (r12 != 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 2
        Lc:
            int r2 = r0 / r1
            int[] r2 = new int[r2]
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto L29
            if (r12 == 0) goto L1c
            int r5 = r4 % 2
            int r6 = r12 + (-1)
            if (r5 != r6) goto L26
        L1c:
            int r5 = r4 / r1
            int r6 = r4 + r9
            r6 = r8[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r2[r5] = r6
        L26:
            int r4 = r4 + 1
            goto L12
        L29:
            com.google.zxing.common.reedsolomon.ReedSolomonDecoder r0 = r7.rsDecoder     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L46
            int r11 = r11 / r1
            r0.decode(r2, r11)     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L46
        L2f:
            if (r3 >= r10) goto L45
            if (r12 == 0) goto L39
            int r11 = r3 % 2
            int r0 = r12 + (-1)
            if (r11 != r0) goto L42
        L39:
            int r11 = r3 + r9
            int r0 = r3 / r1
            r0 = r2[r0]
            byte r0 = (byte) r0
            r8[r11] = r0
        L42:
            int r3 = r3 + 1
            goto L2f
        L45:
            return
        L46:
            com.google.zxing.ChecksumException r8 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.Decoder.correctErrors(byte[], int, int, int, int):void");
    }
}
