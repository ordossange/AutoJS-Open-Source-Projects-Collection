package com.google.firebase.database.core;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RepoManager {
    private static final RepoManager instance;
    private final Map<Context, Map<String, Repo>> repos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$000(com.google.firebase.database.core.RepoManager r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r1 = r1.repos
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.access$000(com.google.firebase.database.core.RepoManager):java.util.Map");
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
            com.google.firebase.database.core.RepoManager r0 = new com.google.firebase.database.core.RepoManager
            r0.<init>()
            com.google.firebase.database.core.RepoManager.instance = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.Repo getRepo(com.google.firebase.database.core.Context r1, com.google.firebase.database.core.RepoInfo r2) throws com.google.firebase.database.DatabaseException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager r0 = com.google.firebase.database.core.RepoManager.instance
            com.google.firebase.database.core.Repo r1 = r0.getLocalRepo(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.getRepo(com.google.firebase.database.core.Context, com.google.firebase.database.core.RepoInfo):com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.Repo createRepo(com.google.firebase.database.core.Context r1, com.google.firebase.database.core.RepoInfo r2, com.google.firebase.database.FirebaseDatabase r3) throws com.google.firebase.database.DatabaseException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager r0 = com.google.firebase.database.core.RepoManager.instance
            com.google.firebase.database.core.Repo r1 = r0.createLocalRepo(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.createRepo(com.google.firebase.database.core.Context, com.google.firebase.database.core.RepoInfo, com.google.firebase.database.FirebaseDatabase):com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void interrupt(com.google.firebase.database.core.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager r0 = com.google.firebase.database.core.RepoManager.instance
            r0.interruptInternal(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.interrupt(com.google.firebase.database.core.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void interrupt(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager$1 r0 = new com.google.firebase.database.core.RepoManager$1
            r0.<init>(r1)
            r1.scheduleNow(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.interrupt(com.google.firebase.database.core.Repo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void resume(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager$2 r0 = new com.google.firebase.database.core.RepoManager$2
            r0.<init>(r1)
            r1.scheduleNow(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.resume(com.google.firebase.database.core.Repo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void resume(com.google.firebase.database.core.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager r0 = com.google.firebase.database.core.RepoManager.instance
            r0.resumeInternal(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.resume(com.google.firebase.database.core.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RepoManager() {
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
            r1.repos = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void clear() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoManager r0 = com.google.firebase.database.core.RepoManager.instance
            r0.clearRepos()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void clearRepos() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r0 = r2.repos
            monitor-enter(r0)
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r1 = r2.repos     // Catch: java.lang.Throwable -> Lf
            r1.clear()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.clearRepos():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.Repo getLocalRepo(com.google.firebase.database.core.Context r5, com.google.firebase.database.core.RepoInfo r6) throws com.google.firebase.database.DatabaseException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.freeze()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "https://"
            r0.<init>(r1)
            java.lang.String r1 = r6.host
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "/"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = r6.namespace
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r1 = r4.repos
            monitor-enter(r1)
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r2 = r4.repos     // Catch: java.lang.Throwable -> L58
            boolean r2 = r2.containsKey(r5)     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L3e
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r2 = r4.repos     // Catch: java.lang.Throwable -> L58
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L58
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L58
            boolean r2 = r2.containsKey(r0)     // Catch: java.lang.Throwable -> L58
            if (r2 != 0) goto L48
        L3e:
            com.google.firebase.FirebaseApp r2 = com.google.firebase.FirebaseApp.getInstance()     // Catch: java.lang.Throwable -> L58
            r3 = r5
            com.google.firebase.database.core.DatabaseConfig r3 = (com.google.firebase.database.core.DatabaseConfig) r3     // Catch: java.lang.Throwable -> L58
            com.google.firebase.database.InternalHelpers.createDatabaseForTests(r2, r6, r3)     // Catch: java.lang.Throwable -> L58
        L48:
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r6 = r4.repos     // Catch: java.lang.Throwable -> L58
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Throwable -> L58
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L58
            java.lang.Object r5 = r5.get(r0)     // Catch: java.lang.Throwable -> L58
            com.google.firebase.database.core.Repo r5 = (com.google.firebase.database.core.Repo) r5     // Catch: java.lang.Throwable -> L58
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return r5
        L58:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.getLocalRepo(com.google.firebase.database.core.Context, com.google.firebase.database.core.RepoInfo):com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.Repo createLocalRepo(com.google.firebase.database.core.Context r5, com.google.firebase.database.core.RepoInfo r6, com.google.firebase.database.FirebaseDatabase r7) throws com.google.firebase.database.DatabaseException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.freeze()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "https://"
            r0.<init>(r1)
            java.lang.String r1 = r6.host
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "/"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = r6.namespace
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r1 = r4.repos
            monitor-enter(r1)
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r2 = r4.repos     // Catch: java.lang.Throwable -> L5a
            boolean r2 = r2.containsKey(r5)     // Catch: java.lang.Throwable -> L5a
            if (r2 != 0) goto L3a
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L5a
            r2.<init>()     // Catch: java.lang.Throwable -> L5a
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r3 = r4.repos     // Catch: java.lang.Throwable -> L5a
            r3.put(r5, r2)     // Catch: java.lang.Throwable -> L5a
        L3a:
            java.util.Map<com.google.firebase.database.core.Context, java.util.Map<java.lang.String, com.google.firebase.database.core.Repo>> r2 = r4.repos     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L5a
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L5a
            boolean r3 = r2.containsKey(r0)     // Catch: java.lang.Throwable -> L5a
            if (r3 != 0) goto L52
            com.google.firebase.database.core.Repo r3 = new com.google.firebase.database.core.Repo     // Catch: java.lang.Throwable -> L5a
            r3.<init>(r6, r5, r7)     // Catch: java.lang.Throwable -> L5a
            r2.put(r0, r3)     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
            return r3
        L52:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = "createLocalRepo() called for existing repo."
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L5a
            throw r5     // Catch: java.lang.Throwable -> L5a
        L5a:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.createLocalRepo(com.google.firebase.database.core.Context, com.google.firebase.database.core.RepoInfo, com.google.firebase.database.FirebaseDatabase):com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void interruptInternal(com.google.firebase.database.core.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RunLoop r0 = r3.getRunLoop()
            if (r0 == 0) goto L13
            com.google.firebase.database.core.RepoManager$3 r1 = new com.google.firebase.database.core.RepoManager$3
            r1.<init>(r2, r3)
            r0.scheduleNow(r1)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.interruptInternal(com.google.firebase.database.core.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resumeInternal(com.google.firebase.database.core.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RunLoop r0 = r3.getRunLoop()
            if (r0 == 0) goto L13
            com.google.firebase.database.core.RepoManager$4 r1 = new com.google.firebase.database.core.RepoManager$4
            r1.<init>(r2, r3)
            r0.scheduleNow(r1)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.RepoManager.resumeInternal(com.google.firebase.database.core.Context):void");
    }
}
