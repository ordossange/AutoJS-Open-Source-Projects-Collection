package com.google.firebase.database;

import com.google.firebase.components.ComponentRegistrar;

/* JADX INFO: loaded from: classes.dex */
public class DatabaseRegistrar implements ComponentRegistrar {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DatabaseRegistrar() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.DatabaseRegistrar.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.ComponentRegistrar
    public java.util.List<com.google.firebase.components.Component<?>> getComponents() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            com.google.firebase.components.Component[] r0 = new com.google.firebase.components.Component[r0]
            java.lang.Class<com.google.firebase.database.FirebaseDatabaseComponent> r1 = com.google.firebase.database.FirebaseDatabaseComponent.class
            com.google.firebase.components.Component$Builder r1 = com.google.firebase.components.Component.builder(r1)
            java.lang.Class<com.google.firebase.FirebaseApp> r2 = com.google.firebase.FirebaseApp.class
            com.google.firebase.components.Dependency r2 = com.google.firebase.components.Dependency.required(r2)
            com.google.firebase.components.Component$Builder r1 = r1.add(r2)
            java.lang.Class<com.google.firebase.auth.internal.InternalAuthProvider> r2 = com.google.firebase.auth.internal.InternalAuthProvider.class
            com.google.firebase.components.Dependency r2 = com.google.firebase.components.Dependency.deferred(r2)
            com.google.firebase.components.Component$Builder r1 = r1.add(r2)
            java.lang.Class<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r2 = com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider.class
            com.google.firebase.components.Dependency r2 = com.google.firebase.components.Dependency.deferred(r2)
            com.google.firebase.components.Component$Builder r1 = r1.add(r2)
            com.google.firebase.database.DatabaseRegistrar$$ExternalSyntheticLambda0 r2 = new com.google.firebase.database.DatabaseRegistrar$$ExternalSyntheticLambda0
            r2.<init>()
            com.google.firebase.components.Component$Builder r1 = r1.factory(r2)
            com.google.firebase.components.Component r1 = r1.build()
            r2 = 0
            r0[r2] = r1
            java.lang.String r1 = "fire-rtdb"
            java.lang.String r2 = "20.0.5"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r1, r2)
            r2 = 1
            r0[r2] = r1
            java.util.List r0 = java.util.Arrays.asList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.DatabaseRegistrar.getComponents():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.FirebaseDatabaseComponent lambda$getComponents$0(com.google.firebase.components.ComponentContainer r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.FirebaseDatabaseComponent r0 = new com.google.firebase.database.FirebaseDatabaseComponent
            java.lang.Class<com.google.firebase.FirebaseApp> r1 = com.google.firebase.FirebaseApp.class
            java.lang.Object r1 = r4.get(r1)
            com.google.firebase.FirebaseApp r1 = (com.google.firebase.FirebaseApp) r1
            java.lang.Class<com.google.firebase.auth.internal.InternalAuthProvider> r2 = com.google.firebase.auth.internal.InternalAuthProvider.class
            com.google.firebase.inject.Deferred r2 = r4.getDeferred(r2)
            java.lang.Class<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r3 = com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider.class
            com.google.firebase.inject.Deferred r4 = r4.getDeferred(r3)
            r0.<init>(r1, r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.DatabaseRegistrar.lambda$getComponents$0(com.google.firebase.components.ComponentContainer):com.google.firebase.database.FirebaseDatabaseComponent");
    }
}
