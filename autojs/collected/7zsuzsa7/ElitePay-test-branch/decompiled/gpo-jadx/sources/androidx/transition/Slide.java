package androidx.transition;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class Slide extends Visibility {
    private static final String PROPNAME_SCREEN_POSITION = "android:slide:screenPosition";
    private static final TimeInterpolator sAccelerate;
    private static final CalculateSlide sCalculateBottom;
    private static final CalculateSlide sCalculateEnd;
    private static final CalculateSlide sCalculateLeft;
    private static final CalculateSlide sCalculateRight;
    private static final CalculateSlide sCalculateStart;
    private static final CalculateSlide sCalculateTop;
    private static final TimeInterpolator sDecelerate;
    private CalculateSlide mSlideCalculator;
    private int mSlideEdge;

    private interface CalculateSlide {
        float getGoneX(ViewGroup viewGroup, View view);

        float getGoneY(ViewGroup viewGroup, View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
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
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            androidx.transition.Slide.sDecelerate = r0
            android.view.animation.AccelerateInterpolator r0 = new android.view.animation.AccelerateInterpolator
            r0.<init>()
            androidx.transition.Slide.sAccelerate = r0
            androidx.transition.Slide$1 r0 = new androidx.transition.Slide$1
            r0.<init>()
            androidx.transition.Slide.sCalculateLeft = r0
            androidx.transition.Slide$2 r0 = new androidx.transition.Slide$2
            r0.<init>()
            androidx.transition.Slide.sCalculateStart = r0
            androidx.transition.Slide$3 r0 = new androidx.transition.Slide$3
            r0.<init>()
            androidx.transition.Slide.sCalculateTop = r0
            androidx.transition.Slide$4 r0 = new androidx.transition.Slide$4
            r0.<init>()
            androidx.transition.Slide.sCalculateRight = r0
            androidx.transition.Slide$5 r0 = new androidx.transition.Slide$5
            r0.<init>()
            androidx.transition.Slide.sCalculateEnd = r0
            androidx.transition.Slide$6 r0 = new androidx.transition.Slide$6
            r0.<init>()
            androidx.transition.Slide.sCalculateBottom = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.<clinit>():void");
    }

    private static abstract class CalculateSlideHorizontal implements CalculateSlide {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private CalculateSlideHorizontal() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.CalculateSlideHorizontal.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ CalculateSlideHorizontal(androidx.transition.Slide.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.CalculateSlideHorizontal.<init>(androidx.transition.Slide$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.Slide.CalculateSlide
        public float getGoneY(android.view.ViewGroup r2, android.view.View r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r2 = r3.getTranslationY()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.CalculateSlideHorizontal.getGoneY(android.view.ViewGroup, android.view.View):float");
        }
    }

    private static abstract class CalculateSlideVertical implements CalculateSlide {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private CalculateSlideVertical() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.CalculateSlideVertical.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ CalculateSlideVertical(androidx.transition.Slide.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.CalculateSlideVertical.<init>(androidx.transition.Slide$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.Slide.CalculateSlide
        public float getGoneX(android.view.ViewGroup r2, android.view.View r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r2 = r3.getTranslationX()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.CalculateSlideVertical.getGoneX(android.view.ViewGroup, android.view.View):float");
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
    public Slide() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateBottom
            r1.mSlideCalculator = r0
            r0 = 80
            r1.mSlideEdge = r0
            r1.setSlideEdge(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Slide(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateBottom
            r1.mSlideCalculator = r0
            r0 = 80
            r1.mSlideEdge = r0
            r1.setSlideEdge(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Slide(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5)
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateBottom
            r3.mSlideCalculator = r0
            r0 = 80
            r3.mSlideEdge = r0
            int[] r1 = androidx.transition.Styleable.SLIDE
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            org.xmlpull.v1.XmlPullParser r5 = (org.xmlpull.v1.XmlPullParser) r5
            java.lang.String r1 = "slideEdge"
            r2 = 0
            int r5 = androidx.core.content.res.TypedArrayUtils.getNamedInt(r4, r5, r1, r2, r0)
            r4.recycle()
            r3.setSlideEdge(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void captureValues(androidx.transition.TransitionValues r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.view
            r1 = 2
            int[] r1 = new int[r1]
            r0.getLocationOnScreen(r1)
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.values
            java.lang.String r0 = "android:slide:screenPosition"
            r3.put(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.captureValues(androidx.transition.TransitionValues):void");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.captureStartValues(androidx.transition.TransitionValues):void");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.captureEndValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSlideEdge(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            if (r2 == r0) goto L3e
            r0 = 5
            if (r2 == r0) goto L39
            r0 = 48
            if (r2 == r0) goto L34
            r0 = 80
            if (r2 == r0) goto L2f
            r0 = 8388611(0x800003, float:1.1754948E-38)
            if (r2 == r0) goto L2a
            r0 = 8388613(0x800005, float:1.175495E-38)
            if (r2 != r0) goto L22
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateEnd
            r1.mSlideCalculator = r0
            goto L42
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid slide direction"
            r2.<init>(r0)
            throw r2
        L2a:
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateStart
            r1.mSlideCalculator = r0
            goto L42
        L2f:
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateBottom
            r1.mSlideCalculator = r0
            goto L42
        L34:
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateTop
            r1.mSlideCalculator = r0
            goto L42
        L39:
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateRight
            r1.mSlideCalculator = r0
            goto L42
        L3e:
            androidx.transition.Slide$CalculateSlide r0 = androidx.transition.Slide.sCalculateLeft
            r1.mSlideCalculator = r0
        L42:
            r1.mSlideEdge = r2
            androidx.transition.SidePropagation r0 = new androidx.transition.SidePropagation
            r0.<init>()
            r0.setSide(r2)
            r1.setPropagation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.setSlideEdge(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSlideEdge() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSlideEdge
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.getSlideEdge():int");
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
            java.lang.String r0 = "android:slide:screenPosition"
            java.lang.Object r13 = r13.get(r0)
            int[] r13 = (int[]) r13
            int[] r13 = (int[]) r13
            float r6 = r12.getTranslationX()
            float r7 = r12.getTranslationY()
            androidx.transition.Slide$CalculateSlide r0 = r10.mSlideCalculator
            float r4 = r0.getGoneX(r11, r12)
            androidx.transition.Slide$CalculateSlide r0 = r10.mSlideCalculator
            float r5 = r0.getGoneY(r11, r12)
            r11 = 0
            r2 = r13[r11]
            r11 = 1
            r3 = r13[r11]
            android.animation.TimeInterpolator r8 = androidx.transition.Slide.sDecelerate
            r0 = r12
            r1 = r14
            r9 = r10
            android.animation.Animator r11 = androidx.transition.TranslationAnimationCreator.createAnimation(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.onAppear(android.view.ViewGroup, android.view.View, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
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
            java.lang.String r0 = "android:slide:screenPosition"
            java.lang.Object r14 = r14.get(r0)
            int[] r14 = (int[]) r14
            int[] r14 = (int[]) r14
            float r4 = r12.getTranslationX()
            float r5 = r12.getTranslationY()
            androidx.transition.Slide$CalculateSlide r0 = r10.mSlideCalculator
            float r6 = r0.getGoneX(r11, r12)
            androidx.transition.Slide$CalculateSlide r0 = r10.mSlideCalculator
            float r7 = r0.getGoneY(r11, r12)
            r11 = 0
            r2 = r14[r11]
            r11 = 1
            r3 = r14[r11]
            android.animation.TimeInterpolator r8 = androidx.transition.Slide.sAccelerate
            r0 = r12
            r1 = r13
            r9 = r10
            android.animation.Animator r11 = androidx.transition.TranslationAnimationCreator.createAnimation(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Slide.onDisappear(android.view.ViewGroup, android.view.View, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }
}
