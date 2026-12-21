package com.google.zxing.multi;

import com.google.zxing.Reader;

/* JADX INFO: loaded from: classes2.dex */
public final class ByQuadrantReader implements Reader {
    private final Reader delegate;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ByQuadrantReader(com.google.zxing.Reader r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.ByQuadrantReader.<init>(com.google.zxing.Reader):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.ByQuadrantReader.decode(com.google.zxing.BinaryBitmap):com.google.zxing.Result");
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
            int r0 = r6.getWidth()
            int r1 = r6.getHeight()
            int r0 = r0 / 2
            int r1 = r1 / 2
            r2 = 0
            com.google.zxing.Reader r3 = r5.delegate     // Catch: com.google.zxing.NotFoundException -> L1d
            com.google.zxing.BinaryBitmap r4 = r6.crop(r2, r2, r0, r1)     // Catch: com.google.zxing.NotFoundException -> L1d
            com.google.zxing.Result r6 = r3.decode(r4, r7)     // Catch: com.google.zxing.NotFoundException -> L1d
            return r6
        L1d:
            com.google.zxing.Reader r3 = r5.delegate     // Catch: com.google.zxing.NotFoundException -> L2f
            com.google.zxing.BinaryBitmap r4 = r6.crop(r0, r2, r0, r1)     // Catch: com.google.zxing.NotFoundException -> L2f
            com.google.zxing.Result r3 = r3.decode(r4, r7)     // Catch: com.google.zxing.NotFoundException -> L2f
            com.google.zxing.ResultPoint[] r4 = r3.getResultPoints()     // Catch: com.google.zxing.NotFoundException -> L2f
            makeAbsolute(r4, r0, r2)     // Catch: com.google.zxing.NotFoundException -> L2f
            return r3
        L2f:
            com.google.zxing.Reader r3 = r5.delegate     // Catch: com.google.zxing.NotFoundException -> L41
            com.google.zxing.BinaryBitmap r4 = r6.crop(r2, r1, r0, r1)     // Catch: com.google.zxing.NotFoundException -> L41
            com.google.zxing.Result r3 = r3.decode(r4, r7)     // Catch: com.google.zxing.NotFoundException -> L41
            com.google.zxing.ResultPoint[] r4 = r3.getResultPoints()     // Catch: com.google.zxing.NotFoundException -> L41
            makeAbsolute(r4, r2, r1)     // Catch: com.google.zxing.NotFoundException -> L41
            return r3
        L41:
            com.google.zxing.Reader r2 = r5.delegate     // Catch: com.google.zxing.NotFoundException -> L53
            com.google.zxing.BinaryBitmap r3 = r6.crop(r0, r1, r0, r1)     // Catch: com.google.zxing.NotFoundException -> L53
            com.google.zxing.Result r2 = r2.decode(r3, r7)     // Catch: com.google.zxing.NotFoundException -> L53
            com.google.zxing.ResultPoint[] r3 = r2.getResultPoints()     // Catch: com.google.zxing.NotFoundException -> L53
            makeAbsolute(r3, r0, r1)     // Catch: com.google.zxing.NotFoundException -> L53
            return r2
        L53:
            int r2 = r0 / 2
            int r3 = r1 / 2
            com.google.zxing.BinaryBitmap r6 = r6.crop(r2, r3, r0, r1)
            com.google.zxing.Reader r0 = r5.delegate
            com.google.zxing.Result r6 = r0.decode(r6, r7)
            com.google.zxing.ResultPoint[] r7 = r6.getResultPoints()
            makeAbsolute(r7, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.ByQuadrantReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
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
    public void reset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.Reader r0 = r1.delegate
            r0.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.ByQuadrantReader.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void makeAbsolute(com.google.zxing.ResultPoint[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L23
            r0 = 0
        L8:
            int r1 = r5.length
            if (r0 >= r1) goto L23
            r1 = r5[r0]
            com.google.zxing.ResultPoint r2 = new com.google.zxing.ResultPoint
            float r3 = r1.getX()
            float r4 = (float) r6
            float r3 = r3 + r4
            float r1 = r1.getY()
            float r4 = (float) r7
            float r1 = r1 + r4
            r2.<init>(r3, r1)
            r5[r0] = r2
            int r0 = r0 + 1
            goto L8
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.ByQuadrantReader.makeAbsolute(com.google.zxing.ResultPoint[], int, int):void");
    }
}
