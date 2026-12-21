package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class Base256Encoder implements Encoder {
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
            r0 = 5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.Base256Encoder.getEncodingMode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Base256Encoder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.Base256Encoder.<init>():void");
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
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r0.append(r1)
        Le:
            boolean r2 = r7.hasMoreCharacters()
            r3 = 1
            if (r2 == 0) goto L38
            char r2 = r7.getCurrentChar()
            r0.append(r2)
            int r2 = r7.pos
            int r2 = r2 + r3
            r7.pos = r2
            java.lang.String r2 = r7.getMessage()
            int r4 = r7.pos
            int r5 = r6.getEncodingMode()
            int r2 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.lookAheadTest(r2, r4, r5)
            int r4 = r6.getEncodingMode()
            if (r2 == r4) goto Le
            r7.signalEncoderChange(r2)
        L38:
            int r2 = r0.length()
            int r2 = r2 - r3
            int r4 = r7.getCodewordCount()
            int r4 = r4 + r2
            int r4 = r4 + r3
            r7.updateSymbolInfo(r4)
            com.google.zxing.datamatrix.encoder.SymbolInfo r5 = r7.getSymbolInfo()
            int r5 = r5.getDataCapacity()
            int r5 = r5 - r4
            if (r5 <= 0) goto L53
            r4 = r3
            goto L54
        L53:
            r4 = r1
        L54:
            boolean r5 = r7.hasMoreCharacters()
            if (r5 != 0) goto L5c
            if (r4 == 0) goto L78
        L5c:
            r4 = 249(0xf9, float:3.49E-43)
            if (r2 > r4) goto L65
            char r2 = (char) r2
            r0.setCharAt(r1, r2)
            goto L78
        L65:
            if (r2 <= r4) goto L92
            r5 = 1555(0x613, float:2.179E-42)
            if (r2 > r5) goto L92
            int r5 = r2 / 250
            int r5 = r5 + r4
            char r4 = (char) r5
            r0.setCharAt(r1, r4)
            int r2 = r2 % 250
            char r2 = (char) r2
            r0.insert(r3, r2)
        L78:
            int r2 = r0.length()
        L7c:
            if (r1 >= r2) goto L91
            char r4 = r0.charAt(r1)
            int r5 = r7.getCodewordCount()
            int r5 = r5 + r3
            char r4 = randomize255State(r4, r5)
            r7.writeCodeword(r4)
            int r1 = r1 + 1
            goto L7c
        L91:
            return
        L92:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Message length not in valid ranges: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.Base256Encoder.encode(com.google.zxing.datamatrix.encoder.EncoderContext):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static char randomize255State(char r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 * 149
            r0 = 255(0xff, float:3.57E-43)
            int r2 = r2 % r0
            int r2 = r2 + 1
            int r1 = r1 + r2
            if (r1 > r0) goto L11
            char r1 = (char) r1
            return r1
        L11:
            int r1 = r1 + (-256)
            char r1 = (char) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.Base256Encoder.randomize255State(char, int):char");
    }
}
