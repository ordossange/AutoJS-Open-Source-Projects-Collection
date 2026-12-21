package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
class GetAuthTokenListener implements StateListener {
    private final TaskCompletionSource<InstallationTokenResult> resultTaskCompletionSource;
    private final Utils utils;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GetAuthTokenListener(com.google.firebase.installations.Utils r2, com.google.android.gms.tasks.TaskCompletionSource<com.google.firebase.installations.InstallationTokenResult> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.utils = r2
            r1.resultTaskCompletionSource = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.GetAuthTokenListener.<init>(com.google.firebase.installations.Utils, com.google.android.gms.tasks.TaskCompletionSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.installations.StateListener
    public boolean onStateReached(com.google.firebase.installations.local.PersistedInstallationEntry r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isRegistered()
            if (r0 == 0) goto L3a
            com.google.firebase.installations.Utils r0 = r4.utils
            boolean r0 = r0.isAuthTokenExpired(r5)
            if (r0 != 0) goto L3a
            com.google.android.gms.tasks.TaskCompletionSource<com.google.firebase.installations.InstallationTokenResult> r0 = r4.resultTaskCompletionSource
            com.google.firebase.installations.InstallationTokenResult$Builder r1 = com.google.firebase.installations.InstallationTokenResult.builder()
            java.lang.String r2 = r5.getAuthToken()
            com.google.firebase.installations.InstallationTokenResult$Builder r1 = r1.setToken(r2)
            long r2 = r5.getExpiresInSecs()
            com.google.firebase.installations.InstallationTokenResult$Builder r1 = r1.setTokenExpirationTimestamp(r2)
            long r2 = r5.getTokenCreationEpochInSecs()
            com.google.firebase.installations.InstallationTokenResult$Builder r5 = r1.setTokenCreationTimestamp(r2)
            com.google.firebase.installations.InstallationTokenResult r5 = r5.build()
            r0.setResult(r5)
            r5 = 1
            return r5
        L3a:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.GetAuthTokenListener.onStateReached(com.google.firebase.installations.local.PersistedInstallationEntry):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.installations.StateListener
    public boolean onException(java.lang.Exception r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.tasks.TaskCompletionSource<com.google.firebase.installations.InstallationTokenResult> r0 = r1.resultTaskCompletionSource
            r0.trySetException(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.GetAuthTokenListener.onException(java.lang.Exception):boolean");
    }
}
