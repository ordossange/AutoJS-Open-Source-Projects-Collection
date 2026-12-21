package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
final class UPCEANExtensionSupport {
    private static final int[] EXTENSION_START_PATTERN;
    private final UPCEANExtension5Support fiveSupport;
    private final UPCEANExtension2Support twoSupport;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    UPCEANExtensionSupport() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.zxing.oned.UPCEANExtension2Support r0 = new com.google.zxing.oned.UPCEANExtension2Support
            r0.<init>()
            r1.twoSupport = r0
            com.google.zxing.oned.UPCEANExtension5Support r0 = new com.google.zxing.oned.UPCEANExtension5Support
            r0.<init>()
            r1.fiveSupport = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtensionSupport.<init>():void");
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
            r0 = 1
            r1 = 2
            int[] r0 = new int[]{r0, r0, r1}
            com.google.zxing.oned.UPCEANExtensionSupport.EXTENSION_START_PATTERN = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtensionSupport.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.Result decodeRow(int r3, com.google.zxing.common.BitArray r4, int r5) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int[] r1 = com.google.zxing.oned.UPCEANExtensionSupport.EXTENSION_START_PATTERN
            int[] r5 = com.google.zxing.oned.UPCEANReader.findGuardPattern(r4, r5, r0, r1)
            com.google.zxing.oned.UPCEANExtension5Support r0 = r2.fiveSupport     // Catch: com.google.zxing.ReaderException -> L13
            com.google.zxing.Result r3 = r0.decodeRow(r3, r4, r5)     // Catch: com.google.zxing.ReaderException -> L13
            return r3
        L13:
            com.google.zxing.oned.UPCEANExtension2Support r0 = r2.twoSupport
            com.google.zxing.Result r3 = r0.decodeRow(r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANExtensionSupport.decodeRow(int, com.google.zxing.common.BitArray, int):com.google.zxing.Result");
    }
}
