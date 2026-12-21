package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiFormatUPCEANReader extends OneDReader {
    private final UPCEANReader[] readers;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MultiFormatUPCEANReader(java.util.Map<com.google.zxing.DecodeHintType, ?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            if (r3 != 0) goto Lc
            r3 = 0
            goto L14
        Lc:
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            java.lang.Object r3 = r3.get(r0)
            java.util.Collection r3 = (java.util.Collection) r3
        L14:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r3 == 0) goto L5c
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.EAN_13
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L2c
            com.google.zxing.oned.EAN13Reader r1 = new com.google.zxing.oned.EAN13Reader
            r1.<init>()
            r0.add(r1)
            goto L3c
        L2c:
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.UPC_A
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L3c
            com.google.zxing.oned.UPCAReader r1 = new com.google.zxing.oned.UPCAReader
            r1.<init>()
            r0.add(r1)
        L3c:
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.EAN_8
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L4c
            com.google.zxing.oned.EAN8Reader r1 = new com.google.zxing.oned.EAN8Reader
            r1.<init>()
            r0.add(r1)
        L4c:
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.UPC_E
            boolean r3 = r3.contains(r1)
            if (r3 == 0) goto L5c
            com.google.zxing.oned.UPCEReader r3 = new com.google.zxing.oned.UPCEReader
            r3.<init>()
            r0.add(r3)
        L5c:
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L7a
            com.google.zxing.oned.EAN13Reader r3 = new com.google.zxing.oned.EAN13Reader
            r3.<init>()
            r0.add(r3)
            com.google.zxing.oned.EAN8Reader r3 = new com.google.zxing.oned.EAN8Reader
            r3.<init>()
            r0.add(r3)
            com.google.zxing.oned.UPCEReader r3 = new com.google.zxing.oned.UPCEReader
            r3.<init>()
            r0.add(r3)
        L7a:
            int r3 = r0.size()
            com.google.zxing.oned.UPCEANReader[] r3 = new com.google.zxing.oned.UPCEANReader[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            com.google.zxing.oned.UPCEANReader[] r3 = (com.google.zxing.oned.UPCEANReader[]) r3
            r2.readers = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.MultiFormatUPCEANReader.<init>(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDReader
    public com.google.zxing.Result decodeRow(int r7, com.google.zxing.common.BitArray r8, java.util.Map<com.google.zxing.DecodeHintType, ?> r9) throws com.google.zxing.NotFoundException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.zxing.oned.UPCEANReader.findStartGuardPattern(r8)
            com.google.zxing.oned.UPCEANReader[] r1 = r6.readers
            int r2 = r1.length
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r2) goto L6c
            r5 = r1[r4]
            com.google.zxing.Result r7 = r5.decodeRow(r7, r8, r0, r9)     // Catch: com.google.zxing.ReaderException -> L69
            com.google.zxing.BarcodeFormat r8 = r7.getBarcodeFormat()
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.EAN_13
            r1 = 1
            if (r8 != r0) goto L2d
            java.lang.String r8 = r7.getText()
            char r8 = r8.charAt(r3)
            r0 = 48
            if (r8 != r0) goto L2d
            r8 = r1
            goto L2e
        L2d:
            r8 = r3
        L2e:
            if (r9 != 0) goto L32
            r9 = 0
            goto L3a
        L32:
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            java.lang.Object r9 = r9.get(r0)
            java.util.Collection r9 = (java.util.Collection) r9
        L3a:
            if (r9 == 0) goto L44
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.UPC_A
            boolean r9 = r9.contains(r0)
            if (r9 == 0) goto L45
        L44:
            r3 = r1
        L45:
            if (r8 == 0) goto L68
            if (r3 == 0) goto L68
            com.google.zxing.Result r8 = new com.google.zxing.Result
            java.lang.String r9 = r7.getText()
            java.lang.String r9 = r9.substring(r1)
            byte[] r0 = r7.getRawBytes()
            com.google.zxing.ResultPoint[] r1 = r7.getResultPoints()
            com.google.zxing.BarcodeFormat r2 = com.google.zxing.BarcodeFormat.UPC_A
            r8.<init>(r9, r0, r1, r2)
            java.util.Map r7 = r7.getResultMetadata()
            r8.putAllMetadata(r7)
            return r8
        L68:
            return r7
        L69:
            int r4 = r4 + 1
            goto Le
        L6c:
            com.google.zxing.NotFoundException r7 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.MultiFormatUPCEANReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public void reset() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.UPCEANReader[] r0 = r4.readers
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L13
            r3 = r0[r2]
            r3.reset()
            int r2 = r2 + 1
            goto L9
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.MultiFormatUPCEANReader.reset():void");
    }
}
