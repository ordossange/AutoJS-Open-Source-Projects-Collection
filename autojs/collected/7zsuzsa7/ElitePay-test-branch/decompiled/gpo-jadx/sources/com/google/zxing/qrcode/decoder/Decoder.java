package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;

/* JADX INFO: loaded from: classes2.dex */
public final class Decoder {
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
            com.google.zxing.common.reedsolomon.GenericGF r1 = com.google.zxing.common.reedsolomon.GenericGF.QR_CODE_FIELD_256
            r0.<init>(r1)
            r2.rsDecoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(boolean[][] r2) throws com.google.zxing.ChecksumException, com.google.zxing.FormatException {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.decode(boolean[][]):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(boolean[][] r7, java.util.Map<com.google.zxing.DecodeHintType, ?> r8) throws com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length
            com.google.zxing.common.BitMatrix r1 = new com.google.zxing.common.BitMatrix
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r0) goto L21
            r4 = r2
        L10:
            if (r4 >= r0) goto L1e
            r5 = r7[r3]
            boolean r5 = r5[r4]
            if (r5 == 0) goto L1b
            r1.set(r4, r3)
        L1b:
            int r4 = r4 + 1
            goto L10
        L1e:
            int r3 = r3 + 1
            goto Ld
        L21:
            com.google.zxing.common.DecoderResult r7 = r6.decode(r1, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.decode(boolean[][], java.util.Map):com.google.zxing.common.DecoderResult");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.common.BitMatrix):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(com.google.zxing.common.BitMatrix r5, java.util.Map<com.google.zxing.DecodeHintType, ?> r6) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.BitMatrixParser r0 = new com.google.zxing.qrcode.decoder.BitMatrixParser
            r0.<init>(r5)
            r5 = 0
            com.google.zxing.common.DecoderResult r5 = r4.decode(r0, r6)     // Catch: com.google.zxing.ChecksumException -> L10 com.google.zxing.FormatException -> L12
            return r5
        L10:
            r1 = move-exception
            goto L16
        L12:
            r1 = move-exception
            r3 = r1
            r1 = r5
            r5 = r3
        L16:
            r0.remask()     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            r2 = 1
            r0.setMirror(r2)     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            r0.readVersion()     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            r0.readFormatInformation()     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            r0.mirror()     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            com.google.zxing.common.DecoderResult r6 = r4.decode(r0, r6)     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData r0 = new com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            r0.<init>(r2)     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            r6.setOther(r0)     // Catch: com.google.zxing.ChecksumException -> L33 com.google.zxing.FormatException -> L35
            return r6
        L33:
            r6 = move-exception
            goto L36
        L35:
            r6 = move-exception
        L36:
            if (r5 != 0) goto L3c
            if (r1 == 0) goto L3b
            throw r1
        L3b:
            throw r6
        L3c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.common.BitMatrix, java.util.Map):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.common.DecoderResult decode(com.google.zxing.qrcode.decoder.BitMatrixParser r13, java.util.Map<com.google.zxing.DecodeHintType, ?> r14) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.Version r0 = r13.readVersion()
            com.google.zxing.qrcode.decoder.FormatInformation r1 = r13.readFormatInformation()
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r1 = r1.getErrorCorrectionLevel()
            byte[] r13 = r13.readCodewords()
            com.google.zxing.qrcode.decoder.DataBlock[] r13 = com.google.zxing.qrcode.decoder.DataBlock.getDataBlocks(r13, r0, r1)
            int r2 = r13.length
            r3 = 0
            r4 = r3
            r5 = r4
        L1d:
            if (r4 >= r2) goto L29
            r6 = r13[r4]
            int r6 = r6.getNumDataCodewords()
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L1d
        L29:
            byte[] r2 = new byte[r5]
            int r4 = r13.length
            r5 = r3
            r6 = r5
        L2e:
            if (r5 >= r4) goto L4d
            r7 = r13[r5]
            byte[] r8 = r7.getCodewords()
            int r7 = r7.getNumDataCodewords()
            r12.correctErrors(r8, r7)
            r9 = r3
        L3e:
            if (r9 >= r7) goto L4a
            int r10 = r6 + 1
            r11 = r8[r9]
            r2[r6] = r11
            int r9 = r9 + 1
            r6 = r10
            goto L3e
        L4a:
            int r5 = r5 + 1
            goto L2e
        L4d:
            com.google.zxing.common.DecoderResult r13 = com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decode(r2, r0, r1, r14)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void correctErrors(byte[] r6, int r7) throws com.google.zxing.ChecksumException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r0) goto L15
            r4 = r6[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r1[r3] = r4
            int r3 = r3 + 1
            goto La
        L15:
            int r0 = r6.length
            int r0 = r0 - r7
            com.google.zxing.common.reedsolomon.ReedSolomonDecoder r3 = r5.rsDecoder     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L27
            r3.decode(r1, r0)     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> L27
        L1c:
            if (r2 >= r7) goto L26
            r0 = r1[r2]
            byte r0 = (byte) r0
            r6[r2] = r0
            int r2 = r2 + 1
            goto L1c
        L26:
            return
        L27:
            com.google.zxing.ChecksumException r6 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.correctErrors(byte[], int):void");
    }
}
