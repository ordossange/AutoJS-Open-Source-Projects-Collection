package androidx.constraintlayout.helper.widget;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;

/* JADX INFO: loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {
    private static float DEFAULT_ANGLE = 0.0f;
    private static int DEFAULT_RADIUS = 0;
    private static final String TAG = "CircularFlow";
    private float[] mAngles;
    ConstraintLayout mContainer;
    private int mCountAngle;
    private int mCountRadius;
    private int[] mRadius;
    private String mReferenceAngles;
    private Float mReferenceDefaultAngle;
    private Integer mReferenceDefaultRadius;
    private String mReferenceRadius;
    int mViewCenter;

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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CircularFlow(android.content.Context r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CircularFlow(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CircularFlow(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getRadius() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r2.mRadius
            int r1 = r2.mCountRadius
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.getRadius():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float[] getAngles() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r2.mAngles
            int r1 = r2.mCountAngle
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.getAngles():float[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void init(android.util.AttributeSet r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.init(r6)
            if (r6 == 0) goto L7c
            android.content.Context r0 = r5.getContext()
            int[] r1 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout
            android.content.res.TypedArray r6 = r0.obtainStyledAttributes(r6, r1)
            int r0 = r6.getIndexCount()
            r1 = 0
            r2 = r1
        L1a:
            if (r2 >= r0) goto L79
            int r3 = r6.getIndex(r2)
            int r4 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_circularflow_viewCenter
            if (r3 != r4) goto L2b
            int r3 = r6.getResourceId(r3, r1)
            r5.mViewCenter = r3
            goto L76
        L2b:
            int r4 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_circularflow_angles
            if (r3 != r4) goto L39
            java.lang.String r3 = r6.getString(r3)
            r5.mReferenceAngles = r3
            r5.setAngles(r3)
            goto L76
        L39:
            int r4 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_circularflow_radiusInDP
            if (r3 != r4) goto L47
            java.lang.String r3 = r6.getString(r3)
            r5.mReferenceRadius = r3
            r5.setRadius(r3)
            goto L76
        L47:
            int r4 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_circularflow_defaultAngle
            if (r3 != r4) goto L5f
            float r4 = androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_ANGLE
            float r3 = r6.getFloat(r3, r4)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r5.mReferenceDefaultAngle = r3
            float r3 = r3.floatValue()
            r5.setDefaultAngle(r3)
            goto L76
        L5f:
            int r4 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_circularflow_defaultRadius
            if (r3 != r4) goto L76
            int r4 = androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_RADIUS
            int r3 = r6.getDimensionPixelSize(r3, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.mReferenceDefaultRadius = r3
            int r3 = r3.intValue()
            r5.setDefaultRadius(r3)
        L76:
            int r2 = r2 + 1
            goto L1a
        L79:
            r6.recycle()
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.init(android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            java.lang.String r0 = r3.mReferenceAngles
            r1 = 1
            if (r0 == 0) goto L14
            float[] r2 = new float[r1]
            r3.mAngles = r2
            r3.setAngles(r0)
        L14:
            java.lang.String r0 = r3.mReferenceRadius
            if (r0 == 0) goto L1f
            int[] r1 = new int[r1]
            r3.mRadius = r1
            r3.setRadius(r0)
        L1f:
            java.lang.Float r0 = r3.mReferenceDefaultAngle
            if (r0 == 0) goto L2a
            float r0 = r0.floatValue()
            r3.setDefaultAngle(r0)
        L2a:
            java.lang.Integer r0 = r3.mReferenceDefaultRadius
            if (r0 == 0) goto L35
            int r0 = r0.intValue()
            r3.setDefaultRadius(r0)
        L35:
            r3.anchorReferences()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.onAttachedToWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void anchorReferences() {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.anchorReferences():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addViewToCircularFlow(android.view.View r2, int r3, float r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getId()
            boolean r0 = r1.containsId(r0)
            if (r0 == 0) goto L10
            return
        L10:
            r1.addView(r2)
            int r2 = r1.mCountAngle
            int r2 = r2 + 1
            r1.mCountAngle = r2
            float[] r2 = r1.getAngles()
            r1.mAngles = r2
            int r0 = r1.mCountAngle
            int r0 = r0 + (-1)
            r2[r0] = r4
            int r2 = r1.mCountRadius
            int r2 = r2 + 1
            r1.mCountRadius = r2
            int[] r2 = r1.getRadius()
            r1.mRadius = r2
            int r4 = r1.mCountRadius
            int r4 = r4 + (-1)
            float r3 = (float) r3
            android.content.Context r0 = r1.myContext
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r3 = r3 * r0
            int r3 = (int) r3
            r2[r4] = r3
            r1.anchorReferences()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.addViewToCircularFlow(android.view.View, int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateRadius(android.view.View r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isUpdatable(r3)
            if (r0 != 0) goto L24
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "It was not possible to update radius to view with id: "
            r4.<init>(r0)
            int r3 = r3.getId()
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "CircularFlow"
            android.util.Log.e(r4, r3)
            return
        L24:
            int r3 = r3.getId()
            int r3 = r2.indexFromId(r3)
            int[] r0 = r2.mRadius
            int r0 = r0.length
            if (r3 <= r0) goto L32
            return
        L32:
            int[] r0 = r2.getRadius()
            r2.mRadius = r0
            float r4 = (float) r4
            android.content.Context r1 = r2.myContext
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r4 = r4 * r1
            int r4 = (int) r4
            r0[r3] = r4
            r2.anchorReferences()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.updateRadius(android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateAngle(android.view.View r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isUpdatable(r2)
            if (r0 != 0) goto L24
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "It was not possible to update angle to view with id: "
            r3.<init>(r0)
            int r2 = r2.getId()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "CircularFlow"
            android.util.Log.e(r3, r2)
            return
        L24:
            int r2 = r2.getId()
            int r2 = r1.indexFromId(r2)
            float[] r0 = r1.mAngles
            int r0 = r0.length
            if (r2 <= r0) goto L32
            return
        L32:
            float[] r0 = r1.getAngles()
            r1.mAngles = r0
            r0[r2] = r3
            r1.anchorReferences()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.updateAngle(android.view.View, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateReference(android.view.View r2, int r3, float r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isUpdatable(r2)
            if (r0 != 0) goto L24
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "It was not possible to update radius and angle to view with id: "
            r3.<init>(r4)
            int r2 = r2.getId()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "CircularFlow"
            android.util.Log.e(r3, r2)
            return
        L24:
            int r2 = r2.getId()
            int r2 = r1.indexFromId(r2)
            float[] r0 = r1.getAngles()
            int r0 = r0.length
            if (r0 <= r2) goto L3b
            float[] r0 = r1.getAngles()
            r1.mAngles = r0
            r0[r2] = r4
        L3b:
            int[] r4 = r1.getRadius()
            int r4 = r4.length
            if (r4 <= r2) goto L59
            int[] r4 = r1.getRadius()
            r1.mRadius = r4
            float r3 = (float) r3
            android.content.Context r0 = r1.myContext
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r3 = r3 * r0
            int r3 = (int) r3
            r4[r2] = r3
        L59:
            r1.anchorReferences()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.updateReference(android.view.View, int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDefaultAngle(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_ANGLE = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.setDefaultAngle(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDefaultRadius(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_RADIUS = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.setDefaultRadius(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public int removeView(android.view.View r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = super.removeView(r4)
            r1 = -1
            if (r0 != r1) goto Ld
            return r0
        Ld:
            androidx.constraintlayout.widget.ConstraintSet r1 = new androidx.constraintlayout.widget.ConstraintSet
            r1.<init>()
            androidx.constraintlayout.widget.ConstraintLayout r2 = r3.mContainer
            r1.clone(r2)
            int r4 = r4.getId()
            r2 = 8
            r1.clear(r4, r2)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r3.mContainer
            r1.applyTo(r4)
            float[] r4 = r3.mAngles
            int r1 = r4.length
            if (r0 >= r1) goto L36
            float[] r4 = r3.removeAngle(r4, r0)
            r3.mAngles = r4
            int r4 = r3.mCountAngle
            int r4 = r4 + (-1)
            r3.mCountAngle = r4
        L36:
            int[] r4 = r3.mRadius
            int r1 = r4.length
            if (r0 >= r1) goto L47
            int[] r4 = r3.removeRadius(r4, r0)
            r3.mRadius = r4
            int r4 = r3.mCountRadius
            int r4 = r4 + (-1)
            r3.mCountRadius = r4
        L47:
            r3.anchorReferences()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.removeView(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float[] removeAngle(float[] r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L12
            if (r3 < 0) goto L12
            int r0 = r1.mCountAngle
            if (r3 < r0) goto Le
            goto L12
        Le:
            float[] r2 = removeElementFromArray(r2, r3)
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.removeAngle(float[], int):float[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] removeRadius(int[] r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L12
            if (r3 < 0) goto L12
            int r0 = r1.mCountRadius
            if (r3 < r0) goto Le
            goto L12
        Le:
            int[] r2 = removeElementFromArray(r2, r3)
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.removeRadius(int[], int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setAngles(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L8
            return
        L8:
            r0 = 0
            r3.mCountAngle = r0
        Lb:
            r1 = 44
            int r1 = r4.indexOf(r1, r0)
            r2 = -1
            if (r1 != r2) goto L20
            java.lang.String r4 = r4.substring(r0)
            java.lang.String r4 = r4.trim()
            r3.addAngle(r4)
            return
        L20:
            java.lang.String r0 = r4.substring(r0, r1)
            java.lang.String r0 = r0.trim()
            r3.addAngle(r0)
            int r0 = r1 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.setAngles(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setRadius(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L8
            return
        L8:
            r0 = 0
            r3.mCountRadius = r0
        Lb:
            r1 = 44
            int r1 = r4.indexOf(r1, r0)
            r2 = -1
            if (r1 != r2) goto L20
            java.lang.String r4 = r4.substring(r0)
            java.lang.String r4 = r4.trim()
            r3.addRadius(r4)
            return
        L20:
            java.lang.String r0 = r4.substring(r0, r1)
            java.lang.String r0 = r0.trim()
            r3.addRadius(r0)
            int r0 = r1 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.setRadius(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addAngle(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L39
            int r0 = r4.length()
            if (r0 != 0) goto Le
            goto L39
        Le:
            android.content.Context r0 = r3.myContext
            if (r0 != 0) goto L13
            return
        L13:
            float[] r0 = r3.mAngles
            if (r0 != 0) goto L18
            return
        L18:
            int r1 = r3.mCountAngle
            int r1 = r1 + 1
            int r2 = r0.length
            if (r1 <= r2) goto L28
            int r1 = r0.length
            int r1 = r1 + 1
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.mAngles = r0
        L28:
            float[] r0 = r3.mAngles
            int r1 = r3.mCountAngle
            int r4 = java.lang.Integer.parseInt(r4)
            float r4 = (float) r4
            r0[r1] = r4
            int r4 = r3.mCountAngle
            int r4 = r4 + 1
            r3.mCountAngle = r4
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.addAngle(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addRadius(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L47
            int r0 = r4.length()
            if (r0 != 0) goto Le
            goto L47
        Le:
            android.content.Context r0 = r3.myContext
            if (r0 != 0) goto L13
            return
        L13:
            int[] r0 = r3.mRadius
            if (r0 != 0) goto L18
            return
        L18:
            int r1 = r3.mCountRadius
            int r1 = r1 + 1
            int r2 = r0.length
            if (r1 <= r2) goto L28
            int r1 = r0.length
            int r1 = r1 + 1
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.mRadius = r0
        L28:
            int[] r0 = r3.mRadius
            int r1 = r3.mCountRadius
            int r4 = java.lang.Integer.parseInt(r4)
            float r4 = (float) r4
            android.content.Context r2 = r3.myContext
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            float r4 = r4 * r2
            int r4 = (int) r4
            r0[r1] = r4
            int r4 = r3.mCountRadius
            int r4 = r4 + 1
            r3.mCountRadius = r4
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.addRadius(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] removeElementFromArray(int[] r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            int r0 = r0 + (-1)
            int[] r0 = new int[r0]
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r5.length
            if (r1 >= r3) goto L1c
            if (r1 != r6) goto L12
            goto L19
        L12:
            int r3 = r2 + 1
            r4 = r5[r1]
            r0[r2] = r4
            r2 = r3
        L19:
            int r1 = r1 + 1
            goto Lc
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.removeElementFromArray(int[], int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float[] removeElementFromArray(float[] r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            int r0 = r0 + (-1)
            float[] r0 = new float[r0]
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r5.length
            if (r1 >= r3) goto L1c
            if (r1 != r6) goto L12
            goto L19
        L12:
            int r3 = r2 + 1
            r4 = r5[r1]
            r0[r2] = r4
            r2 = r3
        L19:
            int r1 = r1 + 1
            goto Lc
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.removeElementFromArray(float[], int):float[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isUpdatable(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getId()
            boolean r0 = r2.containsId(r0)
            r1 = 0
            if (r0 != 0) goto L11
            return r1
        L11:
            int r3 = r3.getId()
            int r3 = r2.indexFromId(r3)
            r0 = -1
            if (r3 == r0) goto L1d
            r1 = 1
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.CircularFlow.isUpdatable(android.view.View):boolean");
    }
}
