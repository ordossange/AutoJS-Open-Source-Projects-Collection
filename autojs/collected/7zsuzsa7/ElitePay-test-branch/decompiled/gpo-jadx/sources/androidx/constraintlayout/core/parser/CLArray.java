package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLArray extends CLContainer {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CLArray(char[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLArray.<init>(char[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.parser.CLElement allocate(char[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.parser.CLArray r0 = new androidx.constraintlayout.core.parser.CLArray
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLArray.allocate(char[]):androidx.constraintlayout.core.parser.CLElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.parser.CLElement
    protected java.lang.String toJSON() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.getDebugName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "["
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            r3 = r2
        L24:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r4 = r5.mElements
            int r4 = r4.size()
            if (r3 >= r4) goto L47
            if (r1 != 0) goto L34
            java.lang.String r4 = ", "
            r0.append(r4)
            goto L35
        L34:
            r1 = r2
        L35:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r4 = r5.mElements
            java.lang.Object r4 = r4.get(r3)
            androidx.constraintlayout.core.parser.CLElement r4 = (androidx.constraintlayout.core.parser.CLElement) r4
            java.lang.String r4 = r4.toJSON()
            r0.append(r4)
            int r3 = r3 + 1
            goto L24
        L47:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "]"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLArray.toJSON():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.parser.CLElement
    protected java.lang.String toFormattedJSON(int r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r7.toJSON()
            if (r9 > 0) goto L1d
            int r2 = r1.length()
            int r2 = r2 + r8
            int r3 = androidx.constraintlayout.core.parser.CLArray.MAX_LINE
            if (r2 >= r3) goto L1d
            r0.append(r1)
            goto L5f
        L1d:
            java.lang.String r1 = "[\n"
            r0.append(r1)
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r1 = r7.mElements
            java.util.Iterator r1 = r1.iterator()
            r2 = 1
            r3 = r2
        L2a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L52
            java.lang.Object r4 = r1.next()
            androidx.constraintlayout.core.parser.CLElement r4 = (androidx.constraintlayout.core.parser.CLElement) r4
            if (r3 != 0) goto L3e
            java.lang.String r5 = ",\n"
            r0.append(r5)
            goto L3f
        L3e:
            r3 = 0
        L3f:
            int r5 = androidx.constraintlayout.core.parser.CLArray.BASE_INDENT
            int r5 = r5 + r8
            r7.addIndent(r0, r5)
            int r5 = androidx.constraintlayout.core.parser.CLArray.BASE_INDENT
            int r5 = r5 + r8
            int r6 = r9 + (-1)
            java.lang.String r4 = r4.toFormattedJSON(r5, r6)
            r0.append(r4)
            goto L2a
        L52:
            java.lang.String r9 = "\n"
            r0.append(r9)
            r7.addIndent(r0, r8)
            java.lang.String r8 = "]"
            r0.append(r8)
        L5f:
            java.lang.String r8 = r0.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLArray.toFormattedJSON(int, int):java.lang.String");
    }
}
