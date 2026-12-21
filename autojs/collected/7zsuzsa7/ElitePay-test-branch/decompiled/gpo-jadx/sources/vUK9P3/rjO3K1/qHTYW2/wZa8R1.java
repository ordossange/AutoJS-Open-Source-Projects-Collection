package vUK9P3.rjO3K1.qHTYW2;

import vUK9P3.rjO3K1.a1Rqz6;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wZa8R1 {
    private static wZa8R1 gridSampler;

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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.g1WA12 r0 = new vUK9P3.rjO3K1.qHTYW2.g1WA12
            r0.<init>()
            vUK9P3.rjO3K1.qHTYW2.wZa8R1.gridSampler = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.wZa8R1.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public wZa8R1() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.wZa8R1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static void checkAndNudgePoints(vUK9P3.rjO3K1.qHTYW2.fV5820 r9, float[] r10) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.getWidth()
            int r9 = r9.getHeight()
            r1 = 1
            r2 = 0
            r4 = r1
            r3 = r2
        L11:
            int r5 = r10.length
            r6 = 0
            r7 = -1
            if (r3 >= r5) goto L4e
            if (r4 != 0) goto L19
            goto L4e
        L19:
            r4 = r10[r3]
            int r4 = (int) r4
            int r5 = r3 + 1
            r8 = r10[r5]
            int r8 = (int) r8
            if (r4 < r7) goto L49
            if (r4 > r0) goto L49
            if (r8 < r7) goto L49
            if (r8 > r9) goto L49
            if (r4 != r7) goto L2f
            r10[r3] = r6
        L2d:
            r4 = r1
            goto L38
        L2f:
            if (r4 != r0) goto L37
            int r4 = r0 + (-1)
            float r4 = (float) r4
            r10[r3] = r4
            goto L2d
        L37:
            r4 = r2
        L38:
            if (r8 != r7) goto L3e
            r10[r5] = r6
        L3c:
            r4 = r1
            goto L46
        L3e:
            if (r8 != r9) goto L46
            int r4 = r9 + (-1)
            float r4 = (float) r4
            r10[r5] = r4
            goto L3c
        L46:
            int r3 = r3 + 2
            goto L11
        L49:
            vUK9P3.rjO3K1.a1Rqz6 r9 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r9
        L4e:
            int r3 = r10.length
            int r3 = r3 + (-2)
            r4 = r1
        L52:
            if (r3 < 0) goto L8c
            if (r4 != 0) goto L57
            goto L8c
        L57:
            r4 = r10[r3]
            int r4 = (int) r4
            int r5 = r3 + 1
            r8 = r10[r5]
            int r8 = (int) r8
            if (r4 < r7) goto L87
            if (r4 > r0) goto L87
            if (r8 < r7) goto L87
            if (r8 > r9) goto L87
            if (r4 != r7) goto L6d
            r10[r3] = r6
        L6b:
            r4 = r1
            goto L76
        L6d:
            if (r4 != r0) goto L75
            int r4 = r0 + (-1)
            float r4 = (float) r4
            r10[r3] = r4
            goto L6b
        L75:
            r4 = r2
        L76:
            if (r8 != r7) goto L7c
            r10[r5] = r6
        L7a:
            r4 = r1
            goto L84
        L7c:
            if (r8 != r9) goto L84
            int r4 = r9 + (-1)
            float r4 = (float) r4
            r10[r5] = r4
            goto L7a
        L84:
            int r3 = r3 + (-2)
            goto L52
        L87:
            vUK9P3.rjO3K1.a1Rqz6 r9 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r9
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.wZa8R1.checkAndNudgePoints(vUK9P3.rjO3K1.qHTYW2.fV5820, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.qHTYW2.wZa8R1 getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.wZa8R1 r0 = vUK9P3.rjO3K1.qHTYW2.wZa8R1.gridSampler
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.wZa8R1.getInstance():vUK9P3.rjO3K1.qHTYW2.wZa8R1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setGridSampler(vUK9P3.rjO3K1.qHTYW2.wZa8R1 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.wZa8R1.gridSampler = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.wZa8R1.setGridSampler(vUK9P3.rjO3K1.qHTYW2.wZa8R1):void");
    }

    public abstract fV5820 sampleGrid(fV5820 fv5820, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws a1Rqz6;

    public abstract fV5820 sampleGrid(fV5820 fv5820, int i, int i2, kBGDC4 kbgdc4) throws a1Rqz6;
}
