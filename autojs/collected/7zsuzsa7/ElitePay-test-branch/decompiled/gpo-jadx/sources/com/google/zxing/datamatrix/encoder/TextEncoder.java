package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class TextEncoder extends C40Encoder {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.Encoder
    public int getEncodingMode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.TextEncoder.getEncodingMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    TextEncoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.TextEncoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    int encodeChar(char r5, java.lang.StringBuilder r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            r1 = 1
            if (r5 != r0) goto Lf
            r5 = 3
            r6.append(r5)
            return r1
        Lf:
            r0 = 48
            if (r5 < r0) goto L1e
            r0 = 57
            if (r5 > r0) goto L1e
            int r5 = r5 + (-44)
            char r5 = (char) r5
            r6.append(r5)
            return r1
        L1e:
            r0 = 97
            if (r5 < r0) goto L2d
            r0 = 122(0x7a, float:1.71E-43)
            if (r5 > r0) goto L2d
            int r5 = r5 + (-83)
            char r5 = (char) r5
            r6.append(r5)
            return r1
        L2d:
            r0 = 2
            if (r5 < 0) goto L3c
            r2 = 31
            if (r5 > r2) goto L3c
            r1 = 0
            r6.append(r1)
            r6.append(r5)
            return r0
        L3c:
            r2 = 33
            if (r5 < r2) goto L4d
            r3 = 47
            if (r5 > r3) goto L4d
            r6.append(r1)
            int r5 = r5 - r2
            char r5 = (char) r5
            r6.append(r5)
            return r0
        L4d:
            r2 = 58
            r3 = 64
            if (r5 < r2) goto L5f
            if (r5 > r3) goto L5f
            r6.append(r1)
            int r5 = r5 + (-43)
            char r5 = (char) r5
            r6.append(r5)
            return r0
        L5f:
            r2 = 91
            if (r5 < r2) goto L71
            r2 = 95
            if (r5 > r2) goto L71
            r6.append(r1)
            int r5 = r5 + (-69)
            char r5 = (char) r5
            r6.append(r5)
            return r0
        L71:
            r1 = 96
            if (r5 != r1) goto L7e
            r6.append(r0)
            int r5 = r5 - r1
            char r5 = (char) r5
            r6.append(r5)
            return r0
        L7e:
            r2 = 65
            if (r5 < r2) goto L8f
            r2 = 90
            if (r5 > r2) goto L8f
            r6.append(r0)
            int r5 = r5 - r3
            char r5 = (char) r5
            r6.append(r5)
            return r0
        L8f:
            r2 = 123(0x7b, float:1.72E-43)
            if (r5 < r2) goto La0
            r2 = 127(0x7f, float:1.78E-43)
            if (r5 > r2) goto La0
            r6.append(r0)
            int r5 = r5 - r1
            char r5 = (char) r5
            r6.append(r5)
            return r0
        La0:
            r1 = 128(0x80, float:1.8E-43)
            if (r5 < r1) goto Lb1
            java.lang.String r2 = "\u0001\u001e"
            r6.append(r2)
            int r5 = r5 - r1
            char r5 = (char) r5
            int r5 = r4.encodeChar(r5, r6)
            int r5 = r5 + r0
            return r5
        Lb1:
            com.google.zxing.datamatrix.encoder.HighLevelEncoder.illegalCharacter(r5)
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.TextEncoder.encodeChar(char, java.lang.StringBuilder):int");
    }
}
