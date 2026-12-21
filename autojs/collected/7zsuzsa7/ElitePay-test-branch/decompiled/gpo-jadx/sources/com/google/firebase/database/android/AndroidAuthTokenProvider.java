package com.google.firebase.database.android;

import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class AndroidAuthTokenProvider implements TokenProvider {
    private final Deferred<InternalAuthProvider> deferredAuthProvider;
    private final AtomicReference<InternalAuthProvider> internalAuth;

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.removeTokenChangeListener(com.google.firebase.database.core.TokenProvider$TokenChangeListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AndroidAuthTokenProvider(com.google.firebase.inject.Deferred<com.google.firebase.auth.internal.InternalAuthProvider> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.deferredAuthProvider = r2
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.internalAuth = r0
            com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda1 r0 = new com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda1
            r0.<init>(r1)
            r2.whenAvailable(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.<init>(com.google.firebase.inject.Deferred):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$0$com-google-firebase-database-android-AndroidAuthTokenProvider, reason: not valid java name */
    /* synthetic */ void m88x1833a710(com.google.firebase.inject.Provider r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<com.google.firebase.auth.internal.InternalAuthProvider> r0 = r1.internalAuth
            java.lang.Object r2 = r2.get()
            com.google.firebase.auth.internal.InternalAuthProvider r2 = (com.google.firebase.auth.internal.InternalAuthProvider) r2
            r0.set(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.m88x1833a710(com.google.firebase.inject.Provider):void");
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
            java.util.concurrent.atomic.AtomicReference<com.google.firebase.auth.internal.InternalAuthProvider> r0 = r1.internalAuth
            java.lang.Object r0 = r0.get()
            com.google.firebase.auth.internal.InternalAuthProvider r0 = (com.google.firebase.auth.internal.InternalAuthProvider) r0
            if (r0 == 0) goto L25
            com.google.android.gms.tasks.Task r2 = r0.getAccessToken(r2)
            com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda3 r0 = new com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda3
            r0.<init>(r3)
            com.google.android.gms.tasks.Task r2 = r2.addOnSuccessListener(r0)
            com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda4 r0 = new com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda4
            r0.<init>(r3)
            r2.addOnFailureListener(r0)
            goto L29
        L25:
            r2 = 0
            r3.onSuccess(r2)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.getToken(boolean, com.google.firebase.database.core.TokenProvider$GetTokenCompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$getToken$1(com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener r1, com.google.firebase.auth.GetTokenResult r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.lambda$getToken$1(com.google.firebase.database.core.TokenProvider$GetTokenCompletionListener, com.google.firebase.auth.GetTokenResult):void");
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
            boolean r0 = isUnauthenticatedUsage(r2)
            if (r0 == 0) goto L10
            r2 = 0
            r1.onSuccess(r2)
            goto L17
        L10:
            java.lang.String r2 = r2.getMessage()
            r1.onError(r2)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.lambda$getToken$2(com.google.firebase.database.core.TokenProvider$GetTokenCompletionListener, java.lang.Exception):void");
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
            com.google.firebase.inject.Deferred<com.google.firebase.auth.internal.InternalAuthProvider> r0 = r2.deferredAuthProvider
            com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda0 r1 = new com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda0
            r1.<init>(r3, r4)
            r0.whenAvailable(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.addTokenChangeListener(java.util.concurrent.ExecutorService, com.google.firebase.database.core.TokenProvider$TokenChangeListener):void");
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
            com.google.firebase.auth.internal.InternalAuthProvider r3 = (com.google.firebase.auth.internal.InternalAuthProvider) r3
            com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda5 r0 = new com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda5
            r0.<init>(r1, r2)
            r3.addIdTokenListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.lambda$addTokenChangeListener$5(java.util.concurrent.ExecutorService, com.google.firebase.database.core.TokenProvider$TokenChangeListener, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$addTokenChangeListener$4(java.util.concurrent.ExecutorService r1, com.google.firebase.database.core.TokenProvider.TokenChangeListener r2, com.google.firebase.internal.InternalTokenResult r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda2 r0 = new com.google.firebase.database.android.AndroidAuthTokenProvider$$ExternalSyntheticLambda2
            r0.<init>(r2, r3)
            r1.execute(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.lambda$addTokenChangeListener$4(java.util.concurrent.ExecutorService, com.google.firebase.database.core.TokenProvider$TokenChangeListener, com.google.firebase.internal.InternalTokenResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$addTokenChangeListener$3(com.google.firebase.database.core.TokenProvider.TokenChangeListener r1, com.google.firebase.internal.InternalTokenResult r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.lambda$addTokenChangeListener$3(com.google.firebase.database.core.TokenProvider$TokenChangeListener, com.google.firebase.internal.InternalTokenResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isUnauthenticatedUsage(java.lang.Exception r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof com.google.firebase.FirebaseApiNotAvailableException
            if (r0 != 0) goto L10
            boolean r1 = r1 instanceof com.google.firebase.internal.api.FirebaseNoSignedInUserException
            if (r1 == 0) goto Le
            goto L10
        Le:
            r1 = 0
            goto L11
        L10:
            r1 = 1
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.AndroidAuthTokenProvider.isUnauthenticatedUsage(java.lang.Exception):boolean");
    }
}
