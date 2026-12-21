package com.bumptech.glide.util.pool;

import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes.dex */
public final class FactoryPools {
    private static final int DEFAULT_POOL_SIZE = 20;
    private static final Resetter<Object> EMPTY_RESETTER;
    private static final String TAG = "FactoryPools";

    public interface Factory<T> {
        T create();
    }

    public interface Poolable {
        StateVerifier getVerifier();
    }

    public interface Resetter<T> {
        void reset(T t);
    }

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
            com.bumptech.glide.util.pool.FactoryPools$1 r0 = new com.bumptech.glide.util.pool.FactoryPools$1
            r0.<init>()
            com.bumptech.glide.util.pool.FactoryPools.EMPTY_RESETTER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FactoryPools() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T extends com.bumptech.glide.util.pool.FactoryPools.Poolable> androidx.core.util.Pools.Pool<T> simple(int r1, com.bumptech.glide.util.pool.FactoryPools.Factory<T> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.Pools$SimplePool r0 = new androidx.core.util.Pools$SimplePool
            r0.<init>(r1)
            androidx.core.util.Pools$Pool r1 = build(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.simple(int, com.bumptech.glide.util.pool.FactoryPools$Factory):androidx.core.util.Pools$Pool");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T extends com.bumptech.glide.util.pool.FactoryPools.Poolable> androidx.core.util.Pools.Pool<T> threadSafe(int r1, com.bumptech.glide.util.pool.FactoryPools.Factory<T> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
            r0.<init>(r1)
            androidx.core.util.Pools$Pool r1 = build(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.threadSafe(int, com.bumptech.glide.util.pool.FactoryPools$Factory):androidx.core.util.Pools$Pool");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> androidx.core.util.Pools.Pool<java.util.List<T>> threadSafeList() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 20
            androidx.core.util.Pools$Pool r0 = threadSafeList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.threadSafeList():androidx.core.util.Pools$Pool");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> androidx.core.util.Pools.Pool<java.util.List<T>> threadSafeList(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
            r0.<init>(r2)
            com.bumptech.glide.util.pool.FactoryPools$2 r2 = new com.bumptech.glide.util.pool.FactoryPools$2
            r2.<init>()
            com.bumptech.glide.util.pool.FactoryPools$3 r1 = new com.bumptech.glide.util.pool.FactoryPools$3
            r1.<init>()
            androidx.core.util.Pools$Pool r2 = build(r0, r2, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.threadSafeList(int):androidx.core.util.Pools$Pool");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T extends com.bumptech.glide.util.pool.FactoryPools.Poolable> androidx.core.util.Pools.Pool<T> build(androidx.core.util.Pools.Pool<T> r1, com.bumptech.glide.util.pool.FactoryPools.Factory<T> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.pool.FactoryPools$Resetter r0 = emptyResetter()
            androidx.core.util.Pools$Pool r1 = build(r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.build(androidx.core.util.Pools$Pool, com.bumptech.glide.util.pool.FactoryPools$Factory):androidx.core.util.Pools$Pool");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> androidx.core.util.Pools.Pool<T> build(androidx.core.util.Pools.Pool<T> r1, com.bumptech.glide.util.pool.FactoryPools.Factory<T> r2, com.bumptech.glide.util.pool.FactoryPools.Resetter<T> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.pool.FactoryPools$FactoryPool r0 = new com.bumptech.glide.util.pool.FactoryPools$FactoryPool
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.build(androidx.core.util.Pools$Pool, com.bumptech.glide.util.pool.FactoryPools$Factory, com.bumptech.glide.util.pool.FactoryPools$Resetter):androidx.core.util.Pools$Pool");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> com.bumptech.glide.util.pool.FactoryPools.Resetter<T> emptyResetter() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.pool.FactoryPools$Resetter<java.lang.Object> r0 = com.bumptech.glide.util.pool.FactoryPools.EMPTY_RESETTER
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.emptyResetter():com.bumptech.glide.util.pool.FactoryPools$Resetter");
    }

    private static final class FactoryPool<T> implements Pools.Pool<T> {
        private final Factory<T> factory;
        private final Pools.Pool<T> pool;
        private final Resetter<T> resetter;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FactoryPool(androidx.core.util.Pools.Pool<T> r2, com.bumptech.glide.util.pool.FactoryPools.Factory<T> r3, com.bumptech.glide.util.pool.FactoryPools.Resetter<T> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.pool = r2
                r1.factory = r3
                r1.resetter = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.FactoryPool.<init>(androidx.core.util.Pools$Pool, com.bumptech.glide.util.pool.FactoryPools$Factory, com.bumptech.glide.util.pool.FactoryPools$Resetter):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.util.Pools.Pool
        public T acquire() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.util.Pools$Pool<T> r0 = r4.pool
                java.lang.Object r0 = r0.acquire()
                if (r0 != 0) goto L32
                com.bumptech.glide.util.pool.FactoryPools$Factory<T> r0 = r4.factory
                java.lang.Object r0 = r0.create()
                r1 = 2
                java.lang.String r2 = "FactoryPools"
                boolean r1 = android.util.Log.isLoggable(r2, r1)
                if (r1 == 0) goto L32
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "Created new "
                r1.<init>(r3)
                java.lang.Class r3 = r0.getClass()
                java.lang.StringBuilder r1 = r1.append(r3)
                java.lang.String r1 = r1.toString()
                android.util.Log.v(r2, r1)
            L32:
                boolean r1 = r0 instanceof com.bumptech.glide.util.pool.FactoryPools.Poolable
                if (r1 == 0) goto L41
                r1 = r0
                com.bumptech.glide.util.pool.FactoryPools$Poolable r1 = (com.bumptech.glide.util.pool.FactoryPools.Poolable) r1
                com.bumptech.glide.util.pool.StateVerifier r1 = r1.getVerifier()
                r2 = 0
                r1.setRecycled(r2)
            L41:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.FactoryPool.acquire():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.util.Pools.Pool
        public boolean release(T r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3 instanceof com.bumptech.glide.util.pool.FactoryPools.Poolable
                if (r0 == 0) goto L14
                r0 = r3
                com.bumptech.glide.util.pool.FactoryPools$Poolable r0 = (com.bumptech.glide.util.pool.FactoryPools.Poolable) r0
                com.bumptech.glide.util.pool.StateVerifier r0 = r0.getVerifier()
                r1 = 1
                r0.setRecycled(r1)
            L14:
                com.bumptech.glide.util.pool.FactoryPools$Resetter<T> r0 = r2.resetter
                r0.reset(r3)
                androidx.core.util.Pools$Pool<T> r0 = r2.pool
                boolean r3 = r0.release(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.pool.FactoryPools.FactoryPool.release(java.lang.Object):boolean");
        }
    }
}
