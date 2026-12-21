package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzkd implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzke zza;
    private volatile boolean zzb;
    private volatile zzew zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected zzkd(com.google.android.gms.measurement.internal.zzke r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.<init>(com.google.android.gms.measurement.internal.zzke):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zza(com.google.android.gms.measurement.internal.zzkd r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            r1.zzb = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.zza(com.google.android.gms.measurement.internal.zzkd, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(android.os.Bundle r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r3 = "MeasurementServiceConnection.onConnected"
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r3)
            monitor-enter(r2)
            com.google.android.gms.measurement.internal.zzew r3 = r2.zzc     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.zzew r3 = r2.zzc     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            android.os.IInterface r3 = r3.getService()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.zzeq r3 = (com.google.android.gms.measurement.internal.zzeq) r3     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.zzke r0 = r2.zza     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.zzka r1 = new com.google.android.gms.measurement.internal.zzka     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            r0.zzp(r1)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
            goto L31
        L29:
            r3 = move-exception
            goto L33
        L2b:
            r3 = 0
            r2.zzc = r3     // Catch: java.lang.Throwable -> L29
            r3 = 0
            r2.zzb = r3     // Catch: java.lang.Throwable -> L29
        L31:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            return
        L33:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.onConnected(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(com.google.android.gms.common.ConnectionResult r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "MeasurementServiceConnection.onConnectionFailed"
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)
            com.google.android.gms.measurement.internal.zzke r0 = r2.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzl()
            if (r0 == 0) goto L1d
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzk()
            java.lang.String r1 = "Service connection failed"
            r0.zzb(r1, r3)
        L1d:
            monitor-enter(r2)
            r3 = 0
            r2.zzb = r3     // Catch: java.lang.Throwable -> L36
            r3 = 0
            r2.zzc = r3     // Catch: java.lang.Throwable -> L36
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzke r3 = r2.zza
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs
            com.google.android.gms.measurement.internal.zzgh r3 = r3.zzaz()
            com.google.android.gms.measurement.internal.zzkc r0 = new com.google.android.gms.measurement.internal.zzkc
            r0.<init>(r2)
            r3.zzp(r0)
            return
        L36:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.onConnectionFailed(com.google.android.gms.common.ConnectionResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = "MeasurementServiceConnection.onConnectionSuspended"
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r2)
            com.google.android.gms.measurement.internal.zzke r2 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzc()
            java.lang.String r0 = "Service connection suspended"
            r2.zza(r0)
            com.google.android.gms.measurement.internal.zzke r2 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs
            com.google.android.gms.measurement.internal.zzgh r2 = r2.zzaz()
            com.google.android.gms.measurement.internal.zzkb r0 = new com.google.android.gms.measurement.internal.zzkb
            r0.<init>(r1)
            r2.zzp(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.onConnectionSuspended(int):void");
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
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r4 = "MeasurementServiceConnection.onServiceConnected"
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r4)
            monitor-enter(r3)
            r4 = 0
            if (r5 != 0) goto L23
            r3.zzb = r4     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzke r4 = r3.zza     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzgk r4 = r4.zzs     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzd()     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = "Service connected with null binder"
            r4.zza(r5)     // Catch: java.lang.Throwable -> L68
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L68
            return
        L23:
            r0 = 0
            java.lang.String r1 = r5.getInterfaceDescriptor()     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IMeasurementService"
            boolean r2 = r2.equals(r1)     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            if (r2 == 0) goto L56
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IMeasurementService"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            boolean r2 = r1 instanceof com.google.android.gms.measurement.internal.zzeq     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            if (r2 == 0) goto L3e
            com.google.android.gms.measurement.internal.zzeq r1 = (com.google.android.gms.measurement.internal.zzeq) r1     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
        L3c:
            r0 = r1
            goto L44
        L3e:
            com.google.android.gms.measurement.internal.zzeo r1 = new com.google.android.gms.measurement.internal.zzeo     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            goto L3c
        L44:
            com.google.android.gms.measurement.internal.zzke r5 = r3.zza     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzj()     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            java.lang.String r1 = "Bound to IMeasurementService interface"
            r5.zza(r1)     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            goto L7b
        L56:
            com.google.android.gms.measurement.internal.zzke r5 = r3.zza     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzd()     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            java.lang.String r2 = "Got binder with a wrong descriptor"
            r5.zzb(r2, r1)     // Catch: java.lang.Throwable -> L68 android.os.RemoteException -> L6a
            goto L7b
        L68:
            r4 = move-exception
            goto La7
        L6a:
            com.google.android.gms.measurement.internal.zzke r5 = r3.zza     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzd()     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = "Service connect failed to get IMeasurementService"
            r5.zza(r1)     // Catch: java.lang.Throwable -> L68
        L7b:
            if (r0 != 0) goto L95
            r3.zzb = r4     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.common.stats.ConnectionTracker r4 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            com.google.android.gms.measurement.internal.zzke r5 = r3.zza     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            android.content.Context r5 = r5.zzau()     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            com.google.android.gms.measurement.internal.zzke r0 = r3.zza     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            com.google.android.gms.measurement.internal.zzkd r0 = com.google.android.gms.measurement.internal.zzke.zzi(r0)     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            r4.unbindService(r5, r0)     // Catch: java.lang.Throwable -> L68 java.lang.IllegalArgumentException -> La5
            goto La5
        L95:
            com.google.android.gms.measurement.internal.zzke r4 = r3.zza     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzgk r4 = r4.zzs     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzgh r4 = r4.zzaz()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.measurement.internal.zzjy r5 = new com.google.android.gms.measurement.internal.zzjy     // Catch: java.lang.Throwable -> L68
            r5.<init>(r3, r0)     // Catch: java.lang.Throwable -> L68
            r4.zzp(r5)     // Catch: java.lang.Throwable -> L68
        La5:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L68
            return
        La7:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L68
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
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
    public final void onServiceDisconnected(android.content.ComponentName r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "MeasurementServiceConnection.onServiceDisconnected"
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)
            com.google.android.gms.measurement.internal.zzke r0 = r2.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzc()
            java.lang.String r1 = "Service disconnected"
            r0.zza(r1)
            com.google.android.gms.measurement.internal.zzke r0 = r2.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            com.google.android.gms.measurement.internal.zzjz r1 = new com.google.android.gms.measurement.internal.zzjz
            r1.<init>(r2, r3)
            r0.zzp(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.onServiceDisconnected(android.content.ComponentName):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzb(android.content.Intent r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzke r0 = r4.zza
            r0.zzg()
            com.google.android.gms.measurement.internal.zzke r0 = r4.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            android.content.Context r0 = r0.zzau()
            com.google.android.gms.common.stats.ConnectionTracker r1 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()
            monitor-enter(r4)
            boolean r2 = r4.zzb     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L2e
            com.google.android.gms.measurement.internal.zzke r5 = r4.zza     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzj()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = "Connection attempt already in progress"
            r5.zza(r0)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            return
        L2e:
            com.google.android.gms.measurement.internal.zzke r2 = r4.zza     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzj()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = "Using local app measurement service"
            r2.zza(r3)     // Catch: java.lang.Throwable -> L4f
            r2 = 1
            r4.zzb = r2     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzke r2 = r4.zza     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.measurement.internal.zzkd r2 = com.google.android.gms.measurement.internal.zzke.zzi(r2)     // Catch: java.lang.Throwable -> L4f
            r3 = 129(0x81, float:1.81E-43)
            r1.bindService(r0, r5, r2, r3)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            return
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.zzb(android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzc() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzke r0 = r3.zza
            r0.zzg()
            com.google.android.gms.measurement.internal.zzke r0 = r3.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            android.content.Context r0 = r0.zzau()
            monitor-enter(r3)
            boolean r1 = r3.zzb     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L2a
            com.google.android.gms.measurement.internal.zzke r0 = r3.zza     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = "Connection attempt already in progress"
            r0.zza(r1)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7c
            return
        L2a:
            com.google.android.gms.measurement.internal.zzew r1 = r3.zzc     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L51
            com.google.android.gms.measurement.internal.zzew r1 = r3.zzc     // Catch: java.lang.Throwable -> L7c
            boolean r1 = r1.isConnecting()     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L3e
            com.google.android.gms.measurement.internal.zzew r1 = r3.zzc     // Catch: java.lang.Throwable -> L7c
            boolean r1 = r1.isConnected()     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L51
        L3e:
            com.google.android.gms.measurement.internal.zzke r0 = r3.zza     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = "Already awaiting connection attempt"
            r0.zza(r1)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7c
            return
        L51:
            com.google.android.gms.measurement.internal.zzew r1 = new com.google.android.gms.measurement.internal.zzew     // Catch: java.lang.Throwable -> L7c
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L7c
            r1.<init>(r0, r2, r3, r3)     // Catch: java.lang.Throwable -> L7c
            r3.zzc = r1     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzke r0 = r3.zza     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = "Connecting to remote service"
            r0.zza(r1)     // Catch: java.lang.Throwable -> L7c
            r0 = 1
            r3.zzb = r0     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzew r0 = r3.zzc     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L7c
            com.google.android.gms.measurement.internal.zzew r0 = r3.zzc     // Catch: java.lang.Throwable -> L7c
            r0.checkAvailabilityAndConnect()     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7c
            return
        L7c:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.zzc():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzd() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzew r0 = r1.zzc
            if (r0 == 0) goto L1e
            com.google.android.gms.measurement.internal.zzew r0 = r1.zzc
            boolean r0 = r0.isConnected()
            if (r0 != 0) goto L19
            com.google.android.gms.measurement.internal.zzew r0 = r1.zzc
            boolean r0 = r0.isConnecting()
            if (r0 == 0) goto L1e
        L19:
            com.google.android.gms.measurement.internal.zzew r0 = r1.zzc
            r0.disconnect()
        L1e:
            r0 = 0
            r1.zzc = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.zzd():void");
    }
}
