package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfi extends BroadcastReceiver {
    static final String zza = "com.google.android.gms.measurement.internal.zzfi";
    private final zzll zzb;
    private boolean zzc;
    private boolean zzd;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfi.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzfi(com.google.android.gms.measurement.internal.zzll r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            r1.zzb = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfi.<init>(com.google.android.gms.measurement.internal.zzll):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.zzll zza(com.google.android.gms.measurement.internal.zzfi r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzll r1 = r1.zzb
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfi.zza(com.google.android.gms.measurement.internal.zzfi):com.google.android.gms.measurement.internal.zzll");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzll r2 = r1.zzb
            r2.zzB()
            java.lang.String r2 = r3.getAction()
            com.google.android.gms.measurement.internal.zzll r3 = r1.zzb
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzj()
            java.lang.String r0 = "NetworkBroadcastReceiver received action"
            r3.zzb(r0, r2)
            java.lang.String r3 = "android.net.conn.CONNECTIVITY_CHANGE"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L44
            com.google.android.gms.measurement.internal.zzll r2 = r1.zzb
            com.google.android.gms.measurement.internal.zzfg r2 = r2.zzl()
            boolean r2 = r2.zza()
            boolean r3 = r1.zzd
            if (r3 == r2) goto L43
            r1.zzd = r2
            com.google.android.gms.measurement.internal.zzll r3 = r1.zzb
            com.google.android.gms.measurement.internal.zzgh r3 = r3.zzaz()
            com.google.android.gms.measurement.internal.zzfh r0 = new com.google.android.gms.measurement.internal.zzfh
            r0.<init>(r1, r2)
            r3.zzp(r0)
        L43:
            return
        L44:
            com.google.android.gms.measurement.internal.zzll r3 = r1.zzb
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.String r0 = "NetworkBroadcastReceiver received unknown action"
            r3.zzb(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfi.onReceive(android.content.Context, android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzb() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            r0.zzB()
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            r0.zzg()
            boolean r0 = r3.zzc
            if (r0 == 0) goto L18
            return
        L18:
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            android.content.Context r0 = r0.zzau()
            android.content.IntentFilter r1 = new android.content.IntentFilter
            java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
            r1.<init>(r2)
            ucu082.mj6HR6.nrIo57.registerReceiver(r0, r3, r1)
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            com.google.android.gms.measurement.internal.zzfg r0 = r0.zzl()
            boolean r0 = r0.zza()
            r3.zzd = r0
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()
            boolean r1 = r3.zzd
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "Registering connectivity change receiver. Network connected"
            r0.zzb(r2, r1)
            r0 = 1
            r3.zzc = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfi.zzb():void");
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
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            r0.zzB()
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            r0.zzg()
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            r0.zzg()
            boolean r0 = r3.zzc
            if (r0 == 0) goto L4e
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()
            java.lang.String r1 = "Unregistering connectivity change receiver"
            r0.zza(r1)
            r0 = 0
            r3.zzc = r0
            r3.zzd = r0
            com.google.android.gms.measurement.internal.zzll r0 = r3.zzb
            android.content.Context r0 = r0.zzau()
            ucu082.mj6HR6.nrIo57.unregisterReceiver(r0, r3)     // Catch: java.lang.IllegalArgumentException -> L3e
            return
        L3e:
            r0 = move-exception
            com.google.android.gms.measurement.internal.zzll r1 = r3.zzb
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()
            java.lang.String r2 = "Failed to unregister the network broadcast receiver"
            r1.zzb(r2, r0)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfi.zzc():void");
    }
}
