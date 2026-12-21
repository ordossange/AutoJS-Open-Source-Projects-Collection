package com.google.zxing.datamatrix;

import com.google.zxing.Reader;
import com.google.zxing.ResultPoint;
import com.google.zxing.datamatrix.decoder.Decoder;

/* JADX INFO: loaded from: classes2.dex */
public final class DataMatrixReader implements Reader {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DataMatrixReader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.zxing.datamatrix.decoder.Decoder r0 = new com.google.zxing.datamatrix.decoder.Decoder
            r0.<init>()
            r1.decoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.<init>():void");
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
            com.google.zxing.datamatrix.DataMatrixReader.NO_POINTS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.<clinit>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.decode(com.google.zxing.BinaryBitmap):com.google.zxing.Result");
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
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r6, java.util.Map<com.google.zxing.DecodeHintType, ?> r7) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 == 0) goto L20
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.PURE_BARCODE
            boolean r7 = r7.containsKey(r0)
            if (r7 == 0) goto L20
            com.google.zxing.common.BitMatrix r6 = r6.getBlackMatrix()
            com.google.zxing.common.BitMatrix r6 = extractPureBits(r6)
            com.google.zxing.datamatrix.decoder.Decoder r7 = r5.decoder
            com.google.zxing.common.DecoderResult r6 = r7.decode(r6)
            com.google.zxing.ResultPoint[] r7 = com.google.zxing.datamatrix.DataMatrixReader.NO_POINTS
            goto L3e
        L20:
            com.google.zxing.datamatrix.detector.Detector r7 = new com.google.zxing.datamatrix.detector.Detector
            com.google.zxing.common.BitMatrix r6 = r6.getBlackMatrix()
            r7.<init>(r6)
            com.google.zxing.common.DetectorResult r6 = r7.detect()
            com.google.zxing.datamatrix.decoder.Decoder r7 = r5.decoder
            com.google.zxing.common.BitMatrix r0 = r6.getBits()
            com.google.zxing.common.DecoderResult r7 = r7.decode(r0)
            com.google.zxing.ResultPoint[] r6 = r6.getPoints()
            r4 = r7
            r7 = r6
            r6 = r4
        L3e:
            com.google.zxing.Result r0 = new com.google.zxing.Result
            java.lang.String r1 = r6.getText()
            byte[] r2 = r6.getRawBytes()
            com.google.zxing.BarcodeFormat r3 = com.google.zxing.BarcodeFormat.DATA_MATRIX
            r0.<init>(r1, r2, r7, r3)
            java.util.List r7 = r6.getByteSegments()
            if (r7 == 0) goto L58
            com.google.zxing.ResultMetadataType r1 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r0.putMetadata(r1, r7)
        L58:
            java.lang.String r6 = r6.getECLevel()
            if (r6 == 0) goto L63
            com.google.zxing.ResultMetadataType r7 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r0.putMetadata(r7, r6)
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix extractPureBits(com.google.zxing.common.BitMatrix r11) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r11.getTopLeftOnBit()
            int[] r1 = r11.getBottomRightOnBit()
            if (r0 == 0) goto L53
            if (r1 == 0) goto L53
            int r2 = moduleSize(r0, r11)
            r3 = 1
            r4 = r0[r3]
            r5 = r1[r3]
            r6 = 0
            r0 = r0[r6]
            r1 = r1[r6]
            int r1 = r1 - r0
            int r1 = r1 + r3
            int r1 = r1 / r2
            int r5 = r5 - r4
            int r5 = r5 + r3
            int r5 = r5 / r2
            if (r1 <= 0) goto L4e
            if (r5 <= 0) goto L4e
            int r3 = r2 / 2
            int r4 = r4 + r3
            int r0 = r0 + r3
            com.google.zxing.common.BitMatrix r3 = new com.google.zxing.common.BitMatrix
            r3.<init>(r1, r5)
            r7 = r6
        L33:
            if (r7 >= r5) goto L4d
            int r8 = r7 * r2
            int r8 = r8 + r4
            r9 = r6
        L39:
            if (r9 >= r1) goto L4a
            int r10 = r9 * r2
            int r10 = r10 + r0
            boolean r10 = r11.get(r10, r8)
            if (r10 == 0) goto L47
            r3.set(r9, r7)
        L47:
            int r9 = r9 + 1
            goto L39
        L4a:
            int r7 = r7 + 1
            goto L33
        L4d:
            return r3
        L4e:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L53:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int moduleSize(int[] r5, com.google.zxing.common.BitMatrix r6) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getWidth()
            r1 = 0
            r2 = r5[r1]
            r3 = 1
            r3 = r5[r3]
        Lf:
            if (r2 >= r0) goto L1a
            boolean r4 = r6.get(r2, r3)
            if (r4 == 0) goto L1a
            int r2 = r2 + 1
            goto Lf
        L1a:
            if (r2 == r0) goto L27
            r5 = r5[r1]
            int r2 = r2 - r5
            if (r2 == 0) goto L22
            return r2
        L22:
            com.google.zxing.NotFoundException r5 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r5
        L27:
            com.google.zxing.NotFoundException r5 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.DataMatrixReader.moduleSize(int[], com.google.zxing.common.BitMatrix):int");
    }
}
