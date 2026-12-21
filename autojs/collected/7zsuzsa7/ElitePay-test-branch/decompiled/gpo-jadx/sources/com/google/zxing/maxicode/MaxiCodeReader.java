package com.google.zxing.maxicode;

import com.google.zxing.Reader;
import com.google.zxing.ResultPoint;
import com.google.zxing.maxicode.decoder.Decoder;

/* JADX INFO: loaded from: classes2.dex */
public final class MaxiCodeReader implements Reader {
    private static final int MATRIX_HEIGHT = 33;
    private static final int MATRIX_WIDTH = 30;
    private static final ResultPoint[] NO_POINTS;
    private final Decoder decoder;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Reader
    public void reset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MaxiCodeReader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.zxing.maxicode.decoder.Decoder r0 = new com.google.zxing.maxicode.decoder.Decoder
            r0.<init>()
            r1.decoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.<init>():void");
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
            r0 = 0
            com.google.zxing.ResultPoint[] r0 = new com.google.zxing.ResultPoint[r0]
            com.google.zxing.maxicode.MaxiCodeReader.NO_POINTS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Reader
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r2) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.Result r2 = r1.decode(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.decode(com.google.zxing.BinaryBitmap):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Reader
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r5, java.util.Map<com.google.zxing.DecodeHintType, ?> r6) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 == 0) goto L3a
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.PURE_BARCODE
            boolean r0 = r6.containsKey(r0)
            if (r0 == 0) goto L3a
            com.google.zxing.common.BitMatrix r5 = r5.getBlackMatrix()
            com.google.zxing.common.BitMatrix r5 = extractPureBits(r5)
            com.google.zxing.maxicode.decoder.Decoder r0 = r4.decoder
            com.google.zxing.common.DecoderResult r5 = r0.decode(r5, r6)
            com.google.zxing.ResultPoint[] r6 = com.google.zxing.maxicode.MaxiCodeReader.NO_POINTS
            com.google.zxing.Result r0 = new com.google.zxing.Result
            java.lang.String r1 = r5.getText()
            byte[] r2 = r5.getRawBytes()
            com.google.zxing.BarcodeFormat r3 = com.google.zxing.BarcodeFormat.MAXICODE
            r0.<init>(r1, r2, r6, r3)
            java.lang.String r5 = r5.getECLevel()
            if (r5 == 0) goto L39
            com.google.zxing.ResultMetadataType r6 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r0.putMetadata(r6, r5)
        L39:
            return r0
        L3a:
            com.google.zxing.NotFoundException r5 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix extractPureBits(com.google.zxing.common.BitMatrix r14) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r14.getEnclosingRectangle()
            if (r0 == 0) goto L49
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r3 = r0[r3]
            r4 = 2
            r5 = r0[r4]
            r6 = 3
            r0 = r0[r6]
            com.google.zxing.common.BitMatrix r6 = new com.google.zxing.common.BitMatrix
            r7 = 30
            r8 = 33
            r6.<init>(r7, r8)
            r9 = r1
        L21:
            if (r9 >= r8) goto L48
            int r10 = r9 * r0
            int r11 = r0 / 2
            int r10 = r10 + r11
            int r10 = r10 / r8
            int r10 = r10 + r3
            r11 = r1
        L2b:
            if (r11 >= r7) goto L45
            int r12 = r11 * r5
            int r13 = r5 / 2
            int r12 = r12 + r13
            r13 = r9 & 1
            int r13 = r13 * r5
            int r13 = r13 / r4
            int r12 = r12 + r13
            int r12 = r12 / r7
            int r12 = r12 + r2
            boolean r12 = r14.get(r12, r10)
            if (r12 == 0) goto L42
            r6.set(r11, r9)
        L42:
            int r11 = r11 + 1
            goto L2b
        L45:
            int r9 = r9 + 1
            goto L21
        L48:
            return r6
        L49:
            com.google.zxing.NotFoundException r14 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix");
    }
}
