package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzcx extends zzdt {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ Bundle zzd;
    final /* synthetic */ zzee zze;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzcx(com.google.android.gms.internal.measurement.zzee r2, java.lang.String r3, java.lang.String r4, android.content.Context r5, android.os.Bundle r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zze = r2
            r1.zza = r3
            r1.zzb = r4
            r1.zzc = r5
            r1.zzd = r6
            r3 = 1
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzcx.<init>(com.google.android.gms.internal.measurement.zzee, java.lang.String, java.lang.String, android.content.Context, android.os.Bundle):void");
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
    public final void zza() {
        /*
            r15 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.google.android.gms.measurement.dynamite"
            r1 = 0
            r2 = 1
            com.google.android.gms.internal.measurement.zzee r3 = r15.zze     // Catch: java.lang.Exception -> L8a
            java.lang.String r4 = r15.zza     // Catch: java.lang.Exception -> L8a
            java.lang.String r5 = r15.zzb     // Catch: java.lang.Exception -> L8a
            boolean r3 = com.google.android.gms.internal.measurement.zzee.zzQ(r3, r4, r5)     // Catch: java.lang.Exception -> L8a
            if (r3 == 0) goto L23
            java.lang.String r3 = r15.zzb     // Catch: java.lang.Exception -> L8a
            java.lang.String r4 = r15.zza     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzee r5 = r15.zze     // Catch: java.lang.Exception -> L8a
            java.lang.String r5 = com.google.android.gms.internal.measurement.zzee.zzi(r5)     // Catch: java.lang.Exception -> L8a
            r12 = r3
            r11 = r4
            r10 = r5
            goto L27
        L23:
            r3 = 0
            r10 = r3
            r11 = r10
            r12 = r11
        L27:
            android.content.Context r3 = r15.zzc     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzee r3 = r15.zze     // Catch: java.lang.Exception -> L8a
            android.content.Context r4 = r15.zzc     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzcc r4 = r3.zzf(r4, r2)     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzee.zzr(r3, r4)     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzee r3 = r15.zze     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzcc r3 = com.google.android.gms.internal.measurement.zzee.zze(r3)     // Catch: java.lang.Exception -> L8a
            if (r3 != 0) goto L4b
            com.google.android.gms.internal.measurement.zzee r0 = r15.zze     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = com.google.android.gms.internal.measurement.zzee.zzi(r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String r3 = "Failed to connect to measurement client."
            android.util.Log.w(r0, r3)     // Catch: java.lang.Exception -> L8a
            return
        L4b:
            android.content.Context r3 = r15.zzc     // Catch: java.lang.Exception -> L8a
            int r3 = com.google.android.gms.dynamite.DynamiteModule.getLocalVersion(r3, r0)     // Catch: java.lang.Exception -> L8a
            android.content.Context r4 = r15.zzc     // Catch: java.lang.Exception -> L8a
            int r0 = com.google.android.gms.dynamite.DynamiteModule.getRemoteVersion(r4, r0)     // Catch: java.lang.Exception -> L8a
            int r4 = java.lang.Math.max(r3, r0)     // Catch: java.lang.Exception -> L8a
            if (r0 >= r3) goto L5f
            r9 = r2
            goto L60
        L5f:
            r9 = r1
        L60:
            com.google.android.gms.internal.measurement.zzcl r0 = new com.google.android.gms.internal.measurement.zzcl     // Catch: java.lang.Exception -> L8a
            long r7 = (long) r4     // Catch: java.lang.Exception -> L8a
            android.os.Bundle r13 = r15.zzd     // Catch: java.lang.Exception -> L8a
            android.content.Context r3 = r15.zzc     // Catch: java.lang.Exception -> L8a
            java.lang.String r14 = com.google.android.gms.measurement.internal.zzgc.zza(r3)     // Catch: java.lang.Exception -> L8a
            r5 = 64000(0xfa00, double:3.162E-319)
            r4 = r0
            r4.<init>(r5, r7, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzee r3 = r15.zze     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzcc r3 = com.google.android.gms.internal.measurement.zzee.zze(r3)     // Catch: java.lang.Exception -> L8a
            java.lang.Object r3 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.internal.measurement.zzcc r3 = (com.google.android.gms.internal.measurement.zzcc) r3     // Catch: java.lang.Exception -> L8a
            android.content.Context r4 = r15.zzc     // Catch: java.lang.Exception -> L8a
            com.google.android.gms.dynamic.IObjectWrapper r4 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r4)     // Catch: java.lang.Exception -> L8a
            long r5 = r15.zzh     // Catch: java.lang.Exception -> L8a
            r3.initialize(r4, r0, r5)     // Catch: java.lang.Exception -> L8a
            return
        L8a:
            r0 = move-exception
            com.google.android.gms.internal.measurement.zzee r3 = r15.zze
            com.google.android.gms.internal.measurement.zzee.zzs(r3, r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzcx.zza():void");
    }
}
