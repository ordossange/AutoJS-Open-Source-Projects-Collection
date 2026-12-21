package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class EdifactEncoder implements Encoder {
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
            r0 = 4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.EdifactEncoder.getEncodingMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EdifactEncoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.EdifactEncoder.<init>():void");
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
    public void encode(com.google.zxing.datamatrix.encoder.EncoderContext r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        La:
            boolean r1 = r6.hasMoreCharacters()
            if (r1 == 0) goto L46
            char r1 = r6.getCurrentChar()
            encodeChar(r1, r0)
            int r1 = r6.pos
            int r1 = r1 + 1
            r6.pos = r1
            int r1 = r0.length()
            r2 = 4
            if (r1 < r2) goto La
            r1 = 0
            java.lang.String r3 = encodeToCodewords(r0, r1)
            r6.writeCodewords(r3)
            r0.delete(r1, r2)
            java.lang.String r2 = r6.getMessage()
            int r3 = r6.pos
            int r4 = r5.getEncodingMode()
            int r2 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.lookAheadTest(r2, r3, r4)
            int r3 = r5.getEncodingMode()
            if (r2 == r3) goto La
            r6.signalEncoderChange(r1)
        L46:
            r1 = 31
            r0.append(r1)
            handleEOD(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.EdifactEncoder.encode(com.google.zxing.datamatrix.encoder.EncoderContext):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext r6, java.lang.CharSequence r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = r7.length()     // Catch: java.lang.Throwable -> L83
            if (r1 != 0) goto L10
            r6.signalEncoderChange(r0)
            return
        L10:
            r2 = 2
            r3 = 1
            if (r1 != r3) goto L30
            r6.updateSymbolInfo()     // Catch: java.lang.Throwable -> L83
            com.google.zxing.datamatrix.encoder.SymbolInfo r4 = r6.getSymbolInfo()     // Catch: java.lang.Throwable -> L83
            int r4 = r4.getDataCapacity()     // Catch: java.lang.Throwable -> L83
            int r5 = r6.getCodewordCount()     // Catch: java.lang.Throwable -> L83
            int r4 = r4 - r5
            int r5 = r6.getRemainingCharacters()     // Catch: java.lang.Throwable -> L83
            if (r5 != 0) goto L30
            if (r4 > r2) goto L30
            r6.signalEncoderChange(r0)
            return
        L30:
            r4 = 4
            if (r1 > r4) goto L7b
            int r1 = r1 - r3
            java.lang.String r7 = encodeToCodewords(r7, r0)     // Catch: java.lang.Throwable -> L83
            boolean r4 = r6.hasMoreCharacters()     // Catch: java.lang.Throwable -> L83
            if (r4 != 0) goto L41
            if (r1 > r2) goto L41
            goto L42
        L41:
            r3 = r0
        L42:
            if (r1 > r2) goto L69
            int r2 = r6.getCodewordCount()     // Catch: java.lang.Throwable -> L83
            int r2 = r2 + r1
            r6.updateSymbolInfo(r2)     // Catch: java.lang.Throwable -> L83
            com.google.zxing.datamatrix.encoder.SymbolInfo r2 = r6.getSymbolInfo()     // Catch: java.lang.Throwable -> L83
            int r2 = r2.getDataCapacity()     // Catch: java.lang.Throwable -> L83
            int r4 = r6.getCodewordCount()     // Catch: java.lang.Throwable -> L83
            int r2 = r2 - r4
            r4 = 3
            if (r2 < r4) goto L69
            int r2 = r6.getCodewordCount()     // Catch: java.lang.Throwable -> L83
            int r3 = r7.length()     // Catch: java.lang.Throwable -> L83
            int r2 = r2 + r3
            r6.updateSymbolInfo(r2)     // Catch: java.lang.Throwable -> L83
            r3 = r0
        L69:
            if (r3 == 0) goto L74
            r6.resetSymbolInfo()     // Catch: java.lang.Throwable -> L83
            int r7 = r6.pos     // Catch: java.lang.Throwable -> L83
            int r7 = r7 - r1
            r6.pos = r7     // Catch: java.lang.Throwable -> L83
            goto L77
        L74:
            r6.writeCodewords(r7)     // Catch: java.lang.Throwable -> L83
        L77:
            r6.signalEncoderChange(r0)
            return
        L7b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = "Count must not exceed 4"
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L83
            throw r7     // Catch: java.lang.Throwable -> L83
        L83:
            r7 = move-exception
            r6.signalEncoderChange(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.EdifactEncoder.handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void encodeChar(char r2, java.lang.StringBuilder r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            if (r2 < r0) goto L11
            r0 = 63
            if (r2 > r0) goto L11
            r3.append(r2)
            goto L22
        L11:
            r0 = 64
            if (r2 < r0) goto L1f
            r1 = 94
            if (r2 > r1) goto L1f
            int r2 = r2 - r0
            char r2 = (char) r2
            r3.append(r2)
            goto L22
        L1f:
            com.google.zxing.datamatrix.encoder.HighLevelEncoder.illegalCharacter(r2)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.EdifactEncoder.encodeChar(char, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String encodeToCodewords(java.lang.CharSequence r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            int r0 = r0 - r9
            if (r0 == 0) goto L5c
            char r1 = r8.charAt(r9)
            r2 = 0
            r3 = 2
            if (r0 < r3) goto L1b
            int r4 = r9 + 1
            char r4 = r8.charAt(r4)
            goto L1c
        L1b:
            r4 = r2
        L1c:
            r5 = 3
            if (r0 < r5) goto L26
            int r6 = r9 + 2
            char r6 = r8.charAt(r6)
            goto L27
        L26:
            r6 = r2
        L27:
            r7 = 4
            if (r0 < r7) goto L2f
            int r9 = r9 + r5
            char r2 = r8.charAt(r9)
        L2f:
            int r8 = r1 << 18
            int r9 = r4 << 12
            int r8 = r8 + r9
            int r9 = r6 << 6
            int r8 = r8 + r9
            int r8 = r8 + r2
            int r9 = r8 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            char r9 = (char) r9
            int r1 = r8 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r8 = r8 & 255(0xff, float:3.57E-43)
            char r8 = (char) r8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r2.append(r9)
            if (r0 < r3) goto L52
            r2.append(r1)
        L52:
            if (r0 < r5) goto L57
            r2.append(r8)
        L57:
            java.lang.String r8 = r2.toString()
            return r8
        L5c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "StringBuilder must not be empty"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.EdifactEncoder.encodeToCodewords(java.lang.CharSequence, int):java.lang.String");
    }
}
