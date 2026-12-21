package com.google.zxing.common;

/* JADX INFO: loaded from: classes2.dex */
public final class BitMatrix implements Cloneable {
    private final int[] bits;
    private final int height;
    private final int rowSize;
    private final int width;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m105clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r1.clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.m105clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitMatrix(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitMatrix(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1
            if (r2 < r0) goto L1d
            if (r3 < r0) goto L1d
            r1.width = r2
            r1.height = r3
            int r2 = r2 + 31
            int r2 = r2 / 32
            r1.rowSize = r2
            int r2 = r2 * r3
            int[] r2 = new int[r2]
            r1.bits = r2
            return
        L1d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Both dimensions must be greater than 0"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.<init>(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private BitMatrix(int r2, int r3, int r4, int[] r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.width = r2
            r1.height = r3
            r1.rowSize = r4
            r1.bits = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.<init>(int, int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.common.BitMatrix parse(java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r11 == 0) goto Lba
            int r0 = r11.length()
            boolean[] r0 = new boolean[r0]
            r1 = -1
            r2 = 0
            r6 = r1
            r3 = r2
            r4 = r3
            r5 = r4
            r7 = r5
        L14:
            int r8 = r11.length()
            java.lang.String r9 = "row lengths do not match"
            if (r3 >= r8) goto L8f
            char r8 = r11.charAt(r3)
            r10 = 10
            if (r8 == r10) goto L77
            char r8 = r11.charAt(r3)
            r10 = 13
            if (r8 != r10) goto L2d
            goto L77
        L2d:
            int r8 = r12.length()
            int r8 = r8 + r3
            java.lang.String r8 = r11.substring(r3, r8)
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L47
            int r8 = r12.length()
            int r3 = r3 + r8
            r8 = 1
            r0[r4] = r8
        L44:
            int r4 = r4 + 1
            goto L14
        L47:
            int r8 = r13.length()
            int r8 = r8 + r3
            java.lang.String r8 = r11.substring(r3, r8)
            boolean r8 = r8.equals(r13)
            if (r8 == 0) goto L5e
            int r8 = r13.length()
            int r3 = r3 + r8
            r0[r4] = r2
            goto L44
        L5e:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "illegal character encountered: "
            r13.<init>(r0)
            java.lang.String r11 = r11.substring(r3)
            java.lang.StringBuilder r11 = r13.append(r11)
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L77:
            if (r4 <= r5) goto L8c
            if (r6 != r1) goto L7e
            int r6 = r4 - r5
            goto L82
        L7e:
            int r5 = r4 - r5
            if (r5 != r6) goto L86
        L82:
            int r7 = r7 + 1
            r5 = r4
            goto L8c
        L86:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r9)
            throw r11
        L8c:
            int r3 = r3 + 1
            goto L14
        L8f:
            if (r4 <= r5) goto La4
            if (r6 != r1) goto L97
            int r11 = r4 - r5
            r6 = r11
            goto L9b
        L97:
            int r11 = r4 - r5
            if (r11 != r6) goto L9e
        L9b:
            int r7 = r7 + 1
            goto La4
        L9e:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r9)
            throw r11
        La4:
            com.google.zxing.common.BitMatrix r11 = new com.google.zxing.common.BitMatrix
            r11.<init>(r6, r7)
        La9:
            if (r2 >= r4) goto Lb9
            boolean r12 = r0[r2]
            if (r12 == 0) goto Lb6
            int r12 = r2 % r6
            int r13 = r2 / r6
            r11.set(r12, r13)
        Lb6:
            int r2 = r2 + 1
            goto La9
        Lb9:
            return r11
        Lba:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.parse(java.lang.String, java.lang.String, java.lang.String):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean get(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.rowSize
            int r3 = r3 * r0
            int r0 = r2 / 32
            int r3 = r3 + r0
            int[] r0 = r1.bits
            r3 = r0[r3]
            r2 = r2 & 31
            int r2 = r3 >>> r2
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L18
            goto L19
        L18:
            r3 = 0
        L19:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.get(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void set(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.rowSize
            int r5 = r5 * r0
            int r0 = r4 / 32
            int r5 = r5 + r0
            int[] r0 = r3.bits
            r1 = r0[r5]
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            r4 = r4 | r1
            r0[r5] = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.set(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void unset(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.rowSize
            int r5 = r5 * r0
            int r0 = r4 / 32
            int r5 = r5 + r0
            int[] r0 = r3.bits
            r1 = r0[r5]
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            int r4 = ~r4
            r4 = r4 & r1
            r0[r5] = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.unset(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void flip(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.rowSize
            int r5 = r5 * r0
            int r0 = r4 / 32
            int r5 = r5 + r0
            int[] r0 = r3.bits
            r1 = r0[r5]
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            r4 = r4 ^ r1
            r0[r5] = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.flip(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void xor(com.google.zxing.common.BitMatrix r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.width
            int r1 = r11.getWidth()
            if (r0 != r1) goto L50
            int r0 = r10.height
            int r1 = r11.getHeight()
            if (r0 != r1) goto L50
            int r0 = r10.rowSize
            int r1 = r11.getRowSize()
            if (r0 != r1) goto L50
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            int r1 = r10.width
            int r1 = r1 / 32
            int r1 = r1 + 1
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L2a:
            int r3 = r10.height
            if (r2 >= r3) goto L4f
            int r3 = r10.rowSize
            int r3 = r3 * r2
            com.google.zxing.common.BitArray r4 = r11.getRow(r2, r0)
            int[] r4 = r4.getBitArray()
            r5 = r1
        L3a:
            int r6 = r10.rowSize
            if (r5 >= r6) goto L4c
            int[] r6 = r10.bits
            int r7 = r3 + r5
            r8 = r6[r7]
            r9 = r4[r5]
            r8 = r8 ^ r9
            r6[r7] = r8
            int r5 = r5 + 1
            goto L3a
        L4c:
            int r2 = r2 + 1
            goto L2a
        L4f:
            return
        L50:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "input matrix dimensions do not match"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.xor(com.google.zxing.common.BitMatrix):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRegion(int r8, int r9, int r10, int r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 < 0) goto L45
            if (r8 < 0) goto L45
            r0 = 1
            if (r11 < r0) goto L3d
            if (r10 < r0) goto L3d
            int r10 = r10 + r8
            int r11 = r11 + r9
            int r1 = r7.height
            if (r11 > r1) goto L35
            int r1 = r7.width
            if (r10 > r1) goto L35
        L18:
            if (r9 >= r11) goto L34
            int r1 = r7.rowSize
            int r1 = r1 * r9
            r2 = r8
        L1e:
            if (r2 >= r10) goto L31
            int[] r3 = r7.bits
            int r4 = r2 / 32
            int r4 = r4 + r1
            r5 = r3[r4]
            r6 = r2 & 31
            int r6 = r0 << r6
            r5 = r5 | r6
            r3[r4] = r5
            int r2 = r2 + 1
            goto L1e
        L31:
            int r9 = r9 + 1
            goto L18
        L34:
            return
        L35:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "The region must fit inside the matrix"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Height and width must be at least 1"
            r8.<init>(r9)
            throw r8
        L45:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Left and top must be nonnegative"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.setRegion(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.BitArray getRow(int r5, com.google.zxing.common.BitArray r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 == 0) goto L14
            int r0 = r6.getSize()
            int r1 = r4.width
            if (r0 >= r1) goto L10
            goto L14
        L10:
            r6.clear()
            goto L1b
        L14:
            com.google.zxing.common.BitArray r6 = new com.google.zxing.common.BitArray
            int r0 = r4.width
            r6.<init>(r0)
        L1b:
            int r0 = r4.rowSize
            int r5 = r5 * r0
            r0 = 0
        L1f:
            int r1 = r4.rowSize
            if (r0 >= r1) goto L31
            int r1 = r0 * 32
            int[] r2 = r4.bits
            int r3 = r5 + r0
            r2 = r2[r3]
            r6.setBulk(r1, r2)
            int r0 = r0 + 1
            goto L1f
        L31:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getRow(int, com.google.zxing.common.BitArray):com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRow(int r4, com.google.zxing.common.BitArray r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r5 = r5.getBitArray()
            int[] r0 = r3.bits
            int r1 = r3.rowSize
            int r4 = r4 * r1
            r2 = 0
            java.lang.System.arraycopy(r5, r2, r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.setRow(int, com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void rotate180() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getWidth()
            int r1 = r5.getHeight()
            com.google.zxing.common.BitArray r2 = new com.google.zxing.common.BitArray
            r2.<init>(r0)
            com.google.zxing.common.BitArray r3 = new com.google.zxing.common.BitArray
            r3.<init>(r0)
            r0 = 0
        L18:
            int r4 = r1 + 1
            int r4 = r4 / 2
            if (r0 >= r4) goto L38
            com.google.zxing.common.BitArray r2 = r5.getRow(r0, r2)
            int r4 = r1 + (-1)
            int r4 = r4 - r0
            com.google.zxing.common.BitArray r3 = r5.getRow(r4, r3)
            r2.reverse()
            r3.reverse()
            r5.setRow(r0, r3)
            r5.setRow(r4, r2)
            int r0 = r0 + 1
            goto L18
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.rotate180():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getEnclosingRectangle() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.width
            int r1 = r11.height
            r2 = -1
            r3 = 0
            r4 = r2
            r5 = r3
        Ld:
            int r6 = r11.height
            if (r5 >= r6) goto L4d
            r6 = r3
        L12:
            int r7 = r11.rowSize
            if (r6 >= r7) goto L4a
            int[] r8 = r11.bits
            int r7 = r7 * r5
            int r7 = r7 + r6
            r7 = r8[r7]
            if (r7 == 0) goto L47
            if (r5 >= r1) goto L21
            r1 = r5
        L21:
            if (r5 <= r4) goto L24
            r4 = r5
        L24:
            int r8 = r6 * 32
            if (r8 >= r0) goto L36
            r9 = r3
        L29:
            int r10 = 31 - r9
            int r10 = r7 << r10
            if (r10 != 0) goto L32
            int r9 = r9 + 1
            goto L29
        L32:
            int r9 = r9 + r8
            if (r9 >= r0) goto L36
            r0 = r9
        L36:
            int r9 = r8 + 31
            if (r9 <= r2) goto L47
            r9 = 31
        L3c:
            int r10 = r7 >>> r9
            if (r10 != 0) goto L43
            int r9 = r9 + (-1)
            goto L3c
        L43:
            int r8 = r8 + r9
            if (r8 <= r2) goto L47
            r2 = r8
        L47:
            int r6 = r6 + 1
            goto L12
        L4a:
            int r5 = r5 + 1
            goto Ld
        L4d:
            int r2 = r2 - r0
            int r4 = r4 - r1
            if (r2 < 0) goto L59
            if (r4 >= 0) goto L54
            goto L59
        L54:
            int[] r0 = new int[]{r0, r1, r2, r4}
            return r0
        L59:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getEnclosingRectangle():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getTopLeftOnBit() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int[] r2 = r5.bits
            int r3 = r2.length
            if (r1 >= r3) goto L13
            r3 = r2[r1]
            if (r3 != 0) goto L13
            int r1 = r1 + 1
            goto L7
        L13:
            int r3 = r2.length
            if (r1 != r3) goto L18
            r0 = 0
            return r0
        L18:
            int r3 = r5.rowSize
            int r4 = r1 / r3
            int r3 = r1 % r3
            int r3 = r3 * 32
            r1 = r2[r1]
        L22:
            int r2 = 31 - r0
            int r2 = r1 << r2
            if (r2 != 0) goto L2b
            int r0 = r0 + 1
            goto L22
        L2b:
            int r3 = r3 + r0
            int[] r0 = new int[]{r3, r4}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getTopLeftOnBit():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getBottomRightOnBit() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r5.bits
            int r0 = r0.length
            int r0 = r0 + (-1)
        La:
            if (r0 < 0) goto L15
            int[] r1 = r5.bits
            r1 = r1[r0]
            if (r1 != 0) goto L15
            int r0 = r0 + (-1)
            goto La
        L15:
            if (r0 >= 0) goto L19
            r0 = 0
            return r0
        L19:
            int r1 = r5.rowSize
            int r2 = r0 / r1
            int r1 = r0 % r1
            int r1 = r1 * 32
            int[] r3 = r5.bits
            r0 = r3[r0]
            r3 = 31
        L27:
            int r4 = r0 >>> r3
            if (r4 != 0) goto L2e
            int r3 = r3 + (-1)
            goto L27
        L2e:
            int r1 = r1 + r3
            int[] r0 = new int[]{r1, r2}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getBottomRightOnBit():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.width
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.height
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getHeight():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getRowSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.rowSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.getRowSize():int");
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
            boolean r0 = r4 instanceof com.google.zxing.common.BitMatrix
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            com.google.zxing.common.BitMatrix r4 = (com.google.zxing.common.BitMatrix) r4
            int r0 = r3.width
            int r2 = r4.width
            if (r0 != r2) goto L2a
            int r0 = r3.height
            int r2 = r4.height
            if (r0 != r2) goto L2a
            int r0 = r3.rowSize
            int r2 = r4.rowSize
            if (r0 != r2) goto L2a
            int[] r0 = r3.bits
            int[] r4 = r4.bits
            boolean r4 = java.util.Arrays.equals(r0, r4)
            if (r4 == 0) goto L2a
            r1 = 1
        L2a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.equals(java.lang.Object):boolean");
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
            int r0 = r2.width
            int r1 = r0 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.height
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.rowSize
            int r1 = r1 + r0
            int r1 = r1 * 31
            int[] r0 = r2.bits
            int r0 = java.util.Arrays.hashCode(r0)
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.hashCode():int");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "X "
            java.lang.String r1 = "  "
            java.lang.String r0 = r2.toString(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "\n"
            java.lang.String r2 = r1.toString(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.toString(java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public java.lang.String toString(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.height
            int r2 = r5.width
            int r2 = r2 + 1
            int r1 = r1 * r2
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L13:
            int r3 = r5.height
            if (r2 >= r3) goto L31
            r3 = r1
        L18:
            int r4 = r5.width
            if (r3 >= r4) goto L2b
            boolean r4 = r5.get(r3, r2)
            if (r4 == 0) goto L24
            r4 = r6
            goto L25
        L24:
            r4 = r7
        L25:
            r0.append(r4)
            int r3 = r3 + 1
            goto L18
        L2b:
            r0.append(r8)
            int r2 = r2 + 1
            goto L13
        L31:
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.toString(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.BitMatrix clone() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            int r1 = r5.width
            int r2 = r5.height
            int r3 = r5.rowSize
            int[] r4 = r5.bits
            java.lang.Object r4 = r4.clone()
            int[] r4 = (int[]) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitMatrix.clone():com.google.zxing.common.BitMatrix");
    }
}
