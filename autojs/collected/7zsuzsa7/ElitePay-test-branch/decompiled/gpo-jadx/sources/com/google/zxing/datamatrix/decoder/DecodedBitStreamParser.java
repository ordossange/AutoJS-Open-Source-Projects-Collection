package com.google.zxing.datamatrix.decoder;

/* JADX INFO: loaded from: classes2.dex */
final class DecodedBitStreamParser {
    private static final char[] C40_BASIC_SET_CHARS;
    private static final char[] C40_SHIFT2_SET_CHARS;
    private static final char[] TEXT_BASIC_SET_CHARS;
    private static final char[] TEXT_SHIFT2_SET_CHARS;
    private static final char[] TEXT_SHIFT3_SET_CHARS;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class Mode {
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode ANSIX12_ENCODE;
        public static final Mode ASCII_ENCODE;
        public static final Mode BASE256_ENCODE;
        public static final Mode C40_ENCODE;
        public static final Mode EDIFACT_ENCODE;
        public static final Mode PAD_ENCODE;
        public static final Mode TEXT_ENCODE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Mode(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode> r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = (com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.valueOf(java.lang.String):com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode[] r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode[] r0 = (com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.values():com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode[]");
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
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r0 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r1 = "PAD_ENCODE"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.PAD_ENCODE = r0
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r2 = "ASCII_ENCODE"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ASCII_ENCODE = r1
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r2 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r3 = "C40_ENCODE"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.C40_ENCODE = r2
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r3 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r4 = "TEXT_ENCODE"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.TEXT_ENCODE = r3
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r4 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r5 = "ANSIX12_ENCODE"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ANSIX12_ENCODE = r4
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r6 = "EDIFACT_ENCODE"
                r7 = 5
                r5.<init>(r6, r7)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.EDIFACT_ENCODE = r5
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r6 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode
                java.lang.String r7 = "BASE256_ENCODE"
                r8 = 6
                r6.<init>(r7, r8)
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.BASE256_ENCODE = r6
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode[] r0 = new com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode[]{r0, r1, r2, r3, r4, r5, r6}
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.<clinit>():void");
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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 40
            char[] r1 = new char[r0]
            r1 = {x002a: FILL_ARRAY_DATA , data: [42, 42, 42, 32, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90} // fill-array
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.C40_BASIC_SET_CHARS = r1
            r1 = 27
            char[] r1 = new char[r1]
            r1 = {x0056: FILL_ARRAY_DATA , data: [33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 64, 91, 92, 93, 94, 95} // fill-array
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.C40_SHIFT2_SET_CHARS = r1
            char[] r0 = new char[r0]
            r0 = {x0076: FILL_ARRAY_DATA , data: [42, 42, 42, 32, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122} // fill-array
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_BASIC_SET_CHARS = r0
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_SHIFT2_SET_CHARS = r1
            r0 = 32
            char[] r0 = new char[r0]
            r0 = {x00a2: FILL_ARRAY_DATA , data: [96, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 123, 124, 125, 126, 127} // fill-array
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_SHIFT3_SET_CHARS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DecodedBitStreamParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.DecoderResult decode(byte[] r7) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitSource r0 = new com.google.zxing.common.BitSource
            r0.<init>(r7)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 100
            r1.<init>(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 0
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 1
            r3.<init>(r4)
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ASCII_ENCODE
        L1f:
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r6 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ASCII_ENCODE
            if (r5 != r6) goto L28
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = decodeAsciiSegment(r0, r1, r2)
            goto L58
        L28:
            int[] r6 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode
            int r5 = r5.ordinal()
            r5 = r6[r5]
            if (r5 == r4) goto L53
            r6 = 2
            if (r5 == r6) goto L4f
            r6 = 3
            if (r5 == r6) goto L4b
            r6 = 4
            if (r5 == r6) goto L47
            r6 = 5
            if (r5 != r6) goto L42
            decodeBase256Segment(r0, r1, r3)
            goto L56
        L42:
            com.google.zxing.FormatException r7 = com.google.zxing.FormatException.getFormatInstance()
            throw r7
        L47:
            decodeEdifactSegment(r0, r1)
            goto L56
        L4b:
            decodeAnsiX12Segment(r0, r1)
            goto L56
        L4f:
            decodeTextSegment(r0, r1)
            goto L56
        L53:
            decodeC40Segment(r0, r1)
        L56:
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ASCII_ENCODE
        L58:
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r6 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.PAD_ENCODE
            if (r5 == r6) goto L62
            int r6 = r0.available()
            if (r6 > 0) goto L1f
        L62:
            int r0 = r2.length()
            if (r0 <= 0) goto L6b
            r1.append(r2)
        L6b:
            com.google.zxing.common.DecoderResult r0 = new com.google.zxing.common.DecoderResult
            java.lang.String r1 = r1.toString()
            boolean r2 = r3.isEmpty()
            r4 = 0
            if (r2 == 0) goto L79
            r3 = r4
        L79:
            r0.<init>(r7, r1, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decode(byte[]):com.google.zxing.common.DecoderResult");
    }

    /* JADX INFO: renamed from: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode;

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
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode[] r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode = r0
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.C40_ENCODE     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.TEXT_ENCODE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ANSIX12_ENCODE     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.EDIFACT_ENCODE     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode     // Catch: java.lang.NoSuchFieldError -> L43
                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.BASE256_ENCODE     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.AnonymousClass1.<clinit>():void");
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
    private static com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode decodeAsciiSegment(com.google.zxing.common.BitSource r5, java.lang.StringBuilder r6, java.lang.StringBuilder r7) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 8
            int r2 = r5.readBits(r2)
            if (r2 == 0) goto Lb5
            r3 = 1
            r4 = 128(0x80, float:1.8E-43)
            if (r2 > r4) goto L20
            if (r1 == 0) goto L18
            int r2 = r2 + 128
        L18:
            int r2 = r2 - r3
            char r5 = (char) r2
            r6.append(r5)
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ASCII_ENCODE
            return r5
        L20:
            r4 = 129(0x81, float:1.81E-43)
            if (r2 != r4) goto L27
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.PAD_ENCODE
            return r5
        L27:
            r4 = 229(0xe5, float:3.21E-43)
            if (r2 > r4) goto L3b
            int r2 = r2 + (-130)
            r3 = 10
            if (r2 >= r3) goto L36
            r3 = 48
            r6.append(r3)
        L36:
            r6.append(r2)
            goto Lac
        L3b:
            r4 = 230(0xe6, float:3.22E-43)
            if (r2 != r4) goto L42
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.C40_ENCODE
            return r5
        L42:
            r4 = 231(0xe7, float:3.24E-43)
            if (r2 != r4) goto L49
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.BASE256_ENCODE
            return r5
        L49:
            r4 = 232(0xe8, float:3.25E-43)
            if (r2 != r4) goto L53
            r2 = 29
            r6.append(r2)
            goto Lac
        L53:
            r4 = 233(0xe9, float:3.27E-43)
            if (r2 == r4) goto Lac
            r4 = 234(0xea, float:3.28E-43)
            if (r2 != r4) goto L5c
            goto Lac
        L5c:
            r4 = 235(0xeb, float:3.3E-43)
            if (r2 != r4) goto L62
            r1 = r3
            goto Lac
        L62:
            r3 = 236(0xec, float:3.31E-43)
            java.lang.String r4 = "\u001e\u0004"
            if (r2 != r3) goto L71
            java.lang.String r2 = "[)>\u001e05\u001d"
            r6.append(r2)
            r7.insert(r0, r4)
            goto Lac
        L71:
            r3 = 237(0xed, float:3.32E-43)
            if (r2 != r3) goto L7e
            java.lang.String r2 = "[)>\u001e06\u001d"
            r6.append(r2)
            r7.insert(r0, r4)
            goto Lac
        L7e:
            r3 = 238(0xee, float:3.34E-43)
            if (r2 != r3) goto L85
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ANSIX12_ENCODE
            return r5
        L85:
            r3 = 239(0xef, float:3.35E-43)
            if (r2 != r3) goto L8c
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.TEXT_ENCODE
            return r5
        L8c:
            r3 = 240(0xf0, float:3.36E-43)
            if (r2 != r3) goto L93
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.EDIFACT_ENCODE
            return r5
        L93:
            r3 = 241(0xf1, float:3.38E-43)
            if (r2 != r3) goto L98
            goto Lac
        L98:
            r3 = 242(0xf2, float:3.39E-43)
            if (r2 < r3) goto Lac
            r3 = 254(0xfe, float:3.56E-43)
            if (r2 != r3) goto La7
            int r2 = r5.available()
            if (r2 != 0) goto La7
            goto Lac
        La7:
            com.google.zxing.FormatException r5 = com.google.zxing.FormatException.getFormatInstance()
            throw r5
        Lac:
            int r2 = r5.available()
            if (r2 > 0) goto L7
            com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode r5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.Mode.ASCII_ENCODE
            return r5
        Lb5:
            com.google.zxing.FormatException r5 = com.google.zxing.FormatException.getFormatInstance()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decodeAsciiSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder, java.lang.StringBuilder):com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$Mode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeC40Segment(com.google.zxing.common.BitSource r9, java.lang.StringBuilder r10) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
            r4 = r3
        Lb:
            int r5 = r9.available()
            r6 = 8
            if (r5 != r6) goto L14
            return
        L14:
            int r5 = r9.readBits(r6)
            r7 = 254(0xfe, float:3.56E-43)
            if (r5 != r7) goto L1d
            return
        L1d:
            int r6 = r9.readBits(r6)
            parseTwoBytes(r5, r6, r1)
            r5 = r2
        L25:
            if (r5 >= r0) goto La3
            r6 = r1[r5]
            if (r4 == 0) goto L81
            r7 = 1
            if (r4 == r7) goto L71
            r8 = 2
            if (r4 == r8) goto L48
            if (r4 != r0) goto L43
            if (r3 == 0) goto L3c
            int r6 = r6 + 224
            char r3 = (char) r6
            r10.append(r3)
            goto L79
        L3c:
            int r6 = r6 + 96
            char r4 = (char) r6
            r10.append(r4)
            goto L7f
        L43:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L48:
            char[] r4 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.C40_SHIFT2_SET_CHARS
            int r8 = r4.length
            if (r6 >= r8) goto L5c
            char r4 = r4[r6]
            if (r3 == 0) goto L58
            int r4 = r4 + 128
            char r3 = (char) r4
            r10.append(r3)
            goto L79
        L58:
            r10.append(r4)
            goto L7f
        L5c:
            r4 = 27
            if (r6 != r4) goto L66
            r4 = 29
            r10.append(r4)
            goto L7f
        L66:
            r3 = 30
            if (r6 != r3) goto L6c
            r3 = r7
            goto L7f
        L6c:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L71:
            if (r3 == 0) goto L7b
            int r6 = r6 + 128
            char r3 = (char) r6
            r10.append(r3)
        L79:
            r3 = r2
            goto L7f
        L7b:
            char r4 = (char) r6
            r10.append(r4)
        L7f:
            r4 = r2
            goto L9b
        L81:
            if (r6 >= r0) goto L87
            int r6 = r6 + 1
            r4 = r6
            goto L9b
        L87:
            char[] r7 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.C40_BASIC_SET_CHARS
            int r8 = r7.length
            if (r6 >= r8) goto L9e
            char r6 = r7[r6]
            if (r3 == 0) goto L98
            int r6 = r6 + 128
            char r3 = (char) r6
            r10.append(r3)
            r3 = r2
            goto L9b
        L98:
            r10.append(r6)
        L9b:
            int r5 = r5 + 1
            goto L25
        L9e:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        La3:
            int r5 = r9.available()
            if (r5 > 0) goto Lb
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decodeC40Segment(com.google.zxing.common.BitSource, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeTextSegment(com.google.zxing.common.BitSource r9, java.lang.StringBuilder r10) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
            r4 = r3
        Lb:
            int r5 = r9.available()
            r6 = 8
            if (r5 != r6) goto L14
            return
        L14:
            int r5 = r9.readBits(r6)
            r7 = 254(0xfe, float:3.56E-43)
            if (r5 != r7) goto L1d
            return
        L1d:
            int r6 = r9.readBits(r6)
            parseTwoBytes(r5, r6, r1)
            r5 = r2
        L25:
            if (r5 >= r0) goto Lad
            r6 = r1[r5]
            if (r4 == 0) goto L8a
            r7 = 1
            if (r4 == r7) goto L7a
            r8 = 2
            if (r4 == r8) goto L51
            if (r4 != r0) goto L4c
            char[] r4 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_SHIFT3_SET_CHARS
            int r7 = r4.length
            if (r6 >= r7) goto L47
            char r4 = r4[r6]
            if (r3 == 0) goto L43
            int r4 = r4 + 128
            char r3 = (char) r4
            r10.append(r3)
            goto L82
        L43:
            r10.append(r4)
            goto L88
        L47:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L4c:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L51:
            char[] r4 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_SHIFT2_SET_CHARS
            int r8 = r4.length
            if (r6 >= r8) goto L65
            char r4 = r4[r6]
            if (r3 == 0) goto L61
            int r4 = r4 + 128
            char r3 = (char) r4
            r10.append(r3)
            goto L82
        L61:
            r10.append(r4)
            goto L88
        L65:
            r4 = 27
            if (r6 != r4) goto L6f
            r4 = 29
            r10.append(r4)
            goto L88
        L6f:
            r3 = 30
            if (r6 != r3) goto L75
            r3 = r7
            goto L88
        L75:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L7a:
            if (r3 == 0) goto L84
            int r6 = r6 + 128
            char r3 = (char) r6
            r10.append(r3)
        L82:
            r3 = r2
            goto L88
        L84:
            char r4 = (char) r6
            r10.append(r4)
        L88:
            r4 = r2
            goto La4
        L8a:
            if (r6 >= r0) goto L90
            int r6 = r6 + 1
            r4 = r6
            goto La4
        L90:
            char[] r7 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_BASIC_SET_CHARS
            int r8 = r7.length
            if (r6 >= r8) goto La8
            char r6 = r7[r6]
            if (r3 == 0) goto La1
            int r6 = r6 + 128
            char r3 = (char) r6
            r10.append(r3)
            r3 = r2
            goto La4
        La1:
            r10.append(r6)
        La4:
            int r5 = r5 + 1
            goto L25
        La8:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        Lad:
            int r5 = r9.available()
            if (r5 > 0) goto Lb
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decodeTextSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeAnsiX12Segment(com.google.zxing.common.BitSource r5, java.lang.StringBuilder r6) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            int[] r1 = new int[r0]
        L8:
            int r2 = r5.available()
            r3 = 8
            if (r2 != r3) goto L11
            return
        L11:
            int r2 = r5.readBits(r3)
            r4 = 254(0xfe, float:3.56E-43)
            if (r2 != r4) goto L1a
            return
        L1a:
            int r3 = r5.readBits(r3)
            parseTwoBytes(r2, r3, r1)
            r2 = 0
        L22:
            if (r2 >= r0) goto L65
            r3 = r1[r2]
            if (r3 != 0) goto L2e
            r3 = 13
            r6.append(r3)
            goto L5d
        L2e:
            r4 = 1
            if (r3 != r4) goto L37
            r3 = 42
            r6.append(r3)
            goto L5d
        L37:
            r4 = 2
            if (r3 != r4) goto L40
            r3 = 62
            r6.append(r3)
            goto L5d
        L40:
            if (r3 != r0) goto L48
            r3 = 32
            r6.append(r3)
            goto L5d
        L48:
            r4 = 14
            if (r3 >= r4) goto L53
            int r3 = r3 + 44
            char r3 = (char) r3
            r6.append(r3)
            goto L5d
        L53:
            r4 = 40
            if (r3 >= r4) goto L60
            int r3 = r3 + 51
            char r3 = (char) r3
            r6.append(r3)
        L5d:
            int r2 = r2 + 1
            goto L22
        L60:
            com.google.zxing.FormatException r5 = com.google.zxing.FormatException.getFormatInstance()
            throw r5
        L65:
            int r2 = r5.available()
            if (r2 > 0) goto L8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decodeAnsiX12Segment(com.google.zxing.common.BitSource, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void parseTwoBytes(int r2, int r3, int[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 8
            int r2 = r2 + r3
            r3 = 1
            int r2 = r2 - r3
            int r0 = r2 / 1600
            r1 = 0
            r4[r1] = r0
            int r0 = r0 * 1600
            int r2 = r2 - r0
            int r0 = r2 / 40
            r4[r3] = r0
            int r0 = r0 * 40
            int r2 = r2 - r0
            r3 = 2
            r4[r3] = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.parseTwoBytes(int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeEdifactSegment(com.google.zxing.common.BitSource r3, java.lang.StringBuilder r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.available()
            r1 = 16
            if (r0 > r1) goto Le
            return
        Le:
            r0 = 0
        Lf:
            r1 = 4
            if (r0 >= r1) goto L36
            r1 = 6
            int r1 = r3.readBits(r1)
            r2 = 31
            if (r1 != r2) goto L29
            int r4 = r3.getBitOffset()
            r0 = 8
            int r4 = 8 - r4
            if (r4 == r0) goto L28
            r3.readBits(r4)
        L28:
            return
        L29:
            r2 = r1 & 32
            if (r2 != 0) goto L2f
            r1 = r1 | 64
        L2f:
            char r1 = (char) r1
            r4.append(r1)
            int r0 = r0 + 1
            goto Lf
        L36:
            int r0 = r3.available()
            if (r0 > 0) goto L5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decodeEdifactSegment(com.google.zxing.common.BitSource, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeBase256Segment(com.google.zxing.common.BitSource r7, java.lang.StringBuilder r8, java.util.Collection<byte[]> r9) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getByteOffset()
            int r1 = r0 + 1
            r2 = 8
            int r3 = r7.readBits(r2)
            int r4 = r0 + 2
            int r1 = unrandomize255State(r3, r1)
            if (r1 != 0) goto L20
            int r0 = r7.available()
            int r1 = r0 / 8
            goto L34
        L20:
            r3 = 250(0xfa, float:3.5E-43)
            if (r1 >= r3) goto L25
            goto L34
        L25:
            int r1 = r1 + (-249)
            int r1 = r1 * r3
            int r3 = r7.readBits(r2)
            int r0 = r0 + 3
            int r3 = unrandomize255State(r3, r4)
            int r1 = r1 + r3
            r4 = r0
        L34:
            if (r1 < 0) goto L7b
            byte[] r0 = new byte[r1]
            r3 = 0
        L39:
            if (r3 >= r1) goto L57
            int r5 = r7.available()
            if (r5 < r2) goto L52
            int r5 = r7.readBits(r2)
            int r6 = r4 + 1
            int r4 = unrandomize255State(r5, r4)
            byte r4 = (byte) r4
            r0[r3] = r4
            int r3 = r3 + 1
            r4 = r6
            goto L39
        L52:
            com.google.zxing.FormatException r7 = com.google.zxing.FormatException.getFormatInstance()
            throw r7
        L57:
            r9.add(r0)
            java.lang.String r7 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L65
            java.lang.String r9 = "ISO8859_1"
            r7.<init>(r0, r9)     // Catch: java.io.UnsupportedEncodingException -> L65
            r8.append(r7)     // Catch: java.io.UnsupportedEncodingException -> L65
            return
        L65:
            r7 = move-exception
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Platform does not support required encoding: "
            r9.<init>(r0)
            java.lang.StringBuilder r7 = r9.append(r7)
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L7b:
            com.google.zxing.FormatException r7 = com.google.zxing.FormatException.getFormatInstance()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.decodeBase256Segment(com.google.zxing.common.BitSource, java.lang.StringBuilder, java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int unrandomize255State(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 * 149
            int r2 = r2 % 255
            int r2 = r2 + 1
            int r1 = r1 - r2
            if (r1 < 0) goto Lf
            goto L11
        Lf:
            int r1 = r1 + 256
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.unrandomize255State(int, int):int");
    }
}
