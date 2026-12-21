package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import androidx.core.graphics.Insets;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {
    private static final boolean DEBUG = false;
    private static final String TAG = "WindowInsetsAnimCompat";
    private Impl mImpl;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WindowInsetsAnimationCompat(int r3, android.view.animation.Interpolator r4, long r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L16
            androidx.core.view.WindowInsetsAnimationCompat$Impl30 r0 = new androidx.core.view.WindowInsetsAnimationCompat$Impl30
            r0.<init>(r3, r4, r5)
            r2.mImpl = r0
            goto L1d
        L16:
            androidx.core.view.WindowInsetsAnimationCompat$Impl21 r0 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21
            r0.<init>(r3, r4, r5)
            r2.mImpl = r0
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.<init>(int, android.view.animation.Interpolator, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private WindowInsetsAnimationCompat(android.view.WindowInsetsAnimation r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            r3 = 0
            r4.<init>(r3, r0, r1)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L19
            androidx.core.view.WindowInsetsAnimationCompat$Impl30 r0 = new androidx.core.view.WindowInsetsAnimationCompat$Impl30
            r0.<init>(r5)
            r4.mImpl = r0
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.<init>(android.view.WindowInsetsAnimation):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTypeMask() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            int r0 = r0.getTypeMask()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.getTypeMask():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getFraction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            float r0 = r0.getFraction()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.getFraction():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getInterpolatedFraction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            float r0 = r0.getInterpolatedFraction()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.getInterpolatedFraction():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.animation.Interpolator getInterpolator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            android.view.animation.Interpolator r0 = r0.getInterpolator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.getInterpolator():android.view.animation.Interpolator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getDurationMillis() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r2.mImpl
            long r0 = r0.getDurationMillis()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.getDurationMillis():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFraction(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            r0.setFraction(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.setFraction(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getAlpha() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            float r0 = r0.getAlpha()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.getAlpha():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAlpha(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat$Impl r0 = r1.mImpl
            r0.setAlpha(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.setAlpha(float):void");
    }

    public static final class BoundsCompat {
        private final Insets mLowerBound;
        private final Insets mUpperBound;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public BoundsCompat(androidx.core.graphics.Insets r2, androidx.core.graphics.Insets r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mLowerBound = r2
                r1.mUpperBound = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.<init>(androidx.core.graphics.Insets, androidx.core.graphics.Insets):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private BoundsCompat(android.view.WindowInsetsAnimation.Bounds r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                androidx.core.graphics.Insets r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl30.getLowerBounds(r2)
                r1.mLowerBound = r0
                androidx.core.graphics.Insets r2 = androidx.core.view.WindowInsetsAnimationCompat.Impl30.getHigherBounds(r2)
                r1.mUpperBound = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.<init>(android.view.WindowInsetsAnimation$Bounds):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.graphics.Insets getLowerBound() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.graphics.Insets r0 = r1.mLowerBound
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.getLowerBound():androidx.core.graphics.Insets");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.graphics.Insets getUpperBound() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.graphics.Insets r0 = r1.mUpperBound
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.getUpperBound():androidx.core.graphics.Insets");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat inset(androidx.core.graphics.Insets r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r0 = new androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat
                androidx.core.graphics.Insets r1 = r6.mLowerBound
                int r2 = r7.left
                int r3 = r7.top
                int r4 = r7.right
                int r5 = r7.bottom
                androidx.core.graphics.Insets r1 = androidx.core.view.WindowInsetsCompat.insetInsets(r1, r2, r3, r4, r5)
                androidx.core.graphics.Insets r2 = r6.mUpperBound
                int r3 = r7.left
                int r4 = r7.top
                int r5 = r7.right
                int r7 = r7.bottom
                androidx.core.graphics.Insets r7 = androidx.core.view.WindowInsetsCompat.insetInsets(r2, r3, r4, r5, r7)
                r0.<init>(r1, r7)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.inset(androidx.core.graphics.Insets):androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Bounds{lower="
                r0.<init>(r1)
                androidx.core.graphics.Insets r1 = r2.mLowerBound
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " upper="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.core.graphics.Insets r1 = r2.mUpperBound
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "}"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public android.view.WindowInsetsAnimation.Bounds toBounds() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation$Bounds r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl30.createPlatformBounds(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.toBounds():android.view.WindowInsetsAnimation$Bounds");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat toBoundsCompat(android.view.WindowInsetsAnimation.Bounds r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r0 = new androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.toBoundsCompat(android.view.WindowInsetsAnimation$Bounds):androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat");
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
    static androidx.core.view.WindowInsetsAnimationCompat toWindowInsetsAnimationCompat(android.view.WindowInsetsAnimation r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.WindowInsetsAnimationCompat r0 = new androidx.core.view.WindowInsetsAnimationCompat
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.toWindowInsetsAnimationCompat(android.view.WindowInsetsAnimation):androidx.core.view.WindowInsetsAnimationCompat");
    }

    public static abstract class Callback {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        WindowInsets mDispachedInsets;
        private final int mDispatchMode;

        @Retention(RetentionPolicy.SOURCE)
        public @interface DispatchMode {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onEnd(androidx.core.view.WindowInsetsAnimationCompat r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Callback.onEnd(androidx.core.view.WindowInsetsAnimationCompat):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onPrepare(androidx.core.view.WindowInsetsAnimationCompat r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Callback.onPrepare(androidx.core.view.WindowInsetsAnimationCompat):void");
        }

        public abstract WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat onStart(androidx.core.view.WindowInsetsAnimationCompat r2, androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Callback.onStart(androidx.core.view.WindowInsetsAnimationCompat, androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat):androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Callback(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mDispatchMode = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Callback.<init>(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final int getDispatchMode() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mDispatchMode
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Callback.getDispatchMode():int");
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
    static void setCallback(android.view.View r2, androidx.core.view.WindowInsetsAnimationCompat.Callback r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto Lf
            androidx.core.view.WindowInsetsAnimationCompat.Impl30.setCallback(r2, r3)
            goto L12
        Lf:
            androidx.core.view.WindowInsetsAnimationCompat.Impl21.setCallback(r2, r3)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.setCallback(android.view.View, androidx.core.view.WindowInsetsAnimationCompat$Callback):void");
    }

    private static class Impl {
        private float mAlpha;
        private final long mDurationMillis;
        private float mFraction;
        private final Interpolator mInterpolator;
        private final int mTypeMask;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Impl(int r2, android.view.animation.Interpolator r3, long r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mTypeMask = r2
                r1.mInterpolator = r3
                r1.mDurationMillis = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.<init>(int, android.view.animation.Interpolator, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getTypeMask() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mTypeMask
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.getTypeMask():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getFraction() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r1.mFraction
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.getFraction():float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getInterpolatedFraction() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.animation.Interpolator r0 = r2.mInterpolator
                if (r0 == 0) goto L10
                float r1 = r2.mFraction
                float r0 = r0.getInterpolation(r1)
                return r0
            L10:
                float r0 = r2.mFraction
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.getInterpolatedFraction():float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public android.view.animation.Interpolator getInterpolator() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.animation.Interpolator r0 = r1.mInterpolator
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.getInterpolator():android.view.animation.Interpolator");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public long getDurationMillis() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.mDurationMillis
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.getDurationMillis():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getAlpha() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r1.mAlpha
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.getAlpha():float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setFraction(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mFraction = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.setFraction(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setAlpha(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mAlpha = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl.setAlpha(float):void");
        }
    }

    private static class Impl21 extends Impl {
        private static final Interpolator DEFAULT_INSET_INTERPOLATOR;
        private static final Interpolator HIDE_IME_INTERPOLATOR;
        private static final Interpolator SHOW_IME_INTERPOLATOR;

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
                android.view.animation.PathInterpolator r0 = new android.view.animation.PathInterpolator
                r1 = 1066192077(0x3f8ccccd, float:1.1)
                r2 = 1065353216(0x3f800000, float:1.0)
                r3 = 0
                r0.<init>(r3, r1, r3, r2)
                androidx.core.view.WindowInsetsAnimationCompat.Impl21.SHOW_IME_INTERPOLATOR = r0
                androidx.interpolator.view.animation.FastOutLinearInInterpolator r0 = new androidx.interpolator.view.animation.FastOutLinearInInterpolator
                r0.<init>()
                androidx.core.view.WindowInsetsAnimationCompat.Impl21.HIDE_IME_INTERPOLATOR = r0
                android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
                r0.<init>()
                androidx.core.view.WindowInsetsAnimationCompat.Impl21.DEFAULT_INSET_INTERPOLATOR = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Impl21(int r2, android.view.animation.Interpolator r3, long r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.<init>(int, android.view.animation.Interpolator, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void setCallback(android.view.View r2, androidx.core.view.WindowInsetsAnimationCompat.Callback r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = androidx.core.R.id.tag_on_apply_window_listener
                java.lang.Object r0 = r2.getTag(r0)
                if (r3 != 0) goto L19
                int r3 = androidx.core.R.id.tag_window_insets_animation_callback
                r1 = 0
                r2.setTag(r3, r1)
                if (r0 != 0) goto L27
                r2.setOnApplyWindowInsetsListener(r1)
                goto L27
            L19:
                android.view.View$OnApplyWindowInsetsListener r3 = createProxyListener(r2, r3)
                int r1 = androidx.core.R.id.tag_window_insets_animation_callback
                r2.setTag(r1, r3)
                if (r0 != 0) goto L27
                r2.setOnApplyWindowInsetsListener(r3)
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.setCallback(android.view.View, androidx.core.view.WindowInsetsAnimationCompat$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static android.view.View.OnApplyWindowInsetsListener createProxyListener(android.view.View r1, androidx.core.view.WindowInsetsAnimationCompat.Callback r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener r0 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener
                r0.<init>(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.createProxyListener(android.view.View, androidx.core.view.WindowInsetsAnimationCompat$Callback):android.view.View$OnApplyWindowInsetsListener");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat computeAnimationBounds(androidx.core.view.WindowInsetsCompat r4, androidx.core.view.WindowInsetsCompat r5, int r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.graphics.Insets r4 = r4.getInsets(r6)
                androidx.core.graphics.Insets r5 = r5.getInsets(r6)
                int r6 = r4.left
                int r0 = r5.left
                int r6 = java.lang.Math.min(r6, r0)
                int r0 = r4.top
                int r1 = r5.top
                int r0 = java.lang.Math.min(r0, r1)
                int r1 = r4.right
                int r2 = r5.right
                int r1 = java.lang.Math.min(r1, r2)
                int r2 = r4.bottom
                int r3 = r5.bottom
                int r2 = java.lang.Math.min(r2, r3)
                androidx.core.graphics.Insets r6 = androidx.core.graphics.Insets.of(r6, r0, r1, r2)
                int r0 = r4.left
                int r1 = r5.left
                int r0 = java.lang.Math.max(r0, r1)
                int r1 = r4.top
                int r2 = r5.top
                int r1 = java.lang.Math.max(r1, r2)
                int r2 = r4.right
                int r3 = r5.right
                int r2 = java.lang.Math.max(r2, r3)
                int r4 = r4.bottom
                int r5 = r5.bottom
                int r4 = java.lang.Math.max(r4, r5)
                androidx.core.graphics.Insets r4 = androidx.core.graphics.Insets.of(r0, r1, r2, r4)
                androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r5 = new androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat
                r5.<init>(r6, r4)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.computeAnimationBounds(androidx.core.view.WindowInsetsCompat, androidx.core.view.WindowInsetsCompat, int):androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int buildAnimationMask(androidx.core.view.WindowInsetsCompat r4, androidx.core.view.WindowInsetsCompat r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1 = 1
            L7:
                r2 = 256(0x100, float:3.59E-43)
                if (r1 > r2) goto L1d
                androidx.core.graphics.Insets r2 = r4.getInsets(r1)
                androidx.core.graphics.Insets r3 = r5.getInsets(r1)
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L1a
                r0 = r0 | r1
            L1a:
                int r1 = r1 << 1
                goto L7
            L1d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.buildAnimationMask(androidx.core.view.WindowInsetsCompat, androidx.core.view.WindowInsetsCompat):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.view.animation.Interpolator createInsetInterpolator(int r1, androidx.core.view.WindowInsetsCompat r2, androidx.core.view.WindowInsetsCompat r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1 = r1 & 8
                if (r1 == 0) goto L25
                int r1 = androidx.core.view.WindowInsetsCompat.Type.ime()
                androidx.core.graphics.Insets r1 = r2.getInsets(r1)
                int r1 = r1.bottom
                int r2 = androidx.core.view.WindowInsetsCompat.Type.ime()
                androidx.core.graphics.Insets r2 = r3.getInsets(r2)
                int r2 = r2.bottom
                if (r1 <= r2) goto L22
                android.view.animation.Interpolator r1 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.SHOW_IME_INTERPOLATOR
                return r1
            L22:
                android.view.animation.Interpolator r1 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.HIDE_IME_INTERPOLATOR
                return r1
            L25:
                android.view.animation.Interpolator r1 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.DEFAULT_INSET_INTERPOLATOR
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.createInsetInterpolator(int, androidx.core.view.WindowInsetsCompat, androidx.core.view.WindowInsetsCompat):android.view.animation.Interpolator");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static androidx.core.view.WindowInsetsCompat interpolateInsets(androidx.core.view.WindowInsetsCompat r12, androidx.core.view.WindowInsetsCompat r13, float r14, int r15) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsCompat$Builder r0 = new androidx.core.view.WindowInsetsCompat$Builder
                r0.<init>(r12)
                r1 = 1
            Lb:
                r2 = 256(0x100, float:3.59E-43)
                if (r1 > r2) goto L5a
                r2 = r15 & r1
                if (r2 != 0) goto L1b
                androidx.core.graphics.Insets r2 = r12.getInsets(r1)
                r0.setInsets(r1, r2)
                goto L57
            L1b:
                androidx.core.graphics.Insets r2 = r12.getInsets(r1)
                androidx.core.graphics.Insets r3 = r13.getInsets(r1)
                int r4 = r2.left
                int r5 = r3.left
                int r4 = r4 - r5
                float r4 = (float) r4
                r5 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 - r14
                float r4 = r4 * r5
                double r6 = (double) r4
                r8 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                double r6 = r6 + r8
                int r4 = (int) r6
                int r6 = r2.top
                int r7 = r3.top
                int r6 = r6 - r7
                float r6 = (float) r6
                float r6 = r6 * r5
                double r6 = (double) r6
                double r6 = r6 + r8
                int r6 = (int) r6
                int r7 = r2.right
                int r10 = r3.right
                int r7 = r7 - r10
                float r7 = (float) r7
                float r7 = r7 * r5
                double r10 = (double) r7
                double r10 = r10 + r8
                int r7 = (int) r10
                int r10 = r2.bottom
                int r3 = r3.bottom
                int r10 = r10 - r3
                float r3 = (float) r10
                float r3 = r3 * r5
                double r10 = (double) r3
                double r10 = r10 + r8
                int r3 = (int) r10
                androidx.core.graphics.Insets r2 = androidx.core.view.WindowInsetsCompat.insetInsets(r2, r4, r6, r7, r3)
                r0.setInsets(r1, r2)
            L57:
                int r1 = r1 << 1
                goto Lb
            L5a:
                androidx.core.view.WindowInsetsCompat r12 = r0.build()
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.interpolateInsets(androidx.core.view.WindowInsetsCompat, androidx.core.view.WindowInsetsCompat, float, int):androidx.core.view.WindowInsetsCompat");
        }

        private static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {
            private static final int COMPAT_ANIMATION_DURATION = 160;
            final Callback mCallback;
            private WindowInsetsCompat mLastInsets;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            Impl21OnApplyWindowInsetsListener(android.view.View r2, androidx.core.view.WindowInsetsAnimationCompat.Callback r3) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.<init>()
                    r1.mCallback = r3
                    androidx.core.view.WindowInsetsCompat r2 = androidx.core.view.ViewCompat.getRootWindowInsets(r2)
                    if (r2 == 0) goto L1a
                    androidx.core.view.WindowInsetsCompat$Builder r3 = new androidx.core.view.WindowInsetsCompat$Builder
                    r3.<init>(r2)
                    androidx.core.view.WindowInsetsCompat r2 = r3.build()
                    goto L1b
                L1a:
                    r2 = 0
                L1b:
                    r1.mLastInsets = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.<init>(android.view.View, androidx.core.view.WindowInsetsAnimationCompat$Callback):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.view.View.OnApplyWindowInsetsListener
            public android.view.WindowInsets onApplyWindowInsets(android.view.View r16, android.view.WindowInsets r17) {
                /*
                    r15 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r7 = r15
                    r8 = r16
                    r9 = r17
                    boolean r0 = r16.isLaidOut()
                    if (r0 != 0) goto L1b
                    androidx.core.view.WindowInsetsCompat r0 = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(r9, r8)
                    r7.mLastInsets = r0
                    android.view.WindowInsets r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.forwardToViewIfNeeded(r16, r17)
                    return r0
                L1b:
                    androidx.core.view.WindowInsetsCompat r10 = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(r9, r8)
                    androidx.core.view.WindowInsetsCompat r0 = r7.mLastInsets
                    if (r0 != 0) goto L29
                    androidx.core.view.WindowInsetsCompat r0 = androidx.core.view.ViewCompat.getRootWindowInsets(r16)
                    r7.mLastInsets = r0
                L29:
                    androidx.core.view.WindowInsetsCompat r0 = r7.mLastInsets
                    if (r0 != 0) goto L34
                    r7.mLastInsets = r10
                    android.view.WindowInsets r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.forwardToViewIfNeeded(r16, r17)
                    return r0
                L34:
                    androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.getCallback(r16)
                    if (r0 == 0) goto L47
                    android.view.WindowInsets r0 = r0.mDispachedInsets
                    boolean r0 = java.util.Objects.equals(r0, r9)
                    if (r0 == 0) goto L47
                    android.view.WindowInsets r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.forwardToViewIfNeeded(r16, r17)
                    return r0
                L47:
                    androidx.core.view.WindowInsetsCompat r0 = r7.mLastInsets
                    int r5 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.buildAnimationMask(r10, r0)
                    if (r5 != 0) goto L54
                    android.view.WindowInsets r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.forwardToViewIfNeeded(r16, r17)
                    return r0
                L54:
                    androidx.core.view.WindowInsetsCompat r4 = r7.mLastInsets
                    android.view.animation.Interpolator r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.createInsetInterpolator(r5, r10, r4)
                    androidx.core.view.WindowInsetsAnimationCompat r11 = new androidx.core.view.WindowInsetsAnimationCompat
                    r1 = 160(0xa0, double:7.9E-322)
                    r11.<init>(r5, r0, r1)
                    r0 = 0
                    r11.setFraction(r0)
                    r0 = 2
                    float[] r0 = new float[r0]
                    r0 = {x00aa: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
                    android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
                    long r1 = r11.getDurationMillis()
                    android.animation.ValueAnimator r12 = r0.setDuration(r1)
                    androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r13 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.computeAnimationBounds(r10, r4, r5)
                    r0 = 0
                    androidx.core.view.WindowInsetsAnimationCompat.Impl21.dispatchOnPrepare(r8, r11, r9, r0)
                    androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 r14 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1
                    r0 = r14
                    r1 = r15
                    r2 = r11
                    r3 = r10
                    r6 = r16
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    r12.addUpdateListener(r14)
                    androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 r0 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2
                    r0.<init>(r15, r11, r8)
                    r12.addListener(r0)
                    androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 r6 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3
                    r0 = r6
                    r2 = r16
                    r3 = r11
                    r4 = r13
                    r5 = r12
                    r0.<init>(r1, r2, r3, r4, r5)
                    androidx.core.view.OneShotPreDrawListener.add(r8, r6)
                    r7.mLastInsets = r10
                    android.view.WindowInsets r0 = androidx.core.view.WindowInsetsAnimationCompat.Impl21.forwardToViewIfNeeded(r16, r17)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.onApplyWindowInsets(android.view.View, android.view.WindowInsets):android.view.WindowInsets");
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
        static android.view.WindowInsets forwardToViewIfNeeded(android.view.View r1, android.view.WindowInsets r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = androidx.core.R.id.tag_on_apply_window_listener
                java.lang.Object r0 = r1.getTag(r0)
                if (r0 == 0) goto Le
                return r2
            Le:
                android.view.WindowInsets r1 = r1.onApplyWindowInsets(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.forwardToViewIfNeeded(android.view.View, android.view.WindowInsets):android.view.WindowInsets");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void dispatchOnPrepare(android.view.View r2, androidx.core.view.WindowInsetsAnimationCompat r3, android.view.WindowInsets r4, boolean r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = getCallback(r2)
                r1 = 0
                if (r0 == 0) goto L1c
                r0.mDispachedInsets = r4
                if (r5 != 0) goto L1c
                r0.onPrepare(r3)
                int r5 = r0.getDispatchMode()
                if (r5 != 0) goto L1b
                r5 = 1
                goto L1c
            L1b:
                r5 = r1
            L1c:
                boolean r0 = r2 instanceof android.view.ViewGroup
                if (r0 == 0) goto L32
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            L22:
                int r0 = r2.getChildCount()
                if (r1 >= r0) goto L32
                android.view.View r0 = r2.getChildAt(r1)
                dispatchOnPrepare(r0, r3, r4, r5)
                int r1 = r1 + 1
                goto L22
            L32:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.dispatchOnPrepare(android.view.View, androidx.core.view.WindowInsetsAnimationCompat, android.view.WindowInsets, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void dispatchOnStart(android.view.View r2, androidx.core.view.WindowInsetsAnimationCompat r3, androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = getCallback(r2)
                if (r0 == 0) goto L15
                r0.onStart(r3, r4)
                int r0 = r0.getDispatchMode()
                if (r0 != 0) goto L15
                return
            L15:
                boolean r0 = r2 instanceof android.view.ViewGroup
                if (r0 == 0) goto L2c
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                r0 = 0
            L1c:
                int r1 = r2.getChildCount()
                if (r0 >= r1) goto L2c
                android.view.View r1 = r2.getChildAt(r0)
                dispatchOnStart(r1, r3, r4)
                int r0 = r0 + 1
                goto L1c
            L2c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.dispatchOnStart(android.view.View, androidx.core.view.WindowInsetsAnimationCompat, androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void dispatchOnProgress(android.view.View r2, androidx.core.view.WindowInsetsCompat r3, java.util.List<androidx.core.view.WindowInsetsAnimationCompat> r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = getCallback(r2)
                if (r0 == 0) goto L16
                androidx.core.view.WindowInsetsCompat r3 = r0.onProgress(r3, r4)
                int r0 = r0.getDispatchMode()
                if (r0 != 0) goto L16
                return
            L16:
                boolean r0 = r2 instanceof android.view.ViewGroup
                if (r0 == 0) goto L2d
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                r0 = 0
            L1d:
                int r1 = r2.getChildCount()
                if (r0 >= r1) goto L2d
                android.view.View r1 = r2.getChildAt(r0)
                dispatchOnProgress(r1, r3, r4)
                int r0 = r0 + 1
                goto L1d
            L2d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.dispatchOnProgress(android.view.View, androidx.core.view.WindowInsetsCompat, java.util.List):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void dispatchOnEnd(android.view.View r2, androidx.core.view.WindowInsetsAnimationCompat r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = getCallback(r2)
                if (r0 == 0) goto L15
                r0.onEnd(r3)
                int r0 = r0.getDispatchMode()
                if (r0 != 0) goto L15
                return
            L15:
                boolean r0 = r2 instanceof android.view.ViewGroup
                if (r0 == 0) goto L2c
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                r0 = 0
            L1c:
                int r1 = r2.getChildCount()
                if (r0 >= r1) goto L2c
                android.view.View r1 = r2.getChildAt(r0)
                dispatchOnEnd(r1, r3)
                int r0 = r0 + 1
                goto L1c
            L2c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.dispatchOnEnd(android.view.View, androidx.core.view.WindowInsetsAnimationCompat):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static androidx.core.view.WindowInsetsAnimationCompat.Callback getCallback(android.view.View r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = androidx.core.R.id.tag_window_insets_animation_callback
                java.lang.Object r1 = r1.getTag(r0)
                boolean r0 = r1 instanceof androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener
                if (r0 == 0) goto L14
                androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener r1 = (androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener) r1
                androidx.core.view.WindowInsetsAnimationCompat$Callback r1 = r1.mCallback
                goto L15
            L14:
                r1 = 0
            L15:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl21.getCallback(android.view.View):androidx.core.view.WindowInsetsAnimationCompat$Callback");
        }
    }

    private static class Impl30 extends Impl {
        private final WindowInsetsAnimation mWrapped;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Impl30(android.view.WindowInsetsAnimation r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1 = 0
                r3 = 0
                r4.<init>(r3, r0, r1)
                r4.mWrapped = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.<init>(android.view.WindowInsetsAnimation):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Impl30(int r2, android.view.animation.Interpolator r3, long r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = new android.view.WindowInsetsAnimation
                r0.<init>(r2, r3, r4)
                r1.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.<init>(int, android.view.animation.Interpolator, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public int getTypeMask() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = r1.mWrapped
                int r0 = r0.getTypeMask()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getTypeMask():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public android.view.animation.Interpolator getInterpolator() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = r1.mWrapped
                android.view.animation.Interpolator r0 = r0.getInterpolator()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getInterpolator():android.view.animation.Interpolator");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public long getDurationMillis() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = r2.mWrapped
                long r0 = r0.getDurationMillis()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getDurationMillis():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public float getFraction() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = r1.mWrapped
                float r0 = r0.getFraction()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getFraction():float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public void setFraction(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = r1.mWrapped
                r0.setFraction(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.setFraction(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public float getInterpolatedFraction() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation r0 = r1.mWrapped
                float r0 = r0.getInterpolatedFraction()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getInterpolatedFraction():float");
        }

        private static class ProxyCallback extends WindowInsetsAnimation.Callback {
            private final HashMap<WindowInsetsAnimation, WindowInsetsAnimationCompat> mAnimations;
            private final Callback mCompat;
            private List<WindowInsetsAnimationCompat> mRORunningAnimations;
            private ArrayList<WindowInsetsAnimationCompat> mTmpRunningAnimations;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            ProxyCallback(androidx.core.view.WindowInsetsAnimationCompat.Callback r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    int r0 = r2.getDispatchMode()
                    r1.<init>(r0)
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                    r1.mAnimations = r0
                    r1.mCompat = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.ProxyCallback.<init>(androidx.core.view.WindowInsetsAnimationCompat$Callback):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            private androidx.core.view.WindowInsetsAnimationCompat getWindowInsetsAnimationCompat(android.view.WindowInsetsAnimation r3) {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.util.HashMap<android.view.WindowInsetsAnimation, androidx.core.view.WindowInsetsAnimationCompat> r0 = r2.mAnimations
                    java.lang.Object r0 = r0.get(r3)
                    androidx.core.view.WindowInsetsAnimationCompat r0 = (androidx.core.view.WindowInsetsAnimationCompat) r0
                    if (r0 != 0) goto L18
                    androidx.core.view.WindowInsetsAnimationCompat r0 = androidx.core.view.WindowInsetsAnimationCompat.toWindowInsetsAnimationCompat(r3)
                    java.util.HashMap<android.view.WindowInsetsAnimation, androidx.core.view.WindowInsetsAnimationCompat> r1 = r2.mAnimations
                    r1.put(r3, r0)
                L18:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.ProxyCallback.getWindowInsetsAnimationCompat(android.view.WindowInsetsAnimation):androidx.core.view.WindowInsetsAnimationCompat");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(android.view.WindowInsetsAnimation r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = r1.mCompat
                    androidx.core.view.WindowInsetsAnimationCompat r2 = r1.getWindowInsetsAnimationCompat(r2)
                    r0.onPrepare(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.ProxyCallback.onPrepare(android.view.WindowInsetsAnimation):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.view.WindowInsetsAnimation.Callback
            public android.view.WindowInsetsAnimation.Bounds onStart(android.view.WindowInsetsAnimation r2, android.view.WindowInsetsAnimation.Bounds r3) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = r1.mCompat
                    androidx.core.view.WindowInsetsAnimationCompat r2 = r1.getWindowInsetsAnimationCompat(r2)
                    androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r3 = androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat.toBoundsCompat(r3)
                    androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r2 = r0.onStart(r2, r3)
                    android.view.WindowInsetsAnimation$Bounds r2 = r2.toBounds()
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.ProxyCallback.onStart(android.view.WindowInsetsAnimation, android.view.WindowInsetsAnimation$Bounds):android.view.WindowInsetsAnimation$Bounds");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.view.WindowInsetsAnimation.Callback
            public android.view.WindowInsets onProgress(android.view.WindowInsets r4, java.util.List<android.view.WindowInsetsAnimation> r5) {
                /*
                    r3 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.util.ArrayList<androidx.core.view.WindowInsetsAnimationCompat> r0 = r3.mTmpRunningAnimations
                    if (r0 != 0) goto L1b
                    java.util.ArrayList r0 = new java.util.ArrayList
                    int r1 = r5.size()
                    r0.<init>(r1)
                    r3.mTmpRunningAnimations = r0
                    java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                    r3.mRORunningAnimations = r0
                    goto L1e
                L1b:
                    r0.clear()
                L1e:
                    int r0 = r5.size()
                    int r0 = r0 + (-1)
                L24:
                    if (r0 < 0) goto L3f
                    java.lang.Object r1 = r5.get(r0)
                    android.view.WindowInsetsAnimation r1 = (android.view.WindowInsetsAnimation) r1
                    androidx.core.view.WindowInsetsAnimationCompat r2 = r3.getWindowInsetsAnimationCompat(r1)
                    float r1 = r1.getFraction()
                    r2.setFraction(r1)
                    java.util.ArrayList<androidx.core.view.WindowInsetsAnimationCompat> r1 = r3.mTmpRunningAnimations
                    r1.add(r2)
                    int r0 = r0 + (-1)
                    goto L24
                L3f:
                    androidx.core.view.WindowInsetsAnimationCompat$Callback r5 = r3.mCompat
                    androidx.core.view.WindowInsetsCompat r4 = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(r4)
                    java.util.List<androidx.core.view.WindowInsetsAnimationCompat> r0 = r3.mRORunningAnimations
                    androidx.core.view.WindowInsetsCompat r4 = r5.onProgress(r4, r0)
                    android.view.WindowInsets r4 = r4.toWindowInsets()
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.ProxyCallback.onProgress(android.view.WindowInsets, java.util.List):android.view.WindowInsets");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(android.view.WindowInsetsAnimation r3) {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = r2.mCompat
                    androidx.core.view.WindowInsetsAnimationCompat r1 = r2.getWindowInsetsAnimationCompat(r3)
                    r0.onEnd(r1)
                    java.util.HashMap<android.view.WindowInsetsAnimation, androidx.core.view.WindowInsetsAnimationCompat> r0 = r2.mAnimations
                    r0.remove(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.ProxyCallback.onEnd(android.view.WindowInsetsAnimation):void");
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
        public static void setCallback(android.view.View r1, androidx.core.view.WindowInsetsAnimationCompat.Callback r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Ld
                androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback r0 = new androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback
                r0.<init>(r2)
                goto Le
            Ld:
                r0 = 0
            Le:
                r1.setWindowInsetsAnimationCallback(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.setCallback(android.view.View, androidx.core.view.WindowInsetsAnimationCompat$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static android.view.WindowInsetsAnimation.Bounds createPlatformBounds(androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.WindowInsetsAnimation$Bounds r0 = new android.view.WindowInsetsAnimation$Bounds
                androidx.core.graphics.Insets r1 = r2.getLowerBound()
                android.graphics.Insets r1 = r1.toPlatformInsets()
                androidx.core.graphics.Insets r2 = r2.getUpperBound()
                android.graphics.Insets r2 = r2.toPlatformInsets()
                r0.<init>(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.createPlatformBounds(androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat):android.view.WindowInsetsAnimation$Bounds");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.core.graphics.Insets getLowerBounds(android.view.WindowInsetsAnimation.Bounds r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Insets r1 = r1.getLowerBound()
                androidx.core.graphics.Insets r1 = androidx.core.graphics.Insets.toCompatInsets(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getLowerBounds(android.view.WindowInsetsAnimation$Bounds):androidx.core.graphics.Insets");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.core.graphics.Insets getHigherBounds(android.view.WindowInsetsAnimation.Bounds r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Insets r1 = r1.getUpperBound()
                androidx.core.graphics.Insets r1 = androidx.core.graphics.Insets.toCompatInsets(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsAnimationCompat.Impl30.getHigherBounds(android.view.WindowInsetsAnimation$Bounds):androidx.core.graphics.Insets");
        }
    }
}
