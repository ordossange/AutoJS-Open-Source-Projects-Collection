package com.google.android.gms.common.internal;

import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzf extends zza {
    public final IBinder zze;
    final /* synthetic */ BaseGmsClient zzf;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzf(com.google.android.gms.common.internal.BaseGmsClient r2, int r3, android.os.IBinder r4, android.os.Bundle r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzf = r2
            r1.<init>(r2, r3, r5)
            r1.zze = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzf.<init>(com.google.android.gms.common.internal.BaseGmsClient, int, android.os.IBinder, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.zza
    protected final void zzb(com.google.android.gms.common.ConnectionResult r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.BaseGmsClient r0 = r1.zzf
            com.google.android.gms.common.internal.BaseGmsClient$BaseOnConnectionFailedListener r0 = com.google.android.gms.common.internal.BaseGmsClient.zzc(r0)
            if (r0 == 0) goto L16
            com.google.android.gms.common.internal.BaseGmsClient r0 = r1.zzf
            com.google.android.gms.common.internal.BaseGmsClient$BaseOnConnectionFailedListener r0 = com.google.android.gms.common.internal.BaseGmsClient.zzc(r0)
            r0.onConnectionFailed(r2)
        L16:
            com.google.android.gms.common.internal.BaseGmsClient r0 = r1.zzf
            r0.onConnectionFailed(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzf.zzb(com.google.android.gms.common.ConnectionResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.zza
    protected final boolean zzd() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "GmsClient"
            r1 = 0
            android.os.IBinder r2 = r6.zze     // Catch: android.os.RemoteException -> L78
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch: android.os.RemoteException -> L78
            java.lang.String r2 = r2.getInterfaceDescriptor()     // Catch: android.os.RemoteException -> L78
            com.google.android.gms.common.internal.BaseGmsClient r3 = r6.zzf
            java.lang.String r3 = r3.getServiceDescriptor()
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L3d
            com.google.android.gms.common.internal.BaseGmsClient r3 = r6.zzf
            java.lang.String r3 = r3.getServiceDescriptor()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "service descriptor mismatch: "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = " vs. "
            r4.append(r3)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            android.util.Log.w(r0, r2)
            return r1
        L3d:
            com.google.android.gms.common.internal.BaseGmsClient r0 = r6.zzf
            android.os.IBinder r2 = r6.zze
            android.os.IInterface r0 = r0.createServiceInterface(r2)
            if (r0 == 0) goto L77
            com.google.android.gms.common.internal.BaseGmsClient r2 = r6.zzf
            r3 = 2
            r4 = 4
            boolean r2 = com.google.android.gms.common.internal.BaseGmsClient.zzn(r2, r3, r4, r0)
            if (r2 != 0) goto L5a
            com.google.android.gms.common.internal.BaseGmsClient r2 = r6.zzf
            r3 = 3
            boolean r0 = com.google.android.gms.common.internal.BaseGmsClient.zzn(r2, r3, r4, r0)
            if (r0 == 0) goto L77
        L5a:
            com.google.android.gms.common.internal.BaseGmsClient r0 = r6.zzf
            r1 = 0
            com.google.android.gms.common.internal.BaseGmsClient.zzg(r0, r1)
            com.google.android.gms.common.internal.BaseGmsClient r0 = r6.zzf
            android.os.Bundle r0 = r0.getConnectionHint()
            com.google.android.gms.common.internal.BaseGmsClient r1 = r6.zzf
            com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks r2 = com.google.android.gms.common.internal.BaseGmsClient.zzb(r1)
            if (r2 == 0) goto L75
            com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks r1 = com.google.android.gms.common.internal.BaseGmsClient.zzb(r1)
            r1.onConnected(r0)
        L75:
            r0 = 1
            return r0
        L77:
            return r1
        L78:
            java.lang.String r2 = "service probably died"
            android.util.Log.w(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzf.zzd():boolean");
    }
}
