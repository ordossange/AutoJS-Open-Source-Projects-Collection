package com.google.zxing.client.result;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class ParsedResultType {
    private static final /* synthetic */ ParsedResultType[] $VALUES;
    public static final ParsedResultType ADDRESSBOOK;
    public static final ParsedResultType CALENDAR;
    public static final ParsedResultType EMAIL_ADDRESS;
    public static final ParsedResultType GEO;
    public static final ParsedResultType ISBN;
    public static final ParsedResultType PRODUCT;
    public static final ParsedResultType SMS;
    public static final ParsedResultType TEL;
    public static final ParsedResultType TEXT;
    public static final ParsedResultType URI;
    public static final ParsedResultType VIN;
    public static final ParsedResultType WIFI;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ParsedResultType(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.ParsedResultType.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.client.result.ParsedResultType valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.client.result.ParsedResultType> r0 = com.google.zxing.client.result.ParsedResultType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.client.result.ParsedResultType r1 = (com.google.zxing.client.result.ParsedResultType) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.ParsedResultType.valueOf(java.lang.String):com.google.zxing.client.result.ParsedResultType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.client.result.ParsedResultType[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.client.result.ParsedResultType[] r0 = com.google.zxing.client.result.ParsedResultType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.client.result.ParsedResultType[] r0 = (com.google.zxing.client.result.ParsedResultType[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.ParsedResultType.values():com.google.zxing.client.result.ParsedResultType[]");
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
            com.google.zxing.client.result.ParsedResultType r0 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r1 = "ADDRESSBOOK"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.zxing.client.result.ParsedResultType.ADDRESSBOOK = r0
            com.google.zxing.client.result.ParsedResultType r1 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r2 = "EMAIL_ADDRESS"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.zxing.client.result.ParsedResultType.EMAIL_ADDRESS = r1
            com.google.zxing.client.result.ParsedResultType r2 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r3 = "PRODUCT"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.zxing.client.result.ParsedResultType.PRODUCT = r2
            com.google.zxing.client.result.ParsedResultType r3 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r4 = "URI"
            r5 = 3
            r3.<init>(r4, r5)
            com.google.zxing.client.result.ParsedResultType.URI = r3
            com.google.zxing.client.result.ParsedResultType r4 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r5 = "TEXT"
            r6 = 4
            r4.<init>(r5, r6)
            com.google.zxing.client.result.ParsedResultType.TEXT = r4
            com.google.zxing.client.result.ParsedResultType r5 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r6 = "GEO"
            r7 = 5
            r5.<init>(r6, r7)
            com.google.zxing.client.result.ParsedResultType.GEO = r5
            com.google.zxing.client.result.ParsedResultType r6 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r7 = "TEL"
            r8 = 6
            r6.<init>(r7, r8)
            com.google.zxing.client.result.ParsedResultType.TEL = r6
            com.google.zxing.client.result.ParsedResultType r7 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r8 = "SMS"
            r9 = 7
            r7.<init>(r8, r9)
            com.google.zxing.client.result.ParsedResultType.SMS = r7
            com.google.zxing.client.result.ParsedResultType r8 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r9 = "CALENDAR"
            r10 = 8
            r8.<init>(r9, r10)
            com.google.zxing.client.result.ParsedResultType.CALENDAR = r8
            com.google.zxing.client.result.ParsedResultType r9 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r10 = "WIFI"
            r11 = 9
            r9.<init>(r10, r11)
            com.google.zxing.client.result.ParsedResultType.WIFI = r9
            com.google.zxing.client.result.ParsedResultType r10 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r11 = "ISBN"
            r12 = 10
            r10.<init>(r11, r12)
            com.google.zxing.client.result.ParsedResultType.ISBN = r10
            com.google.zxing.client.result.ParsedResultType r11 = new com.google.zxing.client.result.ParsedResultType
            java.lang.String r12 = "VIN"
            r13 = 11
            r11.<init>(r12, r13)
            com.google.zxing.client.result.ParsedResultType.VIN = r11
            com.google.zxing.client.result.ParsedResultType[] r0 = new com.google.zxing.client.result.ParsedResultType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            com.google.zxing.client.result.ParsedResultType.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.ParsedResultType.<clinit>():void");
    }
}
