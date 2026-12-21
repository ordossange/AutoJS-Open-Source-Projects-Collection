package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.EngineResource;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ActiveResources {
    final Map<Key, ResourceWeakReference> activeEngineResources;
    private volatile DequeuedResourceCallback cb;
    private final boolean isActiveResourceRetentionAllowed;
    private volatile boolean isShutdown;
    private EngineResource.ResourceListener listener;
    private final Executor monitorClearedResourcesExecutor;
    private final ReferenceQueue<EngineResource<?>> resourceReferenceQueue;

    interface DequeuedResourceCallback {
        void onResourceDequeued();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ActiveResources(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.ActiveResources$1 r0 = new com.bumptech.glide.load.engine.ActiveResources$1
            r0.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.<init>(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ActiveResources(boolean r2, java.util.concurrent.Executor r3) {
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
            r1.activeEngineResources = r0
            java.lang.ref.ReferenceQueue r0 = new java.lang.ref.ReferenceQueue
            r0.<init>()
            r1.resourceReferenceQueue = r0
            r1.isActiveResourceRetentionAllowed = r2
            r1.monitorClearedResourcesExecutor = r3
            com.bumptech.glide.load.engine.ActiveResources$2 r2 = new com.bumptech.glide.load.engine.ActiveResources$2
            r2.<init>(r1)
            r3.execute(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.<init>(boolean, java.util.concurrent.Executor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setListener(com.bumptech.glide.load.engine.EngineResource.ResourceListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lf
            r1.listener = r2     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            return
        Lc:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0     // Catch: java.lang.Throwable -> Lf
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.setListener(com.bumptech.glide.load.engine.EngineResource$ResourceListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void activate(com.bumptech.glide.load.Key r4, com.bumptech.glide.load.engine.EngineResource<?> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference r0 = new com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference     // Catch: java.lang.Throwable -> L1e
            java.lang.ref.ReferenceQueue<com.bumptech.glide.load.engine.EngineResource<?>> r1 = r3.resourceReferenceQueue     // Catch: java.lang.Throwable -> L1e
            boolean r2 = r3.isActiveResourceRetentionAllowed     // Catch: java.lang.Throwable -> L1e
            r0.<init>(r4, r5, r1, r2)     // Catch: java.lang.Throwable -> L1e
            java.util.Map<com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference> r5 = r3.activeEngineResources     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r4 = r5.put(r4, r0)     // Catch: java.lang.Throwable -> L1e
            com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference r4 = (com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference) r4     // Catch: java.lang.Throwable -> L1e
            if (r4 == 0) goto L1c
            r4.reset()     // Catch: java.lang.Throwable -> L1e
        L1c:
            monitor-exit(r3)
            return
        L1e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.activate(com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineResource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void deactivate(com.bumptech.glide.load.Key r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.Map<com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference> r0 = r1.activeEngineResources     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference r2 = (com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference) r2     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L13
            r2.reset()     // Catch: java.lang.Throwable -> L15
        L13:
            monitor-exit(r1)
            return
        L15:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.deactivate(com.bumptech.glide.load.Key):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized com.bumptech.glide.load.engine.EngineResource<?> get(com.bumptech.glide.load.Key r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.Map<com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference> r0 = r1.activeEngineResources     // Catch: java.lang.Throwable -> L20
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L20
            com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference r2 = (com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference) r2     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L13
            monitor-exit(r1)
            r2 = 0
            return r2
        L13:
            java.lang.Object r0 = r2.get()     // Catch: java.lang.Throwable -> L20
            com.bumptech.glide.load.engine.EngineResource r0 = (com.bumptech.glide.load.engine.EngineResource) r0     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L1e
            r1.cleanupActiveReference(r2)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r1)
            return r0
        L20:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.get(com.bumptech.glide.load.Key):com.bumptech.glide.load.engine.EngineResource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void cleanupActiveReference(com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.EngineResource$ResourceListener r0 = r5.listener
            monitor-enter(r0)
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L39
            java.util.Map<com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference> r1 = r5.activeEngineResources     // Catch: java.lang.Throwable -> L36
            com.bumptech.glide.load.Key r2 = r6.key     // Catch: java.lang.Throwable -> L36
            r1.remove(r2)     // Catch: java.lang.Throwable -> L36
            boolean r1 = r6.isCacheable     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L33
            com.bumptech.glide.load.engine.Resource<?> r1 = r6.resource     // Catch: java.lang.Throwable -> L36
            if (r1 != 0) goto L19
            goto L33
        L19:
            com.bumptech.glide.load.engine.EngineResource r1 = new com.bumptech.glide.load.engine.EngineResource     // Catch: java.lang.Throwable -> L36
            com.bumptech.glide.load.engine.Resource<?> r2 = r6.resource     // Catch: java.lang.Throwable -> L36
            r3 = 1
            r4 = 0
            r1.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L36
            com.bumptech.glide.load.Key r2 = r6.key     // Catch: java.lang.Throwable -> L36
            com.bumptech.glide.load.engine.EngineResource$ResourceListener r3 = r5.listener     // Catch: java.lang.Throwable -> L36
            r1.setResourceListener(r2, r3)     // Catch: java.lang.Throwable -> L36
            com.bumptech.glide.load.engine.EngineResource$ResourceListener r2 = r5.listener     // Catch: java.lang.Throwable -> L36
            com.bumptech.glide.load.Key r6 = r6.key     // Catch: java.lang.Throwable -> L36
            r2.onResourceReleased(r6, r1)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L39
            return
        L33:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L39
            return
        L36:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L36
            throw r6     // Catch: java.lang.Throwable -> L39
        L39:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L39
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.cleanupActiveReference(com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void cleanReferenceQueue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isShutdown
            if (r0 != 0) goto L24
            java.lang.ref.ReferenceQueue<com.bumptech.glide.load.engine.EngineResource<?>> r0 = r1.resourceReferenceQueue     // Catch: java.lang.InterruptedException -> L1c
            java.lang.ref.Reference r0 = r0.remove()     // Catch: java.lang.InterruptedException -> L1c
            com.bumptech.glide.load.engine.ActiveResources$ResourceWeakReference r0 = (com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference) r0     // Catch: java.lang.InterruptedException -> L1c
            r1.cleanupActiveReference(r0)     // Catch: java.lang.InterruptedException -> L1c
            com.bumptech.glide.load.engine.ActiveResources$DequeuedResourceCallback r0 = r1.cb     // Catch: java.lang.InterruptedException -> L1c
            if (r0 == 0) goto L5
            r0.onResourceDequeued()     // Catch: java.lang.InterruptedException -> L1c
            goto L5
        L1c:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L5
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.cleanReferenceQueue():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setDequeuedResourceCallback(com.bumptech.glide.load.engine.ActiveResources.DequeuedResourceCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cb = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.setDequeuedResourceCallback(com.bumptech.glide.load.engine.ActiveResources$DequeuedResourceCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void shutdown() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.isShutdown = r0
            java.util.concurrent.Executor r0 = r2.monitorClearedResourcesExecutor
            boolean r1 = r0 instanceof java.util.concurrent.ExecutorService
            if (r1 == 0) goto L13
            java.util.concurrent.ExecutorService r0 = (java.util.concurrent.ExecutorService) r0
            com.bumptech.glide.util.Executors.shutdownAndAwaitTermination(r0)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.shutdown():void");
    }

    static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {
        final boolean isCacheable;
        final Key key;
        Resource<?> resource;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ResourceWeakReference(com.bumptech.glide.load.Key r2, com.bumptech.glide.load.engine.EngineResource<?> r3, java.lang.ref.ReferenceQueue<? super com.bumptech.glide.load.engine.EngineResource<?>> r4, boolean r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r3, r4)
                java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2)
                com.bumptech.glide.load.Key r2 = (com.bumptech.glide.load.Key) r2
                r1.key = r2
                boolean r2 = r3.isCacheable()
                if (r2 == 0) goto L23
                if (r5 == 0) goto L23
                com.bumptech.glide.load.engine.Resource r2 = r3.getResource()
                java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2)
                com.bumptech.glide.load.engine.Resource r2 = (com.bumptech.glide.load.engine.Resource) r2
                goto L24
            L23:
                r2 = 0
            L24:
                r1.resource = r2
                boolean r2 = r3.isCacheable()
                r1.isCacheable = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference.<init>(com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineResource, java.lang.ref.ReferenceQueue, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void reset() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.resource = r0
                r1.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ActiveResources.ResourceWeakReference.reset():void");
        }
    }
}
