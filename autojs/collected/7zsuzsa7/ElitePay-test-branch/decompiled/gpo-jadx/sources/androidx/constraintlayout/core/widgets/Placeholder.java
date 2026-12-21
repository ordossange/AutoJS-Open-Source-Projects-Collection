package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends VirtualLayout {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Placeholder() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Placeholder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    public void measure(int r6, int r7, int r8, int r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getPaddingLeft()
            int r1 = r5.getPaddingRight()
            int r2 = r5.getPaddingTop()
            int r3 = r5.getPaddingBottom()
            int r0 = r0 + r1
            int r2 = r2 + r3
            int r1 = r5.mWidgetsCount
            r3 = 0
            if (r1 <= 0) goto L2e
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r1 = r5.mWidgets
            r1 = r1[r3]
            int r1 = r1.getWidth()
            int r0 = r0 + r1
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r1 = r5.mWidgets
            r1 = r1[r3]
            int r1 = r1.getHeight()
            int r2 = r2 + r1
        L2e:
            int r1 = r5.getMinWidth()
            int r0 = java.lang.Math.max(r1, r0)
            int r1 = r5.getMinHeight()
            int r1 = java.lang.Math.max(r1, r2)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r6 != r4) goto L45
            goto L51
        L45:
            if (r6 != r2) goto L4c
            int r7 = java.lang.Math.min(r0, r7)
            goto L51
        L4c:
            if (r6 != 0) goto L50
            r7 = r0
            goto L51
        L50:
            r7 = r3
        L51:
            if (r8 != r4) goto L54
            goto L60
        L54:
            if (r8 != r2) goto L5b
            int r9 = java.lang.Math.min(r1, r9)
            goto L60
        L5b:
            if (r8 != 0) goto L5f
            r9 = r1
            goto L60
        L5f:
            r9 = r3
        L60:
            r5.setMeasure(r7, r9)
            r5.setWidth(r7)
            r5.setHeight(r9)
            int r6 = r5.mWidgetsCount
            if (r6 <= 0) goto L6e
            r3 = 1
        L6e:
            r5.needsCallbackFromSolver(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Placeholder.measure(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void addToSolver(androidx.constraintlayout.core.LinearSystem r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.addToSolver(r2, r3)
            int r2 = r1.mWidgetsCount
            if (r2 <= 0) goto L30
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r2 = r1.mWidgets
            r3 = 0
            r2 = r2[r3]
            r2.resetAllConstraints()
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            r2.connect(r3, r1, r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            r2.connect(r3, r1, r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            r2.connect(r3, r1, r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            r2.connect(r3, r1, r0)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Placeholder.addToSolver(androidx.constraintlayout.core.LinearSystem, boolean):void");
    }
}
