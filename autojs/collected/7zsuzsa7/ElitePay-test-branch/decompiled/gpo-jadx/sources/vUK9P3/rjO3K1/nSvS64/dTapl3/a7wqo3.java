package vUK9P3.rjO3K1.nSvS64.dTapl3;

/* JADX INFO: loaded from: classes2.dex */
final class a7wqo3 {
    private final byte[] codewords;
    private final int numDataCodewords;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private a7wqo3(int r2, byte[] r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.numDataCodewords = r2
            r1.codewords = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3.<init>(int, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3[] getDataBlocks(byte[] r12, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r13, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.length
            int r1 = r13.getTotalCodewords()
            if (r0 != r1) goto Lb8
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7$r9LNu9 r13 = r13.getECBlocksForLevel(r14)
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7$gRIvL7[] r14 = r13.getECBlocks()
            int r0 = r14.length
            r1 = 0
            r2 = r1
            r3 = r2
        L18:
            if (r2 < r0) goto Lad
            vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3[] r4 = new vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3[r3]
            int r5 = r14.length
            r0 = r1
            r6 = r0
        L1f:
            if (r6 < r5) goto L89
            r14 = r4[r1]
            byte[] r14 = r14.codewords
            int r2 = r14.length
            int r3 = r3 + (-1)
        L28:
            if (r3 >= 0) goto L2b
            goto L32
        L2b:
            r14 = r4[r3]
            byte[] r14 = r14.codewords
            int r14 = r14.length
            if (r14 != r2) goto L86
        L32:
            int r14 = r3 + 1
            int r13 = r13.getECCodewordsPerBlock()
            int r5 = r2 - r13
            r13 = r1
            r6 = r13
        L3c:
            if (r6 < r5) goto L72
            r2 = r14
        L3f:
            if (r2 < r0) goto L64
            r2 = r4[r1]
            byte[] r2 = r2.codewords
            int r3 = r2.length
            r6 = r5
        L47:
            if (r6 < r3) goto L4a
            return r4
        L4a:
            r2 = r1
        L4b:
            if (r2 < r0) goto L50
            int r6 = r6 + 1
            goto L47
        L50:
            if (r2 >= r14) goto L54
            r5 = r6
            goto L56
        L54:
            int r5 = r6 + 1
        L56:
            r7 = r4[r2]
            byte[] r7 = r7.codewords
            int r8 = r13 + 1
            r13 = r12[r13]
            r7[r5] = r13
            int r2 = r2 + 1
            r13 = r8
            goto L4b
        L64:
            r3 = r4[r2]
            byte[] r3 = r3.codewords
            int r6 = r13 + 1
            r13 = r12[r13]
            r3[r5] = r13
            int r2 = r2 + 1
            r13 = r6
            goto L3f
        L72:
            r2 = r1
        L73:
            if (r2 < r0) goto L78
            int r6 = r6 + 1
            goto L3c
        L78:
            r3 = r4[r2]
            byte[] r3 = r3.codewords
            int r7 = r13 + 1
            r13 = r12[r13]
            r3[r6] = r13
            int r2 = r2 + 1
            r13 = r7
            goto L73
        L86:
            int r3 = r3 + (-1)
            goto L28
        L89:
            r7 = r14[r6]
            r2 = r1
        L8c:
            int r8 = r7.getCount()
            if (r2 < r8) goto L95
            int r6 = r6 + 1
            goto L1f
        L95:
            int r8 = r7.getDataCodewords()
            int r9 = r13.getECCodewordsPerBlock()
            int r9 = r9 + r8
            int r10 = r0 + 1
            vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3 r11 = new vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3
            byte[] r9 = new byte[r9]
            r11.<init>(r8, r9)
            r4[r0] = r11
            int r2 = r2 + 1
            r0 = r10
            goto L8c
        Lad:
            r4 = r14[r2]
            int r4 = r4.getCount()
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L18
        Lb8:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3.getDataBlocks(byte[], vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4):vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte[] getCodewords() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r1.codewords
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3.getCodewords():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getNumDataCodewords() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.numDataCodewords
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3.getNumDataCodewords():int");
    }
}
