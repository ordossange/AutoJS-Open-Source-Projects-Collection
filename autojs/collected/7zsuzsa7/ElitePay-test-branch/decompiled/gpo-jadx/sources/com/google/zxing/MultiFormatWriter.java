package com.google.zxing;

/* JADX INFO: loaded from: classes.dex */
public final class MultiFormatWriter implements Writer {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MultiFormatWriter() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.MultiFormatWriter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r7, com.google.zxing.BarcodeFormat r8, int r9, int r10) throws com.google.zxing.WriterException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            com.google.zxing.common.BitMatrix r7 = r0.encode(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.MultiFormatWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int):com.google.zxing.common.BitMatrix");
    }

    /* JADX INFO: renamed from: com.google.zxing.MultiFormatWriter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$BarcodeFormat;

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
                com.google.zxing.BarcodeFormat[] r0 = com.google.zxing.BarcodeFormat.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat = r0
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.EAN_8     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.EAN_13     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.UPC_A     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.QR_CODE     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L43
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.CODE_39     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L4e
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.CODE_128     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L59
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.ITF     // Catch: java.lang.NoSuchFieldError -> L59
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L65
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.PDF_417     // Catch: java.lang.NoSuchFieldError -> L65
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L65
            L65:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L71
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.CODABAR     // Catch: java.lang.NoSuchFieldError -> L71
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L71
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L71
            L71:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L7d
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.DATA_MATRIX     // Catch: java.lang.NoSuchFieldError -> L7d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat     // Catch: java.lang.NoSuchFieldError -> L89
                com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.AZTEC     // Catch: java.lang.NoSuchFieldError -> L89
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L89
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L89
            L89:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.MultiFormatWriter.AnonymousClass1.<clinit>():void");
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
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r8, com.google.zxing.BarcodeFormat r9, int r10, int r11, java.util.Map<com.google.zxing.EncodeHintType, ?> r12) throws com.google.zxing.WriterException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat
            int r1 = r9.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L61;
                case 2: goto L5b;
                case 3: goto L55;
                case 4: goto L4f;
                case 5: goto L49;
                case 6: goto L43;
                case 7: goto L3d;
                case 8: goto L37;
                case 9: goto L31;
                case 10: goto L2b;
                case 11: goto L25;
                default: goto L10;
            }
        L10:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "No encoder available for format "
            r10.<init>(r11)
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L25:
            com.google.zxing.aztec.AztecWriter r0 = new com.google.zxing.aztec.AztecWriter
            r0.<init>()
            goto L66
        L2b:
            com.google.zxing.datamatrix.DataMatrixWriter r0 = new com.google.zxing.datamatrix.DataMatrixWriter
            r0.<init>()
            goto L66
        L31:
            com.google.zxing.oned.CodaBarWriter r0 = new com.google.zxing.oned.CodaBarWriter
            r0.<init>()
            goto L66
        L37:
            com.google.zxing.pdf417.PDF417Writer r0 = new com.google.zxing.pdf417.PDF417Writer
            r0.<init>()
            goto L66
        L3d:
            com.google.zxing.oned.ITFWriter r0 = new com.google.zxing.oned.ITFWriter
            r0.<init>()
            goto L66
        L43:
            com.google.zxing.oned.Code128Writer r0 = new com.google.zxing.oned.Code128Writer
            r0.<init>()
            goto L66
        L49:
            com.google.zxing.oned.Code39Writer r0 = new com.google.zxing.oned.Code39Writer
            r0.<init>()
            goto L66
        L4f:
            com.google.zxing.qrcode.QRCodeWriter r0 = new com.google.zxing.qrcode.QRCodeWriter
            r0.<init>()
            goto L66
        L55:
            com.google.zxing.oned.UPCAWriter r0 = new com.google.zxing.oned.UPCAWriter
            r0.<init>()
            goto L66
        L5b:
            com.google.zxing.oned.EAN13Writer r0 = new com.google.zxing.oned.EAN13Writer
            r0.<init>()
            goto L66
        L61:
            com.google.zxing.oned.EAN8Writer r0 = new com.google.zxing.oned.EAN8Writer
            r0.<init>()
        L66:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            com.google.zxing.common.BitMatrix r8 = r1.encode(r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.MultiFormatWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }
}
