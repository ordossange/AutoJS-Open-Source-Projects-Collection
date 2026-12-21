package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes2.dex */
public class CharSetUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean containsAny(java.lang.String r4, java.lang.String... r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r4)
            r1 = 0
            if (r0 != 0) goto L2c
            boolean r0 = deepEmpty(r5)
            if (r0 == 0) goto L13
            goto L2c
        L13:
            org.apache.commons.lang3.CharSet r5 = org.apache.commons.lang3.CharSet.getInstance(r5)
            char[] r4 = r4.toCharArray()
            int r0 = r4.length
            r2 = r1
        L1d:
            if (r2 >= r0) goto L2c
            char r3 = r4[r2]
            boolean r3 = r5.contains(r3)
            if (r3 == 0) goto L29
            r4 = 1
            return r4
        L29:
            int r2 = r2 + 1
            goto L1d
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.containsAny(java.lang.String, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int count(java.lang.String r4, java.lang.String... r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r4)
            r1 = 0
            if (r0 != 0) goto L2d
            boolean r0 = deepEmpty(r5)
            if (r0 == 0) goto L13
            goto L2d
        L13:
            org.apache.commons.lang3.CharSet r5 = org.apache.commons.lang3.CharSet.getInstance(r5)
            char[] r4 = r4.toCharArray()
            int r0 = r4.length
            r2 = r1
        L1d:
            if (r1 >= r0) goto L2c
            char r3 = r4[r1]
            boolean r3 = r5.contains(r3)
            if (r3 == 0) goto L29
            int r2 = r2 + 1
        L29:
            int r1 = r1 + 1
            goto L1d
        L2c:
            return r2
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.count(java.lang.String, java.lang.String[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean deepEmpty(java.lang.String[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L18
            int r0 = r4.length
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L18
            r3 = r4[r2]
            boolean r3 = org.apache.commons.lang3.StringUtils.isNotEmpty(r3)
            if (r3 == 0) goto L15
            return r1
        L15:
            int r2 = r2 + 1
            goto La
        L18:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.deepEmpty(java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String delete(java.lang.String r1, java.lang.String... r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L17
            boolean r0 = deepEmpty(r2)
            if (r0 == 0) goto L12
            goto L17
        L12:
            r0 = 0
            java.lang.String r1 = modify(r1, r2, r0)
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.delete(java.lang.String, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String keep(java.lang.String r1, java.lang.String... r2) {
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
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L1c
            boolean r0 = deepEmpty(r2)
            if (r0 == 0) goto L16
            goto L1c
        L16:
            r0 = 1
            java.lang.String r1 = modify(r1, r2, r0)
            return r1
        L1c:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.keep(java.lang.String, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String modify(java.lang.String r5, java.lang.String[] r6, boolean r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.CharSet r6 = org.apache.commons.lang3.CharSet.getInstance(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.length()
            r0.<init>(r1)
            char[] r5 = r5.toCharArray()
            int r1 = r5.length
            r2 = 0
        L18:
            if (r2 >= r1) goto L28
            char r3 = r5[r2]
            boolean r4 = r6.contains(r3)
            if (r4 != r7) goto L25
            r0.append(r3)
        L25:
            int r2 = r2 + 1
            goto L18
        L28:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.modify(java.lang.String, java.lang.String[], boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String squeeze(java.lang.String r8, java.lang.String... r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r8)
            if (r0 != 0) goto L5e
            boolean r0 = deepEmpty(r9)
            if (r0 == 0) goto L12
            goto L5e
        L12:
            org.apache.commons.lang3.CharSet r9 = org.apache.commons.lang3.CharSet.getInstance(r9)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r8.length()
            r0.<init>(r1)
            char[] r8 = r8.toCharArray()
            int r1 = r8.length
            r2 = 0
            char r2 = r8[r2]
            r0.append(r2)
            r3 = 1
            r4 = 0
            r5 = r4
        L2d:
            if (r3 >= r1) goto L5a
            char r6 = r8[r3]
            if (r6 != r2) goto L53
            if (r4 == 0) goto L3c
            char r7 = r4.charValue()
            if (r6 != r7) goto L3c
            goto L57
        L3c:
            if (r5 == 0) goto L44
            char r7 = r5.charValue()
            if (r6 == r7) goto L53
        L44:
            boolean r7 = r9.contains(r6)
            if (r7 == 0) goto L4f
            java.lang.Character r4 = java.lang.Character.valueOf(r6)
            goto L57
        L4f:
            java.lang.Character r5 = java.lang.Character.valueOf(r6)
        L53:
            r0.append(r6)
            r2 = r6
        L57:
            int r3 = r3 + 1
            goto L2d
        L5a:
            java.lang.String r8 = r0.toString()
        L5e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.squeeze(java.lang.String, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CharSetUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSetUtils.<init>():void");
    }
}
