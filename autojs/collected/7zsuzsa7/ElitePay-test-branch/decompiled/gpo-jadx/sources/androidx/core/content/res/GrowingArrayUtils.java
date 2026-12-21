package androidx.core.content.res;

/* JADX INFO: loaded from: classes.dex */
final class GrowingArrayUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int growSize(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            if (r1 > r0) goto Lb
            r1 = 8
            goto Ld
        Lb:
            int r1 = r1 * 2
        Ld:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.growSize(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> T[] append(T[] r2, int r3, T r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 <= r1) goto L21
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r0 = r0.getComponentType()
            int r1 = growSize(r3)
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            r2 = r0
        L21:
            r2[r3] = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.append(java.lang.Object[], int, java.lang.Object):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] append(int[] r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 <= r1) goto L15
            int r0 = growSize(r3)
            int[] r0 = new int[r0]
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            r2 = r0
        L15:
            r2[r3] = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.append(int[], int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long[] append(long[] r2, int r3, long r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 <= r1) goto L15
            int r0 = growSize(r3)
            long[] r0 = new long[r0]
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            r2 = r0
        L15:
            r2[r3] = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.append(long[], int, long):long[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] append(boolean[] r2, int r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 <= r1) goto L15
            int r0 = growSize(r3)
            boolean[] r0 = new boolean[r0]
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            r2 = r0
        L15:
            r2[r3] = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.append(boolean[], int, boolean):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> T[] insert(T[] r2, int r3, int r4, T r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 > r1) goto L13
            int r0 = r4 + 1
            int r3 = r3 - r4
            java.lang.System.arraycopy(r2, r4, r2, r0, r3)
            r2[r4] = r5
            return r2
        L13:
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r0 = r0.getComponentType()
            int r3 = growSize(r3)
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r0, r3)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r0 = 0
            java.lang.System.arraycopy(r2, r0, r3, r0, r4)
            r3[r4] = r5
            int r5 = r4 + 1
            int r0 = r2.length
            int r0 = r0 - r4
            java.lang.System.arraycopy(r2, r4, r3, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.insert(java.lang.Object[], int, int, java.lang.Object):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] insert(int[] r2, int r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 > r1) goto L13
            int r0 = r4 + 1
            int r3 = r3 - r4
            java.lang.System.arraycopy(r2, r4, r2, r0, r3)
            r2[r4] = r5
            return r2
        L13:
            int r3 = growSize(r3)
            int[] r3 = new int[r3]
            r0 = 0
            java.lang.System.arraycopy(r2, r0, r3, r0, r4)
            r3[r4] = r5
            int r5 = r4 + 1
            int r0 = r2.length
            int r0 = r0 - r4
            java.lang.System.arraycopy(r2, r4, r3, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.insert(int[], int, int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long[] insert(long[] r2, int r3, int r4, long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 > r1) goto L13
            int r0 = r4 + 1
            int r3 = r3 - r4
            java.lang.System.arraycopy(r2, r4, r2, r0, r3)
            r2[r4] = r5
            return r2
        L13:
            int r3 = growSize(r3)
            long[] r3 = new long[r3]
            r0 = 0
            java.lang.System.arraycopy(r2, r0, r3, r0, r4)
            r3[r4] = r5
            int r5 = r4 + 1
            int r6 = r2.length
            int r6 = r6 - r4
            java.lang.System.arraycopy(r2, r4, r3, r5, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.insert(long[], int, int, long):long[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] insert(boolean[] r2, int r3, int r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 > r1) goto L13
            int r0 = r4 + 1
            int r3 = r3 - r4
            java.lang.System.arraycopy(r2, r4, r2, r0, r3)
            r2[r4] = r5
            return r2
        L13:
            int r3 = growSize(r3)
            boolean[] r3 = new boolean[r3]
            r0 = 0
            java.lang.System.arraycopy(r2, r0, r3, r0, r4)
            r3[r4] = r5
            int r5 = r4 + 1
            int r0 = r2.length
            int r0 = r0 - r4
            java.lang.System.arraycopy(r2, r4, r3, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.insert(boolean[], int, int, boolean):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private GrowingArrayUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.<init>():void");
    }
}
