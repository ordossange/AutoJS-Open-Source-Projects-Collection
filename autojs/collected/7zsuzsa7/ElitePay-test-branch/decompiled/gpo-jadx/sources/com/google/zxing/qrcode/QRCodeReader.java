package com.google.zxing.qrcode;

import com.google.zxing.Reader;
import com.google.zxing.ResultPoint;
import com.google.zxing.qrcode.decoder.Decoder;

/* JADX INFO: loaded from: classes2.dex */
public class QRCodeReader implements Reader {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public QRCodeReader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.zxing.qrcode.decoder.Decoder r0 = new com.google.zxing.qrcode.decoder.Decoder
            r0.<init>()
            r1.decoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.<init>():void");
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
            com.google.zxing.qrcode.QRCodeReader.NO_POINTS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.qrcode.decoder.Decoder getDecoder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.Decoder r0 = r1.decoder
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.getDecoder():com.google.zxing.qrcode.decoder.Decoder");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.decode(com.google.zxing.BinaryBitmap):com.google.zxing.Result");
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
    public final com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r6, java.util.Map<com.google.zxing.DecodeHintType, ?> r7) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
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
            boolean r0 = r7.containsKey(r0)
            if (r0 == 0) goto L20
            com.google.zxing.common.BitMatrix r6 = r6.getBlackMatrix()
            com.google.zxing.common.BitMatrix r6 = extractPureBits(r6)
            com.google.zxing.qrcode.decoder.Decoder r0 = r5.decoder
            com.google.zxing.common.DecoderResult r6 = r0.decode(r6, r7)
            com.google.zxing.ResultPoint[] r7 = com.google.zxing.qrcode.QRCodeReader.NO_POINTS
            goto L3e
        L20:
            com.google.zxing.qrcode.detector.Detector r0 = new com.google.zxing.qrcode.detector.Detector
            com.google.zxing.common.BitMatrix r6 = r6.getBlackMatrix()
            r0.<init>(r6)
            com.google.zxing.common.DetectorResult r6 = r0.detect(r7)
            com.google.zxing.qrcode.decoder.Decoder r0 = r5.decoder
            com.google.zxing.common.BitMatrix r1 = r6.getBits()
            com.google.zxing.common.DecoderResult r7 = r0.decode(r1, r7)
            com.google.zxing.ResultPoint[] r6 = r6.getPoints()
            r4 = r7
            r7 = r6
            r6 = r4
        L3e:
            java.lang.Object r0 = r6.getOther()
            boolean r0 = r0 instanceof com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r6.getOther()
            com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData r0 = (com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData) r0
            r0.applyMirroredCorrection(r7)
        L4f:
            com.google.zxing.Result r0 = new com.google.zxing.Result
            java.lang.String r1 = r6.getText()
            byte[] r2 = r6.getRawBytes()
            com.google.zxing.BarcodeFormat r3 = com.google.zxing.BarcodeFormat.QR_CODE
            r0.<init>(r1, r2, r7, r3)
            java.util.List r7 = r6.getByteSegments()
            if (r7 == 0) goto L69
            com.google.zxing.ResultMetadataType r1 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r0.putMetadata(r1, r7)
        L69:
            java.lang.String r7 = r6.getECLevel()
            if (r7 == 0) goto L74
            com.google.zxing.ResultMetadataType r1 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r0.putMetadata(r1, r7)
        L74:
            boolean r7 = r6.hasStructuredAppend()
            if (r7 == 0) goto L94
            com.google.zxing.ResultMetadataType r7 = com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_SEQUENCE
            int r1 = r6.getStructuredAppendSequenceNumber()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.putMetadata(r7, r1)
            com.google.zxing.ResultMetadataType r7 = com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_PARITY
            int r6 = r6.getStructuredAppendParity()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.putMetadata(r7, r6)
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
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
            if (r0 == 0) goto L9e
            if (r1 == 0) goto L9e
            float r2 = moduleSize(r0, r11)
            r3 = 1
            r4 = r0[r3]
            r5 = r1[r3]
            r6 = 0
            r0 = r0[r6]
            r1 = r1[r6]
            if (r0 >= r1) goto L99
            if (r4 >= r5) goto L99
            int r7 = r5 - r4
            int r8 = r1 - r0
            if (r7 == r8) goto L2b
            int r1 = r0 + r7
        L2b:
            int r8 = r1 - r0
            int r8 = r8 + r3
            float r8 = (float) r8
            float r8 = r8 / r2
            int r8 = java.lang.Math.round(r8)
            int r7 = r7 + r3
            float r3 = (float) r7
            float r3 = r3 / r2
            int r3 = java.lang.Math.round(r3)
            if (r8 <= 0) goto L94
            if (r3 <= 0) goto L94
            if (r3 != r8) goto L8f
            r7 = 1073741824(0x40000000, float:2.0)
            float r7 = r2 / r7
            int r7 = (int) r7
            int r4 = r4 + r7
            int r0 = r0 + r7
            int r9 = r8 + (-1)
            float r9 = (float) r9
            float r9 = r9 * r2
            int r9 = (int) r9
            int r9 = r9 + r0
            int r9 = r9 - r1
            if (r9 <= 0) goto L5a
            if (r9 > r7) goto L55
            int r0 = r0 - r9
            goto L5a
        L55:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L5a:
            int r1 = r3 + (-1)
            float r1 = (float) r1
            float r1 = r1 * r2
            int r1 = (int) r1
            int r1 = r1 + r4
            int r1 = r1 - r5
            if (r1 <= 0) goto L6c
            if (r1 > r7) goto L67
            int r4 = r4 - r1
            goto L6c
        L67:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L6c:
            com.google.zxing.common.BitMatrix r1 = new com.google.zxing.common.BitMatrix
            r1.<init>(r8, r3)
            r5 = r6
        L72:
            if (r5 >= r3) goto L8e
            float r7 = (float) r5
            float r7 = r7 * r2
            int r7 = (int) r7
            int r7 = r7 + r4
            r9 = r6
        L79:
            if (r9 >= r8) goto L8b
            float r10 = (float) r9
            float r10 = r10 * r2
            int r10 = (int) r10
            int r10 = r10 + r0
            boolean r10 = r11.get(r10, r7)
            if (r10 == 0) goto L88
            r1.set(r9, r5)
        L88:
            int r9 = r9 + 1
            goto L79
        L8b:
            int r5 = r5 + 1
            goto L72
        L8e:
            return r1
        L8f:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L94:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L99:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L9e:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float moduleSize(int[] r8, com.google.zxing.common.BitMatrix r9) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.getHeight()
            int r1 = r9.getWidth()
            r2 = 0
            r3 = r8[r2]
            r4 = 1
            r5 = r8[r4]
            r6 = r2
        L14:
            if (r3 >= r1) goto L2b
            if (r5 >= r0) goto L2b
            boolean r7 = r9.get(r3, r5)
            if (r4 == r7) goto L26
            int r6 = r6 + 1
            r7 = 5
            if (r6 != r7) goto L24
            goto L2b
        L24:
            r4 = r4 ^ 1
        L26:
            int r3 = r3 + 1
            int r5 = r5 + 1
            goto L14
        L2b:
            if (r3 == r1) goto L37
            if (r5 == r0) goto L37
            r8 = r8[r2]
            int r3 = r3 - r8
            float r8 = (float) r3
            r9 = 1088421888(0x40e00000, float:7.0)
            float r8 = r8 / r9
            return r8
        L37:
            com.google.zxing.NotFoundException r8 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeReader.moduleSize(int[], com.google.zxing.common.BitMatrix):float");
    }
}
