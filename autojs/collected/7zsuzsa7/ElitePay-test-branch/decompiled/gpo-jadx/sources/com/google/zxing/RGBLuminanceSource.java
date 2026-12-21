package com.google.zxing;

/* JADX INFO: loaded from: classes.dex */
public final class RGBLuminanceSource extends LuminanceSource {
    private final int dataHeight;
    private final int dataWidth;
    private final int left;
    private final byte[] luminances;
    private final int top;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.LuminanceSource
    public boolean isCropSupported() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.RGBLuminanceSource.isCropSupported():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RGBLuminanceSource(int r10, int r11, int[] r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.<init>(r10, r11)
            r9.dataWidth = r10
            r9.dataHeight = r11
            r0 = 0
            r9.left = r0
            r9.top = r0
            int r1 = r10 * r11
            byte[] r1 = new byte[r1]
            r9.luminances = r1
            r1 = r0
        L18:
            if (r1 >= r11) goto L48
            int r2 = r1 * r10
            r3 = r0
        L1d:
            if (r3 >= r10) goto L45
            int r4 = r2 + r3
            r5 = r12[r4]
            int r6 = r5 >> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r7 = r5 >> 8
            r7 = r7 & 255(0xff, float:3.57E-43)
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r6 != r7) goto L37
            if (r7 != r5) goto L37
            byte[] r5 = r9.luminances
            byte r6 = (byte) r6
            r5[r4] = r6
            goto L42
        L37:
            byte[] r8 = r9.luminances
            int r7 = r7 * 2
            int r6 = r6 + r7
            int r6 = r6 + r5
            int r6 = r6 / 4
            byte r5 = (byte) r6
            r8[r4] = r5
        L42:
            int r3 = r3 + 1
            goto L1d
        L45:
            int r1 = r1 + 1
            goto L18
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.RGBLuminanceSource.<init>(int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private RGBLuminanceSource(byte[] r2, int r3, int r4, int r5, int r6, int r7, int r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r7, r8)
            int r7 = r7 + r5
            if (r7 > r3) goto L19
            int r8 = r8 + r6
            if (r8 > r4) goto L19
            r1.luminances = r2
            r1.dataWidth = r3
            r1.dataHeight = r4
            r1.left = r5
            r1.top = r6
            return
        L19:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Crop rectangle does not fit within image data."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.RGBLuminanceSource.<init>(byte[], int, int, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.LuminanceSource
    public byte[] getRow(int r4, byte[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 < 0) goto L28
            int r0 = r3.getHeight()
            if (r4 >= r0) goto L28
            int r0 = r3.getWidth()
            if (r5 == 0) goto L16
            int r1 = r5.length
            if (r1 >= r0) goto L18
        L16:
            byte[] r5 = new byte[r0]
        L18:
            int r1 = r3.top
            int r4 = r4 + r1
            int r1 = r3.dataWidth
            int r4 = r4 * r1
            int r1 = r3.left
            int r4 = r4 + r1
            byte[] r1 = r3.luminances
            r2 = 0
            java.lang.System.arraycopy(r1, r4, r5, r2, r0)
            return r5
        L28:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Requested row is outside the image: "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.RGBLuminanceSource.getRow(int, byte[]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.LuminanceSource
    public byte[] getMatrix() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getWidth()
            int r1 = r7.getHeight()
            int r2 = r7.dataWidth
            if (r0 != r2) goto L18
            int r3 = r7.dataHeight
            if (r1 != r3) goto L18
            byte[] r0 = r7.luminances
            return r0
        L18:
            int r3 = r0 * r1
            byte[] r4 = new byte[r3]
            int r5 = r7.top
            int r5 = r5 * r2
            int r6 = r7.left
            int r5 = r5 + r6
            r6 = 0
            if (r0 != r2) goto L2b
            byte[] r0 = r7.luminances
            java.lang.System.arraycopy(r0, r5, r4, r6, r3)
            return r4
        L2b:
            byte[] r2 = r7.luminances
        L2d:
            if (r6 >= r1) goto L3a
            int r3 = r6 * r0
            java.lang.System.arraycopy(r2, r5, r4, r3, r0)
            int r3 = r7.dataWidth
            int r5 = r5 + r3
            int r6 = r6 + 1
            goto L2d
        L3a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.RGBLuminanceSource.getMatrix():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.LuminanceSource
    public com.google.zxing.LuminanceSource crop(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.RGBLuminanceSource r8 = new com.google.zxing.RGBLuminanceSource
            byte[] r1 = r9.luminances
            int r2 = r9.dataWidth
            int r3 = r9.dataHeight
            int r0 = r9.left
            int r4 = r0 + r10
            int r10 = r9.top
            int r5 = r10 + r11
            r0 = r8
            r6 = r12
            r7 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.RGBLuminanceSource.crop(int, int, int, int):com.google.zxing.LuminanceSource");
    }
}
