package com.google.zxing.pdf417.decoder.ec;

/* JADX INFO: loaded from: classes2.dex */
public final class ErrorCorrection {
    private final ModulusGF field;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ErrorCorrection() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = com.google.zxing.pdf417.decoder.ec.ModulusGF.PDF417_GF
            r1.field = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ErrorCorrection.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int decode(int[] r10, int r11, int[] r12) throws com.google.zxing.ChecksumException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r9.field
            r0.<init>(r1, r10)
            int[] r1 = new int[r11]
            r2 = 0
            r3 = r11
            r4 = r2
        L11:
            r5 = 1
            if (r3 <= 0) goto L28
            com.google.zxing.pdf417.decoder.ec.ModulusGF r6 = r9.field
            int r6 = r6.exp(r3)
            int r6 = r0.evaluateAt(r6)
            int r7 = r11 - r3
            r1[r7] = r6
            if (r6 == 0) goto L25
            r4 = r5
        L25:
            int r3 = r3 + (-1)
            goto L11
        L28:
            if (r4 != 0) goto L2b
            return r2
        L2b:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r9.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.getOne()
            if (r12 == 0) goto L58
            int r3 = r12.length
            r4 = r2
        L35:
            if (r4 >= r3) goto L58
            r6 = r12[r4]
            com.google.zxing.pdf417.decoder.ec.ModulusGF r7 = r9.field
            int r8 = r10.length
            int r8 = r8 - r5
            int r8 = r8 - r6
            int r6 = r7.exp(r8)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r7 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r8 = r9.field
            int r6 = r8.subtract(r2, r6)
            int[] r6 = new int[]{r6, r5}
            r7.<init>(r8, r6)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.multiply(r7)
            int r4 = r4 + 1
            goto L35
        L58:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r12 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r9.field
            r12.<init>(r0, r1)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r9.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.buildMonomial(r11, r5)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly[] r11 = r9.runEuclideanAlgorithm(r0, r12, r11)
            r12 = r11[r2]
            r11 = r11[r5]
            int[] r0 = r9.findErrorLocations(r12)
            int[] r11 = r9.findErrorMagnitudes(r11, r12, r0)
        L75:
            int r12 = r0.length
            if (r2 >= r12) goto L99
            int r12 = r10.length
            int r12 = r12 - r5
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r9.field
            r3 = r0[r2]
            int r1 = r1.log(r3)
            int r12 = r12 - r1
            if (r12 < 0) goto L94
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r9.field
            r3 = r10[r12]
            r4 = r11[r2]
            int r1 = r1.subtract(r3, r4)
            r10[r12] = r1
            int r2 = r2 + 1
            goto L75
        L94:
            com.google.zxing.ChecksumException r10 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r10
        L99:
            int r10 = r0.length
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ErrorCorrection.decode(int[], int, int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.pdf417.decoder.ec.ModulusPoly[] runEuclideanAlgorithm(com.google.zxing.pdf417.decoder.ec.ModulusPoly r10, com.google.zxing.pdf417.decoder.ec.ModulusPoly r11, int r12) throws com.google.zxing.ChecksumException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.getDegree()
            int r1 = r11.getDegree()
            if (r0 >= r1) goto L12
            r7 = r11
            r11 = r10
            r10 = r7
        L12:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r9.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.getZero()
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r9.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r1 = r1.getOne()
        L1e:
            r7 = r11
            r11 = r10
            r10 = r7
            r8 = r1
            r1 = r0
            r0 = r8
            int r2 = r10.getDegree()
            r3 = 2
            int r4 = r12 / 2
            if (r2 < r4) goto L93
            boolean r2 = r10.isZero()
            if (r2 != 0) goto L8e
            com.google.zxing.pdf417.decoder.ec.ModulusGF r2 = r9.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r2 = r2.getZero()
            int r3 = r10.getDegree()
            int r3 = r10.getCoefficient(r3)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r9.field
            int r3 = r4.inverse(r3)
        L47:
            int r4 = r11.getDegree()
            int r5 = r10.getDegree()
            if (r4 < r5) goto L81
            boolean r4 = r11.isZero()
            if (r4 != 0) goto L81
            int r4 = r11.getDegree()
            int r5 = r10.getDegree()
            int r4 = r4 - r5
            com.google.zxing.pdf417.decoder.ec.ModulusGF r5 = r9.field
            int r6 = r11.getDegree()
            int r6 = r11.getCoefficient(r6)
            int r5 = r5.multiply(r6, r3)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r6 = r9.field
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r6 = r6.buildMonomial(r4, r5)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r2 = r2.add(r6)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r4 = r10.multiplyByMonomial(r4, r5)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r11 = r11.subtract(r4)
            goto L47
        L81:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r2 = r2.multiply(r0)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r1 = r2.subtract(r1)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r1 = r1.negative()
            goto L1e
        L8e:
            com.google.zxing.ChecksumException r10 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r10
        L93:
            r11 = 0
            int r12 = r0.getCoefficient(r11)
            if (r12 == 0) goto Lb0
            com.google.zxing.pdf417.decoder.ec.ModulusGF r1 = r9.field
            int r12 = r1.inverse(r12)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r0 = r0.multiply(r12)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r10 = r10.multiply(r12)
            com.google.zxing.pdf417.decoder.ec.ModulusPoly[] r12 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly[r3]
            r12[r11] = r0
            r11 = 1
            r12[r11] = r10
            return r12
        Lb0:
            com.google.zxing.ChecksumException r10 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ErrorCorrection.runEuclideanAlgorithm(com.google.zxing.pdf417.decoder.ec.ModulusPoly, com.google.zxing.pdf417.decoder.ec.ModulusPoly, int):com.google.zxing.pdf417.decoder.ec.ModulusPoly[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findErrorLocations(com.google.zxing.pdf417.decoder.ec.ModulusPoly r6) throws com.google.zxing.ChecksumException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getDegree()
            int[] r1 = new int[r0]
            r2 = 0
            r3 = 1
        Ld:
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r5.field
            int r4 = r4.getSize()
            if (r3 >= r4) goto L2a
            if (r2 >= r0) goto L2a
            int r4 = r6.evaluateAt(r3)
            if (r4 != 0) goto L27
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r5.field
            int r4 = r4.inverse(r3)
            r1[r2] = r4
            int r2 = r2 + 1
        L27:
            int r3 = r3 + 1
            goto Ld
        L2a:
            if (r2 != r0) goto L2d
            return r1
        L2d:
            com.google.zxing.ChecksumException r6 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ErrorCorrection.findErrorLocations(com.google.zxing.pdf417.decoder.ec.ModulusPoly):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findErrorMagnitudes(com.google.zxing.pdf417.decoder.ec.ModulusPoly r8, com.google.zxing.pdf417.decoder.ec.ModulusPoly r9, int[] r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.getDegree()
            int[] r1 = new int[r0]
            r2 = 1
        Lc:
            if (r2 > r0) goto L1f
            int r3 = r0 - r2
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r7.field
            int r5 = r9.getCoefficient(r2)
            int r4 = r4.multiply(r2, r5)
            r1[r3] = r4
            int r2 = r2 + 1
            goto Lc
        L1f:
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r9 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            com.google.zxing.pdf417.decoder.ec.ModulusGF r0 = r7.field
            r9.<init>(r0, r1)
            int r0 = r10.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        L2b:
            if (r3 >= r0) goto L54
            com.google.zxing.pdf417.decoder.ec.ModulusGF r4 = r7.field
            r5 = r10[r3]
            int r4 = r4.inverse(r5)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r5 = r7.field
            int r6 = r8.evaluateAt(r4)
            int r5 = r5.subtract(r2, r6)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r6 = r7.field
            int r4 = r9.evaluateAt(r4)
            int r4 = r6.inverse(r4)
            com.google.zxing.pdf417.decoder.ec.ModulusGF r6 = r7.field
            int r4 = r6.multiply(r5, r4)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L2b
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ErrorCorrection.findErrorMagnitudes(com.google.zxing.pdf417.decoder.ec.ModulusPoly, com.google.zxing.pdf417.decoder.ec.ModulusPoly, int[]):int[]");
    }
}
