package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BasicMeasure {
    public static final int AT_MOST = Integer.MIN_VALUE;
    private static final boolean DEBUG = false;
    public static final int EXACTLY = 1073741824;
    public static final int FIXED = -3;
    public static final int MATCH_PARENT = -1;
    private static final int MODE_SHIFT = 30;
    public static final int UNSPECIFIED = 0;
    public static final int WRAP_CONTENT = -2;
    private ConstraintWidgetContainer constraintWidgetContainer;
    private Measure mMeasure;
    private final ArrayList<ConstraintWidget> mVariableDimensionsWidgets;

    public interface Measurer {
        void didMeasures();

        void measure(ConstraintWidget constraintWidget, Measure measure);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateHierarchy(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r5.mVariableDimensionsWidgets
            r0.clear()
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r6.mChildren
            int r0 = r0.size()
            r1 = 0
        L11:
            if (r1 >= r0) goto L33
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r2 = r6.mChildren
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r2.getHorizontalDimensionBehaviour()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 == r4) goto L2b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r2.getVerticalDimensionBehaviour()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r4) goto L30
        L2b:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r3 = r5.mVariableDimensionsWidgets
            r3.add(r2)
        L30:
            int r1 = r1 + 1
            goto L11
        L33:
            r6.invalidateGraph()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.updateHierarchy(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BasicMeasure(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r2) {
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
            r1.mVariableDimensionsWidgets = r0
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = new androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure
            r0.<init>()
            r1.mMeasure = r0
            r1.constraintWidgetContainer = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.<init>(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void measureChildren(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.measureChildren(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void solveLinearSystem(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r3, java.lang.String r4, int r5, int r6, int r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r3.getMinWidth()
            int r0 = r3.getMinHeight()
            r1 = 0
            r3.setMinWidth(r1)
            r3.setMinHeight(r1)
            r3.setWidth(r6)
            r3.setHeight(r7)
            r3.setMinWidth(r4)
            r3.setMinHeight(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r3 = r2.constraintWidgetContainer
            r3.setPass(r5)
            androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r3 = r2.constraintWidgetContainer
            r3.layout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.solveLinearSystem(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, java.lang.String, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long solverMeasure(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r24, int r25, int r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.solverMeasure(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, int, int, int, int, int, int, int, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean measure(androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r5, androidx.constraintlayout.core.widgets.ConstraintWidget r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r6.getHorizontalDimensionBehaviour()
            r0.horizontalBehavior = r1
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r6.getVerticalDimensionBehaviour()
            r0.verticalBehavior = r1
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            int r1 = r6.getWidth()
            r0.horizontalDimension = r1
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            int r1 = r6.getHeight()
            r0.verticalDimension = r1
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            r1 = 0
            r0.measuredNeedsSolverPass = r1
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            r0.measureStrategy = r7
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r7 = r4.mMeasure
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = r7.horizontalBehavior
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            r2 = 1
            if (r7 != r0) goto L39
            r7 = r2
            goto L3a
        L39:
            r7 = r1
        L3a:
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = r4.mMeasure
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r0.verticalBehavior
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r3) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r1
        L45:
            r3 = 0
            if (r7 == 0) goto L50
            float r7 = r6.mDimensionRatio
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 <= 0) goto L50
            r7 = r2
            goto L51
        L50:
            r7 = r1
        L51:
            if (r0 == 0) goto L5b
            float r0 = r6.mDimensionRatio
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5b
            r0 = r2
            goto L5c
        L5b:
            r0 = r1
        L5c:
            r3 = 4
            if (r7 == 0) goto L6b
            int[] r7 = r6.mResolvedMatchConstraintDefault
            r7 = r7[r1]
            if (r7 != r3) goto L6b
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r7 = r4.mMeasure
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r7.horizontalBehavior = r1
        L6b:
            if (r0 == 0) goto L79
            int[] r7 = r6.mResolvedMatchConstraintDefault
            r7 = r7[r2]
            if (r7 != r3) goto L79
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r7 = r4.mMeasure
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r7.verticalBehavior = r0
        L79:
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r7 = r4.mMeasure
            r5.measure(r6, r7)
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r5 = r4.mMeasure
            int r5 = r5.measuredWidth
            r6.setWidth(r5)
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r5 = r4.mMeasure
            int r5 = r5.measuredHeight
            r6.setHeight(r5)
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r5 = r4.mMeasure
            boolean r5 = r5.measuredHasBaseline
            r6.setHasBaseline(r5)
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r5 = r4.mMeasure
            int r5 = r5.measuredBaseline
            r6.setBaselineDistance(r5)
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r5 = r4.mMeasure
            int r6 = androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measure.SELF_DIMENSIONS
            r5.measureStrategy = r6
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r5 = r4.mMeasure
            boolean r5 = r5.measuredNeedsSolverPass
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.measure(androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, androidx.constraintlayout.core.widgets.ConstraintWidget, int):boolean");
    }

    public static class Measure {
        public static int SELF_DIMENSIONS = 0;
        public static int TRY_GIVEN_DIMENSIONS = 1;
        public static int USE_GIVEN_DIMENSIONS = 2;
        public ConstraintWidget.DimensionBehaviour horizontalBehavior;
        public int horizontalDimension;
        public int measureStrategy;
        public int measuredBaseline;
        public boolean measuredHasBaseline;
        public int measuredHeight;
        public boolean measuredNeedsSolverPass;
        public int measuredWidth;
        public ConstraintWidget.DimensionBehaviour verticalBehavior;
        public int verticalDimension;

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
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measure.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Measure() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measure.<init>():void");
        }
    }
}
