package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class ChangeImageTransform extends Transition {
    private static final Property<ImageView, Matrix> ANIMATED_TRANSFORM_PROPERTY;
    private static final TypeEvaluator<Matrix> NULL_MATRIX_EVALUATOR;
    private static final String PROPNAME_BOUNDS = "android:changeImageTransform:bounds";
    private static final String PROPNAME_MATRIX = "android:changeImageTransform:matrix";
    private static final String[] sTransitionProperties;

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
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "android:changeImageTransform:matrix"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "android:changeImageTransform:bounds"
            r0[r1] = r2
            androidx.transition.ChangeImageTransform.sTransitionProperties = r0
            androidx.transition.ChangeImageTransform$1 r0 = new androidx.transition.ChangeImageTransform$1
            r0.<init>()
            androidx.transition.ChangeImageTransform.NULL_MATRIX_EVALUATOR = r0
            androidx.transition.ChangeImageTransform$2 r0 = new androidx.transition.ChangeImageTransform$2
            java.lang.Class<android.graphics.Matrix> r1 = android.graphics.Matrix.class
            java.lang.String r2 = "animatedTransform"
            r0.<init>(r1, r2)
            androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ChangeImageTransform() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ChangeImageTransform(android.content.Context r2, android.util.AttributeSet r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void captureValues(androidx.transition.TransitionValues r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r7.view
            boolean r1 = r0 instanceof android.widget.ImageView
            if (r1 == 0) goto L41
            int r1 = r0.getVisibility()
            if (r1 == 0) goto L12
            goto L41
        L12:
            r1 = r0
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            android.graphics.drawable.Drawable r2 = r1.getDrawable()
            if (r2 != 0) goto L1c
            return
        L1c:
            java.util.Map<java.lang.String, java.lang.Object> r7 = r7.values
            int r2 = r0.getLeft()
            int r3 = r0.getTop()
            int r4 = r0.getRight()
            int r0 = r0.getBottom()
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>(r2, r3, r4, r0)
            java.lang.String r0 = "android:changeImageTransform:bounds"
            r7.put(r0, r5)
            java.lang.String r0 = "android:changeImageTransform:matrix"
            android.graphics.Matrix r1 = copyImageMatrix(r1)
            r7.put(r0, r1)
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.captureValues(androidx.transition.TransitionValues):void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.captureStartValues(androidx.transition.TransitionValues):void");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.captureEndValues(androidx.transition.TransitionValues):void");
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
            java.lang.String[] r0 = androidx.transition.ChangeImageTransform.sTransitionProperties
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.getTransitionProperties():java.lang.String[]");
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
    public android.animation.Animator createAnimator(android.view.ViewGroup r5, androidx.transition.TransitionValues r6, androidx.transition.TransitionValues r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            if (r6 == 0) goto L78
            if (r7 != 0) goto Lc
            goto L78
        Lc:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.values
            java.lang.String r1 = "android:changeImageTransform:bounds"
            java.lang.Object r0 = r0.get(r1)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.values
            java.lang.Object r1 = r2.get(r1)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            if (r0 == 0) goto L78
            if (r1 != 0) goto L23
            goto L78
        L23:
            java.util.Map<java.lang.String, java.lang.Object> r6 = r6.values
            java.lang.String r2 = "android:changeImageTransform:matrix"
            java.lang.Object r6 = r6.get(r2)
            android.graphics.Matrix r6 = (android.graphics.Matrix) r6
            java.util.Map<java.lang.String, java.lang.Object> r3 = r7.values
            java.lang.Object r2 = r3.get(r2)
            android.graphics.Matrix r2 = (android.graphics.Matrix) r2
            if (r6 != 0) goto L39
            if (r2 == 0) goto L41
        L39:
            if (r6 == 0) goto L43
            boolean r3 = r6.equals(r2)
            if (r3 == 0) goto L43
        L41:
            r3 = 1
            goto L44
        L43:
            r3 = 0
        L44:
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4d
            if (r3 == 0) goto L4d
            return r5
        L4d:
            android.view.View r5 = r7.view
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            android.graphics.drawable.Drawable r7 = r5.getDrawable()
            int r0 = r7.getIntrinsicWidth()
            int r7 = r7.getIntrinsicHeight()
            if (r0 <= 0) goto L74
            if (r7 > 0) goto L62
            goto L74
        L62:
            if (r6 != 0) goto L66
            android.graphics.Matrix r6 = androidx.transition.MatrixUtils.IDENTITY_MATRIX
        L66:
            if (r2 != 0) goto L6a
            android.graphics.Matrix r2 = androidx.transition.MatrixUtils.IDENTITY_MATRIX
        L6a:
            android.util.Property<android.widget.ImageView, android.graphics.Matrix> r7 = androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY
            r7.set(r5, r6)
            android.animation.ObjectAnimator r5 = r4.createMatrixAnimator(r5, r6, r2)
            goto L78
        L74:
            android.animation.ObjectAnimator r5 = r4.createNullAnimator(r5)
        L78:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.createAnimator(android.view.ViewGroup, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.animation.ObjectAnimator createNullAnimator(android.widget.ImageView r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.Property<android.widget.ImageView, android.graphics.Matrix> r0 = androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY
            android.animation.TypeEvaluator<android.graphics.Matrix> r1 = androidx.transition.ChangeImageTransform.NULL_MATRIX_EVALUATOR
            r2 = 2
            android.graphics.Matrix[] r2 = new android.graphics.Matrix[r2]
            r3 = 0
            android.graphics.Matrix r4 = androidx.transition.MatrixUtils.IDENTITY_MATRIX
            r2[r3] = r4
            r3 = 1
            android.graphics.Matrix r4 = androidx.transition.MatrixUtils.IDENTITY_MATRIX
            r2[r3] = r4
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofObject(r6, r0, r1, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.createNullAnimator(android.widget.ImageView):android.animation.ObjectAnimator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.animation.ObjectAnimator createMatrixAnimator(android.widget.ImageView r5, android.graphics.Matrix r6, android.graphics.Matrix r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.Property<android.widget.ImageView, android.graphics.Matrix> r0 = androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY
            androidx.transition.TransitionUtils$MatrixEvaluator r1 = new androidx.transition.TransitionUtils$MatrixEvaluator
            r1.<init>()
            r2 = 2
            android.graphics.Matrix[] r2 = new android.graphics.Matrix[r2]
            r3 = 0
            r2[r3] = r6
            r6 = 1
            r2[r6] = r7
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofObject(r5, r0, r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.createMatrixAnimator(android.widget.ImageView, android.graphics.Matrix, android.graphics.Matrix):android.animation.ObjectAnimator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Matrix copyImageMatrix(android.widget.ImageView r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r2.getDrawable()
            int r1 = r0.getIntrinsicWidth()
            if (r1 <= 0) goto L32
            int r0 = r0.getIntrinsicHeight()
            if (r0 <= 0) goto L32
            int[] r0 = androidx.transition.ChangeImageTransform.AnonymousClass3.$SwitchMap$android$widget$ImageView$ScaleType
            android.widget.ImageView$ScaleType r1 = r2.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L2d
            r1 = 2
            if (r0 == r1) goto L28
            goto L32
        L28:
            android.graphics.Matrix r2 = centerCropMatrix(r2)
            return r2
        L2d:
            android.graphics.Matrix r2 = fitXYMatrix(r2)
            return r2
        L32:
            android.graphics.Matrix r0 = new android.graphics.Matrix
            android.graphics.Matrix r2 = r2.getImageMatrix()
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.copyImageMatrix(android.widget.ImageView):android.graphics.Matrix");
    }

    /* JADX INFO: renamed from: androidx.transition.ChangeImageTransform$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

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
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.transition.ChangeImageTransform.AnonymousClass3.$SwitchMap$android$widget$ImageView$ScaleType = r0
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = androidx.transition.ChangeImageTransform.AnonymousClass3.$SwitchMap$android$widget$ImageView$ScaleType     // Catch: java.lang.NoSuchFieldError -> L22
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.AnonymousClass3.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Matrix fitXYMatrix(android.widget.ImageView r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r4.getDrawable()
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            int r2 = r4.getWidth()
            float r2 = (float) r2
            int r3 = r0.getIntrinsicWidth()
            float r3 = (float) r3
            float r2 = r2 / r3
            int r4 = r4.getHeight()
            float r4 = (float) r4
            int r0 = r0.getIntrinsicHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            r1.postScale(r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.fitXYMatrix(android.widget.ImageView):android.graphics.Matrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Matrix centerCropMatrix(android.widget.ImageView r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r5.getDrawable()
            int r1 = r0.getIntrinsicWidth()
            int r2 = r5.getWidth()
            float r2 = (float) r2
            float r1 = (float) r1
            float r3 = r2 / r1
            int r0 = r0.getIntrinsicHeight()
            int r5 = r5.getHeight()
            float r5 = (float) r5
            float r0 = (float) r0
            float r4 = r5 / r0
            float r3 = java.lang.Math.max(r3, r4)
            float r1 = r1 * r3
            float r0 = r0 * r3
            float r2 = r2 - r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r1
            int r2 = java.lang.Math.round(r2)
            float r5 = r5 - r0
            float r5 = r5 / r1
            int r5 = java.lang.Math.round(r5)
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r0.postScale(r3, r3)
            float r1 = (float) r2
            float r5 = (float) r5
            r0.postTranslate(r1, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeImageTransform.centerCropMatrix(android.widget.ImageView):android.graphics.Matrix");
    }
}
