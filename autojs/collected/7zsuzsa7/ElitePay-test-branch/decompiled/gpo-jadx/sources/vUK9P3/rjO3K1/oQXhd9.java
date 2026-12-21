package vUK9P3.rjO3K1;

/* JADX INFO: loaded from: classes2.dex */
public final class oQXhd9 extends lOBlb2 {
    private static final int THUMBNAIL_SCALE_FACTOR = 2;
    private final int dataHeight;
    private final int dataWidth;
    private final int left;
    private final int top;
    private final byte[] yuvData;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public oQXhd9(byte[] r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r7, r8)
            int r0 = r5 + r7
            if (r0 > r3) goto L20
            int r0 = r6 + r8
            if (r0 > r4) goto L20
            r1.yuvData = r2
            r1.dataWidth = r3
            r1.dataHeight = r4
            r1.left = r5
            r1.top = r6
            if (r9 == 0) goto L1f
            r1.reverseHorizontal(r7, r8)
        L1f:
            return
        L20:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "nB6"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.<init>(byte[], int, int, int, int, int, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void reverseHorizontal(int r9, int r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r8.yuvData
            int r1 = r8.top
            int r2 = r8.dataWidth
            int r1 = r1 * r2
            int r2 = r8.left
            int r1 = r1 + r2
            r2 = 0
        L10:
            if (r2 < r10) goto L13
            return
        L13:
            int r3 = r9 / 2
            int r3 = r3 + r1
            int r4 = r1 + r9
            int r4 = r4 + (-1)
            r5 = r1
        L1b:
            if (r5 < r3) goto L23
            int r2 = r2 + 1
            int r3 = r8.dataWidth
            int r1 = r1 + r3
            goto L10
        L23:
            r6 = r0[r5]
            r7 = r0[r4]
            r0[r5] = r7
            r0[r4] = r6
            int r5 = r5 + 1
            int r4 = r4 + (-1)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.reverseHorizontal(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.lOBlb2
    public vUK9P3.rjO3K1.lOBlb2 crop(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.oQXhd9 r9 = new vUK9P3.rjO3K1.oQXhd9
            byte[] r1 = r10.yuvData
            int r2 = r10.dataWidth
            int r3 = r10.dataHeight
            int r0 = r10.left
            int r4 = r0 + r11
            int r11 = r10.top
            int r5 = r11 + r12
            r8 = 0
            r0 = r9
            r6 = r13
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.crop(int, int, int, int):vUK9P3.rjO3K1.lOBlb2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.lOBlb2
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
            byte[] r0 = r7.yuvData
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
            byte[] r0 = r7.yuvData
            java.lang.System.arraycopy(r0, r5, r4, r6, r3)
            return r4
        L2b:
            if (r6 < r1) goto L2e
            return r4
        L2e:
            int r2 = r6 * r0
            byte[] r3 = r7.yuvData
            java.lang.System.arraycopy(r3, r5, r4, r2, r0)
            int r2 = r7.dataWidth
            int r5 = r5 + r2
            int r6 = r6 + 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.getMatrix():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.lOBlb2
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
            byte[] r1 = r3.yuvData
            r2 = 0
            java.lang.System.arraycopy(r1, r4, r5, r2, r0)
            return r5
        L28:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "nB5"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.getRow(int, byte[]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getThumbnailHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getHeight()
            int r0 = r0 / 2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.getThumbnailHeight():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getThumbnailWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getWidth()
            int r0 = r0 / 2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.getThumbnailWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.lOBlb2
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.isCropSupported():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] renderThumbnail() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.getWidth()
            int r0 = r0 / 2
            int r1 = r12.getHeight()
            int r1 = r1 / 2
            int r2 = r0 * r1
            int[] r2 = new int[r2]
            byte[] r3 = r12.yuvData
            int r4 = r12.top
            int r5 = r12.dataWidth
            int r4 = r4 * r5
            int r5 = r12.left
            int r4 = r4 + r5
            r5 = 0
            r6 = r5
        L21:
            if (r6 < r1) goto L24
            return r2
        L24:
            int r7 = r6 * r0
            r8 = r5
        L27:
            if (r8 < r0) goto L31
            int r7 = r12.dataWidth
            int r7 = r7 * 2
            int r4 = r4 + r7
            int r6 = r6 + 1
            goto L21
        L31:
            int r9 = r8 * 2
            int r9 = r9 + r4
            r9 = r3[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r10 = r7 + r8
            r11 = 65793(0x10101, float:9.2196E-41)
            int r9 = r9 * r11
            r11 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r9 = r9 | r11
            r2[r10] = r9
            int r8 = r8 + 1
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.oQXhd9.renderThumbnail():int[]");
    }
}
