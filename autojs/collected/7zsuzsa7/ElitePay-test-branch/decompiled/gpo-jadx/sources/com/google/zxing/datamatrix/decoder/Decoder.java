package com.google.zxing.datamatrix.decoder;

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
            com.google.zxing.common.reedsolomon.GenericGF r1 = com.google.zxing.common.reedsolomon.GenericGF.DATA_MATRIX_FIELD_256
            r0.<init>(r1)
            r2.rsDecoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.Decoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(boolean[][] r7) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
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
            com.google.zxing.common.DecoderResult r7 = r6.decode(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.Decoder.decode(boolean[][]):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(com.google.zxing.common.BitMatrix r10) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.datamatrix.decoder.BitMatrixParser r0 = new com.google.zxing.datamatrix.decoder.BitMatrixParser
            r0.<init>(r10)
            com.google.zxing.datamatrix.decoder.Version r10 = r0.getVersion()
            byte[] r0 = r0.readCodewords()
            com.google.zxing.datamatrix.decoder.DataBlock[] r10 = com.google.zxing.datamatrix.decoder.DataBlock.getDataBlocks(r0, r10)
            int r0 = r10.length
            int r1 = r10.length
            r2 = 0
            r3 = r2
            r4 = r3
        L1b:
            if (r3 >= r1) goto L27
            r5 = r10[r3]
            int r5 = r5.getNumDataCodewords()
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L1b
        L27:
            byte[] r1 = new byte[r4]
            r3 = r2
        L2a:
            if (r3 >= r0) goto L49
            r4 = r10[r3]
            byte[] r5 = r4.getCodewords()
            int r4 = r4.getNumDataCodewords()
            r9.correctErrors(r5, r4)
            r6 = r2
        L3a:
            if (r6 >= r4) goto L46
            int r7 = r6 * r0
            int r7 = r7 + r3
            r8 = r5[r6]
            r1[r7] = r8
            int r6 = r6 + 1
            goto L3a
        L46:
            int r3 = r3 + 1
            goto L2a
        L49:
            com.google.zxing.common.DecoderResult r10 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decode(r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.Decoder.decode(com.google.zxing.common.BitMatrix):com.google.zxing.common.DecoderResult");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.Decoder.correctErrors(byte[], int):void");
    }
}
