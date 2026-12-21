package vUK9P3.rjO3K1.nSvS64.e9Jir2;

/* JADX INFO: loaded from: classes2.dex */
public final class mqde93 {
    private static /* synthetic */ int[] $SWITCH_TABLE$com$zxing$qrcode$decoder$Mode;
    private static final int[] ALPHANUMERIC_TABLE;
    static final String DEFAULT_BYTE_MODE_ENCODING;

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
            int[] r0 = vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode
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
            vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.$dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5():int[]");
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
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private mqde93() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void append8BitBytes(java.lang.String r3, vUK9P3.rjO3K1.qHTYW2.sZvA89 r4, java.lang.String r5) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r3 = r3.getBytes(r5)     // Catch: java.io.UnsupportedEncodingException -> L18
            int r5 = r3.length
            r0 = 0
        Lb:
            if (r0 < r5) goto Le
            return
        Le:
            r1 = r3[r0]
            r2 = 8
            r4.appendBits(r1, r2)
            int r0 = r0 + 1
            goto Lb
        L18:
            r3 = move-exception
            vUK9P3.rjO3K1.wRtqD0 r4 = new vUK9P3.rjO3K1.wRtqD0
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.append8BitBytes(java.lang.String, vUK9P3.rjO3K1.qHTYW2.sZvA89, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendAlphanumericBytes(java.lang.CharSequence r5, vUK9P3.rjO3K1.qHTYW2.sZvA89 r6) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length()
            r1 = 0
        La:
            if (r1 < r0) goto Ld
            return
        Ld:
            char r2 = r5.charAt(r1)
            int r2 = getAlphanumericCode(r2)
            r3 = -1
            if (r2 == r3) goto L3d
            int r4 = r1 + 1
            if (r4 >= r0) goto L37
            char r4 = r5.charAt(r4)
            int r4 = getAlphanumericCode(r4)
            if (r4 == r3) goto L31
            int r2 = r2 * 45
            int r2 = r2 + r4
            r3 = 11
            r6.appendBits(r2, r3)
            int r1 = r1 + 2
            goto La
        L31:
            vUK9P3.rjO3K1.wRtqD0 r5 = new vUK9P3.rjO3K1.wRtqD0
            r5.<init>()
            throw r5
        L37:
            r1 = 6
            r6.appendBits(r2, r1)
            r1 = r4
            goto La
        L3d:
            vUK9P3.rjO3K1.wRtqD0 r5 = new vUK9P3.rjO3K1.wRtqD0
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendAlphanumericBytes(java.lang.CharSequence, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendBytes(java.lang.String r2, vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r3, vUK9P3.rjO3K1.qHTYW2.sZvA89 r4, java.lang.String r5) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = $dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5()
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 2
            if (r0 == r1) goto L40
            r1 = 3
            if (r0 == r1) goto L3c
            r1 = 5
            if (r0 == r1) goto L38
            r5 = 7
            if (r0 != r5) goto L1f
            appendKanjiBytes(r2, r4)
            goto L43
        L1f:
            vUK9P3.rjO3K1.wRtqD0 r2 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Dn7D"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L38:
            append8BitBytes(r2, r4, r5)
            goto L43
        L3c:
            appendAlphanumericBytes(r2, r4)
            goto L43
        L40:
            appendNumericBytes(r2, r4)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendBytes(java.lang.String, vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5, vUK9P3.rjO3K1.qHTYW2.sZvA89, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void appendECI(vUK9P3.rjO3K1.qHTYW2.hokzR9 r2, vUK9P3.rjO3K1.qHTYW2.sZvA89 r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ECI
            int r0 = r0.getBits()
            r1 = 4
            r3.appendBits(r0, r1)
            int r2 = r2.getValue()
            r0 = 8
            r3.appendBits(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendECI(vUK9P3.rjO3K1.qHTYW2.hokzR9, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendKanjiBytes(java.lang.String r6, vUK9P3.rjO3K1.qHTYW2.sZvA89 r7) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L56
            int r0 = r6.length
            r1 = 0
        Ld:
            if (r1 < r0) goto L10
            return
        L10:
            r2 = r6[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            r3 = 33088(0x8140, float:4.6366E-41)
            r4 = -1
            if (r2 < r3) goto L2a
            r5 = 40956(0x9ffc, float:5.7392E-41)
            if (r2 > r5) goto L2a
        L28:
            int r2 = r2 - r3
            goto L39
        L2a:
            r3 = 57408(0xe040, float:8.0446E-41)
            if (r2 < r3) goto L38
            r3 = 60351(0xebbf, float:8.457E-41)
            if (r2 > r3) goto L38
            r3 = 49472(0xc140, float:6.9325E-41)
            goto L28
        L38:
            r2 = r4
        L39:
            if (r2 == r4) goto L4a
            int r3 = r2 >> 8
            int r3 = r3 * 192
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r2 = 13
            r7.appendBits(r3, r2)
            int r1 = r1 + 2
            goto Ld
        L4a:
            vUK9P3.rjO3K1.wRtqD0 r6 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r7 = "Dn77"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L56:
            r6 = move-exception
            vUK9P3.rjO3K1.wRtqD0 r7 = new vUK9P3.rjO3K1.wRtqD0
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendKanjiBytes(java.lang.String, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendLengthInfo(int r1, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r2, vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r3, vUK9P3.rjO3K1.qHTYW2.sZvA89 r4) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r3.getCharacterCountBits(r2)
            r3 = 1
            int r0 = r3 << r2
            if (r1 >= r0) goto L12
            r4.appendBits(r1, r2)
            return
        L12:
            vUK9P3.rjO3K1.wRtqD0 r2 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4.<init>(r1)
            java.lang.String r1 = "Dn78"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r1 = r4.append(r1)
            int r0 = r0 - r3
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendLengthInfo(int, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendModeInfo(vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1, vUK9P3.rjO3K1.qHTYW2.sZvA89 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.getBits()
            r0 = 4
            r2.appendBits(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendModeInfo(vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void appendNumericBytes(java.lang.CharSequence r6, vUK9P3.rjO3K1.qHTYW2.sZvA89 r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length()
            r1 = 0
        La:
            if (r1 < r0) goto Ld
            return
        Ld:
            char r2 = r6.charAt(r1)
            int r2 = r2 + (-48)
            int r3 = r1 + 2
            if (r3 >= r0) goto L32
            int r4 = r1 + 1
            char r4 = r6.charAt(r4)
            int r4 = r4 + (-48)
            char r3 = r6.charAt(r3)
            int r3 = r3 + (-48)
            int r2 = r2 * 100
            r5 = 10
            int r4 = r4 * r5
            int r2 = r2 + r4
            int r2 = r2 + r3
            r7.appendBits(r2, r5)
            int r1 = r1 + 3
            goto La
        L32:
            int r1 = r1 + 1
            if (r1 >= r0) goto L45
            char r1 = r6.charAt(r1)
            int r1 = r1 + (-48)
            int r2 = r2 * 10
            int r2 = r2 + r1
            r1 = 7
            r7.appendBits(r2, r1)
            r1 = r3
            goto La
        L45:
            r3 = 4
            r7.appendBits(r2, r3)
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.appendNumericBytes(java.lang.CharSequence, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int calculateMaskPenalty(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = vUK9P3.rjO3K1.nSvS64.e9Jir2.yor0K2.applyMaskPenaltyRule1(r2)
            int r1 = vUK9P3.rjO3K1.nSvS64.e9Jir2.yor0K2.applyMaskPenaltyRule2(r2)
            int r0 = r0 + r1
            int r1 = vUK9P3.rjO3K1.nSvS64.e9Jir2.yor0K2.applyMaskPenaltyRule3(r2)
            int r0 = r0 + r1
            int r2 = vUK9P3.rjO3K1.nSvS64.e9Jir2.yor0K2.applyMaskPenaltyRule4(r2)
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.calculateMaskPenalty(vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int chooseMaskPattern(vUK9P3.rjO3K1.qHTYW2.sZvA89 r4, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r5, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r6, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r7) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = -1
            r2 = 0
        La:
            r3 = 8
            if (r2 < r3) goto Lf
            return r1
        Lf:
            vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.buildMatrix(r4, r5, r6, r2, r7)
            int r3 = calculateMaskPenalty(r7)
            if (r3 >= r0) goto L1a
            r1 = r2
            r0 = r3
        L1a:
            int r2 = r2 + 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.chooseMaskPattern(vUK9P3.rjO3K1.qHTYW2.sZvA89, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 chooseMode(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = chooseMode(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.chooseMode(java.lang.String):vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 chooseMode(java.lang.String r5, java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Dn7e"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L1a
            boolean r6 = isOnlyDoubleByteKanji(r5)
            if (r6 == 0) goto L1a
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r5 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.KANJI
            return r5
        L1a:
            r6 = 0
            r0 = r6
            r1 = r0
        L1d:
            int r2 = r5.length()
            if (r6 < r2) goto L30
            if (r0 == 0) goto L28
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r5 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ALPHANUMERIC
            return r5
        L28:
            if (r1 == 0) goto L2d
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r5 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.NUMERIC
            return r5
        L2d:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r5 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.BYTE
            return r5
        L30:
            char r2 = r5.charAt(r6)
            r3 = 48
            r4 = 1
            if (r2 < r3) goto L3f
            r3 = 57
            if (r2 > r3) goto L3f
            r1 = r4
            goto L47
        L3f:
            int r0 = getAlphanumericCode(r2)
            r2 = -1
            if (r0 == r2) goto L4a
            r0 = r4
        L47:
            int r6 = r6 + 1
            goto L1d
        L4a:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r5 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.BYTE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.chooseMode(java.lang.String, java.lang.String):vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 chooseVersion(int r3, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r4) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
        L6:
            r1 = 40
            if (r0 > r1) goto L18
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7.getVersionForNumber(r0)
            boolean r2 = nwUHe4(r3, r1, r4)
            if (r2 == 0) goto L15
            return r1
        L15:
            int r0 = r0 + 1
            goto L6
        L18:
            vUK9P3.rjO3K1.wRtqD0 r3 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r4 = "Dn7m"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.chooseVersion(int, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4):vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 dNfpe6(vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r1, vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r2, vUK9P3.rjO3K1.qHTYW2.sZvA89 r3, vUK9P3.rjO3K1.qHTYW2.sZvA89 r4) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7.getVersionForNumber(r0)
            int r0 = nQuDL9(r2, r3, r4, r0)
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r0 = chooseVersion(r0, r1)
            int r2 = nQuDL9(r2, r3, r4, r0)
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r1 = chooseVersion(r2, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.dNfpe6(vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5, vUK9P3.rjO3K1.qHTYW2.sZvA89, vUK9P3.rjO3K1.qHTYW2.sZvA89):vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7 encode(java.lang.String r1, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r2) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7 r1 = encode(r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.encode(java.lang.String, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4):vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7 encode(java.lang.String r6, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r7, java.util.Map<vUK9P3.rjO3K1.iyFqk4, ?> r8) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.encode(java.lang.String, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4, java.util.Map):vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7 encode(byte[] r7, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r8) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r0 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r0.<init>()
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.BYTE
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r2 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.BYTE
            int r2 = r2.getBits()
            r3 = 4
            r0.appendBits(r2, r3)
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r2 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r2.<init>()
            int r3 = r7.length
            r4 = 0
        L1d:
            if (r4 < r3) goto L76
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r7 = dNfpe6(r8, r1, r0, r2)
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r3 = new vUK9P3.rjO3K1.qHTYW2.sZvA89
            r3.<init>()
            r3.appendBitArray(r0)
            int r0 = r2.getSizeInBytes()
            appendLengthInfo(r0, r7, r1, r3)
            r3.appendBitArray(r2)
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7$r9LNu9 r0 = r7.getECBlocksForLevel(r8)
            int r2 = r7.getTotalCodewords()
            int r4 = r0.getTotalECCodewords()
            int r2 = r2 - r4
            terminateBits(r2, r3)
            int r4 = r7.getTotalCodewords()
            int r0 = r0.getNumBlocks()
            vUK9P3.rjO3K1.qHTYW2.sZvA89 r0 = interleaveWithECBytes(r3, r4, r2, r0)
            vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7 r2 = new vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7
            r2.<init>()
            r2.setECLevel(r8)
            r2.setMode(r1)
            r2.setVersion(r7)
            int r1 = r7.getDimensionForVersion()
            vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10 r3 = new vUK9P3.rjO3K1.nSvS64.e9Jir2.eZWi10
            r3.<init>(r1, r1)
            int r1 = chooseMaskPattern(r0, r8, r7, r3)
            r2.setMaskPattern(r1)
            vUK9P3.rjO3K1.nSvS64.e9Jir2.hi2rW1.buildMatrix(r0, r8, r7, r1, r3)
            r2.setMatrix(r3)
            return r2
        L76:
            r5 = r7[r4]
            r6 = 8
            r2.appendBits(r5, r6)
            int r4 = r4 + 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.encode(byte[], vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4):vUK9P3.rjO3K1.nSvS64.e9Jir2.gOR2A7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static byte[] generateECBytes(byte[] r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            int r1 = r0 + r6
            int[] r1 = new int[r1]
            r2 = 0
            r3 = r2
        Lc:
            if (r3 < r0) goto L27
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.ey1Y09 r5 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.ey1Y09
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r3 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.QR_CODE_FIELD_256
            r5.<init>(r3)
            r5.encode(r1, r6)
            byte[] r4 = new byte[r6]
        L1a:
            if (r2 < r6) goto L1d
            return r4
        L1d:
            int r5 = r0 + r2
            r5 = r1[r5]
            byte r5 = (byte) r5
            r4[r2] = r5
            int r2 = r2 + 1
            goto L1a
        L27:
            r4 = r5[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r1[r3] = r4
            int r3 = r3 + 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.generateECBytes(byte[], int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getAlphanumericCode(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.ALPHANUMERIC_TABLE
            int r1 = r0.length
            if (r2 >= r1) goto Ld
            r2 = r0[r2]
            return r2
        Ld:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.getAlphanumericCode(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void getNumDataBytesAndNumECBytesForBlockID(int r6, int r7, int r8, int r9, int[] r10, int[] r11) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 >= r8) goto L54
            int r0 = r6 % r8
            int r1 = r8 - r0
            int r2 = r6 / r8
            int r3 = r2 + 1
            int r7 = r7 / r8
            int r4 = r7 + 1
            int r2 = r2 - r7
            int r3 = r3 - r4
            if (r2 != r3) goto L48
            int r5 = r1 + r0
            if (r8 != r5) goto L3c
            int r8 = r7 + r2
            int r8 = r8 * r1
            int r5 = r4 + r3
            int r5 = r5 * r0
            int r8 = r8 + r5
            if (r6 != r8) goto L30
            r6 = 0
            if (r9 >= r1) goto L2b
            r10[r6] = r7
            r11[r6] = r2
            goto L2f
        L2b:
            r10[r6] = r4
            r11[r6] = r3
        L2f:
            return
        L30:
            vUK9P3.rjO3K1.wRtqD0 r6 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r7 = "Dn7L"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L3c:
            vUK9P3.rjO3K1.wRtqD0 r6 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r7 = "Dn7t"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L48:
            vUK9P3.rjO3K1.wRtqD0 r6 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r7 = "Dn7x"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L54:
            vUK9P3.rjO3K1.wRtqD0 r6 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r7 = "Dn72"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.getNumDataBytesAndNumECBytesForBlockID(int, int, int, int, int[], int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static vUK9P3.rjO3K1.qHTYW2.sZvA89 interleaveWithECBytes(vUK9P3.rjO3K1.qHTYW2.sZvA89 r17, int r18, int r19, int r20) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.interleaveWithECBytes(vUK9P3.rjO3K1.qHTYW2.sZvA89, int, int, int):vUK9P3.rjO3K1.qHTYW2.sZvA89");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isOnlyDoubleByteKanji(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = "Shift_JIS"
            byte[] r5 = r5.getBytes(r1)     // Catch: java.io.UnsupportedEncodingException -> L2f
            int r1 = r5.length
            int r2 = r1 % 2
            if (r2 == 0) goto L12
            return r0
        L12:
            r2 = r0
        L13:
            if (r2 < r1) goto L17
            r5 = 1
            return r5
        L17:
            r3 = r5[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 129(0x81, float:1.81E-43)
            if (r3 < r4) goto L23
            r4 = 159(0x9f, float:2.23E-43)
            if (r3 <= r4) goto L2c
        L23:
            r4 = 224(0xe0, float:3.14E-43)
            if (r3 < r4) goto L2f
            r4 = 235(0xeb, float:3.3E-43)
            if (r3 <= r4) goto L2c
            goto L2f
        L2c:
            int r2 = r2 + 2
            goto L13
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.isOnlyDoubleByteKanji(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int nQuDL9(vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1, vUK9P3.rjO3K1.qHTYW2.sZvA89 r2, vUK9P3.rjO3K1.qHTYW2.sZvA89 r3, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getSize()
            int r1 = r1.getCharacterCountBits(r4)
            int r2 = r2 + r1
            int r1 = r3.getSize()
            int r2 = r2 + r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.nQuDL9(vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5, vUK9P3.rjO3K1.qHTYW2.sZvA89, vUK9P3.rjO3K1.qHTYW2.sZvA89, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean nwUHe4(int r1, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r2, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getTotalCodewords()
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7$r9LNu9 r2 = r2.getECBlocksForLevel(r3)
            int r2 = r2.getTotalECCodewords()
            int r0 = r0 - r2
            int r1 = r1 + 7
            int r1 = r1 / 8
            if (r0 < r1) goto L1a
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.nwUHe4(int, vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7, vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void terminateBits(int r4, vUK9P3.rjO3K1.qHTYW2.sZvA89 r5) throws vUK9P3.rjO3K1.wRtqD0 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4 * 8
            int r1 = r5.getSize()
            if (r1 > r0) goto L5b
            r1 = 0
            r2 = r1
        Lf:
            r3 = 4
            if (r2 >= r3) goto L1f
            int r3 = r5.getSize()
            if (r3 < r0) goto L19
            goto L1f
        L19:
            r5.appendBit(r1)
            int r2 = r2 + 1
            goto Lf
        L1f:
            int r2 = r5.getSize()
            r2 = r2 & 7
            r3 = 8
            if (r2 <= 0) goto L32
        L29:
            if (r2 < r3) goto L2c
            goto L32
        L2c:
            r5.appendBit(r1)
            int r2 = r2 + 1
            goto L29
        L32:
            int r2 = r5.getSizeInBytes()
            int r4 = r4 - r2
        L37:
            if (r1 < r4) goto L4c
            int r4 = r5.getSize()
            if (r4 != r0) goto L40
            return
        L40:
            vUK9P3.rjO3K1.wRtqD0 r4 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.String r5 = "Dn75"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.<init>(r5)
            throw r4
        L4c:
            r2 = r1 & 1
            if (r2 != 0) goto L53
            r2 = 236(0xec, float:3.31E-43)
            goto L55
        L53:
            r2 = 17
        L55:
            r5.appendBits(r2, r3)
            int r1 = r1 + 1
            goto L37
        L5b:
            vUK9P3.rjO3K1.wRtqD0 r4 = new vUK9P3.rjO3K1.wRtqD0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Dn79"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            int r5 = r5.getSize()
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = "Dn7r"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.e9Jir2.mqde93.terminateBits(int, vUK9P3.rjO3K1.qHTYW2.sZvA89):void");
    }
}
