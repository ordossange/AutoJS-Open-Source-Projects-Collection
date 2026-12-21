package androidx.constraintlayout.core.widgets.analyzer;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements Dependency {
    public boolean delegateToWidgetRun;
    List<Dependency> dependencies;
    int margin;
    DimensionDependency marginDependency;
    int marginFactor;
    public boolean readyToSolve;
    public boolean resolved;
    WidgetRun run;
    List<DependencyNode> targets;
    Type type;
    public Dependency updateDelegate;
    public int value;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class Type {
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type BASELINE;
        public static final Type BOTTOM;
        public static final Type HORIZONTAL_DIMENSION;
        public static final Type LEFT;
        public static final Type RIGHT;
        public static final Type TOP;
        public static final Type UNKNOWN;
        public static final Type VERTICAL_DIMENSION;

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
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r0 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.UNKNOWN = r0
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r1 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r2 = "HORIZONTAL_DIMENSION"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.HORIZONTAL_DIMENSION = r1
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r2 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r3 = "VERTICAL_DIMENSION"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.VERTICAL_DIMENSION = r2
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r3 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r4 = "LEFT"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.LEFT = r3
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r4 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r5 = "RIGHT"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.RIGHT = r4
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r5 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r6 = "TOP"
                r7 = 5
                r5.<init>(r6, r7)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.TOP = r5
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r6 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r7 = "BOTTOM"
                r8 = 6
                r6.<init>(r7, r8)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.BOTTOM = r6
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r7 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type
                java.lang.String r8 = "BASELINE"
                r9 = 7
                r7.<init>(r8, r9)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.BASELINE = r7
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type[] r0 = new androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type[]{r0, r1, r2, r3, r4, r5, r6, r7}
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Type(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type> r0 = androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r1 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.valueOf(java.lang.String):androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type[] r0 = androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type[] r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.values():androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type[]");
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
    public DependencyNode(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 0
            r3.updateDelegate = r0
            r1 = 0
            r3.delegateToWidgetRun = r1
            r3.readyToSolve = r1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r2 = androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.UNKNOWN
            r3.type = r2
            r2 = 1
            r3.marginFactor = r2
            r3.marginDependency = r0
            r3.resolved = r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.dependencies = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.targets = r0
            r3.run = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.<init>(androidx.constraintlayout.core.widgets.analyzer.WidgetRun):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r1 = r2.run
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r1.widget
            java.lang.String r1 = r1.getDebugName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ":"
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r1 = r2.type
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "("
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.resolved
            if (r1 == 0) goto L33
            int r1 = r2.value
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L35
        L33:
            java.lang.String r1 = "unresolved"
        L35:
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ") <t="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r2.targets
            int r1 = r1.size()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ":d="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r1 = r2.dependencies
            int r1 = r1.size()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ">"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void resolve(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.resolved
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            r1.resolved = r0
            r1.value = r2
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r2 = r1.dependencies
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r2.next()
            androidx.constraintlayout.core.widgets.analyzer.Dependency r0 = (androidx.constraintlayout.core.widgets.analyzer.Dependency) r0
            r0.update(r0)
            goto L15
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.resolve(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(androidx.constraintlayout.core.widgets.analyzer.Dependency r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r6 = r5.targets
            java.util.Iterator r6 = r6.iterator()
        Lb:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r6.next()
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            boolean r0 = r0.resolved
            if (r0 != 0) goto Lb
            return
        L1c:
            r6 = 1
            r5.readyToSolve = r6
            androidx.constraintlayout.core.widgets.analyzer.Dependency r0 = r5.updateDelegate
            if (r0 == 0) goto L26
            r0.update(r5)
        L26:
            boolean r0 = r5.delegateToWidgetRun
            if (r0 == 0) goto L30
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r6 = r5.run
            r6.update(r5)
            return
        L30:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r5.targets
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = 0
        L38:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L4d
            java.lang.Object r3 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r3
            boolean r4 = r3 instanceof androidx.constraintlayout.core.widgets.analyzer.DimensionDependency
            if (r4 == 0) goto L49
            goto L38
        L49:
            int r2 = r2 + 1
            r1 = r3
            goto L38
        L4d:
            if (r1 == 0) goto L70
            if (r2 != r6) goto L70
            boolean r6 = r1.resolved
            if (r6 == 0) goto L70
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r6 = r5.marginDependency
            if (r6 == 0) goto L68
            boolean r6 = r6.resolved
            if (r6 == 0) goto L67
            int r6 = r5.marginFactor
            androidx.constraintlayout.core.widgets.analyzer.DimensionDependency r0 = r5.marginDependency
            int r0 = r0.value
            int r6 = r6 * r0
            r5.margin = r6
            goto L68
        L67:
            return
        L68:
            int r6 = r1.value
            int r0 = r5.margin
            int r6 = r6 + r0
            r5.resolve(r6)
        L70:
            androidx.constraintlayout.core.widgets.analyzer.Dependency r6 = r5.updateDelegate
            if (r6 == 0) goto L77
            r6.update(r5)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.update(androidx.constraintlayout.core.widgets.analyzer.Dependency):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addDependency(androidx.constraintlayout.core.widgets.analyzer.Dependency r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r0 = r1.dependencies
            r0.add(r2)
            boolean r0 = r1.resolved
            if (r0 == 0) goto L11
            r2.update(r2)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.addDependency(androidx.constraintlayout.core.widgets.analyzer.Dependency):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String name() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r0 = r3.run
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.widget
            java.lang.String r0 = r0.getDebugName()
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r1 = r3.type
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r2 = androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.LEFT
            if (r1 == r2) goto L2e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r1 = r3.type
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r2 = androidx.constraintlayout.core.widgets.analyzer.DependencyNode.Type.RIGHT
            if (r1 != r2) goto L1a
            goto L2e
        L1a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "_VERTICAL"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L41
        L2e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "_HORIZONTAL"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
        L41:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ":"
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type r1 = r3.type
            java.lang.String r1 = r1.name()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.name():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r1.targets
            r0.clear()
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.Dependency> r0 = r1.dependencies
            r0.clear()
            r0 = 0
            r1.resolved = r0
            r1.value = r0
            r1.readyToSolve = r0
            r1.delegateToWidgetRun = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.DependencyNode.clear():void");
    }
}
