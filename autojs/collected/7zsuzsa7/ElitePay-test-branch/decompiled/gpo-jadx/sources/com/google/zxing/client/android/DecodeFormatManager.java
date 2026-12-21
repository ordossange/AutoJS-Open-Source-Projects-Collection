package com.google.zxing.client.android;

import com.google.zxing.BarcodeFormat;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class DecodeFormatManager {
    static final Set<BarcodeFormat> AZTEC_FORMATS;
    private static final Pattern COMMA_PATTERN;
    static final Set<BarcodeFormat> DATA_MATRIX_FORMATS;
    private static final Map<String, Set<BarcodeFormat>> FORMATS_FOR_MODE;
    static final Set<BarcodeFormat> INDUSTRIAL_FORMATS;
    private static final Set<BarcodeFormat> ONE_D_FORMATS;
    static final Set<BarcodeFormat> PDF417_FORMATS;
    static final Set<BarcodeFormat> PRODUCT_FORMATS;
    static final Set<BarcodeFormat> QR_CODE_FORMATS;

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
            java.lang.String r0 = ","
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.android.DecodeFormatManager.COMMA_PATTERN = r0
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.QR_CODE
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            com.google.zxing.client.android.DecodeFormatManager.QR_CODE_FORMATS = r0
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.DATA_MATRIX
            java.util.EnumSet r1 = java.util.EnumSet.of(r1)
            com.google.zxing.client.android.DecodeFormatManager.DATA_MATRIX_FORMATS = r1
            com.google.zxing.BarcodeFormat r2 = com.google.zxing.BarcodeFormat.AZTEC
            java.util.EnumSet r2 = java.util.EnumSet.of(r2)
            com.google.zxing.client.android.DecodeFormatManager.AZTEC_FORMATS = r2
            com.google.zxing.BarcodeFormat r3 = com.google.zxing.BarcodeFormat.PDF_417
            java.util.EnumSet r3 = java.util.EnumSet.of(r3)
            com.google.zxing.client.android.DecodeFormatManager.PDF417_FORMATS = r3
            com.google.zxing.BarcodeFormat r4 = com.google.zxing.BarcodeFormat.UPC_A
            r5 = 5
            com.google.zxing.BarcodeFormat[] r5 = new com.google.zxing.BarcodeFormat[r5]
            r6 = 0
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.UPC_E
            r5[r6] = r7
            r6 = 1
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.EAN_13
            r5[r6] = r7
            r6 = 2
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.EAN_8
            r5[r6] = r7
            r6 = 3
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.RSS_14
            r5[r6] = r7
            r6 = 4
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.RSS_EXPANDED
            r5[r6] = r7
            java.util.EnumSet r4 = java.util.EnumSet.of(r4, r5)
            com.google.zxing.client.android.DecodeFormatManager.PRODUCT_FORMATS = r4
            com.google.zxing.BarcodeFormat r5 = com.google.zxing.BarcodeFormat.CODE_39
            com.google.zxing.BarcodeFormat r6 = com.google.zxing.BarcodeFormat.CODE_93
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.CODE_128
            com.google.zxing.BarcodeFormat r8 = com.google.zxing.BarcodeFormat.ITF
            com.google.zxing.BarcodeFormat r9 = com.google.zxing.BarcodeFormat.CODABAR
            java.util.EnumSet r5 = java.util.EnumSet.of(r5, r6, r7, r8, r9)
            com.google.zxing.client.android.DecodeFormatManager.INDUSTRIAL_FORMATS = r5
            java.util.EnumSet r6 = java.util.EnumSet.copyOf(r4)
            com.google.zxing.client.android.DecodeFormatManager.ONE_D_FORMATS = r6
            r6.addAll(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            com.google.zxing.client.android.DecodeFormatManager.FORMATS_FOR_MODE = r5
            java.lang.String r7 = "ONE_D_MODE"
            r5.put(r7, r6)
            java.lang.String r6 = "PRODUCT_MODE"
            r5.put(r6, r4)
            java.lang.String r4 = "QR_CODE_MODE"
            r5.put(r4, r0)
            java.lang.String r0 = "DATA_MATRIX_MODE"
            r5.put(r0, r1)
            java.lang.String r0 = "AZTEC_MODE"
            r5.put(r0, r2)
            java.lang.String r0 = "PDF417_MODE"
            r5.put(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeFormatManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DecodeFormatManager() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeFormatManager.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Set<com.google.zxing.BarcodeFormat> parseDecodeFormats(android.content.Intent r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "SCAN_FORMATS"
            java.lang.String r0 = r2.getStringExtra(r0)
            if (r0 == 0) goto L18
            java.util.regex.Pattern r1 = com.google.zxing.client.android.DecodeFormatManager.COMMA_PATTERN
            java.lang.String[] r0 = r1.split(r0)
            java.util.List r0 = java.util.Arrays.asList(r0)
            goto L19
        L18:
            r0 = 0
        L19:
            java.lang.String r1 = "SCAN_MODE"
            java.lang.String r2 = r2.getStringExtra(r1)
            java.util.Set r2 = parseDecodeFormats(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeFormatManager.parseDecodeFormats(android.content.Intent):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Set<com.google.zxing.BarcodeFormat> parseDecodeFormats(java.lang.Iterable<java.lang.String> r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L26
            java.lang.Class<com.google.zxing.BarcodeFormat> r0 = com.google.zxing.BarcodeFormat.class
            java.util.EnumSet r0 = java.util.EnumSet.noneOf(r0)
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.IllegalArgumentException -> L26
        L11:
            boolean r1 = r2.hasNext()     // Catch: java.lang.IllegalArgumentException -> L26
            if (r1 == 0) goto L25
            java.lang.Object r1 = r2.next()     // Catch: java.lang.IllegalArgumentException -> L26
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.IllegalArgumentException -> L26
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.valueOf(r1)     // Catch: java.lang.IllegalArgumentException -> L26
            r0.add(r1)     // Catch: java.lang.IllegalArgumentException -> L26
            goto L11
        L25:
            return r0
        L26:
            if (r3 == 0) goto L31
            java.util.Map<java.lang.String, java.util.Set<com.google.zxing.BarcodeFormat>> r2 = com.google.zxing.client.android.DecodeFormatManager.FORMATS_FOR_MODE
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            return r2
        L31:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeFormatManager.parseDecodeFormats(java.lang.Iterable, java.lang.String):java.util.Set");
    }
}
