package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfr implements ServiceConnection {
    final /* synthetic */ zzfs zza;
    private final String zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzfr(com.google.android.gms.measurement.internal.zzfs r2, java.lang.String r3) {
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
            r1.zzb = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfr.<init>(com.google.android.gms.measurement.internal.zzfs, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.lang.String zza(com.google.android.gms.measurement.internal.zzfr r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.zzb
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfr.zza(com.google.android.gms.measurement.internal.zzfr):java.lang.String");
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
    public final void onServiceConnected(android.content.ComponentName r2, android.os.IBinder r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L54
            com.google.android.gms.internal.measurement.zzbr r2 = com.google.android.gms.internal.measurement.zzbq.zzb(r3)     // Catch: java.lang.RuntimeException -> L41
            if (r2 != 0) goto L1f
            com.google.android.gms.measurement.internal.zzfs r2 = r1.zza     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zza     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzk()     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r3 = "Install Referrer Service implementation was not found"
            r2.zza(r3)     // Catch: java.lang.RuntimeException -> L41
            return
        L1f:
            com.google.android.gms.measurement.internal.zzfs r3 = r1.zza     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zza     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzj()     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r0 = "Install Referrer Service connected"
            r3.zza(r0)     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzfs r3 = r1.zza     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zza     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzgh r3 = r3.zzaz()     // Catch: java.lang.RuntimeException -> L41
            com.google.android.gms.measurement.internal.zzfq r0 = new com.google.android.gms.measurement.internal.zzfq     // Catch: java.lang.RuntimeException -> L41
            r0.<init>(r1, r2, r1)     // Catch: java.lang.RuntimeException -> L41
            r3.zzp(r0)     // Catch: java.lang.RuntimeException -> L41
            return
        L41:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzfs r3 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zza
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.String r0 = "Exception occurred while calling Install Referrer API"
            r3.zzb(r0, r2)
            return
        L54:
            com.google.android.gms.measurement.internal.zzfs r2 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zza
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzk()
            java.lang.String r3 = "Install Referrer connection returned with null binder"
            r2.zza(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfr.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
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
    public final void onServiceDisconnected(android.content.ComponentName r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfs r2 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zza
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzj()
            java.lang.String r0 = "Install Referrer Service disconnected"
            r2.zza(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfr.onServiceDisconnected(android.content.ComponentName):void");
    }
}
