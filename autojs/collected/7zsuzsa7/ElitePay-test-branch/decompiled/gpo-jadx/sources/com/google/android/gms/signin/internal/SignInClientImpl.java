package com.google.android.gms.signin.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class SignInClientImpl extends GmsClient<zaf> implements com.google.android.gms.signin.zae {
    public static final /* synthetic */ int zaa = 0;
    private final boolean zab;
    private final ClientSettings zac;
    private final Bundle zad;
    private final Integer zae;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SignInClientImpl(android.content.Context r8, android.os.Looper r9, boolean r10, com.google.android.gms.common.internal.ClientSettings r11, android.os.Bundle r12, com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks r13, com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener r14) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3 = 44
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8 = 1
            r7.zab = r8
            r7.zac = r11
            r7.zad = r12
            java.lang.Integer r8 = r11.zab()
            r7.zae = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.<init>(android.content.Context, android.os.Looper, boolean, com.google.android.gms.common.internal.ClientSettings, android.os.Bundle, com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks, com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.os.Bundle createBundleFromClientSettings(com.google.android.gms.common.internal.ClientSettings r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.zaa()
            java.lang.Integer r0 = r4.zab()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "com.google.android.gms.signin.internal.clientRequestedAccount"
            android.accounts.Account r4 = r4.getAccount()
            r1.putParcelable(r2, r4)
            if (r0 == 0) goto L25
            java.lang.String r4 = "com.google.android.gms.common.internal.ClientSettings.sessionId"
            int r0 = r0.intValue()
            r1.putInt(r4, r0)
        L25:
            java.lang.String r4 = "com.google.android.gms.signin.internal.offlineAccessRequested"
            r0 = 0
            r1.putBoolean(r4, r0)
            java.lang.String r4 = "com.google.android.gms.signin.internal.idTokenRequested"
            r1.putBoolean(r4, r0)
            java.lang.String r4 = "com.google.android.gms.signin.internal.serverClientId"
            r2 = 0
            r1.putString(r4, r2)
            java.lang.String r4 = "com.google.android.gms.signin.internal.usePromptModeForAuthCode"
            r3 = 1
            r1.putBoolean(r4, r3)
            java.lang.String r4 = "com.google.android.gms.signin.internal.forceCodeForRefreshToken"
            r1.putBoolean(r4, r0)
            java.lang.String r4 = "com.google.android.gms.signin.internal.hostedDomain"
            r1.putString(r4, r2)
            java.lang.String r4 = "com.google.android.gms.signin.internal.logSessionId"
            r1.putString(r4, r2)
            java.lang.String r4 = "com.google.android.gms.signin.internal.waitForAccessTokenRefresh"
            r1.putBoolean(r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.createBundleFromClientSettings(com.google.android.gms.common.internal.ClientSettings):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final /* synthetic */ android.os.IInterface createServiceInterface(android.os.IBinder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r3 = 0
            goto L1d
        L9:
            java.lang.String r0 = "com.google.android.gms.signin.internal.ISignInService"
            android.os.IInterface r0 = r3.queryLocalInterface(r0)
            boolean r1 = r0 instanceof com.google.android.gms.signin.internal.zaf
            if (r1 == 0) goto L17
            r3 = r0
            com.google.android.gms.signin.internal.zaf r3 = (com.google.android.gms.signin.internal.zaf) r3
            goto L1d
        L17:
            com.google.android.gms.signin.internal.zaf r0 = new com.google.android.gms.signin.internal.zaf
            r0.<init>(r3)
            r3 = r0
        L1d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.createServiceInterface(android.os.IBinder):android.os.IInterface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final android.os.Bundle getGetServiceRequestExtraArgs() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.ClientSettings r0 = r3.zac
            java.lang.String r0 = r0.getRealClientPackageName()
            android.content.Context r1 = r3.getContext()
            java.lang.String r1 = r1.getPackageName()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L26
            android.os.Bundle r0 = r3.zad
            com.google.android.gms.common.internal.ClientSettings r1 = r3.zac
            java.lang.String r1 = r1.getRealClientPackageName()
            java.lang.String r2 = "com.google.android.gms.signin.internal.realClientPackageName"
            r0.putString(r2, r1)
        L26:
            android.os.Bundle r0 = r3.zad
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.getGetServiceRequestExtraArgs():android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 12451000(0xbdfcb8, float:1.7447567E-38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.getMinApkVersion():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final java.lang.String getServiceDescriptor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.google.android.gms.signin.internal.ISignInService"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.getServiceDescriptor():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final java.lang.String getStartServiceAction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.google.android.gms.signin.service.START"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.getStartServiceAction():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean requiresSignIn() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.zab
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.requiresSignIn():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.signin.zae
    public final void zaa() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.IInterface r0 = r2.getService()     // Catch: android.os.RemoteException -> L1b
            com.google.android.gms.signin.internal.zaf r0 = (com.google.android.gms.signin.internal.zaf) r0     // Catch: android.os.RemoteException -> L1b
            java.lang.Integer r1 = r2.zae     // Catch: android.os.RemoteException -> L1b
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: android.os.RemoteException -> L1b
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: android.os.RemoteException -> L1b
            int r1 = r1.intValue()     // Catch: android.os.RemoteException -> L1b
            r0.zae(r1)     // Catch: android.os.RemoteException -> L1b
            return
        L1b:
            java.lang.String r0 = "SignInClientImpl"
            java.lang.String r1 = "Remote service probably died when clearAccountFromSessionStore is called"
            android.util.Log.w(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.zaa():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.signin.zae
    public final void zab() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.BaseGmsClient$LegacyClientCallbackAdapter r0 = new com.google.android.gms.common.internal.BaseGmsClient$LegacyClientCallbackAdapter
            r0.<init>(r1)
            r1.connect(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.zab():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.signin.zae
    public final void zac(com.google.android.gms.common.internal.IAccountAccessor r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.IInterface r0 = r2.getService()     // Catch: android.os.RemoteException -> L1b
            com.google.android.gms.signin.internal.zaf r0 = (com.google.android.gms.signin.internal.zaf) r0     // Catch: android.os.RemoteException -> L1b
            java.lang.Integer r1 = r2.zae     // Catch: android.os.RemoteException -> L1b
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: android.os.RemoteException -> L1b
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: android.os.RemoteException -> L1b
            int r1 = r1.intValue()     // Catch: android.os.RemoteException -> L1b
            r0.zaf(r3, r1, r4)     // Catch: android.os.RemoteException -> L1b
            return
        L1b:
            java.lang.String r3 = "SignInClientImpl"
            java.lang.String r4 = "Remote service probably died when saveDefaultAccount is called"
            android.util.Log.w(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.zac(com.google.android.gms.common.internal.IAccountAccessor, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.signin.zae
    public final void zad(com.google.android.gms.signin.internal.zae r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Expecting a valid ISignInCallbacks"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8, r0)
            r0 = 1
            r1 = 0
            com.google.android.gms.common.internal.ClientSettings r2 = r7.zac     // Catch: android.os.RemoteException -> L4a
            android.accounts.Account r2 = r2.getAccountOrDefault()     // Catch: android.os.RemoteException -> L4a
            java.lang.String r3 = "<<default account>>"
            java.lang.String r4 = r2.name     // Catch: android.os.RemoteException -> L4a
            boolean r3 = r3.equals(r4)     // Catch: android.os.RemoteException -> L4a
            if (r3 == 0) goto L29
            android.content.Context r3 = r7.getContext()     // Catch: android.os.RemoteException -> L4a
            com.google.android.gms.auth.api.signin.internal.Storage r3 = com.google.android.gms.auth.api.signin.internal.Storage.getInstance(r3)     // Catch: android.os.RemoteException -> L4a
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r3 = r3.getSavedDefaultGoogleSignInAccount()     // Catch: android.os.RemoteException -> L4a
            goto L2a
        L29:
            r3 = r1
        L2a:
            com.google.android.gms.common.internal.zat r4 = new com.google.android.gms.common.internal.zat     // Catch: android.os.RemoteException -> L4a
            java.lang.Integer r5 = r7.zae     // Catch: android.os.RemoteException -> L4a
            java.lang.Object r5 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)     // Catch: android.os.RemoteException -> L4a
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: android.os.RemoteException -> L4a
            int r5 = r5.intValue()     // Catch: android.os.RemoteException -> L4a
            r4.<init>(r2, r5, r3)     // Catch: android.os.RemoteException -> L4a
            android.os.IInterface r2 = r7.getService()     // Catch: android.os.RemoteException -> L4a
            com.google.android.gms.signin.internal.zaf r2 = (com.google.android.gms.signin.internal.zaf) r2     // Catch: android.os.RemoteException -> L4a
            com.google.android.gms.signin.internal.zai r3 = new com.google.android.gms.signin.internal.zai     // Catch: android.os.RemoteException -> L4a
            r3.<init>(r0, r4)     // Catch: android.os.RemoteException -> L4a
            r2.zag(r3, r8)     // Catch: android.os.RemoteException -> L4a
            return
        L4a:
            r2 = move-exception
            java.lang.String r3 = "Remote service probably died when signIn is called"
            java.lang.String r4 = "SignInClientImpl"
            android.util.Log.w(r4, r3)
            com.google.android.gms.signin.internal.zak r3 = new com.google.android.gms.signin.internal.zak     // Catch: android.os.RemoteException -> L62
            com.google.android.gms.common.ConnectionResult r5 = new com.google.android.gms.common.ConnectionResult     // Catch: android.os.RemoteException -> L62
            r6 = 8
            r5.<init>(r6, r1)     // Catch: android.os.RemoteException -> L62
            r3.<init>(r0, r5, r1)     // Catch: android.os.RemoteException -> L62
            r8.zab(r3)     // Catch: android.os.RemoteException -> L62
            return
        L62:
            java.lang.String r8 = "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException."
            android.util.Log.wtf(r4, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.internal.SignInClientImpl.zad(com.google.android.gms.signin.internal.zae):void");
    }
}
