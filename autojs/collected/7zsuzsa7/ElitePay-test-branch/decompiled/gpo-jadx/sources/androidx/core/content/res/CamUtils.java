package androidx.core.content.res;

/* JADX INFO: loaded from: classes.dex */
final class CamUtils {
    static final float[][] CAM16RGB_TO_XYZ;
    static final float[][] SRGB_TO_XYZ;
    static final float[] WHITE_POINT_D65;
    static final float[][] XYZ_TO_CAM16RGB;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static float lerp(float r1, float r2, float r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r2 = r2 - r1
            float r2 = r2 * r3
            float r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.lerp(float, float, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private CamUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.<init>():void");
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
            float[] r1 = new float[r0]
            r1 = {x004e: FILL_ARRAY_DATA , data: [1053652383, 1059484093, -1118648123} // fill-array
            float[] r2 = new float[r0]
            r2 = {x0058: FILL_ARRAY_DATA , data: [-1098898655, 1067067965, 1027330407} // fill-array
            float[] r3 = new float[r0]
            r3 = {x0062: FILL_ARRAY_DATA , data: [-1157087275, 1028162020, 1064566818} // fill-array
            float[][] r1 = new float[][]{r1, r2, r3}
            androidx.core.content.res.CamUtils.XYZ_TO_CAM16RGB = r1
            float[] r1 = new float[r0]
            r1 = {x006c: FILL_ARRAY_DATA , data: [1072584765, -1082036021, 1041810539} // fill-array
            float[] r2 = new float[r0]
            r2 = {x0076: FILL_ARRAY_DATA , data: [1053190625, 1059002158, -1139603558} // fill-array
            float[] r3 = new float[r0]
            r3 = {x0080: FILL_ARRAY_DATA , data: [-1132345847, -1123302273, 1065772348} // fill-array
            float[][] r1 = new float[][]{r1, r2, r3}
            androidx.core.content.res.CamUtils.CAM16RGB_TO_XYZ = r1
            float[] r1 = new float[r0]
            r1 = {x008a: FILL_ARRAY_DATA , data: [1119754256, 1120403456, 1121567769} // fill-array
            androidx.core.content.res.CamUtils.WHITE_POINT_D65 = r1
            float[] r1 = new float[r0]
            r1 = {x0094: FILL_ARRAY_DATA , data: [1054023191, 1052187149, 1043912633} // fill-array
            float[] r2 = new float[r0]
            r2 = {x009e: FILL_ARRAY_DATA , data: [1046066128, 1060575065, 1033100696} // fill-array
            float[] r0 = new float[r0]
            r0 = {x00a8: FILL_ARRAY_DATA , data: [1017006063, 1039404073, 1064520140} // fill-array
            float[][] r0 = new float[][]{r1, r2, r0}
            androidx.core.content.res.CamUtils.SRGB_TO_XYZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int intFromLStar(float r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 >= 0) goto Le
            r15 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            return r15
        Le:
            r0 = 1120272384(0x42c60000, float:99.0)
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 <= 0) goto L16
            r15 = -1
            return r15
        L16:
            r0 = 1098907648(0x41800000, float:16.0)
            float r1 = r15 + r0
            r2 = 1122500608(0x42e80000, float:116.0)
            float r1 = r1 / r2
            r3 = 1090519040(0x41000000, float:8.0)
            int r3 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            r4 = 1147261687(0x4461d2f7, float:903.2963)
            if (r3 <= 0) goto L2a
            float r15 = r1 * r1
            float r15 = r15 * r1
            goto L2b
        L2a:
            float r15 = r15 / r4
        L2b:
            float r3 = r1 * r1
            float r3 = r3 * r1
            r5 = 1007753895(0x3c111aa7, float:0.008856452)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r5 <= 0) goto L39
            r5 = r6
            goto L3a
        L39:
            r5 = r7
        L3a:
            if (r5 == 0) goto L3e
            r8 = r3
            goto L42
        L3e:
            float r8 = r1 * r2
            float r8 = r8 - r0
            float r8 = r8 / r4
        L42:
            if (r5 == 0) goto L45
            goto L49
        L45:
            float r1 = r1 * r2
            float r1 = r1 - r0
            float r3 = r1 / r4
        L49:
            float[] r0 = androidx.core.content.res.CamUtils.WHITE_POINT_D65
            r1 = r0[r7]
            float r8 = r8 * r1
            double r9 = (double) r8
            r1 = r0[r6]
            float r15 = r15 * r1
            double r11 = (double) r15
            r15 = 2
            r15 = r0[r15]
            float r3 = r3 * r15
            double r13 = (double) r3
            int r15 = androidx.core.graphics.ColorUtils.XYZToColor(r9, r11, r13)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.intFromLStar(float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static float lStarFromInt(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = yFromInt(r1)
            float r1 = lStarFromY(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.lStarFromInt(int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static float lStarFromY(float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r0
            r0 = 1007753895(0x3c111aa7, float:0.008856452)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L14
            r0 = 1147261687(0x4461d2f7, float:903.2963)
            float r2 = r2 * r0
            return r2
        L14:
            double r0 = (double) r2
            double r0 = java.lang.Math.cbrt(r0)
            float r2 = (float) r0
            r0 = 1122500608(0x42e80000, float:116.0)
            float r2 = r2 * r0
            r0 = 1098907648(0x41800000, float:16.0)
            float r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.lStarFromY(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static float yFromInt(int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.graphics.Color.red(r5)
            float r0 = linearized(r0)
            int r1 = android.graphics.Color.green(r5)
            float r1 = linearized(r1)
            int r5 = android.graphics.Color.blue(r5)
            float r5 = linearized(r5)
            float[][] r2 = androidx.core.content.res.CamUtils.SRGB_TO_XYZ
            r3 = 1
            r2 = r2[r3]
            r4 = 0
            r4 = r2[r4]
            float r0 = r0 * r4
            r3 = r2[r3]
            float r1 = r1 * r3
            float r0 = r0 + r1
            r1 = 2
            r1 = r2[r1]
            float r5 = r5 * r1
            float r0 = r0 + r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.yFromInt(int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void xyzFromInt(int r9, float[] r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.graphics.Color.red(r9)
            float r0 = linearized(r0)
            int r1 = android.graphics.Color.green(r9)
            float r1 = linearized(r1)
            int r9 = android.graphics.Color.blue(r9)
            float r9 = linearized(r9)
            float[][] r2 = androidx.core.content.res.CamUtils.SRGB_TO_XYZ
            r3 = 0
            r4 = r2[r3]
            r5 = r4[r3]
            float r5 = r5 * r0
            r6 = 1
            r7 = r4[r6]
            float r7 = r7 * r1
            float r5 = r5 + r7
            r7 = 2
            r4 = r4[r7]
            float r4 = r4 * r9
            float r5 = r5 + r4
            r10[r3] = r5
            r4 = r2[r6]
            r5 = r4[r3]
            float r5 = r5 * r0
            r8 = r4[r6]
            float r8 = r8 * r1
            float r5 = r5 + r8
            r4 = r4[r7]
            float r4 = r4 * r9
            float r5 = r5 + r4
            r10[r6] = r5
            r2 = r2[r7]
            r3 = r2[r3]
            float r0 = r0 * r3
            r3 = r2[r6]
            float r1 = r1 * r3
            float r0 = r0 + r1
            r1 = r2[r7]
            float r9 = r9 * r1
            float r0 = r0 + r9
            r10[r7] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.xyzFromInt(int, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static float yFromLStar(float r6) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.yFromLStar(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static float linearized(int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r6 = (float) r6
            r0 = 1132396544(0x437f0000, float:255.0)
            float r6 = r6 / r0
            r0 = 1025879782(0x3d25aee6, float:0.04045)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 1120403456(0x42c80000, float:100.0)
            if (r0 > 0) goto L18
            r0 = 1095678034(0x414eb852, float:12.92)
            float r6 = r6 / r0
        L16:
            float r6 = r6 * r1
            return r6
        L18:
            r0 = 1029785518(0x3d6147ae, float:0.055)
            float r6 = r6 + r0
            r0 = 1065814589(0x3f870a3d, float:1.055)
            float r6 = r6 / r0
            double r2 = (double) r6
            r4 = 4612586738567610368(0x4003333340000000, double:2.4000000953674316)
            double r2 = java.lang.Math.pow(r2, r4)
            float r6 = (float) r2
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamUtils.linearized(int):float");
    }
}
