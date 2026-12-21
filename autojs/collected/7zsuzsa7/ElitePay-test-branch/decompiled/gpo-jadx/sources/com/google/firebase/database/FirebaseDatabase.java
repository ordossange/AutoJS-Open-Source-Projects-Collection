package com.google.firebase.database;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.emulators.EmulatedServiceSettings;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseDatabase {
    private static final String SDK_VERSION = "20.0.5";
    private final FirebaseApp app;
    private final DatabaseConfig config;
    private EmulatedServiceSettings emulatorSettings;
    private Repo repo;
    private final RepoInfo repoInfo;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Repo access$000(com.google.firebase.database.FirebaseDatabase r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r1 = r1.repo
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.access$000(com.google.firebase.database.FirebaseDatabase):com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.FirebaseDatabase getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.FirebaseApp r0 = com.google.firebase.FirebaseApp.getInstance()
            if (r0 == 0) goto L10
            com.google.firebase.database.FirebaseDatabase r0 = getInstance(r0)
            return r0
        L10:
            com.google.firebase.database.DatabaseException r0 = new com.google.firebase.database.DatabaseException
            java.lang.String r1 = "You must call FirebaseApp.initialize() first."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getInstance():com.google.firebase.database.FirebaseDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.FirebaseDatabase getInstance(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.FirebaseApp r0 = com.google.firebase.FirebaseApp.getInstance()
            if (r0 == 0) goto L10
            com.google.firebase.database.FirebaseDatabase r1 = getInstance(r0, r1)
            return r1
        L10:
            com.google.firebase.database.DatabaseException r1 = new com.google.firebase.database.DatabaseException
            java.lang.String r0 = "You must call FirebaseApp.initialize() first."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getInstance(java.lang.String):com.google.firebase.database.FirebaseDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.FirebaseDatabase getInstance(com.google.firebase.FirebaseApp r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.FirebaseOptions r0 = r2.getOptions()
            java.lang.String r0 = r0.getDatabaseUrl()
            if (r0 != 0) goto L3f
            com.google.firebase.FirebaseOptions r0 = r2.getOptions()
            java.lang.String r0 = r0.getProjectId()
            if (r0 == 0) goto L37
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "https://"
            r0.<init>(r1)
            com.google.firebase.FirebaseOptions r1 = r2.getOptions()
            java.lang.String r1 = r1.getProjectId()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "-default-rtdb.firebaseio.com"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L3f
        L37:
            com.google.firebase.database.DatabaseException r2 = new com.google.firebase.database.DatabaseException
            java.lang.String r0 = "Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration."
            r2.<init>(r0)
            throw r2
        L3f:
            com.google.firebase.database.FirebaseDatabase r2 = getInstance(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getInstance(com.google.firebase.FirebaseApp):com.google.firebase.database.FirebaseDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static synchronized com.google.firebase.database.FirebaseDatabase getInstance(com.google.firebase.FirebaseApp r4, java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Specified Database URL '"
            java.lang.Class<com.google.firebase.database.FirebaseDatabase> r1 = com.google.firebase.database.FirebaseDatabase.class
            monitor-enter(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L61
            if (r2 != 0) goto L59
            java.lang.String r2 = "Provided FirebaseApp must not be null."
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4, r2)     // Catch: java.lang.Throwable -> L61
            java.lang.Class<com.google.firebase.database.FirebaseDatabaseComponent> r2 = com.google.firebase.database.FirebaseDatabaseComponent.class
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L61
            com.google.firebase.database.FirebaseDatabaseComponent r4 = (com.google.firebase.database.FirebaseDatabaseComponent) r4     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = "Firebase Database component is not present."
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4, r2)     // Catch: java.lang.Throwable -> L61
            com.google.firebase.database.core.utilities.ParsedUrl r2 = com.google.firebase.database.core.utilities.Utilities.parseUrl(r5)     // Catch: java.lang.Throwable -> L61
            com.google.firebase.database.core.Path r3 = r2.path     // Catch: java.lang.Throwable -> L61
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L36
            com.google.firebase.database.core.RepoInfo r5 = r2.repoInfo     // Catch: java.lang.Throwable -> L61
            com.google.firebase.database.FirebaseDatabase r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r1)
            return r4
        L36:
            com.google.firebase.database.DatabaseException r4 = new com.google.firebase.database.DatabaseException     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r5 = r3.append(r5)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "' is invalid. It should point to the root of a Firebase Database but it includes a path: "
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L61
            com.google.firebase.database.core.Path r0 = r2.path     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L61
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L61
            throw r4     // Catch: java.lang.Throwable -> L61
        L59:
            com.google.firebase.database.DatabaseException r4 = new com.google.firebase.database.DatabaseException     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = "Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L61
            throw r4     // Catch: java.lang.Throwable -> L61
        L61:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L61
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getInstance(com.google.firebase.FirebaseApp, java.lang.String):com.google.firebase.database.FirebaseDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.firebase.database.FirebaseDatabase createForTests(com.google.firebase.FirebaseApp r1, com.google.firebase.database.core.RepoInfo r2, com.google.firebase.database.core.DatabaseConfig r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.FirebaseDatabase r0 = new com.google.firebase.database.FirebaseDatabase
            r0.<init>(r1, r2, r3)
            r0.ensureRepo()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.createForTests(com.google.firebase.FirebaseApp, com.google.firebase.database.core.RepoInfo, com.google.firebase.database.core.DatabaseConfig):com.google.firebase.database.FirebaseDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FirebaseDatabase(com.google.firebase.FirebaseApp r2, com.google.firebase.database.core.RepoInfo r3, com.google.firebase.database.core.DatabaseConfig r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.app = r2
            r1.repoInfo = r3
            r1.config = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.<init>(com.google.firebase.FirebaseApp, com.google.firebase.database.core.RepoInfo, com.google.firebase.database.core.DatabaseConfig):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.FirebaseApp getApp() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.FirebaseApp r0 = r1.app
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getApp():com.google.firebase.FirebaseApp");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.DatabaseReference getReference() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.ensureRepo()
            com.google.firebase.database.DatabaseReference r0 = new com.google.firebase.database.DatabaseReference
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getReference():com.google.firebase.database.DatabaseReference");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.DatabaseReference getReference(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureRepo()
            if (r3 == 0) goto L1a
            com.google.firebase.database.core.utilities.Validation.validateRootPathString(r3)
            com.google.firebase.database.core.Path r0 = new com.google.firebase.database.core.Path
            r0.<init>(r3)
            com.google.firebase.database.DatabaseReference r3 = new com.google.firebase.database.DatabaseReference
            com.google.firebase.database.core.Repo r1 = r2.repo
            r3.<init>(r1, r0)
            return r3
        L1a:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "Can't pass null for argument 'pathString' in FirebaseDatabase.getReference()"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getReference(java.lang.String):com.google.firebase.database.DatabaseReference");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.DatabaseReference getReferenceFromUrl(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.ensureRepo()
            if (r4 == 0) goto L58
            com.google.firebase.database.core.utilities.ParsedUrl r0 = com.google.firebase.database.core.utilities.Utilities.parseUrl(r4)
            com.google.firebase.database.core.RepoInfo r1 = r0.repoInfo
            com.google.firebase.emulators.EmulatedServiceSettings r2 = r3.emulatorSettings
            r1.applyEmulatorSettings(r2)
            com.google.firebase.database.core.RepoInfo r1 = r0.repoInfo
            java.lang.String r1 = r1.host
            com.google.firebase.database.core.Repo r2 = r3.repo
            com.google.firebase.database.core.RepoInfo r2 = r2.getRepoInfo()
            java.lang.String r2 = r2.host
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L31
            com.google.firebase.database.DatabaseReference r4 = new com.google.firebase.database.DatabaseReference
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.Path r0 = r0.path
            r4.<init>(r1, r0)
            return r4
        L31:
            com.google.firebase.database.DatabaseException r0 = new com.google.firebase.database.DatabaseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid URL ("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = ") passed to getReference().  URL was expected to match configured Database URL: "
            java.lang.StringBuilder r4 = r4.append(r1)
            com.google.firebase.database.DatabaseReference r1 = r3.getReference()
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L58:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "Can't pass null for argument 'url' in FirebaseDatabase.getReferenceFromUrl()"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getReferenceFromUrl(java.lang.String):com.google.firebase.database.DatabaseReference");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void purgeOutstandingWrites() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureRepo()
            com.google.firebase.database.core.Repo r0 = r2.repo
            com.google.firebase.database.FirebaseDatabase$1 r1 = new com.google.firebase.database.FirebaseDatabase$1
            r1.<init>(r2)
            r0.scheduleNow(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.purgeOutstandingWrites():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void goOnline() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ensureRepo()
            com.google.firebase.database.core.Repo r0 = r1.repo
            com.google.firebase.database.core.RepoManager.resume(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.goOnline():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void goOffline() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ensureRepo()
            com.google.firebase.database.core.Repo r0 = r1.repo
            com.google.firebase.database.core.RepoManager.interrupt(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.goOffline():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setLogLevel(com.google.firebase.database.Logger.Level r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "setLogLevel"
            r1.assertUnfrozen(r0)     // Catch: java.lang.Throwable -> L12
            com.google.firebase.database.core.DatabaseConfig r0 = r1.config     // Catch: java.lang.Throwable -> L12
            r0.setLogLevel(r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.setLogLevel(com.google.firebase.database.Logger$Level):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setPersistenceEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "setPersistenceEnabled"
            r1.assertUnfrozen(r0)     // Catch: java.lang.Throwable -> L12
            com.google.firebase.database.core.DatabaseConfig r0 = r1.config     // Catch: java.lang.Throwable -> L12
            r0.setPersistenceEnabled(r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.setPersistenceEnabled(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setPersistenceCacheSizeBytes(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "setPersistenceCacheSizeBytes"
            r1.assertUnfrozen(r0)     // Catch: java.lang.Throwable -> L12
            com.google.firebase.database.core.DatabaseConfig r0 = r1.config     // Catch: java.lang.Throwable -> L12
            r0.setPersistenceCacheSizeBytes(r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.setPersistenceCacheSizeBytes(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void useEmulator(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r0 = r1.repo
            if (r0 != 0) goto L11
            com.google.firebase.emulators.EmulatedServiceSettings r0 = new com.google.firebase.emulators.EmulatedServiceSettings
            r0.<init>(r2, r3)
            r1.emulatorSettings = r0
            return
        L11:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Cannot call useEmulator() after instance has already been initialized."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.useEmulator(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getSdkVersion() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "20.0.5"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getSdkVersion():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void assertUnfrozen(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r0 = r3.repo
            if (r0 != 0) goto La
            return
        La:
            com.google.firebase.database.DatabaseException r0 = new com.google.firebase.database.DatabaseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Calls to "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "() must be made before any other usage of FirebaseDatabase instance."
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.assertUnfrozen(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void ensureRepo() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.google.firebase.database.core.Repo r0 = r2.repo     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1b
            com.google.firebase.database.core.RepoInfo r0 = r2.repoInfo     // Catch: java.lang.Throwable -> L1d
            com.google.firebase.emulators.EmulatedServiceSettings r1 = r2.emulatorSettings     // Catch: java.lang.Throwable -> L1d
            r0.applyEmulatorSettings(r1)     // Catch: java.lang.Throwable -> L1d
            com.google.firebase.database.core.DatabaseConfig r0 = r2.config     // Catch: java.lang.Throwable -> L1d
            com.google.firebase.database.core.RepoInfo r1 = r2.repoInfo     // Catch: java.lang.Throwable -> L1d
            com.google.firebase.database.core.Repo r0 = com.google.firebase.database.core.RepoManager.createRepo(r0, r1, r2)     // Catch: java.lang.Throwable -> L1d
            r2.repo = r0     // Catch: java.lang.Throwable -> L1d
        L1b:
            monitor-exit(r2)
            return
        L1d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.ensureRepo():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.core.DatabaseConfig getConfig() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.DatabaseConfig r0 = r1.config
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabase.getConfig():com.google.firebase.database.core.DatabaseConfig");
    }
}
