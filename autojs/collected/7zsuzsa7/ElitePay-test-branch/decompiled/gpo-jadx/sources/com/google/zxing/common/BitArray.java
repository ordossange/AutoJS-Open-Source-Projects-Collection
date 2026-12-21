package com.google.zxing.common;

/* JADX INFO: loaded from: classes2.dex */
public final class BitArray implements Cloneable {
    private int[] bits;
    private int size;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m104clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = r1.clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.m104clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitArray() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.size = r0
            r0 = 1
            int[] r0 = new int[r0]
            r1.bits = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitArray(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.size = r2
            int[] r2 = makeArray(r2)
            r1.bits = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BitArray(int[] r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.bits = r2
            r1.size = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.<init>(int[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSizeInBytes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size
            int r0 = r0 + 7
            int r0 = r0 / 8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getSizeInBytes():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ensureCapacity(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r3.bits
            int r0 = r0.length
            int r0 = r0 * 32
            if (r4 <= r0) goto L19
            int[] r4 = makeArray(r4)
            int[] r0 = r3.bits
            int r1 = r0.length
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            r3.bits = r4
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.ensureCapacity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean get(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r2.bits
            int r1 = r3 / 32
            r0 = r0[r1]
            r3 = r3 & 31
            r1 = 1
            int r3 = r1 << r3
            r3 = r3 & r0
            if (r3 == 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.get(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void set(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r4.bits
            int r1 = r5 / 32
            r2 = r0[r1]
            r5 = r5 & 31
            r3 = 1
            int r5 = r3 << r5
            r5 = r5 | r2
            r0[r1] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.set(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void flip(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r4.bits
            int r1 = r5 / 32
            r2 = r0[r1]
            r5 = r5 & 31
            r3 = 1
            int r5 = r3 << r5
            r5 = r5 ^ r2
            r0[r1] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.flip(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getNextSet(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size
            if (r4 < r0) goto La
            return r0
        La:
            int r0 = r4 / 32
            int[] r1 = r3.bits
            r1 = r1[r0]
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            int r4 = r4 - r2
            int r4 = ~r4
            r4 = r4 & r1
        L18:
            if (r4 != 0) goto L27
            int r0 = r0 + 1
            int[] r4 = r3.bits
            int r1 = r4.length
            if (r0 != r1) goto L24
            int r4 = r3.size
            return r4
        L24:
            r4 = r4[r0]
            goto L18
        L27:
            int r0 = r0 * 32
            int r4 = java.lang.Integer.numberOfTrailingZeros(r4)
            int r0 = r0 + r4
            int r4 = r3.size
            if (r0 <= r4) goto L33
            r0 = r4
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getNextSet(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getNextUnset(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size
            if (r4 < r0) goto La
            return r0
        La:
            int r0 = r4 / 32
            int[] r1 = r3.bits
            r1 = r1[r0]
            int r1 = ~r1
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            int r4 = r4 - r2
            int r4 = ~r4
            r4 = r4 & r1
        L19:
            if (r4 != 0) goto L29
            int r0 = r0 + 1
            int[] r4 = r3.bits
            int r1 = r4.length
            if (r0 != r1) goto L25
            int r4 = r3.size
            return r4
        L25:
            r4 = r4[r0]
            int r4 = ~r4
            goto L19
        L29:
            int r0 = r0 * 32
            int r4 = java.lang.Integer.numberOfTrailingZeros(r4)
            int r0 = r0 + r4
            int r4 = r3.size
            if (r0 <= r4) goto L35
            r0 = r4
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getNextUnset(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBulk(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.bits
            int r2 = r2 / 32
            r0[r2] = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.setBulk(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRange(int r9, int r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 < r9) goto L3b
            if (r10 != r9) goto La
            return
        La:
            r0 = -1
            int r10 = r10 + r0
            int r1 = r9 / 32
            int r2 = r10 / 32
            r3 = r1
        L11:
            if (r3 > r2) goto L3a
            r4 = 0
            r5 = 31
            if (r3 <= r1) goto L1a
            r6 = r4
            goto L1c
        L1a:
            r6 = r9 & 31
        L1c:
            if (r3 >= r2) goto L20
            r7 = r5
            goto L22
        L20:
            r7 = r10 & 31
        L22:
            if (r6 != 0) goto L28
            if (r7 != r5) goto L28
            r4 = r0
            goto L30
        L28:
            if (r6 > r7) goto L30
            r5 = 1
            int r5 = r5 << r6
            r4 = r4 | r5
            int r6 = r6 + 1
            goto L28
        L30:
            int[] r5 = r8.bits
            r6 = r5[r3]
            r4 = r4 | r6
            r5[r3] = r4
            int r3 = r3 + 1
            goto L11
        L3a:
            return
        L3b:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.setRange(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clear() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r4.bits
            int r0 = r0.length
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L13
            int[] r3 = r4.bits
            r3[r2] = r1
            int r2 = r2 + 1
            goto La
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRange(int r11, int r12, boolean r13) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r12 < r11) goto L42
            r0 = 1
            if (r12 != r11) goto Lb
            return r0
        Lb:
            r1 = -1
            int r12 = r12 + r1
            int r2 = r11 / 32
            int r3 = r12 / 32
            r4 = r2
        L12:
            if (r4 > r3) goto L41
            r5 = 0
            r6 = 31
            if (r4 <= r2) goto L1b
            r7 = r5
            goto L1d
        L1b:
            r7 = r11 & 31
        L1d:
            if (r4 >= r3) goto L21
            r8 = r6
            goto L23
        L21:
            r8 = r12 & 31
        L23:
            if (r7 != 0) goto L29
            if (r8 != r6) goto L29
            r6 = r1
            goto L32
        L29:
            r6 = r5
        L2a:
            if (r7 > r8) goto L32
            int r9 = r0 << r7
            r6 = r6 | r9
            int r7 = r7 + 1
            goto L2a
        L32:
            int[] r7 = r10.bits
            r7 = r7[r4]
            r7 = r7 & r6
            if (r13 == 0) goto L3a
            goto L3b
        L3a:
            r6 = r5
        L3b:
            if (r7 == r6) goto L3e
            return r5
        L3e:
            int r4 = r4 + 1
            goto L12
        L41:
            return r0
        L42:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.isRange(int, int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void appendBit(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size
            r1 = 1
            int r0 = r0 + r1
            r4.ensureCapacity(r0)
            if (r5 == 0) goto L1d
            int[] r5 = r4.bits
            int r0 = r4.size
            int r2 = r0 / 32
            r3 = r5[r2]
            r0 = r0 & 31
            int r0 = r1 << r0
            r0 = r0 | r3
            r5[r2] = r0
        L1d:
            int r5 = r4.size
            int r5 = r5 + r1
            r4.size = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.appendBit(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void appendBits(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 < 0) goto L24
            r0 = 32
            if (r4 > r0) goto L24
            int r0 = r2.size
            int r0 = r0 + r4
            r2.ensureCapacity(r0)
        L11:
            if (r4 <= 0) goto L23
            int r0 = r4 + (-1)
            int r0 = r3 >> r0
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L1c
            goto L1d
        L1c:
            r1 = 0
        L1d:
            r2.appendBit(r1)
            int r4 = r4 + (-1)
            goto L11
        L23:
            return
        L24:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Num bits must be between 0 and 32"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.appendBits(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void appendBitArray(com.google.zxing.common.BitArray r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size
            int r1 = r3.size
            int r1 = r1 + r0
            r3.ensureCapacity(r1)
            r1 = 0
        Le:
            if (r1 >= r0) goto L1a
            boolean r2 = r4.get(r1)
            r3.appendBit(r2)
            int r1 = r1 + 1
            goto Le
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.appendBitArray(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void xor(com.google.zxing.common.BitArray r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r4.bits
            int r0 = r0.length
            int[] r1 = r5.bits
            int r1 = r1.length
            if (r0 != r1) goto L20
            r0 = 0
        Le:
            int[] r1 = r4.bits
            int r2 = r1.length
            if (r0 >= r2) goto L1f
            r2 = r1[r0]
            int[] r3 = r5.bits
            r3 = r3[r0]
            r2 = r2 ^ r3
            r1[r0] = r2
            int r0 = r0 + 1
            goto Le
        L1f:
            return
        L20:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Sizes don't match"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.xor(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void toBytes(int r7, byte[] r8, int r9, int r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            if (r1 >= r10) goto L28
            r2 = r0
            r3 = r2
        Lb:
            r4 = 8
            if (r2 >= r4) goto L20
            boolean r4 = r6.get(r7)
            if (r4 == 0) goto L1b
            int r4 = 7 - r2
            r5 = 1
            int r4 = r5 << r4
            r3 = r3 | r4
        L1b:
            int r7 = r7 + 1
            int r2 = r2 + 1
            goto Lb
        L20:
            int r2 = r9 + r1
            byte r3 = (byte) r3
            r8[r2] = r3
            int r1 = r1 + 1
            goto L7
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.toBytes(int, byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getBitArray() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.bits
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getBitArray():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reverse() {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r13.bits
            int r0 = r0.length
            int[] r0 = new int[r0]
            int r1 = r13.size
            r2 = 1
            int r1 = r1 - r2
            int r1 = r1 / 32
            int r3 = r1 + 1
            r4 = 0
            r5 = r4
        L14:
            if (r5 >= r3) goto L56
            int[] r6 = r13.bits
            r6 = r6[r5]
            long r6 = (long) r6
            long r8 = r6 >> r2
            r10 = 1431655765(0x55555555, double:7.0733193E-315)
            long r8 = r8 & r10
            long r6 = r6 & r10
            long r6 = r6 << r2
            long r6 = r6 | r8
            r8 = 2
            long r9 = r6 >> r8
            r11 = 858993459(0x33333333, double:4.24399158E-315)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            r8 = 4
            long r9 = r6 >> r8
            r11 = 252645135(0xf0f0f0f, double:1.24823282E-315)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            r8 = 8
            long r9 = r6 >> r8
            r11 = 16711935(0xff00ff, double:8.256793E-317)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            r8 = 16
            long r9 = r6 >> r8
            r11 = 65535(0xffff, double:3.23786E-319)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            int r8 = r1 - r5
            int r6 = (int) r6
            r0[r8] = r6
            int r5 = r5 + 1
            goto L14
        L56:
            int r5 = r13.size
            int r6 = r3 * 32
            if (r5 == r6) goto L82
            int r6 = r6 - r5
            r7 = r2
            r5 = r4
        L5f:
            int r8 = 31 - r6
            if (r5 >= r8) goto L69
            int r7 = r7 << 1
            r7 = r7 | r2
            int r5 = r5 + 1
            goto L5f
        L69:
            r4 = r0[r4]
            int r4 = r4 >> r6
            r4 = r4 & r7
        L6d:
            if (r2 >= r3) goto L80
            r5 = r0[r2]
            int r8 = 32 - r6
            int r8 = r5 << r8
            r4 = r4 | r8
            int r8 = r2 + (-1)
            r0[r8] = r4
            int r4 = r5 >> r6
            r4 = r4 & r7
            int r2 = r2 + 1
            goto L6d
        L80:
            r0[r1] = r4
        L82:
            r13.bits = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.reverse():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] makeArray(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1 + 31
            int r1 = r1 / 32
            int[] r1 = new int[r1]
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.makeArray(int):int[]");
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
            boolean r0 = r4 instanceof com.google.zxing.common.BitArray
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            com.google.zxing.common.BitArray r4 = (com.google.zxing.common.BitArray) r4
            int r0 = r3.size
            int r2 = r4.size
            if (r0 != r2) goto L1e
            int[] r0 = r3.bits
            int[] r4 = r4.bits
            boolean r4 = java.util.Arrays.equals(r0, r4)
            if (r4 == 0) goto L1e
            r1 = 1
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.equals(java.lang.Object):boolean");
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
            int r0 = r2.size
            int r0 = r0 * 31
            int[] r1 = r2.bits
            int r1 = java.util.Arrays.hashCode(r1)
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.hashCode():int");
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
            int r1 = r3.size
            r0.<init>(r1)
            r1 = 0
        Ld:
            int r2 = r3.size
            if (r1 >= r2) goto L2b
            r2 = r1 & 7
            if (r2 != 0) goto L1a
            r2 = 32
            r0.append(r2)
        L1a:
            boolean r2 = r3.get(r1)
            if (r2 == 0) goto L23
            r2 = 88
            goto L25
        L23:
            r2 = 46
        L25:
            r0.append(r2)
            int r1 = r1 + 1
            goto Ld
        L2b:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.BitArray clone() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            int[] r1 = r3.bits
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            int r2 = r3.size
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.clone():com.google.zxing.common.BitArray");
    }
}
