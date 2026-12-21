package com.google.zxing.aztec.encoder;

/* JADX INFO: loaded from: classes.dex */
public final class HighLevelEncoder {
    private static final int[][] CHAR_MAP;
    static final int[][] LATCH_TABLE;
    static final int MODE_DIGIT = 2;
    static final int MODE_LOWER = 1;
    static final int MODE_MIXED = 3;
    static final String[] MODE_NAMES;
    static final int MODE_PUNCT = 4;
    static final int MODE_UPPER = 0;
    static final int[][] SHIFT_TABLE;
    private final byte[] text;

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
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HighLevelEncoder(byte[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.text = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.<init>(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.BitArray encode() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.encoder.State r0 = com.google.zxing.aztec.encoder.State.INITIAL_STATE
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r1
        Ld:
            byte[] r3 = r8.text
            int r4 = r3.length
            if (r2 >= r4) goto L51
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L1a
            r5 = r3[r4]
            goto L1b
        L1a:
            r5 = r1
        L1b:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L3d
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L39
            r6 = 46
            if (r3 == r6) goto L35
            r6 = 58
            if (r3 == r6) goto L31
        L2f:
            r3 = r1
            goto L42
        L31:
            if (r5 != r7) goto L2f
            r3 = 5
            goto L42
        L35:
            if (r5 != r7) goto L2f
            r3 = 3
            goto L42
        L39:
            if (r5 != r7) goto L2f
            r3 = 4
            goto L42
        L3d:
            r3 = 10
            if (r5 != r3) goto L2f
            r3 = 2
        L42:
            if (r3 <= 0) goto L4a
            java.util.Collection r0 = updateStateListForPair(r0, r2, r3)
            r2 = r4
            goto L4e
        L4a:
            java.util.Collection r0 = r8.updateStateListForChar(r0, r2)
        L4e:
            int r2 = r2 + 1
            goto Ld
        L51:
            com.google.zxing.aztec.encoder.HighLevelEncoder$1 r1 = new com.google.zxing.aztec.encoder.HighLevelEncoder$1
            r1.<init>(r8)
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            com.google.zxing.aztec.encoder.State r0 = (com.google.zxing.aztec.encoder.State) r0
            byte[] r1 = r8.text
            com.google.zxing.common.BitArray r0 = r0.toBitArray(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.encode():com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.Collection<com.google.zxing.aztec.encoder.State> updateStateListForChar(java.lang.Iterable<com.google.zxing.aztec.encoder.State> r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Le:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r3.next()
            com.google.zxing.aztec.encoder.State r1 = (com.google.zxing.aztec.encoder.State) r1
            r2.updateStateForChar(r1, r4, r0)
            goto Le
        L1e:
            java.util.Collection r3 = simplifyStates(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.updateStateListForChar(java.lang.Iterable, int):java.util.Collection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateStateForChar(com.google.zxing.aztec.encoder.State r8, int r9, java.util.Collection<com.google.zxing.aztec.encoder.State> r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r7.text
            r0 = r0[r9]
            r0 = r0 & 255(0xff, float:3.57E-43)
            char r0 = (char) r0
            int[][] r1 = com.google.zxing.aztec.encoder.HighLevelEncoder.CHAR_MAP
            int r2 = r8.getMode()
            r1 = r1[r2]
            r1 = r1[r0]
            r2 = 0
            if (r1 <= 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = r2
        L1c:
            r3 = 0
        L1d:
            r4 = 4
            if (r2 > r4) goto L58
            int[][] r4 = com.google.zxing.aztec.encoder.HighLevelEncoder.CHAR_MAP
            r4 = r4[r2]
            r4 = r4[r0]
            if (r4 <= 0) goto L55
            if (r3 != 0) goto L2e
            com.google.zxing.aztec.encoder.State r3 = r8.endBinaryShift(r9)
        L2e:
            if (r1 == 0) goto L39
            int r5 = r8.getMode()
            if (r2 == r5) goto L39
            r5 = 2
            if (r2 != r5) goto L40
        L39:
            com.google.zxing.aztec.encoder.State r5 = r3.latchAndAppend(r2, r4)
            r10.add(r5)
        L40:
            if (r1 != 0) goto L55
            int[][] r5 = com.google.zxing.aztec.encoder.HighLevelEncoder.SHIFT_TABLE
            int r6 = r8.getMode()
            r5 = r5[r6]
            r5 = r5[r2]
            if (r5 < 0) goto L55
            com.google.zxing.aztec.encoder.State r4 = r3.shiftAndAppend(r2, r4)
            r10.add(r4)
        L55:
            int r2 = r2 + 1
            goto L1d
        L58:
            int r1 = r8.getBinaryShiftByteCount()
            if (r1 > 0) goto L6a
            int[][] r1 = com.google.zxing.aztec.encoder.HighLevelEncoder.CHAR_MAP
            int r2 = r8.getMode()
            r1 = r1[r2]
            r0 = r1[r0]
            if (r0 != 0) goto L71
        L6a:
            com.google.zxing.aztec.encoder.State r8 = r8.addBinaryShiftChar(r9)
            r10.add(r8)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.updateStateForChar(com.google.zxing.aztec.encoder.State, int, java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Collection<com.google.zxing.aztec.encoder.State> updateStateListForPair(java.lang.Iterable<com.google.zxing.aztec.encoder.State> r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r2.next()
            com.google.zxing.aztec.encoder.State r1 = (com.google.zxing.aztec.encoder.State) r1
            updateStateForPair(r1, r3, r4, r0)
            goto Le
        L1e:
            java.util.Collection r2 = simplifyStates(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.updateStateListForPair(java.lang.Iterable, int, int):java.util.Collection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void updateStateForPair(com.google.zxing.aztec.encoder.State r4, int r5, int r6, java.util.Collection<com.google.zxing.aztec.encoder.State> r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.encoder.State r0 = r4.endBinaryShift(r5)
            r1 = 4
            com.google.zxing.aztec.encoder.State r2 = r0.latchAndAppend(r1, r6)
            r7.add(r2)
            int r2 = r4.getMode()
            if (r2 == r1) goto L1e
            com.google.zxing.aztec.encoder.State r2 = r0.shiftAndAppend(r1, r6)
            r7.add(r2)
        L1e:
            r2 = 3
            r3 = 1
            if (r6 == r2) goto L24
            if (r6 != r1) goto L32
        L24:
            int r6 = 16 - r6
            r1 = 2
            com.google.zxing.aztec.encoder.State r6 = r0.latchAndAppend(r1, r6)
            com.google.zxing.aztec.encoder.State r6 = r6.latchAndAppend(r1, r3)
            r7.add(r6)
        L32:
            int r6 = r4.getBinaryShiftByteCount()
            if (r6 <= 0) goto L44
            com.google.zxing.aztec.encoder.State r4 = r4.addBinaryShiftChar(r5)
            int r5 = r5 + r3
            com.google.zxing.aztec.encoder.State r4 = r4.addBinaryShiftChar(r5)
            r7.add(r4)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.updateStateForPair(com.google.zxing.aztec.encoder.State, int, int, java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Collection<com.google.zxing.aztec.encoder.State> simplifyStates(java.lang.Iterable<com.google.zxing.aztec.encoder.State> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        Le:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r5.next()
            com.google.zxing.aztec.encoder.State r1 = (com.google.zxing.aztec.encoder.State) r1
            java.util.Iterator r2 = r0.iterator()
        L1e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r2.next()
            com.google.zxing.aztec.encoder.State r3 = (com.google.zxing.aztec.encoder.State) r3
            boolean r4 = r3.isBetterThanOrEqualTo(r1)
            if (r4 == 0) goto L31
            goto Le
        L31:
            boolean r3 = r1.isBetterThanOrEqualTo(r3)
            if (r3 == 0) goto L1e
            r2.remove()
            goto L1e
        L3b:
            r0.add(r1)
            goto Le
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.HighLevelEncoder.simplifyStates(java.lang.Iterable):java.util.Collection");
    }
}
