package androidx.transition;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class Explode extends Visibility {
    private static final String PROPNAME_SCREEN_BOUNDS = "android:explode:screenBounds";
    private static final TimeInterpolator sAccelerate;
    private static final TimeInterpolator sDecelerate;
    private int[] mTempLoc;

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
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            androidx.transition.Explode.sDecelerate = r0
            android.view.animation.AccelerateInterpolator r0 = new android.view.animation.AccelerateInterpolator
            r0.<init>()
            androidx.transition.Explode.sAccelerate = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Explode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 2
            int[] r0 = new int[r0]
            r1.mTempLoc = r0
            androidx.transition.CircularPropagation r0 = new androidx.transition.CircularPropagation
            r0.<init>()
            r1.setPropagation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Explode(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r2 = 2
            int[] r2 = new int[r2]
            r1.mTempLoc = r2
            androidx.transition.CircularPropagation r2 = new androidx.transition.CircularPropagation
            r2.<init>()
            r1.setPropagation(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void captureValues(androidx.transition.TransitionValues r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r6.view
            int[] r1 = r5.mTempLoc
            r0.getLocationOnScreen(r1)
            int[] r1 = r5.mTempLoc
            r2 = 0
            r2 = r1[r2]
            r3 = 1
            r1 = r1[r3]
            int r3 = r0.getWidth()
            int r3 = r3 + r2
            int r0 = r0.getHeight()
            int r0 = r0 + r1
            java.util.Map<java.lang.String, java.lang.Object> r6 = r6.values
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>(r2, r1, r3, r0)
            java.lang.String r0 = "android:explode:screenBounds"
            r6.put(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.captureValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(androidx.transition.TransitionValues r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.captureStartValues(r2)
            r1.captureValues(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.captureStartValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(androidx.transition.TransitionValues r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.captureEndValues(r2)
            r1.captureValues(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.captureEndValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Visibility
    public android.animation.Animator onAppear(android.view.ViewGroup r11, android.view.View r12, androidx.transition.TransitionValues r13, androidx.transition.TransitionValues r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r14 != 0) goto L9
            r11 = 0
            return r11
        L9:
            java.util.Map<java.lang.String, java.lang.Object> r13 = r14.values
            java.lang.String r0 = "android:explode:screenBounds"
            java.lang.Object r13 = r13.get(r0)
            android.graphics.Rect r13 = (android.graphics.Rect) r13
            float r6 = r12.getTranslationX()
            float r7 = r12.getTranslationY()
            int[] r0 = r10.mTempLoc
            r10.calculateOut(r11, r13, r0)
            int[] r11 = r10.mTempLoc
            r0 = 0
            r0 = r11[r0]
            float r0 = (float) r0
            float r4 = r6 + r0
            r0 = 1
            r11 = r11[r0]
            float r11 = (float) r11
            float r5 = r7 + r11
            int r2 = r13.left
            int r3 = r13.top
            android.animation.TimeInterpolator r8 = androidx.transition.Explode.sDecelerate
            r0 = r12
            r1 = r14
            r9 = r10
            android.animation.Animator r11 = androidx.transition.TranslationAnimationCreator.createAnimation(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.onAppear(android.view.ViewGroup, android.view.View, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Visibility
    public android.animation.Animator onDisappear(android.view.ViewGroup r11, android.view.View r12, androidx.transition.TransitionValues r13, androidx.transition.TransitionValues r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r13 != 0) goto L9
            r11 = 0
            return r11
        L9:
            java.util.Map<java.lang.String, java.lang.Object> r14 = r13.values
            java.lang.String r0 = "android:explode:screenBounds"
            java.lang.Object r14 = r14.get(r0)
            android.graphics.Rect r14 = (android.graphics.Rect) r14
            int r2 = r14.left
            int r3 = r14.top
            float r4 = r12.getTranslationX()
            float r5 = r12.getTranslationY()
            android.view.View r0 = r13.view
            int r1 = androidx.transition.R.id.transition_position
            java.lang.Object r0 = r0.getTag(r1)
            int[] r0 = (int[]) r0
            int[] r0 = (int[]) r0
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L45
            r7 = r0[r6]
            int r8 = r14.left
            int r7 = r7 - r8
            float r7 = (float) r7
            float r7 = r7 + r4
            r8 = r0[r1]
            int r9 = r14.top
            int r8 = r8 - r9
            float r8 = (float) r8
            float r8 = r8 + r5
            r9 = r0[r6]
            r0 = r0[r1]
            r14.offsetTo(r9, r0)
            goto L47
        L45:
            r7 = r4
            r8 = r5
        L47:
            int[] r0 = r10.mTempLoc
            r10.calculateOut(r11, r14, r0)
            int[] r11 = r10.mTempLoc
            r14 = r11[r6]
            float r14 = (float) r14
            float r6 = r7 + r14
            r11 = r11[r1]
            float r11 = (float) r11
            float r7 = r8 + r11
            android.animation.TimeInterpolator r8 = androidx.transition.Explode.sAccelerate
            r0 = r12
            r1 = r13
            r9 = r10
            android.animation.Animator r11 = androidx.transition.TranslationAnimationCreator.createAnimation(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.onDisappear(android.view.ViewGroup, android.view.View, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void calculateOut(android.view.View r16, android.graphics.Rect r17, int[] r18) {
        /*
            r15 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r15
            r1 = r16
            int[] r2 = r0.mTempLoc
            r1.getLocationOnScreen(r2)
            int[] r2 = r0.mTempLoc
            r3 = 0
            r4 = r2[r3]
            r5 = 1
            r2 = r2[r5]
            android.graphics.Rect r6 = r15.getEpicenter()
            if (r6 != 0) goto L3c
            int r6 = r16.getWidth()
            int r6 = r6 / 2
            int r6 = r6 + r4
            float r7 = r16.getTranslationX()
            int r7 = java.lang.Math.round(r7)
            int r6 = r6 + r7
            int r7 = r16.getHeight()
            int r7 = r7 / 2
            int r7 = r7 + r2
            float r8 = r16.getTranslationY()
            int r8 = java.lang.Math.round(r8)
            int r7 = r7 + r8
            goto L47
        L3c:
            int r7 = r6.centerX()
            int r6 = r6.centerY()
            r14 = r7
            r7 = r6
            r6 = r14
        L47:
            int r8 = r17.centerX()
            int r9 = r17.centerY()
            int r8 = r8 - r6
            float r8 = (float) r8
            int r9 = r9 - r7
            float r9 = (float) r9
            r10 = 0
            int r11 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r11 != 0) goto L6f
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 != 0) goto L6f
            double r8 = java.lang.Math.random()
            r10 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r8 = r8 * r10
            float r8 = (float) r8
            r9 = 1065353216(0x3f800000, float:1.0)
            float r8 = r8 - r9
            double r12 = java.lang.Math.random()
            double r12 = r12 * r10
            float r10 = (float) r12
            float r9 = r10 - r9
        L6f:
            float r10 = calculateDistance(r8, r9)
            float r8 = r8 / r10
            float r9 = r9 / r10
            int r6 = r6 - r4
            int r7 = r7 - r2
            float r1 = calculateMaxDistance(r1, r6, r7)
            float r8 = r8 * r1
            int r2 = java.lang.Math.round(r8)
            r18[r3] = r2
            float r1 = r1 * r9
            int r1 = java.lang.Math.round(r1)
            r18[r5] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.calculateOut(android.view.View, android.graphics.Rect, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float calculateMaxDistance(android.view.View r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getWidth()
            int r0 = r0 - r2
            int r2 = java.lang.Math.max(r2, r0)
            int r1 = r1.getHeight()
            int r1 = r1 - r3
            int r1 = java.lang.Math.max(r3, r1)
            float r2 = (float) r2
            float r1 = (float) r1
            float r1 = calculateDistance(r2, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.calculateMaxDistance(android.view.View, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float calculateDistance(float r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1 * r1
            float r2 = r2 * r2
            float r1 = r1 + r2
            double r1 = (double) r1
            double r1 = java.lang.Math.sqrt(r1)
            float r1 = (float) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Explode.calculateDistance(float, float):float");
    }
}
