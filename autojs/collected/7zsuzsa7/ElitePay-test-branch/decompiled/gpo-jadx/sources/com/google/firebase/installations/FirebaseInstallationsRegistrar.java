package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FirebaseInstallationsRegistrar() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.FirebaseInstallationsRegistrar.<init>():void");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            com.google.firebase.components.Component[] r0 = new com.google.firebase.components.Component[r0]
            java.lang.Class<com.google.firebase.installations.FirebaseInstallationsApi> r1 = com.google.firebase.installations.FirebaseInstallationsApi.class
            com.google.firebase.components.Component$Builder r1 = com.google.firebase.components.Component.builder(r1)
            java.lang.String r2 = "fire-installations"
            com.google.firebase.components.Component$Builder r1 = r1.name(r2)
            java.lang.Class<com.google.firebase.FirebaseApp> r3 = com.google.firebase.FirebaseApp.class
            com.google.firebase.components.Dependency r3 = com.google.firebase.components.Dependency.required(r3)
            com.google.firebase.components.Component$Builder r1 = r1.add(r3)
            java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatController> r3 = com.google.firebase.heartbeatinfo.HeartBeatController.class
            com.google.firebase.components.Dependency r3 = com.google.firebase.components.Dependency.optionalProvider(r3)
            com.google.firebase.components.Component$Builder r1 = r1.add(r3)
            com.google.firebase.installations.FirebaseInstallationsRegistrar$$ExternalSyntheticLambda0 r3 = new com.google.firebase.installations.FirebaseInstallationsRegistrar$$ExternalSyntheticLambda0
            r3.<init>()
            com.google.firebase.components.Component$Builder r1 = r1.factory(r3)
            com.google.firebase.components.Component r1 = r1.build()
            r3 = 0
            r0[r3] = r1
            r1 = 1
            com.google.firebase.components.Component r3 = com.google.firebase.heartbeatinfo.HeartBeatConsumerComponent.create()
            r0[r1] = r3
            java.lang.String r1 = "17.1.0"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r2, r1)
            r2 = 2
            r0[r2] = r1
            java.util.List r0 = java.util.Arrays.asList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.FirebaseInstallationsRegistrar.getComponents():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.installations.FirebaseInstallationsApi lambda$getComponents$0(com.google.firebase.components.ComponentContainer r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.installations.FirebaseInstallations r0 = new com.google.firebase.installations.FirebaseInstallations
            java.lang.Class<com.google.firebase.FirebaseApp> r1 = com.google.firebase.FirebaseApp.class
            java.lang.Object r1 = r3.get(r1)
            com.google.firebase.FirebaseApp r1 = (com.google.firebase.FirebaseApp) r1
            java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatController> r2 = com.google.firebase.heartbeatinfo.HeartBeatController.class
            com.google.firebase.inject.Provider r3 = r3.getProvider(r2)
            r0.<init>(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.FirebaseInstallationsRegistrar.lambda$getComponents$0(com.google.firebase.components.ComponentContainer):com.google.firebase.installations.FirebaseInstallationsApi");
    }
}
