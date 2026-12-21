package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class TypedBundle {
    private static final int INITIAL_BOOLEAN = 4;
    private static final int INITIAL_FLOAT = 10;
    private static final int INITIAL_INT = 10;
    private static final int INITIAL_STRING = 5;
    int mCountBoolean;
    int mCountFloat;
    int mCountInt;
    int mCountString;
    int[] mTypeBoolean;
    int[] mTypeFloat;
    int[] mTypeInt;
    int[] mTypeString;
    boolean[] mValueBoolean;
    float[] mValueFloat;
    int[] mValueInt;
    String[] mValueString;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TypedBundle() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 10
            int[] r1 = new int[r0]
            r3.mTypeInt = r1
            int[] r1 = new int[r0]
            r3.mValueInt = r1
            r1 = 0
            r3.mCountInt = r1
            int[] r2 = new int[r0]
            r3.mTypeFloat = r2
            float[] r0 = new float[r0]
            r3.mValueFloat = r0
            r3.mCountFloat = r1
            r0 = 5
            int[] r2 = new int[r0]
            r3.mTypeString = r2
            java.lang.String[] r0 = new java.lang.String[r0]
            r3.mValueString = r0
            r3.mCountString = r1
            r0 = 4
            int[] r2 = new int[r0]
            r3.mTypeBoolean = r2
            boolean[] r0 = new boolean[r0]
            r3.mValueBoolean = r0
            r3.mCountBoolean = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getInteger(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r2.mCountInt
            if (r0 >= r1) goto L18
            int[] r1 = r2.mTypeInt
            r1 = r1[r0]
            if (r1 != r3) goto L15
            int[] r3 = r2.mValueInt
            r3 = r3[r0]
            return r3
        L15:
            int r0 = r0 + 1
            goto L6
        L18:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.getInteger(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void add(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mCountInt
            int[] r1 = r3.mTypeInt
            int r2 = r1.length
            if (r0 < r2) goto L20
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.mTypeInt = r0
            int[] r0 = r3.mValueInt
            int r1 = r0.length
            int r1 = r1 * 2
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.mValueInt = r0
        L20:
            int[] r0 = r3.mTypeInt
            int r1 = r3.mCountInt
            r0[r1] = r4
            int[] r4 = r3.mValueInt
            int r0 = r1 + 1
            r3.mCountInt = r0
            r4[r1] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.add(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void add(int r4, float r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mCountFloat
            int[] r1 = r3.mTypeFloat
            int r2 = r1.length
            if (r0 < r2) goto L20
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.mTypeFloat = r0
            float[] r0 = r3.mValueFloat
            int r1 = r0.length
            int r1 = r1 * 2
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.mValueFloat = r0
        L20:
            int[] r0 = r3.mTypeFloat
            int r1 = r3.mCountFloat
            r0[r1] = r4
            float[] r4 = r3.mValueFloat
            int r0 = r1 + 1
            r3.mCountFloat = r0
            r4[r1] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.add(int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addIfNotNull(int r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto La
            r1.add(r2, r3)
        La:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.addIfNotNull(int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void add(int r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mCountString
            int[] r1 = r3.mTypeString
            int r2 = r1.length
            if (r0 < r2) goto L22
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.mTypeString = r0
            java.lang.String[] r0 = r3.mValueString
            int r1 = r0.length
            int r1 = r1 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r3.mValueString = r0
        L22:
            int[] r0 = r3.mTypeString
            int r1 = r3.mCountString
            r0[r1] = r4
            java.lang.String[] r4 = r3.mValueString
            int r0 = r1 + 1
            r3.mCountString = r0
            r4[r1] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.add(int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void add(int r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mCountBoolean
            int[] r1 = r3.mTypeBoolean
            int r2 = r1.length
            if (r0 < r2) goto L20
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.mTypeBoolean = r0
            boolean[] r0 = r3.mValueBoolean
            int r1 = r0.length
            int r1 = r1 * 2
            boolean[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.mValueBoolean = r0
        L20:
            int[] r0 = r3.mTypeBoolean
            int r1 = r3.mCountBoolean
            r0[r1] = r4
            boolean[] r4 = r3.mValueBoolean
            int r0 = r1 + 1
            r3.mCountBoolean = r0
            r4[r1] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.add(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void applyDelta(androidx.constraintlayout.core.motion.utils.TypedValues r5) {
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
            int r2 = r4.mCountInt
            if (r1 >= r2) goto L19
            int[] r2 = r4.mTypeInt
            r2 = r2[r1]
            int[] r3 = r4.mValueInt
            r3 = r3[r1]
            r5.setValue(r2, r3)
            int r1 = r1 + 1
            goto L7
        L19:
            r1 = r0
        L1a:
            int r2 = r4.mCountFloat
            if (r1 >= r2) goto L2c
            int[] r2 = r4.mTypeFloat
            r2 = r2[r1]
            float[] r3 = r4.mValueFloat
            r3 = r3[r1]
            r5.setValue(r2, r3)
            int r1 = r1 + 1
            goto L1a
        L2c:
            r1 = r0
        L2d:
            int r2 = r4.mCountString
            if (r1 >= r2) goto L3f
            int[] r2 = r4.mTypeString
            r2 = r2[r1]
            java.lang.String[] r3 = r4.mValueString
            r3 = r3[r1]
            r5.setValue(r2, r3)
            int r1 = r1 + 1
            goto L2d
        L3f:
            int r1 = r4.mCountBoolean
            if (r0 >= r1) goto L51
            int[] r1 = r4.mTypeBoolean
            r1 = r1[r0]
            boolean[] r2 = r4.mValueBoolean
            boolean r2 = r2[r0]
            r5.setValue(r1, r2)
            int r0 = r0 + 1
            goto L3f
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.applyDelta(androidx.constraintlayout.core.motion.utils.TypedValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void applyDelta(androidx.constraintlayout.core.motion.utils.TypedBundle r5) {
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
            int r2 = r4.mCountInt
            if (r1 >= r2) goto L19
            int[] r2 = r4.mTypeInt
            r2 = r2[r1]
            int[] r3 = r4.mValueInt
            r3 = r3[r1]
            r5.add(r2, r3)
            int r1 = r1 + 1
            goto L7
        L19:
            r1 = r0
        L1a:
            int r2 = r4.mCountFloat
            if (r1 >= r2) goto L2c
            int[] r2 = r4.mTypeFloat
            r2 = r2[r1]
            float[] r3 = r4.mValueFloat
            r3 = r3[r1]
            r5.add(r2, r3)
            int r1 = r1 + 1
            goto L1a
        L2c:
            r1 = r0
        L2d:
            int r2 = r4.mCountString
            if (r1 >= r2) goto L3f
            int[] r2 = r4.mTypeString
            r2 = r2[r1]
            java.lang.String[] r3 = r4.mValueString
            r3 = r3[r1]
            r5.add(r2, r3)
            int r1 = r1 + 1
            goto L2d
        L3f:
            int r1 = r4.mCountBoolean
            if (r0 >= r1) goto L51
            int[] r1 = r4.mTypeBoolean
            r1 = r1[r0]
            boolean[] r2 = r4.mValueBoolean
            boolean r2 = r2[r0]
            r5.add(r1, r2)
            int r0 = r0 + 1
            goto L3f
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.applyDelta(androidx.constraintlayout.core.motion.utils.TypedBundle):void");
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
            r0 = 0
            r1.mCountBoolean = r0
            r1.mCountString = r0
            r1.mCountFloat = r0
            r1.mCountInt = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedBundle.clear():void");
    }
}
