package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractExpandedDecoder {
    private final GeneralAppIdDecoder generalDecoder;
    private final BitArray information;

    public abstract String parseInformation() throws NotFoundException, FormatException;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AbstractExpandedDecoder(com.google.zxing.common.BitArray r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.information = r2
            com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder
            r0.<init>(r2)
            r1.generalDecoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder.<init>(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.common.BitArray getInformation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = r1.information
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder.getInformation():com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder getGeneralDecoder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder r0 = r1.generalDecoder
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder.getGeneralDecoder():com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder createDecoder(com.google.zxing.common.BitArray r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            boolean r1 = r7.get(r0)
            if (r1 == 0) goto L12
            com.google.zxing.oned.rss.expanded.decoders.AI01AndOtherAIs r0 = new com.google.zxing.oned.rss.expanded.decoders.AI01AndOtherAIs
            r0.<init>(r7)
            return r0
        L12:
            r1 = 2
            boolean r1 = r7.get(r1)
            if (r1 != 0) goto L1f
            com.google.zxing.oned.rss.expanded.decoders.AnyAIDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AnyAIDecoder
            r0.<init>(r7)
            return r0
        L1f:
            r1 = 4
            int r2 = com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.extractNumericValueFromBitArray(r7, r0, r1)
            if (r2 == r1) goto La0
            r1 = 5
            if (r2 == r1) goto L9a
            int r1 = com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.extractNumericValueFromBitArray(r7, r0, r1)
            r2 = 12
            if (r1 == r2) goto L94
            r2 = 13
            if (r1 == r2) goto L8e
            r1 = 7
            int r0 = com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.extractNumericValueFromBitArray(r7, r0, r1)
            java.lang.String r1 = "17"
            java.lang.String r2 = "15"
            java.lang.String r3 = "13"
            java.lang.String r4 = "11"
            java.lang.String r5 = "320"
            java.lang.String r6 = "310"
            switch(r0) {
                case 56: goto L88;
                case 57: goto L82;
                case 58: goto L7c;
                case 59: goto L76;
                case 60: goto L70;
                case 61: goto L6a;
                case 62: goto L64;
                case 63: goto L5e;
                default: goto L49;
            }
        L49:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unknown decoder: "
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        L5e:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r5, r1)
            return r0
        L64:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r6, r1)
            return r0
        L6a:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r5, r2)
            return r0
        L70:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r6, r2)
            return r0
        L76:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r5, r3)
            return r0
        L7c:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r6, r3)
            return r0
        L82:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r5, r4)
            return r0
        L88:
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder
            r0.<init>(r7, r6, r4)
            return r0
        L8e:
            com.google.zxing.oned.rss.expanded.decoders.AI01393xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI01393xDecoder
            r0.<init>(r7)
            return r0
        L94:
            com.google.zxing.oned.rss.expanded.decoders.AI01392xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI01392xDecoder
            r0.<init>(r7)
            return r0
        L9a:
            com.google.zxing.oned.rss.expanded.decoders.AI01320xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI01320xDecoder
            r0.<init>(r7)
            return r0
        La0:
            com.google.zxing.oned.rss.expanded.decoders.AI013103decoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013103decoder
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder.createDecoder(com.google.zxing.common.BitArray):com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder");
    }
}
