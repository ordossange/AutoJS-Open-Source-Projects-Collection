package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {
    private static final boolean DEBUG = false;
    static final int NOT_FOUND = -1;
    private static final float epsilon = 1.0E-4f;
    private int TABLE_SIZE;
    GoalVariableAccessor accessor;
    private SolverVariable[] arrayGoals;
    Cache mCache;
    private int numGoals;
    private SolverVariable[] sortArray;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(androidx.constraintlayout.core.PriorityGoalRow r1, androidx.constraintlayout.core.SolverVariable r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.removeGoal(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.access$000(androidx.constraintlayout.core.PriorityGoalRow, androidx.constraintlayout.core.SolverVariable):void");
    }

    class GoalVariableAccessor {
        PriorityGoalRow row;
        final /* synthetic */ PriorityGoalRow this$0;
        SolverVariable variable;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public GoalVariableAccessor(androidx.constraintlayout.core.PriorityGoalRow r2, androidx.constraintlayout.core.PriorityGoalRow r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.row = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.<init>(androidx.constraintlayout.core.PriorityGoalRow, androidx.constraintlayout.core.PriorityGoalRow):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void init(androidx.constraintlayout.core.SolverVariable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.variable = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.init(androidx.constraintlayout.core.SolverVariable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean addToGoal(androidx.constraintlayout.core.SolverVariable r10, float r11) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.SolverVariable r0 = r9.variable
                boolean r0 = r0.inGoal
                r1 = 953267991(0x38d1b717, float:1.0E-4)
                r2 = 9
                r3 = 0
                r4 = 1
                r5 = 0
                if (r0 == 0) goto L47
                r0 = r5
            L14:
                if (r0 >= r2) goto L3d
                androidx.constraintlayout.core.SolverVariable r6 = r9.variable
                float[] r6 = r6.goalStrengthVector
                r7 = r6[r0]
                float[] r8 = r10.goalStrengthVector
                r8 = r8[r0]
                float r8 = r8 * r11
                float r7 = r7 + r8
                r6[r0] = r7
                androidx.constraintlayout.core.SolverVariable r6 = r9.variable
                float[] r6 = r6.goalStrengthVector
                r6 = r6[r0]
                float r6 = java.lang.Math.abs(r6)
                int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r6 >= 0) goto L39
                androidx.constraintlayout.core.SolverVariable r6 = r9.variable
                float[] r6 = r6.goalStrengthVector
                r6[r0] = r3
                goto L3a
            L39:
                r4 = r5
            L3a:
                int r0 = r0 + 1
                goto L14
            L3d:
                if (r4 == 0) goto L46
                androidx.constraintlayout.core.PriorityGoalRow r10 = r9.this$0
                androidx.constraintlayout.core.SolverVariable r11 = r9.variable
                androidx.constraintlayout.core.PriorityGoalRow.access$000(r10, r11)
            L46:
                return r5
            L47:
                if (r5 >= r2) goto L6b
                float[] r0 = r10.goalStrengthVector
                r0 = r0[r5]
                int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r6 == 0) goto L62
                float r0 = r0 * r11
                float r6 = java.lang.Math.abs(r0)
                int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r6 >= 0) goto L5b
                r0 = r3
            L5b:
                androidx.constraintlayout.core.SolverVariable r6 = r9.variable
                float[] r6 = r6.goalStrengthVector
                r6[r5] = r0
                goto L68
            L62:
                androidx.constraintlayout.core.SolverVariable r0 = r9.variable
                float[] r0 = r0.goalStrengthVector
                r0[r5] = r3
            L68:
                int r5 = r5 + 1
                goto L47
            L6b:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.addToGoal(androidx.constraintlayout.core.SolverVariable, float):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void add(androidx.constraintlayout.core.SolverVariable r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
            L6:
                r1 = 9
                if (r0 >= r1) goto L32
                androidx.constraintlayout.core.SolverVariable r1 = r4.variable
                float[] r1 = r1.goalStrengthVector
                r2 = r1[r0]
                float[] r3 = r5.goalStrengthVector
                r3 = r3[r0]
                float r2 = r2 + r3
                r1[r0] = r2
                androidx.constraintlayout.core.SolverVariable r1 = r4.variable
                float[] r1 = r1.goalStrengthVector
                r1 = r1[r0]
                float r1 = java.lang.Math.abs(r1)
                r2 = 953267991(0x38d1b717, float:1.0E-4)
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 >= 0) goto L2f
                androidx.constraintlayout.core.SolverVariable r1 = r4.variable
                float[] r1 = r1.goalStrengthVector
                r2 = 0
                r1[r0] = r2
            L2f:
                int r0 = r0 + 1
                goto L6
            L32:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.add(androidx.constraintlayout.core.SolverVariable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final boolean isNegative() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 8
            L7:
                r1 = 0
                if (r0 < 0) goto L1f
                androidx.constraintlayout.core.SolverVariable r2 = r5.variable
                float[] r2 = r2.goalStrengthVector
                r2 = r2[r0]
                r3 = 0
                int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r4 <= 0) goto L16
                return r1
            L16:
                int r1 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r1 >= 0) goto L1c
                r0 = 1
                return r0
            L1c:
                int r0 = r0 + (-1)
                goto L7
            L1f:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.isNegative():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final boolean isSmallerThan(androidx.constraintlayout.core.SolverVariable r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 8
            L7:
                r1 = 0
                if (r0 < 0) goto L21
                float[] r2 = r6.goalStrengthVector
                r2 = r2[r0]
                androidx.constraintlayout.core.SolverVariable r3 = r5.variable
                float[] r3 = r3.goalStrengthVector
                r3 = r3[r0]
                int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r4 != 0) goto L1b
                int r0 = r0 + (-1)
                goto L7
            L1b:
                int r6 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r6 >= 0) goto L21
                r6 = 1
                return r6
            L21:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.isSmallerThan(androidx.constraintlayout.core.SolverVariable):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final boolean isNull() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1 = r0
            L7:
                r2 = 9
                if (r1 >= r2) goto L1a
                androidx.constraintlayout.core.SolverVariable r2 = r4.variable
                float[] r2 = r2.goalStrengthVector
                r2 = r2[r1]
                r3 = 0
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 == 0) goto L17
                return r0
            L17:
                int r1 = r1 + 1
                goto L7
            L1a:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.isNull():boolean");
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
                androidx.constraintlayout.core.SolverVariable r0 = r2.variable
                float[] r0 = r0.goalStrengthVector
                r1 = 0
                java.util.Arrays.fill(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.reset():void");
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
                androidx.constraintlayout.core.SolverVariable r0 = r3.variable
                java.lang.String r1 = "[ "
                if (r0 == 0) goto L30
                r0 = 0
            Lc:
                r2 = 9
                if (r0 >= r2) goto L30
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.StringBuilder r1 = r2.append(r1)
                androidx.constraintlayout.core.SolverVariable r2 = r3.variable
                float[] r2 = r2.goalStrengthVector
                r2 = r2[r0]
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = " "
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                int r0 = r0 + 1
                goto Lc
            L30:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "] "
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.constraintlayout.core.SolverVariable r1 = r3.variable
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor.toString():java.lang.String");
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
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.numGoals = r0
            r0 = 0
            r1.constantValue = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PriorityGoalRow(androidx.constraintlayout.core.Cache r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            r0 = 128(0x80, float:1.8E-43)
            r2.TABLE_SIZE = r0
            androidx.constraintlayout.core.SolverVariable[] r1 = new androidx.constraintlayout.core.SolverVariable[r0]
            r2.arrayGoals = r1
            androidx.constraintlayout.core.SolverVariable[] r0 = new androidx.constraintlayout.core.SolverVariable[r0]
            r2.sortArray = r0
            r0 = 0
            r2.numGoals = r0
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r0 = new androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor
            r0.<init>(r2, r2)
            r2.accessor = r0
            r2.mCache = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.<init>(androidx.constraintlayout.core.Cache):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.numGoals
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public androidx.constraintlayout.core.SolverVariable getPivotCandidate(androidx.constraintlayout.core.LinearSystem r5, boolean[] r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = -1
            r0 = 0
            r1 = r5
        L8:
            int r2 = r4.numGoals
            if (r0 >= r2) goto L37
            androidx.constraintlayout.core.SolverVariable[] r2 = r4.arrayGoals
            r2 = r2[r0]
            int r3 = r2.id
            boolean r3 = r6[r3]
            if (r3 == 0) goto L17
            goto L34
        L17:
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r3 = r4.accessor
            r3.init(r2)
            if (r1 != r5) goto L27
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r2 = r4.accessor
            boolean r2 = r2.isNegative()
            if (r2 == 0) goto L34
            goto L33
        L27:
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r2 = r4.accessor
            androidx.constraintlayout.core.SolverVariable[] r3 = r4.arrayGoals
            r3 = r3[r1]
            boolean r2 = r2.isSmallerThan(r3)
            if (r2 == 0) goto L34
        L33:
            r1 = r0
        L34:
            int r0 = r0 + 1
            goto L8
        L37:
            if (r1 != r5) goto L3b
            r5 = 0
            return r5
        L3b:
            androidx.constraintlayout.core.SolverVariable[] r5 = r4.arrayGoals
            r5 = r5[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.getPivotCandidate(androidx.constraintlayout.core.LinearSystem, boolean[]):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void addError(androidx.constraintlayout.core.SolverVariable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r0 = r3.accessor
            r0.init(r4)
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r0 = r3.accessor
            r0.reset()
            float[] r0 = r4.goalStrengthVector
            int r1 = r4.strength
            r2 = 1065353216(0x3f800000, float:1.0)
            r0[r1] = r2
            r3.addToGoal(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.addError(androidx.constraintlayout.core.SolverVariable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void addToGoal(androidx.constraintlayout.core.SolverVariable r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.numGoals
            r1 = 1
            int r0 = r0 + r1
            androidx.constraintlayout.core.SolverVariable[] r2 = r5.arrayGoals
            int r3 = r2.length
            if (r0 <= r3) goto L24
            int r0 = r2.length
            int r0 = r0 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            androidx.constraintlayout.core.SolverVariable[] r0 = (androidx.constraintlayout.core.SolverVariable[]) r0
            r5.arrayGoals = r0
            int r2 = r0.length
            int r2 = r2 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            androidx.constraintlayout.core.SolverVariable[] r0 = (androidx.constraintlayout.core.SolverVariable[]) r0
            r5.sortArray = r0
        L24:
            androidx.constraintlayout.core.SolverVariable[] r0 = r5.arrayGoals
            int r2 = r5.numGoals
            r0[r2] = r6
            int r3 = r2 + 1
            r5.numGoals = r3
            if (r3 <= r1) goto L62
            r0 = r0[r2]
            int r0 = r0.id
            int r2 = r6.id
            if (r0 <= r2) goto L62
            r0 = 0
            r2 = r0
        L3a:
            int r3 = r5.numGoals
            if (r2 >= r3) goto L49
            androidx.constraintlayout.core.SolverVariable[] r3 = r5.sortArray
            androidx.constraintlayout.core.SolverVariable[] r4 = r5.arrayGoals
            r4 = r4[r2]
            r3[r2] = r4
            int r2 = r2 + 1
            goto L3a
        L49:
            androidx.constraintlayout.core.SolverVariable[] r2 = r5.sortArray
            androidx.constraintlayout.core.PriorityGoalRow$1 r4 = new androidx.constraintlayout.core.PriorityGoalRow$1
            r4.<init>(r5)
            java.util.Arrays.sort(r2, r0, r3, r4)
        L53:
            int r2 = r5.numGoals
            if (r0 >= r2) goto L62
            androidx.constraintlayout.core.SolverVariable[] r2 = r5.arrayGoals
            androidx.constraintlayout.core.SolverVariable[] r3 = r5.sortArray
            r3 = r3[r0]
            r2[r0] = r3
            int r0 = r0 + 1
            goto L53
        L62:
            r6.inGoal = r1
            r6.addToRow(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.addToGoal(androidx.constraintlayout.core.SolverVariable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void removeGoal(androidx.constraintlayout.core.SolverVariable r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r5.numGoals
            if (r1 >= r2) goto L2b
            androidx.constraintlayout.core.SolverVariable[] r2 = r5.arrayGoals
            r2 = r2[r1]
            if (r2 != r6) goto L28
        L11:
            int r2 = r5.numGoals
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L21
            androidx.constraintlayout.core.SolverVariable[] r2 = r5.arrayGoals
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto L11
        L21:
            int r2 = r2 + (-1)
            r5.numGoals = r2
            r6.inGoal = r0
            return
        L28:
            int r1 = r1 + 1
            goto L7
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.removeGoal(androidx.constraintlayout.core.SolverVariable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromRow(androidx.constraintlayout.core.LinearSystem r6, androidx.constraintlayout.core.ArrayRow r7, boolean r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r6 = r7.variable
            if (r6 != 0) goto La
            return
        La:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r8 = r7.variables
            int r0 = r8.getCurrentSize()
            r1 = 0
        L11:
            if (r1 >= r0) goto L36
            androidx.constraintlayout.core.SolverVariable r2 = r8.getVariable(r1)
            float r3 = r8.getVariableValue(r1)
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r4 = r5.accessor
            r4.init(r2)
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r4 = r5.accessor
            boolean r4 = r4.addToGoal(r6, r3)
            if (r4 == 0) goto L2b
            r5.addToGoal(r2)
        L2b:
            float r2 = r5.constantValue
            float r4 = r7.constantValue
            float r4 = r4 * r3
            float r2 = r2 + r4
            r5.constantValue = r2
            int r1 = r1 + 1
            goto L11
        L36:
            r5.removeGoal(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.updateFromRow(androidx.constraintlayout.core.LinearSystem, androidx.constraintlayout.core.ArrayRow, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow
    public java.lang.String toString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " goal -> ("
            r0.<init>(r1)
            float r1 = r4.constantValue
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ") : "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
        L1d:
            int r2 = r4.numGoals
            if (r1 >= r2) goto L46
            androidx.constraintlayout.core.SolverVariable[] r2 = r4.arrayGoals
            r2 = r2[r1]
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r3 = r4.accessor
            r3.init(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor r2 = r4.accessor
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = " "
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r1 = r1 + 1
            goto L1d
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.PriorityGoalRow.toString():java.lang.String");
    }
}
