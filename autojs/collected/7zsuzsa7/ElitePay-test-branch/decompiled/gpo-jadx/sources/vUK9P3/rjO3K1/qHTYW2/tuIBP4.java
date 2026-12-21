package vUK9P3.rjO3K1.qHTYW2;

import vUK9P3.rjO3K1.nCmOu5;

/* JADX INFO: loaded from: classes2.dex */
public class tuIBP4 extends nCmOu5 {
    private static final byte[] EMPTY;
    private static final int LUMINANCE_BITS = 5;
    private static final int LUMINANCE_BUCKETS = 32;
    private static final int LUMINANCE_SHIFT = 3;
    private final int[] buckets;
    private byte[] luminances;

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
            r0 = 0
            byte[] r0 = new byte[r0]
            vUK9P3.rjO3K1.qHTYW2.tuIBP4.EMPTY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public tuIBP4(vUK9P3.rjO3K1.lOBlb2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            byte[] r2 = vUK9P3.rjO3K1.qHTYW2.tuIBP4.EMPTY
            r1.luminances = r2
            r2 = 32
            int[] r2 = new int[r2]
            r1.buckets = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.<init>(vUK9P3.rjO3K1.lOBlb2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int estimateBlackPoint(int[] r9) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
            r5 = r4
        Lb:
            if (r2 < r0) goto L4b
            r2 = r1
            r3 = r2
        Lf:
            if (r1 < r0) goto L3e
            if (r5 <= r3) goto L14
            goto L17
        L14:
            r8 = r5
            r5 = r3
            r3 = r8
        L17:
            int r1 = r5 - r3
            int r0 = r0 / 16
            if (r1 <= r0) goto L39
            int r0 = r5 + (-1)
            r1 = -1
            r2 = r1
            r1 = r0
        L22:
            if (r0 > r3) goto L27
            int r9 = r1 << 3
            return r9
        L27:
            int r6 = r0 - r3
            int r6 = r6 * r6
            int r7 = r5 - r0
            int r6 = r6 * r7
            r7 = r9[r0]
            int r7 = r4 - r7
            int r6 = r6 * r7
            if (r6 <= r2) goto L36
            r1 = r0
            r2 = r6
        L36:
            int r0 = r0 + (-1)
            goto L22
        L39:
            vUK9P3.rjO3K1.a1Rqz6 r9 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r9
        L3e:
            int r6 = r1 - r5
            r7 = r9[r1]
            int r7 = r7 * r6
            int r7 = r7 * r6
            if (r7 <= r2) goto L48
            r3 = r1
            r2 = r7
        L48:
            int r1 = r1 + 1
            goto Lf
        L4b:
            r6 = r9[r2]
            if (r6 <= r3) goto L51
            r5 = r2
            r3 = r6
        L51:
            if (r6 <= r4) goto L54
            r4 = r6
        L54:
            int r2 = r2 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.estimateBlackPoint(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initArrays(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r2.luminances
            int r0 = r0.length
            if (r0 >= r3) goto Le
            byte[] r3 = new byte[r3]
            r2.luminances = r3
        Le:
            r3 = 0
            r0 = r3
        L10:
            r1 = 32
            if (r0 < r1) goto L15
            return
        L15:
            int[] r1 = r2.buckets
            r1[r0] = r3
            int r0 = r0 + 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.initArrays(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.nCmOu5
    public vUK9P3.rjO3K1.nCmOu5 createBinarizer(vUK9P3.rjO3K1.lOBlb2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.tuIBP4 r0 = new vUK9P3.rjO3K1.qHTYW2.tuIBP4
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.createBinarizer(vUK9P3.rjO3K1.lOBlb2):vUK9P3.rjO3K1.nCmOu5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.nCmOu5
    public vUK9P3.rjO3K1.qHTYW2.fV5820 getBlackMatrix() throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.lOBlb2 r0 = r13.getLuminanceSource()
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            vUK9P3.rjO3K1.qHTYW2.fV5820 r3 = new vUK9P3.rjO3K1.qHTYW2.fV5820
            r3.<init>(r1, r2)
            r13.initArrays(r1)
            int[] r4 = r13.buckets
            r5 = 1
            r6 = r5
        L1d:
            r7 = 5
            if (r6 < r7) goto L43
            int r8 = estimateBlackPoint(r4)
            byte[] r9 = r0.getMatrix()
            r10 = 0
            r11 = r10
        L2a:
            if (r11 < r2) goto L2d
            return r3
        L2d:
            int r12 = r11 * r1
            r0 = r10
        L30:
            if (r0 < r1) goto L35
            int r11 = r11 + 1
            goto L2a
        L35:
            int r4 = r12 + r0
            r4 = r9[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            if (r4 >= r8) goto L40
            r3.set(r0, r11)
        L40:
            int r0 = r0 + 1
            goto L30
        L43:
            int r8 = r2 * r6
            int r8 = r8 / r7
            byte[] r9 = r13.luminances
            byte[] r8 = r0.getRow(r8, r9)
            int r9 = r1 * 4
            int r9 = r9 / r7
            int r7 = r1 / 5
        L51:
            if (r7 < r9) goto L56
            int r6 = r6 + 1
            goto L1d
        L56:
            r10 = r8[r7]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 >> 3
            r11 = r4[r10]
            int r11 = r11 + r5
            r4[r10] = r11
            int r7 = r7 + 1
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.getBlackMatrix():vUK9P3.rjO3K1.qHTYW2.fV5820");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.nCmOu5
    public vUK9P3.rjO3K1.qHTYW2.sZvA89 getBlackRow(int r11, vUK9P3.rjO3K1.qHTYW2.sZvA89 r12) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.lOBlb2 r0 = r10.getLuminanceSource()
            int r1 = r0.getWidth()
            if (r12 == 0) goto L1a
            int r2 = r12.getSize()
            if (r2 >= r1) goto L16
            goto L1a
        L16:
            r12.clear()
            goto L1f
        L1a:
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r12 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r12.<init>(r1)
        L1f:
            r10.initArrays(r1)
            byte[] r2 = r10.luminances
            byte[] r11 = r0.getRow(r11, r2)
            int[] r0 = r10.buckets
            r2 = 0
            r3 = r2
        L2c:
            r4 = 3
            r5 = 1
            if (r3 < r1) goto L6b
            int r6 = estimateBlackPoint(r0)
            if (r1 >= r4) goto L45
        L36:
            if (r2 < r1) goto L39
            goto L55
        L39:
            r0 = r11[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 >= r6) goto L42
            r12.set(r2)
        L42:
            int r2 = r2 + 1
            goto L36
        L45:
            r0 = r11[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2 = r11[r5]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = r5
            r9 = r2
            r2 = r0
            r0 = r9
        L51:
            int r4 = r1 + (-1)
            if (r3 < r4) goto L56
        L55:
            return r12
        L56:
            int r4 = r3 + 1
            r7 = r11[r4]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r8 = r0 * 4
            int r8 = r8 - r2
            int r8 = r8 - r7
            int r8 = r8 / 2
            if (r8 >= r6) goto L67
            r12.set(r3)
        L67:
            r2 = r0
            r3 = r4
            r0 = r7
            goto L51
        L6b:
            r6 = r11[r3]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r4 = r6 >> 3
            r6 = r0[r4]
            int r6 = r6 + r5
            r0[r4] = r6
            int r3 = r3 + 1
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.tuIBP4.getBlackRow(int, vUK9P3.rjO3K1.qHTYW2.sZvA89):vUK9P3.rjO3K1.qHTYW2.sZvA89");
    }
}
