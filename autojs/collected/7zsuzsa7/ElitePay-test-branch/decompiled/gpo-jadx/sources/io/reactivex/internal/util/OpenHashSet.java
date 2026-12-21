package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes2.dex */
public final class OpenHashSet<T> {
    private static final int INT_PHI = -1640531527;
    T[] keys;
    final float loadFactor;
    int mask;
    int maxSize;
    int size;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int mix(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r1 = r1 * r0
            int r0 = r1 >>> 16
            r1 = r1 ^ r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.mix(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public OpenHashSet() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16
            r1 = 1061158912(0x3f400000, float:0.75)
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public OpenHashSet(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1061158912(0x3f400000, float:0.75)
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public OpenHashSet(int r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.loadFactor = r3
            int r2 = io.reactivex.internal.util.Pow2.roundToPowerOfTwo(r2)
            int r0 = r2 + (-1)
            r1.mask = r0
            float r0 = (float) r2
            float r3 = r3 * r0
            int r3 = (int) r3
            r1.maxSize = r3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1.keys = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.<init>(int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean add(T r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T[] r0 = r6.keys
            int r1 = r6.mask
            int r2 = r7.hashCode()
            int r2 = mix(r2)
            r2 = r2 & r1
            r3 = r0[r2]
            r4 = 1
            if (r3 == 0) goto L2d
            boolean r3 = r3.equals(r7)
            r5 = 0
            if (r3 == 0) goto L1f
            return r5
        L1f:
            int r2 = r2 + r4
            r2 = r2 & r1
            r3 = r0[r2]
            if (r3 != 0) goto L26
            goto L2d
        L26:
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L1f
            return r5
        L2d:
            r0[r2] = r7
            int r7 = r6.size
            int r7 = r7 + r4
            r6.size = r7
            int r0 = r6.maxSize
            if (r7 < r0) goto L3b
            r6.rehash()
        L3b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.add(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean remove(T r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T[] r0 = r5.keys
            int r1 = r5.mask
            int r2 = r6.hashCode()
            int r2 = mix(r2)
            r2 = r2 & r1
            r3 = r0[r2]
            r4 = 0
            if (r3 != 0) goto L18
            return r4
        L18:
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L23
            boolean r6 = r5.removeEntry(r2, r0, r1)
            return r6
        L23:
            int r2 = r2 + 1
            r2 = r2 & r1
            r3 = r0[r2]
            if (r3 != 0) goto L2b
            return r4
        L2b:
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L23
            boolean r6 = r5.removeEntry(r2, r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.remove(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean removeEntry(int r5, T[] r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size
            r1 = 1
            int r0 = r0 - r1
            r4.size = r0
        Lb:
            int r0 = r5 + 1
        Ld:
            r0 = r0 & r7
            r2 = r6[r0]
            if (r2 != 0) goto L16
            r7 = 0
            r6[r5] = r7
            return r1
        L16:
            int r3 = r2.hashCode()
            int r3 = mix(r3)
            r3 = r3 & r7
            if (r5 > r0) goto L26
            if (r5 >= r3) goto L2a
            if (r3 <= r0) goto L2e
            goto L2a
        L26:
            if (r5 < r3) goto L2e
            if (r3 <= r0) goto L2e
        L2a:
            r6[r5] = r2
            r5 = r0
            goto Lb
        L2e:
            int r0 = r0 + 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.removeEntry(int, java.lang.Object[], int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void rehash() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T[] r0 = r8.keys
            int r1 = r0.length
            int r2 = r1 << 1
            int r3 = r2 + (-1)
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r5 = r8.size
        L12:
            int r6 = r5 + (-1)
            if (r5 == 0) goto L37
        L16:
            int r1 = r1 + (-1)
            r5 = r0[r1]
            if (r5 != 0) goto L1d
            goto L16
        L1d:
            int r5 = r5.hashCode()
            int r5 = mix(r5)
            r5 = r5 & r3
            r7 = r4[r5]
            if (r7 == 0) goto L31
        L2a:
            int r5 = r5 + 1
            r5 = r5 & r3
            r7 = r4[r5]
            if (r7 != 0) goto L2a
        L31:
            r7 = r0[r1]
            r4[r5] = r7
            r5 = r6
            goto L12
        L37:
            r8.mask = r3
            float r0 = (float) r2
            float r1 = r8.loadFactor
            float r0 = r0 * r1
            int r0 = (int) r0
            r8.maxSize = r0
            r8.keys = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.rehash():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Object[] keys() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T[] r0 = r1.keys
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.keys():java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int size() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.OpenHashSet.size():int");
    }
}
