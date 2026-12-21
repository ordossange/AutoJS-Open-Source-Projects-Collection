package androidx.constraintlayout.helper.widget;

import androidx.constraintlayout.motion.widget.MotionHelper;

/* JADX INFO: loaded from: classes.dex */
public class MotionEffect extends MotionHelper {
    public static final int AUTO = -1;
    public static final int EAST = 2;
    public static final int NORTH = 0;
    public static final int SOUTH = 1;
    public static final String TAG = "FadeMove";
    private static final int UNSET = -1;
    public static final int WEST = 3;
    private int fadeMove;
    private float motionEffectAlpha;
    private int motionEffectEnd;
    private int motionEffectStart;
    private boolean motionEffectStrictMove;
    private int motionEffectTranslationX;
    private int motionEffectTranslationY;
    private int viewTransitionId;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionHelperInterface
    public boolean isDecorator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.isDecorator():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionEffect(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r1.motionEffectAlpha = r2
            r2 = 49
            r1.motionEffectStart = r2
            r2 = 50
            r1.motionEffectEnd = r2
            r2 = 0
            r1.motionEffectTranslationX = r2
            r1.motionEffectTranslationY = r2
            r2 = 1
            r1.motionEffectStrictMove = r2
            r2 = -1
            r1.viewTransitionId = r2
            r1.fadeMove = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionEffect(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r1.motionEffectAlpha = r0
            r0 = 49
            r1.motionEffectStart = r0
            r0 = 50
            r1.motionEffectEnd = r0
            r0 = 0
            r1.motionEffectTranslationX = r0
            r1.motionEffectTranslationY = r0
            r0 = 1
            r1.motionEffectStrictMove = r0
            r0 = -1
            r1.viewTransitionId = r0
            r1.fadeMove = r0
            r1.init(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionEffect(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            r4 = 1036831949(0x3dcccccd, float:0.1)
            r1.motionEffectAlpha = r4
            r4 = 49
            r1.motionEffectStart = r4
            r4 = 50
            r1.motionEffectEnd = r4
            r4 = 0
            r1.motionEffectTranslationX = r4
            r1.motionEffectTranslationY = r4
            r4 = 1
            r1.motionEffectStrictMove = r4
            r4 = -1
            r1.viewTransitionId = r4
            r1.fadeMove = r4
            r1.init(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 == 0) goto Lae
            int[] r0 = androidx.constraintlayout.widget.R.styleable.MotionEffect
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r0)
            int r7 = r6.getIndexCount()
            r0 = 0
            r1 = r0
        L13:
            if (r1 >= r7) goto L9a
            int r2 = r6.getIndex(r1)
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_start
            r4 = 99
            if (r2 != r3) goto L32
            int r3 = r5.motionEffectStart
            int r2 = r6.getInt(r2, r3)
            r5.motionEffectStart = r2
            int r2 = java.lang.Math.min(r2, r4)
            int r2 = java.lang.Math.max(r2, r0)
            r5.motionEffectStart = r2
            goto L96
        L32:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_end
            if (r2 != r3) goto L49
            int r3 = r5.motionEffectEnd
            int r2 = r6.getInt(r2, r3)
            r5.motionEffectEnd = r2
            int r2 = java.lang.Math.min(r2, r4)
            int r2 = java.lang.Math.max(r2, r0)
            r5.motionEffectEnd = r2
            goto L96
        L49:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_translationX
            if (r2 != r3) goto L56
            int r3 = r5.motionEffectTranslationX
            int r2 = r6.getDimensionPixelOffset(r2, r3)
            r5.motionEffectTranslationX = r2
            goto L96
        L56:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_translationY
            if (r2 != r3) goto L63
            int r3 = r5.motionEffectTranslationY
            int r2 = r6.getDimensionPixelOffset(r2, r3)
            r5.motionEffectTranslationY = r2
            goto L96
        L63:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_alpha
            if (r2 != r3) goto L70
            float r3 = r5.motionEffectAlpha
            float r2 = r6.getFloat(r2, r3)
            r5.motionEffectAlpha = r2
            goto L96
        L70:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_move
            if (r2 != r3) goto L7d
            int r3 = r5.fadeMove
            int r2 = r6.getInt(r2, r3)
            r5.fadeMove = r2
            goto L96
        L7d:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_strict
            if (r2 != r3) goto L8a
            boolean r3 = r5.motionEffectStrictMove
            boolean r2 = r6.getBoolean(r2, r3)
            r5.motionEffectStrictMove = r2
            goto L96
        L8a:
            int r3 = androidx.constraintlayout.widget.R.styleable.MotionEffect_motionEffect_viewTransition
            if (r2 != r3) goto L96
            int r3 = r5.viewTransitionId
            int r2 = r6.getResourceId(r2, r3)
            r5.viewTransitionId = r2
        L96:
            int r1 = r1 + 1
            goto L13
        L9a:
            int r7 = r5.motionEffectStart
            int r0 = r5.motionEffectEnd
            if (r7 != r0) goto Lab
            if (r7 <= 0) goto La7
            int r7 = r7 + (-1)
            r5.motionEffectStart = r7
            goto Lab
        La7:
            int r0 = r0 + 1
            r5.motionEffectEnd = r0
        Lab:
            r6.recycle()
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.init(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionHelperInterface
    public void onPreSetup(androidx.constraintlayout.motion.widget.MotionLayout r23, java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.MotionController> r24) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.onPreSetup(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }
}
