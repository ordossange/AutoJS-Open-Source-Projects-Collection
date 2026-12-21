package com.google.zxing.aztec.decoder;

import com.google.zxing.aztec.AztecDetectorResult;

/* JADX INFO: loaded from: classes.dex */
public final class Decoder {
    private static final String[] DIGIT_TABLE;
    private static final String[] LOWER_TABLE;
    private static final String[] MIXED_TABLE;
    private static final String[] PUNCT_TABLE;
    private static final String[] UPPER_TABLE;
    private AztecDetectorResult ddata;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int totalBitsInLayer(int r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto La
            r2 = 88
            goto Lc
        La:
            r2 = 112(0x70, float:1.57E-43)
        Lc:
            int r0 = r1 * 16
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.totalBitsInLayer(int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Decoder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.<init>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class Table {
        private static final /* synthetic */ Table[] $VALUES;
        public static final Table BINARY;
        public static final Table DIGIT;
        public static final Table LOWER;
        public static final Table MIXED;
        public static final Table PUNCT;
        public static final Table UPPER;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Table(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.Table.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.zxing.aztec.decoder.Decoder.Table valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.zxing.aztec.decoder.Decoder$Table> r0 = com.google.zxing.aztec.decoder.Decoder.Table.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.zxing.aztec.decoder.Decoder$Table r1 = (com.google.zxing.aztec.decoder.Decoder.Table) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.Table.valueOf(java.lang.String):com.google.zxing.aztec.decoder.Decoder$Table");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.zxing.aztec.decoder.Decoder.Table[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.aztec.decoder.Decoder$Table[] r0 = com.google.zxing.aztec.decoder.Decoder.Table.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.zxing.aztec.decoder.Decoder$Table[] r0 = (com.google.zxing.aztec.decoder.Decoder.Table[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.Table.values():com.google.zxing.aztec.decoder.Decoder$Table[]");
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
                com.google.zxing.aztec.decoder.Decoder$Table r0 = new com.google.zxing.aztec.decoder.Decoder$Table
                java.lang.String r1 = "UPPER"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.zxing.aztec.decoder.Decoder.Table.UPPER = r0
                com.google.zxing.aztec.decoder.Decoder$Table r1 = new com.google.zxing.aztec.decoder.Decoder$Table
                java.lang.String r2 = "LOWER"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.zxing.aztec.decoder.Decoder.Table.LOWER = r1
                com.google.zxing.aztec.decoder.Decoder$Table r2 = new com.google.zxing.aztec.decoder.Decoder$Table
                java.lang.String r3 = "MIXED"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.zxing.aztec.decoder.Decoder.Table.MIXED = r2
                com.google.zxing.aztec.decoder.Decoder$Table r3 = new com.google.zxing.aztec.decoder.Decoder$Table
                java.lang.String r4 = "DIGIT"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.zxing.aztec.decoder.Decoder.Table.DIGIT = r3
                com.google.zxing.aztec.decoder.Decoder$Table r4 = new com.google.zxing.aztec.decoder.Decoder$Table
                java.lang.String r5 = "PUNCT"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.zxing.aztec.decoder.Decoder.Table.PUNCT = r4
                com.google.zxing.aztec.decoder.Decoder$Table r5 = new com.google.zxing.aztec.decoder.Decoder$Table
                java.lang.String r6 = "BINARY"
                r7 = 5
                r5.<init>(r6, r7)
                com.google.zxing.aztec.decoder.Decoder.Table.BINARY = r5
                com.google.zxing.aztec.decoder.Decoder$Table[] r0 = new com.google.zxing.aztec.decoder.Decoder.Table[]{r0, r1, r2, r3, r4, r5}
                com.google.zxing.aztec.decoder.Decoder.Table.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.Table.<clinit>():void");
        }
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
            Method dump skipped, instruction units count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DecoderResult decode(com.google.zxing.aztec.AztecDetectorResult r3) throws com.google.zxing.FormatException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ddata = r3
            com.google.zxing.common.BitMatrix r3 = r3.getBits()
            boolean[] r3 = r2.extractBits(r3)
            boolean[] r3 = r2.correctBits(r3)
            java.lang.String r3 = getEncodedData(r3)
            com.google.zxing.common.DecoderResult r0 = new com.google.zxing.common.DecoderResult
            r1 = 0
            r0.<init>(r1, r3, r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.decode(com.google.zxing.aztec.AztecDetectorResult):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String highLevelDecode(boolean[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = getEncodedData(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.highLevelDecode(boolean[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getEncodedData(boolean[] r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.UPPER
            com.google.zxing.aztec.decoder.Decoder$Table r2 = com.google.zxing.aztec.decoder.Decoder.Table.UPPER
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r4 = 20
            r3.<init>(r4)
            r4 = 0
            r5 = r4
        L13:
            if (r5 >= r0) goto L89
            com.google.zxing.aztec.decoder.Decoder$Table r6 = com.google.zxing.aztec.decoder.Decoder.Table.BINARY
            r7 = 5
            if (r2 != r6) goto L53
            int r2 = r0 - r5
            if (r2 >= r7) goto L20
            goto L89
        L20:
            int r2 = readCode(r9, r5, r7)
            int r6 = r5 + 5
            if (r2 != 0) goto L38
            int r2 = r0 - r6
            r7 = 11
            if (r2 >= r7) goto L30
            goto L89
        L30:
            int r2 = readCode(r9, r6, r7)
            int r2 = r2 + 31
            int r6 = r5 + 16
        L38:
            r5 = r4
        L39:
            if (r5 >= r2) goto L50
            int r7 = r0 - r6
            r8 = 8
            if (r7 >= r8) goto L43
            r5 = r0
            goto L51
        L43:
            int r7 = readCode(r9, r6, r8)
            char r7 = (char) r7
            r3.append(r7)
            int r6 = r6 + 8
            int r5 = r5 + 1
            goto L39
        L50:
            r5 = r6
        L51:
            r2 = r1
            goto L13
        L53:
            com.google.zxing.aztec.decoder.Decoder$Table r6 = com.google.zxing.aztec.decoder.Decoder.Table.DIGIT
            if (r2 != r6) goto L59
            r6 = 4
            goto L5a
        L59:
            r6 = r7
        L5a:
            int r8 = r0 - r5
            if (r8 >= r6) goto L5f
            goto L89
        L5f:
            int r8 = readCode(r9, r5, r6)
            int r5 = r5 + r6
            java.lang.String r2 = getCharacter(r2, r8)
            java.lang.String r6 = "CTRL_"
            boolean r6 = r2.startsWith(r6)
            if (r6 == 0) goto L85
            char r6 = r2.charAt(r7)
            com.google.zxing.aztec.decoder.Decoder$Table r6 = getTable(r6)
            r7 = 6
            char r2 = r2.charAt(r7)
            r7 = 76
            if (r2 != r7) goto L83
            r1 = r6
            goto L51
        L83:
            r2 = r6
            goto L13
        L85:
            r3.append(r2)
            goto L51
        L89:
            java.lang.String r9 = r3.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.getEncodedData(boolean[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.aztec.decoder.Decoder.Table getTable(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 66
            if (r1 == r0) goto L28
            r0 = 68
            if (r1 == r0) goto L25
            r0 = 80
            if (r1 == r0) goto L22
            r0 = 76
            if (r1 == r0) goto L1f
            r0 = 77
            if (r1 == r0) goto L1c
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.UPPER
            return r1
        L1c:
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.MIXED
            return r1
        L1f:
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.LOWER
            return r1
        L22:
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.PUNCT
            return r1
        L25:
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.DIGIT
            return r1
        L28:
            com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.BINARY
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.getTable(char):com.google.zxing.aztec.decoder.Decoder$Table");
    }

    /* JADX INFO: renamed from: com.google.zxing.aztec.decoder.Decoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table;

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
                com.google.zxing.aztec.decoder.Decoder$Table[] r0 = com.google.zxing.aztec.decoder.Decoder.Table.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table = r0
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.UPPER     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.LOWER     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.MIXED     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.PUNCT     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table     // Catch: java.lang.NoSuchFieldError -> L43
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.DIGIT     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getCharacter(com.google.zxing.aztec.decoder.Decoder.Table r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.zxing.aztec.decoder.Decoder.AnonymousClass1.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L38
            r0 = 2
            if (r1 == r0) goto L33
            r0 = 3
            if (r1 == r0) goto L2e
            r0 = 4
            if (r1 == r0) goto L29
            r0 = 5
            if (r1 != r0) goto L21
            java.lang.String[] r1 = com.google.zxing.aztec.decoder.Decoder.DIGIT_TABLE
            r1 = r1[r2]
            return r1
        L21:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Bad table"
            r1.<init>(r2)
            throw r1
        L29:
            java.lang.String[] r1 = com.google.zxing.aztec.decoder.Decoder.PUNCT_TABLE
            r1 = r1[r2]
            return r1
        L2e:
            java.lang.String[] r1 = com.google.zxing.aztec.decoder.Decoder.MIXED_TABLE
            r1 = r1[r2]
            return r1
        L33:
            java.lang.String[] r1 = com.google.zxing.aztec.decoder.Decoder.LOWER_TABLE
            r1 = r1[r2]
            return r1
        L38:
            java.lang.String[] r1 = com.google.zxing.aztec.decoder.Decoder.UPPER_TABLE
            r1 = r1[r2]
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.getCharacter(com.google.zxing.aztec.decoder.Decoder$Table, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean[] correctBits(boolean[] r14) throws com.google.zxing.FormatException {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.aztec.AztecDetectorResult r0 = r13.ddata
            int r0 = r0.getNbLayers()
            r1 = 2
            if (r0 > r1) goto L12
            com.google.zxing.common.reedsolomon.GenericGF r0 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_6
            r2 = 6
            goto L32
        L12:
            com.google.zxing.aztec.AztecDetectorResult r0 = r13.ddata
            int r0 = r0.getNbLayers()
            r2 = 8
            if (r0 > r2) goto L1f
            com.google.zxing.common.reedsolomon.GenericGF r0 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_8
            goto L32
        L1f:
            com.google.zxing.aztec.AztecDetectorResult r0 = r13.ddata
            int r0 = r0.getNbLayers()
            r2 = 22
            if (r0 > r2) goto L2e
            com.google.zxing.common.reedsolomon.GenericGF r0 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_10
            r2 = 10
            goto L32
        L2e:
            com.google.zxing.common.reedsolomon.GenericGF r0 = com.google.zxing.common.reedsolomon.GenericGF.AZTEC_DATA_12
            r2 = 12
        L32:
            com.google.zxing.aztec.AztecDetectorResult r3 = r13.ddata
            int r3 = r3.getNbDatablocks()
            int r4 = r14.length
            int r4 = r4 / r2
            if (r4 < r3) goto Lb5
            int r5 = r14.length
            int r5 = r5 % r2
            int r6 = r4 - r3
            int[] r7 = new int[r4]
            r8 = 0
            r9 = r8
        L44:
            if (r9 >= r4) goto L50
            int r10 = readCode(r14, r5, r2)
            r7[r9] = r10
            int r9 = r9 + 1
            int r5 = r5 + r2
            goto L44
        L50:
            com.google.zxing.common.reedsolomon.ReedSolomonDecoder r14 = new com.google.zxing.common.reedsolomon.ReedSolomonDecoder     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> Laf
            r14.<init>(r0)     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> Laf
            r14.decode(r7, r6)     // Catch: com.google.zxing.common.reedsolomon.ReedSolomonException -> Laf
            r14 = 1
            int r0 = r14 << r2
            int r4 = r0 + (-1)
            r5 = r8
            r6 = r5
        L5f:
            if (r5 >= r3) goto L77
            r9 = r7[r5]
            if (r9 == 0) goto L72
            if (r9 == r4) goto L72
            if (r9 == r14) goto L6d
            int r10 = r0 + (-2)
            if (r9 != r10) goto L6f
        L6d:
            int r6 = r6 + 1
        L6f:
            int r5 = r5 + 1
            goto L5f
        L72:
            com.google.zxing.FormatException r14 = com.google.zxing.FormatException.getFormatInstance()
            throw r14
        L77:
            int r4 = r3 * r2
            int r4 = r4 - r6
            boolean[] r4 = new boolean[r4]
            r5 = r8
            r6 = r5
        L7e:
            if (r5 >= r3) goto Lae
            r9 = r7[r5]
            if (r9 == r14) goto L9d
            int r10 = r0 + (-2)
            if (r9 != r10) goto L89
            goto L9d
        L89:
            int r10 = r2 + (-1)
        L8b:
            if (r10 < 0) goto Lab
            int r11 = r6 + 1
            int r12 = r14 << r10
            r12 = r12 & r9
            if (r12 == 0) goto L96
            r12 = r14
            goto L97
        L96:
            r12 = r8
        L97:
            r4[r6] = r12
            int r10 = r10 + (-1)
            r6 = r11
            goto L8b
        L9d:
            int r10 = r6 + r2
            int r10 = r10 - r14
            if (r9 <= r14) goto La4
            r9 = r14
            goto La5
        La4:
            r9 = r8
        La5:
            java.util.Arrays.fill(r4, r6, r10, r9)
            int r9 = r2 + (-1)
            int r6 = r6 + r9
        Lab:
            int r5 = r5 + 1
            goto L7e
        Lae:
            return r4
        Laf:
            r14 = move-exception
            com.google.zxing.FormatException r14 = com.google.zxing.FormatException.getFormatInstance(r14)
            throw r14
        Lb5:
            com.google.zxing.FormatException r14 = com.google.zxing.FormatException.getFormatInstance()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.correctBits(boolean[]):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean[] extractBits(com.google.zxing.common.BitMatrix r20) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.extractBits(com.google.zxing.common.BitMatrix):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int readCode(boolean[] r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r4
        L7:
            int r2 = r4 + r5
            if (r1 >= r2) goto L16
            int r0 = r0 << 1
            boolean r2 = r3[r1]
            if (r2 == 0) goto L13
            r0 = r0 | 1
        L13:
            int r1 = r1 + 1
            goto L7
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.readCode(boolean[], int, int):int");
    }
}
