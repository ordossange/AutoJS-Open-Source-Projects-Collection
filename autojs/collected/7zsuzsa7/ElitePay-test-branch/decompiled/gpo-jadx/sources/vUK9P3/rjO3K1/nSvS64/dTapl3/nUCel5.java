package vUK9P3.rjO3K1.nSvS64.dTapl3;

/* JADX INFO: loaded from: classes2.dex */
final class nUCel5 {
    private static /* synthetic */ int[] $SWITCH_TABLE$com$zxing$qrcode$decoder$Mode = null;
    private static final char[] ALPHANUMERIC_CHARS;
    private static final int GB2312_SUBSET = 1;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int[] $dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode
            if (r0 == 0) goto La
            return r0
        La:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5[] r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ALPHANUMERIC     // Catch: java.lang.NoSuchFieldError -> L1a
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1a
            r2 = 3
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1a
        L1a:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.BYTE     // Catch: java.lang.NoSuchFieldError -> L23
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L23
            r2 = 5
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L23
        L23:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ECI     // Catch: java.lang.NoSuchFieldError -> L2c
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2c
            r2 = 6
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2c
        L2c:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.FNC1_FIRST_POSITION     // Catch: java.lang.NoSuchFieldError -> L36
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L36
            r2 = 8
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L36
        L36:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.FNC1_SECOND_POSITION     // Catch: java.lang.NoSuchFieldError -> L40
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L40
            r2 = 9
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L40
        L40:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.HANZI     // Catch: java.lang.NoSuchFieldError -> L4a
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4a
            r2 = 10
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4a
        L4a:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.KANJI     // Catch: java.lang.NoSuchFieldError -> L53
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L53
            r2 = 7
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L53
        L53:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.NUMERIC     // Catch: java.lang.NoSuchFieldError -> L5c
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5c
            r2 = 2
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5c
        L5c:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.STRUCTURED_APPEND     // Catch: java.lang.NoSuchFieldError -> L65
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
            r2 = 4
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L65
        L65:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.TERMINATOR     // Catch: java.lang.NoSuchFieldError -> L6e
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
            r2 = 1
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
        L6e:
            vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.$dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5():int[]");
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
            java.lang.String r0 = "Dnnx"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            char[] r0 = r0.toCharArray()
            vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.ALPHANUMERIC_CHARS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private nUCel5() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static vUK9P3.rjO3K1.qHTYW2.oHvWp5 decode(byte[] r17, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r18, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r19, java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r20) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decode(byte[], vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, java.util.Map):vUK9P3.rjO3K1.qHTYW2.oHvWp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeAlphanumericSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7 r3, java.lang.StringBuilder r4, int r5, boolean r6) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length()
        L9:
            r1 = 1
            if (r5 > r1) goto L53
            if (r5 != r1) goto L26
            int r5 = r3.available()
            r2 = 6
            if (r5 < r2) goto L21
            int r3 = r3.readBits(r2)
            char r3 = toAlphaNumericChar(r3)
            r4.append(r3)
            goto L26
        L21:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L26:
            if (r6 == 0) goto L52
        L28:
            int r3 = r4.length()
            if (r0 < r3) goto L2f
            goto L52
        L2f:
            char r3 = r4.charAt(r0)
            r5 = 37
            if (r3 != r5) goto L4f
            int r3 = r4.length()
            int r3 = r3 - r1
            if (r0 >= r3) goto L4a
            int r3 = r0 + 1
            char r6 = r4.charAt(r3)
            if (r6 != r5) goto L4a
            r4.deleteCharAt(r3)
            goto L4f
        L4a:
            r3 = 29
            r4.setCharAt(r0, r3)
        L4f:
            int r0 = r0 + 1
            goto L28
        L52:
            return
        L53:
            int r1 = r3.available()
            r2 = 11
            if (r1 < r2) goto L74
            int r1 = r3.readBits(r2)
            int r2 = r1 / 45
            char r2 = toAlphaNumericChar(r2)
            r4.append(r2)
            int r1 = r1 % 45
            char r1 = toAlphaNumericChar(r1)
            r4.append(r1)
            int r5 = r5 + (-2)
            goto L9
        L74:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decodeAlphanumericSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7, java.lang.StringBuilder, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeByteSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7 r3, java.lang.StringBuilder r4, int r5, vUK9P3.rjO3K1.qHTYW2.hokzR9 r6, java.util.Collection<byte[]> r7, java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r8) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 * 8
            int r1 = r3.available()
            if (r0 > r1) goto L3a
            byte[] r0 = new byte[r5]
            r1 = 0
        L10:
            if (r1 < r5) goto L2e
            if (r6 != 0) goto L19
            java.lang.String r3 = vUK9P3.rjO3K1.qHTYW2.uaaz46.guessEncoding(r0, r8)
            goto L1d
        L19:
            java.lang.String r3 = r6.name()
        L1d:
            java.lang.String r5 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L29
            r5.<init>(r0, r3)     // Catch: java.io.UnsupportedEncodingException -> L29
            r4.append(r5)     // Catch: java.io.UnsupportedEncodingException -> L29
            r7.add(r0)
            return
        L29:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L2e:
            r2 = 8
            int r2 = r3.readBits(r2)
            byte r2 = (byte) r2
            r0[r1] = r2
            int r1 = r1 + 1
            goto L10
        L3a:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decodeByteSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7, java.lang.StringBuilder, int, vUK9P3.rjO3K1.qHTYW2.hokzR9, java.util.Collection, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeHanziSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7 r4, java.lang.StringBuilder r5, int r6) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 * 13
            int r1 = r4.available()
            if (r0 > r1) goto L50
            int r0 = r6 * 2
            byte[] r0 = new byte[r0]
            r1 = 0
        L12:
            if (r6 > 0) goto L24
            java.lang.String r4 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L1f
            java.lang.String r6 = "GB2312"
            r4.<init>(r0, r6)     // Catch: java.io.UnsupportedEncodingException -> L1f
            r5.append(r4)     // Catch: java.io.UnsupportedEncodingException -> L1f
            return
        L1f:
            vUK9P3.rjO3K1.kyUdo5 r4 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r4
        L24:
            r2 = 13
            int r2 = r4.readBits(r2)
            int r3 = r2 / 96
            int r3 = r3 << 8
            int r2 = r2 % 96
            r2 = r2 | r3
            r3 = 959(0x3bf, float:1.344E-42)
            if (r2 >= r3) goto L39
            r3 = 41377(0xa1a1, float:5.7982E-41)
            goto L3c
        L39:
            r3 = 42657(0xa6a1, float:5.9775E-41)
        L3c:
            int r2 = r2 + r3
            int r3 = r2 >> 8
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r0[r1] = r3
            int r3 = r1 + 1
            r2 = r2 & 255(0xff, float:3.57E-43)
            byte r2 = (byte) r2
            r0[r3] = r2
            int r1 = r1 + 2
            int r6 = r6 + (-1)
            goto L12
        L50:
            vUK9P3.rjO3K1.kyUdo5 r4 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decodeHanziSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7, java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeKanjiSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7 r4, java.lang.StringBuilder r5, int r6) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 * 13
            int r1 = r4.available()
            if (r0 > r1) goto L4c
            int r0 = r6 * 2
            byte[] r0 = new byte[r0]
            r1 = 0
        L12:
            if (r6 > 0) goto L24
            java.lang.String r4 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L1f
            java.lang.String r6 = "SJIS"
            r4.<init>(r0, r6)     // Catch: java.io.UnsupportedEncodingException -> L1f
            r5.append(r4)     // Catch: java.io.UnsupportedEncodingException -> L1f
            return
        L1f:
            vUK9P3.rjO3K1.kyUdo5 r4 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r4
        L24:
            r2 = 13
            int r2 = r4.readBits(r2)
            int r3 = r2 / 192
            int r3 = r3 << 8
            int r2 = r2 % 192
            r2 = r2 | r3
            r3 = 7936(0x1f00, float:1.1121E-41)
            if (r2 >= r3) goto L39
            r3 = 33088(0x8140, float:4.6366E-41)
            goto L3c
        L39:
            r3 = 49472(0xc140, float:6.9325E-41)
        L3c:
            int r2 = r2 + r3
            int r3 = r2 >> 8
            byte r3 = (byte) r3
            r0[r1] = r3
            int r3 = r1 + 1
            byte r2 = (byte) r2
            r0[r3] = r2
            int r1 = r1 + 2
            int r6 = r6 + (-1)
            goto L12
        L4c:
            vUK9P3.rjO3K1.kyUdo5 r4 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decodeKanjiSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7, java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeNumericSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7 r3, java.lang.StringBuilder r4, int r5) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            r1 = 10
            if (r5 >= r0) goto L5b
            r0 = 2
            if (r5 != r0) goto L38
            int r5 = r3.available()
            r0 = 7
            if (r5 < r0) goto L33
            int r3 = r3.readBits(r0)
            r5 = 100
            if (r3 >= r5) goto L2e
            int r5 = r3 / 10
            char r5 = toAlphaNumericChar(r5)
            r4.append(r5)
            int r3 = r3 % r1
            char r3 = toAlphaNumericChar(r3)
            r4.append(r3)
            goto L5a
        L2e:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L33:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L38:
            r0 = 1
            if (r5 != r0) goto L5a
            int r5 = r3.available()
            r0 = 4
            if (r5 < r0) goto L55
            int r3 = r3.readBits(r0)
            if (r3 >= r1) goto L50
            char r3 = toAlphaNumericChar(r3)
            r4.append(r3)
            goto L5a
        L50:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L55:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L5a:
            return
        L5b:
            int r0 = r3.available()
            if (r0 < r1) goto L8e
            int r0 = r3.readBits(r1)
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r2) goto L89
            int r2 = r0 / 100
            char r2 = toAlphaNumericChar(r2)
            r4.append(r2)
            int r2 = r0 / 10
            int r2 = r2 % r1
            char r1 = toAlphaNumericChar(r2)
            r4.append(r1)
            int r0 = r0 % 10
            char r0 = toAlphaNumericChar(r0)
            r4.append(r0)
            int r5 = r5 + (-3)
            goto L5
        L89:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        L8e:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decodeNumericSegment(vUK9P3.rjO3K1.qHTYW2.g85cF7, java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int parseECIValue(vUK9P3.rjO3K1.qHTYW2.g85cF7 r4) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            int r1 = r4.readBits(r0)
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L12
            r4 = r1 & 127(0x7f, float:1.78E-43)
            return r4
        L12:
            r2 = r1 & 192(0xc0, float:2.69E-43)
            r3 = 128(0x80, float:1.8E-43)
            if (r2 != r3) goto L22
            int r4 = r4.readBits(r0)
            r1 = r1 & 63
            int r0 = r1 << 8
            r4 = r4 | r0
            return r4
        L22:
            r0 = r1 & 224(0xe0, float:3.14E-43)
            r2 = 192(0xc0, float:2.69E-43)
            if (r0 != r2) goto L34
            r0 = 16
            int r4 = r4.readBits(r0)
            r1 = r1 & 31
            int r0 = r1 << 16
            r4 = r4 | r0
            return r4
        L34:
            vUK9P3.rjO3K1.kyUdo5 r4 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.parseECIValue(vUK9P3.rjO3K1.qHTYW2.g85cF7):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static char toAlphaNumericChar(int r2) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.ALPHANUMERIC_CHARS
            int r1 = r0.length
            if (r2 >= r1) goto Ld
            char r2 = r0[r2]
            return r2
        Ld:
            vUK9P3.rjO3K1.kyUdo5 r2 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.toAlphaNumericChar(int):char");
    }
}
