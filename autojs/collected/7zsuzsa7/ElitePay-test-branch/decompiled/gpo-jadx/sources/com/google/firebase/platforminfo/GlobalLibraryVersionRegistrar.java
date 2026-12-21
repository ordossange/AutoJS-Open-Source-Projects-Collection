package com.google.firebase.platforminfo;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class GlobalLibraryVersionRegistrar {
    private static volatile GlobalLibraryVersionRegistrar INSTANCE;
    private final Set<LibraryVersion> infos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GlobalLibraryVersionRegistrar() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.infos = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void registerVersion(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<com.google.firebase.platforminfo.LibraryVersion> r0 = r2.infos
            monitor-enter(r0)
            java.util.Set<com.google.firebase.platforminfo.LibraryVersion> r1 = r2.infos     // Catch: java.lang.Throwable -> L13
            com.google.firebase.platforminfo.LibraryVersion r3 = com.google.firebase.platforminfo.LibraryVersion.create(r3, r4)     // Catch: java.lang.Throwable -> L13
            r1.add(r3)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.registerVersion(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Set<com.google.firebase.platforminfo.LibraryVersion> getRegisteredVersions() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<com.google.firebase.platforminfo.LibraryVersion> r0 = r2.infos
            monitor-enter(r0)
            java.util.Set<com.google.firebase.platforminfo.LibraryVersion> r1 = r2.infos     // Catch: java.lang.Throwable -> L10
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r1)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.getRegisteredVersions():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r0 = com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.INSTANCE
            if (r0 != 0) goto L1c
            java.lang.Class<com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar> r1 = com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.class
            monitor-enter(r1)
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r0 = com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.INSTANCE     // Catch: java.lang.Throwable -> L19
            if (r0 != 0) goto L17
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar r0 = new com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar     // Catch: java.lang.Throwable -> L19
            r0.<init>()     // Catch: java.lang.Throwable -> L19
            com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.INSTANCE = r0     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r0
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.getInstance():com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar");
    }
}
