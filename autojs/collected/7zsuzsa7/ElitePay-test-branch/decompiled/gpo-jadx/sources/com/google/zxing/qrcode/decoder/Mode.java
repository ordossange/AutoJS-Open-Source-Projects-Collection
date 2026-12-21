package com.google.zxing.qrcode.decoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class Mode {
    private static final /* synthetic */ Mode[] $VALUES;
    public static final Mode ALPHANUMERIC;
    public static final Mode BYTE;
    public static final Mode ECI;
    public static final Mode FNC1_FIRST_POSITION;
    public static final Mode FNC1_SECOND_POSITION;
    public static final Mode HANZI;
    public static final Mode KANJI;
    public static final Mode NUMERIC;
    public static final Mode STRUCTURED_APPEND;
    public static final Mode TERMINATOR;
    private final int bits;
    private final int[] characterCountBitsForVersions;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.Mode valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.zxing.qrcode.decoder.Mode> r0 = com.google.zxing.qrcode.decoder.Mode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.zxing.qrcode.decoder.Mode r1 = (com.google.zxing.qrcode.decoder.Mode) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.valueOf(java.lang.String):com.google.zxing.qrcode.decoder.Mode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.Mode[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.Mode[] r0 = com.google.zxing.qrcode.decoder.Mode.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.zxing.qrcode.decoder.Mode[] r0 = (com.google.zxing.qrcode.decoder.Mode[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.values():com.google.zxing.qrcode.decoder.Mode[]");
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
            com.google.zxing.qrcode.decoder.Mode r0 = new com.google.zxing.qrcode.decoder.Mode
            r1 = 0
            int[] r2 = new int[]{r1, r1, r1}
            java.lang.String r3 = "TERMINATOR"
            r0.<init>(r3, r1, r2, r1)
            com.google.zxing.qrcode.decoder.Mode.TERMINATOR = r0
            com.google.zxing.qrcode.decoder.Mode r2 = new com.google.zxing.qrcode.decoder.Mode
            r3 = 14
            r4 = 10
            r5 = 12
            int[] r3 = new int[]{r4, r5, r3}
            java.lang.String r6 = "NUMERIC"
            r7 = 1
            r2.<init>(r6, r7, r3, r7)
            com.google.zxing.qrcode.decoder.Mode.NUMERIC = r2
            com.google.zxing.qrcode.decoder.Mode r3 = new com.google.zxing.qrcode.decoder.Mode
            r6 = 9
            r7 = 11
            r8 = 13
            int[] r7 = new int[]{r6, r7, r8}
            java.lang.String r9 = "ALPHANUMERIC"
            r10 = 2
            r3.<init>(r9, r10, r7, r10)
            com.google.zxing.qrcode.decoder.Mode.ALPHANUMERIC = r3
            com.google.zxing.qrcode.decoder.Mode r7 = new com.google.zxing.qrcode.decoder.Mode
            r9 = 3
            int[] r10 = new int[]{r1, r1, r1}
            java.lang.String r11 = "STRUCTURED_APPEND"
            r7.<init>(r11, r9, r10, r9)
            com.google.zxing.qrcode.decoder.Mode.STRUCTURED_APPEND = r7
            com.google.zxing.qrcode.decoder.Mode r9 = new com.google.zxing.qrcode.decoder.Mode
            r10 = 16
            r11 = 8
            int[] r10 = new int[]{r11, r10, r10}
            java.lang.String r12 = "BYTE"
            r13 = 4
            r9.<init>(r12, r13, r10, r13)
            com.google.zxing.qrcode.decoder.Mode.BYTE = r9
            com.google.zxing.qrcode.decoder.Mode r10 = new com.google.zxing.qrcode.decoder.Mode
            int[] r12 = new int[]{r1, r1, r1}
            java.lang.String r13 = "ECI"
            r14 = 5
            r15 = 7
            r10.<init>(r13, r14, r12, r15)
            com.google.zxing.qrcode.decoder.Mode.ECI = r10
            com.google.zxing.qrcode.decoder.Mode r12 = new com.google.zxing.qrcode.decoder.Mode
            r13 = 6
            int[] r8 = new int[]{r11, r4, r5}
            java.lang.String r4 = "KANJI"
            r12.<init>(r4, r13, r8, r11)
            com.google.zxing.qrcode.decoder.Mode.KANJI = r12
            com.google.zxing.qrcode.decoder.Mode r8 = new com.google.zxing.qrcode.decoder.Mode
            java.lang.String r4 = "FNC1_FIRST_POSITION"
            int[] r13 = new int[]{r1, r1, r1}
            r8.<init>(r4, r15, r13, r14)
            com.google.zxing.qrcode.decoder.Mode.FNC1_FIRST_POSITION = r8
            com.google.zxing.qrcode.decoder.Mode r13 = new com.google.zxing.qrcode.decoder.Mode
            java.lang.String r4 = "FNC1_SECOND_POSITION"
            int[] r1 = new int[]{r1, r1, r1}
            r13.<init>(r4, r11, r1, r6)
            com.google.zxing.qrcode.decoder.Mode.FNC1_SECOND_POSITION = r13
            com.google.zxing.qrcode.decoder.Mode r14 = new com.google.zxing.qrcode.decoder.Mode
            java.lang.String r1 = "HANZI"
            r4 = 10
            int[] r4 = new int[]{r11, r4, r5}
            r5 = 13
            r14.<init>(r1, r6, r4, r5)
            com.google.zxing.qrcode.decoder.Mode.HANZI = r14
            r1 = r2
            r2 = r3
            r3 = r7
            r4 = r9
            r5 = r10
            r6 = r12
            r7 = r8
            r8 = r13
            r9 = r14
            com.google.zxing.qrcode.decoder.Mode[] r0 = new com.google.zxing.qrcode.decoder.Mode[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            com.google.zxing.qrcode.decoder.Mode.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Mode(java.lang.String r2, int r3, int[] r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.characterCountBitsForVersions = r4
            r1.bits = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.<init>(java.lang.String, int, int[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.qrcode.decoder.Mode forBits(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L46
            r0 = 1
            if (r1 == r0) goto L43
            r0 = 2
            if (r1 == r0) goto L40
            r0 = 3
            if (r1 == r0) goto L3d
            r0 = 4
            if (r1 == r0) goto L3a
            r0 = 5
            if (r1 == r0) goto L37
            r0 = 7
            if (r1 == r0) goto L34
            r0 = 8
            if (r1 == r0) goto L31
            r0 = 9
            if (r1 == r0) goto L2e
            r0 = 13
            if (r1 != r0) goto L28
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.HANZI
            return r1
        L28:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L2e:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.FNC1_SECOND_POSITION
            return r1
        L31:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.KANJI
            return r1
        L34:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.ECI
            return r1
        L37:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.FNC1_FIRST_POSITION
            return r1
        L3a:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.BYTE
            return r1
        L3d:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.STRUCTURED_APPEND
            return r1
        L40:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.ALPHANUMERIC
            return r1
        L43:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.NUMERIC
            return r1
        L46:
            com.google.zxing.qrcode.decoder.Mode r1 = com.google.zxing.qrcode.decoder.Mode.TERMINATOR
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.forBits(int):com.google.zxing.qrcode.decoder.Mode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCharacterCountBits(com.google.zxing.qrcode.decoder.Version r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getVersionNumber()
            r0 = 9
            if (r2 > r0) goto Lf
            r2 = 0
            goto L16
        Lf:
            r0 = 26
            if (r2 > r0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 2
        L16:
            int[] r0 = r1.characterCountBitsForVersions
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.getCharacterCountBits(com.google.zxing.qrcode.decoder.Version):int");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Mode.getBits():int");
    }
}
