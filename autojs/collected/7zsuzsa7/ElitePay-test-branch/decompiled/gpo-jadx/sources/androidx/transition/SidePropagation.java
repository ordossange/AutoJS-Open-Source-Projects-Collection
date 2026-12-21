package androidx.transition;

/* JADX INFO: loaded from: classes.dex */
public class SidePropagation extends VisibilityPropagation {
    private float mPropagationSpeed;
    private int mSide;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SidePropagation() {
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
            r0 = 80
            r1.mSide = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.SidePropagation.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSide(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSide = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.SidePropagation.setSide(int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.SidePropagation.setPropagationSpeed(float):void");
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
    public long getStartDelay(android.view.ViewGroup r17, androidx.transition.Transition r18, androidx.transition.TransitionValues r19, androidx.transition.TransitionValues r20) {
        /*
            r16 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r10 = r16
            r0 = r19
            r11 = 0
            if (r0 != 0) goto L10
            if (r20 != 0) goto L10
            return r11
        L10:
            android.graphics.Rect r1 = r18.getEpicenter()
            r2 = 1
            if (r20 == 0) goto L22
            int r3 = r10.getViewVisibility(r0)
            if (r3 != 0) goto L1e
            goto L22
        L1e:
            r0 = r20
            r13 = r2
            goto L24
        L22:
            r3 = -1
            r13 = r3
        L24:
            int r3 = r10.getViewX(r0)
            int r4 = r10.getViewY(r0)
            r0 = 2
            int[] r5 = new int[r0]
            r14 = r17
            r14.getLocationOnScreen(r5)
            r6 = 0
            r6 = r5[r6]
            float r7 = r17.getTranslationX()
            int r7 = java.lang.Math.round(r7)
            int r6 = r6 + r7
            r2 = r5[r2]
            float r5 = r17.getTranslationY()
            int r5 = java.lang.Math.round(r5)
            int r7 = r2 + r5
            int r2 = r17.getWidth()
            int r8 = r6 + r2
            int r2 = r17.getHeight()
            int r9 = r7 + r2
            if (r1 == 0) goto L65
            int r0 = r1.centerX()
            int r1 = r1.centerY()
            r5 = r0
            r15 = r1
            goto L6d
        L65:
            int r1 = r6 + r8
            int r1 = r1 / r0
            int r2 = r7 + r9
            int r2 = r2 / r0
            r5 = r1
            r15 = r2
        L6d:
            r0 = r16
            r1 = r17
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r15
            int r0 = r0.distance(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            float r0 = (float) r0
            int r1 = r16.getMaxDistance(r17)
            float r1 = (float) r1
            float r0 = r0 / r1
            long r1 = r18.getDuration()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 >= 0) goto L8a
            r1 = 300(0x12c, double:1.48E-321)
        L8a:
            long r3 = (long) r13
            long r1 = r1 * r3
            float r1 = (float) r1
            float r2 = r10.mPropagationSpeed
            float r1 = r1 / r2
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            long r0 = (long) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.SidePropagation.getStartDelay(android.view.ViewGroup, androidx.transition.Transition, androidx.transition.TransitionValues, androidx.transition.TransitionValues):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int distance(android.view.View r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mSide
            r1 = 8388611(0x800003, float:1.1754948E-38)
            r2 = 1
            r3 = 5
            r4 = 3
            if (r0 != r1) goto L19
            int r6 = androidx.core.view.ViewCompat.getLayoutDirection(r6)
            if (r6 != r2) goto L17
        L15:
            r0 = r3
            goto L25
        L17:
            r0 = r4
            goto L25
        L19:
            r1 = 8388613(0x800005, float:1.175495E-38)
            if (r0 != r1) goto L25
            int r6 = androidx.core.view.ViewCompat.getLayoutDirection(r6)
            if (r6 != r2) goto L15
            goto L17
        L25:
            if (r0 == r4) goto L4b
            if (r0 == r3) goto L43
            r6 = 48
            if (r0 == r6) goto L3b
            r6 = 80
            if (r0 == r6) goto L33
            r6 = 0
            goto L52
        L33:
            int r8 = r8 - r12
            int r9 = r9 - r7
            int r6 = java.lang.Math.abs(r9)
            int r6 = r6 + r8
            goto L52
        L3b:
            int r14 = r14 - r8
            int r9 = r9 - r7
            int r6 = java.lang.Math.abs(r9)
            int r6 = r6 + r14
            goto L52
        L43:
            int r7 = r7 - r11
            int r10 = r10 - r8
            int r6 = java.lang.Math.abs(r10)
            int r6 = r6 + r7
            goto L52
        L4b:
            int r13 = r13 - r7
            int r10 = r10 - r8
            int r6 = java.lang.Math.abs(r10)
            int r6 = r6 + r13
        L52:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.SidePropagation.distance(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getMaxDistance(android.view.ViewGroup r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mSide
            r1 = 3
            if (r0 == r1) goto L1c
            r1 = 5
            if (r0 == r1) goto L1c
            r1 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 == r1) goto L1c
            r1 = 8388613(0x800005, float:1.175495E-38)
            if (r0 == r1) goto L1c
            int r3 = r3.getHeight()
            return r3
        L1c:
            int r3 = r3.getWidth()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.SidePropagation.getMaxDistance(android.view.ViewGroup):int");
    }
}
