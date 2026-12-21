package androidx.core.content;

/* JADX INFO: loaded from: classes.dex */
public final class MimeTypeFilter {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MimeTypeFilter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.MimeTypeFilter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean mimeTypeAgainstFilter(java.lang.String[] r5, java.lang.String[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 2
            if (r0 != r1) goto L50
            r0 = 0
            r2 = r6[r0]
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L48
            r2 = 1
            r3 = r6[r2]
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L48
            int r3 = r5.length
            if (r3 == r1) goto L1f
            return r0
        L1f:
            r1 = r6[r0]
            java.lang.String r3 = "*"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L34
            r1 = r6[r0]
            r4 = r5[r0]
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L34
            return r0
        L34:
            r1 = r6[r2]
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L47
            r6 = r6[r2]
            r5 = r5[r2]
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L47
            return r0
        L47:
            return r2
        L48:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Ill-formatted MIME type filter. Type or subtype empty."
            r5.<init>(r6)
            throw r5
        L50:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Ill-formatted MIME type filter. Must be type/subtype."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(java.lang.String[], java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean matches(java.lang.String r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto L9
            r1 = 0
            return r1
        L9:
            java.lang.String r0 = "/"
            java.lang.String[] r1 = r1.split(r0)
            java.lang.String[] r2 = r2.split(r0)
            boolean r1 = mimeTypeAgainstFilter(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.MimeTypeFilter.matches(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String matches(java.lang.String r6, java.lang.String[] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = "/"
            java.lang.String[] r6 = r6.split(r1)
            int r2 = r7.length
            r3 = 0
        L11:
            if (r3 >= r2) goto L23
            r4 = r7[r3]
            java.lang.String[] r5 = r4.split(r1)
            boolean r5 = mimeTypeAgainstFilter(r6, r5)
            if (r5 == 0) goto L20
            return r4
        L20:
            int r3 = r3 + 1
            goto L11
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.MimeTypeFilter.matches(java.lang.String, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String matches(java.lang.String[] r6, java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = "/"
            java.lang.String[] r7 = r7.split(r1)
            int r2 = r6.length
            r3 = 0
        L11:
            if (r3 >= r2) goto L23
            r4 = r6[r3]
            java.lang.String[] r5 = r4.split(r1)
            boolean r5 = mimeTypeAgainstFilter(r5, r7)
            if (r5 == 0) goto L20
            return r4
        L20:
            int r3 = r3 + 1
            goto L11
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.MimeTypeFilter.matches(java.lang.String[], java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String[] matchesMany(java.lang.String[] r6, java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto Lb
            java.lang.String[] r6 = new java.lang.String[r0]
            return r6
        Lb:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "/"
            java.lang.String[] r7 = r7.split(r2)
            int r3 = r6.length
        L17:
            if (r0 >= r3) goto L2b
            r4 = r6[r0]
            java.lang.String[] r5 = r4.split(r2)
            boolean r5 = mimeTypeAgainstFilter(r5, r7)
            if (r5 == 0) goto L28
            r1.add(r4)
        L28:
            int r0 = r0 + 1
            goto L17
        L2b:
            int r6 = r1.size()
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.Object[] r6 = r1.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.MimeTypeFilter.matchesMany(java.lang.String[], java.lang.String):java.lang.String[]");
    }
}
