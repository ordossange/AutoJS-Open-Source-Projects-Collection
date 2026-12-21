package androidx.transition;

/* JADX INFO: loaded from: classes.dex */
public class ArcMotion extends PathMotion {
    private static final float DEFAULT_MAX_ANGLE_DEGREES = 70.0f;
    private static final float DEFAULT_MAX_TANGENT;
    private static final float DEFAULT_MIN_ANGLE_DEGREES = 0.0f;
    private float mMaximumAngle;
    private float mMaximumTangent;
    private float mMinimumHorizontalAngle;
    private float mMinimumHorizontalTangent;
    private float mMinimumVerticalAngle;
    private float mMinimumVerticalTangent;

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
            r0 = 4630122629401935872(0x4041800000000000, double:35.0)
            double r0 = java.lang.Math.toRadians(r0)
            double r0 = java.lang.Math.tan(r0)
            float r0 = (float) r0
            androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArcMotion() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.mMinimumHorizontalAngle = r0
            r2.mMinimumVerticalAngle = r0
            r1 = 1116471296(0x428c0000, float:70.0)
            r2.mMaximumAngle = r1
            r2.mMinimumHorizontalTangent = r0
            r2.mMinimumVerticalTangent = r0
            float r0 = androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT
            r2.mMaximumTangent = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArcMotion(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5, r6)
            r0 = 0
            r4.mMinimumHorizontalAngle = r0
            r4.mMinimumVerticalAngle = r0
            r1 = 1116471296(0x428c0000, float:70.0)
            r4.mMaximumAngle = r1
            r4.mMinimumHorizontalTangent = r0
            r4.mMinimumVerticalTangent = r0
            float r2 = androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT
            r4.mMaximumTangent = r2
            int[] r2 = androidx.transition.Styleable.ARC_MOTION
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r2)
            org.xmlpull.v1.XmlPullParser r6 = (org.xmlpull.v1.XmlPullParser) r6
            java.lang.String r2 = "minimumVerticalAngle"
            r3 = 1
            float r2 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r5, r6, r2, r3, r0)
            r4.setMinimumVerticalAngle(r2)
            java.lang.String r2 = "minimumHorizontalAngle"
            r3 = 0
            float r0 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r5, r6, r2, r3, r0)
            r4.setMinimumHorizontalAngle(r0)
            java.lang.String r0 = "maximumAngle"
            r2 = 2
            float r6 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r5, r6, r0, r2, r1)
            r4.setMaximumAngle(r6)
            r5.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMinimumHorizontalAngle(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMinimumHorizontalAngle = r2
            float r2 = toTangent(r2)
            r1.mMinimumHorizontalTangent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.setMinimumHorizontalAngle(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMinimumHorizontalAngle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mMinimumHorizontalAngle
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.getMinimumHorizontalAngle():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMinimumVerticalAngle(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMinimumVerticalAngle = r2
            float r2 = toTangent(r2)
            r1.mMinimumVerticalTangent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.setMinimumVerticalAngle(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMinimumVerticalAngle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mMinimumVerticalAngle
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.getMinimumVerticalAngle():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMaximumAngle(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMaximumAngle = r2
            float r2 = toTangent(r2)
            r1.mMaximumTangent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.setMaximumAngle(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMaximumAngle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mMaximumAngle
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.getMaximumAngle():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float toTangent(float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L1e
            r0 = 1119092736(0x42b40000, float:90.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L1e
            r0 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r0
            double r0 = (double) r2
            double r0 = java.lang.Math.toRadians(r0)
            double r0 = java.lang.Math.tan(r0)
            float r2 = (float) r0
            return r2
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Arc must be between 0 and 90 degrees"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.toTangent(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.PathMotion
    public android.graphics.Path getPath(float r12, float r13, float r14, float r15) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r7.moveTo(r12, r13)
            float r0 = r14 - r12
            float r1 = r15 - r13
            float r2 = r0 * r0
            float r3 = r1 * r1
            float r2 = r2 + r3
            float r3 = r12 + r14
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            float r5 = r13 + r15
            float r5 = r5 / r4
            r6 = 1048576000(0x3e800000, float:0.25)
            float r6 = r6 * r2
            int r8 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r8 <= 0) goto L27
            r8 = 1
            goto L28
        L27:
            r8 = 0
        L28:
            float r9 = java.lang.Math.abs(r0)
            float r10 = java.lang.Math.abs(r1)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto L44
            float r1 = r1 * r4
            float r2 = r2 / r1
            float r0 = java.lang.Math.abs(r2)
            if (r8 == 0) goto L3f
            float r0 = r0 + r15
            r1 = r14
            goto L41
        L3f:
            float r0 = r0 + r13
            r1 = r12
        L41:
            float r2 = r11.mMinimumVerticalTangent
            goto L52
        L44:
            float r0 = r0 * r4
            float r2 = r2 / r0
            if (r8 == 0) goto L4c
            float r2 = r2 + r12
            r0 = r13
            r1 = r2
            goto L50
        L4c:
            float r0 = r14 - r2
            r1 = r0
            r0 = r15
        L50:
            float r2 = r11.mMinimumHorizontalTangent
        L52:
            float r8 = r6 * r2
            float r8 = r8 * r2
            float r2 = r3 - r1
            float r9 = r5 - r0
            float r2 = r2 * r2
            float r9 = r9 * r9
            float r2 = r2 + r9
            float r9 = r11.mMaximumTangent
            float r6 = r6 * r9
            float r6 = r6 * r9
            int r9 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            r10 = 0
            if (r9 >= 0) goto L66
            goto L6d
        L66:
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 <= 0) goto L6c
            r8 = r6
            goto L6d
        L6c:
            r8 = r10
        L6d:
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 == 0) goto L7f
            float r8 = r8 / r2
            double r8 = (double) r8
            double r8 = java.lang.Math.sqrt(r8)
            float r2 = (float) r8
            float r1 = r1 - r3
            float r1 = r1 * r2
            float r1 = r1 + r3
            float r0 = r0 - r5
            float r2 = r2 * r0
            float r0 = r5 + r2
        L7f:
            float r12 = r12 + r1
            float r12 = r12 / r4
            float r13 = r13 + r0
            float r2 = r13 / r4
            float r1 = r1 + r14
            float r3 = r1 / r4
            float r0 = r0 + r15
            float r4 = r0 / r4
            r0 = r7
            r1 = r12
            r5 = r14
            r6 = r15
            r0.cubicTo(r1, r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ArcMotion.getPath(float, float, float, float):android.graphics.Path");
    }
}
