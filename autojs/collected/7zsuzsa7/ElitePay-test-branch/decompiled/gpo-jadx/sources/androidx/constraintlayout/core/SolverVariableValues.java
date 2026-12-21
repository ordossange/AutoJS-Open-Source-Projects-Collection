package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {
    private static final boolean DEBUG = false;
    private static final boolean HASH = true;
    private static float epsilon = 0.001f;
    private int HASH_SIZE;
    private final int NONE;
    private int SIZE;
    int head;
    int[] keys;
    protected final Cache mCache;
    int mCount;
    private final ArrayRow mRow;
    int[] next;
    int[] nextKeys;
    int[] previous;
    float[] values;
    int[] variables;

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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int sizeInBytes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.sizeInBytes():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    SolverVariableValues(androidx.constraintlayout.core.ArrayRow r4, androidx.constraintlayout.core.Cache r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = -1
            r3.NONE = r0
            r1 = 16
            r3.SIZE = r1
            r3.HASH_SIZE = r1
            int[] r2 = new int[r1]
            r3.keys = r2
            int[] r2 = new int[r1]
            r3.nextKeys = r2
            int[] r2 = new int[r1]
            r3.variables = r2
            float[] r2 = new float[r1]
            r3.values = r2
            int[] r2 = new int[r1]
            r3.previous = r2
            int[] r1 = new int[r1]
            r3.next = r1
            r1 = 0
            r3.mCount = r1
            r3.head = r0
            r3.mRow = r4
            r3.mCache = r5
            r3.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.<init>(androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.Cache):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int getCurrentSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mCount
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.getCurrentSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public androidx.constraintlayout.core.SolverVariable getVariable(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.mCount
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            int r2 = r6.head
            r3 = 0
        Le:
            if (r3 >= r0) goto L2a
            r4 = -1
            if (r3 != r7) goto L20
            if (r2 == r4) goto L20
            androidx.constraintlayout.core.Cache r7 = r6.mCache
            androidx.constraintlayout.core.SolverVariable[] r7 = r7.mIndexedVariables
            int[] r0 = r6.variables
            r0 = r0[r2]
            r7 = r7[r0]
            return r7
        L20:
            int[] r5 = r6.next
            r2 = r5[r2]
            if (r2 != r4) goto L27
            goto L2a
        L27:
            int r3 = r3 + 1
            goto Le
        L2a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.getVariable(int):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float getVariableValue(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mCount
            int r1 = r4.head
            r2 = 0
        La:
            if (r2 >= r0) goto L1e
            if (r2 != r5) goto L13
            float[] r5 = r4.values
            r5 = r5[r1]
            return r5
        L13:
            int[] r3 = r4.next
            r1 = r3[r1]
            r3 = -1
            if (r1 != r3) goto L1b
            goto L1e
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.getVariableValue(int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean contains(androidx.constraintlayout.core.SolverVariable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.contains(androidx.constraintlayout.core.SolverVariable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int indexOf(androidx.constraintlayout.core.SolverVariable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mCount
            r1 = -1
            if (r0 == 0) goto L38
            if (r4 != 0) goto Ld
            goto L38
        Ld:
            int r4 = r4.id
            int r0 = r3.HASH_SIZE
            int r0 = r4 % r0
            int[] r2 = r3.keys
            r0 = r2[r0]
            if (r0 != r1) goto L1a
            return r1
        L1a:
            int[] r2 = r3.variables
            r2 = r2[r0]
            if (r2 != r4) goto L21
            return r0
        L21:
            int[] r2 = r3.nextKeys
            r0 = r2[r0]
            if (r0 == r1) goto L2e
            int[] r2 = r3.variables
            r2 = r2[r0]
            if (r2 == r4) goto L2e
            goto L21
        L2e:
            if (r0 != r1) goto L31
            return r1
        L31:
            int[] r2 = r3.variables
            r2 = r2[r0]
            if (r2 != r4) goto L38
            return r0
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.indexOf(androidx.constraintlayout.core.SolverVariable):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float get(androidx.constraintlayout.core.SolverVariable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto L11
            float[] r0 = r1.values
            r2 = r0[r2]
            return r2
        L11:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.get(androidx.constraintlayout.core.SolverVariable):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void display() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mCount
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.String r2 = "{ "
            r1.print(r2)
            r1 = 0
        Lf:
            if (r1 >= r0) goto L41
            androidx.constraintlayout.core.SolverVariable r2 = r5.getVariable(r1)
            if (r2 != 0) goto L18
            goto L3e
        L18:
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = " = "
            java.lang.StringBuilder r2 = r2.append(r4)
            float r4 = r5.getVariableValue(r1)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = " "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r3.print(r2)
        L3e:
            int r1 = r1 + 1
            goto Lf
        L41:
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = " }"
            r0.println(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.display():void");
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
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mCount
            r1 = 0
            r2 = r1
        L9:
            if (r2 >= r0) goto L19
            androidx.constraintlayout.core.SolverVariable r3 = r5.getVariable(r2)
            if (r3 == 0) goto L16
            androidx.constraintlayout.core.ArrayRow r4 = r5.mRow
            r3.removeFromRow(r4)
        L16:
            int r2 = r2 + 1
            goto L9
        L19:
            r0 = r1
        L1a:
            int r2 = r5.SIZE
            r3 = -1
            if (r0 >= r2) goto L2a
            int[] r2 = r5.variables
            r2[r0] = r3
            int[] r2 = r5.nextKeys
            r2[r0] = r3
            int r0 = r0 + 1
            goto L1a
        L2a:
            r0 = r1
        L2b:
            int r2 = r5.HASH_SIZE
            if (r0 >= r2) goto L36
            int[] r2 = r5.keys
            r2[r0] = r3
            int r0 = r0 + 1
            goto L2b
        L36:
            r5.mCount = r1
            r5.head = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void increaseSize() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.SIZE
            int r0 = r0 * 2
            int[] r1 = r4.variables
            int[] r1 = java.util.Arrays.copyOf(r1, r0)
            r4.variables = r1
            float[] r1 = r4.values
            float[] r1 = java.util.Arrays.copyOf(r1, r0)
            r4.values = r1
            int[] r1 = r4.previous
            int[] r1 = java.util.Arrays.copyOf(r1, r0)
            r4.previous = r1
            int[] r1 = r4.next
            int[] r1 = java.util.Arrays.copyOf(r1, r0)
            r4.next = r1
            int[] r1 = r4.nextKeys
            int[] r1 = java.util.Arrays.copyOf(r1, r0)
            r4.nextKeys = r1
            int r1 = r4.SIZE
        L33:
            if (r1 >= r0) goto L41
            int[] r2 = r4.variables
            r3 = -1
            r2[r1] = r3
            int[] r2 = r4.nextKeys
            r2[r1] = r3
            int r1 = r1 + 1
            goto L33
        L41:
            r4.SIZE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.increaseSize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addToHashMap(androidx.constraintlayout.core.SolverVariable r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r4.id
            int r0 = r3.HASH_SIZE
            int r4 = r4 % r0
            int[] r0 = r3.keys
            r1 = r0[r4]
            r2 = -1
            if (r1 != r2) goto L14
            r0[r4] = r5
            goto L1e
        L14:
            int[] r4 = r3.nextKeys
            r0 = r4[r1]
            if (r0 == r2) goto L1c
            r1 = r0
            goto L14
        L1c:
            r4[r1] = r5
        L1e:
            int[] r4 = r3.nextKeys
            r4[r5] = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.addToHashMap(androidx.constraintlayout.core.SolverVariable, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void displayHash() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r7.HASH_SIZE
            if (r1 >= r2) goto L67
            int[] r2 = r7.keys
            r2 = r2[r1]
            r3 = -1
            if (r2 == r3) goto L64
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r4 = r7.hashCode()
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = " hash ["
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r4 = "] => "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            int[] r4 = r7.keys
            r4 = r4[r1]
            r5 = r0
        L38:
            if (r5 != 0) goto L5f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.String r6 = " "
            java.lang.StringBuilder r2 = r2.append(r6)
            int[] r6 = r7.variables
            r6 = r6[r4]
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r2 = r2.toString()
            int[] r6 = r7.nextKeys
            r6 = r6[r4]
            if (r6 == r3) goto L5d
            r4 = r6
            goto L38
        L5d:
            r5 = 1
            goto L38
        L5f:
            java.io.PrintStream r3 = java.lang.System.out
            r3.println(r2)
        L64:
            int r1 = r1 + 1
            goto L7
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.displayHash():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void removeFromHashMap(androidx.constraintlayout.core.SolverVariable r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.id
            int r1 = r5.HASH_SIZE
            int r0 = r0 % r1
            int[] r1 = r5.keys
            r1 = r1[r0]
            r2 = -1
            if (r1 != r2) goto L12
            return
        L12:
            int r6 = r6.id
            int[] r3 = r5.variables
            r3 = r3[r1]
            if (r3 != r6) goto L25
            int[] r6 = r5.keys
            int[] r3 = r5.nextKeys
            r4 = r3[r1]
            r6[r0] = r4
            r3[r1] = r2
            goto L41
        L25:
            int[] r0 = r5.nextKeys
            r3 = r0[r1]
            if (r3 == r2) goto L33
            int[] r4 = r5.variables
            r4 = r4[r3]
            if (r4 == r6) goto L33
            r1 = r3
            goto L25
        L33:
            if (r3 == r2) goto L41
            int[] r4 = r5.variables
            r4 = r4[r3]
            if (r4 != r6) goto L41
            r6 = r0[r3]
            r0[r1] = r6
            r0[r3] = r2
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.removeFromHashMap(androidx.constraintlayout.core.SolverVariable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addVariable(int r3, androidx.constraintlayout.core.SolverVariable r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r2.variables
            int r1 = r4.id
            r0[r3] = r1
            float[] r0 = r2.values
            r0[r3] = r5
            int[] r5 = r2.previous
            r0 = -1
            r5[r3] = r0
            int[] r5 = r2.next
            r5[r3] = r0
            androidx.constraintlayout.core.ArrayRow r3 = r2.mRow
            r4.addToRow(r3)
            int r3 = r4.usageInRowCount
            int r3 = r3 + 1
            r4.usageInRowCount = r3
            int r3 = r2.mCount
            int r3 = r3 + 1
            r2.mCount = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.addVariable(int, androidx.constraintlayout.core.SolverVariable, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int findEmptySlot() {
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
            int r1 = r3.SIZE
            r2 = -1
            if (r0 >= r1) goto L15
            int[] r1 = r3.variables
            r1 = r1[r0]
            if (r1 != r2) goto L12
            return r0
        L12:
            int r0 = r0 + 1
            goto L6
        L15:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.findEmptySlot():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void insertVariable(int r4, androidx.constraintlayout.core.SolverVariable r5, float r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.findEmptySlot()
            r3.addVariable(r0, r5, r6)
            r6 = -1
            if (r4 == r6) goto L1c
            int[] r1 = r3.previous
            r1[r0] = r4
            int[] r1 = r3.next
            r2 = r1[r4]
            r1[r0] = r2
            r1[r4] = r0
            goto L31
        L1c:
            int[] r4 = r3.previous
            r4[r0] = r6
            int r4 = r3.mCount
            if (r4 <= 0) goto L2d
            int[] r4 = r3.next
            int r1 = r3.head
            r4[r0] = r1
            r3.head = r0
            goto L31
        L2d:
            int[] r4 = r3.next
            r4[r0] = r6
        L31:
            int[] r4 = r3.next
            r4 = r4[r0]
            if (r4 == r6) goto L3b
            int[] r6 = r3.previous
            r6[r4] = r0
        L3b:
            r3.addToHashMap(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.insertVariable(int, androidx.constraintlayout.core.SolverVariable, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void put(androidx.constraintlayout.core.SolverVariable r8, float r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = androidx.constraintlayout.core.SolverVariableValues.epsilon
            float r1 = -r0
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            r2 = 1
            if (r1 <= 0) goto L15
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            r7.remove(r8, r2)
            return
        L15:
            int r0 = r7.mCount
            r1 = 0
            if (r0 != 0) goto L23
            r7.addVariable(r1, r8, r9)
            r7.addToHashMap(r8, r1)
            r7.head = r1
            goto L63
        L23:
            int r0 = r7.indexOf(r8)
            r3 = -1
            if (r0 == r3) goto L2f
            float[] r8 = r7.values
            r8[r0] = r9
            goto L63
        L2f:
            int r0 = r7.mCount
            int r0 = r0 + r2
            int r2 = r7.SIZE
            if (r0 < r2) goto L39
            r7.increaseSize()
        L39:
            int r0 = r7.mCount
            int r2 = r7.head
            r4 = r3
        L3e:
            if (r1 >= r0) goto L60
            int[] r5 = r7.variables
            r5 = r5[r2]
            int r6 = r8.id
            if (r5 != r6) goto L4d
            float[] r8 = r7.values
            r8[r2] = r9
            return
        L4d:
            int[] r5 = r7.variables
            r5 = r5[r2]
            int r6 = r8.id
            if (r5 >= r6) goto L56
            r4 = r2
        L56:
            int[] r5 = r7.next
            r2 = r5[r2]
            if (r2 != r3) goto L5d
            goto L60
        L5d:
            int r1 = r1 + 1
            goto L3e
        L60:
            r7.insertVariable(r4, r8, r9)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.put(androidx.constraintlayout.core.SolverVariable, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float remove(androidx.constraintlayout.core.SolverVariable r8, boolean r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.indexOf(r8)
            r1 = -1
            if (r0 != r1) goto Le
            r8 = 0
            return r8
        Le:
            r7.removeFromHashMap(r8)
            float[] r2 = r7.values
            r2 = r2[r0]
            int r3 = r7.head
            if (r3 != r0) goto L1f
            int[] r3 = r7.next
            r3 = r3[r0]
            r7.head = r3
        L1f:
            int[] r3 = r7.variables
            r3[r0] = r1
            int[] r3 = r7.previous
            r4 = r3[r0]
            if (r4 == r1) goto L2f
            int[] r5 = r7.next
            r6 = r5[r0]
            r5[r4] = r6
        L2f:
            int[] r4 = r7.next
            r4 = r4[r0]
            if (r4 == r1) goto L39
            r0 = r3[r0]
            r3[r4] = r0
        L39:
            int r0 = r7.mCount
            int r0 = r0 + (-1)
            r7.mCount = r0
            int r0 = r8.usageInRowCount
            int r0 = r0 + (-1)
            r8.usageInRowCount = r0
            if (r9 == 0) goto L4c
            androidx.constraintlayout.core.ArrayRow r9 = r7.mRow
            r8.removeFromRow(r9)
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.remove(androidx.constraintlayout.core.SolverVariable, boolean):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void add(androidx.constraintlayout.core.SolverVariable r5, float r6, boolean r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = androidx.constraintlayout.core.SolverVariableValues.epsilon
            float r1 = -r0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L11
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L11
            return
        L11:
            int r0 = r4.indexOf(r5)
            r1 = -1
            if (r0 != r1) goto L1c
            r4.put(r5, r6)
            goto L34
        L1c:
            float[] r1 = r4.values
            r2 = r1[r0]
            float r2 = r2 + r6
            r1[r0] = r2
            float r6 = androidx.constraintlayout.core.SolverVariableValues.epsilon
            float r3 = -r6
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L34
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 >= 0) goto L34
            r6 = 0
            r1[r0] = r6
            r4.remove(r5, r7)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.add(androidx.constraintlayout.core.SolverVariable, float, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float use(androidx.constraintlayout.core.ArrayRow r8, boolean r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r0 = r8.variable
            float r0 = r7.get(r0)
            androidx.constraintlayout.core.SolverVariable r1 = r8.variable
            r7.remove(r1, r9)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r8 = r8.variables
            androidx.constraintlayout.core.SolverVariableValues r8 = (androidx.constraintlayout.core.SolverVariableValues) r8
            int r1 = r8.getCurrentSize()
            int r2 = r8.head
            r2 = 0
            r3 = r2
        L1c:
            if (r2 >= r1) goto L3c
            int[] r4 = r8.variables
            r4 = r4[r3]
            r5 = -1
            if (r4 == r5) goto L39
            float[] r4 = r8.values
            r4 = r4[r3]
            androidx.constraintlayout.core.Cache r5 = r7.mCache
            androidx.constraintlayout.core.SolverVariable[] r5 = r5.mIndexedVariables
            int[] r6 = r8.variables
            r6 = r6[r3]
            r5 = r5[r6]
            float r4 = r4 * r0
            r7.add(r5, r4, r9)
            int r2 = r2 + 1
        L39:
            int r3 = r3 + 1
            goto L1c
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.use(androidx.constraintlayout.core.ArrayRow, boolean):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void invert() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.mCount
            int r1 = r6.head
            r2 = 0
        La:
            if (r2 >= r0) goto L20
            float[] r3 = r6.values
            r4 = r3[r1]
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r4 * r5
            r3[r1] = r4
            int[] r3 = r6.next
            r1 = r3[r1]
            r3 = -1
            if (r1 != r3) goto L1d
            goto L20
        L1d:
            int r2 = r2 + 1
            goto La
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.invert():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void divideByAmount(float r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mCount
            int r1 = r5.head
            r2 = 0
        La:
            if (r2 >= r0) goto L1e
            float[] r3 = r5.values
            r4 = r3[r1]
            float r4 = r4 / r6
            r3[r1] = r4
            int[] r3 = r5.next
            r1 = r3[r1]
            r3 = -1
            if (r1 != r3) goto L1b
            goto L1e
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariableValues.divideByAmount(float):void");
    }
}
