package com.google.zxing.datamatrix.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class DataBlock {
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
    private DataBlock(int r2, byte[] r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DataBlock.<init>(int, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.datamatrix.decoder.DataBlock[] getDataBlocks(byte[] r13, com.google.zxing.datamatrix.decoder.Version r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.datamatrix.decoder.Version$ECBlocks r0 = r14.getECBlocks()
            com.google.zxing.datamatrix.decoder.Version$ECB[] r1 = r0.getECBlocks()
            int r2 = r1.length
            r3 = 0
            r4 = r3
            r5 = r4
        L11:
            if (r4 >= r2) goto L1d
            r6 = r1[r4]
            int r6 = r6.getCount()
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L11
        L1d:
            com.google.zxing.datamatrix.decoder.DataBlock[] r2 = new com.google.zxing.datamatrix.decoder.DataBlock[r5]
            int r4 = r1.length
            r5 = r3
            r6 = r5
        L22:
            if (r5 >= r4) goto L48
            r7 = r1[r5]
            r8 = r3
        L27:
            int r9 = r7.getCount()
            if (r8 >= r9) goto L45
            int r9 = r7.getDataCodewords()
            int r10 = r0.getECCodewords()
            int r10 = r10 + r9
            int r11 = r6 + 1
            com.google.zxing.datamatrix.decoder.DataBlock r12 = new com.google.zxing.datamatrix.decoder.DataBlock
            byte[] r10 = new byte[r10]
            r12.<init>(r9, r10)
            r2[r6] = r12
            int r8 = r8 + 1
            r6 = r11
            goto L27
        L45:
            int r5 = r5 + 1
            goto L22
        L48:
            r1 = r2[r3]
            byte[] r1 = r1.codewords
            int r1 = r1.length
            int r0 = r0.getECCodewords()
            int r1 = r1 - r0
            int r0 = r1 + (-1)
            r4 = r3
            r5 = r4
        L56:
            if (r4 >= r0) goto L6c
            r7 = r3
        L59:
            if (r7 >= r6) goto L69
            r8 = r2[r7]
            byte[] r8 = r8.codewords
            int r9 = r5 + 1
            r5 = r13[r5]
            r8[r4] = r5
            int r7 = r7 + 1
            r5 = r9
            goto L59
        L69:
            int r4 = r4 + 1
            goto L56
        L6c:
            int r14 = r14.getVersionNumber()
            r4 = 24
            if (r14 != r4) goto L76
            r14 = 1
            goto L77
        L76:
            r14 = r3
        L77:
            if (r14 == 0) goto L7c
            r4 = 8
            goto L7d
        L7c:
            r4 = r6
        L7d:
            r7 = r3
        L7e:
            if (r7 >= r4) goto L8e
            r8 = r2[r7]
            byte[] r8 = r8.codewords
            int r9 = r5 + 1
            r5 = r13[r5]
            r8[r0] = r5
            int r7 = r7 + 1
            r5 = r9
            goto L7e
        L8e:
            r0 = r2[r3]
            byte[] r0 = r0.codewords
            int r0 = r0.length
        L93:
            if (r1 >= r0) goto Lb9
            r4 = r3
        L96:
            if (r4 >= r6) goto Lb6
            if (r14 == 0) goto L9e
            int r7 = r4 + 8
            int r7 = r7 % r6
            goto L9f
        L9e:
            r7 = r4
        L9f:
            if (r14 == 0) goto La7
            r8 = 7
            if (r7 <= r8) goto La7
            int r8 = r1 + (-1)
            goto La8
        La7:
            r8 = r1
        La8:
            r7 = r2[r7]
            byte[] r7 = r7.codewords
            int r9 = r5 + 1
            r5 = r13[r5]
            r7[r8] = r5
            int r4 = r4 + 1
            r5 = r9
            goto L96
        Lb6:
            int r1 = r1 + 1
            goto L93
        Lb9:
            int r13 = r13.length
            if (r5 != r13) goto Lbd
            return r2
        Lbd:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            r13.<init>()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DataBlock.getDataBlocks(byte[], com.google.zxing.datamatrix.decoder.Version):com.google.zxing.datamatrix.decoder.DataBlock[]");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DataBlock.getNumDataCodewords():int");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DataBlock.getCodewords():byte[]");
    }
}
