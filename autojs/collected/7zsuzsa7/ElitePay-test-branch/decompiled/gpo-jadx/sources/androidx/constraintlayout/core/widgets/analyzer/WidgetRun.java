package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements Dependency {
    DimensionDependency dimension;
    protected ConstraintWidget.DimensionBehaviour dimensionBehavior;
    public DependencyNode end;
    protected RunType mRunType;
    public int matchConstraintsType;
    public int orientation;
    boolean resolved;
    RunGroup runGroup;
    public DependencyNode start;
    ConstraintWidget widget;

    abstract void apply();

    abstract void applyToWidget();

    abstract void clear();

    abstract void reset();

    abstract boolean supportsWrapComputation();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(androidx.constraintlayout.core.widgets.analyzer.Dependency r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.update(androidx.constraintlayout.core.widgets.analyzer.Dependency):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void updateRunEnd(androidx.constraintlayout.core.widgets.analyzer.Dependency r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.updateRunEnd(androidx.constraintlayout.core.widgets.analyzer.Dependency):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void updateRunStart(androidx.constraintlayout.core.widgets.analyzer.Dependency r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.updateRunStart(androidx.constraintlayout.core.widgets.analyzer.Dependency):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WidgetRun(androidx.constraintlayout.core.widgets.ConstraintWidget r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = new androidx.constraintlayout.core.widgets.analyzer.DimensionDependency
            r0.<init>(r1)
            r1.dimension = r0
            r0 = 0
            r1.orientation = r0
            r1.resolved = r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            r0.<init>(r1)
            r1.start = r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            r0.<init>(r1)
            r1.end = r0
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.NONE
            r1.mRunType = r0
            r1.widget = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.<init>(androidx.constraintlayout.core.widgets.ConstraintWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isDimensionResolved() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r1.dimension
            boolean r0 = r0.resolved
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.isDimensionResolved():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCenterConnection() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r5.start
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.targets
            int r0 = r0.size()
            r1 = 0
            r2 = r1
            r3 = r2
        L10:
            if (r2 >= r0) goto L25
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r5.start
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r4 = r4.targets
            java.lang.Object r4 = r4.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r4
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4 = r4.run
            if (r4 == r5) goto L22
            int r3 = r3 + 1
        L22:
            int r2 = r2 + 1
            goto L10
        L25:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r5.end
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.targets
            int r0 = r0.size()
            r2 = r1
        L2e:
            if (r2 >= r0) goto L43
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r5.end
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r4 = r4.targets
            java.lang.Object r4 = r4.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r4
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4 = r4.run
            if (r4 == r5) goto L40
            int r3 = r3 + 1
        L40:
            int r2 = r2 + 1
            goto L2e
        L43:
            r0 = 2
            if (r3 < r0) goto L47
            r1 = 1
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.isCenterConnection():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long wrapSize(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r4.dimension
            boolean r0 = r0.resolved
            if (r0 == 0) goto L30
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r4.dimension
            int r0 = r0.value
            long r0 = (long) r0
            boolean r2 = r4.isCenterConnection()
            if (r2 == 0) goto L22
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.start
            int r5 = r5.margin
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r4.end
            int r2 = r2.margin
            int r5 = r5 - r2
        L1f:
            long r2 = (long) r5
            long r0 = r0 + r2
            goto L2f
        L22:
            if (r5 != 0) goto L29
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.start
            int r5 = r5.margin
            goto L1f
        L29:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.end
            int r5 = r5.margin
            long r2 = (long) r5
            long r0 = r0 - r2
        L2f:
            return r0
        L30:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.wrapSize(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final androidx.constraintlayout.core.widgets.analyzer.DependencyNode getTarget(androidx.constraintlayout.core.widgets.ConstraintAnchor r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r4.mTarget
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r4.mTarget
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.mOwner
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.mTarget
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = r4.mType
            int[] r2 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type
            int r4 = r4.ordinal()
            r4 = r2[r4]
            r2 = 1
            if (r4 == r2) goto L3f
            r2 = 2
            if (r4 == r2) goto L3a
            r2 = 3
            if (r4 == r2) goto L35
            r2 = 4
            if (r4 == r2) goto L30
            r2 = 5
            if (r4 == r2) goto L2b
            goto L43
        L2b:
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r4 = r0.verticalRun
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.end
            goto L43
        L30:
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r4 = r0.verticalRun
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.baseline
            goto L43
        L35:
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r4 = r0.verticalRun
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.start
            goto L43
        L3a:
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r4 = r0.horizontalRun
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.end
            goto L43
        L3f:
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r4 = r0.horizontalRun
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.start
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.getTarget(androidx.constraintlayout.core.widgets.ConstraintAnchor):androidx.constraintlayout.core.widgets.analyzer.DependencyNode");
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.WidgetRun$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;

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
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type[] r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = r0
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type     // Catch: java.lang.NoSuchFieldError -> L22
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type     // Catch: java.lang.NoSuchFieldError -> L2d
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type     // Catch: java.lang.NoSuchFieldError -> L38
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type     // Catch: java.lang.NoSuchFieldError -> L43
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void updateRunCenter(androidx.constraintlayout.core.widgets.analyzer.Dependency r5, androidx.constraintlayout.core.widgets.ConstraintAnchor r6, androidx.constraintlayout.core.widgets.ConstraintAnchor r7, int r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.getTarget(r6)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r4.getTarget(r7)
            boolean r1 = r5.resolved
            if (r1 == 0) goto L82
            boolean r1 = r0.resolved
            if (r1 != 0) goto L16
            goto L82
        L16:
            int r1 = r5.value
            int r6 = r6.getMargin()
            int r1 = r1 + r6
            int r6 = r0.value
            int r7 = r7.getMargin()
            int r6 = r6 - r7
            int r7 = r6 - r1
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r2 = r4.dimension
            boolean r2 = r2.resolved
            if (r2 != 0) goto L35
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = r4.dimensionBehavior
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r2 != r3) goto L35
            r4.resolveDimension(r8, r7)
        L35:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r2 = r4.dimension
            boolean r2 = r2.resolved
            if (r2 != 0) goto L3c
            return
        L3c:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r2 = r4.dimension
            int r2 = r2.value
            if (r2 != r7) goto L4d
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.start
            r5.resolve(r1)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.end
            r5.resolve(r6)
            return
        L4d:
            androidx.constraintlayout.core.widgets.ConstraintWidget r7 = r4.widget
            if (r8 != 0) goto L56
            float r7 = r7.getHorizontalBiasPercent()
            goto L5a
        L56:
            float r7 = r7.getVerticalBiasPercent()
        L5a:
            r8 = 1056964608(0x3f000000, float:0.5)
            if (r5 != r0) goto L63
            int r1 = r5.value
            int r6 = r0.value
            r7 = r8
        L63:
            int r6 = r6 - r1
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r5 = r4.dimension
            int r5 = r5.value
            int r6 = r6 - r5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.start
            float r0 = (float) r1
            float r0 = r0 + r8
            float r6 = (float) r6
            float r6 = r6 * r7
            float r0 = r0 + r6
            int r6 = (int) r0
            r5.resolve(r6)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r4.end
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r6 = r4.start
            int r6 = r6.value
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r7 = r4.dimension
            int r7 = r7.value
            int r6 = r6 + r7
            r5.resolve(r6)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.updateRunCenter(androidx.constraintlayout.core.widgets.analyzer.Dependency, androidx.constraintlayout.core.widgets.ConstraintAnchor, androidx.constraintlayout.core.widgets.ConstraintAnchor, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resolveDimension(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.matchConstraintsType
            if (r0 == 0) goto Lac
            r1 = 1
            if (r0 == r1) goto L9a
            r6 = 2
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r0 == r6) goto L6a
            r6 = 3
            if (r0 == r6) goto L16
            goto Lb5
        L16:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r4.widget
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r0 = r0.horizontalRun
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r0.dimensionBehavior
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r3) goto L3c
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r4.widget
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r0 = r0.horizontalRun
            int r0 = r0.matchConstraintsType
            if (r0 != r6) goto L3c
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r4.widget
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r0 = r0.verticalRun
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r0.dimensionBehavior
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r3) goto L3c
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r4.widget
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r0 = r0.verticalRun
            int r0 = r0.matchConstraintsType
            if (r0 != r6) goto L3c
            goto Lb5
        L3c:
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r4.widget
            if (r5 != 0) goto L43
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r6 = r6.verticalRun
            goto L45
        L43:
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r6 = r6.horizontalRun
        L45:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r6.dimension
            boolean r0 = r0.resolved
            if (r0 == 0) goto Lb5
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r4.widget
            float r0 = r0.getDimensionRatio()
            if (r5 != r1) goto L5c
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r5 = r6.dimension
            int r5 = r5.value
            float r5 = (float) r5
            float r5 = r5 / r0
            float r5 = r5 + r2
            int r5 = (int) r5
            goto L64
        L5c:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r5 = r6.dimension
            int r5 = r5.value
            float r5 = (float) r5
            float r0 = r0 * r5
            float r0 = r0 + r2
            int r5 = (int) r0
        L64:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r6 = r4.dimension
            r6.resolve(r5)
            goto Lb5
        L6a:
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r4.widget
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r6.getParent()
            if (r6 == 0) goto Lb5
            if (r5 != 0) goto L77
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r6 = r6.horizontalRun
            goto L79
        L77:
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r6 = r6.verticalRun
        L79:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r6.dimension
            boolean r0 = r0.resolved
            if (r0 == 0) goto Lb5
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r4.widget
            if (r5 != 0) goto L86
            float r0 = r0.mMatchConstraintPercentWidth
            goto L88
        L86:
            float r0 = r0.mMatchConstraintPercentHeight
        L88:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r6 = r6.dimension
            int r6 = r6.value
            float r6 = (float) r6
            float r6 = r6 * r0
            float r6 = r6 + r2
            int r6 = (int) r6
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r4.dimension
            int r5 = r4.getLimitedDimension(r6, r5)
            r0.resolve(r5)
            goto Lb5
        L9a:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r4.dimension
            int r0 = r0.wrapValue
            int r5 = r4.getLimitedDimension(r0, r5)
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r4.dimension
            int r5 = java.lang.Math.min(r5, r6)
            r0.resolve(r5)
            goto Lb5
        Lac:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r4.dimension
            int r5 = r4.getLimitedDimension(r6, r5)
            r0.resolve(r5)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.resolveDimension(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final int getLimitedDimension(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L1c
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r1.widget
            int r3 = r3.mMatchConstraintMaxWidth
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r1.widget
            int r0 = r0.mMatchConstraintMinWidth
            int r0 = java.lang.Math.max(r0, r2)
            if (r3 <= 0) goto L19
            int r0 = java.lang.Math.min(r3, r2)
        L19:
            if (r0 == r2) goto L31
            goto L30
        L1c:
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r1.widget
            int r3 = r3.mMatchConstraintMaxHeight
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r1.widget
            int r0 = r0.mMatchConstraintMinHeight
            int r0 = java.lang.Math.max(r0, r2)
            if (r3 <= 0) goto L2e
            int r0 = java.lang.Math.min(r3, r2)
        L2e:
            if (r0 == r2) goto L31
        L30:
            r2 = r0
        L31:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.getLimitedDimension(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final androidx.constraintlayout.core.widgets.analyzer.DependencyNode getTarget(androidx.constraintlayout.core.widgets.ConstraintAnchor r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.mTarget
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.mTarget
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.mOwner
            if (r4 != 0) goto L14
            androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun r4 = r0.horizontalRun
            goto L16
        L14:
            androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun r4 = r0.verticalRun
        L16:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.mTarget
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = r3.mType
            int[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L32
            r0 = 2
            if (r3 == r0) goto L2f
            r0 = 3
            if (r3 == r0) goto L32
            r0 = 5
            if (r3 == r0) goto L2f
            goto L34
        L2f:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.end
            goto L34
        L32:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r4.start
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.getTarget(androidx.constraintlayout.core.widgets.ConstraintAnchor, int):androidx.constraintlayout.core.widgets.analyzer.DependencyNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void addTarget(androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2, androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r2.targets
            r0.add(r3)
            r2.margin = r4
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r3 = r3.dependencies
            r3.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.addTarget(androidx.constraintlayout.core.widgets.analyzer.DependencyNode, androidx.constraintlayout.core.widgets.analyzer.DependencyNode, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void addTarget(androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3, androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4, int r5, androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r3.targets
            r0.add(r4)
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r3.targets
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r1 = r2.dimension
            r0.add(r1)
            r3.marginFactor = r5
            r3.marginDependency = r6
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r4 = r4.dependencies
            r4.add(r3)
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r4 = r6.dependencies
            r4.add(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.addTarget(androidx.constraintlayout.core.widgets.analyzer.DependencyNode, androidx.constraintlayout.core.widgets.analyzer.DependencyNode, int, androidx.constraintlayout.core.widgets.analyzer.DimensionDependency):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getWrapDimension() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r2.dimension
            boolean r0 = r0.resolved
            if (r0 == 0) goto L11
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r2.dimension
            int r0 = r0.value
            long r0 = (long) r0
            return r0
        L11:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.getWrapDimension():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isResolved() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.resolved
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.isResolved():boolean");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class RunType {
        private static final /* synthetic */ RunType[] $VALUES;
        public static final RunType CENTER;
        public static final RunType END;
        public static final RunType NONE;
        public static final RunType START;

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
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r0 = new androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.NONE = r0
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = new androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType
                java.lang.String r2 = "START"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.START = r1
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r2 = new androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType
                java.lang.String r3 = "END"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.END = r2
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r3 = new androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType
                java.lang.String r4 = "CENTER"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.CENTER = r3
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[] r0 = new androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType[]{r0, r1, r2, r3}
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private RunType(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType> r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.valueOf(java.lang.String):androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[] r0 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.values():androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[]");
        }
    }
}
