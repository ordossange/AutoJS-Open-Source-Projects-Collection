package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzex implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ Object zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzfa zzf;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzex(com.google.android.gms.measurement.internal.zzfa r2, int r3, java.lang.String r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzf = r2
            r1.zza = r3
            r1.zzb = r4
            r1.zzc = r5
            r1.zzd = r6
            r1.zze = r7
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzex.<init>(com.google.android.gms.measurement.internal.zzfa, int, java.lang.String, java.lang.Object, java.lang.Object, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfa r0 = r10.zzf
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfp r0 = r0.zzm()
            boolean r1 = r0.zzx()
            if (r1 == 0) goto Laf
            com.google.android.gms.measurement.internal.zzfa r1 = r10.zzf
            char r2 = com.google.android.gms.measurement.internal.zzfa.zza(r1)
            if (r2 != 0) goto L40
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            com.google.android.gms.measurement.internal.zzag r1 = r1.zzf()
            boolean r1 = r1.zzy()
            if (r1 == 0) goto L34
            com.google.android.gms.measurement.internal.zzfa r1 = r10.zzf
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            r2.zzaw()
            r2 = 67
            com.google.android.gms.measurement.internal.zzfa.zzs(r1, r2)
            goto L40
        L34:
            com.google.android.gms.measurement.internal.zzfa r1 = r10.zzf
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            r2.zzaw()
            r2 = 99
            com.google.android.gms.measurement.internal.zzfa.zzs(r1, r2)
        L40:
            com.google.android.gms.measurement.internal.zzfa r1 = r10.zzf
            long r2 = com.google.android.gms.measurement.internal.zzfa.zzb(r1)
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L5b
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            com.google.android.gms.measurement.internal.zzag r2 = r2.zzf()
            r2.zzh()
            r2 = 64000(0xfa00, double:3.162E-319)
            com.google.android.gms.measurement.internal.zzfa.zzr(r1, r2)
        L5b:
            int r1 = r10.zza
            java.lang.String r2 = "01VDIWEA?"
            char r1 = r2.charAt(r1)
            com.google.android.gms.measurement.internal.zzfa r2 = r10.zzf
            char r3 = com.google.android.gms.measurement.internal.zzfa.zza(r2)
            long r4 = com.google.android.gms.measurement.internal.zzfa.zzb(r2)
            java.lang.String r2 = r10.zzb
            java.lang.Object r6 = r10.zzc
            java.lang.Object r7 = r10.zzd
            java.lang.Object r8 = r10.zze
            r9 = 1
            java.lang.String r2 = com.google.android.gms.measurement.internal.zzfa.zzo(r9, r2, r6, r7, r8)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "2"
            r6.<init>(r7)
            r6.append(r1)
            r6.append(r3)
            r6.append(r4)
            java.lang.String r1 = ":"
            r6.append(r1)
            r6.append(r2)
            java.lang.String r1 = r6.toString()
            int r2 = r1.length()
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 <= r3) goto La5
            java.lang.String r1 = r10.zzb
            r2 = 0
            java.lang.String r1 = r1.substring(r2, r3)
        La5:
            com.google.android.gms.measurement.internal.zzfn r0 = r0.zzb
            if (r0 == 0) goto Lae
            r2 = 1
            r0.zzb(r1, r2)
        Lae:
            return
        Laf:
            com.google.android.gms.measurement.internal.zzfa r0 = r10.zzf
            java.lang.String r0 = r0.zzq()
            java.lang.String r1 = "Persisted config not initialized. Not logging error/warn"
            r2 = 6
            android.util.Log.println(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzex.run():void");
    }
}
