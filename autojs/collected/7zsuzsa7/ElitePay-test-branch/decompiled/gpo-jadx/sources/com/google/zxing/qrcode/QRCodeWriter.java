package com.google.zxing.qrcode;

import com.google.zxing.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class QRCodeWriter implements Writer {
    private static final int QUIET_ZONE_SIZE = 4;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public QRCodeWriter() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeWriter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r7, com.google.zxing.BarcodeFormat r8, int r9, int r10) throws com.google.zxing.WriterException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            com.google.zxing.common.BitMatrix r7 = r0.encode(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r3, com.google.zxing.BarcodeFormat r4, int r5, int r6, java.util.Map<com.google.zxing.EncodeHintType, ?> r7) throws com.google.zxing.WriterException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L6e
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.QR_CODE
            if (r4 != r0) goto L59
            if (r5 < 0) goto L3a
            if (r6 < 0) goto L3a
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r4 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.L
            r0 = 4
            if (r7 == 0) goto L31
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            java.lang.Object r1 = r7.get(r1)
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r1 = (com.google.zxing.qrcode.decoder.ErrorCorrectionLevel) r1
            if (r1 == 0) goto L23
            r4 = r1
        L23:
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.MARGIN
            java.lang.Object r1 = r7.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L31
            int r0 = r1.intValue()
        L31:
            com.google.zxing.qrcode.encoder.QRCode r3 = com.google.zxing.qrcode.encoder.Encoder.encode(r3, r4, r7)
            com.google.zxing.common.BitMatrix r3 = renderResult(r3, r5, r6, r0)
            return r3
        L3a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Requested dimensions are too small: "
            r4.<init>(r7)
            java.lang.StringBuilder r4 = r4.append(r5)
            r5 = 120(0x78, float:1.68E-43)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L59:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Can only encode QR_CODE, but got "
            r5.<init>(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L6e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Found empty contents"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix renderResult(com.google.zxing.qrcode.encoder.QRCode r9, int r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.encoder.ByteMatrix r9 = r9.getMatrix()
            if (r9 == 0) goto L54
            int r0 = r9.getWidth()
            int r1 = r9.getHeight()
            int r12 = r12 * 2
            int r2 = r0 + r12
            int r12 = r12 + r1
            int r10 = java.lang.Math.max(r10, r2)
            int r11 = java.lang.Math.max(r11, r12)
            int r2 = r10 / r2
            int r12 = r11 / r12
            int r12 = java.lang.Math.min(r2, r12)
            int r2 = r0 * r12
            int r2 = r10 - r2
            int r2 = r2 / 2
            int r3 = r1 * r12
            int r3 = r11 - r3
            int r3 = r3 / 2
            com.google.zxing.common.BitMatrix r4 = new com.google.zxing.common.BitMatrix
            r4.<init>(r10, r11)
            r10 = 0
            r11 = r10
        L3b:
            if (r11 >= r1) goto L53
            r5 = r10
            r6 = r2
        L3f:
            if (r5 >= r0) goto L4f
            byte r7 = r9.get(r5, r11)
            r8 = 1
            if (r7 != r8) goto L4b
            r4.setRegion(r6, r3, r12, r12)
        L4b:
            int r5 = r5 + 1
            int r6 = r6 + r12
            goto L3f
        L4f:
            int r11 = r11 + 1
            int r3 = r3 + r12
            goto L3b
        L53:
            return r4
        L54:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeWriter.renderResult(com.google.zxing.qrcode.encoder.QRCode, int, int, int):com.google.zxing.common.BitMatrix");
    }
}
