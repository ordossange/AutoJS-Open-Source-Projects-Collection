package com.google.zxing.multi.qrcode;

import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.multi.MultipleBarcodeReader;
import com.google.zxing.qrcode.QRCodeReader;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class QRCodeMultiReader extends QRCodeReader implements MultipleBarcodeReader {
    private static final Result[] EMPTY_RESULT_ARRAY;
    private static final ResultPoint[] NO_POINTS;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public QRCodeMultiReader() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.<init>():void");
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
            com.google.zxing.Result[] r1 = new com.google.zxing.Result[r0]
            com.google.zxing.multi.qrcode.QRCodeMultiReader.EMPTY_RESULT_ARRAY = r1
            com.google.zxing.ResultPoint[] r0 = new com.google.zxing.ResultPoint[r0]
            com.google.zxing.multi.qrcode.QRCodeMultiReader.NO_POINTS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.multi.MultipleBarcodeReader
    public com.google.zxing.Result[] decodeMultiple(com.google.zxing.BinaryBitmap r2) throws com.google.zxing.NotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.Result[] r2 = r1.decodeMultiple(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.decodeMultiple(com.google.zxing.BinaryBitmap):com.google.zxing.Result[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.multi.MultipleBarcodeReader
    public com.google.zxing.Result[] decodeMultiple(com.google.zxing.BinaryBitmap r10, java.util.Map<com.google.zxing.DecodeHintType, ?> r11) throws com.google.zxing.NotFoundException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.zxing.multi.qrcode.detector.MultiDetector r1 = new com.google.zxing.multi.qrcode.detector.MultiDetector
            com.google.zxing.common.BitMatrix r10 = r10.getBlackMatrix()
            r1.<init>(r10)
            com.google.zxing.common.DetectorResult[] r10 = r1.detectMulti(r11)
            int r1 = r10.length
            r2 = 0
        L19:
            if (r2 >= r1) goto L89
            r3 = r10[r2]
            com.google.zxing.qrcode.decoder.Decoder r4 = r9.getDecoder()     // Catch: com.google.zxing.ReaderException -> L86
            com.google.zxing.common.BitMatrix r5 = r3.getBits()     // Catch: com.google.zxing.ReaderException -> L86
            com.google.zxing.common.DecoderResult r4 = r4.decode(r5, r11)     // Catch: com.google.zxing.ReaderException -> L86
            com.google.zxing.ResultPoint[] r3 = r3.getPoints()     // Catch: com.google.zxing.ReaderException -> L86
            java.lang.Object r5 = r4.getOther()     // Catch: com.google.zxing.ReaderException -> L86
            boolean r5 = r5 instanceof com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData     // Catch: com.google.zxing.ReaderException -> L86
            if (r5 == 0) goto L3e
            java.lang.Object r5 = r4.getOther()     // Catch: com.google.zxing.ReaderException -> L86
            com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData r5 = (com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData) r5     // Catch: com.google.zxing.ReaderException -> L86
            r5.applyMirroredCorrection(r3)     // Catch: com.google.zxing.ReaderException -> L86
        L3e:
            com.google.zxing.Result r5 = new com.google.zxing.Result     // Catch: com.google.zxing.ReaderException -> L86
            java.lang.String r6 = r4.getText()     // Catch: com.google.zxing.ReaderException -> L86
            byte[] r7 = r4.getRawBytes()     // Catch: com.google.zxing.ReaderException -> L86
            com.google.zxing.BarcodeFormat r8 = com.google.zxing.BarcodeFormat.QR_CODE     // Catch: com.google.zxing.ReaderException -> L86
            r5.<init>(r6, r7, r3, r8)     // Catch: com.google.zxing.ReaderException -> L86
            java.util.List r3 = r4.getByteSegments()     // Catch: com.google.zxing.ReaderException -> L86
            if (r3 == 0) goto L58
            com.google.zxing.ResultMetadataType r6 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS     // Catch: com.google.zxing.ReaderException -> L86
            r5.putMetadata(r6, r3)     // Catch: com.google.zxing.ReaderException -> L86
        L58:
            java.lang.String r3 = r4.getECLevel()     // Catch: com.google.zxing.ReaderException -> L86
            if (r3 == 0) goto L63
            com.google.zxing.ResultMetadataType r6 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL     // Catch: com.google.zxing.ReaderException -> L86
            r5.putMetadata(r6, r3)     // Catch: com.google.zxing.ReaderException -> L86
        L63:
            boolean r3 = r4.hasStructuredAppend()     // Catch: com.google.zxing.ReaderException -> L86
            if (r3 == 0) goto L83
            com.google.zxing.ResultMetadataType r3 = com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_SEQUENCE     // Catch: com.google.zxing.ReaderException -> L86
            int r6 = r4.getStructuredAppendSequenceNumber()     // Catch: com.google.zxing.ReaderException -> L86
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: com.google.zxing.ReaderException -> L86
            r5.putMetadata(r3, r6)     // Catch: com.google.zxing.ReaderException -> L86
            com.google.zxing.ResultMetadataType r3 = com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_PARITY     // Catch: com.google.zxing.ReaderException -> L86
            int r4 = r4.getStructuredAppendParity()     // Catch: com.google.zxing.ReaderException -> L86
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: com.google.zxing.ReaderException -> L86
            r5.putMetadata(r3, r4)     // Catch: com.google.zxing.ReaderException -> L86
        L83:
            r0.add(r5)     // Catch: com.google.zxing.ReaderException -> L86
        L86:
            int r2 = r2 + 1
            goto L19
        L89:
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto L92
            com.google.zxing.Result[] r10 = com.google.zxing.multi.qrcode.QRCodeMultiReader.EMPTY_RESULT_ARRAY
            return r10
        L92:
            java.util.List r10 = processStructuredAppend(r0)
            int r11 = r10.size()
            com.google.zxing.Result[] r11 = new com.google.zxing.Result[r11]
            java.lang.Object[] r10 = r10.toArray(r11)
            com.google.zxing.Result[] r10 = (com.google.zxing.Result[]) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.decodeMultiple(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<com.google.zxing.Result> processStructuredAppend(java.util.List<com.google.zxing.Result> r11) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.processStructuredAppend(java.util.List):java.util.List");
    }

    private static final class SAComparator implements Comparator<Result>, Serializable {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private SAComparator() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.SAComparator.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ SAComparator(com.google.zxing.multi.qrcode.QRCodeMultiReader.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.SAComparator.<init>(com.google.zxing.multi.qrcode.QRCodeMultiReader$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.google.zxing.Result r2, com.google.zxing.Result r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.Result r2 = (com.google.zxing.Result) r2
                com.google.zxing.Result r3 = (com.google.zxing.Result) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.SAComparator.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(com.google.zxing.Result r2, com.google.zxing.Result r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map r2 = r2.getResultMetadata()
                com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_SEQUENCE
                java.lang.Object r2 = r2.get(r0)
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r2 = r2.intValue()
                java.util.Map r3 = r3.getResultMetadata()
                com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_SEQUENCE
                java.lang.Object r3 = r3.get(r0)
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                if (r2 >= r3) goto L29
                r2 = -1
                return r2
            L29:
                if (r2 <= r3) goto L2d
                r2 = 1
                return r2
            L2d:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.QRCodeMultiReader.SAComparator.compare2(com.google.zxing.Result, com.google.zxing.Result):int");
        }
    }
}
