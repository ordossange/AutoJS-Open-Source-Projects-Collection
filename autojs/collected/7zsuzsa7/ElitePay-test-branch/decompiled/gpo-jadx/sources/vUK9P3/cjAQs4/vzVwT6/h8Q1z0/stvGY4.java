package vUK9P3.cjAQs4.vzVwT6.h8Q1z0;

import com.google.zxing.BarcodeFormat;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class stvGY4 {
    static final Set<BarcodeFormat> AZTEC_FORMATS;
    private static final Pattern COMMA_PATTERN;
    static final Set<BarcodeFormat> DATA_MATRIX_FORMATS;
    private static final Map<String, Set<BarcodeFormat>> FORMATS_FOR_MODE;
    static final Set<BarcodeFormat> INDUSTRIAL_FORMATS;
    static final Set<BarcodeFormat> ONE_D_FORMATS;
    static final Set<BarcodeFormat> PDF417_FORMATS;
    public static final Set<BarcodeFormat> PRODUCT_FORMATS;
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
            java.lang.String r0 = "DDED"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.COMMA_PATTERN = r0
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.QR_CODE
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.QR_CODE_FORMATS = r0
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.DATA_MATRIX
            java.util.EnumSet r1 = java.util.EnumSet.of(r1)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.DATA_MATRIX_FORMATS = r1
            com.google.zxing.BarcodeFormat r2 = com.google.zxing.BarcodeFormat.AZTEC
            java.util.EnumSet r2 = java.util.EnumSet.of(r2)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.AZTEC_FORMATS = r2
            com.google.zxing.BarcodeFormat r3 = com.google.zxing.BarcodeFormat.PDF_417
            java.util.EnumSet r3 = java.util.EnumSet.of(r3)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.PDF417_FORMATS = r3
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
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.PRODUCT_FORMATS = r4
            com.google.zxing.BarcodeFormat r5 = com.google.zxing.BarcodeFormat.CODE_39
            com.google.zxing.BarcodeFormat r6 = com.google.zxing.BarcodeFormat.CODE_93
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.CODE_128
            com.google.zxing.BarcodeFormat r8 = com.google.zxing.BarcodeFormat.ITF
            com.google.zxing.BarcodeFormat r9 = com.google.zxing.BarcodeFormat.CODABAR
            java.util.EnumSet r5 = java.util.EnumSet.of(r5, r6, r7, r8, r9)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.INDUSTRIAL_FORMATS = r5
            java.util.EnumSet r6 = java.util.EnumSet.copyOf(r4)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.ONE_D_FORMATS = r6
            r6.addAll(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.FORMATS_FOR_MODE = r5
            java.lang.String r7 = "DDE7"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r5.put(r7, r6)
            java.lang.String r6 = "DDE8"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r5.put(r6, r4)
            java.lang.String r4 = "DDEe"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r5.put(r4, r0)
            java.lang.String r0 = "DDEm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r5.put(r0, r1)
            java.lang.String r0 = "DDEI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r5.put(r0, r2)
            java.lang.String r0 = "DDE0"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r5.put(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private stvGY4() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.<init>():void");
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
            java.lang.String r0 = "DDEL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = r2.getStringExtra(r0)
            if (r0 == 0) goto L1c
            java.util.regex.Pattern r1 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.COMMA_PATTERN
            java.lang.String[] r0 = r1.split(r0)
            java.util.List r0 = java.util.Arrays.asList(r0)
            goto L1d
        L1c:
            r0 = 0
        L1d:
            java.lang.String r1 = "DDEt"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r2.getStringExtra(r1)
            java.util.Set r2 = parseDecodeFormats(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.parseDecodeFormats(android.content.Intent):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Set<com.google.zxing.BarcodeFormat> parseDecodeFormats(android.net.Uri r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDEx"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.util.List r0 = r3.getQueryParameters(r0)
            if (r0 == 0) goto L2f
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto L2f
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            if (r2 == 0) goto L2f
            java.util.regex.Pattern r2 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.COMMA_PATTERN
            java.lang.Object r0 = r0.get(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String[] r0 = r2.split(r0)
            java.util.List r0 = java.util.Arrays.asList(r0)
        L2f:
            java.lang.String r1 = "DDE2"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r3 = r3.getQueryParameter(r1)
            java.util.Set r3 = parseDecodeFormats(r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.parseDecodeFormats(android.net.Uri):java.util.Set");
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
            java.util.Map<java.lang.String, java.util.Set<com.google.zxing.BarcodeFormat>> r2 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.FORMATS_FOR_MODE
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            return r2
        L31:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.parseDecodeFormats(java.lang.Iterable, java.lang.String):java.util.Set");
    }
}
