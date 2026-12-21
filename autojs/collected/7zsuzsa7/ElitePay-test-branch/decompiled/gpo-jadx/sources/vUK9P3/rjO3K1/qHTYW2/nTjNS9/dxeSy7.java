package vUK9P3.rjO3K1.qHTYW2.nTjNS9;

/* JADX INFO: loaded from: classes2.dex */
public final class dxeSy7 {
    private final y8soF4 field;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public dxeSy7(vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.field = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7.<init>(vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findErrorLocations(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r6) throws vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getDegree()
            r1 = 1
            if (r0 != r1) goto L15
            int r6 = r6.getCoefficient(r1)
            int[] r6 = new int[]{r6}
            return r6
        L15:
            int[] r2 = new int[r0]
            r3 = 0
        L18:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r5.field
            int r4 = r4.getSize()
            if (r1 >= r4) goto L36
            if (r3 < r0) goto L23
            goto L36
        L23:
            int r4 = r6.evaluateAt(r1)
            if (r4 != 0) goto L33
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r5.field
            int r4 = r4.inverse(r1)
            r2[r3] = r4
            int r3 = r3 + 1
        L33:
            int r1 = r1 + 1
            goto L18
        L36:
            if (r3 != r0) goto L39
            return r2
        L39:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 r6 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3
            java.lang.String r0 = "nN2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7.findErrorLocations(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findErrorMagnitudes(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r10, int[] r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        La:
            if (r3 < r0) goto Ld
            return r1
        Ld:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r9.field
            r5 = r11[r3]
            int r4 = r4.inverse(r5)
            r5 = 1
            r6 = r2
        L17:
            if (r6 < r0) goto L40
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r6 = r9.field
            int r7 = r10.evaluateAt(r4)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r8 = r9.field
            int r5 = r8.inverse(r5)
            int r5 = r6.multiply(r7, r5)
            r1[r3] = r5
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r5 = r9.field
            int r5 = r5.getGeneratorBase()
            if (r5 == 0) goto L3d
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r5 = r9.field
            r6 = r1[r3]
            int r4 = r5.multiply(r6, r4)
            r1[r3] = r4
        L3d:
            int r3 = r3 + 1
            goto La
        L40:
            if (r3 == r6) goto L59
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r7 = r9.field
            r8 = r11[r6]
            int r7 = r7.multiply(r8, r4)
            r8 = r7 & 1
            if (r8 != 0) goto L51
            r7 = r7 | 1
            goto L53
        L51:
            r7 = r7 & (-2)
        L53:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r8 = r9.field
            int r5 = r8.multiply(r5, r7)
        L59:
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7.findErrorMagnitudes(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8, int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[] runEuclideanAlgorithm(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r10, vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r11, int r12) throws vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7.runEuclideanAlgorithm(vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8, vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8, int):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void decode(int[] r9, int r10) throws vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r0 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = r8.field
            r0.<init>(r1, r9)
            int[] r1 = new int[r10]
            r2 = 1
            r3 = 0
            r5 = r2
            r4 = r3
        L12:
            if (r4 < r10) goto L5e
            if (r5 == 0) goto L17
            return
        L17:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r0 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r8.field
            r0.<init>(r4, r1)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = r8.field
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r1 = r1.buildMonomial(r10, r2)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8[] r10 = r8.runEuclideanAlgorithm(r1, r0, r10)
            r0 = r10[r3]
            r10 = r10[r2]
            int[] r0 = r8.findErrorLocations(r0)
            int[] r10 = r8.findErrorMagnitudes(r10, r0)
        L34:
            int r1 = r0.length
            if (r3 < r1) goto L38
            return
        L38:
            int r1 = r9.length
            int r1 = r1 - r2
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r4 = r8.field
            r5 = r0[r3]
            int r4 = r4.log(r5)
            int r1 = r1 - r4
            if (r1 < 0) goto L52
            r4 = r9[r1]
            r5 = r10[r3]
            int r4 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.addOrSubtract(r4, r5)
            r9[r1] = r4
            int r3 = r3 + 1
            goto L34
        L52:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 r9 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3
            java.lang.String r10 = "nNA"
            java.lang.String r10 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r10)
            r9.<init>(r10)
            throw r9
        L5e:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r6 = r8.field
            int r7 = r6.getGeneratorBase()
            int r7 = r7 + r4
            int r6 = r6.exp(r7)
            int r6 = r0.evaluateAt(r6)
            int r7 = r10 + (-1)
            int r7 = r7 - r4
            r1[r7] = r6
            if (r6 == 0) goto L75
            r5 = r3
        L75:
            int r4 = r4 + 1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7.decode(int[], int):void");
    }
}
