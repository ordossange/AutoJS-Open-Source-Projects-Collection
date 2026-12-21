package androidx.transition;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ChangeTransform extends Transition {
    private static final Property<PathAnimatorMatrix, float[]> NON_TRANSLATIONS_PROPERTY;
    private static final String PROPNAME_INTERMEDIATE_MATRIX = "android:changeTransform:intermediateMatrix";
    private static final String PROPNAME_INTERMEDIATE_PARENT_MATRIX = "android:changeTransform:intermediateParentMatrix";
    private static final String PROPNAME_MATRIX = "android:changeTransform:matrix";
    private static final String PROPNAME_PARENT = "android:changeTransform:parent";
    private static final String PROPNAME_PARENT_MATRIX = "android:changeTransform:parentMatrix";
    private static final String PROPNAME_TRANSFORMS = "android:changeTransform:transforms";
    private static final boolean SUPPORTS_VIEW_REMOVAL_SUPPRESSION;
    private static final Property<PathAnimatorMatrix, PointF> TRANSLATIONS_PROPERTY;
    private static final String[] sTransitionProperties;
    private boolean mReparent;
    private Matrix mTempMatrix;
    boolean mUseOverlay;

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
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "android:changeTransform:matrix"
            r0[r1] = r2
            java.lang.String r1 = "android:changeTransform:transforms"
            r2 = 1
            r0[r2] = r1
            r1 = 2
            java.lang.String r3 = "android:changeTransform:parentMatrix"
            r0[r1] = r3
            androidx.transition.ChangeTransform.sTransitionProperties = r0
            androidx.transition.ChangeTransform$1 r0 = new androidx.transition.ChangeTransform$1
            java.lang.Class<float[]> r1 = float[].class
            java.lang.String r3 = "nonTranslations"
            r0.<init>(r1, r3)
            androidx.transition.ChangeTransform.NON_TRANSLATIONS_PROPERTY = r0
            androidx.transition.ChangeTransform$2 r0 = new androidx.transition.ChangeTransform$2
            java.lang.Class<android.graphics.PointF> r1 = android.graphics.PointF.class
            java.lang.String r3 = "translations"
            r0.<init>(r1, r3)
            androidx.transition.ChangeTransform.TRANSLATIONS_PROPERTY = r0
            androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ChangeTransform() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1
            r1.mUseOverlay = r0
            r1.mReparent = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.mTempMatrix = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ChangeTransform(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5)
            r0 = 1
            r3.mUseOverlay = r0
            r3.mReparent = r0
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r3.mTempMatrix = r1
            int[] r1 = androidx.transition.Styleable.CHANGE_TRANSFORM
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            org.xmlpull.v1.XmlPullParser r5 = (org.xmlpull.v1.XmlPullParser) r5
            java.lang.String r1 = "reparentWithOverlay"
            boolean r1 = androidx.core.content.res.TypedArrayUtils.getNamedBoolean(r4, r5, r1, r0, r0)
            r3.mUseOverlay = r1
            java.lang.String r1 = "reparent"
            r2 = 0
            boolean r5 = androidx.core.content.res.TypedArrayUtils.getNamedBoolean(r4, r5, r1, r2, r0)
            r3.mReparent = r5
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean getReparentWithOverlay() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mUseOverlay
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.getReparentWithOverlay():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setReparentWithOverlay(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mUseOverlay = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.setReparentWithOverlay(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean getReparent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mReparent
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.getReparent():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setReparent(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mReparent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.setReparent(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public java.lang.String[] getTransitionProperties() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = androidx.transition.ChangeTransform.sTransitionProperties
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.getTransitionProperties():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void captureValues(androidx.transition.TransitionValues r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r5.view
            int r1 = r0.getVisibility()
            r2 = 8
            if (r1 != r2) goto L10
            return
        L10:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.values
            java.lang.String r2 = "android:changeTransform:parent"
            android.view.ViewParent r3 = r0.getParent()
            r1.put(r2, r3)
            androidx.transition.ChangeTransform$Transforms r1 = new androidx.transition.ChangeTransform$Transforms
            r1.<init>(r0)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.values
            java.lang.String r3 = "android:changeTransform:transforms"
            r2.put(r3, r1)
            android.graphics.Matrix r1 = r0.getMatrix()
            if (r1 == 0) goto L3a
            boolean r2 = r1.isIdentity()
            if (r2 == 0) goto L34
            goto L3a
        L34:
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>(r1)
            goto L3b
        L3a:
            r2 = 0
        L3b:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.values
            java.lang.String r3 = "android:changeTransform:matrix"
            r1.put(r3, r2)
            boolean r1 = r4.mReparent
            if (r1 == 0) goto L84
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            android.view.ViewParent r2 = r0.getParent()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            androidx.transition.ViewUtils.transformMatrixToGlobal(r2, r1)
            int r3 = r2.getScrollX()
            int r3 = -r3
            float r3 = (float) r3
            int r2 = r2.getScrollY()
            int r2 = -r2
            float r2 = (float) r2
            r1.preTranslate(r3, r2)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.values
            java.lang.String r3 = "android:changeTransform:parentMatrix"
            r2.put(r3, r1)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.values
            int r2 = androidx.transition.R.id.transition_transform
            java.lang.Object r2 = r0.getTag(r2)
            java.lang.String r3 = "android:changeTransform:intermediateMatrix"
            r1.put(r3, r2)
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.values
            int r1 = androidx.transition.R.id.parent_matrix
            java.lang.Object r0 = r0.getTag(r1)
            java.lang.String r1 = "android:changeTransform:intermediateParentMatrix"
            r5.put(r1, r0)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.captureValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void captureStartValues(androidx.transition.TransitionValues r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.captureValues(r2)
            boolean r0 = androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION
            if (r0 != 0) goto L19
            android.view.View r0 = r2.view
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r2 = r2.view
            r0.startViewTransition(r2)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.captureStartValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void captureEndValues(androidx.transition.TransitionValues r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.captureValues(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.captureEndValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public android.animation.Animator createAnimator(android.view.ViewGroup r6, androidx.transition.TransitionValues r7, androidx.transition.TransitionValues r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 == 0) goto L7e
            if (r8 == 0) goto L7e
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.values
            java.lang.String r1 = "android:changeTransform:parent"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L7e
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.values
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L1c
            goto L7e
        L1c:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.values
            java.lang.Object r0 = r0.get(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.values
            java.lang.Object r1 = r2.get(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            boolean r2 = r5.mReparent
            if (r2 == 0) goto L38
            boolean r1 = r5.parentsMatch(r0, r1)
            if (r1 != 0) goto L38
            r1 = 1
            goto L39
        L38:
            r1 = 0
        L39:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.values
            java.lang.String r3 = "android:changeTransform:intermediateMatrix"
            java.lang.Object r2 = r2.get(r3)
            android.graphics.Matrix r2 = (android.graphics.Matrix) r2
            if (r2 == 0) goto L4c
            java.util.Map<java.lang.String, java.lang.Object> r3 = r7.values
            java.lang.String r4 = "android:changeTransform:matrix"
            r3.put(r4, r2)
        L4c:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.values
            java.lang.String r3 = "android:changeTransform:intermediateParentMatrix"
            java.lang.Object r2 = r2.get(r3)
            android.graphics.Matrix r2 = (android.graphics.Matrix) r2
            if (r2 == 0) goto L5f
            java.util.Map<java.lang.String, java.lang.Object> r3 = r7.values
            java.lang.String r4 = "android:changeTransform:parentMatrix"
            r3.put(r4, r2)
        L5f:
            if (r1 == 0) goto L64
            r5.setMatricesForParent(r7, r8)
        L64:
            android.animation.ObjectAnimator r2 = r5.createTransformAnimator(r7, r8, r1)
            if (r1 == 0) goto L74
            if (r2 == 0) goto L74
            boolean r1 = r5.mUseOverlay
            if (r1 == 0) goto L74
            r5.createGhostView(r6, r7, r8)
            goto L7d
        L74:
            boolean r6 = androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION
            if (r6 != 0) goto L7d
            android.view.View r6 = r7.view
            r0.endViewTransition(r6)
        L7d:
            return r2
        L7e:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.createAnimator(android.view.ViewGroup, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.animation.ObjectAnimator createTransformAnimator(androidx.transition.TransitionValues r11, androidx.transition.TransitionValues r12, boolean r13) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r11 = r11.values
            java.lang.String r0 = "android:changeTransform:matrix"
            java.lang.Object r11 = r11.get(r0)
            android.graphics.Matrix r11 = (android.graphics.Matrix) r11
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12.values
            java.lang.Object r0 = r1.get(r0)
            android.graphics.Matrix r0 = (android.graphics.Matrix) r0
            if (r11 != 0) goto L1b
            android.graphics.Matrix r11 = androidx.transition.MatrixUtils.IDENTITY_MATRIX
        L1b:
            if (r0 != 0) goto L1f
            android.graphics.Matrix r0 = androidx.transition.MatrixUtils.IDENTITY_MATRIX
        L1f:
            r4 = r0
            boolean r0 = r11.equals(r4)
            if (r0 == 0) goto L28
            r11 = 0
            return r11
        L28:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r12.values
            java.lang.String r1 = "android:changeTransform:transforms"
            java.lang.Object r0 = r0.get(r1)
            r6 = r0
            androidx.transition.ChangeTransform$Transforms r6 = (androidx.transition.ChangeTransform.Transforms) r6
            android.view.View r5 = r12.view
            setIdentityTransforms(r5)
            r12 = 9
            float[] r0 = new float[r12]
            r11.getValues(r0)
            float[] r11 = new float[r12]
            r4.getValues(r11)
            androidx.transition.ChangeTransform$PathAnimatorMatrix r7 = new androidx.transition.ChangeTransform$PathAnimatorMatrix
            r7.<init>(r5, r0)
            android.util.Property<androidx.transition.ChangeTransform$PathAnimatorMatrix, float[]> r1 = androidx.transition.ChangeTransform.NON_TRANSLATIONS_PROPERTY
            androidx.transition.FloatArrayEvaluator r2 = new androidx.transition.FloatArrayEvaluator
            float[] r12 = new float[r12]
            r2.<init>(r12)
            float[][] r12 = new float[][]{r0, r11}
            android.animation.PropertyValuesHolder r12 = android.animation.PropertyValuesHolder.ofObject(r1, r2, r12)
            androidx.transition.PathMotion r1 = r10.getPathMotion()
            r2 = 2
            r3 = r0[r2]
            r8 = 5
            r0 = r0[r8]
            r9 = r11[r2]
            r11 = r11[r8]
            android.graphics.Path r11 = r1.getPath(r3, r0, r9, r11)
            android.util.Property<androidx.transition.ChangeTransform$PathAnimatorMatrix, android.graphics.PointF> r0 = androidx.transition.ChangeTransform.TRANSLATIONS_PROPERTY
            android.animation.PropertyValuesHolder r11 = androidx.transition.PropertyValuesHolderUtils.ofPointF(r0, r11)
            android.animation.PropertyValuesHolder[] r0 = new android.animation.PropertyValuesHolder[r2]
            r1 = 0
            r0[r1] = r12
            r12 = 1
            r0[r12] = r11
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r7, r0)
            androidx.transition.ChangeTransform$3 r12 = new androidx.transition.ChangeTransform$3
            r1 = r12
            r2 = r10
            r3 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r11.addListener(r12)
            androidx.transition.AnimatorUtils.addPauseListener(r11, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.createTransformAnimator(androidx.transition.TransitionValues, androidx.transition.TransitionValues, boolean):android.animation.ObjectAnimator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean parentsMatch(android.view.ViewGroup r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isValidTarget(r4)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1f
            boolean r0 = r3.isValidTarget(r5)
            if (r0 != 0) goto L14
            goto L1f
        L14:
            androidx.transition.TransitionValues r4 = r3.getMatchedTransitionValues(r4, r1)
            if (r4 == 0) goto L24
            android.view.View r4 = r4.view
            if (r5 != r4) goto L22
            goto L23
        L1f:
            if (r4 != r5) goto L22
            goto L23
        L22:
            r1 = r2
        L23:
            r2 = r1
        L24:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.parentsMatch(android.view.ViewGroup, android.view.ViewGroup):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void createGhostView(android.view.ViewGroup r4, androidx.transition.TransitionValues r5, androidx.transition.TransitionValues r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r6.view
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.values
            java.lang.String r2 = "android:changeTransform:parentMatrix"
            java.lang.Object r1 = r1.get(r2)
            android.graphics.Matrix r1 = (android.graphics.Matrix) r1
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>(r1)
            androidx.transition.ViewUtils.transformMatrixToLocal(r4, r2)
            androidx.transition.GhostView r4 = androidx.transition.GhostViewUtils.addGhost(r0, r4, r2)
            if (r4 != 0) goto L20
            return
        L20:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.values
            java.lang.String r2 = "android:changeTransform:parent"
            java.lang.Object r1 = r1.get(r2)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.view.View r2 = r5.view
            r4.reserveEndViewTransition(r1, r2)
            r1 = r3
        L30:
            androidx.transition.TransitionSet r2 = r1.mParent
            if (r2 == 0) goto L37
            androidx.transition.TransitionSet r1 = r1.mParent
            goto L30
        L37:
            androidx.transition.ChangeTransform$GhostListener r2 = new androidx.transition.ChangeTransform$GhostListener
            r2.<init>(r0, r4)
            r1.addListener(r2)
            boolean r4 = androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION
            if (r4 == 0) goto L54
            android.view.View r4 = r5.view
            android.view.View r6 = r6.view
            if (r4 == r6) goto L4f
            android.view.View r4 = r5.view
            r5 = 0
            androidx.transition.ViewUtils.setTransitionAlpha(r4, r5)
        L4f:
            r4 = 1065353216(0x3f800000, float:1.0)
            androidx.transition.ViewUtils.setTransitionAlpha(r0, r4)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.createGhostView(android.view.ViewGroup, androidx.transition.TransitionValues, androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setMatricesForParent(androidx.transition.TransitionValues r5, androidx.transition.TransitionValues r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.values
            java.lang.String r1 = "android:changeTransform:parentMatrix"
            java.lang.Object r0 = r0.get(r1)
            android.graphics.Matrix r0 = (android.graphics.Matrix) r0
            android.view.View r6 = r6.view
            int r2 = androidx.transition.R.id.parent_matrix
            r6.setTag(r2, r0)
            android.graphics.Matrix r6 = r4.mTempMatrix
            r6.reset()
            r0.invert(r6)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.values
            java.lang.String r2 = "android:changeTransform:matrix"
            java.lang.Object r0 = r0.get(r2)
            android.graphics.Matrix r0 = (android.graphics.Matrix) r0
            if (r0 != 0) goto L34
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.values
            r3.put(r2, r0)
        L34:
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.values
            java.lang.Object r5 = r5.get(r1)
            android.graphics.Matrix r5 = (android.graphics.Matrix) r5
            r0.postConcat(r5)
            r0.postConcat(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.setMatricesForParent(androidx.transition.TransitionValues, androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setIdentityTransforms(android.view.View r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = 0
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r0 = r9
            setTransforms(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.setIdentityTransforms(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setTransforms(android.view.View r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setTranslationX(r2)
            r1.setTranslationY(r3)
            androidx.core.view.ViewCompat.setTranslationZ(r1, r4)
            r1.setScaleX(r5)
            r1.setScaleY(r6)
            r1.setRotationX(r7)
            r1.setRotationY(r8)
            r1.setRotation(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.setTransforms(android.view.View, float, float, float, float, float, float, float, float):void");
    }

    private static class Transforms {
        final float mRotationX;
        final float mRotationY;
        final float mRotationZ;
        final float mScaleX;
        final float mScaleY;
        final float mTranslationX;
        final float mTranslationY;
        final float mTranslationZ;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Transforms(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                float r0 = r2.getTranslationX()
                r1.mTranslationX = r0
                float r0 = r2.getTranslationY()
                r1.mTranslationY = r0
                float r0 = androidx.core.view.ViewCompat.getTranslationZ(r2)
                r1.mTranslationZ = r0
                float r0 = r2.getScaleX()
                r1.mScaleX = r0
                float r0 = r2.getScaleY()
                r1.mScaleY = r0
                float r0 = r2.getRotationX()
                r1.mRotationX = r0
                float r0 = r2.getRotationY()
                r1.mRotationY = r0
                float r2 = r2.getRotation()
                r1.mRotationZ = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.Transforms.<init>(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void restore(android.view.View r10) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r1 = r9.mTranslationX
                float r2 = r9.mTranslationY
                float r3 = r9.mTranslationZ
                float r4 = r9.mScaleX
                float r5 = r9.mScaleY
                float r6 = r9.mRotationX
                float r7 = r9.mRotationY
                float r8 = r9.mRotationZ
                r0 = r10
                androidx.transition.ChangeTransform.setTransforms(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.Transforms.restore(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4 instanceof androidx.transition.ChangeTransform.Transforms
                r1 = 0
                if (r0 != 0) goto Lb
                return r1
            Lb:
                androidx.transition.ChangeTransform$Transforms r4 = (androidx.transition.ChangeTransform.Transforms) r4
                float r0 = r4.mTranslationX
                float r2 = r3.mTranslationX
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r0 = r4.mTranslationY
                float r2 = r3.mTranslationY
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r0 = r4.mTranslationZ
                float r2 = r3.mTranslationZ
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r0 = r4.mScaleX
                float r2 = r3.mScaleX
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r0 = r4.mScaleY
                float r2 = r3.mScaleY
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r0 = r4.mRotationX
                float r2 = r3.mRotationX
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r0 = r4.mRotationY
                float r2 = r3.mRotationY
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4e
                float r4 = r4.mRotationZ
                float r0 = r3.mRotationZ
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 != 0) goto L4e
                r1 = 1
            L4e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.Transforms.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r5.mTranslationX
                r1 = 0
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r3 = 0
                if (r2 == 0) goto L12
                int r0 = java.lang.Float.floatToIntBits(r0)
                goto L13
            L12:
                r0 = r3
            L13:
                int r0 = r0 * 31
                float r2 = r5.mTranslationY
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L20
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L21
            L20:
                r2 = r3
            L21:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.mTranslationZ
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L2f
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L30
            L2f:
                r2 = r3
            L30:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.mScaleX
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L3e
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L3f
            L3e:
                r2 = r3
            L3f:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.mScaleY
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L4d
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L4e
            L4d:
                r2 = r3
            L4e:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.mRotationX
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L5c
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L5d
            L5c:
                r2 = r3
            L5d:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.mRotationY
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L6b
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L6c
            L6b:
                r2 = r3
            L6c:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.mRotationZ
                int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r1 == 0) goto L79
                int r3 = java.lang.Float.floatToIntBits(r2)
            L79:
                int r0 = r0 + r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.Transforms.hashCode():int");
        }
    }

    private static class GhostListener extends TransitionListenerAdapter {
        private GhostView mGhostView;
        private View mView;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        GhostListener(android.view.View r2, androidx.transition.GhostView r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mView = r2
                r1.mGhostView = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.GhostListener.<init>(android.view.View, androidx.transition.GhostView):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(androidx.transition.Transition r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.removeListener(r2)
                android.view.View r3 = r2.mView
                androidx.transition.GhostViewUtils.removeGhost(r3)
                android.view.View r3 = r2.mView
                int r0 = androidx.transition.R.id.transition_transform
                r1 = 0
                r3.setTag(r0, r1)
                android.view.View r3 = r2.mView
                int r0 = androidx.transition.R.id.parent_matrix
                r3.setTag(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.GhostListener.onTransitionEnd(androidx.transition.Transition):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionPause(androidx.transition.Transition r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.transition.GhostView r2 = r1.mGhostView
                r0 = 4
                r2.setVisibility(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.GhostListener.onTransitionPause(androidx.transition.Transition):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionResume(androidx.transition.Transition r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.transition.GhostView r2 = r1.mGhostView
                r0 = 0
                r2.setVisibility(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.GhostListener.onTransitionResume(androidx.transition.Transition):void");
        }
    }

    private static class PathAnimatorMatrix {
        private final Matrix mMatrix;
        private float mTranslationX;
        private float mTranslationY;
        private final float[] mValues;
        private final View mView;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PathAnimatorMatrix(android.view.View r2, float[] r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r1.mMatrix = r0
                r1.mView = r2
                java.lang.Object r2 = r3.clone()
                float[] r2 = (float[]) r2
                r1.mValues = r2
                r3 = 2
                r3 = r2[r3]
                r1.mTranslationX = r3
                r3 = 5
                r2 = r2[r3]
                r1.mTranslationY = r2
                r1.setAnimationMatrix()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.PathAnimatorMatrix.<init>(android.view.View, float[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setValues(float[] r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float[] r0 = r3.mValues
                int r1 = r4.length
                r2 = 0
                java.lang.System.arraycopy(r4, r2, r0, r2, r1)
                r3.setAnimationMatrix()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.PathAnimatorMatrix.setValues(float[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setTranslation(android.graphics.PointF r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r2.x
                r1.mTranslationX = r0
                float r2 = r2.y
                r1.mTranslationY = r2
                r1.setAnimationMatrix()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.PathAnimatorMatrix.setTranslation(android.graphics.PointF):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void setAnimationMatrix() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float[] r0 = r3.mValues
                r1 = 2
                float r2 = r3.mTranslationX
                r0[r1] = r2
                r1 = 5
                float r2 = r3.mTranslationY
                r0[r1] = r2
                android.graphics.Matrix r1 = r3.mMatrix
                r1.setValues(r0)
                android.view.View r0 = r3.mView
                android.graphics.Matrix r1 = r3.mMatrix
                androidx.transition.ViewUtils.setAnimationMatrix(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.PathAnimatorMatrix.setAnimationMatrix():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        android.graphics.Matrix getMatrix() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Matrix r0 = r1.mMatrix
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.PathAnimatorMatrix.getMatrix():android.graphics.Matrix");
        }
    }
}
