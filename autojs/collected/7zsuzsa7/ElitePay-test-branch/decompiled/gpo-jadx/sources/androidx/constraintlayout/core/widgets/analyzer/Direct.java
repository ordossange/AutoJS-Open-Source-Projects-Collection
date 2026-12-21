package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;

/* JADX INFO: loaded from: classes.dex */
public class Direct {
    private static final boolean APPLY_MATCH_PARENT = false;
    private static final boolean DEBUG = false;
    private static final boolean EARLY_TERMINATION = true;
    private static int hcount;
    private static BasicMeasure.Measure measure;
    private static int vcount;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Direct() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.<init>():void");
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
            androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure r0 = new androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure
            r0.<init>()
            androidx.constraintlayout.core.widgets.analyzer.Direct.measure = r0
            r0 = 0
            androidx.constraintlayout.core.widgets.analyzer.Direct.hcount = r0
            androidx.constraintlayout.core.widgets.analyzer.Direct.vcount = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void solvingPass(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r13, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r14) {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solvingPass(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void solveBarrier(int r1, androidx.constraintlayout.core.widgets.Barrier r2, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r3, int r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.allSolved()
            if (r0 == 0) goto L18
            if (r4 != 0) goto L13
            int r1 = r1 + 1
            horizontalSolvingPass(r1, r2, r3, r5)
            goto L18
        L13:
            int r1 = r1 + 1
            verticalSolvingPass(r1, r2, r3)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solveBarrier(int, androidx.constraintlayout.core.widgets.Barrier, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String ls(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        Lb:
            if (r1 >= r3) goto L15
            java.lang.String r2 = "  "
            r0.append(r2)
            int r1 = r1 + 1
            goto Lb
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "+-("
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = ") "
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.ls(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void horizontalSolvingPass(int r16, androidx.constraintlayout.core.widgets.ConstraintWidget r17, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(int, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void verticalSolvingPass(int r16, androidx.constraintlayout.core.widgets.ConstraintWidget r17, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r18) {
        /*
            Method dump skipped, instruction units count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(int, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void solveHorizontalCenterConstraints(int r6, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r7, androidx.constraintlayout.core.widgets.ConstraintWidget r8, boolean r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r8.getHorizontalBiasPercent()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r8.mLeft
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.mTarget
            int r1 = r1.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r8.mRight
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.mTarget
            int r2 = r2.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r8.mLeft
            int r3 = r3.getMargin()
            int r3 = r3 + r1
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r8.mRight
            int r4 = r4.getMargin()
            int r4 = r2 - r4
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r1 != r2) goto L2e
            r0 = r5
            goto L30
        L2e:
            r1 = r3
            r2 = r4
        L30:
            int r3 = r8.getWidth()
            int r4 = r2 - r1
            int r4 = r4 - r3
            if (r1 <= r2) goto L3c
            int r4 = r1 - r2
            int r4 = r4 - r3
        L3c:
            if (r4 <= 0) goto L42
            float r4 = (float) r4
            float r0 = r0 * r4
            float r0 = r0 + r5
            goto L44
        L42:
            float r4 = (float) r4
            float r0 = r0 * r4
        L44:
            int r0 = (int) r0
            int r0 = r0 + r1
            int r4 = r0 + r3
            if (r1 <= r2) goto L4c
            int r4 = r0 - r3
        L4c:
            r8.setFinalHorizontal(r0, r4)
            int r6 = r6 + 1
            horizontalSolvingPass(r6, r8, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solveHorizontalCenterConstraints(int, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, androidx.constraintlayout.core.widgets.ConstraintWidget, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void solveVerticalCenterConstraints(int r6, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r7, androidx.constraintlayout.core.widgets.ConstraintWidget r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r8.getVerticalBiasPercent()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r8.mTop
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.mTarget
            int r1 = r1.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r8.mBottom
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.mTarget
            int r2 = r2.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r8.mTop
            int r3 = r3.getMargin()
            int r3 = r3 + r1
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r8.mBottom
            int r4 = r4.getMargin()
            int r4 = r2 - r4
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r1 != r2) goto L2e
            r0 = r5
            goto L30
        L2e:
            r1 = r3
            r2 = r4
        L30:
            int r3 = r8.getHeight()
            int r4 = r2 - r1
            int r4 = r4 - r3
            if (r1 <= r2) goto L3c
            int r4 = r1 - r2
            int r4 = r4 - r3
        L3c:
            if (r4 <= 0) goto L42
            float r4 = (float) r4
            float r0 = r0 * r4
            float r0 = r0 + r5
            goto L44
        L42:
            float r4 = (float) r4
            float r0 = r0 * r4
        L44:
            int r0 = (int) r0
            int r4 = r1 + r0
            int r5 = r4 + r3
            if (r1 <= r2) goto L4f
            int r4 = r1 - r0
            int r5 = r4 - r3
        L4f:
            r8.setFinalVertical(r4, r5)
            int r6 = r6 + 1
            verticalSolvingPass(r6, r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solveVerticalCenterConstraints(int, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, androidx.constraintlayout.core.widgets.ConstraintWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void solveHorizontalMatchConstraint(int r7, androidx.constraintlayout.core.widgets.ConstraintWidget r8, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r9, androidx.constraintlayout.core.widgets.ConstraintWidget r10, boolean r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r10.getHorizontalBiasPercent()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r10.mLeft
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.mTarget
            int r1 = r1.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r10.mLeft
            int r2 = r2.getMargin()
            int r1 = r1 + r2
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r10.mRight
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.mTarget
            int r2 = r2.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r10.mRight
            int r3 = r3.getMargin()
            int r2 = r2 - r3
            if (r2 < r1) goto L7c
            int r3 = r10.getWidth()
            int r4 = r10.getVisibility()
            r5 = 8
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r4 == r5) goto L6c
            int r4 = r10.mMatchConstraintDefaultWidth
            r5 = 2
            if (r4 != r5) goto L56
            boolean r3 = r8 instanceof androidx.constraintlayout.core.widgets.ConstraintWidgetContainer
            if (r3 == 0) goto L45
            int r8 = r8.getWidth()
            goto L4d
        L45:
            androidx.constraintlayout.core.widgets.ConstraintWidget r8 = r8.getParent()
            int r8 = r8.getWidth()
        L4d:
            float r3 = r10.getHorizontalBiasPercent()
            float r3 = r3 * r6
            float r8 = (float) r8
            float r3 = r3 * r8
            int r3 = (int) r3
            goto L5c
        L56:
            int r8 = r10.mMatchConstraintDefaultWidth
            if (r8 != 0) goto L5c
            int r3 = r2 - r1
        L5c:
            int r8 = r10.mMatchConstraintMinWidth
            int r3 = java.lang.Math.max(r8, r3)
            int r8 = r10.mMatchConstraintMaxWidth
            if (r8 <= 0) goto L6c
            int r8 = r10.mMatchConstraintMaxWidth
            int r3 = java.lang.Math.min(r8, r3)
        L6c:
            int r2 = r2 - r1
            int r2 = r2 - r3
            float r8 = (float) r2
            float r0 = r0 * r8
            float r0 = r0 + r6
            int r8 = (int) r0
            int r1 = r1 + r8
            int r3 = r3 + r1
            r10.setFinalHorizontal(r1, r3)
            int r7 = r7 + 1
            horizontalSolvingPass(r7, r10, r9, r11)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solveHorizontalMatchConstraint(int, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, androidx.constraintlayout.core.widgets.ConstraintWidget, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void solveVerticalMatchConstraint(int r7, androidx.constraintlayout.core.widgets.ConstraintWidget r8, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer r9, androidx.constraintlayout.core.widgets.ConstraintWidget r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r10.getVerticalBiasPercent()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r10.mTop
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.mTarget
            int r1 = r1.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r10.mTop
            int r2 = r2.getMargin()
            int r1 = r1 + r2
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r10.mBottom
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.mTarget
            int r2 = r2.getFinalValue()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r10.mBottom
            int r3 = r3.getMargin()
            int r2 = r2 - r3
            if (r2 < r1) goto L79
            int r3 = r10.getHeight()
            int r4 = r10.getVisibility()
            r5 = 8
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r4 == r5) goto L69
            int r4 = r10.mMatchConstraintDefaultHeight
            r5 = 2
            if (r4 != r5) goto L53
            boolean r3 = r8 instanceof androidx.constraintlayout.core.widgets.ConstraintWidgetContainer
            if (r3 == 0) goto L45
            int r8 = r8.getHeight()
            goto L4d
        L45:
            androidx.constraintlayout.core.widgets.ConstraintWidget r8 = r8.getParent()
            int r8 = r8.getHeight()
        L4d:
            float r3 = r0 * r6
            float r8 = (float) r8
            float r3 = r3 * r8
            int r3 = (int) r3
            goto L59
        L53:
            int r8 = r10.mMatchConstraintDefaultHeight
            if (r8 != 0) goto L59
            int r3 = r2 - r1
        L59:
            int r8 = r10.mMatchConstraintMinHeight
            int r3 = java.lang.Math.max(r8, r3)
            int r8 = r10.mMatchConstraintMaxHeight
            if (r8 <= 0) goto L69
            int r8 = r10.mMatchConstraintMaxHeight
            int r3 = java.lang.Math.min(r8, r3)
        L69:
            int r2 = r2 - r1
            int r2 = r2 - r3
            float r8 = (float) r2
            float r0 = r0 * r8
            float r0 = r0 + r6
            int r8 = (int) r0
            int r1 = r1 + r8
            int r3 = r3 + r1
            r10.setFinalVertical(r1, r3)
            int r7 = r7 + 1
            verticalSolvingPass(r7, r10, r9)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solveVerticalMatchConstraint(int, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer, androidx.constraintlayout.core.widgets.ConstraintWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean canMeasure(int r5, androidx.constraintlayout.core.widgets.ConstraintWidget r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = r6.getHorizontalDimensionBehaviour()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r6.getVerticalDimensionBehaviour()
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r6.getParent()
            if (r1 == 0) goto L1a
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r6.getParent()
            androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r1 = (androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) r1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            if (r1 == 0) goto L23
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = r1.getHorizontalDimensionBehaviour()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
        L23:
            if (r1 == 0) goto L2b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r1.getVerticalDimensionBehaviour()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
        L2b:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r2 = 0
            r3 = 0
            r4 = 1
            if (r5 == r1) goto L65
            boolean r1 = r6.isResolvedHorizontally()
            if (r1 != 0) goto L65
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r5 == r1) goto L65
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r1) goto L50
            int r1 = r6.mMatchConstraintDefaultWidth
            if (r1 != 0) goto L50
            float r1 = r6.mDimensionRatio
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L50
            boolean r1 = r6.hasDanglingDimension(r3)
            if (r1 != 0) goto L65
        L50:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r1) goto L63
            int r5 = r6.mMatchConstraintDefaultWidth
            if (r5 != r4) goto L63
            int r5 = r6.getWidth()
            boolean r5 = r6.hasResolvedTargets(r3, r5)
            if (r5 == 0) goto L63
            goto L65
        L63:
            r5 = r3
            goto L66
        L65:
            r5 = r4
        L66:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r0 == r1) goto L9d
            boolean r1 = r6.isResolvedVertically()
            if (r1 != 0) goto L9d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r0 == r1) goto L9d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L88
            int r1 = r6.mMatchConstraintDefaultHeight
            if (r1 != 0) goto L88
            float r1 = r6.mDimensionRatio
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L88
            boolean r1 = r6.hasDanglingDimension(r4)
            if (r1 != 0) goto L9d
        L88:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L9b
            int r0 = r6.mMatchConstraintDefaultHeight
            if (r0 != r4) goto L9b
            int r0 = r6.getHeight()
            boolean r0 = r6.hasResolvedTargets(r4, r0)
            if (r0 == 0) goto L9b
            goto L9d
        L9b:
            r0 = r3
            goto L9e
        L9d:
            r0 = r4
        L9e:
            float r6 = r6.mDimensionRatio
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 <= 0) goto La9
            if (r5 != 0) goto La8
            if (r0 == 0) goto La9
        La8:
            return r4
        La9:
            if (r5 == 0) goto Lae
            if (r0 == 0) goto Lae
            r3 = r4
        Lae:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(int, androidx.constraintlayout.core.widgets.ConstraintWidget):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean solveChain(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r20, androidx.constraintlayout.core.LinearSystem r21, int r22, int r23, androidx.constraintlayout.core.widgets.ChainHead r24, boolean r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.Direct.solveChain(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, androidx.constraintlayout.core.LinearSystem, int, int, androidx.constraintlayout.core.widgets.ChainHead, boolean, boolean, boolean):boolean");
    }
}
