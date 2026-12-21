package androidx.transition;

/* JADX INFO: loaded from: classes.dex */
public class CircularPropagation extends VisibilityPropagation {
    private float mPropagationSpeed;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CircularPropagation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1077936128(0x40400000, float:3.0)
            r1.mPropagationSpeed = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CircularPropagation.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPropagationSpeed(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto Ld
            r1.mPropagationSpeed = r2
            return
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "propagationSpeed may not be 0"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CircularPropagation.setPropagationSpeed(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.TransitionPropagation
    public long getStartDelay(android.view.ViewGroup r9, androidx.transition.Transition r10, androidx.transition.TransitionValues r11, androidx.transition.TransitionValues r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r11 != 0) goto Lc
            if (r12 != 0) goto Lc
            return r0
        Lc:
            r2 = 1
            if (r12 == 0) goto L19
            int r3 = r8.getViewVisibility(r11)
            if (r3 != 0) goto L16
            goto L19
        L16:
            r11 = r12
            r12 = r2
            goto L1a
        L19:
            r12 = -1
        L1a:
            int r3 = r8.getViewX(r11)
            int r11 = r8.getViewY(r11)
            android.graphics.Rect r4 = r10.getEpicenter()
            if (r4 == 0) goto L31
            int r2 = r4.centerX()
            int r4 = r4.centerY()
            goto L5d
        L31:
            r4 = 2
            int[] r5 = new int[r4]
            r9.getLocationOnScreen(r5)
            r6 = 0
            r6 = r5[r6]
            int r7 = r9.getWidth()
            int r7 = r7 / r4
            int r6 = r6 + r7
            float r6 = (float) r6
            float r7 = r9.getTranslationX()
            float r6 = r6 + r7
            int r6 = java.lang.Math.round(r6)
            r2 = r5[r2]
            int r5 = r9.getHeight()
            int r5 = r5 / r4
            int r2 = r2 + r5
            float r2 = (float) r2
            float r4 = r9.getTranslationY()
            float r2 = r2 + r4
            int r4 = java.lang.Math.round(r2)
            r2 = r6
        L5d:
            float r3 = (float) r3
            float r11 = (float) r11
            float r2 = (float) r2
            float r4 = (float) r4
            float r11 = distance(r3, r11, r2, r4)
            int r2 = r9.getWidth()
            float r2 = (float) r2
            int r9 = r9.getHeight()
            float r9 = (float) r9
            r3 = 0
            float r9 = distance(r3, r3, r2, r9)
            float r11 = r11 / r9
            long r9 = r10.getDuration()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto L7f
            r9 = 300(0x12c, double:1.48E-321)
        L7f:
            long r0 = (long) r12
            long r9 = r9 * r0
            float r9 = (float) r9
            float r10 = r8.mPropagationSpeed
            float r9 = r9 / r10
            float r9 = r9 * r11
            int r9 = java.lang.Math.round(r9)
            long r9 = (long) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CircularPropagation.getStartDelay(android.view.ViewGroup, androidx.transition.Transition, androidx.transition.TransitionValues, androidx.transition.TransitionValues):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float distance(float r1, float r2, float r3, float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r3 = r3 - r1
            float r4 = r4 - r2
            float r3 = r3 * r3
            float r4 = r4 * r4
            float r3 = r3 + r4
            double r1 = (double) r3
            double r1 = java.lang.Math.sqrt(r1)
            float r1 = (float) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CircularPropagation.distance(float, float, float, float):float");
    }
}
