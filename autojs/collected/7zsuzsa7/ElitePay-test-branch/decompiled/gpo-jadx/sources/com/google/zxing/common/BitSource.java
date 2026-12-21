package com.google.zxing.common;

/* JADX INFO: loaded from: classes2.dex */
public final class BitSource {
    private int bitOffset;
    private int byteOffset;
    private final byte[] bytes;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitSource(byte[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.bytes = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitSource.<init>(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getBitOffset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.bitOffset
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitSource.getBitOffset():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getByteOffset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.byteOffset
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitSource.getByteOffset():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int readBits(int r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r11 < r0) goto L69
            r1 = 32
            if (r11 > r1) goto L69
            int r1 = r10.available()
            if (r11 > r1) goto L69
            int r1 = r10.bitOffset
            r2 = 0
            r3 = 255(0xff, float:3.57E-43)
            r4 = 8
            if (r1 <= 0) goto L3d
            int r5 = 8 - r1
            if (r11 >= r5) goto L21
            r6 = r11
            goto L22
        L21:
            r6 = r5
        L22:
            int r5 = r5 - r6
            int r7 = 8 - r6
            int r7 = r3 >> r7
            int r7 = r7 << r5
            byte[] r8 = r10.bytes
            int r9 = r10.byteOffset
            r8 = r8[r9]
            r7 = r7 & r8
            int r5 = r7 >> r5
            int r11 = r11 - r6
            int r1 = r1 + r6
            r10.bitOffset = r1
            if (r1 != r4) goto L3c
            r10.bitOffset = r2
            int r9 = r9 + r0
            r10.byteOffset = r9
        L3c:
            r2 = r5
        L3d:
            if (r11 <= 0) goto L68
        L3f:
            if (r11 < r4) goto L51
            int r1 = r2 << 8
            byte[] r2 = r10.bytes
            int r5 = r10.byteOffset
            r2 = r2[r5]
            r2 = r2 & r3
            r2 = r2 | r1
            int r5 = r5 + r0
            r10.byteOffset = r5
            int r11 = r11 + (-8)
            goto L3f
        L51:
            if (r11 <= 0) goto L68
            int r0 = 8 - r11
            int r1 = r3 >> r0
            int r1 = r1 << r0
            int r2 = r2 << r11
            byte[] r3 = r10.bytes
            int r4 = r10.byteOffset
            r3 = r3[r4]
            r1 = r1 & r3
            int r0 = r1 >> r0
            r2 = r2 | r0
            int r0 = r10.bitOffset
            int r0 = r0 + r11
            r10.bitOffset = r0
        L68:
            return r2
        L69:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r11 = java.lang.String.valueOf(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitSource.readBits(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int available() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r2.bytes
            int r0 = r0.length
            int r1 = r2.byteOffset
            int r0 = r0 - r1
            int r0 = r0 * 8
            int r1 = r2.bitOffset
            int r0 = r0 - r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitSource.available():int");
    }
}
