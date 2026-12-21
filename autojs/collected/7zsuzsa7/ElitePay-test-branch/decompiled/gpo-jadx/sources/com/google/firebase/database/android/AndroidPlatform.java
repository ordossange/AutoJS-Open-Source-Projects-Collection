package com.google.firebase.database.android;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.Platform;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class AndroidPlatform implements Platform {
    private static final String APP_IN_BACKGROUND_INTERRUPT_REASON = "app_in_background";
    private final Context applicationContext;
    private final Set<String> createdPersistenceCaches;
    private final FirebaseApp firebaseApp;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.content.Context access$000(com.google.firebase.database.android.AndroidPlatform r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.applicationContext
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.access$000(com.google.firebase.database.android.AndroidPlatform):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AndroidPlatform(com.google.firebase.FirebaseApp r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.createdPersistenceCaches = r0
            r2.firebaseApp = r3
            if (r3 == 0) goto L1a
            android.content.Context r3 = r3.getApplicationContext()
            r2.applicationContext = r3
            return
        L1a:
            java.lang.String r3 = "FirebaseDatabase"
            java.lang.String r0 = "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!"
            android.util.Log.e(r3, r0)
            java.lang.String r1 = "ERROR: You must call FirebaseApp.initializeApp() before using Firebase Database."
            android.util.Log.e(r3, r1)
            android.util.Log.e(r3, r0)
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r0 = "You need to call FirebaseApp.initializeApp() before using Firebase Database."
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.<init>(com.google.firebase.FirebaseApp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public com.google.firebase.database.core.EventTarget newEventTarget(com.google.firebase.database.core.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.android.AndroidEventTarget r2 = new com.google.firebase.database.android.AndroidEventTarget
            r2.<init>()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.newEventTarget(com.google.firebase.database.core.Context):com.google.firebase.database.core.EventTarget");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public com.google.firebase.database.core.RunLoop newRunLoop(com.google.firebase.database.core.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "RunLoop"
            com.google.firebase.database.logging.LogWrapper r2 = r2.getLogger(r0)
            com.google.firebase.database.android.AndroidPlatform$1 r0 = new com.google.firebase.database.android.AndroidPlatform$1
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.newRunLoop(com.google.firebase.database.core.Context):com.google.firebase.database.core.RunLoop");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public com.google.firebase.database.connection.PersistentConnection newPersistentConnection(com.google.firebase.database.core.Context r2, com.google.firebase.database.connection.ConnectionContext r3, com.google.firebase.database.connection.HostInfo r4, com.google.firebase.database.connection.PersistentConnection.Delegate r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl r2 = new com.google.firebase.database.connection.PersistentConnectionImpl
            r2.<init>(r3, r4, r5)
            com.google.firebase.FirebaseApp r3 = r1.firebaseApp
            com.google.firebase.database.android.AndroidPlatform$2 r4 = new com.google.firebase.database.android.AndroidPlatform$2
            r4.<init>(r1, r2)
            r3.addBackgroundStateChangeListener(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.newPersistentConnection(com.google.firebase.database.core.Context, com.google.firebase.database.connection.ConnectionContext, com.google.firebase.database.connection.HostInfo, com.google.firebase.database.connection.PersistentConnection$Delegate):com.google.firebase.database.connection.PersistentConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public com.google.firebase.database.logging.Logger newLogger(com.google.firebase.database.core.Context r2, com.google.firebase.database.logging.Logger.Level r3, java.util.List<java.lang.String> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.AndroidLogger r2 = new com.google.firebase.database.logging.AndroidLogger
            r2.<init>(r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.newLogger(com.google.firebase.database.core.Context, com.google.firebase.database.logging.Logger$Level, java.util.List):com.google.firebase.database.logging.Logger");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public java.lang.String getUserAgent(com.google.firebase.database.core.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r0 = "/Android"
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.getUserAgent(com.google.firebase.database.core.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public java.lang.String getPlatformVersion() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "android-"
            r0.<init>(r1)
            java.lang.String r1 = com.google.firebase.database.FirebaseDatabase.getSdkVersion()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.getPlatformVersion():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public com.google.firebase.database.core.persistence.PersistenceManager createPersistenceManager(com.google.firebase.database.core.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getSessionPersistenceKey()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = "_"
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.util.Set<java.lang.String> r1 = r3.createdPersistenceCaches
            boolean r1 = r1.contains(r5)
            if (r1 != 0) goto L43
            java.util.Set<java.lang.String> r0 = r3.createdPersistenceCaches
            r0.add(r5)
            com.google.firebase.database.android.SqlPersistenceStorageEngine r0 = new com.google.firebase.database.android.SqlPersistenceStorageEngine
            android.content.Context r1 = r3.applicationContext
            r0.<init>(r1, r4, r5)
            com.google.firebase.database.core.persistence.LRUCachePolicy r5 = new com.google.firebase.database.core.persistence.LRUCachePolicy
            long r1 = r4.getPersistenceCacheSizeBytes()
            r5.<init>(r1)
            com.google.firebase.database.core.persistence.DefaultPersistenceManager r1 = new com.google.firebase.database.core.persistence.DefaultPersistenceManager
            r1.<init>(r4, r0, r5)
            return r1
        L43:
            com.google.firebase.database.DatabaseException r4 = new com.google.firebase.database.DatabaseException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionPersistenceKey '"
            r5.<init>(r1)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r0 = "' has already been used."
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.createPersistenceManager(com.google.firebase.database.core.Context, java.lang.String):com.google.firebase.database.core.persistence.PersistenceManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.Platform
    public java.io.File getSSLCacheDirectory() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.applicationContext
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r1 = "sslcache"
            r2 = 0
            java.io.File r0 = r0.getDir(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidPlatform.getSSLCacheDirectory():java.io.File");
    }
}
