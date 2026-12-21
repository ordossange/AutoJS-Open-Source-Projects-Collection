package androidx.constraintlayout.core;

import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {
    private static final boolean DEBUG = false;
    private static final boolean FULL_NEW_CHECK = false;
    float constantValue;
    boolean isSimpleDefinition;
    boolean used;
    SolverVariable variable;
    public ArrayRowVariables variables;
    ArrayList<SolverVariable> variablesToUpdate;

    public interface ArrayRowVariables {
        void add(SolverVariable solverVariable, float f, boolean z);

        void clear();

        boolean contains(SolverVariable solverVariable);

        void display();

        void divideByAmount(float f);

        float get(SolverVariable solverVariable);

        int getCurrentSize();

        SolverVariable getVariable(int i);

        float getVariableValue(int i);

        int indexOf(SolverVariable solverVariable);

        void invert();

        void put(SolverVariable solverVariable, float f);

        float remove(SolverVariable solverVariable, boolean z);

        int sizeInBytes();

        float use(ArrayRow arrayRow, boolean z);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArrayRow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.variable = r0
            r0 = 0
            r2.constantValue = r0
            r0 = 0
            r2.used = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.variablesToUpdate = r1
            r2.isSimpleDefinition = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArrayRow(androidx.constraintlayout.core.Cache r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.variable = r0
            r0 = 0
            r2.constantValue = r0
            r0 = 0
            r2.used = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.variablesToUpdate = r1
            r2.isSimpleDefinition = r0
            androidx.constraintlayout.core.ArrayLinkedVariables r0 = new androidx.constraintlayout.core.ArrayLinkedVariables
            r0.<init>(r2, r3)
            r2.variables = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.<init>(androidx.constraintlayout.core.Cache):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasKeyVariable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r0 = r2.variable
            if (r0 == 0) goto L18
            androidx.constraintlayout.core.SolverVariable$Type r0 = r0.mType
            androidx.constraintlayout.core.SolverVariable$Type r1 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED
            if (r0 == r1) goto L16
            float r0 = r2.constantValue
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L18
        L16:
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.hasKeyVariable():boolean");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.toReadableString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String toReadableString() {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.toReadableString():java.lang.String");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.variable = r0
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r1.variables
            r0.clear()
            r0 = 0
            r1.constantValue = r0
            r0 = 0
            r1.isSimpleDefinition = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasVariable(androidx.constraintlayout.core.SolverVariable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r1.variables
            boolean r2 = r0.contains(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.hasVariable(androidx.constraintlayout.core.SolverVariable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.ArrayRow createRowDefinition(androidx.constraintlayout.core.SolverVariable r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.variable = r2
            float r3 = (float) r3
            r2.computedValue = r3
            r1.constantValue = r3
            r2 = 1
            r1.isSimpleDefinition = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowDefinition(androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowEquals(androidx.constraintlayout.core.SolverVariable r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 >= 0) goto L14
            int r3 = r3 * (-1)
            float r3 = (float) r3
            r1.constantValue = r3
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r1.variables
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.put(r2, r0)
            goto L1e
        L14:
            float r3 = (float) r3
            r1.constantValue = r3
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r1.variables
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.put(r2, r0)
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowEquals(androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowEquals(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 == 0) goto L10
            if (r5 >= 0) goto Ld
            int r5 = r5 * (-1)
            r0 = 1
        Ld:
            float r5 = (float) r5
            r2.constantValue = r5
        L10:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L21
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.put(r3, r5)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r1)
            goto L2b
        L21:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.put(r3, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r5)
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowEquals(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.ArrayRow addSingleError(androidx.constraintlayout.core.SolverVariable r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r1.variables
            float r3 = (float) r3
            r0.put(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.addSingleError(androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowGreaterThan(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 == 0) goto L10
            if (r6 >= 0) goto Ld
            int r6 = r6 * (-1)
            r0 = 1
        Ld:
            float r6 = (float) r6
            r2.constantValue = r6
        L10:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L26
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.put(r3, r6)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r5, r1)
            goto L35
        L26:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.put(r3, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r6)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r5, r6)
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowGreaterThan(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowGreaterThan(androidx.constraintlayout.core.SolverVariable r2, int r3, androidx.constraintlayout.core.SolverVariable r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r3 = (float) r3
            r1.constantValue = r3
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r1.variables
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.put(r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowGreaterThan(androidx.constraintlayout.core.SolverVariable, int, androidx.constraintlayout.core.SolverVariable):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowLowerThan(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 == 0) goto L10
            if (r6 >= 0) goto Ld
            int r6 = r6 * (-1)
            r0 = 1
        Ld:
            float r6 = (float) r6
            r2.constantValue = r6
        L10:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L26
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.put(r3, r6)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r5, r6)
            goto L35
        L26:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.put(r3, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r6)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r5, r1)
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowLowerThan(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowEqualMatchDimensions(float r5, float r6, float r7, androidx.constraintlayout.core.SolverVariable r8, androidx.constraintlayout.core.SolverVariable r9, androidx.constraintlayout.core.SolverVariable r10, androidx.constraintlayout.core.SolverVariable r11) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r4.constantValue = r0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L4c
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L15
            goto L4c
        L15:
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 != 0) goto L24
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r8, r3)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r9, r2)
            goto L60
        L24:
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L33
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r10, r3)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r11, r2)
            goto L60
        L33:
            float r5 = r5 / r6
            float r7 = r7 / r6
            float r5 = r5 / r7
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r4.variables
            r6.put(r8, r3)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r4.variables
            r6.put(r9, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r4.variables
            r6.put(r11, r5)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r4.variables
            float r5 = -r5
            r6.put(r10, r5)
            goto L60
        L4c:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r8, r3)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r9, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r11, r3)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r4.variables
            r5.put(r10, r2)
        L60:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowEqualMatchDimensions(float, float, float, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowEqualDimension(float r4, float r5, float r6, androidx.constraintlayout.core.SolverVariable r7, int r8, androidx.constraintlayout.core.SolverVariable r9, int r10, androidx.constraintlayout.core.SolverVariable r11, int r12, androidx.constraintlayout.core.SolverVariable r13, int r14) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L37
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L13
            goto L37
        L13:
            float r4 = r4 / r5
            float r6 = r6 / r5
            float r4 = r4 / r6
            int r5 = -r8
            int r5 = r5 - r10
            float r5 = (float) r5
            float r6 = (float) r12
            float r6 = r6 * r4
            float r5 = r5 + r6
            float r6 = (float) r14
            float r6 = r6 * r4
            float r5 = r5 + r6
            r3.constantValue = r5
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            r5.put(r7, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            r5.put(r9, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            r5.put(r13, r4)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            float r4 = -r4
            r5.put(r11, r4)
            goto L52
        L37:
            int r4 = -r8
            int r4 = r4 - r10
            int r4 = r4 + r12
            int r4 = r4 + r14
            float r4 = (float) r4
            r3.constantValue = r4
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r3.variables
            r4.put(r7, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r3.variables
            r4.put(r9, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r3.variables
            r4.put(r13, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r3.variables
            r4.put(r11, r1)
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowEqualDimension(float, float, float, androidx.constraintlayout.core.SolverVariable, int, androidx.constraintlayout.core.SolverVariable, int, androidx.constraintlayout.core.SolverVariable, int, androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.ArrayRow createRowCentering(androidx.constraintlayout.core.SolverVariable r6, androidx.constraintlayout.core.SolverVariable r7, int r8, float r9, androidx.constraintlayout.core.SolverVariable r10, androidx.constraintlayout.core.SolverVariable r11, int r12) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r7 != r10) goto L1b
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r8 = r5.variables
            r8.put(r6, r0)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r11, r0)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r8 = -1073741824(0xffffffffc0000000, float:-2.0)
            r6.put(r7, r8)
            return r5
        L1b:
            r1 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L41
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r9 = r5.variables
            r9.put(r6, r0)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r7, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r10, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r11, r0)
            if (r8 > 0) goto L3b
            if (r12 <= 0) goto L8f
        L3b:
            int r6 = -r8
            int r6 = r6 + r12
            float r6 = (float) r6
            r5.constantValue = r6
            goto L8f
        L41:
            r1 = 0
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 > 0) goto L54
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r9 = r5.variables
            r9.put(r6, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r7, r0)
            float r6 = (float) r8
            r5.constantValue = r6
            goto L8f
        L54:
            int r1 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r1 < 0) goto L67
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r11, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            r6.put(r10, r0)
            int r6 = -r12
            float r6 = (float) r6
            r5.constantValue = r6
            goto L8f
        L67:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r5.variables
            float r3 = r0 - r9
            float r4 = r3 * r0
            r1.put(r6, r4)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            float r1 = r3 * r2
            r6.put(r7, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            float r2 = r2 * r9
            r6.put(r10, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r5.variables
            float r0 = r0 * r9
            r6.put(r11, r0)
            if (r8 > 0) goto L87
            if (r12 <= 0) goto L8f
        L87:
            int r6 = -r8
            float r6 = (float) r6
            float r6 = r6 * r3
            float r7 = (float) r12
            float r7 = r7 * r9
            float r6 = r6 + r7
            r5.constantValue = r6
        L8f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowCentering(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int, float, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow addError(androidx.constraintlayout.core.LinearSystem r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            java.lang.String r1 = "ep"
            androidx.constraintlayout.core.SolverVariable r1 = r4.createErrorVariable(r5, r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.put(r1, r2)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            java.lang.String r1 = "em"
            androidx.constraintlayout.core.SolverVariable r4 = r4.createErrorVariable(r5, r1)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.put(r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.addError(androidx.constraintlayout.core.LinearSystem, int):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.ArrayRow createRowDimensionPercent(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.put(r3, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowDimensionPercent(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, float):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowDimensionRatio(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, androidx.constraintlayout.core.SolverVariable r6, float r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.put(r3, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.put(r4, r0)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r5, r7)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            float r4 = -r7
            r3.put(r6, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowDimensionRatio(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, float):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.ArrayRow createRowWithAngle(androidx.constraintlayout.core.SolverVariable r3, androidx.constraintlayout.core.SolverVariable r4, androidx.constraintlayout.core.SolverVariable r5, androidx.constraintlayout.core.SolverVariable r6, float r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r1 = 1056964608(0x3f000000, float:0.5)
            r0.put(r5, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r2.variables
            r5.put(r6, r1)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r2.variables
            r6 = -1090519040(0xffffffffbf000000, float:-0.5)
            r5.put(r3, r6)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r2.variables
            r3.put(r4, r6)
            float r3 = -r7
            r2.constantValue = r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.createRowWithAngle(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, float):androidx.constraintlayout.core.ArrayRow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int sizeInBytes() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r0 = r2.variable
            if (r0 == 0) goto Lb
            r0 = 4
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r0 = r0 + 8
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r2.variables
            int r1 = r1.sizeInBytes()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.sizeInBytes():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void ensurePositiveConstant() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.constantValue
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto L16
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r0 = r0 * r1
            r2.constantValue = r0
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            r0.invert()
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.ensurePositiveConstant():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean chooseSubject(androidx.constraintlayout.core.LinearSystem r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r3 = r2.chooseSubjectInVariables(r3)
            r0 = 1
            if (r3 != 0) goto Le
            r3 = r0
            goto L12
        Le:
            r2.pivot(r3)
            r3 = 0
        L12:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r2.variables
            int r1 = r1.getCurrentSize()
            if (r1 != 0) goto L1c
            r2.isSimpleDefinition = r0
        L1c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.chooseSubject(androidx.constraintlayout.core.LinearSystem):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.SolverVariable chooseSubjectInVariables(androidx.constraintlayout.core.LinearSystem r15) {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r14.variables
            int r0 = r0.getCurrentSize()
            r1 = 0
            r2 = 0
            r3 = 0
            r7 = r2
            r8 = r7
            r4 = r3
            r5 = r4
            r6 = r5
            r3 = r1
        L14:
            if (r4 >= r0) goto L6f
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r9 = r14.variables
            float r9 = r9.getVariableValue(r4)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r10 = r14.variables
            androidx.constraintlayout.core.SolverVariable r10 = r10.getVariable(r4)
            androidx.constraintlayout.core.SolverVariable$Type r11 = r10.mType
            androidx.constraintlayout.core.SolverVariable$Type r12 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED
            r13 = 1
            if (r11 != r12) goto L48
            if (r1 != 0) goto L33
            boolean r1 = r14.isNew(r10, r15)
        L2f:
            r5 = r1
            r7 = r9
            r1 = r10
            goto L6c
        L33:
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 <= 0) goto L3c
            boolean r1 = r14.isNew(r10, r15)
            goto L2f
        L3c:
            if (r5 != 0) goto L6c
            boolean r11 = r14.isNew(r10, r15)
            if (r11 == 0) goto L6c
            r7 = r9
            r1 = r10
            r5 = r13
            goto L6c
        L48:
            if (r1 != 0) goto L6c
            int r11 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r11 >= 0) goto L6c
            if (r3 != 0) goto L58
            boolean r3 = r14.isNew(r10, r15)
        L54:
            r6 = r3
            r8 = r9
            r3 = r10
            goto L6c
        L58:
            int r11 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r11 <= 0) goto L61
            boolean r3 = r14.isNew(r10, r15)
            goto L54
        L61:
            if (r6 != 0) goto L6c
            boolean r11 = r14.isNew(r10, r15)
            if (r11 == 0) goto L6c
            r8 = r9
            r3 = r10
            r6 = r13
        L6c:
            int r4 = r4 + 1
            goto L14
        L6f:
            if (r1 == 0) goto L72
            return r1
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.chooseSubjectInVariables(androidx.constraintlayout.core.LinearSystem):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isNew(androidx.constraintlayout.core.SolverVariable r2, androidx.constraintlayout.core.LinearSystem r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.usageInRowCount
            r3 = 1
            if (r2 > r3) goto Lb
            goto Lc
        Lb:
            r3 = 0
        Lc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.isNew(androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.LinearSystem):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void pivot(androidx.constraintlayout.core.SolverVariable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r0 = r3.variable
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 == 0) goto L18
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r2 = r3.variables
            r2.put(r0, r1)
            androidx.constraintlayout.core.SolverVariable r0 = r3.variable
            r2 = -1
            r0.definitionId = r2
            r0 = 0
            r3.variable = r0
        L18:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            r2 = 1
            float r0 = r0.remove(r4, r2)
            float r0 = r0 * r1
            r3.variable = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L29
            return
        L29:
            float r4 = r3.constantValue
            float r4 = r4 / r0
            r3.constantValue = r4
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r4 = r3.variables
            r4.divideByAmount(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.pivot(androidx.constraintlayout.core.SolverVariable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r0 = r2.variable
            if (r0 != 0) goto L1a
            float r0 = r2.constantValue
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1a
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r2.variables
            int r0 = r0.getCurrentSize()
            if (r0 != 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromRow(androidx.constraintlayout.core.LinearSystem r4, androidx.constraintlayout.core.ArrayRow r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            float r0 = r0.use(r5, r6)
            float r1 = r3.constantValue
            float r2 = r5.constantValue
            float r2 = r2 * r0
            float r1 = r1 + r2
            r3.constantValue = r1
            if (r6 == 0) goto L1a
            androidx.constraintlayout.core.SolverVariable r5 = r5.variable
            r5.removeFromRow(r3)
        L1a:
            boolean r5 = androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS
            if (r5 == 0) goto L2f
            androidx.constraintlayout.core.SolverVariable r5 = r3.variable
            if (r5 == 0) goto L2f
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            int r5 = r5.getCurrentSize()
            if (r5 != 0) goto L2f
            r5 = 1
            r3.isSimpleDefinition = r5
            r4.hasSimpleDefinition = r5
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.updateFromRow(androidx.constraintlayout.core.LinearSystem, androidx.constraintlayout.core.ArrayRow, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromFinalVariable(androidx.constraintlayout.core.LinearSystem r4, androidx.constraintlayout.core.SolverVariable r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L35
            boolean r0 = r5.isFinalValue
            if (r0 != 0) goto Lc
            goto L35
        Lc:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            float r0 = r0.get(r5)
            float r1 = r3.constantValue
            float r2 = r5.computedValue
            float r2 = r2 * r0
            float r1 = r1 + r2
            r3.constantValue = r1
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            r0.remove(r5, r6)
            if (r6 == 0) goto L24
            r5.removeFromRow(r3)
        L24:
            boolean r5 = androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS
            if (r5 == 0) goto L35
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            int r5 = r5.getCurrentSize()
            if (r5 != 0) goto L35
            r5 = 1
            r3.isSimpleDefinition = r5
            r4.hasSimpleDefinition = r5
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.updateFromFinalVariable(androidx.constraintlayout.core.LinearSystem, androidx.constraintlayout.core.SolverVariable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateFromSynonymVariable(androidx.constraintlayout.core.LinearSystem r4, androidx.constraintlayout.core.SolverVariable r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L42
            boolean r0 = r5.isSynonym
            if (r0 != 0) goto Lc
            goto L42
        Lc:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            float r0 = r0.get(r5)
            float r1 = r3.constantValue
            float r2 = r5.synonymDelta
            float r2 = r2 * r0
            float r1 = r1 + r2
            r3.constantValue = r1
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r3.variables
            r1.remove(r5, r6)
            if (r6 == 0) goto L24
            r5.removeFromRow(r3)
        L24:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r3.variables
            androidx.constraintlayout.core.Cache r2 = r4.mCache
            androidx.constraintlayout.core.SolverVariable[] r2 = r2.mIndexedVariables
            int r5 = r5.synonym
            r5 = r2[r5]
            r1.add(r5, r0, r6)
            boolean r5 = androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS
            if (r5 == 0) goto L42
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r3.variables
            int r5 = r5.getCurrentSize()
            if (r5 != 0) goto L42
            r5 = 1
            r3.isSimpleDefinition = r5
            r4.hasSimpleDefinition = r5
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.updateFromSynonymVariable(androidx.constraintlayout.core.LinearSystem, androidx.constraintlayout.core.SolverVariable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.constraintlayout.core.SolverVariable pickPivotInVariables(boolean[] r10, androidx.constraintlayout.core.SolverVariable r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r9.variables
            int r0 = r0.getCurrentSize()
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r1
        Lf:
            if (r3 >= r0) goto L40
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r9.variables
            float r5 = r5.getVariableValue(r3)
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 >= 0) goto L3d
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r6 = r9.variables
            androidx.constraintlayout.core.SolverVariable r6 = r6.getVariable(r3)
            if (r10 == 0) goto L29
            int r7 = r6.id
            boolean r7 = r10[r7]
            if (r7 != 0) goto L3d
        L29:
            if (r6 == r11) goto L3d
            androidx.constraintlayout.core.SolverVariable$Type r7 = r6.mType
            androidx.constraintlayout.core.SolverVariable$Type r8 = androidx.constraintlayout.core.SolverVariable.Type.SLACK
            if (r7 == r8) goto L37
            androidx.constraintlayout.core.SolverVariable$Type r7 = r6.mType
            androidx.constraintlayout.core.SolverVariable$Type r8 = androidx.constraintlayout.core.SolverVariable.Type.ERROR
            if (r7 != r8) goto L3d
        L37:
            int r7 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r7 >= 0) goto L3d
            r4 = r5
            r2 = r6
        L3d:
            int r3 = r3 + 1
            goto Lf
        L40:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.pickPivotInVariables(boolean[], androidx.constraintlayout.core.SolverVariable):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.SolverVariable pickPivot(androidx.constraintlayout.core.SolverVariable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            androidx.constraintlayout.core.SolverVariable r2 = r1.pickPivotInVariables(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.pickPivot(androidx.constraintlayout.core.SolverVariable):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public androidx.constraintlayout.core.SolverVariable getPivotCandidate(androidx.constraintlayout.core.LinearSystem r2, boolean[] r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            androidx.constraintlayout.core.SolverVariable r2 = r1.pickPivotInVariables(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.getPivotCandidate(androidx.constraintlayout.core.LinearSystem, boolean[]):androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r1.variables
            r0.clear()
            r0 = 0
            r1.variable = r0
            r0 = 0
            r1.constantValue = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void initFromRow(androidx.constraintlayout.core.LinearSystem.Row r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6 instanceof androidx.constraintlayout.core.ArrayRow
            if (r0 == 0) goto L31
            androidx.constraintlayout.core.ArrayRow r6 = (androidx.constraintlayout.core.ArrayRow) r6
            r0 = 0
            r5.variable = r0
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r5.variables
            r0.clear()
            r0 = 0
        L14:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r6.variables
            int r1 = r1.getCurrentSize()
            if (r0 >= r1) goto L31
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r1 = r6.variables
            androidx.constraintlayout.core.SolverVariable r1 = r1.getVariable(r0)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r2 = r6.variables
            float r2 = r2.getVariableValue(r0)
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r5.variables
            r4 = 1
            r3.add(r1, r2, r4)
            int r0 = r0 + 1
            goto L14
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.initFromRow(androidx.constraintlayout.core.LinearSystem$Row):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void addError(androidx.constraintlayout.core.SolverVariable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.strength
            r1 = 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 != r1) goto Ld
            goto L2f
        Ld:
            int r0 = r4.strength
            r1 = 2
            if (r0 != r1) goto L15
            r2 = 1148846080(0x447a0000, float:1000.0)
            goto L2f
        L15:
            int r0 = r4.strength
            r1 = 3
            if (r0 != r1) goto L1e
            r2 = 1232348160(0x49742400, float:1000000.0)
            goto L2f
        L1e:
            int r0 = r4.strength
            r1 = 4
            if (r0 != r1) goto L27
            r2 = 1315859240(0x4e6e6b28, float:1.0E9)
            goto L2f
        L27:
            int r0 = r4.strength
            r1 = 5
            if (r0 != r1) goto L2f
            r2 = 1399379109(0x5368d4a5, float:1.0E12)
        L2f:
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r3.variables
            r0.put(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.addError(androidx.constraintlayout.core.SolverVariable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public androidx.constraintlayout.core.SolverVariable getKey() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.SolverVariable r0 = r1.variable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.getKey():androidx.constraintlayout.core.SolverVariable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromSystem(androidx.constraintlayout.core.LinearSystem r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.ArrayRow[] r0 = r9.mRows
            int r0 = r0.length
            if (r0 != 0) goto Lb
            return
        Lb:
            r0 = 0
            r1 = r0
        Ld:
            r2 = 1
            if (r1 != 0) goto L6b
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r3 = r8.variables
            int r3 = r3.getCurrentSize()
            r4 = r0
        L17:
            if (r4 >= r3) goto L34
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r5 = r8.variables
            androidx.constraintlayout.core.SolverVariable r5 = r5.getVariable(r4)
            int r6 = r5.definitionId
            r7 = -1
            if (r6 != r7) goto L2c
            boolean r6 = r5.isFinalValue
            if (r6 != 0) goto L2c
            boolean r6 = r5.isSynonym
            if (r6 == 0) goto L31
        L2c:
            java.util.ArrayList<androidx.constraintlayout.core.SolverVariable> r6 = r8.variablesToUpdate
            r6.add(r5)
        L31:
            int r4 = r4 + 1
            goto L17
        L34:
            java.util.ArrayList<androidx.constraintlayout.core.SolverVariable> r3 = r8.variablesToUpdate
            int r3 = r3.size()
            if (r3 <= 0) goto L69
            r4 = r0
        L3d:
            if (r4 >= r3) goto L63
            java.util.ArrayList<androidx.constraintlayout.core.SolverVariable> r5 = r8.variablesToUpdate
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.core.SolverVariable r5 = (androidx.constraintlayout.core.SolverVariable) r5
            boolean r6 = r5.isFinalValue
            if (r6 == 0) goto L4f
            r8.updateFromFinalVariable(r9, r5, r2)
            goto L60
        L4f:
            boolean r6 = r5.isSynonym
            if (r6 == 0) goto L57
            r8.updateFromSynonymVariable(r9, r5, r2)
            goto L60
        L57:
            androidx.constraintlayout.core.ArrayRow[] r6 = r9.mRows
            int r5 = r5.definitionId
            r5 = r6[r5]
            r8.updateFromRow(r9, r5, r2)
        L60:
            int r4 = r4 + 1
            goto L3d
        L63:
            java.util.ArrayList<androidx.constraintlayout.core.SolverVariable> r2 = r8.variablesToUpdate
            r2.clear()
            goto Ld
        L69:
            r1 = r2
            goto Ld
        L6b:
            boolean r0 = androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS
            if (r0 == 0) goto L7f
            androidx.constraintlayout.core.SolverVariable r0 = r8.variable
            if (r0 == 0) goto L7f
            androidx.constraintlayout.core.ArrayRow$ArrayRowVariables r0 = r8.variables
            int r0 = r0.getCurrentSize()
            if (r0 != 0) goto L7f
            r8.isSimpleDefinition = r2
            r9.hasSimpleDefinition = r2
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.updateFromSystem(androidx.constraintlayout.core.LinearSystem):void");
    }
}
