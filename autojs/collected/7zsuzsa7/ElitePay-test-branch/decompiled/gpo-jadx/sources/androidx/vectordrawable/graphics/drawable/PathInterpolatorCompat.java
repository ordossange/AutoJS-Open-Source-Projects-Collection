package androidx.vectordrawable.graphics.drawable;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public class PathInterpolatorCompat implements Interpolator {
    public static final double EPSILON = 1.0E-5d;
    public static final int MAX_NUM_POINTS = 3000;
    private static final float PRECISION = 0.002f;
    private float[] mX;
    private float[] mY;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PathInterpolatorCompat(android.content.Context r2, android.util.AttributeSet r3, org.xmlpull.v1.XmlPullParser r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r2.getResources()
            android.content.res.Resources$Theme r2 = r2.getTheme()
            r1.<init>(r0, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.<init>(android.content.Context, android.util.AttributeSet, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PathInterpolatorCompat(android.content.res.Resources r2, android.content.res.Resources.Theme r3, android.util.AttributeSet r4, org.xmlpull.v1.XmlPullParser r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            int[] r0 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PATH_INTERPOLATOR
            android.content.res.TypedArray r2 = androidx.core.content.res.TypedArrayUtils.obtainAttributes(r2, r3, r4, r0)
            r1.parseInterpolatorFromTypeArray(r2, r5)
            r2.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.<init>(android.content.res.Resources, android.content.res.Resources$Theme, android.util.AttributeSet, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void parseInterpolatorFromTypeArray(android.content.res.TypedArray r8, org.xmlpull.v1.XmlPullParser r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "pathData"
            boolean r1 = androidx.core.content.res.TypedArrayUtils.hasAttribute(r9, r0)
            if (r1 == 0) goto L31
            r1 = 4
            java.lang.String r8 = androidx.core.content.res.TypedArrayUtils.getNamedString(r8, r9, r0, r1)
            android.graphics.Path r9 = androidx.core.graphics.PathParser.createPathFromPathData(r8)
            if (r9 == 0) goto L1c
            r7.initPath(r9)
            goto L6d
        L1c:
            android.view.InflateException r9 = new android.view.InflateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The path is null, which is created from "
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L31:
            java.lang.String r0 = "controlX1"
            boolean r1 = androidx.core.content.res.TypedArrayUtils.hasAttribute(r9, r0)
            if (r1 == 0) goto L7e
            java.lang.String r1 = "controlY1"
            boolean r2 = androidx.core.content.res.TypedArrayUtils.hasAttribute(r9, r1)
            if (r2 == 0) goto L76
            r2 = 0
            r3 = 0
            float r0 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r8, r9, r0, r2, r3)
            r2 = 1
            float r1 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r8, r9, r1, r2, r3)
            java.lang.String r2 = "controlX2"
            boolean r4 = androidx.core.content.res.TypedArrayUtils.hasAttribute(r9, r2)
            java.lang.String r5 = "controlY2"
            boolean r6 = androidx.core.content.res.TypedArrayUtils.hasAttribute(r9, r5)
            if (r4 != r6) goto L6e
            if (r4 != 0) goto L60
            r7.initQuad(r0, r1)
            goto L6d
        L60:
            r4 = 2
            float r2 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r8, r9, r2, r4, r3)
            r4 = 3
            float r8 = androidx.core.content.res.TypedArrayUtils.getNamedFloat(r8, r9, r5, r4, r3)
            r7.initCubic(r0, r1, r2, r8)
        L6d:
            return
        L6e:
            android.view.InflateException r8 = new android.view.InflateException
            java.lang.String r9 = "pathInterpolator requires both controlX2 and controlY2 for cubic Beziers."
            r8.<init>(r9)
            throw r8
        L76:
            android.view.InflateException r8 = new android.view.InflateException
            java.lang.String r9 = "pathInterpolator requires the controlY1 attribute"
            r8.<init>(r9)
            throw r8
        L7e:
            android.view.InflateException r8 = new android.view.InflateException
            java.lang.String r9 = "pathInterpolator requires the controlX1 attribute"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.parseInterpolatorFromTypeArray(android.content.res.TypedArray, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initQuad(float r3, float r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r1 = 0
            r0.moveTo(r1, r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.quadTo(r3, r4, r1, r1)
            r2.initPath(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initQuad(float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initCubic(float r9, float r10, float r11, float r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r0 = 0
            r7.moveTo(r0, r0)
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 1065353216(0x3f800000, float:1.0)
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r0.cubicTo(r1, r2, r3, r4, r5, r6)
            r8.initPath(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initCubic(float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initPath(android.graphics.Path r11) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initPath(android.graphics.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 > 0) goto Lb
            return r0
        Lb:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r2 < 0) goto L12
            return r1
        L12:
            float[] r1 = r6.mX
            int r1 = r1.length
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
        L18:
            int r4 = r1 - r3
            if (r4 <= r2) goto L2c
            int r4 = r3 + r1
            int r4 = r4 / 2
            float[] r5 = r6.mX
            r5 = r5[r4]
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 >= 0) goto L2a
            r1 = r4
            goto L18
        L2a:
            r3 = r4
            goto L18
        L2c:
            float[] r2 = r6.mX
            r4 = r2[r1]
            r2 = r2[r3]
            float r4 = r4 - r2
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L3c
            float[] r7 = r6.mY
            r7 = r7[r3]
            return r7
        L3c:
            float r7 = r7 - r2
            float r7 = r7 / r4
            float[] r0 = r6.mY
            r2 = r0[r3]
            r0 = r0[r1]
            float r0 = r0 - r2
            float r7 = r7 * r0
            float r2 = r2 + r7
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.getInterpolation(float):float");
    }
}
