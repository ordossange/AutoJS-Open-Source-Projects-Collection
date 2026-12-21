package com.google.zxing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class DecodeHintType {
    private static final /* synthetic */ DecodeHintType[] $VALUES;
    public static final DecodeHintType ALLOWED_EAN_EXTENSIONS;
    public static final DecodeHintType ALLOWED_LENGTHS;
    public static final DecodeHintType ASSUME_CODE_39_CHECK_DIGIT;
    public static final DecodeHintType ASSUME_GS1;
    public static final DecodeHintType CHARACTER_SET;
    public static final DecodeHintType NEED_RESULT_POINT_CALLBACK;
    public static final DecodeHintType OTHER;
    public static final DecodeHintType POSSIBLE_FORMATS;
    public static final DecodeHintType PURE_BARCODE;
    public static final DecodeHintType RETURN_CODABAR_START_END;
    public static final DecodeHintType TRY_HARDER;
    private final Class<?> valueType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.DecodeHintType valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.DecodeHintType> r0 = com.google.zxing.DecodeHintType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.DecodeHintType r1 = (com.google.zxing.DecodeHintType) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.valueOf(java.lang.String):com.google.zxing.DecodeHintType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.DecodeHintType[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.DecodeHintType[] r0 = com.google.zxing.DecodeHintType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.DecodeHintType[] r0 = (com.google.zxing.DecodeHintType[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.values():com.google.zxing.DecodeHintType[]");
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
            com.google.zxing.DecodeHintType r0 = new com.google.zxing.DecodeHintType
            r1 = 0
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.lang.String r3 = "OTHER"
            r0.<init>(r3, r1, r2)
            com.google.zxing.DecodeHintType.OTHER = r0
            com.google.zxing.DecodeHintType r1 = new com.google.zxing.DecodeHintType
            r2 = 1
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            java.lang.String r4 = "PURE_BARCODE"
            r1.<init>(r4, r2, r3)
            com.google.zxing.DecodeHintType.PURE_BARCODE = r1
            com.google.zxing.DecodeHintType r2 = new com.google.zxing.DecodeHintType
            r3 = 2
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.String r5 = "POSSIBLE_FORMATS"
            r2.<init>(r5, r3, r4)
            com.google.zxing.DecodeHintType.POSSIBLE_FORMATS = r2
            com.google.zxing.DecodeHintType r3 = new com.google.zxing.DecodeHintType
            r4 = 3
            java.lang.Class<java.lang.Void> r5 = java.lang.Void.class
            java.lang.String r6 = "TRY_HARDER"
            r3.<init>(r6, r4, r5)
            com.google.zxing.DecodeHintType.TRY_HARDER = r3
            com.google.zxing.DecodeHintType r4 = new com.google.zxing.DecodeHintType
            r5 = 4
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            java.lang.String r7 = "CHARACTER_SET"
            r4.<init>(r7, r5, r6)
            com.google.zxing.DecodeHintType.CHARACTER_SET = r4
            com.google.zxing.DecodeHintType r5 = new com.google.zxing.DecodeHintType
            java.lang.String r6 = "ALLOWED_LENGTHS"
            r7 = 5
            java.lang.Class<int[]> r8 = int[].class
            r5.<init>(r6, r7, r8)
            com.google.zxing.DecodeHintType.ALLOWED_LENGTHS = r5
            com.google.zxing.DecodeHintType r6 = new com.google.zxing.DecodeHintType
            r7 = 6
            java.lang.Class<java.lang.Void> r9 = java.lang.Void.class
            java.lang.String r10 = "ASSUME_CODE_39_CHECK_DIGIT"
            r6.<init>(r10, r7, r9)
            com.google.zxing.DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT = r6
            com.google.zxing.DecodeHintType r7 = new com.google.zxing.DecodeHintType
            r9 = 7
            java.lang.Class<java.lang.Void> r10 = java.lang.Void.class
            java.lang.String r11 = "ASSUME_GS1"
            r7.<init>(r11, r9, r10)
            com.google.zxing.DecodeHintType.ASSUME_GS1 = r7
            com.google.zxing.DecodeHintType r9 = new com.google.zxing.DecodeHintType
            r10 = 8
            java.lang.Class<java.lang.Void> r11 = java.lang.Void.class
            java.lang.String r12 = "RETURN_CODABAR_START_END"
            r9.<init>(r12, r10, r11)
            com.google.zxing.DecodeHintType.RETURN_CODABAR_START_END = r9
            com.google.zxing.DecodeHintType r10 = new com.google.zxing.DecodeHintType
            r11 = 9
            java.lang.Class<com.google.zxing.ResultPointCallback> r12 = com.google.zxing.ResultPointCallback.class
            java.lang.String r13 = "NEED_RESULT_POINT_CALLBACK"
            r10.<init>(r13, r11, r12)
            com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK = r10
            com.google.zxing.DecodeHintType r11 = new com.google.zxing.DecodeHintType
            java.lang.String r12 = "ALLOWED_EAN_EXTENSIONS"
            r13 = 10
            r11.<init>(r12, r13, r8)
            com.google.zxing.DecodeHintType.ALLOWED_EAN_EXTENSIONS = r11
            r8 = r9
            r9 = r10
            r10 = r11
            com.google.zxing.DecodeHintType[] r0 = new com.google.zxing.DecodeHintType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            com.google.zxing.DecodeHintType.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DecodeHintType(java.lang.String r2, int r3, java.lang.Class r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.valueType = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.<init>(java.lang.String, int, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Class<?> getValueType() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<?> r0 = r1.valueType
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.getValueType():java.lang.Class");
    }
}
