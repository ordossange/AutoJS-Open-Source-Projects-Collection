package com.google.gson.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class JsonToken {
    private static final /* synthetic */ JsonToken[] $VALUES;
    public static final JsonToken BEGIN_ARRAY;
    public static final JsonToken BEGIN_OBJECT;
    public static final JsonToken BOOLEAN;
    public static final JsonToken END_ARRAY;
    public static final JsonToken END_DOCUMENT;
    public static final JsonToken END_OBJECT;
    public static final JsonToken NAME;
    public static final JsonToken NULL;
    public static final JsonToken NUMBER;
    public static final JsonToken STRING;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private JsonToken(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonToken.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.gson.stream.JsonToken valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.gson.stream.JsonToken> r0 = com.google.gson.stream.JsonToken.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.gson.stream.JsonToken r1 = (com.google.gson.stream.JsonToken) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonToken.valueOf(java.lang.String):com.google.gson.stream.JsonToken");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.gson.stream.JsonToken[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.gson.stream.JsonToken[] r0 = com.google.gson.stream.JsonToken.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.gson.stream.JsonToken[] r0 = (com.google.gson.stream.JsonToken[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonToken.values():com.google.gson.stream.JsonToken[]");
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
            com.google.gson.stream.JsonToken r0 = new com.google.gson.stream.JsonToken
            java.lang.String r1 = "BEGIN_ARRAY"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.gson.stream.JsonToken.BEGIN_ARRAY = r0
            com.google.gson.stream.JsonToken r1 = new com.google.gson.stream.JsonToken
            java.lang.String r2 = "END_ARRAY"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.gson.stream.JsonToken.END_ARRAY = r1
            com.google.gson.stream.JsonToken r2 = new com.google.gson.stream.JsonToken
            java.lang.String r3 = "BEGIN_OBJECT"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.gson.stream.JsonToken.BEGIN_OBJECT = r2
            com.google.gson.stream.JsonToken r3 = new com.google.gson.stream.JsonToken
            java.lang.String r4 = "END_OBJECT"
            r5 = 3
            r3.<init>(r4, r5)
            com.google.gson.stream.JsonToken.END_OBJECT = r3
            com.google.gson.stream.JsonToken r4 = new com.google.gson.stream.JsonToken
            java.lang.String r5 = "NAME"
            r6 = 4
            r4.<init>(r5, r6)
            com.google.gson.stream.JsonToken.NAME = r4
            com.google.gson.stream.JsonToken r5 = new com.google.gson.stream.JsonToken
            java.lang.String r6 = "STRING"
            r7 = 5
            r5.<init>(r6, r7)
            com.google.gson.stream.JsonToken.STRING = r5
            com.google.gson.stream.JsonToken r6 = new com.google.gson.stream.JsonToken
            java.lang.String r7 = "NUMBER"
            r8 = 6
            r6.<init>(r7, r8)
            com.google.gson.stream.JsonToken.NUMBER = r6
            com.google.gson.stream.JsonToken r7 = new com.google.gson.stream.JsonToken
            java.lang.String r8 = "BOOLEAN"
            r9 = 7
            r7.<init>(r8, r9)
            com.google.gson.stream.JsonToken.BOOLEAN = r7
            com.google.gson.stream.JsonToken r8 = new com.google.gson.stream.JsonToken
            java.lang.String r9 = "NULL"
            r10 = 8
            r8.<init>(r9, r10)
            com.google.gson.stream.JsonToken.NULL = r8
            com.google.gson.stream.JsonToken r9 = new com.google.gson.stream.JsonToken
            java.lang.String r10 = "END_DOCUMENT"
            r11 = 9
            r9.<init>(r10, r11)
            com.google.gson.stream.JsonToken.END_DOCUMENT = r9
            com.google.gson.stream.JsonToken[] r0 = new com.google.gson.stream.JsonToken[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            com.google.gson.stream.JsonToken.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonToken.<clinit>():void");
    }
}
