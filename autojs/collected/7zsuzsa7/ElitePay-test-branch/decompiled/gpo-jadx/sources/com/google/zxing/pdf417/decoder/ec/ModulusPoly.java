package com.google.zxing.pdf417.decoder.ec;

/* JADX INFO: loaded from: classes2.dex */
final class ModulusPoly {
    private final int[] coefficients;
    private final ModulusGF field;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ModulusPoly(com.google.zxing.pdf417.decoder.ec.ModulusGF r4, int[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            int r0 = r5.length
            if (r0 == 0) goto L35
            r3.field = r4
            int r4 = r5.length
            r0 = 1
            if (r4 <= r0) goto L32
            r1 = 0
            r2 = r5[r1]
            if (r2 != 0) goto L32
        L16:
            if (r0 >= r4) goto L1f
            r2 = r5[r0]
            if (r2 != 0) goto L1f
            int r0 = r0 + 1
            goto L16
        L1f:
            if (r0 != r4) goto L28
            int[] r4 = new int[]{r1}
            r3.coefficients = r4
            goto L34
        L28:
            int r4 = r4 - r0
            int[] r4 = new int[r4]
            r3.coefficients = r4
            int r2 = r4.length
            java.lang.System.arraycopy(r5, r0, r4, r1, r2)
            goto L34
        L32:
            r3.coefficients = r5
        L34:
            return
        L35:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.<init>(com.google.zxing.pdf417.decoder.ec.ModulusGF, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int[] getCoefficients() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.coefficients
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.getCoefficients():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getDegree() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.coefficients
            int r0 = r0.length
            int r0 = r0 + (-1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.getDegree():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isZero() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r2.coefficients
            r1 = 0
            r0 = r0[r1]
            if (r0 != 0) goto Ld
            r1 = 1
        Ld:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.isZero():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getCoefficient(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r2.coefficients
            int r1 = r0.length
            int r1 = r1 + (-1)
            int r1 = r1 - r3
            r3 = r0[r1]
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.getCoefficient(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int evaluateAt(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto Ld
            int r6 = r5.getCoefficient(r0)
            return r6
        Ld:
            int[] r1 = r5.coefficients
            int r2 = r1.length
            r3 = 1
            if (r6 != r3) goto L23
            int r6 = r1.length
            r2 = r0
        L15:
            if (r0 >= r6) goto L22
            r3 = r1[r0]
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r5.field
            int r2 = r4.add(r2, r3)
            int r0 = r0 + 1
            goto L15
        L22:
            return r2
        L23:
            r0 = r1[r0]
        L25:
            if (r3 >= r2) goto L38
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r5.field
            int r0 = r1.multiply(r6, r0)
            int[] r4 = r5.coefficients
            r4 = r4[r3]
            int r0 = r1.add(r0, r4)
            int r3 = r3 + 1
            goto L25
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.evaluateAt(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly add(com.google.zxing.pdf417.decoder.ec.ModulusPoly r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r8.field
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r9.field
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            boolean r0 = r8.isZero()
            if (r0 == 0) goto L16
            return r9
        L16:
            boolean r0 = r9.isZero()
            if (r0 == 0) goto L1d
            return r8
        L1d:
            int[] r0 = r8.coefficients
            int[] r9 = r9.coefficients
            int r1 = r0.length
            int r2 = r9.length
            if (r1 <= r2) goto L26
            goto L29
        L26:
            r7 = r0
            r0 = r9
            r9 = r7
        L29:
            int r1 = r0.length
            int[] r1 = new int[r1]
            int r2 = r0.length
            int r3 = r9.length
            int r2 = r2 - r3
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            r3 = r2
        L34:
            int r4 = r0.length
            if (r3 >= r4) goto L48
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r8.field
            int r5 = r3 - r2
            r5 = r9[r5]
            r6 = r0[r3]
            int r4 = r4.add(r5, r6)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L34
        L48:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r9 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r8.field
            r9.<init>(r0, r1)
            return r9
        L50:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ModulusPolys do not have same ModulusGF field"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.add(com.google.zxing.pdf417.decoder.ec.ModulusPoly):com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly subtract(com.google.zxing.pdf417.decoder.ec.ModulusPoly r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r2.field
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r3.field
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1f
            boolean r0 = r3.isZero()
            if (r0 == 0) goto L16
            return r2
        L16:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r3 = r3.negative()
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r3 = r2.add(r3)
            return r3
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ModulusPolys do not have same ModulusGF field"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.subtract(com.google.zxing.pdf417.decoder.ec.ModulusPoly):com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly multiply(com.google.zxing.pdf417.decoder.ec.ModulusPoly r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r12.field
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r13.field
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L58
            boolean r0 = r12.isZero()
            if (r0 != 0) goto L51
            boolean r0 = r13.isZero()
            if (r0 == 0) goto L1c
            goto L51
        L1c:
            int[] r0 = r12.coefficients
            int r1 = r0.length
            int[] r13 = r13.coefficients
            int r2 = r13.length
            int r3 = r1 + r2
            int r3 = r3 + (-1)
            int[] r3 = new int[r3]
            r4 = 0
            r5 = r4
        L2a:
            if (r5 >= r1) goto L49
            r6 = r0[r5]
            r7 = r4
        L2f:
            if (r7 >= r2) goto L46
            int r8 = r5 + r7
            com.google.zxing.pdf417.decoder.ec.ModulusGF r9 = r12.field
            r10 = r3[r8]
            r11 = r13[r7]
            int r11 = r9.multiply(r6, r11)
            int r9 = r9.add(r10, r11)
            r3[r8] = r9
            int r7 = r7 + 1
            goto L2f
        L46:
            int r5 = r5 + 1
            goto L2a
        L49:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r13 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r12.field
            r13.<init>(r0, r3)
            return r13
        L51:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r13 = r12.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r13 = r13.getZero()
            return r13
        L58:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ModulusPolys do not have same ModulusGF field"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.multiply(com.google.zxing.pdf417.decoder.ec.ModulusPoly):com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly negative() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r6.coefficients
            int r0 = r0.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r0) goto L1d
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r6.field
            int[] r5 = r6.coefficients
            r5 = r5[r3]
            int r4 = r4.subtract(r2, r5)
            r1[r3] = r4
            int r3 = r3 + 1
            goto Lc
        L1d:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r2 = r6.field
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.negative():com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly multiply(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto Le
            com.google.zxing.pdf417.decoder.ec.ModulusGF r6 = r5.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r6 = r6.getZero()
            return r6
        Le:
            r0 = 1
            if (r6 != r0) goto L12
            return r5
        L12:
            int[] r0 = r5.coefficients
            int r0 = r0.length
            int[] r1 = new int[r0]
            r2 = 0
        L18:
            if (r2 >= r0) goto L29
            com.google.zxing.pdf417.decoder.ec.ModulusGF r3 = r5.field
            int[] r4 = r5.coefficients
            r4 = r4[r2]
            int r3 = r3.multiply(r4, r6)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L18
        L29:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r6 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r5.field
            r6.<init>(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.multiply(int):com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly multiplyByMonomial(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 < 0) goto L30
            if (r6 != 0) goto L10
            com.google.zxing.pdf417.decoder.ec.ModulusGF r5 = r4.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r5 = r5.getZero()
            return r5
        L10:
            int[] r0 = r4.coefficients
            int r0 = r0.length
            int r5 = r5 + r0
            int[] r5 = new int[r5]
            r1 = 0
        L17:
            if (r1 >= r0) goto L28
            com.google.zxing.pdf417.decoder.ec.ModulusGF r2 = r4.field
            int[] r3 = r4.coefficients
            r3 = r3[r1]
            int r2 = r2.multiply(r3, r6)
            r5[r1] = r2
            int r1 = r1 + 1
            goto L17
        L28:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r6 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r4.field
            r6.<init>(r0, r5)
            return r6
        L30:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.multiplyByMonomial(int, int):com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly[] divide(com.google.zxing.pdf417.decoder.ec.ModulusPoly r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r7.field
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r8.field
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L71
            boolean r0 = r8.isZero()
            if (r0 != 0) goto L69
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r7.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.getZero()
            int r1 = r8.getDegree()
            int r1 = r8.getCoefficient(r1)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r2 = r7.field
            int r1 = r2.inverse(r1)
            r2 = r7
        L2a:
            int r3 = r2.getDegree()
            int r4 = r8.getDegree()
            if (r3 < r4) goto L64
            boolean r3 = r2.isZero()
            if (r3 != 0) goto L64
            int r3 = r2.getDegree()
            int r4 = r8.getDegree()
            int r3 = r3 - r4
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r7.field
            int r5 = r2.getDegree()
            int r5 = r2.getCoefficient(r5)
            int r4 = r4.multiply(r5, r1)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r5 = r8.multiplyByMonomial(r3, r4)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r6 = r7.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r3 = r6.buildMonomial(r3, r4)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.add(r3)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r2 = r2.subtract(r5)
            goto L2a
        L64:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly[] r8 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly[]{r0, r2}
            return r8
        L69:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Divide by 0"
            r8.<init>(r0)
            throw r8
        L71:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ModulusPolys do not have same ModulusGF field"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.divide(com.google.zxing.pdf417.decoder.ec.ModulusPoly):com.google.zxing.pdf417.decoder.ec.ModulusPoly[]");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r4.getDegree()
            int r1 = r1 * 8
            r0.<init>(r1)
            int r1 = r4.getDegree()
        L14:
            if (r1 < 0) goto L4d
            int r2 = r4.getCoefficient(r1)
            if (r2 == 0) goto L4a
            if (r2 >= 0) goto L25
            java.lang.String r3 = " - "
            r0.append(r3)
            int r2 = -r2
            goto L30
        L25:
            int r3 = r0.length()
            if (r3 <= 0) goto L30
            java.lang.String r3 = " + "
            r0.append(r3)
        L30:
            r3 = 1
            if (r1 == 0) goto L35
            if (r2 == r3) goto L38
        L35:
            r0.append(r2)
        L38:
            if (r1 == 0) goto L4a
            if (r1 != r3) goto L42
            r2 = 120(0x78, float:1.68E-43)
            r0.append(r2)
            goto L4a
        L42:
            java.lang.String r2 = "x^"
            r0.append(r2)
            r0.append(r1)
        L4a:
            int r1 = r1 + (-1)
            goto L14
        L4d:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusPoly.toString():java.lang.String");
    }
}
