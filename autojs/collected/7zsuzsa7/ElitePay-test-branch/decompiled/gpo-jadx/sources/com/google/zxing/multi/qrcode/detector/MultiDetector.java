package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.common.DetectorResult;
import com.google.zxing.qrcode.detector.Detector;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiDetector extends Detector {
    private static final DetectorResult[] EMPTY_DETECTOR_RESULTS;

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
            r0 = 0
            com.google.zxing.common.DetectorResult[] r0 = new com.google.zxing.common.DetectorResult[r0]
            com.google.zxing.multi.qrcode.detector.MultiDetector.EMPTY_DETECTOR_RESULTS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.detector.MultiDetector.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MultiDetector(com.google.zxing.common.BitMatrix r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.detector.MultiDetector.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DetectorResult[] detectMulti(java.util.Map<com.google.zxing.DecodeHintType, ?> r5) throws com.google.zxing.NotFoundException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r4.getImage()
            if (r5 != 0) goto Ld
            r1 = 0
            goto L15
        Ld:
            com.google.zxing.DecodeHintType r1 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r1 = r5.get(r1)
            com.google.zxing.ResultPointCallback r1 = (com.google.zxing.ResultPointCallback) r1
        L15:
            com.google.zxing.multi.qrcode.detector.MultiFinderPatternFinder r2 = new com.google.zxing.multi.qrcode.detector.MultiFinderPatternFinder
            r2.<init>(r0, r1)
            com.google.zxing.qrcode.detector.FinderPatternInfo[] r5 = r2.findMulti(r5)
            int r0 = r5.length
            if (r0 == 0) goto L4c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r5.length
            r2 = 0
        L28:
            if (r2 >= r1) goto L36
            r3 = r5[r2]
            com.google.zxing.common.DetectorResult r3 = r4.processFinderPatternInfo(r3)     // Catch: com.google.zxing.ReaderException -> L33
            r0.add(r3)     // Catch: com.google.zxing.ReaderException -> L33
        L33:
            int r2 = r2 + 1
            goto L28
        L36:
            boolean r5 = r0.isEmpty()
            if (r5 == 0) goto L3f
            com.google.zxing.common.DetectorResult[] r5 = com.google.zxing.multi.qrcode.detector.MultiDetector.EMPTY_DETECTOR_RESULTS
            return r5
        L3f:
            int r5 = r0.size()
            com.google.zxing.common.DetectorResult[] r5 = new com.google.zxing.common.DetectorResult[r5]
            java.lang.Object[] r5 = r0.toArray(r5)
            com.google.zxing.common.DetectorResult[] r5 = (com.google.zxing.common.DetectorResult[]) r5
            return r5
        L4c:
            com.google.zxing.NotFoundException r5 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.multi.qrcode.detector.MultiDetector.detectMulti(java.util.Map):com.google.zxing.common.DetectorResult[]");
    }
}
