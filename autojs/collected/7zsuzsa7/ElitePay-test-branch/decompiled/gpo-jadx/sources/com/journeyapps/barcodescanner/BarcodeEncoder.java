package com.journeyapps.barcodescanner;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeEncoder {
    private static final int BLACK = -16777216;
    private static final int WHITE = -1;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BarcodeEncoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeEncoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Bitmap createBitmap(com.google.zxing.common.BitMatrix r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r6 = r10.getWidth()
            int r7 = r10.getHeight()
            int r0 = r6 * r7
            int[] r1 = new int[r0]
            r0 = 0
            r2 = r0
        L13:
            if (r2 >= r7) goto L2e
            int r3 = r2 * r6
            r4 = r0
        L18:
            if (r4 >= r6) goto L2b
            int r5 = r3 + r4
            boolean r8 = r10.get(r4, r2)
            if (r8 == 0) goto L25
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L26
        L25:
            r8 = -1
        L26:
            r1[r5] = r8
            int r4 = r4 + 1
            goto L18
        L2b:
            int r2 = r2 + 1
            goto L13
        L2e:
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r6, r7, r10)
            r4 = 0
            r5 = 0
            r2 = 0
            r0 = r10
            r3 = r6
            r0.setPixels(r1, r2, r3, r4, r5, r6, r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeEncoder.createBitmap(com.google.zxing.common.BitMatrix):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.BitMatrix encode(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5) throws com.google.zxing.WriterException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.MultiFormatWriter r0 = new com.google.zxing.MultiFormatWriter     // Catch: java.lang.Exception -> Lf com.google.zxing.WriterException -> L16
            r0.<init>()     // Catch: java.lang.Exception -> Lf com.google.zxing.WriterException -> L16
            com.google.zxing.common.BitMatrix r2 = r0.encode(r2, r3, r4, r5)     // Catch: java.lang.Exception -> Lf com.google.zxing.WriterException -> L16
            return r2
        Lf:
            r2 = move-exception
            com.google.zxing.WriterException r3 = new com.google.zxing.WriterException
            r3.<init>(r2)
            throw r3
        L16:
            r2 = move-exception
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeEncoder.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.BitMatrix encode(java.lang.String r7, com.google.zxing.BarcodeFormat r8, int r9, int r10, java.util.Map<com.google.zxing.EncodeHintType, ?> r11) throws com.google.zxing.WriterException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.MultiFormatWriter r0 = new com.google.zxing.MultiFormatWriter     // Catch: java.lang.Exception -> L14 com.google.zxing.WriterException -> L1b
            r0.<init>()     // Catch: java.lang.Exception -> L14 com.google.zxing.WriterException -> L1b
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            com.google.zxing.common.BitMatrix r7 = r0.encode(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L14 com.google.zxing.WriterException -> L1b
            return r7
        L14:
            r7 = move-exception
            com.google.zxing.WriterException r8 = new com.google.zxing.WriterException
            r8.<init>(r7)
            throw r8
        L1b:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeEncoder.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Bitmap encodeBitmap(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5) throws com.google.zxing.WriterException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r2 = r1.encode(r2, r3, r4, r5)
            android.graphics.Bitmap r2 = r1.createBitmap(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeEncoder.encodeBitmap(java.lang.String, com.google.zxing.BarcodeFormat, int, int):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Bitmap encodeBitmap(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5, java.util.Map<com.google.zxing.EncodeHintType, ?> r6) throws com.google.zxing.WriterException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r2 = r1.encode(r2, r3, r4, r5, r6)
            android.graphics.Bitmap r2 = r1.createBitmap(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeEncoder.encodeBitmap(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):android.graphics.Bitmap");
    }
}
