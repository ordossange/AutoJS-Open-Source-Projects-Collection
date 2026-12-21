package com.bumptech.glide.repackaged.com.squareup.javapoet;

/* JADX INFO: loaded from: classes.dex */
final class LineWrapper {
    private final StringBuilder buffer;
    private boolean closed;
    private int column;
    private final int columnLimit;
    private final String indent;
    private int indentLevel;
    private final Appendable out;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    LineWrapper(java.lang.Appendable r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r2.buffer = r0
            r0 = 0
            r2.column = r0
            r1 = -1
            r2.indentLevel = r1
            java.lang.String r1 = "out == null"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
            r2.out = r3
            r2.indent = r4
            r2.columnLimit = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper.<init>(java.lang.Appendable, java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void append(java.lang.String r7) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.closed
            if (r0 != 0) goto L5d
            int r0 = r6.indentLevel
            r1 = 1
            r2 = 10
            r3 = -1
            if (r0 == r3) goto L41
            int r0 = r7.indexOf(r2)
            if (r0 != r3) goto L31
            int r4 = r6.column
            int r5 = r7.length()
            int r4 = r4 + r5
            int r5 = r6.columnLimit
            if (r4 > r5) goto L31
            java.lang.StringBuilder r0 = r6.buffer
            r0.append(r7)
            int r0 = r6.column
            int r7 = r7.length()
            int r0 = r0 + r7
            r6.column = r0
            return
        L31:
            if (r0 == r3) goto L3d
            int r4 = r6.column
            int r4 = r4 + r0
            int r0 = r6.columnLimit
            if (r4 <= r0) goto L3b
            goto L3d
        L3b:
            r0 = 0
            goto L3e
        L3d:
            r0 = r1
        L3e:
            r6.flush(r0)
        L41:
            java.lang.Appendable r0 = r6.out
            r0.append(r7)
            int r0 = r7.lastIndexOf(r2)
            if (r0 == r3) goto L53
            int r7 = r7.length()
            int r7 = r7 - r0
            int r7 = r7 - r1
            goto L5a
        L53:
            int r0 = r6.column
            int r7 = r7.length()
            int r7 = r7 + r0
        L5a:
            r6.column = r7
            return
        L5d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper.append(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void wrappingSpace(int r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.closed
            if (r0 != 0) goto L1b
            int r0 = r2.indentLevel
            r1 = -1
            if (r0 == r1) goto L12
            r0 = 0
            r2.flush(r0)
        L12:
            int r0 = r2.column
            int r0 = r0 + 1
            r2.column = r0
            r2.indentLevel = r3
            return
        L1b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper.wrappingSpace(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void flush(boolean r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 == 0) goto L31
            java.lang.Appendable r4 = r3.out
            r1 = 10
            r4.append(r1)
            r4 = r0
        L10:
            int r1 = r3.indentLevel
            if (r4 >= r1) goto L1e
            java.lang.Appendable r1 = r3.out
            java.lang.String r2 = r3.indent
            r1.append(r2)
            int r4 = r4 + 1
            goto L10
        L1e:
            java.lang.String r4 = r3.indent
            int r4 = r4.length()
            int r1 = r1 * r4
            r3.column = r1
            java.lang.StringBuilder r4 = r3.buffer
            int r4 = r4.length()
            int r1 = r1 + r4
            r3.column = r1
            goto L38
        L31:
            java.lang.Appendable r4 = r3.out
            r1 = 32
            r4.append(r1)
        L38:
            java.lang.Appendable r4 = r3.out
            java.lang.StringBuilder r1 = r3.buffer
            r4.append(r1)
            java.lang.StringBuilder r4 = r3.buffer
            int r1 = r4.length()
            r4.delete(r0, r1)
            r4 = -1
            r3.indentLevel = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper.flush(boolean):void");
    }
}
