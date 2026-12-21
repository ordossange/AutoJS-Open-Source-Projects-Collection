package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
class OptionalProvider<T> implements Provider<T>, Deferred<T> {
    private static final Provider<Object> EMPTY_PROVIDER;
    private static final Deferred.DeferredHandler<Object> NOOP_HANDLER;
    private volatile Provider<T> delegate;
    private Deferred.DeferredHandler<T> handler;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$static$0(com.google.firebase.inject.Provider r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.lambda$static$0(com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Object lambda$static$1() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.lambda$static$1():java.lang.Object");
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
            com.google.firebase.components.OptionalProvider$$ExternalSyntheticLambda0 r0 = new com.google.firebase.components.OptionalProvider$$ExternalSyntheticLambda0
            r0.<init>()
            com.google.firebase.components.OptionalProvider.NOOP_HANDLER = r0
            com.google.firebase.components.OptionalProvider$$ExternalSyntheticLambda1 r0 = new com.google.firebase.components.OptionalProvider$$ExternalSyntheticLambda1
            r0.<init>()
            com.google.firebase.components.OptionalProvider.EMPTY_PROVIDER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private OptionalProvider(com.google.firebase.inject.Deferred.DeferredHandler<T> r2, com.google.firebase.inject.Provider<T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.handler = r2
            r1.delegate = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.<init>(com.google.firebase.inject.Deferred$DeferredHandler, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static <T> com.google.firebase.components.OptionalProvider<T> empty() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.components.OptionalProvider r0 = new com.google.firebase.components.OptionalProvider
            com.google.firebase.inject.Deferred$DeferredHandler<java.lang.Object> r1 = com.google.firebase.components.OptionalProvider.NOOP_HANDLER
            com.google.firebase.inject.Provider<java.lang.Object> r2 = com.google.firebase.components.OptionalProvider.EMPTY_PROVIDER
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.empty():com.google.firebase.components.OptionalProvider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static <T> com.google.firebase.components.OptionalProvider<T> of(com.google.firebase.inject.Provider<T> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.components.OptionalProvider r0 = new com.google.firebase.components.OptionalProvider
            r1 = 0
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.of(com.google.firebase.inject.Provider):com.google.firebase.components.OptionalProvider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.inject.Provider
    public T get() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.inject.Provider<T> r0 = r1.delegate
            java.lang.Object r0 = r0.get()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.get():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void set(com.google.firebase.inject.Provider<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.inject.Provider<T> r0 = r2.delegate
            com.google.firebase.inject.Provider<java.lang.Object> r1 = com.google.firebase.components.OptionalProvider.EMPTY_PROVIDER
            if (r0 != r1) goto L1b
            monitor-enter(r2)
            com.google.firebase.inject.Deferred$DeferredHandler<T> r0 = r2.handler     // Catch: java.lang.Throwable -> L18
            r1 = 0
            r2.handler = r1     // Catch: java.lang.Throwable -> L18
            r2.delegate = r3     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            r0.handle(r3)
            return
        L18:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r3
        L1b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "provide() can be called only once."
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.set(com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.inject.Deferred
    public void whenAvailable(com.google.firebase.inject.Deferred.DeferredHandler<T> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.inject.Provider<T> r0 = r3.delegate
            com.google.firebase.inject.Provider<java.lang.Object> r1 = com.google.firebase.components.OptionalProvider.EMPTY_PROVIDER
            if (r0 == r1) goto Lf
            r4.handle(r0)
            return
        Lf:
            monitor-enter(r3)
            com.google.firebase.inject.Provider<T> r0 = r3.delegate     // Catch: java.lang.Throwable -> L27
            if (r0 == r1) goto L16
            r1 = r0
            goto L20
        L16:
            com.google.firebase.inject.Deferred$DeferredHandler<T> r1 = r3.handler     // Catch: java.lang.Throwable -> L27
            com.google.firebase.components.OptionalProvider$$ExternalSyntheticLambda2 r2 = new com.google.firebase.components.OptionalProvider$$ExternalSyntheticLambda2     // Catch: java.lang.Throwable -> L27
            r2.<init>(r1, r4)     // Catch: java.lang.Throwable -> L27
            r3.handler = r2     // Catch: java.lang.Throwable -> L27
            r1 = 0
        L20:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L26
            r4.handle(r0)
        L26:
            return
        L27:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.whenAvailable(com.google.firebase.inject.Deferred$DeferredHandler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$whenAvailable$2(com.google.firebase.inject.Deferred.DeferredHandler r1, com.google.firebase.inject.Deferred.DeferredHandler r2, com.google.firebase.inject.Provider r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.handle(r3)
            r2.handle(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.OptionalProvider.lambda$whenAvailable$2(com.google.firebase.inject.Deferred$DeferredHandler, com.google.firebase.inject.Deferred$DeferredHandler, com.google.firebase.inject.Provider):void");
    }
}
