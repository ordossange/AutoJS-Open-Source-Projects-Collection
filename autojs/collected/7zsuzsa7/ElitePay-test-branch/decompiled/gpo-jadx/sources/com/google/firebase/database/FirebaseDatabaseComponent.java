package com.google.firebase.database;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.core.TokenProvider;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class FirebaseDatabaseComponent {
    private final FirebaseApp app;
    private final TokenProvider appCheckProvider;
    private final TokenProvider authProvider;
    private final Map<RepoInfo, FirebaseDatabase> instances;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FirebaseDatabaseComponent(com.google.firebase.FirebaseApp r2, com.google.firebase.inject.Deferred<com.google.firebase.auth.internal.InternalAuthProvider> r3, com.google.firebase.inject.Deferred<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r4) {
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
            r1.instances = r0
            r1.app = r2
            com.google.firebase.database.android.AndroidAuthTokenProvider r2 = new com.google.firebase.database.android.AndroidAuthTokenProvider
            r2.<init>(r3)
            r1.authProvider = r2
            com.google.firebase.database.android.AndroidAppCheckTokenProvider r2 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider
            r2.<init>(r4)
            r1.appCheckProvider = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabaseComponent.<init>(com.google.firebase.FirebaseApp, com.google.firebase.inject.Deferred, com.google.firebase.inject.Deferred):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized com.google.firebase.database.FirebaseDatabase get(com.google.firebase.database.core.RepoInfo r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.util.Map<com.google.firebase.database.core.RepoInfo, com.google.firebase.database.FirebaseDatabase> r0 = r3.instances     // Catch: java.lang.Throwable -> L44
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L44
            com.google.firebase.database.FirebaseDatabase r0 = (com.google.firebase.database.FirebaseDatabase) r0     // Catch: java.lang.Throwable -> L44
            if (r0 != 0) goto L42
            com.google.firebase.database.core.DatabaseConfig r0 = new com.google.firebase.database.core.DatabaseConfig     // Catch: java.lang.Throwable -> L44
            r0.<init>()     // Catch: java.lang.Throwable -> L44
            com.google.firebase.FirebaseApp r1 = r3.app     // Catch: java.lang.Throwable -> L44
            boolean r1 = r1.isDefaultApp()     // Catch: java.lang.Throwable -> L44
            if (r1 != 0) goto L26
            com.google.firebase.FirebaseApp r1 = r3.app     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L44
            r0.setSessionPersistenceKey(r1)     // Catch: java.lang.Throwable -> L44
        L26:
            com.google.firebase.FirebaseApp r1 = r3.app     // Catch: java.lang.Throwable -> L44
            r0.setFirebaseApp(r1)     // Catch: java.lang.Throwable -> L44
            com.google.firebase.database.core.TokenProvider r1 = r3.authProvider     // Catch: java.lang.Throwable -> L44
            r0.setAuthTokenProvider(r1)     // Catch: java.lang.Throwable -> L44
            com.google.firebase.database.core.TokenProvider r1 = r3.appCheckProvider     // Catch: java.lang.Throwable -> L44
            r0.setAppCheckTokenProvider(r1)     // Catch: java.lang.Throwable -> L44
            com.google.firebase.database.FirebaseDatabase r1 = new com.google.firebase.database.FirebaseDatabase     // Catch: java.lang.Throwable -> L44
            com.google.firebase.FirebaseApp r2 = r3.app     // Catch: java.lang.Throwable -> L44
            r1.<init>(r2, r4, r0)     // Catch: java.lang.Throwable -> L44
            java.util.Map<com.google.firebase.database.core.RepoInfo, com.google.firebase.database.FirebaseDatabase> r0 = r3.instances     // Catch: java.lang.Throwable -> L44
            r0.put(r4, r1)     // Catch: java.lang.Throwable -> L44
            r0 = r1
        L42:
            monitor-exit(r3)
            return r0
        L44:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L44
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.FirebaseDatabaseComponent.get(com.google.firebase.database.core.RepoInfo):com.google.firebase.database.FirebaseDatabase");
    }
}
