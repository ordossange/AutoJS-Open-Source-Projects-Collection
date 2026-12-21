package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: classes.dex */
class BaselineDimensionDependency extends DimensionDependency {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BaselineDimensionDependency(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BaselineDimensionDependency.<init>(androidx.constraintlayout.core.widgets.analyzer.WidgetRun):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void update(androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r1.run
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r2 = (androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) r2
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r2.baseline
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r0 = r1.run
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.widget
            int r0 = r0.getBaselineDistance()
            r2.margin = r0
            r2 = 1
            r1.resolved = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BaselineDimensionDependency.update(androidx.constraintlayout.core.widgets.analyzer.DependencyNode):void");
    }
}
