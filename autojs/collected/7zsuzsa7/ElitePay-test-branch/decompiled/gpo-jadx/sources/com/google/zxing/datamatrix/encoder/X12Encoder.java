package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class X12Encoder extends C40Encoder {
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
            r0 = 3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.X12Encoder.getEncodingMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    X12Encoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.X12Encoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.Encoder
    public void encode(com.google.zxing.datamatrix.encoder.EncoderContext r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        La:
            boolean r1 = r5.hasMoreCharacters()
            if (r1 == 0) goto L3f
            char r1 = r5.getCurrentChar()
            int r2 = r5.pos
            int r2 = r2 + 1
            r5.pos = r2
            r4.encodeChar(r1, r0)
            int r1 = r0.length()
            int r1 = r1 % 3
            if (r1 != 0) goto La
            writeNextTriplet(r5, r0)
            java.lang.String r1 = r5.getMessage()
            int r2 = r5.pos
            int r3 = r4.getEncodingMode()
            int r1 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.lookAheadTest(r1, r2, r3)
            int r2 = r4.getEncodingMode()
            if (r1 == r2) goto La
            r5.signalEncoderChange(r1)
        L3f:
            r4.handleEOD(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.X12Encoder.encode(com.google.zxing.datamatrix.encoder.EncoderContext):void");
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
    int encodeChar(char r3, java.lang.StringBuilder r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 13
            r1 = 1
            if (r3 != r0) goto Lf
            r3 = 0
            r4.append(r3)
            goto L4a
        Lf:
            r0 = 42
            if (r3 != r0) goto L17
            r4.append(r1)
            goto L4a
        L17:
            r0 = 62
            if (r3 != r0) goto L20
            r3 = 2
            r4.append(r3)
            goto L4a
        L20:
            r0 = 32
            if (r3 != r0) goto L29
            r3 = 3
            r4.append(r3)
            goto L4a
        L29:
            r0 = 48
            if (r3 < r0) goto L38
            r0 = 57
            if (r3 > r0) goto L38
            int r3 = r3 + (-44)
            char r3 = (char) r3
            r4.append(r3)
            goto L4a
        L38:
            r0 = 65
            if (r3 < r0) goto L47
            r0 = 90
            if (r3 > r0) goto L47
            int r3 = r3 + (-51)
            char r3 = (char) r3
            r4.append(r3)
            goto L4a
        L47:
            com.google.zxing.datamatrix.encoder.HighLevelEncoder.illegalCharacter(r3)
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.X12Encoder.encodeChar(char, java.lang.StringBuilder):int");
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
    void handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext r3, java.lang.StringBuilder r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.updateSymbolInfo()
            com.google.zxing.datamatrix.encoder.SymbolInfo r0 = r3.getSymbolInfo()
            int r0 = r0.getDataCapacity()
            int r1 = r3.getCodewordCount()
            int r0 = r0 - r1
            int r4 = r4.length()
            int r1 = r3.pos
            int r1 = r1 - r4
            r3.pos = r1
            int r4 = r3.getRemainingCharacters()
            r1 = 1
            if (r4 > r1) goto L2d
            if (r0 > r1) goto L2d
            int r4 = r3.getRemainingCharacters()
            if (r4 == r0) goto L32
        L2d:
            r4 = 254(0xfe, float:3.56E-43)
            r3.writeCodeword(r4)
        L32:
            int r4 = r3.getNewEncoding()
            if (r4 >= 0) goto L3c
            r4 = 0
            r3.signalEncoderChange(r4)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.X12Encoder.handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext, java.lang.StringBuilder):void");
    }
}
