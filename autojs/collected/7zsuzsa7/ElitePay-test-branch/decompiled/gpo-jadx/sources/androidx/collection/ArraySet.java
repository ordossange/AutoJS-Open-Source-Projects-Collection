package androidx.collection;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ArraySet<E> implements Collection<E>, Set<E> {
    private static final int BASE_SIZE = 4;
    private static final int CACHE_SIZE = 10;
    private static final boolean DEBUG = false;
    private static final int[] INT;
    private static final Object[] OBJECT;
    private static final String TAG = "ArraySet";
    private static Object[] sBaseCache;
    private static int sBaseCacheSize;
    private static Object[] sTwiceBaseCache;
    private static int sTwiceBaseCacheSize;
    Object[] mArray;
    private MapCollections<E, E> mCollections;
    private int[] mHashes;
    int mSize;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int[] r1 = new int[r0]
            androidx.collection.ArraySet.INT = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            androidx.collection.ArraySet.OBJECT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int indexOf(java.lang.Object r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mSize
            if (r0 != 0) goto Lb
            r5 = -1
            return r5
        Lb:
            int[] r1 = r4.mHashes
            int r1 = androidx.collection.ContainerHelpers.binarySearch(r1, r0, r6)
            if (r1 >= 0) goto L14
            return r1
        L14:
            java.lang.Object[] r2 = r4.mArray
            r2 = r2[r1]
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L1f
            return r1
        L1f:
            int r2 = r1 + 1
        L21:
            if (r2 >= r0) goto L37
            int[] r3 = r4.mHashes
            r3 = r3[r2]
            if (r3 != r6) goto L37
            java.lang.Object[] r3 = r4.mArray
            r3 = r3[r2]
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L34
            return r2
        L34:
            int r2 = r2 + 1
            goto L21
        L37:
            int r1 = r1 + (-1)
        L39:
            if (r1 < 0) goto L4f
            int[] r0 = r4.mHashes
            r0 = r0[r1]
            if (r0 != r6) goto L4f
            java.lang.Object[] r0 = r4.mArray
            r0 = r0[r1]
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4c
            return r1
        L4c:
            int r1 = r1 + (-1)
            goto L39
        L4f:
            int r5 = ~r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.indexOf(java.lang.Object, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int indexOfNull() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mSize
            if (r0 != 0) goto Lb
            r0 = -1
            return r0
        Lb:
            int[] r1 = r4.mHashes
            r2 = 0
            int r1 = androidx.collection.ContainerHelpers.binarySearch(r1, r0, r2)
            if (r1 >= 0) goto L15
            return r1
        L15:
            java.lang.Object[] r2 = r4.mArray
            r2 = r2[r1]
            if (r2 != 0) goto L1c
            return r1
        L1c:
            int r2 = r1 + 1
        L1e:
            if (r2 >= r0) goto L30
            int[] r3 = r4.mHashes
            r3 = r3[r2]
            if (r3 != 0) goto L30
            java.lang.Object[] r3 = r4.mArray
            r3 = r3[r2]
            if (r3 != 0) goto L2d
            return r2
        L2d:
            int r2 = r2 + 1
            goto L1e
        L30:
            int r1 = r1 + (-1)
        L32:
            if (r1 < 0) goto L44
            int[] r0 = r4.mHashes
            r0 = r0[r1]
            if (r0 != 0) goto L44
            java.lang.Object[] r0 = r4.mArray
            r0 = r0[r1]
            if (r0 != 0) goto L41
            return r1
        L41:
            int r1 = r1 + (-1)
            goto L32
        L44:
            int r0 = ~r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.indexOfNull():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void allocArrays(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            r1 = 0
            r2 = 0
            r3 = 1
            if (r6 != r0) goto L35
            java.lang.Class<androidx.collection.ArraySet> r0 = androidx.collection.ArraySet.class
            monitor-enter(r0)
            java.lang.Object[] r4 = androidx.collection.ArraySet.sTwiceBaseCache     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L30
            r5.mArray = r4     // Catch: java.lang.Throwable -> L32
            r6 = r4[r2]     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L32
            androidx.collection.ArraySet.sTwiceBaseCache = r6     // Catch: java.lang.Throwable -> L32
            r6 = r4[r3]     // Catch: java.lang.Throwable -> L32
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L32
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L32
            r5.mHashes = r6     // Catch: java.lang.Throwable -> L32
            r4[r3] = r1     // Catch: java.lang.Throwable -> L32
            r4[r2] = r1     // Catch: java.lang.Throwable -> L32
            int r6 = androidx.collection.ArraySet.sTwiceBaseCacheSize     // Catch: java.lang.Throwable -> L32
            int r6 = r6 - r3
            androidx.collection.ArraySet.sTwiceBaseCacheSize = r6     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            goto L61
        L32:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r6
        L35:
            r0 = 4
            if (r6 != r0) goto L61
            java.lang.Class<androidx.collection.ArraySet> r0 = androidx.collection.ArraySet.class
            monitor-enter(r0)
            java.lang.Object[] r4 = androidx.collection.ArraySet.sBaseCache     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L5c
            r5.mArray = r4     // Catch: java.lang.Throwable -> L5e
            r6 = r4[r2]     // Catch: java.lang.Throwable -> L5e
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L5e
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L5e
            androidx.collection.ArraySet.sBaseCache = r6     // Catch: java.lang.Throwable -> L5e
            r6 = r4[r3]     // Catch: java.lang.Throwable -> L5e
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L5e
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L5e
            r5.mHashes = r6     // Catch: java.lang.Throwable -> L5e
            r4[r3] = r1     // Catch: java.lang.Throwable -> L5e
            r4[r2] = r1     // Catch: java.lang.Throwable -> L5e
            int r6 = androidx.collection.ArraySet.sBaseCacheSize     // Catch: java.lang.Throwable -> L5e
            int r6 = r6 - r3
            androidx.collection.ArraySet.sBaseCacheSize = r6     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            return
        L5c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            goto L61
        L5e:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            throw r6
        L61:
            int[] r0 = new int[r6]
            r5.mHashes = r0
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r5.mArray = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.allocArrays(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void freeArrays(int[] r7, java.lang.Object[] r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length
            r1 = 8
            r2 = 0
            r3 = 2
            r4 = 0
            r5 = 10
            r6 = 1
            if (r0 != r1) goto L31
            java.lang.Class<androidx.collection.ArraySet> r0 = androidx.collection.ArraySet.class
            monitor-enter(r0)
            int r1 = androidx.collection.ArraySet.sTwiceBaseCacheSize     // Catch: java.lang.Throwable -> L2e
            if (r1 >= r5) goto L2c
            java.lang.Object[] r1 = androidx.collection.ArraySet.sTwiceBaseCache     // Catch: java.lang.Throwable -> L2e
            r8[r4] = r1     // Catch: java.lang.Throwable -> L2e
            r8[r6] = r7     // Catch: java.lang.Throwable -> L2e
            int r9 = r9 - r6
        L1e:
            if (r9 < r3) goto L25
            r8[r9] = r2     // Catch: java.lang.Throwable -> L2e
            int r9 = r9 + (-1)
            goto L1e
        L25:
            androidx.collection.ArraySet.sTwiceBaseCache = r8     // Catch: java.lang.Throwable -> L2e
            int r7 = androidx.collection.ArraySet.sTwiceBaseCacheSize     // Catch: java.lang.Throwable -> L2e
            int r7 = r7 + r6
            androidx.collection.ArraySet.sTwiceBaseCacheSize = r7     // Catch: java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            goto L56
        L2e:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r7
        L31:
            int r0 = r7.length
            r1 = 4
            if (r0 != r1) goto L56
            java.lang.Class<androidx.collection.ArraySet> r0 = androidx.collection.ArraySet.class
            monitor-enter(r0)
            int r1 = androidx.collection.ArraySet.sBaseCacheSize     // Catch: java.lang.Throwable -> L53
            if (r1 >= r5) goto L51
            java.lang.Object[] r1 = androidx.collection.ArraySet.sBaseCache     // Catch: java.lang.Throwable -> L53
            r8[r4] = r1     // Catch: java.lang.Throwable -> L53
            r8[r6] = r7     // Catch: java.lang.Throwable -> L53
            int r9 = r9 - r6
        L43:
            if (r9 < r3) goto L4a
            r8[r9] = r2     // Catch: java.lang.Throwable -> L53
            int r9 = r9 + (-1)
            goto L43
        L4a:
            androidx.collection.ArraySet.sBaseCache = r8     // Catch: java.lang.Throwable -> L53
            int r7 = androidx.collection.ArraySet.sBaseCacheSize     // Catch: java.lang.Throwable -> L53
            int r7 = r7 + r6
            androidx.collection.ArraySet.sBaseCacheSize = r7     // Catch: java.lang.Throwable -> L53
        L51:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            throw r7
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.freeArrays(int[], java.lang.Object[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArraySet() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArraySet(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            if (r2 != 0) goto L13
            int[] r2 = androidx.collection.ArraySet.INT
            r1.mHashes = r2
            java.lang.Object[] r2 = androidx.collection.ArraySet.OBJECT
            r1.mArray = r2
            goto L16
        L13:
            r1.allocArrays(r2)
        L16:
            r2 = 0
            r1.mSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArraySet(androidx.collection.ArraySet<E> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            if (r2 == 0) goto Ld
            r1.addAll(r2)
        Ld:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.<init>(androidx.collection.ArraySet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArraySet(java.util.Collection<E> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            if (r2 == 0) goto Ld
            r1.addAll(r2)
        Ld:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.<init>(java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public void clear() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mSize
            if (r0 == 0) goto L1b
            int[] r1 = r3.mHashes
            java.lang.Object[] r2 = r3.mArray
            freeArrays(r1, r2, r0)
            int[] r0 = androidx.collection.ArraySet.INT
            r3.mHashes = r0
            java.lang.Object[] r0 = androidx.collection.ArraySet.OBJECT
            r3.mArray = r0
            r0 = 0
            r3.mSize = r0
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void ensureCapacity(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r4.mHashes
            int r1 = r0.length
            if (r1 >= r5) goto L25
            java.lang.Object[] r1 = r4.mArray
            r4.allocArrays(r5)
            int r5 = r4.mSize
            if (r5 <= 0) goto L20
            int[] r2 = r4.mHashes
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r2, r3, r5)
            java.lang.Object[] r5 = r4.mArray
            int r2 = r4.mSize
            java.lang.System.arraycopy(r1, r3, r5, r3, r2)
        L20:
            int r5 = r4.mSize
            freeArrays(r0, r1, r5)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.ensureCapacity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.contains(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int indexOf(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Lc
            int r2 = r1.indexOfNull()
            goto L14
        Lc:
            int r0 = r2.hashCode()
            int r2 = r1.indexOf(r2, r0)
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.indexOf(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public E valueAt(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r1.mArray
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.valueAt(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSize
            if (r0 > 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean add(E r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r9 != 0) goto Le
            int r1 = r8.indexOfNull()
            r2 = r0
            goto L19
        Le:
            int r1 = r9.hashCode()
            int r2 = r8.indexOf(r9, r1)
            r7 = r2
            r2 = r1
            r1 = r7
        L19:
            if (r1 < 0) goto L1c
            return r0
        L1c:
            int r1 = ~r1
            int r3 = r8.mSize
            int[] r4 = r8.mHashes
            int r5 = r4.length
            if (r3 < r5) goto L4a
            r5 = 8
            if (r3 < r5) goto L2c
            int r5 = r3 >> 1
            int r5 = r5 + r3
            goto L31
        L2c:
            r6 = 4
            if (r3 < r6) goto L30
            goto L31
        L30:
            r5 = r6
        L31:
            java.lang.Object[] r3 = r8.mArray
            r8.allocArrays(r5)
            int[] r5 = r8.mHashes
            int r6 = r5.length
            if (r6 <= 0) goto L45
            int r6 = r4.length
            java.lang.System.arraycopy(r4, r0, r5, r0, r6)
            java.lang.Object[] r5 = r8.mArray
            int r6 = r3.length
            java.lang.System.arraycopy(r3, r0, r5, r0, r6)
        L45:
            int r0 = r8.mSize
            freeArrays(r4, r3, r0)
        L4a:
            int r0 = r8.mSize
            if (r1 >= r0) goto L5e
            int[] r3 = r8.mHashes
            int r4 = r1 + 1
            int r0 = r0 - r1
            java.lang.System.arraycopy(r3, r1, r3, r4, r0)
            java.lang.Object[] r0 = r8.mArray
            int r3 = r8.mSize
            int r3 = r3 - r1
            java.lang.System.arraycopy(r0, r1, r0, r4, r3)
        L5e:
            int[] r0 = r8.mHashes
            r0[r1] = r2
            java.lang.Object[] r0 = r8.mArray
            r0[r1] = r9
            int r9 = r8.mSize
            r0 = 1
            int r9 = r9 + r0
            r8.mSize = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.add(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addAll(androidx.collection.ArraySet<? extends E> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mSize
            int r1 = r4.mSize
            int r1 = r1 + r0
            r4.ensureCapacity(r1)
            int r1 = r4.mSize
            r2 = 0
            if (r1 != 0) goto L25
            if (r0 <= 0) goto L31
            int[] r1 = r5.mHashes
            int[] r3 = r4.mHashes
            java.lang.System.arraycopy(r1, r2, r3, r2, r0)
            java.lang.Object[] r5 = r5.mArray
            java.lang.Object[] r1 = r4.mArray
            java.lang.System.arraycopy(r5, r2, r1, r2, r0)
            r4.mSize = r0
            goto L31
        L25:
            if (r2 >= r0) goto L31
            java.lang.Object r1 = r5.valueAt(r2)
            r4.add(r1)
            int r2 = r2 + 1
            goto L25
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.addAll(androidx.collection.ArraySet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto L10
            r1.removeAt(r2)
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.remove(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public E removeAt(int r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r8.mArray
            r1 = r0[r9]
            int r2 = r8.mSize
            r3 = 0
            r4 = 1
            if (r2 > r4) goto L1f
            int[] r9 = r8.mHashes
            freeArrays(r9, r0, r2)
            int[] r9 = androidx.collection.ArraySet.INT
            r8.mHashes = r9
            java.lang.Object[] r9 = androidx.collection.ArraySet.OBJECT
            r8.mArray = r9
            r8.mSize = r3
            goto L74
        L1f:
            int[] r5 = r8.mHashes
            int r6 = r5.length
            r7 = 8
            if (r6 <= r7) goto L5a
            int r6 = r5.length
            int r6 = r6 / 3
            if (r2 >= r6) goto L5a
            if (r2 <= r7) goto L31
            int r6 = r2 >> 1
            int r7 = r2 + r6
        L31:
            r8.allocArrays(r7)
            int r2 = r8.mSize
            int r2 = r2 - r4
            r8.mSize = r2
            if (r9 <= 0) goto L45
            int[] r2 = r8.mHashes
            java.lang.System.arraycopy(r5, r3, r2, r3, r9)
            java.lang.Object[] r2 = r8.mArray
            java.lang.System.arraycopy(r0, r3, r2, r3, r9)
        L45:
            int r2 = r8.mSize
            if (r9 >= r2) goto L74
            int r3 = r9 + 1
            int[] r4 = r8.mHashes
            int r2 = r2 - r9
            java.lang.System.arraycopy(r5, r3, r4, r9, r2)
            java.lang.Object[] r2 = r8.mArray
            int r4 = r8.mSize
            int r4 = r4 - r9
            java.lang.System.arraycopy(r0, r3, r2, r9, r4)
            goto L74
        L5a:
            int r2 = r2 - r4
            r8.mSize = r2
            if (r9 >= r2) goto L6d
            int r0 = r9 + 1
            int r2 = r2 - r9
            java.lang.System.arraycopy(r5, r0, r5, r9, r2)
            java.lang.Object[] r2 = r8.mArray
            int r3 = r8.mSize
            int r3 = r3 - r9
            java.lang.System.arraycopy(r2, r0, r2, r9, r3)
        L6d:
            java.lang.Object[] r9 = r8.mArray
            int r0 = r8.mSize
            r2 = 0
            r9[r0] = r2
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.removeAt(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean removeAll(androidx.collection.ArraySet<? extends E> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.mSize
            int r1 = r5.mSize
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r0) goto L17
            java.lang.Object r4 = r6.valueAt(r3)
            r5.remove(r4)
            int r3 = r3 + 1
            goto Lb
        L17:
            int r6 = r5.mSize
            if (r1 == r6) goto L1c
            r2 = 1
        L1c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.removeAll(androidx.collection.ArraySet):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public int size() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public java.lang.Object[] toArray() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mSize
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Object[] r2 = r4.mArray
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r1, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.toArray():java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            int r1 = r3.mSize
            if (r0 >= r1) goto L1c
            java.lang.Class r4 = r4.getClass()
            java.lang.Class r4 = r4.getComponentType()
            int r0 = r3.mSize
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r0)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r4 = (java.lang.Object[]) r4
        L1c:
            java.lang.Object[] r0 = r3.mArray
            int r1 = r3.mSize
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            int r0 = r4.length
            int r1 = r3.mSize
            if (r0 <= r1) goto L2c
            r0 = 0
            r4[r1] = r0
        L2c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.toArray(java.lang.Object[]):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != r5) goto L9
            return r0
        L9:
            boolean r1 = r5 instanceof java.util.Set
            r2 = 0
            if (r1 == 0) goto L2f
            java.util.Set r5 = (java.util.Set) r5
            int r1 = r4.size()
            int r3 = r5.size()
            if (r1 == r3) goto L1b
            return r2
        L1b:
            r1 = r2
        L1c:
            int r3 = r4.mSize     // Catch: java.lang.Throwable -> L2f
            if (r1 >= r3) goto L2e
            java.lang.Object r3 = r4.valueAt(r1)     // Catch: java.lang.Throwable -> L2f
            boolean r3 = r5.contains(r3)     // Catch: java.lang.Throwable -> L2f
            if (r3 != 0) goto L2b
            return r2
        L2b:
            int r1 = r1 + 1
            goto L1c
        L2e:
            return r0
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r5.mHashes
            int r1 = r5.mSize
            r2 = 0
            r3 = r2
        Lb:
            if (r2 >= r1) goto L13
            r4 = r0[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto Lb
        L13:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.hashCode():int");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Le
            java.lang.String r0 = "{}"
            return r0
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r3.mSize
            int r1 = r1 * 14
            r0.<init>(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            r1 = 0
        L1d:
            int r2 = r3.mSize
            if (r1 >= r2) goto L3a
            if (r1 <= 0) goto L28
            java.lang.String r2 = ", "
            r0.append(r2)
        L28:
            java.lang.Object r2 = r3.valueAt(r1)
            if (r2 == r3) goto L32
            r0.append(r2)
            goto L37
        L32:
            java.lang.String r2 = "(this Set)"
            r0.append(r2)
        L37:
            int r1 = r1 + 1
            goto L1d
        L3a:
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.collection.MapCollections<E, E> getCollection() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.MapCollections<E, E> r0 = r1.mCollections
            if (r0 != 0) goto L10
            androidx.collection.ArraySet$1 r0 = new androidx.collection.ArraySet$1
            r0.<init>(r1)
            r1.mCollections = r0
        L10:
            androidx.collection.MapCollections<E, E> r0 = r1.mCollections
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.getCollection():androidx.collection.MapCollections");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<E> iterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.MapCollections r0 = r1.getCollection()
            java.util.Set r0 = r0.getKeySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L9
            r2 = 0
            return r2
        L1b:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.containsAll(java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(java.util.Collection<? extends E> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mSize
            int r1 = r3.size()
            int r0 = r0 + r1
            r2.ensureCapacity(r0)
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L14:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.add(r1)
            r0 = r0 | r1
            goto L14
        L24:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.addAll(java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(java.util.Collection<?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.remove(r1)
            r0 = r0 | r1
            goto La
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.removeAll(java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(java.util.Collection<?> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mSize
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
        La:
            if (r0 < 0) goto L1d
            java.lang.Object[] r3 = r4.mArray
            r3 = r3[r0]
            boolean r3 = r5.contains(r3)
            if (r3 != 0) goto L1a
            r4.removeAt(r0)
            r2 = r1
        L1a:
            int r0 = r0 + (-1)
            goto La
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ArraySet.retainAll(java.util.Collection):boolean");
    }
}
