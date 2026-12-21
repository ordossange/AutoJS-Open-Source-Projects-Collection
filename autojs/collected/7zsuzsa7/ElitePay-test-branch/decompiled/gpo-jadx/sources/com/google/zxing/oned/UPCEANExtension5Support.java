package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
final class UPCEANExtension5Support {
    private static final int[] CHECK_DIGIT_ENCODINGS;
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
    UPCEANExtension5Support() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            int[] r0 = new int[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [24, 20, 18, 17, 12, 6, 3, 10, 9, 5} // fill-array
            com.google.zxing.oned.UPCEANExtension5Support.CHECK_DIGIT_ENCODINGS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.<clinit>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.decodeRow(int, com.google.zxing.common.BitArray, int[]):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int decodeMiddle(com.google.zxing.common.BitArray r11, int[] r12, java.lang.StringBuilder r13) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r10.decodeMiddleCounters
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r3 = 3
            r0[r3] = r1
            int r3 = r11.getSize()
            r12 = r12[r2]
            r4 = r1
            r5 = r4
        L1b:
            r6 = 5
            if (r4 >= r6) goto L4f
            if (r12 >= r3) goto L4f
            int[][] r6 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            int r6 = com.google.zxing.oned.UPCEANReader.decodeDigit(r11, r0, r12, r6)
            int r7 = r6 % 10
            int r7 = r7 + 48
            char r7 = (char) r7
            r13.append(r7)
            int r7 = r0.length
            r8 = r1
        L30:
            if (r8 >= r7) goto L38
            r9 = r0[r8]
            int r12 = r12 + r9
            int r8 = r8 + 1
            goto L30
        L38:
            r7 = 10
            if (r6 < r7) goto L41
            int r6 = 4 - r4
            int r6 = r2 << r6
            r5 = r5 | r6
        L41:
            r6 = 4
            if (r4 == r6) goto L4c
            int r12 = r11.getNextSet(r12)
            int r12 = r11.getNextUnset(r12)
        L4c:
            int r4 = r4 + 1
            goto L1b
        L4f:
            int r11 = r13.length()
            if (r11 != r6) goto L69
            int r11 = determineCheckDigit(r5)
            java.lang.String r13 = r13.toString()
            int r13 = extensionChecksum(r13)
            if (r13 != r11) goto L64
            return r12
        L64:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L69:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.decodeMiddle(com.google.zxing.common.BitArray, int[], java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int extensionChecksum(java.lang.CharSequence r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length()
            int r1 = r0 + (-2)
            r2 = 0
        Lc:
            if (r1 < 0) goto L18
            char r3 = r4.charAt(r1)
            int r3 = r3 + (-48)
            int r2 = r2 + r3
            int r1 = r1 + (-2)
            goto Lc
        L18:
            int r2 = r2 * 3
            int r0 = r0 + (-1)
        L1c:
            if (r0 < 0) goto L28
            char r1 = r4.charAt(r0)
            int r1 = r1 + (-48)
            int r2 = r2 + r1
            int r0 = r0 + (-2)
            goto L1c
        L28:
            int r2 = r2 * 3
            int r2 = r2 % 10
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.extensionChecksum(java.lang.CharSequence):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int determineCheckDigit(int r2) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            r1 = 10
            if (r0 >= r1) goto L14
            int[] r1 = com.google.zxing.oned.UPCEANExtension5Support.CHECK_DIGIT_ENCODINGS
            r1 = r1[r0]
            if (r2 != r1) goto L11
            return r0
        L11:
            int r0 = r0 + 1
            goto L6
        L14:
            com.google.zxing.NotFoundException r2 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.determineCheckDigit(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Map<com.google.zxing.ResultMetadataType, java.lang.Object> parseExtensionString(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length()
            r1 = 5
            r2 = 0
            if (r0 == r1) goto Le
            return r2
        Le:
            java.lang.String r3 = parseExtension5String(r3)
            if (r3 != 0) goto L15
            return r2
        L15:
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<com.google.zxing.ResultMetadataType> r1 = com.google.zxing.ResultMetadataType.class
            r0.<init>(r1)
            com.google.zxing.ResultMetadataType r1 = com.google.zxing.ResultMetadataType.SUGGESTED_PRICE
            r0.put(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.parseExtensionString(java.lang.String):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String parseExtension5String(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            char r0 = r4.charAt(r0)
            r1 = 48
            if (r0 == r1) goto L3c
            r1 = 53
            if (r0 == r1) goto L39
            r1 = 57
            java.lang.String r2 = ""
            if (r0 == r1) goto L19
            goto L3e
        L19:
            java.lang.String r0 = "90000"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L23
            r4 = 0
            return r4
        L23:
            java.lang.String r0 = "99991"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L2e
            java.lang.String r4 = "0.00"
            return r4
        L2e:
            java.lang.String r0 = "99990"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L3e
            java.lang.String r4 = "Used"
            return r4
        L39:
            java.lang.String r2 = "$"
            goto L3e
        L3c:
            java.lang.String r2 = "£"
        L3e:
            r0 = 1
            java.lang.String r4 = r4.substring(r0)
            int r4 = java.lang.Integer.parseInt(r4)
            int r0 = r4 / 100
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r4 = r4 % 100
            r1 = 10
            if (r4 >= r1) goto L63
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "0"
            r1.<init>(r3)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            goto L67
        L63:
            java.lang.String r4 = java.lang.String.valueOf(r4)
        L67:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            r1 = 46
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtension5Support.parseExtension5String(java.lang.String):java.lang.String");
    }
}
