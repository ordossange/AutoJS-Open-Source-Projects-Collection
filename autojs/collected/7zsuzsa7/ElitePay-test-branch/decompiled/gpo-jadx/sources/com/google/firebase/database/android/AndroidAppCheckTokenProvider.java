package com.google.firebase.database.android;

import com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class AndroidAppCheckTokenProvider implements TokenProvider {
    private final Deferred<InternalAppCheckTokenProvider> deferredAppCheckProvider;
    private final AtomicReference<InternalAppCheckTokenProvider> internalAppCheck;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.TokenProvider
    public void removeTokenChangeListener(com.google.firebase.database.core.TokenProvider.TokenChangeListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.removeTokenChangeListener(com.google.firebase.database.core.TokenProvider$TokenChangeListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AndroidAppCheckTokenProvider(com.google.firebase.inject.Deferred<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.deferredAppCheckProvider = r2
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.internalAppCheck = r0
            com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1 r0 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1
            r0.<init>(r1)
            r2.whenAvailable(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.<init>(com.google.firebase.inject.Deferred):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$0$com-google-firebase-database-android-AndroidAppCheckTokenProvider, reason: not valid java name */
    /* synthetic */ void m87x13f0d4b1(com.google.firebase.inject.Provider r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r0 = r1.internalAppCheck
            java.lang.Object r2 = r2.get()
            com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider r2 = (com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider) r2
            r0.set(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.m87x13f0d4b1(com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.TokenProvider
    public void getToken(boolean r2, com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r0 = r1.internalAppCheck
            java.lang.Object r0 = r0.get()
            com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider r0 = (com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider) r0
            if (r0 == 0) goto L25
            com.google.android.gms.tasks.Task r2 = r0.getToken(r2)
            com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda4 r0 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda4
            r0.<init>(r3)
            com.google.android.gms.tasks.Task r2 = r2.addOnSuccessListener(r0)
            com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda5 r0 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda5
            r0.<init>(r3)
            r2.addOnFailureListener(r0)
            goto L29
        L25:
            r2 = 0
            r3.onSuccess(r2)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.getToken(boolean, com.google.firebase.database.core.TokenProvider$GetTokenCompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$getToken$1(com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener r1, com.google.firebase.appcheck.AppCheckTokenResult r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r2.getToken()
            r1.onSuccess(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.lambda$getToken$1(com.google.firebase.database.core.TokenProvider$GetTokenCompletionListener, com.google.firebase.appcheck.AppCheckTokenResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$getToken$2(com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener r1, java.lang.Exception r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r2.getMessage()
            r1.onError(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.lambda$getToken$2(com.google.firebase.database.core.TokenProvider$GetTokenCompletionListener, java.lang.Exception):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.TokenProvider
    public void addTokenChangeListener(java.util.concurrent.ExecutorService r3, com.google.firebase.database.core.TokenProvider.TokenChangeListener r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.inject.Deferred<com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider> r0 = r2.deferredAppCheckProvider
            com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda3 r1 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda3
            r1.<init>(r3, r4)
            r0.whenAvailable(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.addTokenChangeListener(java.util.concurrent.ExecutorService, com.google.firebase.database.core.TokenProvider$TokenChangeListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$addTokenChangeListener$5(java.util.concurrent.ExecutorService r1, com.google.firebase.database.core.TokenProvider.TokenChangeListener r2, com.google.firebase.inject.Provider r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r3 = r3.get()
            com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider r3 = (com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider) r3
            com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda2 r0 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda2
            r0.<init>(r1, r2)
            r3.addAppCheckTokenListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$5(java.util.concurrent.ExecutorService, com.google.firebase.database.core.TokenProvider$TokenChangeListener, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$addTokenChangeListener$4(java.util.concurrent.ExecutorService r1, com.google.firebase.database.core.TokenProvider.TokenChangeListener r2, com.google.firebase.appcheck.AppCheckTokenResult r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda0 r0 = new com.google.firebase.database.android.AndroidAppCheckTokenProvider$$ExternalSyntheticLambda0
            r0.<init>(r2, r3)
            r1.execute(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$4(java.util.concurrent.ExecutorService, com.google.firebase.database.core.TokenProvider$TokenChangeListener, com.google.firebase.appcheck.AppCheckTokenResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$addTokenChangeListener$3(com.google.firebase.database.core.TokenProvider.TokenChangeListener r1, com.google.firebase.appcheck.AppCheckTokenResult r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r2.getToken()
            r1.onTokenChange(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$3(com.google.firebase.database.core.TokenProvider$TokenChangeListener, com.google.firebase.appcheck.AppCheckTokenResult):void");
    }
}
