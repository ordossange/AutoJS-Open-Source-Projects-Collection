package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzo implements zzhk {
    public final com.google.android.gms.internal.measurement.zzci zza;
    final /* synthetic */ AppMeasurementDynamiteService zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzo(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r2, com.google.android.gms.internal.measurement.zzci r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzb = r2
            r1.<init>()
            r1.zza = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzo.<init>(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzci):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.measurement.internal.zzhk
    public final void interceptEvent(java.lang.String r7, java.lang.String r8, android.os.Bundle r9, long r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzci r0 = r6.zza     // Catch: android.os.RemoteException -> Lf
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.zze(r1, r2, r3, r4)     // Catch: android.os.RemoteException -> Lf
            return
        Lf:
            r7 = move-exception
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r8 = r6.zzb
            com.google.android.gms.measurement.internal.zzgk r8 = r8.zza
            if (r8 == 0) goto L23
            com.google.android.gms.measurement.internal.zzfa r8 = r8.zzay()
            com.google.android.gms.measurement.internal.zzey r8 = r8.zzk()
            java.lang.String r9 = "Event interceptor threw exception"
            r8.zzb(r9, r7)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzo.interceptEvent(java.lang.String, java.lang.String, android.os.Bundle, long):void");
    }
}
