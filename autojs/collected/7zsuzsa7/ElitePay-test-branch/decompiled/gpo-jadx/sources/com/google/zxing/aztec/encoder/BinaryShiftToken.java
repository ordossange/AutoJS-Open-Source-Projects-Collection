package com.google.zxing.aztec.encoder;

/* JADX INFO: loaded from: classes.dex */
final class BinaryShiftToken extends Token {
    private final short binaryShiftByteCount;
    private final short binaryShiftStart;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BinaryShiftToken(com.google.zxing.aztec.encoder.Token r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            short r2 = (short) r3
            r1.binaryShiftStart = r2
            short r2 = (short) r4
            r1.binaryShiftByteCount = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.BinaryShiftToken.<init>(com.google.zxing.aztec.encoder.Token, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.aztec.encoder.Token
    public void appendTo(com.google.zxing.common.BitArray r6, byte[] r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            short r1 = r5.binaryShiftByteCount
            if (r0 >= r1) goto L40
            r2 = 62
            r3 = 31
            if (r0 == 0) goto L14
            if (r0 != r3) goto L33
            if (r1 > r2) goto L33
        L14:
            r1 = 5
            r6.appendBits(r3, r1)
            short r4 = r5.binaryShiftByteCount
            if (r4 <= r2) goto L24
            int r4 = r4 + (-31)
            r1 = 16
            r6.appendBits(r4, r1)
            goto L33
        L24:
            if (r0 != 0) goto L2e
            int r2 = java.lang.Math.min(r4, r3)
            r6.appendBits(r2, r1)
            goto L33
        L2e:
            int r4 = r4 + (-31)
            r6.appendBits(r4, r1)
        L33:
            short r1 = r5.binaryShiftStart
            int r1 = r1 + r0
            r1 = r7[r1]
            r2 = 8
            r6.appendBits(r1, r2)
            int r0 = r0 + 1
            goto L6
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.BinaryShiftToken.appendTo(com.google.zxing.common.BitArray, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<"
            r0.<init>(r1)
            short r1 = r3.binaryShiftStart
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "::"
            java.lang.StringBuilder r0 = r0.append(r1)
            short r1 = r3.binaryShiftStart
            short r2 = r3.binaryShiftByteCount
            int r1 = r1 + r2
            int r1 = r1 + (-1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 62
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.BinaryShiftToken.toString():java.lang.String");
    }
}
