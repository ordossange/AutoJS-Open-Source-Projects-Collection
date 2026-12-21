package vUK9P3.rjO3K1.nSvS64.dTapl3;

/* JADX INFO: loaded from: classes2.dex */
final class k74Vk4 {
    private static final int[][] FORMAT_INFO_DECODE_LOOKUP;
    private static final int FORMAT_INFO_MASK_QR = 21522;
    private final byte dataMask;
    private final aIQFl4 errorCorrectionLevel;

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
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private k74Vk4(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            int r0 = r2 >> 3
            r0 = r0 & 3
            vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4.forBits(r0)
            r1.errorCorrectionLevel = r0
            r2 = r2 & 7
            byte r2 = (byte) r2
            r1.dataMask = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 decodeFormatInformation(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r0 = doDecodeFormatInformation(r1, r2)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            r1 = r1 ^ 21522(0x5412, float:3.0159E-41)
            r2 = r2 ^ 21522(0x5412, float:3.0159E-41)
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r1 = doDecodeFormatInformation(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.decodeFormatInformation(int, int):vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 doDecodeFormatInformation(int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[][] r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.FORMAT_INFO_DECODE_LOOKUP
            int r1 = r0.length
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            if (r4 < r1) goto L1b
            r10 = 3
            if (r2 > r10) goto L19
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r10 = new vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4
            r10.<init>(r5)
            return r10
        L19:
            r10 = 0
            return r10
        L1b:
            r6 = r0[r4]
            r7 = r6[r3]
            r8 = 1
            if (r7 == r10) goto L3d
            if (r7 != r11) goto L25
            goto L3d
        L25:
            int r9 = numBitsDiffering(r10, r7)
            if (r9 >= r2) goto L2e
            r5 = r6[r8]
            r2 = r9
        L2e:
            if (r10 == r11) goto L3a
            int r7 = numBitsDiffering(r11, r7)
            if (r7 >= r2) goto L3a
            r2 = r6[r8]
            r5 = r2
            r2 = r7
        L3a:
            int r4 = r4 + 1
            goto Le
        L3d:
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r10 = new vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4
            r11 = r6[r8]
            r10.<init>(r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.doDecodeFormatInformation(int, int):vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int numBitsDiffering(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r1 ^ r2
            int r1 = java.lang.Integer.bitCount(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.numBitsDiffering(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r4 = (vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4) r4
            vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r0 = r3.errorCorrectionLevel
            vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r2 = r4.errorCorrectionLevel
            if (r0 != r2) goto L1b
            byte r0 = r3.dataMask
            byte r4 = r4.dataMask
            if (r0 != r4) goto L1b
            r4 = 1
            return r4
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte getDataMask() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte r0 = r1.dataMask
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.getDataMask():byte");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 getErrorCorrectionLevel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r0 = r1.errorCorrectionLevel
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.getErrorCorrectionLevel():vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r0 = r2.errorCorrectionLevel
            int r0 = r0.ordinal()
            int r0 = r0 << 3
            byte r1 = r2.dataMask
            r0 = r0 | r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.hashCode():int");
    }
}
