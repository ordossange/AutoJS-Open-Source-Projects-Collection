package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
final class UPCEANExtension2Support {
    private final int[] decodeMiddleCounters;
    private final StringBuilder decodeRowStringBuffer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    UPCEANExtension2Support() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 4
            int[] r0 = new int[r0]
            r1.decodeMiddleCounters = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.decodeRowStringBuffer = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension2Support.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.Result decodeRow(int r9, com.google.zxing.common.BitArray r10, int[] r11) throws com.google.zxing.NotFoundException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = r8.decodeRowStringBuffer
            r1 = 0
            r0.setLength(r1)
            int r10 = r8.decodeMiddle(r10, r11, r0)
            java.lang.String r0 = r0.toString()
            java.util.Map r2 = parseExtensionString(r0)
            com.google.zxing.Result r3 = new com.google.zxing.Result
            r4 = 2
            com.google.zxing.ResultPoint[] r4 = new com.google.zxing.ResultPoint[r4]
            com.google.zxing.ResultPoint r5 = new com.google.zxing.ResultPoint
            r6 = r11[r1]
            r7 = 1
            r11 = r11[r7]
            int r6 = r6 + r11
            float r11 = (float) r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 / r6
            float r9 = (float) r9
            r5.<init>(r11, r9)
            r4[r1] = r5
            com.google.zxing.ResultPoint r11 = new com.google.zxing.ResultPoint
            float r10 = (float) r10
            r11.<init>(r10, r9)
            r4[r7] = r11
            com.google.zxing.BarcodeFormat r9 = com.google.zxing.BarcodeFormat.UPC_EAN_EXTENSION
            r10 = 0
            r3.<init>(r0, r10, r4, r9)
            if (r2 == 0) goto L41
            r3.putAllMetadata(r2)
        L41:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension2Support.decodeRow(int, com.google.zxing.common.BitArray, int[]):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int decodeMiddle(com.google.zxing.common.BitArray r12, int[] r13, java.lang.StringBuilder r14) throws com.google.zxing.NotFoundException {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r11.decodeMiddleCounters
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r4 = 3
            r0[r4] = r1
            int r4 = r12.getSize()
            r13 = r13[r2]
            r5 = r1
            r6 = r5
        L1b:
            if (r5 >= r3) goto L4d
            if (r13 >= r4) goto L4d
            int[][] r7 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            int r7 = com.google.zxing.oned.UPCEANReader.decodeDigit(r12, r0, r13, r7)
            int r8 = r7 % 10
            int r8 = r8 + 48
            char r8 = (char) r8
            r14.append(r8)
            int r8 = r0.length
            r9 = r1
        L2f:
            if (r9 >= r8) goto L37
            r10 = r0[r9]
            int r13 = r13 + r10
            int r9 = r9 + 1
            goto L2f
        L37:
            r8 = 10
            if (r7 < r8) goto L40
            int r7 = 1 - r5
            int r7 = r2 << r7
            r6 = r6 | r7
        L40:
            if (r5 == r2) goto L4a
            int r13 = r12.getNextSet(r13)
            int r13 = r12.getNextUnset(r13)
        L4a:
            int r5 = r5 + 1
            goto L1b
        L4d:
            int r12 = r14.length()
            if (r12 != r3) goto L65
            java.lang.String r12 = r14.toString()
            int r12 = java.lang.Integer.parseInt(r12)
            int r12 = r12 % 4
            if (r12 != r6) goto L60
            return r13
        L60:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        L65:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension2Support.decodeMiddle(com.google.zxing.common.BitArray, int[], java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Map<com.google.zxing.ResultMetadataType, java.lang.Object> parseExtensionString(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.length()
            r1 = 2
            if (r0 == r1) goto Le
            r2 = 0
            return r2
        Le:
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<com.google.zxing.ResultMetadataType> r1 = com.google.zxing.ResultMetadataType.class
            r0.<init>(r1)
            com.google.zxing.ResultMetadataType r1 = com.google.zxing.ResultMetadataType.ISSUE_NUMBER
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension2Support.parseExtensionString(java.lang.String):java.util.Map");
    }
}
