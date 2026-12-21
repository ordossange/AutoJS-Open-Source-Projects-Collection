package androidx.constraintlayout.core;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Metrics {
    public long additionalMeasures;
    public long barrierConnectionResolved;
    public long bfs;
    public long centerConnectionResolved;
    public long chainConnectionResolved;
    public long constraints;
    public long determineGroups;
    public long errors;
    public long extravariables;
    public long fullySolved;
    public long graphOptimizer;
    public long graphSolved;
    public long grouping;
    public long infeasibleDetermineGroups;
    public long iterations;
    public long lastTableSize;
    public long layouts;
    public long linearSolved;
    public long matchConnectionResolved;
    public long maxRows;
    public long maxTableSize;
    public long maxVariables;
    public long measuredMatchWidgets;
    public long measuredWidgets;
    public long measures;
    public long measuresLayoutDuration;
    public long measuresWidgetsDuration;
    public long measuresWrap;
    public long measuresWrapInfeasible;
    public long minimize;
    public long minimizeGoal;
    public long nonresolvedWidgets;
    public long oldresolvedWidgets;
    public long optimize;
    public long pivots;
    public ArrayList<String> problematicLayouts;
    public long resolutions;
    public long resolvedWidgets;
    public long simpleconstraints;
    public long slackvariables;
    public long tableSizeIncrease;
    public long variables;
    public long widgets;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Metrics() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.problematicLayouts = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.Metrics.<init>():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n*** Metrics ***\nmeasures: "
            r0.<init>(r1)
            long r1 = r3.measures
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\nmeasuresWrap: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.measuresWrap
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\nmeasuresWrapInfeasible: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.measuresWrapInfeasible
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\ndetermineGroups: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.determineGroups
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\ninfeasibleDetermineGroups: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.infeasibleDetermineGroups
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\ngraphOptimizer: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.graphOptimizer
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\nwidgets: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.widgets
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\ngraphSolved: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.graphSolved
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\nlinearSolved: "
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.linearSolved
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\n"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.Metrics.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reset() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.measures = r0
            r2.widgets = r0
            r2.additionalMeasures = r0
            r2.resolutions = r0
            r2.tableSizeIncrease = r0
            r2.maxTableSize = r0
            r2.lastTableSize = r0
            r2.maxVariables = r0
            r2.maxRows = r0
            r2.minimize = r0
            r2.minimizeGoal = r0
            r2.constraints = r0
            r2.simpleconstraints = r0
            r2.optimize = r0
            r2.iterations = r0
            r2.pivots = r0
            r2.bfs = r0
            r2.variables = r0
            r2.errors = r0
            r2.slackvariables = r0
            r2.extravariables = r0
            r2.fullySolved = r0
            r2.graphOptimizer = r0
            r2.graphSolved = r0
            r2.resolvedWidgets = r0
            r2.oldresolvedWidgets = r0
            r2.nonresolvedWidgets = r0
            r2.centerConnectionResolved = r0
            r2.matchConnectionResolved = r0
            r2.chainConnectionResolved = r0
            r2.barrierConnectionResolved = r0
            java.util.ArrayList<java.lang.String> r0 = r2.problematicLayouts
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.Metrics.reset():void");
    }
}
