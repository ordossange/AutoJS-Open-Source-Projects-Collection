package androidx.transition;

/* JADX INFO: loaded from: classes.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {
    private static final String PROPNAME_VIEW_CENTER = "android:visibilityPropagation:center";
    private static final String PROPNAME_VISIBILITY = "android:visibilityPropagation:visibility";
    private static final String[] VISIBILITY_PROPAGATION_VALUES;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public VisibilityPropagation() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.<init>():void");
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
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "android:visibilityPropagation:visibility"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "android:visibilityPropagation:center"
            r0[r1] = r2
            androidx.transition.VisibilityPropagation.VISIBILITY_PROPAGATION_VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.<clinit>():void");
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
    public void captureValues(androidx.transition.TransitionValues r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r7.view
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.values
            java.lang.String r2 = "android:visibility:visibility"
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L1b
            int r1 = r0.getVisibility()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L1b:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.values
            java.lang.String r3 = "android:visibilityPropagation:visibility"
            r2.put(r3, r1)
            r1 = 2
            int[] r2 = new int[r1]
            r0.getLocationOnScreen(r2)
            r3 = 0
            r4 = r2[r3]
            float r5 = r0.getTranslationX()
            int r5 = java.lang.Math.round(r5)
            int r4 = r4 + r5
            r2[r3] = r4
            int r5 = r0.getWidth()
            int r5 = r5 / r1
            int r4 = r4 + r5
            r2[r3] = r4
            r3 = 1
            r4 = r2[r3]
            float r5 = r0.getTranslationY()
            int r5 = java.lang.Math.round(r5)
            int r4 = r4 + r5
            r2[r3] = r4
            int r0 = r0.getHeight()
            int r0 = r0 / r1
            int r4 = r4 + r0
            r2[r3] = r4
            java.util.Map<java.lang.String, java.lang.Object> r7 = r7.values
            java.lang.String r0 = "android:visibilityPropagation:center"
            r7.put(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.captureValues(androidx.transition.TransitionValues):void");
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
    public java.lang.String[] getPropagationProperties() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = androidx.transition.VisibilityPropagation.VISIBILITY_PROPAGATION_VALUES
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.getPropagationProperties():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getViewVisibility(androidx.transition.TransitionValues r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            if (r3 != 0) goto La
            return r0
        La:
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.values
            java.lang.String r1 = "android:visibilityPropagation:visibility"
            java.lang.Object r3 = r3.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 != 0) goto L17
            return r0
        L17:
            int r3 = r3.intValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.getViewVisibility(androidx.transition.TransitionValues):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getViewX(androidx.transition.TransitionValues r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = getViewCoordinate(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.getViewX(androidx.transition.TransitionValues):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getViewY(androidx.transition.TransitionValues r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = getViewCoordinate(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.getViewY(androidx.transition.TransitionValues):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getViewCoordinate(androidx.transition.TransitionValues r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r2 != 0) goto L9
            return r0
        L9:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.values
            java.lang.String r1 = "android:visibilityPropagation:center"
            java.lang.Object r2 = r2.get(r1)
            int[] r2 = (int[]) r2
            int[] r2 = (int[]) r2
            if (r2 != 0) goto L18
            return r0
        L18:
            r2 = r2[r3]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.VisibilityPropagation.getViewCoordinate(androidx.transition.TransitionValues, int):int");
    }
}
