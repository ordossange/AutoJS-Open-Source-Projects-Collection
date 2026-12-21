package com.google.zxing.qrcode.decoder;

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DataBlock.<init>(int, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.qrcode.decoder.DataBlock[] getDataBlocks(byte[] r12, com.google.zxing.qrcode.decoder.Version r13, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.length
            int r1 = r13.getTotalCodewords()
            if (r0 != r1) goto Lb5
            com.google.zxing.qrcode.decoder.Version$ECBlocks r13 = r13.getECBlocksForLevel(r14)
            com.google.zxing.qrcode.decoder.Version$ECB[] r14 = r13.getECBlocks()
            int r0 = r14.length
            r1 = 0
            r2 = r1
            r3 = r2
        L18:
            if (r2 >= r0) goto L24
            r4 = r14[r2]
            int r4 = r4.getCount()
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L18
        L24:
            com.google.zxing.qrcode.decoder.DataBlock[] r0 = new com.google.zxing.qrcode.decoder.DataBlock[r3]
            int r2 = r14.length
            r4 = r1
            r5 = r4
        L29:
            if (r4 >= r2) goto L4f
            r6 = r14[r4]
            r7 = r1
        L2e:
            int r8 = r6.getCount()
            if (r7 >= r8) goto L4c
            int r8 = r6.getDataCodewords()
            int r9 = r13.getECCodewordsPerBlock()
            int r9 = r9 + r8
            int r10 = r5 + 1
            com.google.zxing.qrcode.decoder.DataBlock r11 = new com.google.zxing.qrcode.decoder.DataBlock
            byte[] r9 = new byte[r9]
            r11.<init>(r8, r9)
            r0[r5] = r11
            int r7 = r7 + 1
            r5 = r10
            goto L2e
        L4c:
            int r4 = r4 + 1
            goto L29
        L4f:
            r14 = r0[r1]
            byte[] r14 = r14.codewords
            int r14 = r14.length
            int r3 = r3 + (-1)
        L56:
            if (r3 < 0) goto L63
            r2 = r0[r3]
            byte[] r2 = r2.codewords
            int r2 = r2.length
            if (r2 != r14) goto L60
            goto L63
        L60:
            int r3 = r3 + (-1)
            goto L56
        L63:
            int r3 = r3 + 1
            int r13 = r13.getECCodewordsPerBlock()
            int r14 = r14 - r13
            r13 = r1
            r2 = r13
        L6c:
            if (r13 >= r14) goto L82
            r4 = r1
        L6f:
            if (r4 >= r5) goto L7f
            r6 = r0[r4]
            byte[] r6 = r6.codewords
            int r7 = r2 + 1
            r2 = r12[r2]
            r6[r13] = r2
            int r4 = r4 + 1
            r2 = r7
            goto L6f
        L7f:
            int r13 = r13 + 1
            goto L6c
        L82:
            r13 = r3
        L83:
            if (r13 >= r5) goto L93
            r4 = r0[r13]
            byte[] r4 = r4.codewords
            int r6 = r2 + 1
            r2 = r12[r2]
            r4[r14] = r2
            int r13 = r13 + 1
            r2 = r6
            goto L83
        L93:
            r13 = r0[r1]
            byte[] r13 = r13.codewords
            int r13 = r13.length
        L98:
            if (r14 >= r13) goto Lb4
            r4 = r1
        L9b:
            if (r4 >= r5) goto Lb1
            if (r4 >= r3) goto La1
            r6 = r14
            goto La3
        La1:
            int r6 = r14 + 1
        La3:
            r7 = r0[r4]
            byte[] r7 = r7.codewords
            int r8 = r2 + 1
            r2 = r12[r2]
            r7[r6] = r2
            int r4 = r4 + 1
            r2 = r8
            goto L9b
        Lb1:
            int r14 = r14 + 1
            goto L98
        Lb4:
            return r0
        Lb5:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DataBlock.getDataBlocks(byte[], com.google.zxing.qrcode.decoder.Version, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel):com.google.zxing.qrcode.decoder.DataBlock[]");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DataBlock.getNumDataCodewords():int");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DataBlock.getCodewords():byte[]");
    }
}
