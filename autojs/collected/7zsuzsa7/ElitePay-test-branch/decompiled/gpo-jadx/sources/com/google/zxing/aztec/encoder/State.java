package com.google.zxing.aztec.encoder;

/* JADX INFO: loaded from: classes.dex */
final class State {
    static final State INITIAL_STATE;
    private final int binaryShiftByteCount;
    private final int bitCount;
    private final int mode;
    private final Token token;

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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.encoder.State r0 = new com.google.zxing.aztec.encoder.State
            com.google.zxing.aztec.encoder.Token r1 = com.google.zxing.aztec.encoder.Token.EMPTY
            r2 = 0
            r0.<init>(r1, r2, r2, r2)
            com.google.zxing.aztec.encoder.State.INITIAL_STATE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private State(com.google.zxing.aztec.encoder.Token r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.token = r2
            r1.mode = r3
            r1.binaryShiftByteCount = r4
            r1.bitCount = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.<init>(com.google.zxing.aztec.encoder.Token, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getMode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mode
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.getMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.aztec.encoder.Token getToken() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.encoder.Token r0 = r1.token
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.getToken():com.google.zxing.aztec.encoder.Token");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getBinaryShiftByteCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.binaryShiftByteCount
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.getBinaryShiftByteCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getBitCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.bitCount
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.getBitCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.aztec.encoder.State latchAndAppend(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.bitCount
            com.google.zxing.aztec.encoder.Token r1 = r4.token
            int r2 = r4.mode
            if (r5 == r2) goto L20
            int[][] r2 = com.google.zxing.aztec.encoder.HighLevelEncoder.LATCH_TABLE
            int r3 = r4.mode
            r2 = r2[r3]
            r2 = r2[r5]
            r3 = 65535(0xffff, float:9.1834E-41)
            r3 = r3 & r2
            int r2 = r2 >> 16
            com.google.zxing.aztec.encoder.Token r1 = r1.add(r3, r2)
            int r0 = r0 + r2
        L20:
            r2 = 2
            if (r5 != r2) goto L25
            r2 = 4
            goto L26
        L25:
            r2 = 5
        L26:
            com.google.zxing.aztec.encoder.Token r6 = r1.add(r6, r2)
            com.google.zxing.aztec.encoder.State r1 = new com.google.zxing.aztec.encoder.State
            r3 = 0
            int r0 = r0 + r2
            r1.<init>(r6, r5, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.latchAndAppend(int, int):com.google.zxing.aztec.encoder.State");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.aztec.encoder.State shiftAndAppend(int r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.encoder.Token r0 = r5.token
            int r1 = r5.mode
            r2 = 2
            r3 = 5
            if (r1 != r2) goto Lf
            r1 = 4
            goto L10
        Lf:
            r1 = r3
        L10:
            int[][] r2 = com.google.zxing.aztec.encoder.HighLevelEncoder.SHIFT_TABLE
            int r4 = r5.mode
            r2 = r2[r4]
            r6 = r2[r6]
            com.google.zxing.aztec.encoder.Token r6 = r0.add(r6, r1)
            com.google.zxing.aztec.encoder.Token r6 = r6.add(r7, r3)
            com.google.zxing.aztec.encoder.State r7 = new com.google.zxing.aztec.encoder.State
            int r0 = r5.mode
            int r2 = r5.bitCount
            int r2 = r2 + r1
            int r2 = r2 + r3
            r1 = 0
            r7.<init>(r6, r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.shiftAndAppend(int, int):com.google.zxing.aztec.encoder.State");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.aztec.encoder.State addBinaryShiftChar(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.encoder.Token r0 = r6.token
            int r1 = r6.mode
            int r2 = r6.bitCount
            r3 = 4
            if (r1 == r3) goto L11
            r3 = 2
            if (r1 != r3) goto L24
        L11:
            int[][] r3 = com.google.zxing.aztec.encoder.HighLevelEncoder.LATCH_TABLE
            r1 = r3[r1]
            r3 = 0
            r1 = r1[r3]
            r4 = 65535(0xffff, float:9.1834E-41)
            r4 = r4 & r1
            int r1 = r1 >> 16
            com.google.zxing.aztec.encoder.Token r0 = r0.add(r4, r1)
            int r2 = r2 + r1
            r1 = r3
        L24:
            int r3 = r6.binaryShiftByteCount
            if (r3 == 0) goto L37
            r4 = 31
            if (r3 != r4) goto L2d
            goto L37
        L2d:
            r4 = 62
            if (r3 != r4) goto L34
            r4 = 9
            goto L39
        L34:
            r4 = 8
            goto L39
        L37:
            r4 = 18
        L39:
            com.google.zxing.aztec.encoder.State r5 = new com.google.zxing.aztec.encoder.State
            int r3 = r3 + 1
            int r2 = r2 + r4
            r5.<init>(r0, r1, r3, r2)
            int r0 = r5.binaryShiftByteCount
            r1 = 2078(0x81e, float:2.912E-42)
            if (r0 != r1) goto L4d
            int r7 = r7 + 1
            com.google.zxing.aztec.encoder.State r5 = r5.endBinaryShift(r7)
        L4d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.addBinaryShiftChar(int):com.google.zxing.aztec.encoder.State");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.aztec.encoder.State endBinaryShift(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.binaryShiftByteCount
            if (r0 != 0) goto La
            return r4
        La:
            com.google.zxing.aztec.encoder.Token r1 = r4.token
            int r5 = r5 - r0
            com.google.zxing.aztec.encoder.Token r5 = r1.addBinaryShift(r5, r0)
            com.google.zxing.aztec.encoder.State r0 = new com.google.zxing.aztec.encoder.State
            int r1 = r4.mode
            r2 = 0
            int r3 = r4.bitCount
            r0.<init>(r5, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.endBinaryShift(int):com.google.zxing.aztec.encoder.State");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isBetterThanOrEqualTo(com.google.zxing.aztec.encoder.State r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.bitCount
            int[][] r1 = com.google.zxing.aztec.encoder.HighLevelEncoder.LATCH_TABLE
            int r2 = r3.mode
            r1 = r1[r2]
            int r2 = r4.mode
            r1 = r1[r2]
            int r1 = r1 >> 16
            int r0 = r0 + r1
            int r1 = r4.binaryShiftByteCount
            if (r1 <= 0) goto L20
            int r2 = r3.binaryShiftByteCount
            if (r2 == 0) goto L1e
            if (r2 <= r1) goto L20
        L1e:
            int r0 = r0 + 10
        L20:
            int r4 = r4.bitCount
            if (r0 > r4) goto L26
            r4 = 1
            goto L27
        L26:
            r4 = 0
        L27:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.isBetterThanOrEqualTo(com.google.zxing.aztec.encoder.State):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.common.BitArray toBitArray(byte[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            int r1 = r4.length
            com.google.zxing.aztec.encoder.State r1 = r3.endBinaryShift(r1)
            com.google.zxing.aztec.encoder.Token r1 = r1.token
        L11:
            if (r1 == 0) goto L1b
            r0.addFirst(r1)
            com.google.zxing.aztec.encoder.Token r1 = r1.getPrevious()
            goto L11
        L1b:
            com.google.zxing.common.BitArray r1 = new com.google.zxing.common.BitArray
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r0.next()
            com.google.zxing.aztec.encoder.Token r2 = (com.google.zxing.aztec.encoder.Token) r2
            r2.appendTo(r1, r4)
            goto L24
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.toBitArray(byte[]):com.google.zxing.common.BitArray");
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
            java.lang.String[] r0 = com.google.zxing.aztec.encoder.HighLevelEncoder.MODE_NAMES
            int r1 = r3.mode
            r0 = r0[r1]
            int r1 = r3.bitCount
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r3.binaryShiftByteCount
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "%s bits=%d bytes=%d"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.State.toString():java.lang.String");
    }
}
