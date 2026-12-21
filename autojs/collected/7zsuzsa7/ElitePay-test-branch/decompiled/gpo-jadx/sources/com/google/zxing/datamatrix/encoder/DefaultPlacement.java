package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultPlacement {
    private final byte[] bits;
    private final CharSequence codewords;
    private final int numcols;
    private final int numrows;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultPlacement(java.lang.CharSequence r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.codewords = r2
            r1.numcols = r3
            r1.numrows = r4
            int r3 = r3 * r4
            byte[] r2 = new byte[r3]
            r1.bits = r2
            r3 = -1
            java.util.Arrays.fill(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.<init>(java.lang.CharSequence, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int getNumrows() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.numrows
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.getNumrows():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int getNumcols() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.numcols
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.getNumcols():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final byte[] getBits() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r1.bits
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.getBits():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean getBit(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r2.bits
            int r1 = r2.numcols
            int r4 = r4 * r1
            int r4 = r4 + r3
            r3 = r0[r4]
            r4 = 1
            if (r3 != r4) goto L11
            goto L12
        L11:
            r4 = 0
        L12:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.getBit(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void setBit(int r3, int r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r2.bits
            int r1 = r2.numcols
            int r4 = r4 * r1
            int r4 = r4 + r3
            r0[r4] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.setBit(int, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean hasBit(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r2.bits
            int r1 = r2.numcols
            int r4 = r4 * r1
            int r4 = r4 + r3
            r3 = r0[r4]
            if (r3 < 0) goto L11
            r3 = 1
            goto L12
        L11:
            r3 = 0
        L12:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.hasBit(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void place() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 4
            r2 = r0
            r3 = r1
        L9:
            int r4 = r8.numrows
            if (r3 != r4) goto L15
            if (r0 != 0) goto L15
            int r4 = r2 + 1
            r8.corner1(r2)
            r2 = r4
        L15:
            int r4 = r8.numrows
            r5 = 2
            int r4 = r4 - r5
            if (r3 != r4) goto L28
            if (r0 != 0) goto L28
            int r4 = r8.numcols
            int r4 = r4 % r1
            if (r4 == 0) goto L28
            int r4 = r2 + 1
            r8.corner2(r2)
            r2 = r4
        L28:
            int r4 = r8.numrows
            int r4 = r4 - r5
            if (r3 != r4) goto L3b
            if (r0 != 0) goto L3b
            int r4 = r8.numcols
            int r4 = r4 % 8
            if (r4 != r1) goto L3b
            int r4 = r2 + 1
            r8.corner3(r2)
            r2 = r4
        L3b:
            int r4 = r8.numrows
            int r4 = r4 + r1
            if (r3 != r4) goto L4e
            if (r0 != r5) goto L4e
            int r4 = r8.numcols
            int r4 = r4 % 8
            if (r4 != 0) goto L4e
            int r4 = r2 + 1
            r8.corner4(r2)
            r2 = r4
        L4e:
            int r4 = r8.numrows
            if (r3 >= r4) goto L60
            if (r0 < 0) goto L60
            boolean r4 = r8.hasBit(r0, r3)
            if (r4 != 0) goto L60
            int r4 = r2 + 1
            r8.utah(r3, r0, r2)
            r2 = r4
        L60:
            int r4 = r3 + (-2)
            int r6 = r0 + 2
            if (r4 < 0) goto L6e
            int r7 = r8.numcols
            if (r6 < r7) goto L6b
            goto L6e
        L6b:
            r3 = r4
            r0 = r6
            goto L4e
        L6e:
            int r3 = r3 + (-1)
            int r0 = r0 + 5
        L72:
            if (r3 < 0) goto L84
            int r4 = r8.numcols
            if (r0 >= r4) goto L84
            boolean r4 = r8.hasBit(r0, r3)
            if (r4 != 0) goto L84
            int r4 = r2 + 1
            r8.utah(r3, r0, r2)
            r2 = r4
        L84:
            int r4 = r3 + 2
            int r6 = r0 + (-2)
            int r7 = r8.numrows
            if (r4 >= r7) goto L92
            if (r6 >= 0) goto L8f
            goto L92
        L8f:
            r3 = r4
            r0 = r6
            goto L72
        L92:
            int r3 = r3 + 5
            int r0 = r0 + (-1)
            if (r3 < r7) goto L9
            int r4 = r8.numcols
            if (r0 < r4) goto L9
            r0 = 1
            int r4 = r4 - r0
            int r7 = r7 - r0
            boolean r1 = r8.hasBit(r4, r7)
            if (r1 != 0) goto Lb7
            int r1 = r8.numcols
            int r1 = r1 - r0
            int r2 = r8.numrows
            int r2 = r2 - r0
            r8.setBit(r1, r2, r0)
            int r1 = r8.numcols
            int r1 = r1 - r5
            int r2 = r8.numrows
            int r2 = r2 - r5
            r8.setBit(r1, r2, r0)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.place():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void module(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 >= 0) goto L11
            int r0 = r1.numrows
            int r2 = r2 + r0
            int r0 = r0 + 4
            int r0 = r0 % 8
            int r0 = 4 - r0
            int r3 = r3 + r0
        L11:
            if (r3 >= 0) goto L1d
            int r0 = r1.numcols
            int r3 = r3 + r0
            int r0 = r0 + 4
            int r0 = r0 % 8
            int r0 = 4 - r0
            int r2 = r2 + r0
        L1d:
            java.lang.CharSequence r0 = r1.codewords
            char r4 = r0.charAt(r4)
            int r5 = 8 - r5
            r0 = 1
            int r5 = r0 << r5
            r4 = r4 & r5
            if (r4 == 0) goto L2c
            goto L2d
        L2c:
            r0 = 0
        L2d:
            r1.setBit(r3, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.module(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void utah(int r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 + (-2)
            int r1 = r6 + (-2)
            r2 = 1
            r4.module(r0, r1, r7, r2)
            int r2 = r6 + (-1)
            r3 = 2
            r4.module(r0, r2, r7, r3)
            int r0 = r5 + (-1)
            r3 = 3
            r4.module(r0, r1, r7, r3)
            r3 = 4
            r4.module(r0, r2, r7, r3)
            r3 = 5
            r4.module(r0, r6, r7, r3)
            r0 = 6
            r4.module(r5, r1, r7, r0)
            r0 = 7
            r4.module(r5, r2, r7, r0)
            r0 = 8
            r4.module(r5, r6, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.utah(int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void corner1(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.numrows
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r6.module(r0, r2, r7, r1)
            int r0 = r6.numrows
            int r0 = r0 - r1
            r3 = 2
            r6.module(r0, r1, r7, r3)
            int r0 = r6.numrows
            int r0 = r0 - r1
            r4 = 3
            r6.module(r0, r3, r7, r4)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r5 = 4
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r5 = 5
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r2 = 6
            r6.module(r1, r0, r7, r2)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r2 = 7
            r6.module(r3, r0, r7, r2)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r1 = 8
            r6.module(r4, r0, r7, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.corner1(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void corner2(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.numrows
            r1 = 3
            int r0 = r0 - r1
            r2 = 0
            r3 = 1
            r6.module(r0, r2, r7, r3)
            int r0 = r6.numrows
            r4 = 2
            int r0 = r0 - r4
            r6.module(r0, r2, r7, r4)
            int r0 = r6.numrows
            int r0 = r0 - r3
            r6.module(r0, r2, r7, r1)
            int r0 = r6.numcols
            r5 = 4
            int r0 = r0 - r5
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r1 = 5
            r6.module(r2, r0, r7, r1)
            int r0 = r6.numcols
            int r0 = r0 - r4
            r1 = 6
            r6.module(r2, r0, r7, r1)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r1 = 7
            r6.module(r2, r0, r7, r1)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r1 = 8
            r6.module(r3, r0, r7, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.corner2(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void corner3(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.numrows
            r1 = 3
            int r0 = r0 - r1
            r2 = 0
            r3 = 1
            r6.module(r0, r2, r7, r3)
            int r0 = r6.numrows
            r4 = 2
            int r0 = r0 - r4
            r6.module(r0, r2, r7, r4)
            int r0 = r6.numrows
            int r0 = r0 - r3
            r6.module(r0, r2, r7, r1)
            int r0 = r6.numcols
            int r0 = r0 - r4
            r5 = 4
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r5 = 5
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r2 = 6
            r6.module(r3, r0, r7, r2)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r2 = 7
            r6.module(r4, r0, r7, r2)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r2 = 8
            r6.module(r1, r0, r7, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.corner3(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void corner4(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.numrows
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r6.module(r0, r2, r7, r1)
            int r0 = r6.numrows
            int r0 = r0 - r1
            int r3 = r6.numcols
            int r3 = r3 - r1
            r4 = 2
            r6.module(r0, r3, r7, r4)
            int r0 = r6.numcols
            r3 = 3
            int r0 = r0 - r3
            r6.module(r2, r0, r7, r3)
            int r0 = r6.numcols
            int r0 = r0 - r4
            r5 = 4
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r5 = 5
            r6.module(r2, r0, r7, r5)
            int r0 = r6.numcols
            int r0 = r0 - r3
            r2 = 6
            r6.module(r1, r0, r7, r2)
            int r0 = r6.numcols
            int r0 = r0 - r4
            r2 = 7
            r6.module(r1, r0, r7, r2)
            int r0 = r6.numcols
            int r0 = r0 - r1
            r2 = 8
            r6.module(r1, r0, r7, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.DefaultPlacement.corner4(int):void");
    }
}
