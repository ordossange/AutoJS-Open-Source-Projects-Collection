package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.inject.Provider;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class DefaultHeartBeatController implements HeartBeatController, HeartBeatInfo {
    private static final ThreadFactory THREAD_FACTORY;
    private final Context applicationContext;
    private final Executor backgroundExecutor;
    private final Set<HeartBeatConsumer> consumers;
    private final Provider<HeartBeatInfoStorage> storageProvider;
    private final Provider<UserAgentPublisher> userAgentProvider;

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
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda3 r0 = new com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda3
            r0.<init>()
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController.THREAD_FACTORY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Thread lambda$static$0(java.lang.Runnable r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = new java.lang.Thread
            java.lang.String r1 = "heartbeat-information-executor"
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.lambda$static$0(java.lang.Runnable):java.lang.Thread");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> registerHeartBeat() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<com.google.firebase.heartbeatinfo.HeartBeatConsumer> r0 = r2.consumers
            int r0 = r0.size()
            r1 = 0
            if (r0 > 0) goto L13
            com.google.android.gms.tasks.Task r0 = com.google.android.gms.tasks.Tasks.forResult(r1)
            return r0
        L13:
            android.content.Context r0 = r2.applicationContext
            boolean r0 = androidx.core.os.UserManagerCompat.isUserUnlocked(r0)
            if (r0 != 0) goto L20
            com.google.android.gms.tasks.Task r0 = com.google.android.gms.tasks.Tasks.forResult(r1)
            return r0
        L20:
            java.util.concurrent.Executor r0 = r2.backgroundExecutor
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda4 r1 = new com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda4
            r1.<init>(r2)
            com.google.android.gms.tasks.Task r0 = com.google.android.gms.tasks.Tasks.call(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.registerHeartBeat():com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$registerHeartBeat$1$com-google-firebase-heartbeatinfo-DefaultHeartBeatController, reason: not valid java name */
    /* synthetic */ java.lang.Void m97x785c653() throws java.lang.Exception {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            com.google.firebase.inject.Provider<com.google.firebase.heartbeatinfo.HeartBeatInfoStorage> r0 = r4.storageProvider     // Catch: java.lang.Throwable -> L24
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L24
            com.google.firebase.heartbeatinfo.HeartBeatInfoStorage r0 = (com.google.firebase.heartbeatinfo.HeartBeatInfoStorage) r0     // Catch: java.lang.Throwable -> L24
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L24
            com.google.firebase.inject.Provider<com.google.firebase.platforminfo.UserAgentPublisher> r3 = r4.userAgentProvider     // Catch: java.lang.Throwable -> L24
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L24
            com.google.firebase.platforminfo.UserAgentPublisher r3 = (com.google.firebase.platforminfo.UserAgentPublisher) r3     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = r3.getUserAgent()     // Catch: java.lang.Throwable -> L24
            r0.storeHeartBeat(r1, r3)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            r0 = 0
            return r0
        L24:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.m97x785c653():java.lang.Void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.heartbeatinfo.HeartBeatController
    public com.google.android.gms.tasks.Task<java.lang.String> getHeartBeatsHeader() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.applicationContext
            boolean r0 = androidx.core.os.UserManagerCompat.isUserUnlocked(r0)
            if (r0 != 0) goto L14
            java.lang.String r0 = ""
            com.google.android.gms.tasks.Task r0 = com.google.android.gms.tasks.Tasks.forResult(r0)
            return r0
        L14:
            java.util.concurrent.Executor r0 = r2.backgroundExecutor
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda1 r1 = new com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda1
            r1.<init>(r2)
            com.google.android.gms.tasks.Task r0 = com.google.android.gms.tasks.Tasks.call(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.getHeartBeatsHeader():com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$getHeartBeatsHeader$2$com-google-firebase-heartbeatinfo-DefaultHeartBeatController, reason: not valid java name */
    /* synthetic */ java.lang.String m96xc85c8491() throws java.lang.Exception {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r7)
            com.google.firebase.inject.Provider<com.google.firebase.heartbeatinfo.HeartBeatInfoStorage> r0 = r7.storageProvider     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L9a
            com.google.firebase.heartbeatinfo.HeartBeatInfoStorage r0 = (com.google.firebase.heartbeatinfo.HeartBeatInfoStorage) r0     // Catch: java.lang.Throwable -> L9a
            java.util.List r1 = r0.getAllHeartBeats()     // Catch: java.lang.Throwable -> L9a
            r0.deleteAllHeartBeats()     // Catch: java.lang.Throwable -> L9a
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L9a
            r0.<init>()     // Catch: java.lang.Throwable -> L9a
            r2 = 0
        L1b:
            int r3 = r1.size()     // Catch: java.lang.Throwable -> L9a
            if (r2 >= r3) goto L49
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L9a
            com.google.firebase.heartbeatinfo.HeartBeatResult r3 = (com.google.firebase.heartbeatinfo.HeartBeatResult) r3     // Catch: java.lang.Throwable -> L9a
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9a
            r4.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = "agent"
            java.lang.String r6 = r3.getUserAgent()     // Catch: java.lang.Throwable -> L9a
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = "dates"
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L9a
            java.util.List r3 = r3.getUsedDates()     // Catch: java.lang.Throwable -> L9a
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L9a
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L9a
            r0.put(r4)     // Catch: java.lang.Throwable -> L9a
            int r2 = r2 + 1
            goto L1b
        L49:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9a
            r1.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r2 = "heartbeats"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = "version"
            java.lang.String r2 = "2"
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L9a
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L9a
            r0.<init>()     // Catch: java.lang.Throwable -> L9a
            android.util.Base64OutputStream r2 = new android.util.Base64OutputStream     // Catch: java.lang.Throwable -> L9a
            r3 = 11
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L9a
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L90
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L90
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L86
            java.lang.String r4 = "UTF-8"
            byte[] r1 = r1.getBytes(r4)     // Catch: java.lang.Throwable -> L86
            r3.write(r1)     // Catch: java.lang.Throwable -> L86
            r3.close()     // Catch: java.lang.Throwable -> L90
            r2.close()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = "UTF-8"
            java.lang.String r0 = r0.toString(r1)     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9a
            return r0
        L86:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L8b
            goto L8f
        L8b:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.lang.Throwable -> L90
        L8f:
            throw r0     // Catch: java.lang.Throwable -> L90
        L90:
            r0 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L95
            goto L99
        L95:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.lang.Throwable -> L9a
        L99:
            throw r0     // Catch: java.lang.Throwable -> L9a
        L9a:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.m96xc85c8491():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DefaultHeartBeatController(android.content.Context r11, java.lang.String r12, java.util.Set<com.google.firebase.heartbeatinfo.HeartBeatConsumer> r13, com.google.firebase.inject.Provider<com.google.firebase.platforminfo.UserAgentPublisher> r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda0 r1 = new com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda0
            r1.<init>(r11, r12)
            java.util.concurrent.ThreadPoolExecutor r12 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r8 = new java.util.concurrent.LinkedBlockingQueue
            r8.<init>()
            java.util.concurrent.ThreadFactory r9 = com.google.firebase.heartbeatinfo.DefaultHeartBeatController.THREAD_FACTORY
            r3 = 0
            r4 = 1
            r5 = 30
            r2 = r12
            r2.<init>(r3, r4, r5, r7, r8, r9)
            r0 = r10
            r2 = r13
            r3 = r12
            r4 = r14
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.<init>(android.content.Context, java.lang.String, java.util.Set, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.heartbeatinfo.HeartBeatInfoStorage lambda$new$3(android.content.Context r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.heartbeatinfo.HeartBeatInfoStorage r0 = new com.google.firebase.heartbeatinfo.HeartBeatInfoStorage
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.lambda$new$3(android.content.Context, java.lang.String):com.google.firebase.heartbeatinfo.HeartBeatInfoStorage");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DefaultHeartBeatController(com.google.firebase.inject.Provider<com.google.firebase.heartbeatinfo.HeartBeatInfoStorage> r2, java.util.Set<com.google.firebase.heartbeatinfo.HeartBeatConsumer> r3, java.util.concurrent.Executor r4, com.google.firebase.inject.Provider<com.google.firebase.platforminfo.UserAgentPublisher> r5, android.content.Context r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.storageProvider = r2
            r1.consumers = r3
            r1.backgroundExecutor = r4
            r1.userAgentProvider = r5
            r1.applicationContext = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.<init>(com.google.firebase.inject.Provider, java.util.Set, java.util.concurrent.Executor, com.google.firebase.inject.Provider, android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.components.Component<com.google.firebase.heartbeatinfo.DefaultHeartBeatController> component() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatController> r2 = com.google.firebase.heartbeatinfo.HeartBeatController.class
            r0[r1] = r2
            r1 = 1
            java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatInfo> r2 = com.google.firebase.heartbeatinfo.HeartBeatInfo.class
            r0[r1] = r2
            java.lang.Class<com.google.firebase.heartbeatinfo.DefaultHeartBeatController> r1 = com.google.firebase.heartbeatinfo.DefaultHeartBeatController.class
            com.google.firebase.components.Component$Builder r0 = com.google.firebase.components.Component.builder(r1, r0)
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            com.google.firebase.components.Dependency r1 = com.google.firebase.components.Dependency.required(r1)
            com.google.firebase.components.Component$Builder r0 = r0.add(r1)
            java.lang.Class<com.google.firebase.FirebaseApp> r1 = com.google.firebase.FirebaseApp.class
            com.google.firebase.components.Dependency r1 = com.google.firebase.components.Dependency.required(r1)
            com.google.firebase.components.Component$Builder r0 = r0.add(r1)
            java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatConsumer> r1 = com.google.firebase.heartbeatinfo.HeartBeatConsumer.class
            com.google.firebase.components.Dependency r1 = com.google.firebase.components.Dependency.setOf(r1)
            com.google.firebase.components.Component$Builder r0 = r0.add(r1)
            java.lang.Class<com.google.firebase.platforminfo.UserAgentPublisher> r1 = com.google.firebase.platforminfo.UserAgentPublisher.class
            com.google.firebase.components.Dependency r1 = com.google.firebase.components.Dependency.requiredProvider(r1)
            com.google.firebase.components.Component$Builder r0 = r0.add(r1)
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda2 r1 = new com.google.firebase.heartbeatinfo.DefaultHeartBeatController$$ExternalSyntheticLambda2
            r1.<init>()
            com.google.firebase.components.Component$Builder r0 = r0.factory(r1)
            com.google.firebase.components.Component r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.component():com.google.firebase.components.Component");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.heartbeatinfo.DefaultHeartBeatController lambda$component$4(com.google.firebase.components.ComponentContainer r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.heartbeatinfo.DefaultHeartBeatController r0 = new com.google.firebase.heartbeatinfo.DefaultHeartBeatController
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.Object r1 = r5.get(r1)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Class<com.google.firebase.FirebaseApp> r2 = com.google.firebase.FirebaseApp.class
            java.lang.Object r2 = r5.get(r2)
            com.google.firebase.FirebaseApp r2 = (com.google.firebase.FirebaseApp) r2
            java.lang.String r2 = r2.getPersistenceKey()
            java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatConsumer> r3 = com.google.firebase.heartbeatinfo.HeartBeatConsumer.class
            java.util.Set r3 = r5.setOf(r3)
            java.lang.Class<com.google.firebase.platforminfo.UserAgentPublisher> r4 = com.google.firebase.platforminfo.UserAgentPublisher.class
            com.google.firebase.inject.Provider r5 = r5.getProvider(r4)
            r0.<init>(r1, r2, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.lambda$component$4(com.google.firebase.components.ComponentContainer):com.google.firebase.heartbeatinfo.DefaultHeartBeatController");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public synchronized com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat getHeartBeatCode(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L23
            com.google.firebase.inject.Provider<com.google.firebase.heartbeatinfo.HeartBeatInfoStorage> r3 = r2.storageProvider     // Catch: java.lang.Throwable -> L23
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L23
            com.google.firebase.heartbeatinfo.HeartBeatInfoStorage r3 = (com.google.firebase.heartbeatinfo.HeartBeatInfoStorage) r3     // Catch: java.lang.Throwable -> L23
            boolean r0 = r3.shouldSendGlobalHeartBeat(r0)     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L1f
            r3.postHeartBeatCleanUp()     // Catch: java.lang.Throwable -> L23
            com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r3 = com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.GLOBAL     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)
            return r3
        L1f:
            com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r3 = com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.NONE     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.getHeartBeatCode(java.lang.String):com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat");
    }
}
