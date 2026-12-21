package com.google.zxing.qrcode.decoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorCorrectionLevel {
    private static final /* synthetic */ ErrorCorrectionLevel[] $VALUES;
    private static final ErrorCorrectionLevel[] FOR_BITS;
    public static final ErrorCorrectionLevel H;
    public static final ErrorCorrectionLevel L;
    public static final ErrorCorrectionLevel M;
    public static final ErrorCorrectionLevel Q;
    private final int bits;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.ErrorCorrectionLevel valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.qrcode.decoder.ErrorCorrectionLevel> r0 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r1 = (com.google.zxing.qrcode.decoder.ErrorCorrectionLevel) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.valueOf(java.lang.String):com.google.zxing.qrcode.decoder.ErrorCorrectionLevel");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[] r0 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[] r0 = (com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.values():com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[]");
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
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r0 = new com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
            java.lang.String r1 = "L"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3)
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.L = r0
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r1 = new com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
            java.lang.String r4 = "M"
            r1.<init>(r4, r3, r2)
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.M = r1
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2 = new com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
            java.lang.String r3 = "Q"
            r4 = 2
            r5 = 3
            r2.<init>(r3, r4, r5)
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.Q = r2
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r3 = new com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
            java.lang.String r6 = "H"
            r3.<init>(r6, r5, r4)
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.H = r3
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[] r4 = new com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[]{r0, r1, r2, r3}
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.$VALUES = r4
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[] r0 = new com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[]{r1, r0, r3, r2}
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.FOR_BITS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ErrorCorrectionLevel(java.lang.String r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.bits = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.<init>(java.lang.String, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getBits() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.bits
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.getBits():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.ErrorCorrectionLevel forBits(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto Lf
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel[] r0 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.FOR_BITS
            int r1 = r0.length
            if (r2 >= r1) goto Lf
            r2 = r0[r2]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.forBits(int):com.google.zxing.qrcode.decoder.ErrorCorrectionLevel");
    }
}
