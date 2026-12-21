package com.google.android.material.color;

/* JADX INFO: loaded from: classes.dex */
final class ColorUtils {
    private static final float[] WHITE_POINT_D65;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int blueFromInt(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r1 & 255(0xff, float:3.57E-43)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.blueFromInt(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int greenFromInt(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 65280(0xff00, float:9.1477E-41)
            r1 = r1 & r0
            int r1 = r1 >> 8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.greenFromInt(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int intFromRgb(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 | r0
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r1 = r1 | r2
            r2 = r3 & 255(0xff, float:3.57E-43)
            r1 = r1 | r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.intFromRgb(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int redFromInt(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16711680(0xff0000, float:2.3418052E-38)
            r1 = r1 & r0
            int r1 = r1 >> 16
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.redFromInt(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ColorUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.<init>():void");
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
            r0 = 3
            float[] r0 = new float[r0]
            r0 = {x000e: FILL_ARRAY_DATA , data: [1119754256, 1120403456, 1121567769} // fill-array
            com.google.android.material.color.ColorUtils.WHITE_POINT_D65 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final float[] whitePointD65() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = com.google.android.material.color.ColorUtils.WHITE_POINT_D65
            r1 = 3
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.whitePointD65():float[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float lstarFromInt(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double[] r2 = labFromInt(r2)
            r0 = 0
            r0 = r2[r0]
            float r2 = (float) r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.lstarFromInt(int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String hexFromInt(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = redFromInt(r2)
            int r1 = blueFromInt(r2)
            int r2 = greenFromInt(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2, r1}
            java.lang.String r0 = "#%02x%02x%02x"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.hexFromInt(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float[] xyzFromInt(int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = redFromInt(r5)
            float r0 = (float) r0
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r1
            float r0 = linearized(r0)
            r2 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r2
            int r3 = greenFromInt(r5)
            float r3 = (float) r3
            float r3 = r3 / r1
            float r3 = linearized(r3)
            float r3 = r3 * r2
            int r5 = blueFromInt(r5)
            float r5 = (float) r5
            float r5 = r5 / r1
            float r5 = linearized(r5)
            float r5 = r5 * r2
            r1 = 1054023191(0x3ed31e17, float:0.41233894)
            float r1 = r1 * r0
            r2 = 1052187149(0x3eb71a0d, float:0.35762063)
            float r2 = r2 * r3
            float r1 = r1 + r2
            r2 = 1043912633(0x3e38d7b9, float:0.18051042)
            float r2 = r2 * r5
            float r1 = r1 + r2
            r2 = 1046066128(0x3e59b3d0, float:0.2126)
            float r2 = r2 * r0
            r4 = 1060575065(0x3f371759, float:0.7152)
            float r4 = r4 * r3
            float r2 = r2 + r4
            r4 = 1033100696(0x3d93dd98, float:0.0722)
            float r4 = r4 * r5
            float r2 = r2 + r4
            r4 = 1017006063(0x3c9e47ef, float:0.01932141)
            float r0 = r0 * r4
            r4 = 1039404073(0x3df40c29, float:0.11916382)
            float r3 = r3 * r4
            float r0 = r0 + r3
            r3 = 1064520140(0x3f7349cc, float:0.9503448)
            float r5 = r5 * r3
            float r0 = r0 + r5
            r5 = 3
            float[] r5 = new float[r5]
            r3 = 0
            r5[r3] = r1
            r1 = 1
            r5[r1] = r2
            r1 = 2
            r5[r1] = r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.xyzFromInt(int):float[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static double[] labFromInt(int r17) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = xyzFromInt(r17)
            r1 = 1
            r2 = r0[r1]
            float[] r3 = com.google.android.material.color.ColorUtils.WHITE_POINT_D65
            r4 = r3[r1]
            float r2 = r2 / r4
            double r4 = (double) r2
            r6 = 4576259018578689238(0x3f822354d28f7cd6, double:0.008856451679035631)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r8 = 4651156694067819558(0x408c3a5ed097b426, double:903.2962962962963)
            r10 = 4637863191261478912(0x405d000000000000, double:116.0)
            r12 = 4625196817309499392(0x4030000000000000, double:16.0)
            if (r2 <= 0) goto L29
            double r4 = java.lang.Math.cbrt(r4)
            goto L2c
        L29:
            double r4 = r4 * r8
            double r4 = r4 + r12
            double r4 = r4 / r10
        L2c:
            r2 = 0
            r14 = r0[r2]
            r15 = r3[r2]
            float r14 = r14 / r15
            double r14 = (double) r14
            int r16 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r16 <= 0) goto L3c
            double r14 = java.lang.Math.cbrt(r14)
            goto L3f
        L3c:
            double r14 = r14 * r8
            double r14 = r14 + r12
            double r14 = r14 / r10
        L3f:
            r16 = 2
            r0 = r0[r16]
            r3 = r3[r16]
            float r0 = r0 / r3
            double r1 = (double) r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L50
            double r0 = java.lang.Math.cbrt(r1)
            goto L54
        L50:
            double r1 = r1 * r8
            double r1 = r1 + r12
            double r0 = r1 / r10
        L54:
            double r10 = r10 * r4
            double r10 = r10 - r12
            r6 = 4647503709213818880(0x407f400000000000, double:500.0)
            double r14 = r14 - r4
            double r14 = r14 * r6
            r6 = 4641240890982006784(0x4069000000000000, double:200.0)
            double r4 = r4 - r0
            double r4 = r4 * r6
            r0 = 3
            double[] r0 = new double[r0]
            r1 = 0
            r0[r1] = r10
            r1 = 1
            r0[r1] = r14
            r0[r16] = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.labFromInt(int):double[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int intFromLab(double r17, double r19, double r21) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4625196817309499392(0x4030000000000000, double:16.0)
            double r2 = r17 + r0
            r4 = 4637863191261478912(0x405d000000000000, double:116.0)
            double r2 = r2 / r4
            r6 = 4647503709213818880(0x407f400000000000, double:500.0)
            double r6 = r19 / r6
            double r6 = r6 + r2
            r8 = 4641240890982006784(0x4069000000000000, double:200.0)
            double r8 = r21 / r8
            double r8 = r2 - r8
            double r10 = r6 * r6
            double r10 = r10 * r6
            r12 = 4576259018578689238(0x3f822354d28f7cd6, double:0.008856451679035631)
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            r15 = 4651156694067819558(0x408c3a5ed097b426, double:903.2962962962963)
            if (r14 <= 0) goto L2c
            goto L30
        L2c:
            double r6 = r6 * r4
            double r6 = r6 - r0
            double r10 = r6 / r15
        L30:
            r6 = 4620693217682128896(0x4020000000000000, double:8.0)
            int r6 = (r17 > r6 ? 1 : (r17 == r6 ? 0 : -1))
            if (r6 <= 0) goto L3a
            double r6 = r2 * r2
            double r6 = r6 * r2
            goto L3c
        L3a:
            double r6 = r17 / r15
        L3c:
            double r2 = r8 * r8
            double r2 = r2 * r8
            int r12 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r12 <= 0) goto L44
            goto L48
        L44:
            double r8 = r8 * r4
            double r8 = r8 - r0
            double r2 = r8 / r15
        L48:
            float[] r0 = com.google.android.material.color.ColorUtils.WHITE_POINT_D65
            r1 = 0
            r1 = r0[r1]
            double r4 = (double) r1
            double r10 = r10 * r4
            r1 = 1
            r1 = r0[r1]
            double r4 = (double) r1
            double r6 = r6 * r4
            r1 = 2
            r0 = r0[r1]
            double r0 = (double) r0
            double r2 = r2 * r0
            float r0 = (float) r10
            float r1 = (float) r6
            float r2 = (float) r2
            int r0 = intFromXyzComponents(r0, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.intFromLab(double, double, double):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int intFromXyzComponents(float r3, float r4, float r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r0
            float r4 = r4 / r0
            float r5 = r5 / r0
            r0 = 1078945278(0x404f65fe, float:3.2406)
            float r0 = r0 * r3
            r1 = -1077624072(0xffffffffbfc4c2f8, float:-1.5372)
            float r1 = r1 * r4
            float r0 = r0 + r1
            r1 = -1090566016(0xffffffffbeff4880, float:-0.4986)
            float r1 = r1 * r5
            float r0 = r0 + r1
            r1 = -1082652203(0xffffffffbf7809d5, float:-0.9689)
            float r1 = r1 * r3
            r2 = 1072699959(0x3ff01a37, float:1.8758)
            float r2 = r2 * r4
            float r1 = r1 + r2
            r2 = 1026161639(0x3d29fbe7, float:0.0415)
            float r2 = r2 * r5
            float r1 = r1 + r2
            r2 = 1029973423(0x3d6425af, float:0.0557)
            float r3 = r3 * r2
            r2 = -1101994656(0xffffffffbe50e560, float:-0.204)
            float r4 = r4 * r2
            float r3 = r3 + r4
            r4 = 1065831367(0x3f874bc7, float:1.057)
            float r5 = r5 * r4
            float r3 = r3 + r5
            float r4 = delinearized(r0)
            float r5 = delinearized(r1)
            float r3 = delinearized(r3)
            r0 = 1132396544(0x437f0000, float:255.0)
            float r4 = r4 * r0
            int r4 = java.lang.Math.round(r4)
            r1 = 255(0xff, float:3.57E-43)
            int r4 = java.lang.Math.min(r1, r4)
            r2 = 0
            int r4 = java.lang.Math.max(r4, r2)
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            int r5 = java.lang.Math.min(r1, r5)
            int r5 = java.lang.Math.max(r5, r2)
            float r3 = r3 * r0
            int r3 = java.lang.Math.round(r3)
            int r3 = java.lang.Math.min(r1, r3)
            int r3 = java.lang.Math.max(r3, r2)
            int r3 = intFromRgb(r4, r5, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.intFromXyzComponents(float, float, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int intFromXyz(float[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r0 = r3[r0]
            r1 = 1
            r1 = r3[r1]
            r2 = 2
            r3 = r3[r2]
            int r3 = intFromXyzComponents(r0, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.intFromXyz(float[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int intFromLstar(float r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1098907648(0x41800000, float:16.0)
            float r1 = r9 + r0
            r2 = 1122500608(0x42e80000, float:116.0)
            float r1 = r1 / r2
            float r3 = r1 * r1
            float r3 = r3 * r1
            r4 = 1007753895(0x3c111aa7, float:0.008856452)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r4 <= 0) goto L1a
            r4 = r5
            goto L1b
        L1a:
            r4 = r6
        L1b:
            r7 = 1090519040(0x41000000, float:8.0)
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r8 = 1147261687(0x4461d2f7, float:903.2963)
            if (r7 <= 0) goto L26
            r9 = r3
            goto L27
        L26:
            float r9 = r9 / r8
        L27:
            if (r4 == 0) goto L2b
            r7 = r3
            goto L2f
        L2b:
            float r7 = r1 * r2
            float r7 = r7 - r0
            float r7 = r7 / r8
        L2f:
            if (r4 == 0) goto L32
            goto L36
        L32:
            float r1 = r1 * r2
            float r1 = r1 - r0
            float r3 = r1 / r8
        L36:
            float[] r0 = com.google.android.material.color.ColorUtils.WHITE_POINT_D65
            r1 = r0[r6]
            float r7 = r7 * r1
            r1 = r0[r5]
            float r9 = r9 * r1
            r1 = 2
            r0 = r0[r1]
            float r3 = r3 * r0
            r0 = 3
            float[] r0 = new float[r0]
            r0[r6] = r7
            r0[r5] = r9
            r0[r1] = r3
            int r9 = intFromXyz(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.intFromLstar(float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float yFromLstar(float r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1090519040(0x41000000, float:8.0)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 1120403456(0x42c80000, float:100.0)
            if (r0 <= 0) goto L1d
            double r2 = (double) r6
            r4 = 4625196817309499392(0x4030000000000000, double:16.0)
            double r2 = r2 + r4
            r4 = 4637863191261478912(0x405d000000000000, double:116.0)
            double r2 = r2 / r4
            r4 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r2 = java.lang.Math.pow(r2, r4)
            float r6 = (float) r2
        L1b:
            float r6 = r6 * r1
            return r6
        L1d:
            r0 = 1147261687(0x4461d2f7, float:903.2963)
            float r6 = r6 / r0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.yFromLstar(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float linearized(float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1025879782(0x3d25aee6, float:0.04045)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L11
            r0 = 1095678034(0x414eb852, float:12.92)
            float r4 = r4 / r0
            return r4
        L11:
            r0 = 1029785518(0x3d6147ae, float:0.055)
            float r4 = r4 + r0
            r0 = 1065814589(0x3f870a3d, float:1.055)
            float r4 = r4 / r0
            double r0 = (double) r4
            r2 = 4612586738567610368(0x4003333340000000, double:2.4000000953674316)
            double r0 = java.lang.Math.pow(r0, r2)
            float r4 = (float) r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.linearized(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float delinearized(float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 994913820(0x3b4d2e1c, float:0.0031308)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L11
            r0 = 1095678034(0x414eb852, float:12.92)
            float r4 = r4 * r0
            return r4
        L11:
            double r0 = (double) r4
            r2 = 4601177619117899776(0x3fdaaaaaa0000000, double:0.4166666567325592)
            double r0 = java.lang.Math.pow(r0, r2)
            float r4 = (float) r0
            r0 = 1065814589(0x3f870a3d, float:1.055)
            float r4 = r4 * r0
            r0 = 1029785518(0x3d6147ae, float:0.055)
            float r4 = r4 - r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.ColorUtils.delinearized(float):float");
    }
}
