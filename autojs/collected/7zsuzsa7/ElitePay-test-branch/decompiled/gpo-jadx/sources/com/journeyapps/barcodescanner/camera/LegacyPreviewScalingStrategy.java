package com.journeyapps.barcodescanner.camera;

/* JADX INFO: loaded from: classes2.dex */
public class LegacyPreviewScalingStrategy extends PreviewScalingStrategy {
    private static final String TAG = "LegacyPreviewScalingStrategy";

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LegacyPreviewScalingStrategy() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    public com.journeyapps.barcodescanner.Size getBestPreviewSize(java.util.List<com.journeyapps.barcodescanner.Size> r5, com.journeyapps.barcodescanner.Size r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto Lf
            java.lang.Object r5 = r5.get(r0)
            com.journeyapps.barcodescanner.Size r5 = (com.journeyapps.barcodescanner.Size) r5
            return r5
        Lf:
            com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy$1 r1 = new com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy$1
            r1.<init>(r4, r6)
            java.util.Collections.sort(r5, r1)
            java.lang.String r1 = com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Viewfinder size: "
            r2.<init>(r3)
            java.lang.StringBuilder r6 = r2.append(r6)
            java.lang.String r6 = r6.toString()
            android.util.Log.i(r1, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Preview in order of preference: "
            r6.<init>(r2)
            java.lang.StringBuilder r6 = r6.append(r5)
            java.lang.String r6 = r6.toString()
            android.util.Log.i(r1, r6)
            java.lang.Object r5 = r5.get(r0)
            com.journeyapps.barcodescanner.Size r5 = (com.journeyapps.barcodescanner.Size) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.getBestPreviewSize(java.util.List, com.journeyapps.barcodescanner.Size):com.journeyapps.barcodescanner.Size");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.journeyapps.barcodescanner.Size scale(com.journeyapps.barcodescanner.Size r6, com.journeyapps.barcodescanner.Size r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7.fitsIn(r6)
            r1 = 1
            r2 = 3
            r3 = 2
            if (r0 != 0) goto L24
        Le:
            com.journeyapps.barcodescanner.Size r0 = r6.scale(r2, r3)
            com.journeyapps.barcodescanner.Size r6 = r6.scale(r3, r1)
            boolean r4 = r7.fitsIn(r0)
            if (r4 == 0) goto L1d
            return r0
        L1d:
            boolean r0 = r7.fitsIn(r6)
            if (r0 == 0) goto Le
            return r6
        L24:
            com.journeyapps.barcodescanner.Size r0 = r6.scale(r3, r2)
            com.journeyapps.barcodescanner.Size r4 = r6.scale(r1, r3)
            boolean r5 = r7.fitsIn(r4)
            if (r5 != 0) goto L3a
            boolean r7 = r7.fitsIn(r0)
            if (r7 == 0) goto L39
            return r0
        L39:
            return r6
        L3a:
            r6 = r4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.scale(com.journeyapps.barcodescanner.Size, com.journeyapps.barcodescanner.Size):com.journeyapps.barcodescanner.Size");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    public android.graphics.Rect scalePreview(com.journeyapps.barcodescanner.Size r6, com.journeyapps.barcodescanner.Size r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r0 = scale(r6, r7)
            java.lang.String r1 = com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Preview: "
            r2.<init>(r3)
            java.lang.StringBuilder r6 = r2.append(r6)
            java.lang.String r2 = "; Scaled: "
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r2 = "; Want: "
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.i(r1, r6)
            int r6 = r0.width
            int r1 = r7.width
            int r6 = r6 - r1
            int r6 = r6 / 2
            int r1 = r0.height
            int r7 = r7.height
            int r1 = r1 - r7
            int r1 = r1 / 2
            android.graphics.Rect r7 = new android.graphics.Rect
            int r2 = -r6
            int r3 = -r1
            int r4 = r0.width
            int r4 = r4 - r6
            int r6 = r0.height
            int r6 = r6 - r1
            r7.<init>(r2, r3, r4, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.scalePreview(com.journeyapps.barcodescanner.Size, com.journeyapps.barcodescanner.Size):android.graphics.Rect");
    }
}
