package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
class RectEvaluator implements TypeEvaluator<Rect> {
    private Rect mRect;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ android.graphics.Rect evaluate(float r2, android.graphics.Rect r3, android.graphics.Rect r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r3 = (android.graphics.Rect) r3
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            android.graphics.Rect r2 = r1.evaluate2(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.RectEvaluator.evaluate(float, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RectEvaluator() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.RectEvaluator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RectEvaluator(android.graphics.Rect r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mRect = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.RectEvaluator.<init>(android.graphics.Rect):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
    public android.graphics.Rect evaluate2(float r6, android.graphics.Rect r7, android.graphics.Rect r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.left
            int r1 = r8.left
            int r2 = r7.left
            int r1 = r1 - r2
            float r1 = (float) r1
            float r1 = r1 * r6
            int r1 = (int) r1
            int r0 = r0 + r1
            int r1 = r7.top
            int r2 = r8.top
            int r3 = r7.top
            int r2 = r2 - r3
            float r2 = (float) r2
            float r2 = r2 * r6
            int r2 = (int) r2
            int r1 = r1 + r2
            int r2 = r7.right
            int r3 = r8.right
            int r4 = r7.right
            int r3 = r3 - r4
            float r3 = (float) r3
            float r3 = r3 * r6
            int r3 = (int) r3
            int r2 = r2 + r3
            int r3 = r7.bottom
            int r8 = r8.bottom
            int r7 = r7.bottom
            int r8 = r8 - r7
            float r7 = (float) r8
            float r7 = r7 * r6
            int r6 = (int) r7
            int r3 = r3 + r6
            android.graphics.Rect r6 = r5.mRect
            if (r6 != 0) goto L3b
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r0, r1, r2, r3)
            return r6
        L3b:
            r6.set(r0, r1, r2, r3)
            android.graphics.Rect r6 = r5.mRect
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.RectEvaluator.evaluate2(float, android.graphics.Rect, android.graphics.Rect):android.graphics.Rect");
    }
}
