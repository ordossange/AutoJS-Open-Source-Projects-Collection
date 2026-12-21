package com.google.zxing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class ResultMetadataType {
    private static final /* synthetic */ ResultMetadataType[] $VALUES;
    public static final ResultMetadataType BYTE_SEGMENTS;
    public static final ResultMetadataType ERROR_CORRECTION_LEVEL;
    public static final ResultMetadataType ISSUE_NUMBER;
    public static final ResultMetadataType ORIENTATION;
    public static final ResultMetadataType OTHER;
    public static final ResultMetadataType PDF417_EXTRA_METADATA;
    public static final ResultMetadataType POSSIBLE_COUNTRY;
    public static final ResultMetadataType STRUCTURED_APPEND_PARITY;
    public static final ResultMetadataType STRUCTURED_APPEND_SEQUENCE;
    public static final ResultMetadataType SUGGESTED_PRICE;
    public static final ResultMetadataType UPC_EAN_EXTENSION;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ResultMetadataType(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.ResultMetadataType.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.ResultMetadataType valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.ResultMetadataType> r0 = com.google.zxing.ResultMetadataType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.ResultMetadataType r1 = (com.google.zxing.ResultMetadataType) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.ResultMetadataType.valueOf(java.lang.String):com.google.zxing.ResultMetadataType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.ResultMetadataType[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.ResultMetadataType[] r0 = com.google.zxing.ResultMetadataType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.ResultMetadataType[] r0 = (com.google.zxing.ResultMetadataType[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.ResultMetadataType.values():com.google.zxing.ResultMetadataType[]");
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
            com.google.zxing.ResultMetadataType r0 = new com.google.zxing.ResultMetadataType
            java.lang.String r1 = "OTHER"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.zxing.ResultMetadataType.OTHER = r0
            com.google.zxing.ResultMetadataType r1 = new com.google.zxing.ResultMetadataType
            java.lang.String r2 = "ORIENTATION"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.zxing.ResultMetadataType.ORIENTATION = r1
            com.google.zxing.ResultMetadataType r2 = new com.google.zxing.ResultMetadataType
            java.lang.String r3 = "BYTE_SEGMENTS"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.zxing.ResultMetadataType.BYTE_SEGMENTS = r2
            com.google.zxing.ResultMetadataType r3 = new com.google.zxing.ResultMetadataType
            java.lang.String r4 = "ERROR_CORRECTION_LEVEL"
            r5 = 3
            r3.<init>(r4, r5)
            com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL = r3
            com.google.zxing.ResultMetadataType r4 = new com.google.zxing.ResultMetadataType
            java.lang.String r5 = "ISSUE_NUMBER"
            r6 = 4
            r4.<init>(r5, r6)
            com.google.zxing.ResultMetadataType.ISSUE_NUMBER = r4
            com.google.zxing.ResultMetadataType r5 = new com.google.zxing.ResultMetadataType
            java.lang.String r6 = "SUGGESTED_PRICE"
            r7 = 5
            r5.<init>(r6, r7)
            com.google.zxing.ResultMetadataType.SUGGESTED_PRICE = r5
            com.google.zxing.ResultMetadataType r6 = new com.google.zxing.ResultMetadataType
            java.lang.String r7 = "POSSIBLE_COUNTRY"
            r8 = 6
            r6.<init>(r7, r8)
            com.google.zxing.ResultMetadataType.POSSIBLE_COUNTRY = r6
            com.google.zxing.ResultMetadataType r7 = new com.google.zxing.ResultMetadataType
            java.lang.String r8 = "UPC_EAN_EXTENSION"
            r9 = 7
            r7.<init>(r8, r9)
            com.google.zxing.ResultMetadataType.UPC_EAN_EXTENSION = r7
            com.google.zxing.ResultMetadataType r8 = new com.google.zxing.ResultMetadataType
            java.lang.String r9 = "PDF417_EXTRA_METADATA"
            r10 = 8
            r8.<init>(r9, r10)
            com.google.zxing.ResultMetadataType.PDF417_EXTRA_METADATA = r8
            com.google.zxing.ResultMetadataType r9 = new com.google.zxing.ResultMetadataType
            java.lang.String r10 = "STRUCTURED_APPEND_SEQUENCE"
            r11 = 9
            r9.<init>(r10, r11)
            com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_SEQUENCE = r9
            com.google.zxing.ResultMetadataType r10 = new com.google.zxing.ResultMetadataType
            java.lang.String r11 = "STRUCTURED_APPEND_PARITY"
            r12 = 10
            r10.<init>(r11, r12)
            com.google.zxing.ResultMetadataType.STRUCTURED_APPEND_PARITY = r10
            com.google.zxing.ResultMetadataType[] r0 = new com.google.zxing.ResultMetadataType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            com.google.zxing.ResultMetadataType.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.ResultMetadataType.<clinit>():void");
    }
}
