package vUK9P3.rjO3K1;

/* JADX INFO: loaded from: classes2.dex */
public final class muq6S9 extends lOBlb2 {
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
    public muq6S9(int r5, int r6, int[] r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5, r6)
            r4.dataWidth = r5
            r4.dataHeight = r6
            r0 = 0
            r4.left = r0
            r4.top = r0
            int r5 = r5 * r6
            byte[] r6 = new byte[r5]
            r4.luminances = r6
        L16:
            if (r0 < r5) goto L19
            return
        L19:
            r6 = r7[r0]
            int r1 = r6 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r6 >> 7
            r2 = r2 & 510(0x1fe, float:7.15E-43)
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte[] r3 = r4.luminances
            int r1 = r1 + r2
            int r1 = r1 + r6
            int r1 = r1 / 4
            byte r6 = (byte) r1
            r3[r0] = r6
            int r0 = r0 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.muq6S9.<init>(int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private muq6S9(byte[] r2, int r3, int r4, int r5, int r6, int r7, int r8) {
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
            java.lang.String r3 = "nBp"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.muq6S9.<init>(byte[], int, int, int, int, int, int):void");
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
    public vUK9P3.rjO3K1.lOBlb2 crop(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.muq6S9 r8 = new vUK9P3.rjO3K1.muq6S9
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.muq6S9.crop(int, int, int, int):vUK9P3.rjO3K1.lOBlb2");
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
            if (r6 < r1) goto L2e
            return r4
        L2e:
            int r2 = r6 * r0
            byte[] r3 = r7.luminances
            java.lang.System.arraycopy(r3, r5, r4, r2, r0)
            int r2 = r7.dataWidth
            int r5 = r5 + r2
            int r6 = r6 + 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.muq6S9.getMatrix():byte[]");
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
            byte[] r1 = r3.luminances
            r2 = 0
            java.lang.System.arraycopy(r1, r4, r5, r2, r0)
            return r5
        L28:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "nBy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.muq6S9.getRow(int, byte[]):byte[]");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.muq6S9.isCropSupported():boolean");
    }
}
