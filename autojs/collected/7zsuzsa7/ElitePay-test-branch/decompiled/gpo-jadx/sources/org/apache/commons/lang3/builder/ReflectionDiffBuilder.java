package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes2.dex */
public class ReflectionDiffBuilder<T> implements Builder<DiffResult<T>> {
    private final DiffBuilder<T> diffBuilder;
    private final Object left;
    private final Object right;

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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.ReflectionDiffBuilder.build():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ReflectionDiffBuilder(T r2, T r3, org.apache.commons.lang3.builder.ToStringStyle r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.left = r2
            r1.right = r3
            org.apache.commons.lang3.builder.DiffBuilder r0 = new org.apache.commons.lang3.builder.DiffBuilder
            r0.<init>(r2, r3, r4)
            r1.diffBuilder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.ReflectionDiffBuilder.<init>(java.lang.Object, java.lang.Object, org.apache.commons.lang3.builder.ToStringStyle):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.left
            java.lang.Object r1 = r2.right
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L16
            org.apache.commons.lang3.builder.DiffBuilder<T> r0 = r2.diffBuilder
            org.apache.commons.lang3.builder.DiffResult r0 = r0.build()
            return r0
        L16:
            java.lang.Object r0 = r2.left
            java.lang.Class r0 = r0.getClass()
            r2.appendFields(r0)
            org.apache.commons.lang3.builder.DiffBuilder<T> r0 = r2.diffBuilder
            org.apache.commons.lang3.builder.DiffResult r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.ReflectionDiffBuilder.build():org.apache.commons.lang3.builder.DiffResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendFields(java.lang.Class<?> r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Field[] r9 = org.apache.commons.lang3.reflect.FieldUtils.getAllFields(r9)
            int r0 = r9.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L49
            r2 = r9[r1]
            boolean r3 = r8.accept(r2)
            if (r3 == 0) goto L46
            org.apache.commons.lang3.builder.DiffBuilder<T> r3 = r8.diffBuilder     // Catch: java.lang.IllegalAccessException -> L2c
            java.lang.String r4 = r2.getName()     // Catch: java.lang.IllegalAccessException -> L2c
            java.lang.Object r5 = r8.left     // Catch: java.lang.IllegalAccessException -> L2c
            r6 = 1
            java.lang.Object r5 = org.apache.commons.lang3.reflect.FieldUtils.readField(r2, r5, r6)     // Catch: java.lang.IllegalAccessException -> L2c
            java.lang.Object r7 = r8.right     // Catch: java.lang.IllegalAccessException -> L2c
            java.lang.Object r2 = org.apache.commons.lang3.reflect.FieldUtils.readField(r2, r7, r6)     // Catch: java.lang.IllegalAccessException -> L2c
            r3.append(r4, r5, r2)     // Catch: java.lang.IllegalAccessException -> L2c
            goto L46
        L2c:
            r9 = move-exception
            java.lang.InternalError r0 = new java.lang.InternalError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected IllegalAccessException: "
            r1.<init>(r2)
            java.lang.String r9 = r9.getMessage()
            java.lang.StringBuilder r9 = r1.append(r9)
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        L46:
            int r1 = r1 + 1
            goto Lb
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.ReflectionDiffBuilder.appendFields(java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean accept(java.lang.reflect.Field r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getName()
            r1 = 36
            int r0 = r0.indexOf(r1)
            r1 = -1
            r2 = 0
            if (r0 == r1) goto L14
            return r2
        L14:
            int r0 = r4.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isTransient(r0)
            if (r0 == 0) goto L1f
            return r2
        L1f:
            int r4 = r4.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            r4 = r4 ^ 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.ReflectionDiffBuilder.accept(java.lang.reflect.Field):boolean");
    }
}
