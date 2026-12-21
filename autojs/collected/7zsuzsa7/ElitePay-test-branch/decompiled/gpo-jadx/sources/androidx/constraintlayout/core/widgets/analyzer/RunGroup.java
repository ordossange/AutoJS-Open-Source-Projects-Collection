package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class RunGroup {
    public static final int BASELINE = 2;
    public static final int END = 1;
    public static final int START = 0;
    public static int index;
    int direction;
    public boolean dual;
    WidgetRun firstRun;
    int groupIndex;
    WidgetRun lastRun;
    public int position;
    ArrayList<WidgetRun> runs;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RunGroup(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.position = r0
            r1.dual = r0
            r0 = 0
            r1.firstRun = r0
            r1.lastRun = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.runs = r0
            int r0 = androidx.constraintlayout.core.widgets.analyzer.RunGroup.index
            r1.groupIndex = r0
            int r0 = r0 + 1
            androidx.constraintlayout.core.widgets.analyzer.RunGroup.index = r0
            r1.firstRun = r2
            r1.lastRun = r2
            r1.direction = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.<init>(androidx.constraintlayout.core.widgets.analyzer.WidgetRun, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void add(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r0 = r1.runs
            r0.add(r2)
            r1.lastRun = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.add(androidx.constraintlayout.core.widgets.analyzer.WidgetRun):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long traverseStart(androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9, long r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r0 = r9.run
            boolean r1 = r0 instanceof androidx.constraintlayout.core.widgets.analyzer.HelperReferences
            if (r1 == 0) goto Lc
            return r10
        Lc:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r1 = r9.dependencies
            int r1 = r1.size()
            r2 = 0
            r3 = r10
        L14:
            if (r2 >= r1) goto L38
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r5 = r9.dependencies
            java.lang.Object r5 = r5.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.Dependency r5 = (androidx.constraintlayout.core.widgets.analyzer.Dependency) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            if (r6 == 0) goto L35
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r5
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r6 = r5.run
            if (r6 != r0) goto L29
            goto L35
        L29:
            int r6 = r5.margin
            long r6 = (long) r6
            long r6 = r6 + r10
            long r5 = r8.traverseStart(r5, r6)
            long r3 = java.lang.Math.max(r3, r5)
        L35:
            int r2 = r2 + 1
            goto L14
        L38:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r0.start
            if (r9 != r1) goto L55
            long r1 = r0.getWrapDimension()
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r0.end
            long r10 = r10 + r1
            long r1 = r8.traverseStart(r9, r10)
            long r1 = java.lang.Math.max(r3, r1)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r0.end
            int r9 = r9.margin
            long r3 = (long) r9
            long r10 = r10 - r3
            long r3 = java.lang.Math.max(r1, r10)
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.traverseStart(androidx.constraintlayout.core.widgets.analyzer.DependencyNode, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long traverseEnd(androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9, long r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r0 = r9.run
            boolean r1 = r0 instanceof androidx.constraintlayout.core.widgets.analyzer.HelperReferences
            if (r1 == 0) goto Lc
            return r10
        Lc:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r1 = r9.dependencies
            int r1 = r1.size()
            r2 = 0
            r3 = r10
        L14:
            if (r2 >= r1) goto L38
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r5 = r9.dependencies
            java.lang.Object r5 = r5.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.Dependency r5 = (androidx.constraintlayout.core.widgets.analyzer.Dependency) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            if (r6 == 0) goto L35
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r5
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r6 = r5.run
            if (r6 != r0) goto L29
            goto L35
        L29:
            int r6 = r5.margin
            long r6 = (long) r6
            long r6 = r6 + r10
            long r5 = r8.traverseEnd(r5, r6)
            long r3 = java.lang.Math.min(r3, r5)
        L35:
            int r2 = r2 + 1
            goto L14
        L38:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r0.end
            if (r9 != r1) goto L55
            long r1 = r0.getWrapDimension()
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r0.start
            long r10 = r10 - r1
            long r1 = r8.traverseEnd(r9, r10)
            long r1 = java.lang.Math.min(r3, r1)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r0.start
            int r9 = r9.margin
            long r3 = (long) r9
            long r10 = r10 - r3
            long r3 = java.lang.Math.min(r1, r10)
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.traverseEnd(androidx.constraintlayout.core.widgets.analyzer.DependencyNode, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long computeWrapSize(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r11, int r12) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.computeWrapSize(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean defineTerminalWidget(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r6.widget
            boolean[] r0 = r0.isTerminalWidget
            boolean r0 = r0[r7]
            r1 = 0
            if (r0 != 0) goto Lf
            return r1
        Lf:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r6.start
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r0 = r0.dependencies
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.Dependency r2 = (androidx.constraintlayout.core.widgets.analyzer.Dependency) r2
            boolean r3 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            if (r3 == 0) goto L17
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = r2.run
            if (r3 != r6) goto L2e
            goto L17
        L2e:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = r2.run
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r3.start
            if (r2 != r3) goto L17
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.ChainRun
            if (r3 == 0) goto L51
            r3 = r6
            androidx.constraintlayout.core.widgets.analyzer.ChainRun r3 = (androidx.constraintlayout.core.widgets.analyzer.ChainRun) r3
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r3 = r3.widgets
            java.util.Iterator r3 = r3.iterator()
        L41:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5b
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r4
            r5.defineTerminalWidget(r4, r7)
            goto L41
        L51:
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.HelperReferences
            if (r3 != 0) goto L5b
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r6.widget
            boolean[] r3 = r3.isTerminalWidget
            r3[r7] = r1
        L5b:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r2.run
            r5.defineTerminalWidget(r2, r7)
            goto L17
        L61:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r6.end
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r0 = r0.dependencies
            java.util.Iterator r0 = r0.iterator()
        L69:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lb3
            java.lang.Object r2 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.Dependency r2 = (androidx.constraintlayout.core.widgets.analyzer.Dependency) r2
            boolean r3 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            if (r3 == 0) goto L69
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = r2.run
            if (r3 != r6) goto L80
            goto L69
        L80:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = r2.run
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r3.start
            if (r2 != r3) goto L69
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.ChainRun
            if (r3 == 0) goto La3
            r3 = r6
            androidx.constraintlayout.core.widgets.analyzer.ChainRun r3 = (androidx.constraintlayout.core.widgets.analyzer.ChainRun) r3
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r3 = r3.widgets
            java.util.Iterator r3 = r3.iterator()
        L93:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r4
            r5.defineTerminalWidget(r4, r7)
            goto L93
        La3:
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.HelperReferences
            if (r3 != 0) goto Lad
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r6.widget
            boolean[] r3 = r3.isTerminalWidget
            r3[r7] = r1
        Lad:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r2.run
            r5.defineTerminalWidget(r2, r7)
            goto L69
        Lb3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.defineTerminalWidget(androidx.constraintlayout.core.widgets.analyzer.WidgetRun, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void defineTerminalWidgets(boolean r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L11
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r1.firstRun
            boolean r0 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun
            if (r0 == 0) goto L11
            r0 = 0
            r1.defineTerminalWidget(r2, r0)
        L11:
            if (r3 == 0) goto L1d
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r1.firstRun
            boolean r3 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun
            if (r3 == 0) goto L1d
            r3 = 1
            r1.defineTerminalWidget(r2, r3)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.RunGroup.defineTerminalWidgets(boolean, boolean):void");
    }
}
