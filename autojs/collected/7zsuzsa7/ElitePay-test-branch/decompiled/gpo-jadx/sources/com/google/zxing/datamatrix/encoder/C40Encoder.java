package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
class C40Encoder implements Encoder {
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
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.getEncodingMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    C40Encoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.<init>():void");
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
    public void encode(com.google.zxing.datamatrix.encoder.EncoderContext r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        La:
            boolean r1 = r9.hasMoreCharacters()
            if (r1 == 0) goto L81
            char r1 = r9.getCurrentChar()
            int r2 = r9.pos
            r3 = 1
            int r2 = r2 + r3
            r9.pos = r2
            int r1 = r8.encodeChar(r1, r0)
            int r2 = r0.length()
            r4 = 3
            int r2 = r2 / r4
            r5 = 2
            int r2 = r2 * r5
            int r6 = r9.getCodewordCount()
            int r6 = r6 + r2
            r9.updateSymbolInfo(r6)
            com.google.zxing.datamatrix.encoder.SymbolInfo r2 = r9.getSymbolInfo()
            int r2 = r2.getDataCapacity()
            int r2 = r2 - r6
            boolean r6 = r9.hasMoreCharacters()
            if (r6 != 0) goto L63
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r7 = r0.length()
            int r7 = r7 % r4
            if (r7 != r5) goto L51
            if (r2 < r5) goto L4d
            if (r2 <= r5) goto L51
        L4d:
            int r1 = r8.backtrackOneCharacter(r9, r0, r6, r1)
        L51:
            int r5 = r0.length()
            int r5 = r5 % r4
            if (r5 != r3) goto L81
            if (r1 > r4) goto L5c
            if (r2 != r3) goto L5e
        L5c:
            if (r1 <= r4) goto L81
        L5e:
            int r1 = r8.backtrackOneCharacter(r9, r0, r6, r1)
            goto L51
        L63:
            int r1 = r0.length()
            int r1 = r1 % r4
            if (r1 != 0) goto La
            java.lang.String r1 = r9.getMessage()
            int r2 = r9.pos
            int r3 = r8.getEncodingMode()
            int r1 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.lookAheadTest(r1, r2, r3)
            int r2 = r8.getEncodingMode()
            if (r1 == r2) goto La
            r9.signalEncoderChange(r1)
        L81:
            r8.handleEOD(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.encode(com.google.zxing.datamatrix.encoder.EncoderContext):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int backtrackOneCharacter(com.google.zxing.datamatrix.encoder.EncoderContext r2, java.lang.StringBuilder r3, java.lang.StringBuilder r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length()
            int r5 = r0 - r5
            r3.delete(r5, r0)
            int r3 = r2.pos
            int r3 = r3 + (-1)
            r2.pos = r3
            char r3 = r2.getCurrentChar()
            int r3 = r1.encodeChar(r3, r4)
            r2.resetSymbolInfo()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.backtrackOneCharacter(com.google.zxing.datamatrix.encoder.EncoderContext, java.lang.StringBuilder, java.lang.StringBuilder, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void writeNextTriplet(com.google.zxing.datamatrix.encoder.EncoderContext r2, java.lang.StringBuilder r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = encodeToCodewords(r3, r0)
            r2.writeCodewords(r1)
            r2 = 3
            r3.delete(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.writeNextTriplet(com.google.zxing.datamatrix.encoder.EncoderContext, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext r7, java.lang.StringBuilder r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            r1 = 3
            int r0 = r0 / r1
            r2 = 2
            int r0 = r0 * r2
            int r3 = r8.length()
            int r3 = r3 % r1
            int r4 = r7.getCodewordCount()
            int r4 = r4 + r0
            r7.updateSymbolInfo(r4)
            com.google.zxing.datamatrix.encoder.SymbolInfo r0 = r7.getSymbolInfo()
            int r0 = r0.getDataCapacity()
            int r0 = r0 - r4
            r4 = 0
            r5 = 254(0xfe, float:3.56E-43)
            if (r3 != r2) goto L3f
            r8.append(r4)
        L2b:
            int r0 = r8.length()
            if (r0 < r1) goto L35
            writeNextTriplet(r7, r8)
            goto L2b
        L35:
            boolean r8 = r7.hasMoreCharacters()
            if (r8 == 0) goto L74
            r7.writeCodeword(r5)
            goto L74
        L3f:
            r2 = 1
            if (r0 != r2) goto L5d
            if (r3 != r2) goto L5d
        L44:
            int r0 = r8.length()
            if (r0 < r1) goto L4e
            writeNextTriplet(r7, r8)
            goto L44
        L4e:
            boolean r8 = r7.hasMoreCharacters()
            if (r8 == 0) goto L57
            r7.writeCodeword(r5)
        L57:
            int r8 = r7.pos
            int r8 = r8 - r2
            r7.pos = r8
            goto L74
        L5d:
            if (r3 != 0) goto L78
        L5f:
            int r2 = r8.length()
            if (r2 < r1) goto L69
            writeNextTriplet(r7, r8)
            goto L5f
        L69:
            if (r0 > 0) goto L71
            boolean r8 = r7.hasMoreCharacters()
            if (r8 == 0) goto L74
        L71:
            r7.writeCodeword(r5)
        L74:
            r7.signalEncoderChange(r4)
            return
        L78:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Unexpected case. Please report!"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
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
            r0 = 65
            if (r5 < r0) goto L2d
            r0 = 90
            if (r5 > r0) goto L2d
            int r5 = r5 + (-51)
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
            if (r5 < r2) goto L5f
            r2 = 64
            if (r5 > r2) goto L5f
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
            if (r5 < r1) goto L82
            r2 = 127(0x7f, float:1.78E-43)
            if (r5 > r2) goto L82
            r6.append(r0)
            int r5 = r5 - r1
            char r5 = (char) r5
            r6.append(r5)
            return r0
        L82:
            r1 = 128(0x80, float:1.8E-43)
            if (r5 < r1) goto L93
            java.lang.String r2 = "\u0001\u001e"
            r6.append(r2)
            int r5 = r5 - r1
            char r5 = (char) r5
            int r5 = r4.encodeChar(r5, r6)
            int r5 = r5 + r0
            return r5
        L93:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Illegal character: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.encodeChar(char, java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String encodeToCodewords(java.lang.CharSequence r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r4.charAt(r5)
            int r1 = r5 + 1
            char r1 = r4.charAt(r1)
            r2 = 2
            int r5 = r5 + r2
            char r4 = r4.charAt(r5)
            int r0 = r0 * 1600
            int r1 = r1 * 40
            int r0 = r0 + r1
            int r0 = r0 + r4
            r4 = 1
            int r0 = r0 + r4
            int r5 = r0 / 256
            char r5 = (char) r5
            int r0 = r0 % 256
            char r0 = (char) r0
            java.lang.String r1 = new java.lang.String
            char[] r2 = new char[r2]
            r3 = 0
            r2[r3] = r5
            r2[r4] = r0
            r1.<init>(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.encodeToCodewords(java.lang.CharSequence, int):java.lang.String");
    }
}
