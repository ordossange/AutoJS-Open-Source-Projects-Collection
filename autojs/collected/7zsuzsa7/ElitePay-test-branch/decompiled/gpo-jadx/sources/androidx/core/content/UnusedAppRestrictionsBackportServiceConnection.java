package androidx.core.content;

import android.content.Context;
import android.content.ServiceConnection;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes.dex */
class UnusedAppRestrictionsBackportServiceConnection implements ServiceConnection {
    private final Context mContext;
    private boolean mHasBoundService;
    ResolvableFuture<Integer> mResultFuture;
    IUnusedAppRestrictionsBackportService mUnusedAppRestrictionsService;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    UnusedAppRestrictionsBackportServiceConnection(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.mUnusedAppRestrictionsService = r0
            r0 = 0
            r1.mHasBoundService = r0
            r1.mContext = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.ServiceConnection
    public void onServiceConnected(android.content.ComponentName r2, android.os.IBinder r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService r2 = androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService.Stub.asInterface(r3)
            r1.mUnusedAppRestrictionsService = r2
            androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback r3 = r1.getBackportCallback()     // Catch: android.os.RemoteException -> L13
            r2.isPermissionRevocationEnabledForApp(r3)     // Catch: android.os.RemoteException -> L13
            goto L1d
        L13:
            androidx.concurrent.futures.ResolvableFuture<java.lang.Integer> r2 = r1.mResultFuture
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.set(r3)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(android.content.ComponentName r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            r1.mUnusedAppRestrictionsService = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.onServiceDisconnected(android.content.ComponentName):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void connectAndFetchResult(androidx.concurrent.futures.ResolvableFuture<java.lang.Integer> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mHasBoundService
            if (r0 != 0) goto L29
            r0 = 1
            r2.mHasBoundService = r0
            r2.mResultFuture = r3
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r1 = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService"
            r3.<init>(r1)
            android.content.Context r1 = r2.mContext
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r1 = androidx.core.content.PackageManagerCompat.getPermissionRevocationVerifierApp(r1)
            android.content.Intent r3 = r3.setPackage(r1)
            android.content.Context r1 = r2.mContext
            r1.bindService(r3, r2, r0)
            return
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Each UnusedAppRestrictionsBackportServiceConnection can only be bound once."
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.connectAndFetchResult(androidx.concurrent.futures.ResolvableFuture):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disconnectFromService() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mHasBoundService
            if (r0 == 0) goto L12
            r0 = 0
            r2.mHasBoundService = r0
            android.content.Context r0 = r2.mContext
            r0.unbindService(r2)
            return
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "bindService must be called before unbind"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.disconnectFromService():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback getBackportCallback() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1 r0 = new androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.getBackportCallback():androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback");
    }
}
