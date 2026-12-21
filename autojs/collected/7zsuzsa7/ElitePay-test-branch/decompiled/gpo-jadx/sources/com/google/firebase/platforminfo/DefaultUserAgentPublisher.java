package com.google.firebase.platforminfo;

/* JADX INFO: loaded from: classes.dex */
public class DefaultUserAgentPublisher implements UserAgentPublisher {
    private final GlobalLibraryVersionRegistrar gamesSDKRegistrar;
    private final String javaSDKVersionUserAgent;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DefaultUserAgentPublisher(java.util.Set<com.google.firebase.platforminfo.LibraryVersion> r2, com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r2 = toUserAgent(r2)
            r1.javaSDKVersionUserAgent = r2
            r1.gamesSDKRegistrar = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.DefaultUserAgentPublisher.<init>(java.util.Set, com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public java.lang.String getUserAgent() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r0 = r2.gamesSDKRegistrar
            java.util.Set r0 = r0.getRegisteredVersions()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            java.lang.String r0 = r2.javaSDKVersionUserAgent
            return r0
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.javaSDKVersionUserAgent
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 32
            java.lang.StringBuilder r0 = r0.append(r1)
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r1 = r2.gamesSDKRegistrar
            java.util.Set r1 = r1.getRegisteredVersions()
            java.lang.String r1 = toUserAgent(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.DefaultUserAgentPublisher.getUserAgent():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String toUserAgent(java.util.Set<com.google.firebase.platforminfo.LibraryVersion> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        Le:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r4.next()
            com.google.firebase.platforminfo.LibraryVersion r1 = (com.google.firebase.platforminfo.LibraryVersion) r1
            java.lang.String r2 = r1.getLibraryName()
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 47
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r1 = r1.getVersion()
            r2.append(r1)
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Le
            r1 = 32
            r0.append(r1)
            goto Le
        L3b:
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.DefaultUserAgentPublisher.toUserAgent(java.util.Set):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.components.Component<com.google.firebase.platforminfo.UserAgentPublisher> component() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.firebase.platforminfo.UserAgentPublisher> r0 = com.google.firebase.platforminfo.UserAgentPublisher.class
            com.google.firebase.components.Component$Builder r0 = com.google.firebase.components.Component.builder(r0)
            java.lang.Class<com.google.firebase.platforminfo.LibraryVersion> r1 = com.google.firebase.platforminfo.LibraryVersion.class
            com.google.firebase.components.Dependency r1 = com.google.firebase.components.Dependency.setOf(r1)
            com.google.firebase.components.Component$Builder r0 = r0.add(r1)
            com.google.firebase.platforminfo.DefaultUserAgentPublisher$$ExternalSyntheticLambda0 r1 = new com.google.firebase.platforminfo.DefaultUserAgentPublisher$$ExternalSyntheticLambda0
            r1.<init>()
            com.google.firebase.components.Component$Builder r0 = r0.factory(r1)
            com.google.firebase.components.Component r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.DefaultUserAgentPublisher.component():com.google.firebase.components.Component");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.platforminfo.UserAgentPublisher lambda$component$0(com.google.firebase.components.ComponentContainer r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.platforminfo.DefaultUserAgentPublisher r0 = new com.google.firebase.platforminfo.DefaultUserAgentPublisher
            java.lang.Class<com.google.firebase.platforminfo.LibraryVersion> r1 = com.google.firebase.platforminfo.LibraryVersion.class
            java.util.Set r2 = r2.setOf(r1)
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r1 = com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.getInstance()
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.DefaultUserAgentPublisher.lambda$component$0(com.google.firebase.components.ComponentContainer):com.google.firebase.platforminfo.UserAgentPublisher");
    }
}
