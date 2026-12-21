package com.google.zxing.multi;

import com.google.zxing.Reader;

/* JADX INFO: loaded from: classes2.dex */
public final class GenericMultipleBarcodeReader implements MultipleBarcodeReader {
    private static final int MAX_DEPTH = 4;
    private static final int MIN_DIMENSION_TO_RECUR = 100;
    private final Reader delegate;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GenericMultipleBarcodeReader(com.google.zxing.Reader r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.delegate = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.GenericMultipleBarcodeReader.<init>(com.google.zxing.Reader):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.GenericMultipleBarcodeReader.decodeMultiple(com.google.zxing.BinaryBitmap):com.google.zxing.Result[]");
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
    public com.google.zxing.Result[] decodeMultiple(com.google.zxing.BinaryBitmap r9, java.util.Map<com.google.zxing.DecodeHintType, ?> r10) throws com.google.zxing.NotFoundException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r5 = 0
            r6 = 0
            r4 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r7
            r0.doDecodeMultiple(r1, r2, r3, r4, r5, r6)
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L27
            int r9 = r7.size()
            com.google.zxing.Result[] r9 = new com.google.zxing.Result[r9]
            java.lang.Object[] r9 = r7.toArray(r9)
            com.google.zxing.Result[] r9 = (com.google.zxing.Result[]) r9
            return r9
        L27:
            com.google.zxing.NotFoundException r9 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.GenericMultipleBarcodeReader.decodeMultiple(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void doDecodeMultiple(com.google.zxing.BinaryBitmap r21, java.util.Map<com.google.zxing.DecodeHintType, ?> r22, java.util.List<com.google.zxing.Result> r23, int r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.GenericMultipleBarcodeReader.doDecodeMultiple(com.google.zxing.BinaryBitmap, java.util.Map, java.util.List, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.Result translateResultPoints(com.google.zxing.Result r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.ResultPoint[] r0 = r7.getResultPoints()
            if (r0 != 0) goto Lc
            return r7
        Lc:
            int r1 = r0.length
            com.google.zxing.ResultPoint[] r1 = new com.google.zxing.ResultPoint[r1]
            r2 = 0
        L10:
            int r3 = r0.length
            if (r2 >= r3) goto L2d
            r3 = r0[r2]
            if (r3 == 0) goto L2a
            com.google.zxing.ResultPoint r4 = new com.google.zxing.ResultPoint
            float r5 = r3.getX()
            float r6 = (float) r8
            float r5 = r5 + r6
            float r3 = r3.getY()
            float r6 = (float) r9
            float r3 = r3 + r6
            r4.<init>(r5, r3)
            r1[r2] = r4
        L2a:
            int r2 = r2 + 1
            goto L10
        L2d:
            com.google.zxing.Result r8 = new com.google.zxing.Result
            java.lang.String r9 = r7.getText()
            byte[] r0 = r7.getRawBytes()
            com.google.zxing.BarcodeFormat r2 = r7.getBarcodeFormat()
            r8.<init>(r9, r0, r1, r2)
            java.util.Map r7 = r7.getResultMetadata()
            r8.putAllMetadata(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.GenericMultipleBarcodeReader.translateResultPoints(com.google.zxing.Result, int, int):com.google.zxing.Result");
    }
}
