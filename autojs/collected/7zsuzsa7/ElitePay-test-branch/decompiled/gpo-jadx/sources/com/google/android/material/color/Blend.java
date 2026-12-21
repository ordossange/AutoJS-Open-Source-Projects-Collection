package com.google.android.material.color;

/* JADX INFO: loaded from: classes.dex */
final class Blend {
    private static final float HARMONIZE_MAX_DEGREES = 15.0f;
    private static final float HARMONIZE_PERCENTAGE = 0.5f;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Blend() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.Blend.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int harmonize(int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.color.Hct r3 = com.google.android.material.color.Hct.fromInt(r3)
            com.google.android.material.color.Hct r4 = com.google.android.material.color.Hct.fromInt(r4)
            float r0 = r3.getHue()
            float r1 = r4.getHue()
            float r0 = com.google.android.material.color.MathUtils.differenceDegrees(r0, r1)
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r1
            r1 = 1097859072(0x41700000, float:15.0)
            float r0 = java.lang.Math.min(r0, r1)
            float r1 = r3.getHue()
            float r2 = r3.getHue()
            float r4 = r4.getHue()
            float r4 = rotationDirection(r2, r4)
            float r0 = r0 * r4
            float r1 = r1 + r0
            float r4 = com.google.android.material.color.MathUtils.sanitizeDegrees(r1)
            float r0 = r3.getChroma()
            float r3 = r3.getTone()
            com.google.android.material.color.Hct r3 = com.google.android.material.color.Hct.from(r4, r0, r3)
            int r3 = r3.toInt()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.Blend.harmonize(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int blendHctHue(int r1, int r2, float r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = blendCam16Ucs(r1, r2, r3)
            com.google.android.material.color.Cam16 r2 = com.google.android.material.color.Cam16.fromInt(r2)
            com.google.android.material.color.Cam16 r3 = com.google.android.material.color.Cam16.fromInt(r1)
            float r2 = r2.getHue()
            float r3 = r3.getChroma()
            float r1 = com.google.android.material.color.ColorUtils.lstarFromInt(r1)
            com.google.android.material.color.Hct r1 = com.google.android.material.color.Hct.from(r2, r3, r1)
            int r1 = r1.toInt()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.Blend.blendHctHue(int, int, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int blendCam16Ucs(int r4, int r5, float r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.color.Cam16 r4 = com.google.android.material.color.Cam16.fromInt(r4)
            com.google.android.material.color.Cam16 r5 = com.google.android.material.color.Cam16.fromInt(r5)
            float r0 = r4.getJStar()
            float r1 = r4.getAStar()
            float r4 = r4.getBStar()
            float r2 = r5.getJStar()
            float r3 = r5.getAStar()
            float r5 = r5.getBStar()
            float r2 = r2 - r0
            float r2 = r2 * r6
            float r0 = r0 + r2
            float r3 = r3 - r1
            float r3 = r3 * r6
            float r1 = r1 + r3
            float r5 = r5 - r4
            float r5 = r5 * r6
            float r4 = r4 + r5
            com.google.android.material.color.Cam16 r4 = com.google.android.material.color.Cam16.fromUcs(r0, r1, r4)
            int r4 = r4.getInt()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.Blend.blendCam16Ucs(int, int, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float rotationDirection(float r9, float r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r10 = r10 - r9
            r9 = 1135869952(0x43b40000, float:360.0)
            float r0 = r10 + r9
            float r9 = r10 - r9
            float r1 = java.lang.Math.abs(r10)
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r9)
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r7 = 0
            if (r4 > 0) goto L2e
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 > 0) goto L2e
            double r9 = (double) r10
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 < 0) goto L2c
            goto L2d
        L2c:
            r5 = r6
        L2d:
            return r5
        L2e:
            int r10 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r10 > 0) goto L3e
            int r10 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r10 > 0) goto L3e
            double r9 = (double) r0
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 < 0) goto L3c
            goto L3d
        L3c:
            r5 = r6
        L3d:
            return r5
        L3e:
            double r9 = (double) r9
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 < 0) goto L44
            goto L45
        L44:
            r5 = r6
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.Blend.rotationDirection(float, float):float");
    }
}
