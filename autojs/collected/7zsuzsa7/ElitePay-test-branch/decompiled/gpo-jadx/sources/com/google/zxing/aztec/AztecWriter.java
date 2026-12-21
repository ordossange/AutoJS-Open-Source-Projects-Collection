package com.google.zxing.aztec;

import com.google.zxing.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class AztecWriter implements Writer {
    private static final Charset DEFAULT_CHARSET;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AztecWriter() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecWriter.<init>():void");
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
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.zxing.aztec.AztecWriter.DEFAULT_CHARSET = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecWriter.<clinit>():void");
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
    public com.google.zxing.common.BitMatrix encode(java.lang.String r7, com.google.zxing.BarcodeFormat r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int):com.google.zxing.common.BitMatrix");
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
    public com.google.zxing.common.BitMatrix encode(java.lang.String r11, com.google.zxing.BarcodeFormat r12, int r13, int r14, java.util.Map<com.google.zxing.EncodeHintType, ?> r15) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r15 != 0) goto La
            r1 = r0
            goto L12
        La:
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.CHARACTER_SET
            java.lang.Object r1 = r15.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L12:
            if (r15 != 0) goto L16
            r2 = r0
            goto L1e
        L16:
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            java.lang.Object r2 = r15.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
        L1e:
            if (r15 != 0) goto L21
            goto L2a
        L21:
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.AZTEC_LAYERS
            java.lang.Object r15 = r15.get(r0)
            r0 = r15
            java.lang.Number r0 = (java.lang.Number) r0
        L2a:
            if (r1 != 0) goto L2f
            java.nio.charset.Charset r15 = com.google.zxing.aztec.AztecWriter.DEFAULT_CHARSET
            goto L33
        L2f:
            java.nio.charset.Charset r15 = java.nio.charset.Charset.forName(r1)
        L33:
            r7 = r15
            if (r2 != 0) goto L39
            r15 = 33
            goto L3d
        L39:
            int r15 = r2.intValue()
        L3d:
            r8 = r15
            if (r0 != 0) goto L42
            r15 = 0
            goto L46
        L42:
            int r15 = r0.intValue()
        L46:
            r9 = r15
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            com.google.zxing.common.BitMatrix r11 = encode(r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix encode(java.lang.String r1, com.google.zxing.BarcodeFormat r2, int r3, int r4, java.nio.charset.Charset r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.AZTEC
            if (r2 != r0) goto L16
            byte[] r1 = r1.getBytes(r5)
            com.google.zxing.aztec.encoder.AztecCode r1 = com.google.zxing.aztec.encoder.Encoder.encode(r1, r6, r7)
            com.google.zxing.common.BitMatrix r1 = renderResult(r1, r3, r4)
            return r1
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Can only encode AZTEC, but got "
            r3.<init>(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.nio.charset.Charset, int, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix renderResult(com.google.zxing.aztec.encoder.AztecCode r9, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r9 = r9.getMatrix()
            if (r9 == 0) goto L4e
            int r0 = r9.getWidth()
            int r1 = r9.getHeight()
            int r10 = java.lang.Math.max(r10, r0)
            int r11 = java.lang.Math.max(r11, r1)
            int r2 = r10 / r0
            int r3 = r11 / r1
            int r2 = java.lang.Math.min(r2, r3)
            int r3 = r0 * r2
            int r3 = r10 - r3
            int r3 = r3 / 2
            int r4 = r1 * r2
            int r4 = r11 - r4
            int r4 = r4 / 2
            com.google.zxing.common.BitMatrix r5 = new com.google.zxing.common.BitMatrix
            r5.<init>(r10, r11)
            r10 = 0
            r11 = r10
        L36:
            if (r11 >= r1) goto L4d
            r6 = r10
            r7 = r3
        L3a:
            if (r6 >= r0) goto L49
            boolean r8 = r9.get(r6, r11)
            if (r8 == 0) goto L45
            r5.setRegion(r7, r4, r2, r2)
        L45:
            int r6 = r6 + 1
            int r7 = r7 + r2
            goto L3a
        L49:
            int r11 = r11 + 1
            int r4 = r4 + r2
            goto L36
        L4d:
            return r5
        L4e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecWriter.renderResult(com.google.zxing.aztec.encoder.AztecCode, int, int):com.google.zxing.common.BitMatrix");
    }
}
