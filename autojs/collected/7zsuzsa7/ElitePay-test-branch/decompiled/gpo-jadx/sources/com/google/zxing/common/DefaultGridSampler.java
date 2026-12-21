package com.google.zxing.common;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultGridSampler extends GridSampler {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultGridSampler() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.DefaultGridSampler.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.common.GridSampler
    public com.google.zxing.common.BitMatrix sampleGrid(com.google.zxing.common.BitMatrix r6, int r7, int r8, float r9, float r10, float r11, float r12, float r13, float r14, float r15, float r16, float r17, float r18, float r19, float r20, float r21, float r22, float r23, float r24) throws com.google.zxing.NotFoundException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.PerspectiveTransform r0 = com.google.zxing.common.PerspectiveTransform.quadrilateralToQuadrilateral(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = r5
            r2 = r6
            r3 = r7
            r4 = r8
            com.google.zxing.common.BitMatrix r0 = r5.sampleGrid(r6, r7, r8, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.DefaultGridSampler.sampleGrid(com.google.zxing.common.BitMatrix, int, int, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.common.GridSampler
    public com.google.zxing.common.BitMatrix sampleGrid(com.google.zxing.common.BitMatrix r9, int r10, int r11, com.google.zxing.common.PerspectiveTransform r12) throws com.google.zxing.NotFoundException {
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
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            r0.<init>(r10, r11)
            int r10 = r10 * 2
            float[] r1 = new float[r10]
            r2 = 0
            r3 = r2
        L14:
            if (r3 >= r11) goto L51
            float r4 = (float) r3
            r5 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r5
            r6 = r2
        L1b:
            if (r6 >= r10) goto L2a
            int r7 = r6 / 2
            float r7 = (float) r7
            float r7 = r7 + r5
            r1[r6] = r7
            int r7 = r6 + 1
            r1[r7] = r4
            int r6 = r6 + 2
            goto L1b
        L2a:
            r12.transformPoints(r1)
            checkAndNudgePoints(r9, r1)
            r4 = r2
        L31:
            if (r4 >= r10) goto L4e
            r5 = r1[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49
            int r5 = (int) r5     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49
            int r6 = r4 + 1
            r6 = r1[r6]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49
            int r6 = (int) r6     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49
            boolean r5 = r9.get(r5, r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49
            if (r5 == 0) goto L46
            int r5 = r4 / 2
            r0.set(r5, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49
        L46:
            int r4 = r4 + 2
            goto L31
        L49:
            com.google.zxing.NotFoundException r9 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r9
        L4e:
            int r3 = r3 + 1
            goto L14
        L51:
            return r0
        L52:
            com.google.zxing.NotFoundException r9 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.DefaultGridSampler.sampleGrid(com.google.zxing.common.BitMatrix, int, int, com.google.zxing.common.PerspectiveTransform):com.google.zxing.common.BitMatrix");
    }
}
