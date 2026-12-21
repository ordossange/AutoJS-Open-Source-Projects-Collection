package com.journeyapps.barcodescanner.camera;

/* JADX INFO: loaded from: classes2.dex */
public class FitCenterStrategy extends PreviewScalingStrategy {
    private static final String TAG = "FitCenterStrategy";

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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.FitCenterStrategy.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FitCenterStrategy() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.FitCenterStrategy.<init>():void");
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
    protected float getScore(com.journeyapps.barcodescanner.Size r8, com.journeyapps.barcodescanner.Size r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.width
            if (r0 <= 0) goto L43
            int r0 = r8.height
            if (r0 > 0) goto Le
            goto L43
        Le:
            com.journeyapps.barcodescanner.Size r0 = r8.scaleFit(r9)
            int r1 = r0.width
            float r1 = (float) r1
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r2
            int r8 = r8.width
            float r8 = (float) r8
            float r1 = r1 / r8
            int r8 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r8 <= 0) goto L2d
            float r8 = r2 / r1
            double r3 = (double) r8
            r5 = 4607632778762754458(0x3ff199999999999a, double:1.1)
            double r3 = java.lang.Math.pow(r3, r5)
            float r1 = (float) r3
        L2d:
            int r8 = r9.width
            float r8 = (float) r8
            float r8 = r8 * r2
            int r3 = r0.width
            float r3 = (float) r3
            float r8 = r8 / r3
            int r9 = r9.height
            float r9 = (float) r9
            float r9 = r9 * r2
            int r0 = r0.height
            float r0 = (float) r0
            float r9 = r9 / r0
            float r8 = r8 * r9
            float r2 = r2 / r8
            float r2 = r2 / r8
            float r2 = r2 / r8
            float r1 = r1 * r2
            return r1
        L43:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.FitCenterStrategy.getScore(com.journeyapps.barcodescanner.Size, com.journeyapps.barcodescanner.Size):float");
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
            com.journeyapps.barcodescanner.Size r0 = r6.scaleFit(r7)
            java.lang.String r1 = com.journeyapps.barcodescanner.camera.FitCenterStrategy.TAG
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.FitCenterStrategy.scalePreview(com.journeyapps.barcodescanner.Size, com.journeyapps.barcodescanner.Size):android.graphics.Rect");
    }
}
