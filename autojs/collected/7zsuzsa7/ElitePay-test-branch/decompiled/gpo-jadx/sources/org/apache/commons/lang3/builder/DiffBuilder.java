package org.apache.commons.lang3.builder;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DiffBuilder<T> implements Builder<DiffResult<T>> {
    private final List<Diff<?>> diffs;
    private final T left;
    private final boolean objectsTriviallyEqual;
    private final T right;
    private final ToStringStyle style;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.builder.Builder
    public /* bridge */ /* synthetic */ java.lang.Object build() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.builder.DiffResult r0 = r1.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.build():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DiffBuilder(T r4, T r5, org.apache.commons.lang3.builder.ToStringStyle r6, boolean r7) {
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
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "lhs cannot be null"
            org.apache.commons.lang3.Validate.notNull(r4, r2, r1)
            java.lang.String r1 = "rhs cannot be null"
            java.lang.Object[] r2 = new java.lang.Object[r0]
            org.apache.commons.lang3.Validate.notNull(r5, r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.diffs = r1
            r3.left = r4
            r3.right = r5
            r3.style = r6
            if (r7 == 0) goto L2f
            if (r4 == r5) goto L2e
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2f
        L2e:
            r0 = 1
        L2f:
            r3.objectsTriviallyEqual = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.<init>(java.lang.Object, java.lang.Object, org.apache.commons.lang3.builder.ToStringStyle, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DiffBuilder(T r2, T r3, org.apache.commons.lang3.builder.ToStringStyle r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.<init>(java.lang.Object, java.lang.Object, org.apache.commons.lang3.builder.ToStringStyle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, boolean r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            if (r4 == r5) goto L19
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$1 r1 = new org.apache.commons.lang3.builder.DiffBuilder$1
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, boolean, boolean):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, boolean[] r4, boolean[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$2 r1 = new org.apache.commons.lang3.builder.DiffBuilder$2
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, boolean[], boolean[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, byte r4, byte r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            if (r4 == r5) goto L19
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$3 r1 = new org.apache.commons.lang3.builder.DiffBuilder$3
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, byte, byte):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, byte[] r4, byte[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$4 r1 = new org.apache.commons.lang3.builder.DiffBuilder$4
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, byte[], byte[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, char r4, char r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            if (r4 == r5) goto L19
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$5 r1 = new org.apache.commons.lang3.builder.DiffBuilder$5
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, char, char):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, char[] r4, char[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$6 r1 = new org.apache.commons.lang3.builder.DiffBuilder$6
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, char[], char[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r10, double r11, double r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.validateFieldNameNotNull(r10)
            boolean r0 = r9.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r9
        Ld:
            long r0 = java.lang.Double.doubleToLongBits(r11)
            long r2 = java.lang.Double.doubleToLongBits(r13)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L28
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r9.diffs
            org.apache.commons.lang3.builder.DiffBuilder$7 r8 = new org.apache.commons.lang3.builder.DiffBuilder$7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            r1.<init>(r2, r3, r4, r6)
            r0.add(r8)
        L28:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, double, double):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, double[] r4, double[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$8 r1 = new org.apache.commons.lang3.builder.DiffBuilder$8
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, double[], double[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, float r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            int r0 = java.lang.Float.floatToIntBits(r4)
            int r1 = java.lang.Float.floatToIntBits(r5)
            if (r0 == r1) goto L21
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$9 r1 = new org.apache.commons.lang3.builder.DiffBuilder$9
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L21:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, float, float):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, float[] r4, float[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$10 r1 = new org.apache.commons.lang3.builder.DiffBuilder$10
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, float[], float[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            if (r4 == r5) goto L19
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$11 r1 = new org.apache.commons.lang3.builder.DiffBuilder$11
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, int, int):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, int[] r4, int[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$12 r1 = new org.apache.commons.lang3.builder.DiffBuilder$12
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, int[], int[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r10, long r11, long r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.validateFieldNameNotNull(r10)
            boolean r0 = r9.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r9
        Ld:
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 == 0) goto L20
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r9.diffs
            org.apache.commons.lang3.builder.DiffBuilder$13 r8 = new org.apache.commons.lang3.builder.DiffBuilder$13
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            r1.<init>(r2, r3, r4, r6)
            r0.add(r8)
        L20:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, long, long):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, long[] r4, long[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$14 r1 = new org.apache.commons.lang3.builder.DiffBuilder$14
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, long[], long[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, short r4, short r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            if (r4 == r5) goto L19
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$15 r1 = new org.apache.commons.lang3.builder.DiffBuilder$15
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, short, short):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, short[] r4, short[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$16 r1 = new org.apache.commons.lang3.builder.DiffBuilder$16
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, short[], short[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            if (r4 != r5) goto L10
            return r2
        L10:
            if (r4 == 0) goto L14
            r0 = r4
            goto L15
        L14:
            r0 = r5
        L15:
            java.lang.Class r1 = r0.getClass()
            boolean r1 = r1.isArray()
            if (r1 == 0) goto Lb4
            boolean r1 = r0 instanceof boolean[]
            if (r1 == 0) goto L30
            boolean[] r4 = (boolean[]) r4
            boolean[] r4 = (boolean[]) r4
            boolean[] r5 = (boolean[]) r5
            boolean[] r5 = (boolean[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L30:
            boolean r1 = r0 instanceof byte[]
            if (r1 == 0) goto L41
            byte[] r4 = (byte[]) r4
            byte[] r4 = (byte[]) r4
            byte[] r5 = (byte[]) r5
            byte[] r5 = (byte[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L41:
            boolean r1 = r0 instanceof char[]
            if (r1 == 0) goto L52
            char[] r4 = (char[]) r4
            char[] r4 = (char[]) r4
            char[] r5 = (char[]) r5
            char[] r5 = (char[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L52:
            boolean r1 = r0 instanceof double[]
            if (r1 == 0) goto L63
            double[] r4 = (double[]) r4
            double[] r4 = (double[]) r4
            double[] r5 = (double[]) r5
            double[] r5 = (double[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L63:
            boolean r1 = r0 instanceof float[]
            if (r1 == 0) goto L74
            float[] r4 = (float[]) r4
            float[] r4 = (float[]) r4
            float[] r5 = (float[]) r5
            float[] r5 = (float[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L74:
            boolean r1 = r0 instanceof int[]
            if (r1 == 0) goto L85
            int[] r4 = (int[]) r4
            int[] r4 = (int[]) r4
            int[] r5 = (int[]) r5
            int[] r5 = (int[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L85:
            boolean r1 = r0 instanceof long[]
            if (r1 == 0) goto L96
            long[] r4 = (long[]) r4
            long[] r4 = (long[]) r4
            long[] r5 = (long[]) r5
            long[] r5 = (long[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        L96:
            boolean r0 = r0 instanceof short[]
            if (r0 == 0) goto La7
            short[] r4 = (short[]) r4
            short[] r4 = (short[]) r4
            short[] r5 = (short[]) r5
            short[] r5 = (short[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        La7:
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            org.apache.commons.lang3.builder.DiffBuilder r3 = r2.append(r3, r4, r5)
            return r3
        Lb4:
            if (r4 == 0) goto Lbd
            boolean r0 = r4.equals(r5)
            if (r0 == 0) goto Lbd
            return r2
        Lbd:
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$17 r1 = new org.apache.commons.lang3.builder.DiffBuilder$17
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, java.lang.Object, java.lang.Object):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r3, java.lang.Object[] r4, java.lang.Object[] r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.validateFieldNameNotNull(r3)
            boolean r0 = r2.objectsTriviallyEqual
            if (r0 == 0) goto Ld
            return r2
        Ld:
            boolean r0 = java.util.Arrays.equals(r4, r5)
            if (r0 != 0) goto L1d
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r0 = r2.diffs
            org.apache.commons.lang3.builder.DiffBuilder$18 r1 = new org.apache.commons.lang3.builder.DiffBuilder$18
            r1.<init>(r2, r3, r4, r5)
            r0.add(r1)
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, java.lang.Object[], java.lang.Object[]):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.DiffBuilder<T> append(java.lang.String r4, org.apache.commons.lang3.builder.DiffResult<T> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.validateFieldNameNotNull(r4)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "Diff result cannot be null"
            org.apache.commons.lang3.Validate.notNull(r5, r1, r0)
            boolean r0 = r3.objectsTriviallyEqual
            if (r0 == 0) goto L15
            return r3
        L15:
            java.util.List r5 = r5.getDiffs()
            java.util.Iterator r5 = r5.iterator()
        L1d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r5.next()
            org.apache.commons.lang3.builder.Diff r0 = (org.apache.commons.lang3.builder.Diff) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = "."
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r0.getFieldName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object r2 = r0.getLeft()
            java.lang.Object r0 = r0.getRight()
            r3.append(r1, r2, r0)
            goto L1d
        L50:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.append(java.lang.String, org.apache.commons.lang3.builder.DiffResult):org.apache.commons.lang3.builder.DiffBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.builder.Builder
    public org.apache.commons.lang3.builder.DiffResult<T> build() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.builder.DiffResult r0 = new org.apache.commons.lang3.builder.DiffResult
            T r1 = r5.left
            T r2 = r5.right
            java.util.List<org.apache.commons.lang3.builder.Diff<?>> r3 = r5.diffs
            org.apache.commons.lang3.builder.ToStringStyle r4 = r5.style
            r0.<init>(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.build():org.apache.commons.lang3.builder.DiffResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateFieldNameNotNull(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "Field name cannot be null"
            org.apache.commons.lang3.Validate.notNull(r3, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.DiffBuilder.validateFieldNameNotNull(java.lang.String):void");
    }
}
