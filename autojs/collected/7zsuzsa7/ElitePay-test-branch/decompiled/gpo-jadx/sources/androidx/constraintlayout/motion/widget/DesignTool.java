package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DesignTool implements ProxyInterface {
    private static final boolean DEBUG = false;
    private static final String TAG = "DesignTool";
    static final HashMap<Pair<Integer, Integer>, String> allAttributes;
    static final HashMap<String, String> allMargins;
    private String mLastEndState;
    private int mLastEndStateId;
    private String mLastStartState;
    private int mLastStartStateId;
    private final MotionLayout mMotionLayout;
    private MotionScene mSceneCache;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DesignTool(androidx.constraintlayout.motion.widget.MotionLayout r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.mLastStartState = r0
            r1.mLastEndState = r0
            r0 = -1
            r1.mLastStartStateId = r0
            r1.mLastEndStateId = r0
            r1.mMotionLayout = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.<init>(androidx.constraintlayout.motion.widget.MotionLayout):void");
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
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int GetPxFromDp(int r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            r1 = 100
            int r1 = r4.indexOf(r1)
            r2 = -1
            if (r1 != r2) goto L13
            return r0
        L13:
            java.lang.String r4 = r4.substring(r0, r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            int r4 = r4 * r3
            float r3 = (float) r4
            r4 = 1126170624(0x43200000, float:160.0)
            float r3 = r3 / r4
            int r3 = (int) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.GetPxFromDp(int, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void Connect(int r8, androidx.constraintlayout.widget.ConstraintSet r9, android.view.View r10, java.util.HashMap<java.lang.String, java.lang.String> r11, int r12, int r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<android.util.Pair<java.lang.Integer, java.lang.Integer>, java.lang.String> r0 = androidx.constraintlayout.motion.widget.DesignTool.allAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r11.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L46
            java.util.HashMap<java.lang.String, java.lang.String> r2 = androidx.constraintlayout.motion.widget.DesignTool.allMargins
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L36
            java.lang.Object r11 = r11.get(r0)
            java.lang.String r11 = (java.lang.String) r11
            int r8 = GetPxFromDp(r8, r11)
            goto L37
        L36:
            r8 = 0
        L37:
            r7 = r8
            int r5 = java.lang.Integer.parseInt(r1)
            int r3 = r10.getId()
            r2 = r9
            r4 = r12
            r6 = r13
            r2.connect(r3, r4, r5, r6, r7)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.Connect(int, androidx.constraintlayout.widget.ConstraintSet, android.view.View, java.util.HashMap, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void SetBias(androidx.constraintlayout.widget.ConstraintSet r2, android.view.View r3, java.util.HashMap<java.lang.String, java.lang.String> r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 != r0) goto Lb
            java.lang.String r1 = "layout_constraintVertical_bias"
            goto Ld
        Lb:
            java.lang.String r1 = "layout_constraintHorizontal_bias"
        Ld:
            java.lang.Object r4 = r4.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L30
            if (r5 != 0) goto L23
            int r3 = r3.getId()
            float r4 = java.lang.Float.parseFloat(r4)
            r2.setHorizontalBias(r3, r4)
            goto L30
        L23:
            if (r5 != r0) goto L30
            int r3 = r3.getId()
            float r4 = java.lang.Float.parseFloat(r4)
            r2.setVerticalBias(r3, r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.SetBias(androidx.constraintlayout.widget.ConstraintSet, android.view.View, java.util.HashMap, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void SetDimensions(int r1, androidx.constraintlayout.widget.ConstraintSet r2, android.view.View r3, java.util.HashMap<java.lang.String, java.lang.String> r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 != r0) goto Lb
            java.lang.String r0 = "layout_height"
            goto Ld
        Lb:
            java.lang.String r0 = "layout_width"
        Ld:
            java.lang.Object r4 = r4.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L34
            java.lang.String r0 = "wrap_content"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 != 0) goto L22
            int r1 = GetPxFromDp(r1, r4)
            goto L23
        L22:
            r1 = -2
        L23:
            if (r5 != 0) goto L2d
            int r3 = r3.getId()
            r2.constrainWidth(r3, r1)
            goto L34
        L2d:
            int r3 = r3.getId()
            r2.constrainHeight(r3, r1)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.SetDimensions(int, androidx.constraintlayout.widget.ConstraintSet, android.view.View, java.util.HashMap, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void SetAbsolutePositions(int r2, androidx.constraintlayout.widget.ConstraintSet r3, android.view.View r4, java.util.HashMap<java.lang.String, java.lang.String> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "layout_editor_absoluteX"
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L1a
            int r1 = r4.getId()
            int r0 = GetPxFromDp(r2, r0)
            r3.setEditorAbsoluteX(r1, r0)
        L1a:
            java.lang.String r0 = "layout_editor_absoluteY"
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L2f
            int r4 = r4.getId()
            int r2 = GetPxFromDp(r2, r5)
            r3.setEditorAbsoluteY(r4, r2)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.SetAbsolutePositions(int, androidx.constraintlayout.widget.ConstraintSet, android.view.View, java.util.HashMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getAnimationPath(java.lang.Object r2, float[] r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto Ld
            r2 = -1
            return r2
        Ld:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r0 = r0.mFrameArrayList
            java.lang.Object r2 = r0.get(r2)
            androidx.constraintlayout.motion.widget.MotionController r2 = (androidx.constraintlayout.motion.widget.MotionController) r2
            if (r2 != 0) goto L1b
            r2 = 0
            return r2
        L1b:
            r2.buildPath(r3, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getAnimationPath(java.lang.Object, float[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getAnimationRectangles(java.lang.Object r3, float[] r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto Lc
            return
        Lc:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            int r0 = r0.getDuration()
            int r0 = r0 / 16
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r1 = r1.mFrameArrayList
            java.lang.Object r3 = r1.get(r3)
            androidx.constraintlayout.motion.widget.MotionController r3 = (androidx.constraintlayout.motion.widget.MotionController) r3
            if (r3 != 0) goto L23
            return
        L23:
            r3.buildRectangles(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getAnimationRectangles(java.lang.Object, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getAnimationKeyFrames(java.lang.Object r3, float[] r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto Ld
            r3 = -1
            return r3
        Ld:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            int r0 = r0.getDuration()
            int r0 = r0 / 16
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r1 = r1.mFrameArrayList
            java.lang.Object r3 = r1.get(r3)
            androidx.constraintlayout.motion.widget.MotionController r3 = (androidx.constraintlayout.motion.widget.MotionController) r3
            if (r3 != 0) goto L25
            r3 = 0
            return r3
        L25:
            r1 = 0
            r3.buildKeyFrames(r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getAnimationKeyFrames(java.lang.Object, float[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public void setToolPosition(float r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto L11
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r1 = r2.mSceneCache
            r0.mScene = r1
        L11:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            r0.setProgress(r3)
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r0 = 1
            r3.evaluate(r0)
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.requestLayout()
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setToolPosition(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setState(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            java.lang.String r3 = "motion_base"
        L9:
            java.lang.String r0 = r2.mLastStartState
            if (r0 != r3) goto Le
            return
        Le:
            r2.mLastStartState = r3
            r0 = 0
            r2.mLastEndState = r0
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto L1f
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r1 = r2.mSceneCache
            r0.mScene = r1
        L1f:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            int r3 = r0.lookUpConstraintId(r3)
            r2.mLastStartStateId = r3
            if (r3 == 0) goto L52
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            int r0 = r0.getStartState()
            if (r3 != r0) goto L38
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r0 = 0
            r3.setProgress(r0)
            goto L52
        L38:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            int r0 = r0.getEndState()
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r3 != r0) goto L48
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.setProgress(r1)
            goto L52
        L48:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            r0.transitionToState(r3)
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.setProgress(r1)
        L52:
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setState(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getStartState() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            int r0 = r0.getStartState()
            int r1 = r2.mLastStartStateId
            if (r1 != r0) goto L12
            java.lang.String r0 = r2.mLastStartState
            return r0
        L12:
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            java.lang.String r1 = r1.getConstraintSetNames(r0)
            if (r1 == 0) goto L1e
            r2.mLastStartState = r1
            r2.mLastStartStateId = r0
        L1e:
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            java.lang.String r0 = r1.getConstraintSetNames(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getStartState():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getEndState() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            int r0 = r0.getEndState()
            int r1 = r2.mLastEndStateId
            if (r1 != r0) goto L12
            java.lang.String r0 = r2.mLastEndState
            return r0
        L12:
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            java.lang.String r1 = r1.getConstraintSetNames(r0)
            if (r1 == 0) goto L1e
            r2.mLastEndState = r1
            r2.mLastEndStateId = r0
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getEndState():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getProgress() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            float r0 = r0.getProgress()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getProgress():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getState() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.mLastStartState
            if (r0 == 0) goto L25
            java.lang.String r0 = r2.mLastEndState
            if (r0 == 0) goto L25
            float r0 = r2.getProgress()
            r1 = 1008981770(0x3c23d70a, float:0.01)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L1b
            java.lang.String r0 = r2.mLastStartState
            return r0
        L1b:
            r1 = 1065185444(0x3f7d70a4, float:0.99)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L25
            java.lang.String r0 = r2.mLastEndState
            return r0
        L25:
            java.lang.String r0 = r2.mLastStartState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getState():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isInTransition() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.mLastStartState
            if (r0 == 0) goto Lf
            java.lang.String r0 = r1.mLastEndState
            if (r0 == 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.isInTransition():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransition(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r3.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto L11
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r3.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r1 = r3.mSceneCache
            r0.mScene = r1
        L11:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r3.mMotionLayout
            int r0 = r0.lookUpConstraintId(r4)
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r3.mMotionLayout
            int r1 = r1.lookUpConstraintId(r5)
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r3.mMotionLayout
            r2.setTransition(r0, r1)
            r3.mLastStartStateId = r0
            r3.mLastEndStateId = r1
            r3.mLastStartState = r4
            r3.mLastEndState = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setTransition(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disableAutoTransition(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            r0.disableAutoTransition(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.disableAutoTransition(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public long getTransitionTimeMs() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            long r0 = r0.getTransitionTimeMs()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getTransitionTimeMs():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getKeyFramePositions(java.lang.Object r2, int[] r3, float[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r0 = r0.mFrameArrayList
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r2 = r0.get(r2)
            androidx.constraintlayout.motion.widget.MotionController r2 = (androidx.constraintlayout.motion.widget.MotionController) r2
            if (r2 != 0) goto L15
            r2 = 0
            return r2
        L15:
            int r2 = r2.getKeyFramePositions(r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getKeyFramePositions(java.lang.Object, int[], float[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getKeyFrameInfo(java.lang.Object r2, int r3, int[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r0 = r0.mFrameArrayList
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r2 = r0.get(r2)
            androidx.constraintlayout.motion.widget.MotionController r2 = (androidx.constraintlayout.motion.widget.MotionController) r2
            if (r2 != 0) goto L15
            r2 = 0
            return r2
        L15:
            int r2 = r2.getKeyFrameInfo(r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getKeyFrameInfo(java.lang.Object, int, int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public float getKeyFramePosition(java.lang.Object r3, int r4, float r5, float r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof android.view.View
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r0 = r0.mFrameArrayList
            android.view.View r3 = (android.view.View) r3
            java.lang.Object r3 = r0.get(r3)
            androidx.constraintlayout.motion.widget.MotionController r3 = (androidx.constraintlayout.motion.widget.MotionController) r3
            if (r3 != 0) goto L1a
            return r1
        L1a:
            float r3 = r3.getKeyFrameParameter(r4, r5, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getKeyFramePosition(java.lang.Object, int, float, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public void setKeyFrame(java.lang.Object r2, int r3, java.lang.String r4, java.lang.Object r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 == 0) goto L2c
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            android.view.View r2 = (android.view.View) r2
            r0.setKeyframe(r2, r3, r4, r5)
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            float r3 = (float) r3
            r4 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r4
            r2.mTransitionGoalPosition = r3
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            r3 = 0
            r2.mTransitionLastPosition = r3
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            r2.rebuildScene()
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            r3 = 1
            r2.evaluate(r3)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setKeyFrame(java.lang.Object, int, java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public boolean setKeyFramePosition(java.lang.Object r3, int r4, int r5, float r6, float r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r4 = r3 instanceof android.view.View
            r5 = 0
            if (r4 != 0) goto Lb
            return r5
        Lb:
            androidx.constraintlayout.motion.widget.MotionLayout r4 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r4 = r4.mScene
            if (r4 == 0) goto L66
            androidx.constraintlayout.motion.widget.MotionLayout r4 = r2.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r4 = r4.mFrameArrayList
            java.lang.Object r4 = r4.get(r3)
            androidx.constraintlayout.motion.widget.MotionController r4 = (androidx.constraintlayout.motion.widget.MotionController) r4
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            float r0 = r0.mTransitionPosition
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r1
            int r0 = (int) r0
            if (r4 == 0) goto L66
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r1 = r1.mScene
            android.view.View r3 = (android.view.View) r3
            boolean r1 = r1.hasKeyFramePosition(r3, r0)
            if (r1 == 0) goto L66
            r5 = 2
            float r5 = r4.getKeyFrameParameter(r5, r6, r7)
            r1 = 5
            float r4 = r4.getKeyFrameParameter(r1, r6, r7)
            androidx.constraintlayout.motion.widget.MotionLayout r6 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r6 = r6.mScene
            java.lang.String r7 = "motion:percentX"
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r6.setKeyframe(r3, r0, r7, r5)
            androidx.constraintlayout.motion.widget.MotionLayout r5 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r5 = r5.mScene
            java.lang.String r6 = "motion:percentY"
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r5.setKeyframe(r3, r0, r6, r4)
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.rebuildScene()
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r4 = 1
            r3.evaluate(r4)
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            r3.invalidate()
            return r4
        L66:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setKeyFramePosition(java.lang.Object, int, int, float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setViewDebug(java.lang.Object r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof android.view.View
            if (r0 != 0) goto La
            return
        La:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r0 = r0.mFrameArrayList
            java.lang.Object r2 = r0.get(r2)
            androidx.constraintlayout.motion.widget.MotionController r2 = (androidx.constraintlayout.motion.widget.MotionController) r2
            if (r2 == 0) goto L1e
            r2.setDrawPath(r3)
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            r2.invalidate()
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setViewDebug(java.lang.Object, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public int designAccess(int r2, java.lang.String r3, java.lang.Object r4, float[] r5, int r6, float[] r7, int r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r4 = (android.view.View) r4
            r5 = -1
            r6 = 0
            if (r2 == 0) goto L21
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto L12
            return r5
        L12:
            if (r4 == 0) goto L20
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r1.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r0 = r0.mFrameArrayList
            java.lang.Object r4 = r0.get(r4)
            androidx.constraintlayout.motion.widget.MotionController r4 = (androidx.constraintlayout.motion.widget.MotionController) r4
            if (r4 != 0) goto L22
        L20:
            return r5
        L21:
            r4 = r6
        L22:
            r0 = 1
            if (r2 == 0) goto L59
            if (r2 == r0) goto L4b
            r0 = 2
            if (r2 == r0) goto L3d
            r6 = 3
            if (r2 == r6) goto L2e
            return r5
        L2e:
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r2 = r2.mScene
            int r2 = r2.getDuration()
            int r2 = r2 / 16
            int r2 = r4.getAttributeValues(r3, r7, r8)
            return r2
        L3d:
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r2 = r2.mScene
            int r2 = r2.getDuration()
            int r2 = r2 / 16
            r4.buildKeyFrames(r7, r6)
            return r2
        L4b:
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r2 = r2.mScene
            int r2 = r2.getDuration()
            int r2 = r2 / 16
            r4.buildPath(r7, r2)
            return r2
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.designAccess(int, java.lang.String, java.lang.Object, float[], int, float[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Object getKeyframe(int r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto Ld
            r3 = 0
            return r3
        Ld:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            android.content.Context r1 = r1.getContext()
            androidx.constraintlayout.motion.widget.Key r3 = r0.getKeyFrame(r1, r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getKeyframe(int, int, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public java.lang.Object getKeyframeAtLocation(java.lang.Object r3, float r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r3 = (android.view.View) r3
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto L13
            r3 = -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L13:
            r0 = 0
            if (r3 == 0) goto L36
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r1 = r1.mFrameArrayList
            java.lang.Object r1 = r1.get(r3)
            androidx.constraintlayout.motion.widget.MotionController r1 = (androidx.constraintlayout.motion.widget.MotionController) r1
            if (r1 != 0) goto L23
            return r0
        L23:
            android.view.ViewParent r3 = r3.getParent()
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            int r0 = r3.getWidth()
            int r3 = r3.getHeight()
            androidx.constraintlayout.motion.widget.KeyPositionBase r3 = r1.getPositionKeyframe(r0, r3, r4, r5)
            return r3
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getKeyframeAtLocation(java.lang.Object, float, float):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public java.lang.Boolean getPositionKeyframe(java.lang.Object r9, java.lang.Object r10, float r11, float r12, java.lang.String[] r13, float[] r14) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r9 instanceof androidx.constraintlayout.motion.widget.KeyPositionBase
            if (r0 == 0) goto L30
            r3 = r9
            androidx.constraintlayout.motion.widget.KeyPositionBase r3 = (androidx.constraintlayout.motion.widget.KeyPositionBase) r3
            androidx.constraintlayout.motion.widget.MotionLayout r9 = r8.mMotionLayout
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r9 = r9.mFrameArrayList
            r2 = r10
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r9 = r9.get(r2)
            r1 = r9
            androidx.constraintlayout.motion.widget.MotionController r1 = (androidx.constraintlayout.motion.widget.MotionController) r1
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r1.positionKeyframe(r2, r3, r4, r5, r6, r7)
            androidx.constraintlayout.motion.widget.MotionLayout r9 = r8.mMotionLayout
            r9.rebuildScene()
            androidx.constraintlayout.motion.widget.MotionLayout r9 = r8.mMotionLayout
            r10 = 1
            r9.mInTransition = r10
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r10)
            return r9
        L30:
            r9 = 0
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getPositionKeyframe(java.lang.Object, java.lang.Object, float, float, java.lang.String[], float[]):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Object getKeyframe(java.lang.Object r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto Ld
            r3 = 0
            return r3
        Ld:
            android.view.View r3 = (android.view.View) r3
            int r3 = r3.getId()
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r2.mMotionLayout
            android.content.Context r1 = r1.getContext()
            androidx.constraintlayout.motion.widget.Key r3 = r0.getKeyFrame(r1, r4, r3, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.getKeyframe(java.lang.Object, int, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setKeyframe(java.lang.Object r2, java.lang.String r3, java.lang.Object r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof androidx.constraintlayout.motion.widget.Key
            if (r0 == 0) goto L18
            androidx.constraintlayout.motion.widget.Key r2 = (androidx.constraintlayout.motion.widget.Key) r2
            r2.setValue(r3, r4)
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            r2.rebuildScene()
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            r3 = 1
            r2.mInTransition = r3
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setKeyframe(java.lang.Object, java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public void setAttributes(int r10, java.lang.String r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r12 = (android.view.View) r12
            java.util.HashMap r13 = (java.util.HashMap) r13
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r9.mMotionLayout
            int r11 = r0.lookUpConstraintId(r11)
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r9.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            androidx.constraintlayout.widget.ConstraintSet r6 = r0.getConstraintSet(r11)
            if (r6 != 0) goto L1a
            return
        L1a:
            int r0 = r12.getId()
            r6.clear(r0)
            r7 = 0
            SetDimensions(r10, r6, r12, r13, r7)
            r8 = 1
            SetDimensions(r10, r6, r12, r13, r8)
            r4 = 6
            r5 = 6
            r0 = r10
            r1 = r6
            r2 = r12
            r3 = r13
            Connect(r0, r1, r2, r3, r4, r5)
            r5 = 7
            Connect(r0, r1, r2, r3, r4, r5)
            r4 = 7
            Connect(r0, r1, r2, r3, r4, r5)
            r5 = 6
            Connect(r0, r1, r2, r3, r4, r5)
            r4 = 1
            r5 = 1
            Connect(r0, r1, r2, r3, r4, r5)
            r5 = 2
            Connect(r0, r1, r2, r3, r4, r5)
            r4 = 2
            Connect(r0, r1, r2, r3, r4, r5)
            r5 = 1
            Connect(r0, r1, r2, r3, r4, r5)
            r4 = 3
            r5 = 3
            Connect(r0, r1, r2, r3, r4, r5)
            r5 = 4
            Connect(r0, r1, r2, r3, r4, r5)
            r4 = 4
            r5 = 3
            Connect(r0, r1, r2, r3, r4, r5)
            r5 = 4
            Connect(r0, r1, r2, r3, r4, r5)
            r4 = 5
            r5 = 5
            Connect(r0, r1, r2, r3, r4, r5)
            SetBias(r6, r12, r13, r7)
            SetBias(r6, r12, r13, r8)
            SetAbsolutePositions(r10, r6, r12, r13)
            androidx.constraintlayout.motion.widget.MotionLayout r10 = r9.mMotionLayout
            r10.updateState(r11, r6)
            androidx.constraintlayout.motion.widget.MotionLayout r10 = r9.mMotionLayout
            r10.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.setAttributes(int, java.lang.String, java.lang.Object, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void dumpConstraintSet(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r4.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene
            if (r0 != 0) goto L11
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r4.mMotionLayout
            androidx.constraintlayout.motion.widget.MotionScene r1 = r4.mSceneCache
            r0.mScene = r1
        L11:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r4.mMotionLayout
            int r0 = r0.lookUpConstraintId(r5)
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " dumping  "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " ("
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r2 = ")"
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            r1.println(r5)
            androidx.constraintlayout.motion.widget.MotionLayout r5 = r4.mMotionLayout     // Catch: java.lang.Exception -> L4e
            androidx.constraintlayout.motion.widget.MotionScene r5 = r5.mScene     // Catch: java.lang.Exception -> L4e
            androidx.constraintlayout.widget.ConstraintSet r5 = r5.getConstraintSet(r0)     // Catch: java.lang.Exception -> L4e
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r4.mMotionLayout     // Catch: java.lang.Exception -> L4e
            androidx.constraintlayout.motion.widget.MotionScene r0 = r0.mScene     // Catch: java.lang.Exception -> L4e
            r1 = 0
            int[] r1 = new int[r1]     // Catch: java.lang.Exception -> L4e
            r5.dump(r0, r1)     // Catch: java.lang.Exception -> L4e
            goto L52
        L4e:
            r5 = move-exception
            r5.printStackTrace()
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.dumpConstraintSet(java.lang.String):void");
    }
}
