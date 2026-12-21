package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes2.dex */
final class AI01393xDecoder extends AI01decoder {
    private static final int FIRST_THREE_DIGITS_SIZE = 10;
    private static final int HEADER_SIZE = 8;
    private static final int LAST_DIGIT_SIZE = 2;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AI01393xDecoder(com.google.zxing.common.BitArray r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AI01393xDecoder.<init>(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public java.lang.String parseInformation() throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = r5.getInformation()
            int r0 = r0.getSize()
            r1 = 48
            if (r0 < r1) goto L65
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r2 = 8
            r5.encodeCompressedGtin(r0, r2)
            com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder r2 = r5.getGeneralDecoder()
            r3 = 2
            int r2 = r2.extractNumericValueFromBitArray(r1, r3)
            java.lang.String r3 = "(393"
            r0.append(r3)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder r2 = r5.getGeneralDecoder()
            r3 = 50
            r4 = 10
            int r2 = r2.extractNumericValueFromBitArray(r3, r4)
            int r3 = r2 / 100
            if (r3 != 0) goto L44
            r0.append(r1)
        L44:
            int r3 = r2 / 10
            if (r3 != 0) goto L4b
            r0.append(r1)
        L4b:
            r0.append(r2)
            com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder r1 = r5.getGeneralDecoder()
            r2 = 60
            r3 = 0
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r1 = r1.decodeGeneralPurposeField(r2, r3)
            java.lang.String r1 = r1.getNewString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L65:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AI01393xDecoder.parseInformation():java.lang.String");
    }
}
