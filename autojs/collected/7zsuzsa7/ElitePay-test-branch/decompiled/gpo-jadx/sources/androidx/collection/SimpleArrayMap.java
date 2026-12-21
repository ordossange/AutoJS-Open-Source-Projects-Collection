package androidx.collection;

/* JADX INFO: loaded from: classes.dex */
public class SimpleArrayMap<K, V> {
    private static final int BASE_SIZE = 4;
    private static final int CACHE_SIZE = 10;
    private static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS = true;
    private static final boolean DEBUG = false;
    private static final String TAG = "ArrayMap";
    static Object[] mBaseCache;
    static int mBaseCacheSize;
    static Object[] mTwiceBaseCache;
    static int mTwiceBaseCacheSize;
    Object[] mArray;
    int[] mHashes;
    int mSize;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int binarySearchHashes(int[] r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = androidx.collection.ContainerHelpers.binarySearch(r1, r2, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> La
            return r1
        La:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.binarySearchHashes(int[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int indexOf(java.lang.Object r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mSize
            if (r0 != 0) goto Lb
            r6 = -1
            return r6
        Lb:
            int[] r1 = r5.mHashes
            int r1 = binarySearchHashes(r1, r0, r7)
            if (r1 >= 0) goto L14
            return r1
        L14:
            java.lang.Object[] r2 = r5.mArray
            int r3 = r1 << 1
            r2 = r2[r3]
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto L21
            return r1
        L21:
            int r2 = r1 + 1
        L23:
            if (r2 >= r0) goto L3b
            int[] r3 = r5.mHashes
            r3 = r3[r2]
            if (r3 != r7) goto L3b
            java.lang.Object[] r3 = r5.mArray
            int r4 = r2 << 1
            r3 = r3[r4]
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L38
            return r2
        L38:
            int r2 = r2 + 1
            goto L23
        L3b:
            int r1 = r1 + (-1)
        L3d:
            if (r1 < 0) goto L55
            int[] r0 = r5.mHashes
            r0 = r0[r1]
            if (r0 != r7) goto L55
            java.lang.Object[] r0 = r5.mArray
            int r3 = r1 << 1
            r0 = r0[r3]
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L52
            return r1
        L52:
            int r1 = r1 + (-1)
            goto L3d
        L55:
            int r6 = ~r2
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.indexOf(java.lang.Object, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int indexOfNull() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mSize
            if (r0 != 0) goto Lb
            r0 = -1
            return r0
        Lb:
            int[] r1 = r5.mHashes
            r2 = 0
            int r1 = binarySearchHashes(r1, r0, r2)
            if (r1 >= 0) goto L15
            return r1
        L15:
            java.lang.Object[] r2 = r5.mArray
            int r3 = r1 << 1
            r2 = r2[r3]
            if (r2 != 0) goto L1e
            return r1
        L1e:
            int r2 = r1 + 1
        L20:
            if (r2 >= r0) goto L34
            int[] r3 = r5.mHashes
            r3 = r3[r2]
            if (r3 != 0) goto L34
            java.lang.Object[] r3 = r5.mArray
            int r4 = r2 << 1
            r3 = r3[r4]
            if (r3 != 0) goto L31
            return r2
        L31:
            int r2 = r2 + 1
            goto L20
        L34:
            int r1 = r1 + (-1)
        L36:
            if (r1 < 0) goto L4a
            int[] r0 = r5.mHashes
            r0 = r0[r1]
            if (r0 != 0) goto L4a
            java.lang.Object[] r0 = r5.mArray
            int r3 = r1 << 1
            r0 = r0[r3]
            if (r0 != 0) goto L47
            return r1
        L47:
            int r1 = r1 + (-1)
            goto L36
        L4a:
            int r0 = ~r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.indexOfNull():int");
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
            java.lang.Class<androidx.collection.SimpleArrayMap> r0 = androidx.collection.SimpleArrayMap.class
            monitor-enter(r0)
            java.lang.Object[] r4 = androidx.collection.SimpleArrayMap.mTwiceBaseCache     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L30
            r5.mArray = r4     // Catch: java.lang.Throwable -> L32
            r6 = r4[r2]     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L32
            androidx.collection.SimpleArrayMap.mTwiceBaseCache = r6     // Catch: java.lang.Throwable -> L32
            r6 = r4[r3]     // Catch: java.lang.Throwable -> L32
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L32
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L32
            r5.mHashes = r6     // Catch: java.lang.Throwable -> L32
            r4[r3] = r1     // Catch: java.lang.Throwable -> L32
            r4[r2] = r1     // Catch: java.lang.Throwable -> L32
            int r6 = androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize     // Catch: java.lang.Throwable -> L32
            int r6 = r6 - r3
            androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize = r6     // Catch: java.lang.Throwable -> L32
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
            java.lang.Class<androidx.collection.SimpleArrayMap> r0 = androidx.collection.SimpleArrayMap.class
            monitor-enter(r0)
            java.lang.Object[] r4 = androidx.collection.SimpleArrayMap.mBaseCache     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L5c
            r5.mArray = r4     // Catch: java.lang.Throwable -> L5e
            r6 = r4[r2]     // Catch: java.lang.Throwable -> L5e
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L5e
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L5e
            androidx.collection.SimpleArrayMap.mBaseCache = r6     // Catch: java.lang.Throwable -> L5e
            r6 = r4[r3]     // Catch: java.lang.Throwable -> L5e
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L5e
            int[] r6 = (int[]) r6     // Catch: java.lang.Throwable -> L5e
            r5.mHashes = r6     // Catch: java.lang.Throwable -> L5e
            r4[r3] = r1     // Catch: java.lang.Throwable -> L5e
            r4[r2] = r1     // Catch: java.lang.Throwable -> L5e
            int r6 = androidx.collection.SimpleArrayMap.mBaseCacheSize     // Catch: java.lang.Throwable -> L5e
            int r6 = r6 - r3
            androidx.collection.SimpleArrayMap.mBaseCacheSize = r6     // Catch: java.lang.Throwable -> L5e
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
            int r6 = r6 << r3
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r5.mArray = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.allocArrays(int):void");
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
            if (r0 != r1) goto L33
            java.lang.Class<androidx.collection.SimpleArrayMap> r0 = androidx.collection.SimpleArrayMap.class
            monitor-enter(r0)
            int r1 = androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize     // Catch: java.lang.Throwable -> L30
            if (r1 >= r5) goto L2e
            java.lang.Object[] r1 = androidx.collection.SimpleArrayMap.mTwiceBaseCache     // Catch: java.lang.Throwable -> L30
            r8[r4] = r1     // Catch: java.lang.Throwable -> L30
            r8[r6] = r7     // Catch: java.lang.Throwable -> L30
            int r7 = r9 << 1
            int r7 = r7 - r6
        L20:
            if (r7 < r3) goto L27
            r8[r7] = r2     // Catch: java.lang.Throwable -> L30
            int r7 = r7 + (-1)
            goto L20
        L27:
            androidx.collection.SimpleArrayMap.mTwiceBaseCache = r8     // Catch: java.lang.Throwable -> L30
            int r7 = androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize     // Catch: java.lang.Throwable -> L30
            int r7 = r7 + r6
            androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize = r7     // Catch: java.lang.Throwable -> L30
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            goto L5a
        L30:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r7
        L33:
            int r0 = r7.length
            r1 = 4
            if (r0 != r1) goto L5a
            java.lang.Class<androidx.collection.SimpleArrayMap> r0 = androidx.collection.SimpleArrayMap.class
            monitor-enter(r0)
            int r1 = androidx.collection.SimpleArrayMap.mBaseCacheSize     // Catch: java.lang.Throwable -> L57
            if (r1 >= r5) goto L55
            java.lang.Object[] r1 = androidx.collection.SimpleArrayMap.mBaseCache     // Catch: java.lang.Throwable -> L57
            r8[r4] = r1     // Catch: java.lang.Throwable -> L57
            r8[r6] = r7     // Catch: java.lang.Throwable -> L57
            int r7 = r9 << 1
            int r7 = r7 - r6
        L47:
            if (r7 < r3) goto L4e
            r8[r7] = r2     // Catch: java.lang.Throwable -> L57
            int r7 = r7 + (-1)
            goto L47
        L4e:
            androidx.collection.SimpleArrayMap.mBaseCache = r8     // Catch: java.lang.Throwable -> L57
            int r7 = androidx.collection.SimpleArrayMap.mBaseCacheSize     // Catch: java.lang.Throwable -> L57
            int r7 = r7 + r6
            androidx.collection.SimpleArrayMap.mBaseCacheSize = r7     // Catch: java.lang.Throwable -> L57
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            goto L5a
        L57:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            throw r7
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.freeArrays(int[], java.lang.Object[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SimpleArrayMap() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            int[] r0 = androidx.collection.ContainerHelpers.EMPTY_INTS
            r1.mHashes = r0
            java.lang.Object[] r0 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS
            r1.mArray = r0
            r0 = 0
            r1.mSize = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SimpleArrayMap(int r2) {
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
            int[] r2 = androidx.collection.ContainerHelpers.EMPTY_INTS
            r1.mHashes = r2
            java.lang.Object[] r2 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS
            r1.mArray = r2
            goto L16
        L13:
            r1.allocArrays(r2)
        L16:
            r2 = 0
            r1.mSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SimpleArrayMap(androidx.collection.SimpleArrayMap<K, V> r2) {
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
            r1.putAll(r2)
        Ld:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.<init>(androidx.collection.SimpleArrayMap):void");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mSize
            if (r0 <= 0) goto L1b
            int[] r1 = r4.mHashes
            java.lang.Object[] r2 = r4.mArray
            int[] r3 = androidx.collection.ContainerHelpers.EMPTY_INTS
            r4.mHashes = r3
            java.lang.Object[] r3 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS
            r4.mArray = r3
            r3 = 0
            r4.mSize = r3
            freeArrays(r1, r2, r0)
        L1b:
            int r0 = r4.mSize
            if (r0 > 0) goto L20
            return
        L20:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void ensureCapacity(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mSize
            int[] r1 = r5.mHashes
            int r2 = r1.length
            if (r2 >= r6) goto L25
            java.lang.Object[] r2 = r5.mArray
            r5.allocArrays(r6)
            int r6 = r5.mSize
            if (r6 <= 0) goto L22
            int[] r6 = r5.mHashes
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r6, r3, r0)
            java.lang.Object[] r6 = r5.mArray
            int r4 = r0 << 1
            java.lang.System.arraycopy(r2, r3, r6, r3, r4)
        L22:
            freeArrays(r1, r2, r0)
        L25:
            int r6 = r5.mSize
            if (r6 != r0) goto L2a
            return
        L2a:
            java.util.ConcurrentModificationException r6 = new java.util.ConcurrentModificationException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.ensureCapacity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean containsKey(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.containsKey(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int indexOfKey(java.lang.Object r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.indexOfKey(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int indexOfValue(java.lang.Object r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mSize
            int r0 = r0 * 2
            java.lang.Object[] r1 = r5.mArray
            r2 = 1
            if (r6 != 0) goto L1a
            r6 = r2
        Lf:
            if (r6 >= r0) goto L2b
            r3 = r1[r6]
            if (r3 != 0) goto L17
            int r6 = r6 >> r2
            return r6
        L17:
            int r6 = r6 + 2
            goto Lf
        L1a:
            r3 = r2
        L1b:
            if (r3 >= r0) goto L2b
            r4 = r1[r3]
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L28
            int r6 = r3 >> 1
            return r6
        L28:
            int r3 = r3 + 2
            goto L1b
        L2b:
            r6 = -1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.indexOfValue(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean containsValue(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfValue(r2)
            if (r2 < 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.containsValue(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V get(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object r2 = r1.getOrDefault(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.get(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V getOrDefault(java.lang.Object r2, V r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L13
            java.lang.Object[] r3 = r1.mArray
            int r2 = r2 << 1
            int r2 = r2 + 1
            r3 = r3[r2]
        L13:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.getOrDefault(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public K keyAt(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r1.mArray
            int r2 = r2 << 1
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.keyAt(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V valueAt(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r1.mArray
            int r2 = r2 << 1
            int r2 = r2 + 1
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.valueAt(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V setValueAt(int r3, V r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3 << 1
            int r3 = r3 + 1
            java.lang.Object[] r0 = r2.mArray
            r1 = r0[r3]
            r0[r3] = r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.setValueAt(int, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V put(K r10, V r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.mSize
            r1 = 0
            if (r10 != 0) goto L10
            int r2 = r9.indexOfNull()
            r3 = r1
            goto L1b
        L10:
            int r2 = r10.hashCode()
            int r3 = r9.indexOf(r10, r2)
            r8 = r3
            r3 = r2
            r2 = r8
        L1b:
            if (r2 < 0) goto L28
            int r10 = r2 << 1
            int r10 = r10 + 1
            java.lang.Object[] r0 = r9.mArray
            r1 = r0[r10]
            r0[r10] = r11
            return r1
        L28:
            int r2 = ~r2
            int[] r4 = r9.mHashes
            int r5 = r4.length
            if (r0 < r5) goto L5d
            r5 = 8
            if (r0 < r5) goto L36
            int r5 = r0 >> 1
            int r5 = r5 + r0
            goto L3b
        L36:
            r6 = 4
            if (r0 < r6) goto L3a
            goto L3b
        L3a:
            r5 = r6
        L3b:
            java.lang.Object[] r6 = r9.mArray
            r9.allocArrays(r5)
            int r5 = r9.mSize
            if (r0 != r5) goto L57
            int[] r5 = r9.mHashes
            int r7 = r5.length
            if (r7 <= 0) goto L53
            int r7 = r4.length
            java.lang.System.arraycopy(r4, r1, r5, r1, r7)
            java.lang.Object[] r5 = r9.mArray
            int r7 = r6.length
            java.lang.System.arraycopy(r6, r1, r5, r1, r7)
        L53:
            freeArrays(r4, r6, r0)
            goto L5d
        L57:
            java.util.ConcurrentModificationException r10 = new java.util.ConcurrentModificationException
            r10.<init>()
            throw r10
        L5d:
            if (r2 >= r0) goto L76
            int[] r1 = r9.mHashes
            int r4 = r2 + 1
            int r5 = r0 - r2
            java.lang.System.arraycopy(r1, r2, r1, r4, r5)
            java.lang.Object[] r1 = r9.mArray
            int r5 = r2 << 1
            int r4 = r4 << 1
            int r6 = r9.mSize
            int r6 = r6 - r2
            int r6 = r6 << 1
            java.lang.System.arraycopy(r1, r5, r1, r4, r6)
        L76:
            int r1 = r9.mSize
            if (r0 != r1) goto L91
            int[] r0 = r9.mHashes
            int r4 = r0.length
            if (r2 >= r4) goto L91
            r0[r2] = r3
            java.lang.Object[] r0 = r9.mArray
            int r2 = r2 << 1
            r0[r2] = r10
            int r2 = r2 + 1
            r0[r2] = r11
            int r1 = r1 + 1
            r9.mSize = r1
            r10 = 0
            return r10
        L91:
            java.util.ConcurrentModificationException r10 = new java.util.ConcurrentModificationException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void putAll(androidx.collection.SimpleArrayMap<? extends K, ? extends V> r5) {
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
            if (r1 != 0) goto L27
            if (r0 <= 0) goto L37
            int[] r1 = r5.mHashes
            int[] r3 = r4.mHashes
            java.lang.System.arraycopy(r1, r2, r3, r2, r0)
            java.lang.Object[] r5 = r5.mArray
            java.lang.Object[] r1 = r4.mArray
            int r3 = r0 << 1
            java.lang.System.arraycopy(r5, r2, r1, r2, r3)
            r4.mSize = r0
            goto L37
        L27:
            if (r2 >= r0) goto L37
            java.lang.Object r1 = r5.keyAt(r2)
            java.lang.Object r3 = r5.valueAt(r2)
            r4.put(r1, r3)
            int r2 = r2 + 1
            goto L27
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.putAll(androidx.collection.SimpleArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V putIfAbsent(K r2, V r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto Lf
            java.lang.Object r0 = r1.put(r2, r3)
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.putIfAbsent(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V remove(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L10
            java.lang.Object r2 = r1.removeAt(r2)
            return r2
        L10:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.remove(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean remove(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L1e
            java.lang.Object r0 = r1.valueAt(r2)
            if (r3 == r0) goto L19
            if (r3 == 0) goto L1e
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L1e
        L19:
            r1.removeAt(r2)
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.remove(java.lang.Object, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V removeAt(int r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r10.mArray
            int r1 = r11 << 1
            int r2 = r1 + 1
            r2 = r0[r2]
            int r3 = r10.mSize
            r4 = 0
            r5 = 1
            if (r3 > r5) goto L21
            int[] r11 = r10.mHashes
            freeArrays(r11, r0, r3)
            int[] r11 = androidx.collection.ContainerHelpers.EMPTY_INTS
            r10.mHashes = r11
            java.lang.Object[] r11 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS
            r10.mArray = r11
            goto L7e
        L21:
            int r6 = r3 + (-1)
            int[] r7 = r10.mHashes
            int r8 = r7.length
            r9 = 8
            if (r8 <= r9) goto L63
            int r8 = r7.length
            int r8 = r8 / 3
            if (r3 >= r8) goto L63
            if (r3 <= r9) goto L35
            int r8 = r3 >> 1
            int r9 = r3 + r8
        L35:
            r10.allocArrays(r9)
            int r8 = r10.mSize
            if (r3 != r8) goto L5d
            if (r11 <= 0) goto L48
            int[] r8 = r10.mHashes
            java.lang.System.arraycopy(r7, r4, r8, r4, r11)
            java.lang.Object[] r8 = r10.mArray
            java.lang.System.arraycopy(r0, r4, r8, r4, r1)
        L48:
            if (r11 >= r6) goto L7d
            int r4 = r11 + 1
            int[] r8 = r10.mHashes
            int r9 = r6 - r11
            java.lang.System.arraycopy(r7, r4, r8, r11, r9)
            int r11 = r4 << 1
            java.lang.Object[] r4 = r10.mArray
            int r5 = r9 << 1
            java.lang.System.arraycopy(r0, r11, r4, r1, r5)
            goto L7d
        L5d:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
        L63:
            if (r11 >= r6) goto L73
            int r0 = r11 + 1
            int r4 = r6 - r11
            java.lang.System.arraycopy(r7, r0, r7, r11, r4)
            java.lang.Object[] r11 = r10.mArray
            int r0 = r0 << r5
            int r4 = r4 << r5
            java.lang.System.arraycopy(r11, r0, r11, r1, r4)
        L73:
            java.lang.Object[] r11 = r10.mArray
            int r0 = r6 << 1
            r1 = 0
            r11[r0] = r1
            int r0 = r0 + r5
            r11[r0] = r1
        L7d:
            r4 = r6
        L7e:
            int r11 = r10.mSize
            if (r3 != r11) goto L85
            r10.mSize = r4
            return r2
        L85:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.removeAt(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V replace(K r2, V r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L10
            java.lang.Object r2 = r1.setValueAt(r2, r3)
            return r2
        L10:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.replace(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean replace(K r2, V r3, V r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L1e
            java.lang.Object r0 = r1.valueAt(r2)
            if (r0 == r3) goto L19
            if (r3 == 0) goto L1e
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L1e
        L19:
            r1.setValueAt(r2, r4)
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.replace(java.lang.Object, java.lang.Object, java.lang.Object):boolean");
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
            int r0 = r1.mSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r6 != r7) goto L9
            return r0
        L9:
            boolean r1 = r7 instanceof androidx.collection.SimpleArrayMap
            r2 = 0
            if (r1 == 0) goto L43
            androidx.collection.SimpleArrayMap r7 = (androidx.collection.SimpleArrayMap) r7
            int r1 = r6.size()
            int r3 = r7.size()
            if (r1 == r3) goto L1b
            return r2
        L1b:
            r1 = r2
        L1c:
            int r3 = r6.mSize     // Catch: java.lang.Throwable -> L42
            if (r1 >= r3) goto L41
            java.lang.Object r3 = r6.keyAt(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r4 = r6.valueAt(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r5 = r7.get(r3)     // Catch: java.lang.Throwable -> L42
            if (r4 != 0) goto L37
            if (r5 != 0) goto L36
            boolean r3 = r7.containsKey(r3)     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L3e
        L36:
            return r2
        L37:
            boolean r3 = r4.equals(r5)     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L3e
            return r2
        L3e:
            int r1 = r1 + 1
            goto L1c
        L41:
            return r0
        L42:
            return r2
        L43:
            boolean r1 = r7 instanceof java.util.Map
            if (r1 == 0) goto L7b
            java.util.Map r7 = (java.util.Map) r7
            int r1 = r6.size()
            int r3 = r7.size()
            if (r1 == r3) goto L54
            return r2
        L54:
            r1 = r2
        L55:
            int r3 = r6.mSize     // Catch: java.lang.Throwable -> L7b
            if (r1 >= r3) goto L7a
            java.lang.Object r3 = r6.keyAt(r1)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r4 = r6.valueAt(r1)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r5 = r7.get(r3)     // Catch: java.lang.Throwable -> L7b
            if (r4 != 0) goto L70
            if (r5 != 0) goto L6f
            boolean r3 = r7.containsKey(r3)     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L77
        L6f:
            return r2
        L70:
            boolean r3 = r4.equals(r5)     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L77
            return r2
        L77:
            int r1 = r1 + 1
            goto L55
        L7a:
            return r0
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r9.mHashes
            java.lang.Object[] r1 = r9.mArray
            int r2 = r9.mSize
            r3 = 0
            r4 = 1
            r5 = r3
            r6 = r5
        Lf:
            if (r5 >= r2) goto L24
            r7 = r1[r4]
            r8 = r0[r5]
            if (r7 != 0) goto L19
            r7 = r3
            goto L1d
        L19:
            int r7 = r7.hashCode()
        L1d:
            r7 = r7 ^ r8
            int r6 = r6 + r7
            int r5 = r5 + 1
            int r4 = r4 + 2
            goto Lf
        L24:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.hashCode():int");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Le
            java.lang.String r0 = "{}"
            return r0
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r4.mSize
            int r1 = r1 * 28
            r0.<init>(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            r1 = 0
        L1d:
            int r2 = r4.mSize
            if (r1 >= r2) goto L4c
            if (r1 <= 0) goto L28
            java.lang.String r2 = ", "
            r0.append(r2)
        L28:
            java.lang.Object r2 = r4.keyAt(r1)
            java.lang.String r3 = "(this Map)"
            if (r2 == r4) goto L34
            r0.append(r2)
            goto L37
        L34:
            r0.append(r3)
        L37:
            r2 = 61
            r0.append(r2)
            java.lang.Object r2 = r4.valueAt(r1)
            if (r2 == r4) goto L46
            r0.append(r2)
            goto L49
        L46:
            r0.append(r3)
        L49:
            int r1 = r1 + 1
            goto L1d
        L4c:
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SimpleArrayMap.toString():java.lang.String");
    }
}
