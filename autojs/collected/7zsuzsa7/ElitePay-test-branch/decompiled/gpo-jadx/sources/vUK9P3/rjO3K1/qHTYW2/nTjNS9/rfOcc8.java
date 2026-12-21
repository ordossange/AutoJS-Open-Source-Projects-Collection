package vUK9P3.rjO3K1.qHTYW2.nTjNS9;

/* JADX INFO: loaded from: classes2.dex */
final class rfOcc8 {
    private final int[] coefficients;
    private final y8soF4 field;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    rfOcc8(vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r5, int[] r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            int r0 = r6.length
            if (r0 == 0) goto L35
            r4.field = r5
            int r5 = r6.length
            r0 = 1
            if (r5 <= r0) goto L32
            r1 = 0
            r2 = r6[r1]
            if (r2 != 0) goto L32
            r2 = r0
        L17:
            if (r2 >= r5) goto L21
            r3 = r6[r2]
            if (r3 == 0) goto L1e
            goto L21
        L1e:
            int r2 = r2 + 1
            goto L17
        L21:
            if (r2 != r5) goto L28
            int[] r5 = new int[r0]
            r4.coefficients = r5
            goto L34
        L28:
            int r5 = r5 - r2
            int[] r5 = new int[r5]
            r4.coefficients = r5
            int r0 = r5.length
            java.lang.System.arraycopy(r6, r2, r5, r1, r0)
            goto L34
        L32:
            r4.coefficients = r6
        L34:
            return
        L35:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.<init>(vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 addOrSubtract(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r7.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = r8.field
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4e
            boolean r0 = r7.isZero()
            if (r0 == 0) goto L16
            return r8
        L16:
            boolean r0 = r8.isZero()
            if (r0 == 0) goto L1d
            return r7
        L1d:
            int[] r0 = r7.coefficients
            int[] r8 = r8.coefficients
            int r1 = r0.length
            int r2 = r8.length
            if (r1 <= r2) goto L26
            goto L29
        L26:
            r6 = r0
            r0 = r8
            r8 = r6
        L29:
            int r1 = r0.length
            int[] r1 = new int[r1]
            int r2 = r0.length
            int r3 = r8.length
            int r2 = r2 - r3
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            r3 = r2
        L34:
            int r4 = r0.length
            if (r3 < r4) goto L3f
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r8 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r7.field
            r8.<init>(r0, r1)
            return r8
        L3f:
            int r4 = r3 - r2
            r4 = r8[r4]
            r5 = r0[r3]
            int r4 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.addOrSubtract(r4, r5)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L34
        L4e:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "nN7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.addOrSubtract(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[] divide(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r7.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = r8.field
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L76
            boolean r0 = r8.isZero()
            if (r0 != 0) goto L6a
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r7.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r0 = r0.getZero()
            int r1 = r8.getDegree()
            int r1 = r8.getCoefficient(r1)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r2 = r7.field
            int r1 = r2.inverse(r1)
            r2 = r7
        L2a:
            int r3 = r2.getDegree()
            int r4 = r8.getDegree()
            if (r3 < r4) goto L65
            boolean r3 = r2.isZero()
            if (r3 == 0) goto L3b
            goto L65
        L3b:
            int r3 = r2.getDegree()
            int r4 = r8.getDegree()
            int r3 = r3 - r4
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r7.field
            int r5 = r2.getDegree()
            int r5 = r2.getCoefficient(r5)
            int r4 = r4.multiply(r5, r1)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r5 = r8.multiplyByMonomial(r3, r4)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r6 = r7.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r3 = r6.buildMonomial(r3, r4)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r0 = r0.addOrSubtract(r3)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r2 = r2.addOrSubtract(r5)
            goto L2a
        L65:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[] r8 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[]{r0, r2}
            return r8
        L6a:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "nN8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r8.<init>(r0)
            throw r8
        L76:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "nNe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.divide(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int evaluateAt(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != 0) goto Ld
            int r5 = r4.getCoefficient(r0)
            return r5
        Ld:
            r1 = 1
            if (r5 != r1) goto L20
            int[] r2 = r4.coefficients
            int r3 = r2.length
            r5 = r0
        L14:
            if (r0 < r3) goto L17
            return r5
        L17:
            r1 = r2[r0]
            int r5 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.addOrSubtract(r5, r1)
            int r0 = r0 + 1
            goto L14
        L20:
            int[] r2 = r4.coefficients
            r0 = r2[r0]
            int r2 = r2.length
        L25:
            if (r1 < r2) goto L28
            return r0
        L28:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r3 = r4.field
            int r0 = r3.multiply(r5, r0)
            int[] r3 = r4.coefficients
            r3 = r3[r1]
            int r0 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.addOrSubtract(r0, r3)
            int r1 = r1 + 1
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.evaluateAt(int):int");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.getCoefficient(int):int");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.getCoefficients():int[]");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.getDegree():int");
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
            if (r0 != 0) goto Le
            r0 = 1
            return r0
        Le:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.isZero():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 multiply(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto Le
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r6 = r5.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r6 = r6.getZero()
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
            if (r2 < r0) goto L22
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r6 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r5.field
            r6.<init>(r0, r1)
            return r6
        L22:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r3 = r5.field
            int[] r4 = r5.coefficients
            r4 = r4[r2]
            int r3 = r3.multiply(r4, r6)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.multiply(int):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 multiply(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r12.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = r13.field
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
            if (r5 < r1) goto L34
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r13 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r12.field
            r13.<init>(r0, r3)
            return r13
        L34:
            r6 = r0[r5]
            r7 = r4
        L37:
            if (r7 < r2) goto L3c
            int r5 = r5 + 1
            goto L2a
        L3c:
            int r8 = r5 + r7
            r9 = r3[r8]
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r10 = r12.field
            r11 = r13[r7]
            int r10 = r10.multiply(r6, r11)
            int r9 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.addOrSubtract(r9, r10)
            r3[r8] = r9
            int r7 = r7 + 1
            goto L37
        L51:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r13 = r12.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r13 = r13.getZero()
            return r13
        L58:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "nNm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.multiply(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 multiplyByMonomial(int r5, int r6) {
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
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r5 = r4.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r5 = r5.getZero()
            return r5
        L10:
            int[] r0 = r4.coefficients
            int r0 = r0.length
            int r5 = r5 + r0
            int[] r5 = new int[r5]
            r1 = 0
        L17:
            if (r1 < r0) goto L21
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r6 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = r4.field
            r6.<init>(r0, r5)
            return r6
        L21:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r2 = r4.field
            int[] r3 = r4.coefficients
            r3 = r3[r1]
            int r2 = r2.multiply(r3, r6)
            r5[r1] = r2
            int r1 = r1 + 1
            goto L17
        L30:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.multiplyByMonomial(int, int):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.getDegree()
            int r1 = r1 * 8
            r0.<init>(r1)
            int r1 = r5.getDegree()
        L14:
            if (r1 >= 0) goto L1b
            java.lang.String r0 = r0.toString()
            return r0
        L1b:
            int r2 = r5.getCoefficient(r1)
            if (r2 == 0) goto L7a
            if (r2 >= 0) goto L2e
            java.lang.String r3 = "nNI"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.append(r3)
            int r2 = -r2
            goto L3d
        L2e:
            int r3 = r0.length()
            if (r3 <= 0) goto L3d
            java.lang.String r3 = "nN0"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.append(r3)
        L3d:
            r3 = 1
            if (r1 == 0) goto L42
            if (r2 == r3) goto L64
        L42:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r5.field
            int r2 = r4.log(r2)
            if (r2 != 0) goto L50
            r2 = 49
            r0.append(r2)
            goto L64
        L50:
            if (r2 != r3) goto L58
            r2 = 97
            r0.append(r2)
            goto L64
        L58:
            java.lang.String r4 = "nNL"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0.append(r4)
            r0.append(r2)
        L64:
            if (r1 == 0) goto L7a
            if (r1 != r3) goto L6e
            r2 = 120(0x78, float:1.68E-43)
            r0.append(r2)
            goto L7a
        L6e:
            java.lang.String r2 = "nNt"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.append(r2)
            r0.append(r1)
        L7a:
            int r1 = r1 + (-1)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8.toString():java.lang.String");
    }
}
