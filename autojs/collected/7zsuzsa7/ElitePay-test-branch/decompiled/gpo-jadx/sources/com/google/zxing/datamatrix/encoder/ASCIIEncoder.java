package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class ASCIIEncoder implements Encoder {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public int getEncodingMode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ASCIIEncoder.getEncodingMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ASCIIEncoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ASCIIEncoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public void encode(com.google.zxing.datamatrix.encoder.EncoderContext r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r7.getMessage()
            int r1 = r7.pos
            int r0 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.determineConsecutiveDigitCount(r0, r1)
            r1 = 1
            r2 = 2
            if (r0 < r2) goto L36
            java.lang.String r0 = r7.getMessage()
            int r3 = r7.pos
            char r0 = r0.charAt(r3)
            java.lang.String r3 = r7.getMessage()
            int r4 = r7.pos
            int r4 = r4 + r1
            char r1 = r3.charAt(r4)
            char r0 = encodeASCIIDigits(r0, r1)
            r7.writeCodeword(r0)
            int r0 = r7.pos
            int r0 = r0 + r2
            r7.pos = r0
            goto Lbe
        L36:
            char r0 = r7.getCurrentChar()
            java.lang.String r3 = r7.getMessage()
            int r4 = r7.pos
            int r5 = r6.getEncodingMode()
            int r3 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.lookAheadTest(r3, r4, r5)
            int r4 = r6.getEncodingMode()
            if (r3 == r4) goto L9d
            if (r3 == r1) goto L94
            if (r3 == r2) goto L8b
            r0 = 3
            if (r3 == r0) goto L82
            r0 = 4
            if (r3 == r0) goto L79
            r0 = 5
            if (r3 != r0) goto L64
            r1 = 231(0xe7, float:3.24E-43)
            r7.writeCodeword(r1)
            r7.signalEncoderChange(r0)
            return
        L64:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Illegal mode: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L79:
            r1 = 240(0xf0, float:3.36E-43)
            r7.writeCodeword(r1)
            r7.signalEncoderChange(r0)
            goto Lbe
        L82:
            r1 = 238(0xee, float:3.34E-43)
            r7.writeCodeword(r1)
            r7.signalEncoderChange(r0)
            goto Lbe
        L8b:
            r0 = 239(0xef, float:3.35E-43)
            r7.writeCodeword(r0)
            r7.signalEncoderChange(r2)
            goto Lbe
        L94:
            r0 = 230(0xe6, float:3.22E-43)
            r7.writeCodeword(r0)
            r7.signalEncoderChange(r1)
            return
        L9d:
            boolean r2 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.isExtendedASCII(r0)
            if (r2 == 0) goto Lb4
            r2 = 235(0xeb, float:3.3E-43)
            r7.writeCodeword(r2)
            int r0 = r0 + (-127)
            char r0 = (char) r0
            r7.writeCodeword(r0)
            int r0 = r7.pos
            int r0 = r0 + r1
            r7.pos = r0
            goto Lbe
        Lb4:
            int r0 = r0 + r1
            char r0 = (char) r0
            r7.writeCodeword(r0)
            int r0 = r7.pos
            int r0 = r0 + r1
            r7.pos = r0
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ASCIIEncoder.encode(com.google.zxing.datamatrix.encoder.EncoderContext):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static char encodeASCIIDigits(char r3, char r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.isDigit(r3)
            if (r0 == 0) goto L1c
            boolean r0 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.isDigit(r4)
            if (r0 == 0) goto L1c
            int r3 = r3 + (-48)
            int r3 = r3 * 10
            int r4 = r4 + (-48)
            int r3 = r3 + r4
            int r3 = r3 + 130
            char r3 = (char) r3
            return r3
        L1c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "not digits: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ASCIIEncoder.encodeASCIIDigits(char, char):char");
    }
}
