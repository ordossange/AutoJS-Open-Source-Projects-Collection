package androidx.constraintlayout.core;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class LinearSystem {
    public static long ARRAY_ROW_CREATION = 0;
    public static final boolean DEBUG = false;
    private static final boolean DEBUG_CONSTRAINTS = false;
    public static final boolean FULL_DEBUG = false;
    public static final boolean MEASURE = false;
    public static long OPTIMIZED_ARRAY_ROW_CREATION = 0;
    public static boolean OPTIMIZED_ENGINE = false;
    private static int POOL_SIZE = 1000;
    public static boolean SIMPLIFY_SYNONYMS = true;
    public static boolean SKIP_COLUMNS = true;
    public static boolean USE_BASIC_SYNONYMS = true;
    public static boolean USE_DEPENDENCY_ORDERING = false;
    public static boolean USE_SYNONYMS = true;
    public static Metrics sMetrics;
    private int TABLE_SIZE;
    public boolean graphOptimizer;
    public boolean hasSimpleDefinition;
    private boolean[] mAlreadyTestedCandidates;
    final Cache mCache;
    private Row mGoal;
    private int mMaxColumns;
    private int mMaxRows;
    int mNumColumns;
    int mNumRows;
    private SolverVariable[] mPoolVariables;
    private int mPoolVariablesCount;
    ArrayRow[] mRows;
    private Row mTempGoal;
    private HashMap<String, SolverVariable> mVariables;
    int mVariablesID;
    public boolean newgraphOptimizer;

    interface Row {
        void addError(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        SolverVariable getPivotCandidate(LinearSystem linearSystem, boolean[] zArr);

        void initFromRow(Row row);

        boolean isEmpty();

        void updateFromFinalVariable(LinearSystem linearSystem, SolverVariable solverVariable, boolean z);

        void updateFromRow(LinearSystem linearSystem, ArrayRow arrayRow, boolean z);

        void updateFromSystem(LinearSystem linearSystem);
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.<clinit>():void");
    }

    class ValuesRow extends ArrayRow {
        final /* synthetic */ LinearSystem this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ValuesRow(androidx.constraintlayout.core.LinearSystem r2, androidx.constraintlayout.core.Cache r3) {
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
                androidx.constraintlayout.core.SolverVariableValues r2 = new androidx.constraintlayout.core.SolverVariableValues
                r2.<init>(r1, r3)
                r1.variables = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.ValuesRow.<init>(androidx.constraintlayout.core.LinearSystem, androidx.constraintlayout.core.Cache):void");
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
    public LinearSystem() {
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
            r3.hasSimpleDefinition = r0
            r3.mVariablesID = r0
            r1 = 0
            r3.mVariables = r1
            r2 = 32
            r3.TABLE_SIZE = r2
            r3.mMaxColumns = r2
            r3.mRows = r1
            r3.graphOptimizer = r0
            r3.newgraphOptimizer = r0
            boolean[] r1 = new boolean[r2]
            r3.mAlreadyTestedCandidates = r1
            r1 = 1
            r3.mNumColumns = r1
            r3.mNumRows = r0
            r3.mMaxRows = r2
            int r1 = androidx.constraintlayout.core.LinearSystem.POOL_SIZE
            androidx.constraintlayout.core.SolverVariable[] r1 = new androidx.constraintlayout.core.SolverVariable[r1]
            r3.mPoolVariables = r1
            r3.mPoolVariablesCount = r0
            androidx.constraintlayout.core.ArrayRow[] r0 = new androidx.constraintlayout.core.ArrayRow[r2]
            r3.mRows = r0
            r3.releaseRows()
            androidx.constraintlayout.core.Cache r0 = new androidx.constraintlayout.core.Cache
            r0.<init>()
            r3.mCache = r0
            androidx.constraintlayout.core.PriorityGoalRow r1 = new androidx.constraintlayout.core.PriorityGoalRow
            r1.<init>(r0)
            r3.mGoal = r1
            boolean r1 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            if (r1 == 0) goto L50
            androidx.constraintlayout.core.LinearSystem$ValuesRow r1 = new androidx.constraintlayout.core.LinearSystem$ValuesRow
            r1.<init>(r3, r0)
            r3.mTempGoal = r1
            goto L57
        L50:
            androidx.constraintlayout.core.ArrayRow r1 = new androidx.constraintlayout.core.ArrayRow
            r1.<init>(r0)
            r3.mTempGoal = r1
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void fillMetrics(androidx.constraintlayout.core.Metrics r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.LinearSystem.sMetrics = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.fillMetrics(androidx.constraintlayout.core.Metrics):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.Metrics getMetrics() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getMetrics():androidx.constraintlayout.core.Metrics");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void increaseTableSize() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.TABLE_SIZE
            int r0 = r0 * 2
            r5.TABLE_SIZE = r0
            androidx.constraintlayout.core.ArrayRow[] r1 = r5.mRows
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            androidx.constraintlayout.core.ArrayRow[] r0 = (androidx.constraintlayout.core.ArrayRow[]) r0
            r5.mRows = r0
            androidx.constraintlayout.core.Cache r0 = r5.mCache
            androidx.constraintlayout.core.SolverVariable[] r1 = r0.mIndexedVariables
            int r2 = r5.TABLE_SIZE
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            androidx.constraintlayout.core.SolverVariable[] r1 = (androidx.constraintlayout.core.SolverVariable[]) r1
            r0.mIndexedVariables = r1
            int r0 = r5.TABLE_SIZE
            boolean[] r1 = new boolean[r0]
            r5.mAlreadyTestedCandidates = r1
            r5.mMaxColumns = r0
            r5.mMaxRows = r0
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L4b
            long r1 = r0.tableSizeIncrease
            r3 = 1
            long r1 = r1 + r3
            r0.tableSizeIncrease = r1
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            long r1 = r0.maxTableSize
            int r3 = r5.TABLE_SIZE
            long r3 = (long) r3
            long r1 = java.lang.Math.max(r1, r3)
            r0.maxTableSize = r1
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            long r1 = r0.maxTableSize
            r0.lastTableSize = r1
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.increaseTableSize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void releaseRows() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L23
        Lb:
            int r0 = r4.mNumRows
            if (r2 >= r0) goto L3b
            androidx.constraintlayout.core.ArrayRow[] r0 = r4.mRows
            r0 = r0[r2]
            if (r0 == 0) goto L1c
            androidx.constraintlayout.core.Cache r3 = r4.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r3 = r3.optimizedArrayRowPool
            r3.release(r0)
        L1c:
            androidx.constraintlayout.core.ArrayRow[] r0 = r4.mRows
            r0[r2] = r1
            int r2 = r2 + 1
            goto Lb
        L23:
            int r0 = r4.mNumRows
            if (r2 >= r0) goto L3b
            androidx.constraintlayout.core.ArrayRow[] r0 = r4.mRows
            r0 = r0[r2]
            if (r0 == 0) goto L34
            androidx.constraintlayout.core.Cache r3 = r4.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r3 = r3.arrayRowPool
            r3.release(r0)
        L34:
            androidx.constraintlayout.core.ArrayRow[] r0 = r4.mRows
            r0[r2] = r1
            int r2 = r2 + 1
            goto L23
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.releaseRows():void");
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
            androidx.constraintlayout.core.Cache r2 = r4.mCache
            androidx.constraintlayout.core.SolverVariable[] r2 = r2.mIndexedVariables
            int r2 = r2.length
            if (r1 >= r2) goto L1c
            androidx.constraintlayout.core.Cache r2 = r4.mCache
            androidx.constraintlayout.core.SolverVariable[] r2 = r2.mIndexedVariables
            r2 = r2[r1]
            if (r2 == 0) goto L19
            r2.reset()
        L19:
            int r1 = r1 + 1
            goto L7
        L1c:
            androidx.constraintlayout.core.Cache r1 = r4.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.SolverVariable> r1 = r1.solverVariablePool
            androidx.constraintlayout.core.SolverVariable[] r2 = r4.mPoolVariables
            int r3 = r4.mPoolVariablesCount
            r1.releaseAll(r2, r3)
            r4.mPoolVariablesCount = r0
            androidx.constraintlayout.core.Cache r1 = r4.mCache
            androidx.constraintlayout.core.SolverVariable[] r1 = r1.mIndexedVariables
            r2 = 0
            java.util.Arrays.fill(r1, r2)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.SolverVariable> r1 = r4.mVariables
            if (r1 == 0) goto L38
            r1.clear()
        L38:
            r4.mVariablesID = r0
            androidx.constraintlayout.core.LinearSystem$Row r1 = r4.mGoal
            r1.clear()
            r1 = 1
            r4.mNumColumns = r1
            r1 = r0
        L43:
            int r2 = r4.mNumRows
            if (r1 >= r2) goto L52
            androidx.constraintlayout.core.ArrayRow[] r2 = r4.mRows
            r2 = r2[r1]
            if (r2 == 0) goto L4f
            r2.used = r0
        L4f:
            int r1 = r1 + 1
            goto L43
        L52:
            r4.releaseRows()
            r4.mNumRows = r0
            boolean r0 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            if (r0 == 0) goto L65
            androidx.constraintlayout.core.LinearSystem$ValuesRow r0 = new androidx.constraintlayout.core.LinearSystem$ValuesRow
            androidx.constraintlayout.core.Cache r1 = r4.mCache
            r0.<init>(r4, r1)
            r4.mTempGoal = r0
            goto L6e
        L65:
            androidx.constraintlayout.core.ArrayRow r0 = new androidx.constraintlayout.core.ArrayRow
            androidx.constraintlayout.core.Cache r1 = r4.mCache
            r0.<init>(r1)
            r4.mTempGoal = r0
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.SolverVariable createObjectVariable(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            int r1 = r3.mNumColumns
            int r1 = r1 + 1
            int r2 = r3.mMaxColumns
            if (r1 < r2) goto L14
            r3.increaseTableSize()
        L14:
            boolean r1 = r4 instanceof androidx.constraintlayout.core.widgets.ConstraintAnchor
            if (r1 == 0) goto L60
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r4
            androidx.constraintlayout.core.SolverVariable r0 = r4.getSolverVariable()
            if (r0 != 0) goto L2a
            androidx.constraintlayout.core.Cache r0 = r3.mCache
            r4.resetSolverVariable(r0)
            androidx.constraintlayout.core.SolverVariable r4 = r4.getSolverVariable()
            r0 = r4
        L2a:
            int r4 = r0.id
            r1 = -1
            if (r4 == r1) goto L3f
            int r4 = r0.id
            int r2 = r3.mVariablesID
            if (r4 > r2) goto L3f
            androidx.constraintlayout.core.Cache r4 = r3.mCache
            androidx.constraintlayout.core.SolverVariable[] r4 = r4.mIndexedVariables
            int r2 = r0.id
            r4 = r4[r2]
            if (r4 != 0) goto L60
        L3f:
            int r4 = r0.id
            if (r4 == r1) goto L46
            r0.reset()
        L46:
            int r4 = r3.mVariablesID
            int r4 = r4 + 1
            r3.mVariablesID = r4
            int r1 = r3.mNumColumns
            int r1 = r1 + 1
            r3.mNumColumns = r1
            r0.id = r4
            androidx.constraintlayout.core.SolverVariable$Type r4 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED
            r0.mType = r4
            androidx.constraintlayout.core.Cache r4 = r3.mCache
            androidx.constraintlayout.core.SolverVariable[] r4 = r4.mIndexedVariables
            int r1 = r3.mVariablesID
            r4[r1] = r0
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createObjectVariable(java.lang.Object):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRow() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            r1 = 1
            if (r0 == 0) goto L28
            androidx.constraintlayout.core.Cache r0 = r5.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r0 = r0.optimizedArrayRowPool
            java.lang.Object r0 = r0.acquire()
            androidx.constraintlayout.core.ArrayRow r0 = (androidx.constraintlayout.core.ArrayRow) r0
            if (r0 != 0) goto L24
            androidx.constraintlayout.core.LinearSystem$ValuesRow r0 = new androidx.constraintlayout.core.LinearSystem$ValuesRow
            androidx.constraintlayout.core.Cache r3 = r5.mCache
            r0.<init>(r5, r3)
            long r3 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ARRAY_ROW_CREATION
            long r3 = r3 + r1
            androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ARRAY_ROW_CREATION = r3
            goto L44
        L24:
            r0.reset()
            goto L44
        L28:
            androidx.constraintlayout.core.Cache r0 = r5.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r0 = r0.arrayRowPool
            java.lang.Object r0 = r0.acquire()
            androidx.constraintlayout.core.ArrayRow r0 = (androidx.constraintlayout.core.ArrayRow) r0
            if (r0 != 0) goto L41
            androidx.constraintlayout.core.ArrayRow r0 = new androidx.constraintlayout.core.ArrayRow
            androidx.constraintlayout.core.Cache r3 = r5.mCache
            r0.<init>(r3)
            long r3 = androidx.constraintlayout.core.LinearSystem.ARRAY_ROW_CREATION
            long r3 = r3 + r1
            androidx.constraintlayout.core.LinearSystem.ARRAY_ROW_CREATION = r3
            goto L44
        L41:
            r0.reset()
        L44:
            androidx.constraintlayout.core.SolverVariable.increaseErrorId()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createRow():androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.SolverVariable createSlackVariable() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L10
            long r1 = r0.slackvariables
            r3 = 1
            long r1 = r1 + r3
            r0.slackvariables = r1
        L10:
            int r0 = r5.mNumColumns
            int r0 = r0 + 1
            int r1 = r5.mMaxColumns
            if (r0 < r1) goto L1b
            r5.increaseTableSize()
        L1b:
            androidx.constraintlayout.core.SolverVariable$Type r0 = androidx.constraintlayout.core.SolverVariable.Type.SLACK
            r1 = 0
            androidx.constraintlayout.core.SolverVariable r0 = r5.acquireSolverVariable(r0, r1)
            int r1 = r5.mVariablesID
            int r1 = r1 + 1
            r5.mVariablesID = r1
            int r2 = r5.mNumColumns
            int r2 = r2 + 1
            r5.mNumColumns = r2
            r0.id = r1
            androidx.constraintlayout.core.Cache r1 = r5.mCache
            androidx.constraintlayout.core.SolverVariable[] r1 = r1.mIndexedVariables
            int r2 = r5.mVariablesID
            r1[r2] = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createSlackVariable():androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.SolverVariable createExtraVariable() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L10
            long r1 = r0.extravariables
            r3 = 1
            long r1 = r1 + r3
            r0.extravariables = r1
        L10:
            int r0 = r5.mNumColumns
            int r0 = r0 + 1
            int r1 = r5.mMaxColumns
            if (r0 < r1) goto L1b
            r5.increaseTableSize()
        L1b:
            androidx.constraintlayout.core.SolverVariable$Type r0 = androidx.constraintlayout.core.SolverVariable.Type.SLACK
            r1 = 0
            androidx.constraintlayout.core.SolverVariable r0 = r5.acquireSolverVariable(r0, r1)
            int r1 = r5.mVariablesID
            int r1 = r1 + 1
            r5.mVariablesID = r1
            int r2 = r5.mNumColumns
            int r2 = r2 + 1
            r5.mNumColumns = r2
            r0.id = r1
            androidx.constraintlayout.core.Cache r1 = r5.mCache
            androidx.constraintlayout.core.SolverVariable[] r1 = r1.mIndexedVariables
            int r2 = r5.mVariablesID
            r1[r2] = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createExtraVariable():androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addError(androidx.constraintlayout.core.ArrayRow r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.addError(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addError(androidx.constraintlayout.core.ArrayRow):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addSingleError(androidx.constraintlayout.core.ArrayRow r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.addSingleError(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addSingleError(androidx.constraintlayout.core.ArrayRow, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addSingleError(androidx.constraintlayout.core.ArrayRow r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            androidx.constraintlayout.core.SolverVariable r4 = r1.createErrorVariable(r4, r0)
            r2.addSingleError(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addSingleError(androidx.constraintlayout.core.ArrayRow, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.constraintlayout.core.SolverVariable createVariable(java.lang.String r6, androidx.constraintlayout.core.SolverVariable.Type r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L10
            long r1 = r0.variables
            r3 = 1
            long r1 = r1 + r3
            r0.variables = r1
        L10:
            int r0 = r5.mNumColumns
            int r0 = r0 + 1
            int r1 = r5.mMaxColumns
            if (r0 < r1) goto L1b
            r5.increaseTableSize()
        L1b:
            r0 = 0
            androidx.constraintlayout.core.SolverVariable r7 = r5.acquireSolverVariable(r7, r0)
            r7.setName(r6)
            int r0 = r5.mVariablesID
            int r0 = r0 + 1
            r5.mVariablesID = r0
            int r1 = r5.mNumColumns
            int r1 = r1 + 1
            r5.mNumColumns = r1
            r7.id = r0
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.SolverVariable> r0 = r5.mVariables
            if (r0 != 0) goto L3c
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.mVariables = r0
        L3c:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.SolverVariable> r0 = r5.mVariables
            r0.put(r6, r7)
            androidx.constraintlayout.core.Cache r6 = r5.mCache
            androidx.constraintlayout.core.SolverVariable[] r6 = r6.mIndexedVariables
            int r0 = r5.mVariablesID
            r6[r0] = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createVariable(java.lang.String, androidx.constraintlayout.core.SolverVariable$Type):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.SolverVariable createErrorVariable(int r6, java.lang.String r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L10
            long r1 = r0.errors
            r3 = 1
            long r1 = r1 + r3
            r0.errors = r1
        L10:
            int r0 = r5.mNumColumns
            int r0 = r0 + 1
            int r1 = r5.mMaxColumns
            if (r0 < r1) goto L1b
            r5.increaseTableSize()
        L1b:
            androidx.constraintlayout.core.SolverVariable$Type r0 = androidx.constraintlayout.core.SolverVariable.Type.ERROR
            androidx.constraintlayout.core.SolverVariable r7 = r5.acquireSolverVariable(r0, r7)
            int r0 = r5.mVariablesID
            int r0 = r0 + 1
            r5.mVariablesID = r0
            int r1 = r5.mNumColumns
            int r1 = r1 + 1
            r5.mNumColumns = r1
            r7.id = r0
            r7.strength = r6
            androidx.constraintlayout.core.Cache r6 = r5.mCache
            androidx.constraintlayout.core.SolverVariable[] r6 = r6.mIndexedVariables
            int r0 = r5.mVariablesID
            r6[r0] = r7
            androidx.constraintlayout.core.LinearSystem$Row r6 = r5.mGoal
            r6.addError(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createErrorVariable(int, java.lang.String):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.constraintlayout.core.SolverVariable acquireSolverVariable(androidx.constraintlayout.core.SolverVariable.Type r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Cache r0 = r2.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.SolverVariable> r0 = r0.solverVariablePool
            java.lang.Object r0 = r0.acquire()
            androidx.constraintlayout.core.SolverVariable r0 = (androidx.constraintlayout.core.SolverVariable) r0
            if (r0 != 0) goto L1a
            androidx.constraintlayout.core.SolverVariable r0 = new androidx.constraintlayout.core.SolverVariable
            r0.<init>(r3, r4)
            r0.setType(r3, r4)
            goto L20
        L1a:
            r0.reset()
            r0.setType(r3, r4)
        L20:
            int r3 = r2.mPoolVariablesCount
            int r4 = androidx.constraintlayout.core.LinearSystem.POOL_SIZE
            if (r3 < r4) goto L34
            int r4 = r4 * 2
            androidx.constraintlayout.core.LinearSystem.POOL_SIZE = r4
            androidx.constraintlayout.core.SolverVariable[] r3 = r2.mPoolVariables
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            androidx.constraintlayout.core.SolverVariable[] r3 = (androidx.constraintlayout.core.SolverVariable[]) r3
            r2.mPoolVariables = r3
        L34:
            androidx.constraintlayout.core.SolverVariable[] r3 = r2.mPoolVariables
            int r4 = r2.mPoolVariablesCount
            int r1 = r4 + 1
            r2.mPoolVariablesCount = r1
            r3[r4] = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.acquireSolverVariable(androidx.constraintlayout.core.SolverVariable$Type, java.lang.String):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.LinearSystem.Row getGoal() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.LinearSystem$Row r0 = r1.mGoal
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getGoal():androidx.constraintlayout.core.LinearSystem$Row");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.ArrayRow getRow(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow[] r0 = r1.mRows
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getRow(int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    float getValueFor(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable$Type r0 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED
            androidx.constraintlayout.core.SolverVariable r2 = r1.getVariable(r2, r0)
            if (r2 != 0) goto Lf
            r2 = 0
            return r2
        Lf:
            float r2 = r2.computedValue
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getValueFor(java.lang.String):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getObjectVariableValue(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r2
            androidx.constraintlayout.core.SolverVariable r2 = r2.getSolverVariable()
            if (r2 == 0) goto L14
            float r2 = r2.computedValue
            r0 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r0
            int r2 = (int) r2
            return r2
        L14:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getObjectVariableValue(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.SolverVariable getVariable(java.lang.String r2, androidx.constraintlayout.core.SolverVariable.Type r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.SolverVariable> r0 = r1.mVariables
            if (r0 != 0) goto L10
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.mVariables = r0
        L10:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.SolverVariable> r0 = r1.mVariables
            java.lang.Object r0 = r0.get(r2)
            androidx.constraintlayout.core.SolverVariable r0 = (androidx.constraintlayout.core.SolverVariable) r0
            if (r0 != 0) goto L1e
            androidx.constraintlayout.core.SolverVariable r0 = r1.createVariable(r2, r3)
        L1e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getVariable(java.lang.String, androidx.constraintlayout.core.SolverVariable$Type):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void minimize() throws java.lang.Exception {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            r1 = 1
            if (r0 == 0) goto L10
            long r3 = r0.minimize
            long r3 = r3 + r1
            r0.minimize = r3
        L10:
            androidx.constraintlayout.core.LinearSystem$Row r0 = r5.mGoal
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1c
            r5.computeValues()
            return
        L1c:
            boolean r0 = r5.graphOptimizer
            if (r0 != 0) goto L2b
            boolean r0 = r5.newgraphOptimizer
            if (r0 == 0) goto L25
            goto L2b
        L25:
            androidx.constraintlayout.core.LinearSystem$Row r0 = r5.mGoal
            r5.minimizeGoal(r0)
            goto L56
        L2b:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L34
            long r3 = r0.graphOptimizer
            long r3 = r3 + r1
            r0.graphOptimizer = r3
        L34:
            r0 = 0
        L35:
            int r3 = r5.mNumRows
            if (r0 >= r3) goto L4a
            androidx.constraintlayout.core.ArrayRow[] r3 = r5.mRows
            r3 = r3[r0]
            boolean r3 = r3.isSimpleDefinition
            if (r3 != 0) goto L47
            androidx.constraintlayout.core.LinearSystem$Row r0 = r5.mGoal
            r5.minimizeGoal(r0)
            goto L56
        L47:
            int r0 = r0 + 1
            goto L35
        L4a:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L53
            long r3 = r0.fullySolved
            long r3 = r3 + r1
            r0.fullySolved = r3
        L53:
            r5.computeValues()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.minimize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void minimizeGoal(androidx.constraintlayout.core.LinearSystem.Row r6) throws java.lang.Exception {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r0 == 0) goto L2a
            long r1 = r0.minimizeGoal
            r3 = 1
            long r1 = r1 + r3
            r0.minimizeGoal = r1
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            long r1 = r0.maxVariables
            int r3 = r5.mNumColumns
            long r3 = (long) r3
            long r1 = java.lang.Math.max(r1, r3)
            r0.maxVariables = r1
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            long r1 = r0.maxRows
            int r3 = r5.mNumRows
            long r3 = (long) r3
            long r1 = java.lang.Math.max(r1, r3)
            r0.maxRows = r1
        L2a:
            r5.enforceBFS(r6)
            r0 = 0
            r5.optimize(r6, r0)
            r5.computeValues()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.minimizeGoal(androidx.constraintlayout.core.LinearSystem$Row):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void cleanupRows() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r7.mNumRows
            if (r0 >= r1) goto L5b
            androidx.constraintlayout.core.ArrayRow[] r1 = r7.mRows
            r1 = r1[r0]
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r2 = r1.variables
            int r2 = r2.getCurrentSize()
            r3 = 1
            if (r2 != 0) goto L19
            r1.isSimpleDefinition = r3
        L19:
            boolean r2 = r1.isSimpleDefinition
            if (r2 == 0) goto L59
            androidx.constraintlayout.core.SolverVariable r2 = r1.variable
            float r4 = r1.constantValue
            r2.computedValue = r4
            androidx.constraintlayout.core.SolverVariable r2 = r1.variable
            r2.removeFromRow(r1)
            r2 = r0
        L29:
            int r4 = r7.mNumRows
            int r5 = r4 + (-1)
            if (r2 >= r5) goto L39
            androidx.constraintlayout.core.ArrayRow[] r4 = r7.mRows
            int r5 = r2 + 1
            r6 = r4[r5]
            r4[r2] = r6
            r2 = r5
            goto L29
        L39:
            androidx.constraintlayout.core.ArrayRow[] r2 = r7.mRows
            int r5 = r4 + (-1)
            r6 = 0
            r2[r5] = r6
            int r4 = r4 + (-1)
            r7.mNumRows = r4
            int r0 = r0 + (-1)
            boolean r2 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            if (r2 == 0) goto L52
            androidx.constraintlayout.core.Cache r2 = r7.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r2 = r2.optimizedArrayRowPool
            r2.release(r1)
            goto L59
        L52:
            androidx.constraintlayout.core.Cache r2 = r7.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r2 = r2.arrayRowPool
            r2.release(r1)
        L59:
            int r0 = r0 + r3
            goto L6
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.cleanupRows():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addConstraint(androidx.constraintlayout.core.ArrayRow r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return
        L8:
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            r1 = 1
            if (r0 == 0) goto L1e
            long r3 = r0.constraints
            long r3 = r3 + r1
            r0.constraints = r3
            boolean r0 = r8.isSimpleDefinition
            if (r0 == 0) goto L1e
            androidx.constraintlayout.core.Metrics r0 = androidx.constraintlayout.core.LinearSystem.sMetrics
            long r3 = r0.simpleconstraints
            long r3 = r3 + r1
            r0.simpleconstraints = r3
        L1e:
            int r0 = r7.mNumRows
            r3 = 1
            int r0 = r0 + r3
            int r4 = r7.mMaxRows
            if (r0 >= r4) goto L2d
            int r0 = r7.mNumColumns
            int r0 = r0 + r3
            int r4 = r7.mMaxColumns
            if (r0 < r4) goto L30
        L2d:
            r7.increaseTableSize()
        L30:
            boolean r0 = r8.isSimpleDefinition
            r4 = 0
            if (r0 != 0) goto La8
            r8.updateFromSystem(r7)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L3f
            return
        L3f:
            r8.ensurePositiveConstant()
            boolean r0 = r8.chooseSubject(r7)
            if (r0 == 0) goto L9f
            androidx.constraintlayout.core.SolverVariable r0 = r7.createExtraVariable()
            r8.variable = r0
            int r5 = r7.mNumRows
            r7.addRow(r8)
            int r6 = r7.mNumRows
            int r5 = r5 + r3
            if (r6 != r5) goto L9f
            androidx.constraintlayout.core.LinearSystem$Row r4 = r7.mTempGoal
            r4.initFromRow(r8)
            androidx.constraintlayout.core.LinearSystem$Row r4 = r7.mTempGoal
            r7.optimize(r4, r3)
            int r4 = r0.definitionId
            r5 = -1
            if (r4 != r5) goto La0
            androidx.constraintlayout.core.SolverVariable r4 = r8.variable
            if (r4 != r0) goto L7d
            androidx.constraintlayout.core.SolverVariable r0 = r8.pickPivot(r0)
            if (r0 == 0) goto L7d
            androidx.constraintlayout.core.Metrics r4 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r4 == 0) goto L7a
            long r5 = r4.pivots
            long r5 = r5 + r1
            r4.pivots = r5
        L7a:
            r8.pivot(r0)
        L7d:
            boolean r0 = r8.isSimpleDefinition
            if (r0 != 0) goto L86
            androidx.constraintlayout.core.SolverVariable r0 = r8.variable
            r0.updateReferencesWithNewDefinition(r7, r8)
        L86:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            if (r0 == 0) goto L92
            androidx.constraintlayout.core.Cache r0 = r7.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r0 = r0.optimizedArrayRowPool
            r0.release(r8)
            goto L99
        L92:
            androidx.constraintlayout.core.Cache r0 = r7.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r0 = r0.arrayRowPool
            r0.release(r8)
        L99:
            int r0 = r7.mNumRows
            int r0 = r0 - r3
            r7.mNumRows = r0
            goto La0
        L9f:
            r3 = r4
        La0:
            boolean r0 = r8.hasKeyVariable()
            if (r0 != 0) goto La7
            return
        La7:
            r4 = r3
        La8:
            if (r4 != 0) goto Lad
            r7.addRow(r8)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addConstraint(androidx.constraintlayout.core.ArrayRow):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void addRow(androidx.constraintlayout.core.ArrayRow r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS
            if (r0 == 0) goto L15
            boolean r0 = r8.isSimpleDefinition
            if (r0 == 0) goto L15
            androidx.constraintlayout.core.SolverVariable r0 = r8.variable
            float r8 = r8.constantValue
            r0.setFinalValue(r7, r8)
            goto L2c
        L15:
            androidx.constraintlayout.core.ArrayRow[] r0 = r7.mRows
            int r1 = r7.mNumRows
            r0[r1] = r8
            androidx.constraintlayout.core.SolverVariable r0 = r8.variable
            int r1 = r7.mNumRows
            r0.definitionId = r1
            int r0 = r7.mNumRows
            int r0 = r0 + 1
            r7.mNumRows = r0
            androidx.constraintlayout.core.SolverVariable r0 = r8.variable
            r0.updateReferencesWithNewDefinition(r7, r8)
        L2c:
            boolean r8 = androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS
            if (r8 == 0) goto La8
            boolean r8 = r7.hasSimpleDefinition
            if (r8 == 0) goto La8
            r8 = 0
            r0 = r8
        L36:
            int r1 = r7.mNumRows
            if (r0 >= r1) goto La6
            androidx.constraintlayout.core.ArrayRow[] r1 = r7.mRows
            r1 = r1[r0]
            if (r1 != 0) goto L47
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.String r2 = "WTF"
            r1.println(r2)
        L47:
            androidx.constraintlayout.core.ArrayRow[] r1 = r7.mRows
            r1 = r1[r0]
            if (r1 == 0) goto La3
            boolean r1 = r1.isSimpleDefinition
            if (r1 == 0) goto La3
            androidx.constraintlayout.core.ArrayRow[] r1 = r7.mRows
            r1 = r1[r0]
            androidx.constraintlayout.core.SolverVariable r2 = r1.variable
            float r3 = r1.constantValue
            r2.setFinalValue(r7, r3)
            boolean r2 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            if (r2 == 0) goto L68
            androidx.constraintlayout.core.Cache r2 = r7.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r2 = r2.optimizedArrayRowPool
            r2.release(r1)
            goto L6f
        L68:
            androidx.constraintlayout.core.Cache r2 = r7.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r2 = r2.arrayRowPool
            r2.release(r1)
        L6f:
            androidx.constraintlayout.core.ArrayRow[] r1 = r7.mRows
            r2 = 0
            r1[r0] = r2
            int r1 = r0 + 1
            r3 = r1
        L77:
            int r4 = r7.mNumRows
            if (r1 >= r4) goto L97
            androidx.constraintlayout.core.ArrayRow[] r3 = r7.mRows
            int r4 = r1 + (-1)
            r5 = r3[r1]
            r3[r4] = r5
            androidx.constraintlayout.core.SolverVariable r3 = r5.variable
            int r3 = r3.definitionId
            if (r3 != r1) goto L91
            androidx.constraintlayout.core.ArrayRow[] r3 = r7.mRows
            r3 = r3[r4]
            androidx.constraintlayout.core.SolverVariable r3 = r3.variable
            r3.definitionId = r4
        L91:
            int r3 = r1 + 1
            r6 = r3
            r3 = r1
            r1 = r6
            goto L77
        L97:
            if (r3 >= r4) goto L9d
            androidx.constraintlayout.core.ArrayRow[] r1 = r7.mRows
            r1[r3] = r2
        L9d:
            int r4 = r4 + (-1)
            r7.mNumRows = r4
            int r0 = r0 + (-1)
        La3:
            int r0 = r0 + 1
            goto L36
        La6:
            r7.hasSimpleDefinition = r8
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addRow(androidx.constraintlayout.core.ArrayRow):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeRow(androidx.constraintlayout.core.ArrayRow r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isSimpleDefinition
            if (r0 == 0) goto L58
            androidx.constraintlayout.core.SolverVariable r0 = r5.variable
            if (r0 == 0) goto L58
            androidx.constraintlayout.core.SolverVariable r0 = r5.variable
            int r0 = r0.definitionId
            r1 = -1
            if (r0 == r1) goto L38
            androidx.constraintlayout.core.SolverVariable r0 = r5.variable
            int r0 = r0.definitionId
        L18:
            int r1 = r4.mNumRows
            int r2 = r1 + (-1)
            if (r0 >= r2) goto L34
            androidx.constraintlayout.core.ArrayRow[] r1 = r4.mRows
            int r2 = r0 + 1
            r1 = r1[r2]
            androidx.constraintlayout.core.SolverVariable r1 = r1.variable
            int r3 = r1.definitionId
            if (r3 != r2) goto L2c
            r1.definitionId = r0
        L2c:
            androidx.constraintlayout.core.ArrayRow[] r1 = r4.mRows
            r3 = r1[r2]
            r1[r0] = r3
            r0 = r2
            goto L18
        L34:
            int r1 = r1 + (-1)
            r4.mNumRows = r1
        L38:
            androidx.constraintlayout.core.SolverVariable r0 = r5.variable
            boolean r0 = r0.isFinalValue
            if (r0 != 0) goto L45
            androidx.constraintlayout.core.SolverVariable r0 = r5.variable
            float r1 = r5.constantValue
            r0.setFinalValue(r4, r1)
        L45:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE
            if (r0 == 0) goto L51
            androidx.constraintlayout.core.Cache r0 = r4.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r0 = r0.optimizedArrayRowPool
            r0.release(r5)
            goto L58
        L51:
            androidx.constraintlayout.core.Cache r0 = r4.mCache
            androidx.constraintlayout.core.Pools$Pool<androidx.constraintlayout.core.ArrayRow> r0 = r0.arrayRowPool
            r0.release(r5)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.removeRow(androidx.constraintlayout.core.ArrayRow):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int optimize(androidx.constraintlayout.core.LinearSystem.Row r13, boolean r14) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Metrics r14 = androidx.constraintlayout.core.LinearSystem.sMetrics
            r0 = 1
            if (r14 == 0) goto L10
            long r2 = r14.optimize
            long r2 = r2 + r0
            r14.optimize = r2
        L10:
            r14 = 0
            r2 = r14
        L12:
            int r3 = r12.mNumColumns
            if (r2 >= r3) goto L1d
            boolean[] r3 = r12.mAlreadyTestedCandidates
            r3[r2] = r14
            int r2 = r2 + 1
            goto L12
        L1d:
            r2 = r14
            r3 = r2
        L1f:
            if (r2 != 0) goto Lbb
            androidx.constraintlayout.core.Metrics r4 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r4 == 0) goto L2a
            long r5 = r4.iterations
            long r5 = r5 + r0
            r4.iterations = r5
        L2a:
            int r3 = r3 + 1
            int r4 = r12.mNumColumns
            int r4 = r4 * 2
            if (r3 < r4) goto L33
            return r3
        L33:
            androidx.constraintlayout.core.SolverVariable r4 = r13.getKey()
            r5 = 1
            if (r4 == 0) goto L44
            boolean[] r4 = r12.mAlreadyTestedCandidates
            androidx.constraintlayout.core.SolverVariable r6 = r13.getKey()
            int r6 = r6.id
            r4[r6] = r5
        L44:
            boolean[] r4 = r12.mAlreadyTestedCandidates
            androidx.constraintlayout.core.SolverVariable r4 = r13.getPivotCandidate(r12, r4)
            if (r4 == 0) goto L5b
            boolean[] r6 = r12.mAlreadyTestedCandidates
            int r7 = r4.id
            boolean r6 = r6[r7]
            if (r6 == 0) goto L55
            return r3
        L55:
            boolean[] r6 = r12.mAlreadyTestedCandidates
            int r7 = r4.id
            r6[r7] = r5
        L5b:
            if (r4 == 0) goto Lb8
            r5 = -1
            r6 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r7 = r14
            r8 = r5
        L63:
            int r9 = r12.mNumRows
            if (r7 >= r9) goto L97
            androidx.constraintlayout.core.ArrayRow[] r9 = r12.mRows
            r9 = r9[r7]
            androidx.constraintlayout.core.SolverVariable r10 = r9.variable
            androidx.constraintlayout.core.SolverVariable$Type r10 = r10.mType
            androidx.constraintlayout.core.SolverVariable$Type r11 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED
            if (r10 != r11) goto L74
            goto L94
        L74:
            boolean r10 = r9.isSimpleDefinition
            if (r10 == 0) goto L79
            goto L94
        L79:
            boolean r10 = r9.hasVariable(r4)
            if (r10 == 0) goto L94
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r10 = r9.variables
            float r10 = r10.get(r4)
            r11 = 0
            int r11 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r11 >= 0) goto L94
            float r9 = r9.constantValue
            float r9 = -r9
            float r9 = r9 / r10
            int r10 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r10 >= 0) goto L94
            r8 = r7
            r6 = r9
        L94:
            int r7 = r7 + 1
            goto L63
        L97:
            if (r8 <= r5) goto L1f
            androidx.constraintlayout.core.ArrayRow[] r6 = r12.mRows
            r6 = r6[r8]
            androidx.constraintlayout.core.SolverVariable r7 = r6.variable
            r7.definitionId = r5
            androidx.constraintlayout.core.Metrics r5 = androidx.constraintlayout.core.LinearSystem.sMetrics
            if (r5 == 0) goto Laa
            long r9 = r5.pivots
            long r9 = r9 + r0
            r5.pivots = r9
        Laa:
            r6.pivot(r4)
            androidx.constraintlayout.core.SolverVariable r4 = r6.variable
            r4.definitionId = r8
            androidx.constraintlayout.core.SolverVariable r4 = r6.variable
            r4.updateReferencesWithNewDefinition(r12, r6)
            goto L1f
        Lb8:
            r2 = r5
            goto L1f
        Lbb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.optimize(androidx.constraintlayout.core.LinearSystem$Row, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int enforceBFS(androidx.constraintlayout.core.LinearSystem.Row r20) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.enforceBFS(androidx.constraintlayout.core.LinearSystem$Row):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void computeValues() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r3.mNumRows
            if (r0 >= r1) goto L17
            androidx.constraintlayout.core.ArrayRow[] r1 = r3.mRows
            r1 = r1[r0]
            androidx.constraintlayout.core.SolverVariable r2 = r1.variable
            float r1 = r1.constantValue
            r2.computedValue = r1
            int r0 = r0 + 1
            goto L6
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.computeValues():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void displayRows() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.displaySolverVariables()
            java.lang.String r0 = ""
            r1 = 0
        Lb:
            int r2 = r4.mNumRows
            java.lang.String r3 = "\n"
            if (r1 >= r2) goto L3a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            androidx.constraintlayout.core.ArrayRow[] r2 = r4.mRows
            r2 = r2[r1]
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            int r1 = r1 + 1
            goto Lb
        L3a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            androidx.constraintlayout.core.LinearSystem$Row r1 = r4.mGoal
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.displayRows():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void displayReadableRows() {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.displayReadableRows():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void displayVariablesReadableRows() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.displaySolverVariables()
            java.lang.String r0 = ""
            r1 = 0
        Lb:
            int r2 = r5.mNumRows
            java.lang.String r3 = "\n"
            if (r1 >= r2) goto L4a
            androidx.constraintlayout.core.ArrayRow[] r2 = r5.mRows
            r2 = r2[r1]
            androidx.constraintlayout.core.SolverVariable r2 = r2.variable
            androidx.constraintlayout.core.SolverVariable$Type r2 = r2.mType
            androidx.constraintlayout.core.SolverVariable$Type r4 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED
            if (r2 != r4) goto L47
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            androidx.constraintlayout.core.ArrayRow[] r2 = r5.mRows
            r2 = r2[r1]
            java.lang.String r2 = r2.toReadableString()
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
        L47:
            int r1 = r1 + 1
            goto Lb
        L4a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            androidx.constraintlayout.core.LinearSystem$Row r1 = r5.mGoal
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.displayVariablesReadableRows():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getMemoryUsed() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r3.mNumRows
            if (r0 >= r2) goto L19
            androidx.constraintlayout.core.ArrayRow[] r2 = r3.mRows
            r2 = r2[r0]
            if (r2 == 0) goto L16
            int r2 = r2.sizeInBytes()
            int r1 = r1 + r2
        L16:
            int r0 = r0 + 1
            goto L7
        L19:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getMemoryUsed():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getNumEquations() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mNumRows
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getNumEquations():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getNumVariables() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mVariablesID
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getNumVariables():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void displaySystemInformation() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
            r2 = r1
        L8:
            int r3 = r6.TABLE_SIZE
            if (r1 >= r3) goto L1a
            androidx.constraintlayout.core.ArrayRow[] r3 = r6.mRows
            r3 = r3[r1]
            if (r3 == 0) goto L17
            int r3 = r3.sizeInBytes()
            int r2 = r2 + r3
        L17:
            int r1 = r1 + 1
            goto L8
        L1a:
            r1 = r0
            r3 = r1
        L1c:
            int r4 = r6.mNumRows
            if (r1 >= r4) goto L2e
            androidx.constraintlayout.core.ArrayRow[] r4 = r6.mRows
            r4 = r4[r1]
            if (r4 == 0) goto L2b
            int r4 = r4.sizeInBytes()
            int r3 = r3 + r4
        L2b:
            int r1 = r1 + 1
            goto L1c
        L2e:
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Linear System -> Table size: "
            r4.<init>(r5)
            int r5 = r6.TABLE_SIZE
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = " ("
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r6.TABLE_SIZE
            int r5 = r5 * r5
            java.lang.String r5 = r6.getDisplaySize(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ") -- row sizes: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r2 = r6.getDisplaySize(r2)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = ", actual size: "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r3 = r6.getDisplaySize(r3)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " rows: "
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r6.mNumRows
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "/"
            java.lang.StringBuilder r2 = r2.append(r3)
            int r4 = r6.mMaxRows
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = " cols: "
            java.lang.StringBuilder r2 = r2.append(r4)
            int r4 = r6.mNumColumns
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r6.mMaxColumns
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " 0 occupied cells, "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r0 = r6.getDisplaySize(r0)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r1.println(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.displaySystemInformation():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void displaySolverVariables() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Display Rows ("
            r0.<init>(r1)
            int r1 = r2.mNumRows
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "x"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.mNumColumns
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")\n"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.displaySolverVariables():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String getDisplaySize(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r4 * 4
            int r0 = r4 / 1024
            int r1 = r0 / 1024
            java.lang.String r2 = ""
            if (r1 <= 0) goto L23
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r0 = " Mb"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            return r4
        L23:
            if (r0 <= 0) goto L39
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r0 = " Kb"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            return r4
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " bytes"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getDisplaySize(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.Cache getCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.Cache r0 = r1.mCache
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getCache():androidx.constraintlayout.core.Cache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String getDisplayStrength(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 != r0) goto Lb
            java.lang.String r2 = "LOW"
            return r2
        Lb:
            r0 = 2
            if (r2 != r0) goto L11
            java.lang.String r2 = "MEDIUM"
            return r2
        L11:
            r0 = 3
            if (r2 != r0) goto L17
            java.lang.String r2 = "HIGH"
            return r2
        L17:
            r0 = 4
            if (r2 != r0) goto L1d
            java.lang.String r2 = "HIGHEST"
            return r2
        L1d:
            r0 = 5
            if (r2 != r0) goto L23
            java.lang.String r2 = "EQUALITY"
            return r2
        L23:
            r0 = 8
            if (r2 != r0) goto L2a
            java.lang.String r2 = "FIXED"
            return r2
        L2a:
            r0 = 6
            if (r2 != r0) goto L30
            java.lang.String r2 = "BARRIER"
            return r2
        L30:
            java.lang.String r2 = "NONE"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.getDisplayStrength(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addGreaterThan(androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, int r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow r0 = r3.createRow()
            androidx.constraintlayout.core.SolverVariable r1 = r3.createSlackVariable()
            r2 = 0
            r1.strength = r2
            r0.createRowGreaterThan(r4, r5, r1, r6)
            r4 = 8
            if (r7 == r4) goto L24
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r0.variables
            float r4 = r4.get(r1)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r4 * r5
            int r4 = (int) r4
            r3.addSingleError(r0, r4, r7)
        L24:
            r3.addConstraint(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addGreaterThan(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addGreaterBarrier(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, int r5, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow r6 = r2.createRow()
            androidx.constraintlayout.core.SolverVariable r0 = r2.createSlackVariable()
            r1 = 0
            r0.strength = r1
            r6.createRowGreaterThan(r3, r4, r0, r5)
            r2.addConstraint(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addGreaterBarrier(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addLowerThan(androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, int r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow r0 = r3.createRow()
            androidx.constraintlayout.core.SolverVariable r1 = r3.createSlackVariable()
            r2 = 0
            r1.strength = r2
            r0.createRowLowerThan(r4, r5, r1, r6)
            r4 = 8
            if (r7 == r4) goto L24
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r0.variables
            float r4 = r4.get(r1)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r4 * r5
            int r4 = (int) r4
            r3.addSingleError(r0, r4, r7)
        L24:
            r3.addConstraint(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addLowerThan(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addLowerBarrier(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, int r5, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow r6 = r2.createRow()
            androidx.constraintlayout.core.SolverVariable r0 = r2.createSlackVariable()
            r1 = 0
            r0.strength = r1
            r6.createRowLowerThan(r3, r4, r0, r5)
            r2.addConstraint(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addLowerBarrier(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addCentering(androidx.constraintlayout.core.SolverVariable r12, androidx.constraintlayout.core.SolverVariable r13, int r14, float r15, androidx.constraintlayout.core.SolverVariable r16, androidx.constraintlayout.core.SolverVariable r17, int r18, int r19) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r11
            r1 = r19
            androidx.constraintlayout.core.ArrayRow r10 = r11.createRow()
            r2 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r2.createRowCentering(r3, r4, r5, r6, r7, r8, r9)
            r2 = 8
            if (r1 == r2) goto L21
            r10.addError(r11, r1)
        L21:
            r11.addConstraint(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addCentering(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, float, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addRatio(androidx.constraintlayout.core.SolverVariable r8, androidx.constraintlayout.core.SolverVariable r9, androidx.constraintlayout.core.SolverVariable r10, androidx.constraintlayout.core.SolverVariable r11, float r12, int r13) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow r6 = r7.createRow()
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.createRowDimensionRatio(r1, r2, r3, r4, r5)
            r8 = 8
            if (r13 == r8) goto L19
            r6.addError(r7, r13)
        L19:
            r7.addConstraint(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addRatio(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, float, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addSynonym(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.definitionId
            r1 = -1
            if (r0 != r1) goto L2e
            if (r5 != 0) goto L2e
            boolean r5 = r4.isSynonym
            if (r5 == 0) goto L1a
            float r5 = r4.synonymDelta
            androidx.constraintlayout.core.Cache r5 = r2.mCache
            androidx.constraintlayout.core.SolverVariable[] r5 = r5.mIndexedVariables
            int r4 = r4.synonym
            r4 = r5[r4]
        L1a:
            boolean r5 = r3.isSynonym
            if (r5 == 0) goto L29
            float r4 = r3.synonymDelta
            androidx.constraintlayout.core.Cache r4 = r2.mCache
            androidx.constraintlayout.core.SolverVariable[] r4 = r4.mIndexedVariables
            int r3 = r3.synonym
            r3 = r4[r3]
            goto L33
        L29:
            r5 = 0
            r3.setSynonym(r2, r4, r5)
            goto L33
        L2e:
            r0 = 8
            r2.addEquality(r3, r4, r5, r0)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addSynonym(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow addEquality(androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, int r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.USE_BASIC_SYNONYMS
            r1 = 8
            if (r0 == 0) goto L1f
            if (r7 != r1) goto L1f
            boolean r0 = r5.isFinalValue
            if (r0 == 0) goto L1f
            int r0 = r4.definitionId
            r2 = -1
            if (r0 != r2) goto L1f
            float r5 = r5.computedValue
            float r6 = (float) r6
            float r5 = r5 + r6
            r4.setFinalValue(r3, r5)
            r4 = 0
            return r4
        L1f:
            androidx.constraintlayout.core.ArrayRow r0 = r3.createRow()
            r0.createRowEquals(r4, r5, r6)
            if (r7 == r1) goto L2b
            r0.addError(r3, r7)
        L2b:
            r3.addConstraint(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addEquality(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addEquality(androidx.constraintlayout.core.SolverVariable r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.USE_BASIC_SYNONYMS
            r1 = -1
            r2 = 1
            if (r0 == 0) goto L35
            int r0 = r6.definitionId
            if (r0 != r1) goto L35
            float r7 = (float) r7
            r6.setFinalValue(r5, r7)
            r0 = 0
        L14:
            int r1 = r5.mVariablesID
            int r1 = r1 + r2
            if (r0 >= r1) goto L34
            androidx.constraintlayout.core.Cache r1 = r5.mCache
            androidx.constraintlayout.core.SolverVariable[] r1 = r1.mIndexedVariables
            r1 = r1[r0]
            if (r1 == 0) goto L31
            boolean r3 = r1.isSynonym
            if (r3 == 0) goto L31
            int r3 = r1.synonym
            int r4 = r6.id
            if (r3 != r4) goto L31
            float r3 = r1.synonymDelta
            float r3 = r3 + r7
            r1.setFinalValue(r5, r3)
        L31:
            int r0 = r0 + 1
            goto L14
        L34:
            return
        L35:
            int r0 = r6.definitionId
            int r3 = r6.definitionId
            if (r3 == r1) goto L60
            androidx.constraintlayout.core.ArrayRow[] r1 = r5.mRows
            r0 = r1[r0]
            boolean r1 = r0.isSimpleDefinition
            if (r1 == 0) goto L47
            float r6 = (float) r7
            r0.constantValue = r6
            goto L6a
        L47:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r0.variables
            int r1 = r1.getCurrentSize()
            if (r1 != 0) goto L55
            r0.isSimpleDefinition = r2
            float r6 = (float) r7
            r0.constantValue = r6
            goto L6a
        L55:
            androidx.constraintlayout.core.ArrayRow r0 = r5.createRow()
            r0.createRowEquals(r6, r7)
            r5.addConstraint(r0)
            goto L6a
        L60:
            androidx.constraintlayout.core.ArrayRow r0 = r5.createRow()
            r0.createRowDefinition(r6, r7)
            r5.addConstraint(r0)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addEquality(androidx.constraintlayout.core.SolverVariable, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.ArrayRow createRowDimensionPercent(androidx.constraintlayout.core.LinearSystem r1, androidx.constraintlayout.core.SolverVariable r2, androidx.constraintlayout.core.SolverVariable r3, float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow r1 = r1.createRow()
            androidx.constraintlayout.core.ArrayRow r1 = r1.createRowDimensionPercent(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.createRowDimensionPercent(androidx.constraintlayout.core.LinearSystem, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, float):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addCenterPoint(androidx.constraintlayout.core.widgets.ConstraintWidget r19, androidx.constraintlayout.core.widgets.ConstraintWidget r20, float r21, int r22) {
        /*
            r18 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            r1 = r19
            r2 = r20
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r1.getAnchor(r3)
            androidx.constraintlayout.core.SolverVariable r5 = r0.createObjectVariable(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r1.getAnchor(r3)
            androidx.constraintlayout.core.SolverVariable r7 = r0.createObjectVariable(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r1.getAnchor(r3)
            androidx.constraintlayout.core.SolverVariable r3 = r0.createObjectVariable(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.getAnchor(r4)
            androidx.constraintlayout.core.SolverVariable r8 = r0.createObjectVariable(r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r2.getAnchor(r1)
            androidx.constraintlayout.core.SolverVariable r1 = r0.createObjectVariable(r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r2.getAnchor(r4)
            androidx.constraintlayout.core.SolverVariable r9 = r0.createObjectVariable(r4)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r2.getAnchor(r4)
            androidx.constraintlayout.core.SolverVariable r12 = r0.createObjectVariable(r4)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.getAnchor(r4)
            androidx.constraintlayout.core.SolverVariable r10 = r0.createObjectVariable(r2)
            androidx.constraintlayout.core.ArrayRow r2 = r18.createRow()
            r4 = r21
            double r13 = (double) r4
            double r15 = java.lang.Math.sin(r13)
            r4 = r22
            r17 = r3
            double r3 = (double) r4
            r19 = r12
            double r11 = r15 * r3
            float r11 = (float) r11
            r6 = r2
            r6.createRowWithAngle(r7, r8, r9, r10, r11)
            r0.addConstraint(r2)
            androidx.constraintlayout.core.ArrayRow r2 = r18.createRow()
            double r6 = java.lang.Math.cos(r13)
            double r6 = r6 * r3
            float r9 = (float) r6
            r4 = r2
            r6 = r17
            r7 = r1
            r8 = r19
            r4.createRowWithAngle(r5, r6, r7, r8, r9)
            r0.addConstraint(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.LinearSystem.addCenterPoint(androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.ConstraintWidget, float, int):void");
    }
}
