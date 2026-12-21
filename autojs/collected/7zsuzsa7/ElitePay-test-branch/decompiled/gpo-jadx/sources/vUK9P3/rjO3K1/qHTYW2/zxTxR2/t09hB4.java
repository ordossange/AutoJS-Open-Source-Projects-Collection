package vUK9P3.rjO3K1.qHTYW2.zxTxR2;

import vUK9P3.rjO3K1.qHTYW2.fV5820;

/* JADX INFO: loaded from: classes2.dex */
public final class t09hB4 {
    private static final int CORR = 1;
    private static final int INIT_SIZE = 10;
    private final int downInit;
    private final int height;
    private final fV5820 image;
    private final int leftInit;
    private final int rightInit;
    private final int upInit;
    private final int width;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public t09hB4(vUK9P3.rjO3K1.qHTYW2.fV5820 r4) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getWidth()
            int r0 = r0 / 2
            int r1 = r4.getHeight()
            int r1 = r1 / 2
            r2 = 10
            r3.<init>(r4, r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.zxTxR2.t09hB4.<init>(vUK9P3.rjO3K1.qHTYW2.fV5820):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public t09hB4(vUK9P3.rjO3K1.qHTYW2.fV5820 r4, int r5, int r6, int r7) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.image = r4
            int r0 = r4.getHeight()
            r3.height = r0
            int r4 = r4.getWidth()
            r3.width = r4
            int r5 = r5 / 2
            int r1 = r6 - r5
            r3.leftInit = r1
            int r6 = r6 + r5
            r3.rightInit = r6
            int r2 = r7 - r5
            r3.upInit = r2
            int r7 = r7 + r5
            r3.downInit = r7
            if (r2 < 0) goto L2f
            if (r1 < 0) goto L2f
            if (r7 >= r0) goto L2f
            if (r6 >= r4) goto L2f
            return
        L2f:
            vUK9P3.rjO3K1.a1Rqz6 r4 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.zxTxR2.t09hB4.<init>(vUK9P3.rjO3K1.qHTYW2.fV5820, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.rjO3K1.czfy12[] centerEdges(vUK9P3.rjO3K1.czfy12 r12, vUK9P3.rjO3K1.czfy12 r13, vUK9P3.rjO3K1.czfy12 r14, vUK9P3.rjO3K1.czfy12 r15) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r12.getX()
            float r12 = r12.getY()
            float r1 = r13.getX()
            float r13 = r13.getY()
            float r2 = r14.getX()
            float r14 = r14.getY()
            float r3 = r15.getX()
            float r15 = r15.getY()
            int r4 = r11.width
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            r9 = 4
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r4 >= 0) goto L5d
            vUK9P3.rjO3K1.czfy12[] r4 = new vUK9P3.rjO3K1.czfy12[r9]
            vUK9P3.rjO3K1.czfy12 r9 = new vUK9P3.rjO3K1.czfy12
            float r3 = r3 - r10
            float r15 = r15 + r10
            r9.<init>(r3, r15)
            r4[r8] = r9
            vUK9P3.rjO3K1.czfy12 r15 = new vUK9P3.rjO3K1.czfy12
            float r1 = r1 + r10
            float r13 = r13 + r10
            r15.<init>(r1, r13)
            r4[r7] = r15
            vUK9P3.rjO3K1.czfy12 r13 = new vUK9P3.rjO3K1.czfy12
            float r2 = r2 - r10
            float r14 = r14 - r10
            r13.<init>(r2, r14)
            r4[r6] = r13
            vUK9P3.rjO3K1.czfy12 r13 = new vUK9P3.rjO3K1.czfy12
            float r0 = r0 + r10
            float r12 = r12 - r10
            r13.<init>(r0, r12)
            r4[r5] = r13
            return r4
        L5d:
            vUK9P3.rjO3K1.czfy12[] r4 = new vUK9P3.rjO3K1.czfy12[r9]
            vUK9P3.rjO3K1.czfy12 r9 = new vUK9P3.rjO3K1.czfy12
            float r3 = r3 + r10
            float r15 = r15 + r10
            r9.<init>(r3, r15)
            r4[r8] = r9
            vUK9P3.rjO3K1.czfy12 r15 = new vUK9P3.rjO3K1.czfy12
            float r1 = r1 + r10
            float r13 = r13 - r10
            r15.<init>(r1, r13)
            r4[r7] = r15
            vUK9P3.rjO3K1.czfy12 r13 = new vUK9P3.rjO3K1.czfy12
            float r2 = r2 - r10
            float r14 = r14 + r10
            r13.<init>(r2, r14)
            r4[r6] = r13
            vUK9P3.rjO3K1.czfy12 r13 = new vUK9P3.rjO3K1.czfy12
            float r0 = r0 - r10
            float r12 = r12 - r10
            r13.<init>(r0, r12)
            r4[r5] = r13
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.zxTxR2.t09hB4.centerEdges(vUK9P3.rjO3K1.czfy12, vUK9P3.rjO3K1.czfy12, vUK9P3.rjO3K1.czfy12, vUK9P3.rjO3K1.czfy12):vUK9P3.rjO3K1.czfy12[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean containsBlackPoint(int r2, int r3, int r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 == 0) goto L17
        L8:
            if (r2 <= r3) goto Lb
            goto L19
        Lb:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r5 = r1.image
            boolean r5 = r5.get(r2, r4)
            if (r5 == 0) goto L14
            return r0
        L14:
            int r2 = r2 + 1
            goto L8
        L17:
            if (r2 <= r3) goto L1b
        L19:
            r2 = 0
            return r2
        L1b:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r5 = r1.image
            boolean r5 = r5.get(r4, r2)
            if (r5 == 0) goto L24
            return r0
        L24:
            int r2 = r2 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.zxTxR2.t09hB4.containsBlackPoint(int, int, int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.rjO3K1.czfy12 getBlackPointOnSegment(float r6, float r7, float r8, float r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = vUK9P3.rjO3K1.qHTYW2.zxTxR2.nmhcV2.distance(r6, r7, r8, r9)
            int r0 = vUK9P3.rjO3K1.qHTYW2.zxTxR2.nmhcV2.round(r0)
            float r8 = r8 - r6
            float r1 = (float) r0
            float r8 = r8 / r1
            float r9 = r9 - r7
            float r9 = r9 / r1
            r1 = 0
        L13:
            if (r1 < r0) goto L17
            r6 = 0
            return r6
        L17:
            float r2 = (float) r1
            float r3 = r2 * r8
            float r3 = r3 + r6
            int r3 = vUK9P3.rjO3K1.qHTYW2.zxTxR2.nmhcV2.round(r3)
            float r2 = r2 * r9
            float r2 = r2 + r7
            int r2 = vUK9P3.rjO3K1.qHTYW2.zxTxR2.nmhcV2.round(r2)
            vUK9P3.rjO3K1.qHTYW2.fV5820 r4 = r5.image
            boolean r4 = r4.get(r3, r2)
            if (r4 == 0) goto L35
            vUK9P3.rjO3K1.czfy12 r6 = new vUK9P3.rjO3K1.czfy12
            float r7 = (float) r3
            float r8 = (float) r2
            r6.<init>(r7, r8)
            return r6
        L35:
            int r1 = r1 + 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.zxTxR2.t09hB4.getBlackPointOnSegment(float, float, float, float):vUK9P3.rjO3K1.czfy12");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.rjO3K1.czfy12[] detect() throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.zxTxR2.t09hB4.detect():vUK9P3.rjO3K1.czfy12[]");
    }
}
