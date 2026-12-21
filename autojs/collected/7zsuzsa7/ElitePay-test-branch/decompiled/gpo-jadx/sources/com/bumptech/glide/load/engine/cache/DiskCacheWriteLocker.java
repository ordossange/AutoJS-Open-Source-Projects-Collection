package com.bumptech.glide.load.engine.cache;

import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
final class DiskCacheWriteLocker {
    private final Map<String, WriteLock> locks;
    private final WriteLockPool writeLockPool;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DiskCacheWriteLocker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.locks = r0
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLockPool r0 = new com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLockPool
            r0.<init>()
            r1.writeLockPool = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void acquire(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            java.util.Map<java.lang.String, com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r0 = r2.locks     // Catch: java.lang.Throwable -> L28
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L28
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock r0 = (com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock) r0     // Catch: java.lang.Throwable -> L28
            if (r0 != 0) goto L1b
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLockPool r0 = r2.writeLockPool     // Catch: java.lang.Throwable -> L28
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock r0 = r0.obtain()     // Catch: java.lang.Throwable -> L28
            java.util.Map<java.lang.String, com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r1 = r2.locks     // Catch: java.lang.Throwable -> L28
            r1.put(r3, r0)     // Catch: java.lang.Throwable -> L28
        L1b:
            int r3 = r0.interestedThreads     // Catch: java.lang.Throwable -> L28
            int r3 = r3 + 1
            r0.interestedThreads = r3     // Catch: java.lang.Throwable -> L28
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            java.util.concurrent.locks.Lock r3 = r0.lock
            r3.lock()
            return
        L28:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.acquire(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void release(java.lang.String r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Removed the wrong lock, expected to remove: "
            java.lang.String r1 = "Cannot release a lock that is not held, safeKey: "
            monitor-enter(r5)
            java.util.Map<java.lang.String, com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r2 = r5.locks     // Catch: java.lang.Throwable -> L85
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Throwable -> L85
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2)     // Catch: java.lang.Throwable -> L85
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock r2 = (com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock) r2     // Catch: java.lang.Throwable -> L85
            int r3 = r2.interestedThreads     // Catch: java.lang.Throwable -> L85
            r4 = 1
            if (r3 < r4) goto L66
            int r1 = r2.interestedThreads     // Catch: java.lang.Throwable -> L85
            int r1 = r1 - r4
            r2.interestedThreads = r1     // Catch: java.lang.Throwable -> L85
            int r1 = r2.interestedThreads     // Catch: java.lang.Throwable -> L85
            if (r1 != 0) goto L5f
            java.util.Map<java.lang.String, com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r1 = r5.locks     // Catch: java.lang.Throwable -> L85
            java.lang.Object r1 = r1.remove(r6)     // Catch: java.lang.Throwable -> L85
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock r1 = (com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock) r1     // Catch: java.lang.Throwable -> L85
            boolean r3 = r1.equals(r2)     // Catch: java.lang.Throwable -> L85
            if (r3 == 0) goto L38
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLockPool r6 = r5.writeLockPool     // Catch: java.lang.Throwable -> L85
            r6.offer(r1)     // Catch: java.lang.Throwable -> L85
            goto L5f
        L38:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L85
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r0 = r4.append(r2)     // Catch: java.lang.Throwable -> L85
            java.lang.String r2 = ", but actually removed: "
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L85
            java.lang.String r1 = ", safeKey: "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r6 = r0.append(r6)     // Catch: java.lang.Throwable -> L85
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L85
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L85
            throw r3     // Catch: java.lang.Throwable -> L85
        L5f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L85
            java.util.concurrent.locks.Lock r6 = r2.lock
            r6.unlock()
            return
        L66:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L85
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r6 = r3.append(r6)     // Catch: java.lang.Throwable -> L85
            java.lang.String r1 = ", interestedThreads: "
            java.lang.StringBuilder r6 = r6.append(r1)     // Catch: java.lang.Throwable -> L85
            int r1 = r2.interestedThreads     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r6 = r6.append(r1)     // Catch: java.lang.Throwable -> L85
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L85
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L85
            throw r0     // Catch: java.lang.Throwable -> L85
        L85:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L85
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.release(java.lang.String):void");
    }

    private static class WriteLock {
        int interestedThreads;
        final Lock lock;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        WriteLock() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
                r0.<init>()
                r1.lock = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock.<init>():void");
        }
    }

    private static class WriteLockPool {
        private static final int MAX_POOL_SIZE = 10;
        private final Queue<WriteLock> pool;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        WriteLockPool() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.util.ArrayDeque r0 = new java.util.ArrayDeque
                r0.<init>()
                r1.pool = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLockPool.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock obtain() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Queue<com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r0 = r2.pool
                monitor-enter(r0)
                java.util.Queue<com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r1 = r2.pool     // Catch: java.lang.Throwable -> L19
                java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L19
                com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock r1 = (com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock) r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto L18
                com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock r1 = new com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock
                r1.<init>()
            L18:
                return r1
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLockPool.obtain():com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void offer(com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLock r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Queue<com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r0 = r3.pool
                monitor-enter(r0)
                java.util.Queue<com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r1 = r3.pool     // Catch: java.lang.Throwable -> L19
                int r1 = r1.size()     // Catch: java.lang.Throwable -> L19
                r2 = 10
                if (r1 >= r2) goto L17
                java.util.Queue<com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock> r1 = r3.pool     // Catch: java.lang.Throwable -> L19
                r1.offer(r4)     // Catch: java.lang.Throwable -> L19
            L17:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L19:
                r4 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.WriteLockPool.offer(com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker$WriteLock):void");
        }
    }
}
