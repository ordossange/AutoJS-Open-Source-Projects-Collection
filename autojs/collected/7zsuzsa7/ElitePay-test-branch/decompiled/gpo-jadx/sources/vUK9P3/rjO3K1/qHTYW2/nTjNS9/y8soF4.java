package vUK9P3.rjO3K1.qHTYW2.nTjNS9;

/* JADX INFO: loaded from: classes2.dex */
public final class y8soF4 {
    public static final y8soF4 AZTEC_DATA_10;
    public static final y8soF4 AZTEC_DATA_12;
    public static final y8soF4 AZTEC_DATA_6;
    public static final y8soF4 AZTEC_DATA_8;
    public static final y8soF4 AZTEC_PARAM;
    public static final y8soF4 DATA_MATRIX_FIELD_256;
    public static final y8soF4 MAXICODE_FIELD_64;
    public static final y8soF4 QR_CODE_FIELD_256;
    private final int[] expTable;
    private final int generatorBase;
    private final int[] logTable;
    private final rfOcc8 one;
    private final int primitive;
    private final int size;
    private final rfOcc8 zero;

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
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4
            r1 = 4201(0x1069, float:5.887E-42)
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = 1
            r0.<init>(r1, r2, r3)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.AZTEC_DATA_12 = r0
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4
            r1 = 1033(0x409, float:1.448E-42)
            r2 = 1024(0x400, float:1.435E-42)
            r0.<init>(r1, r2, r3)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.AZTEC_DATA_10 = r0
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r0 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4
            r1 = 67
            r2 = 64
            r0.<init>(r1, r2, r3)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.AZTEC_DATA_6 = r0
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4
            r2 = 19
            r4 = 16
            r1.<init>(r2, r4, r3)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.AZTEC_PARAM = r1
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4
            r2 = 0
            r4 = 285(0x11d, float:4.0E-43)
            r5 = 256(0x100, float:3.59E-43)
            r1.<init>(r4, r5, r2)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.QR_CODE_FIELD_256 = r1
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4
            r2 = 301(0x12d, float:4.22E-43)
            r1.<init>(r2, r5, r3)
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.DATA_MATRIX_FIELD_256 = r1
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.AZTEC_DATA_8 = r1
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.MAXICODE_FIELD_64 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public y8soF4(int r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            r4.primitive = r5
            r4.size = r6
            r4.generatorBase = r7
            int[] r7 = new int[r6]
            r4.expTable = r7
            int[] r7 = new int[r6]
            r4.logTable = r7
            r7 = 1
            r0 = 0
            r2 = r7
            r1 = r0
        L1a:
            if (r1 < r6) goto L40
        L1c:
            int r5 = r6 + (-1)
            if (r0 < r5) goto L35
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r5 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            int[] r6 = new int[r7]
            r5.<init>(r4, r6)
            r4.zero = r5
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r5 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            int[] r6 = new int[]{r7}
            r5.<init>(r4, r6)
            r4.one = r5
            return
        L35:
            int[] r5 = r4.logTable
            int[] r1 = r4.expTable
            r1 = r1[r0]
            r5[r1] = r0
            int r0 = r0 + 1
            goto L1c
        L40:
            int[] r3 = r4.expTable
            r3[r1] = r2
            int r2 = r2 * 2
            if (r2 < r6) goto L4c
            r2 = r2 ^ r5
            int r3 = r6 + (-1)
            r2 = r2 & r3
        L4c:
            int r1 = r1 + 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.<init>(int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int addOrSubtract(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r1 ^ r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.addOrSubtract(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 buildMonomial(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L19
            if (r3 != 0) goto Lc
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r2 = r1.zero
            return r2
        Lc:
            int r2 = r2 + 1
            int[] r2 = new int[r2]
            r0 = 0
            r2[r0] = r3
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r3 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8
            r3.<init>(r1, r2)
            return r3
        L19:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.buildMonomial(int, int):vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int exp(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.expTable
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.exp(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getGeneratorBase() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.generatorBase
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.getGeneratorBase():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 getOne() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r0 = r1.one
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.getOne():vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.getSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 getZero() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8 r0 = r1.zero
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.getZero():vUK9P3.rjO3K1.qHTYW2.nTjNS9.rfOcc8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int inverse(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L15
            int[] r0 = r3.expTable
            int r1 = r3.size
            int[] r2 = r3.logTable
            r4 = r2[r4]
            int r1 = r1 - r4
            int r1 = r1 + (-1)
            r4 = r0[r1]
            return r4
        L15:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.inverse(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int log(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lc
            int[] r0 = r1.logTable
            r2 = r0[r2]
            return r2
        Lc:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.log(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int multiply(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1b
            if (r4 != 0) goto La
            goto L1b
        La:
            int[] r0 = r2.expTable
            int[] r1 = r2.logTable
            r3 = r1[r3]
            r4 = r1[r4]
            int r3 = r3 + r4
            int r4 = r2.size
            int r4 = r4 + (-1)
            int r3 = r3 % r4
            r3 = r0[r3]
            return r3
        L1b:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.multiply(int, int):int");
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
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "nNx"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            int r1 = r2.primitive
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 44
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.size
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.toString():java.lang.String");
    }
}
