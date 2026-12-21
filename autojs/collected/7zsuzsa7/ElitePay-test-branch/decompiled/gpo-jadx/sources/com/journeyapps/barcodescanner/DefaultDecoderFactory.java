package com.journeyapps.barcodescanner;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultDecoderFactory implements DecoderFactory {
    private String characterSet;
    private Collection<BarcodeFormat> decodeFormats;
    private Map<DecodeHintType, ?> hints;
    private int scanType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultDecoderFactory() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.DefaultDecoderFactory.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultDecoderFactory(java.util.Collection<com.google.zxing.BarcodeFormat> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.decodeFormats = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.DefaultDecoderFactory.<init>(java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultDecoderFactory(java.util.Collection<com.google.zxing.BarcodeFormat> r2, java.util.Map<com.google.zxing.DecodeHintType, ?> r3, java.lang.String r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.decodeFormats = r2
            r1.hints = r3
            r1.characterSet = r4
            r1.scanType = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.DefaultDecoderFactory.<init>(java.util.Collection, java.util.Map, java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.journeyapps.barcodescanner.DecoderFactory
    public com.journeyapps.barcodescanner.Decoder createDecoder(java.util.Map<com.google.zxing.DecodeHintType, ?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<com.google.zxing.DecodeHintType> r1 = com.google.zxing.DecodeHintType.class
            r0.<init>(r1)
            r0.putAll(r3)
            java.util.Map<com.google.zxing.DecodeHintType, ?> r3 = r2.hints
            if (r3 == 0) goto L16
            r0.putAll(r3)
        L16:
            java.util.Collection<com.google.zxing.BarcodeFormat> r3 = r2.decodeFormats
            if (r3 == 0) goto L21
            com.google.zxing.DecodeHintType r3 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            java.util.Collection<com.google.zxing.BarcodeFormat> r1 = r2.decodeFormats
            r0.put(r3, r1)
        L21:
            java.lang.String r3 = r2.characterSet
            if (r3 == 0) goto L2c
            com.google.zxing.DecodeHintType r3 = com.google.zxing.DecodeHintType.CHARACTER_SET
            java.lang.String r1 = r2.characterSet
            r0.put(r3, r1)
        L2c:
            com.google.zxing.MultiFormatReader r3 = new com.google.zxing.MultiFormatReader
            r3.<init>()
            r3.setHints(r0)
            int r0 = r2.scanType
            if (r0 == 0) goto L50
            r1 = 1
            if (r0 == r1) goto L4a
            r1 = 2
            if (r0 == r1) goto L44
            com.journeyapps.barcodescanner.Decoder r0 = new com.journeyapps.barcodescanner.Decoder
            r0.<init>(r3)
            return r0
        L44:
            com.journeyapps.barcodescanner.MixedDecoder r0 = new com.journeyapps.barcodescanner.MixedDecoder
            r0.<init>(r3)
            return r0
        L4a:
            com.journeyapps.barcodescanner.InvertedDecoder r0 = new com.journeyapps.barcodescanner.InvertedDecoder
            r0.<init>(r3)
            return r0
        L50:
            com.journeyapps.barcodescanner.Decoder r0 = new com.journeyapps.barcodescanner.Decoder
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.DefaultDecoderFactory.createDecoder(java.util.Map):com.journeyapps.barcodescanner.Decoder");
    }
}
