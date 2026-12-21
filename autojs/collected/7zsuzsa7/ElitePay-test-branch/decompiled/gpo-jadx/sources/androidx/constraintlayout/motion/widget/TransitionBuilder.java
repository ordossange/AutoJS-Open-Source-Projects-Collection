package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes.dex */
public class TransitionBuilder {
    private static final String TAG = "TransitionBuilder";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TransitionBuilder() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TransitionBuilder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void validate(androidx.constraintlayout.motion.widget.MotionLayout r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionScene r0 = r1.mScene
            if (r0 == 0) goto L30
            androidx.constraintlayout.motion.widget.MotionScene r0 = r1.mScene
            boolean r1 = r0.validateLayout(r1)
            if (r1 == 0) goto L28
            androidx.constraintlayout.motion.widget.MotionScene$Transition r1 = r0.mCurrentTransition
            if (r1 == 0) goto L20
            java.util.ArrayList r1 = r0.getDefinedTransitions()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L20
            return
        L20:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Invalid motion layout. Motion Scene doesn't have any transition."
            r1.<init>(r0)
            throw r1
        L28:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "MotionLayout doesn't have the right motion scene."
            r1.<init>(r0)
            throw r1
        L30:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Invalid motion layout. Layout missing Motion Scene."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TransitionBuilder.validate(androidx.constraintlayout.motion.widget.MotionLayout):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.motion.widget.MotionScene.Transition buildTransition(androidx.constraintlayout.motion.widget.MotionScene r1, int r2, int r3, androidx.constraintlayout.widget.ConstraintSet r4, int r5, androidx.constraintlayout.widget.ConstraintSet r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionScene$Transition r0 = new androidx.constraintlayout.motion.widget.MotionScene$Transition
            r0.<init>(r2, r1, r3, r5)
            updateConstraintSetInMotionScene(r1, r0, r4, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TransitionBuilder.buildTransition(androidx.constraintlayout.motion.widget.MotionScene, int, int, androidx.constraintlayout.widget.ConstraintSet, int, androidx.constraintlayout.widget.ConstraintSet):androidx.constraintlayout.motion.widget.MotionScene$Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void updateConstraintSetInMotionScene(androidx.constraintlayout.motion.widget.MotionScene r1, androidx.constraintlayout.motion.widget.MotionScene.Transition r2, androidx.constraintlayout.widget.ConstraintSet r3, androidx.constraintlayout.widget.ConstraintSet r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getStartConstraintSetId()
            int r2 = r2.getEndConstraintSetId()
            r1.setConstraintSet(r0, r3)
            r1.setConstraintSet(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TransitionBuilder.updateConstraintSetInMotionScene(androidx.constraintlayout.motion.widget.MotionScene, androidx.constraintlayout.motion.widget.MotionScene$Transition, androidx.constraintlayout.widget.ConstraintSet, androidx.constraintlayout.widget.ConstraintSet):void");
    }
}
