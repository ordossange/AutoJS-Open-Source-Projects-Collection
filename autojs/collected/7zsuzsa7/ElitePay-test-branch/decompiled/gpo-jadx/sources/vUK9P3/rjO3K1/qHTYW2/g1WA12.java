package vUK9P3.rjO3K1.qHTYW2;

/* JADX INFO: loaded from: classes2.dex */
public final class g1WA12 extends wZa8R1 {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public g1WA12() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.g1WA12.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.qHTYW2.wZa8R1
    public vUK9P3.rjO3K1.qHTYW2.fV5820 sampleGrid(vUK9P3.rjO3K1.qHTYW2.fV5820 r6, int r7, int r8, float r9, float r10, float r11, float r12, float r13, float r14, float r15, float r16, float r17, float r18, float r19, float r20, float r21, float r22, float r23, float r24) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.kBGDC4 r0 = vUK9P3.rjO3K1.qHTYW2.kBGDC4.quadrilateralToQuadrilateral(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = r5
            r2 = r6
            r3 = r7
            r4 = r8
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r5.sampleGrid(r6, r7, r8, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.g1WA12.sampleGrid(vUK9P3.rjO3K1.qHTYW2.fV5820, int, int, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float):vUK9P3.rjO3K1.qHTYW2.fV5820");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.qHTYW2.wZa8R1
    public vUK9P3.rjO3K1.qHTYW2.fV5820 sampleGrid(vUK9P3.rjO3K1.qHTYW2.fV5820 r9, int r10, int r11, vUK9P3.rjO3K1.qHTYW2.kBGDC4 r12) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 <= 0) goto L52
            if (r11 <= 0) goto L52
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = new vUK9P3.rjO3K1.qHTYW2.fV5820
            r0.<init>(r10, r11)
            int r10 = r10 * 2
            float[] r1 = new float[r10]
            r2 = 0
            r3 = r2
        L14:
            if (r3 < r11) goto L17
            return r0
        L17:
            float r4 = (float) r3
            r5 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r5
            r6 = r2
        L1c:
            if (r6 < r10) goto L45
            r12.transformPoints(r1)
            checkAndNudgePoints(r9, r1)
            r4 = r2
        L25:
            if (r4 < r10) goto L2a
            int r3 = r3 + 1
            goto L14
        L2a:
            r5 = r1[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L40
            int r5 = (int) r5     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L40
            int r6 = r4 + 1
            r6 = r1[r6]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L40
            int r6 = (int) r6     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L40
            boolean r5 = r9.get(r5, r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L40
            if (r5 == 0) goto L3d
            int r5 = r4 / 2
            r0.set(r5, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L40
        L3d:
            int r4 = r4 + 2
            goto L25
        L40:
            vUK9P3.rjO3K1.a1Rqz6 r9 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r9
        L45:
            int r7 = r6 / 2
            float r7 = (float) r7
            float r7 = r7 + r5
            r1[r6] = r7
            int r7 = r6 + 1
            r1[r7] = r4
            int r6 = r6 + 2
            goto L1c
        L52:
            vUK9P3.rjO3K1.a1Rqz6 r9 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.g1WA12.sampleGrid(vUK9P3.rjO3K1.qHTYW2.fV5820, int, int, vUK9P3.rjO3K1.qHTYW2.kBGDC4):vUK9P3.rjO3K1.qHTYW2.fV5820");
    }
}
