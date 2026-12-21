package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzdr extends zzdt {
    final /* synthetic */ Long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Bundle zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;
    final /* synthetic */ zzee zzg;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzdr(com.google.android.gms.internal.measurement.zzee r2, java.lang.Long r3, java.lang.String r4, java.lang.String r5, android.os.Bundle r6, boolean r7, boolean r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzg = r2
            r1.zza = r3
            r1.zzb = r4
            r1.zzc = r5
            r1.zzd = r6
            r1.zze = r7
            r1.zzf = r8
            r3 = 1
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzdr.<init>(com.google.android.gms.internal.measurement.zzee, java.lang.Long, java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws android.os.RemoteException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Long r0 = r10.zza
            if (r0 != 0) goto Lc
            long r0 = r10.zzh
            goto L10
        Lc:
            long r0 = r0.longValue()
        L10:
            r8 = r0
            com.google.android.gms.internal.measurement.zzee r0 = r10.zzg
            com.google.android.gms.internal.measurement.zzcc r0 = com.google.android.gms.internal.measurement.zzee.zze(r0)
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            r2 = r0
            com.google.android.gms.internal.measurement.zzcc r2 = (com.google.android.gms.internal.measurement.zzcc) r2
            java.lang.String r3 = r10.zzb
            java.lang.String r4 = r10.zzc
            android.os.Bundle r5 = r10.zzd
            boolean r6 = r10.zze
            boolean r7 = r10.zzf
            r2.logEvent(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzdr.zza():void");
    }
}
