package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfn {
    final String zza;
    final /* synthetic */ zzfp zzb;
    private final String zzc;
    private final String zzd;
    private final long zze;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzfn(com.google.android.gms.measurement.internal.zzfp r2, java.lang.String r3, long r4, com.google.android.gms.measurement.internal.zzfm r6) {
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
            java.lang.String r2 = "health_monitor"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r2)
            r2 = 0
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r2)
            java.lang.String r2 = "health_monitor:start"
            r1.zza = r2
            java.lang.String r2 = "health_monitor:count"
            r1.zzc = r2
            java.lang.String r2 = "health_monitor:value"
            r1.zzd = r2
            r1.zze = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfn.<init>(com.google.android.gms.measurement.internal.zzfp, java.lang.String, long, com.google.android.gms.measurement.internal.zzfm):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final long zzc() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfp r0 = r4.zzb
            android.content.SharedPreferences r0 = r0.zza()
            java.lang.String r1 = r4.zza
            r2 = 0
            long r0 = r0.getLong(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfn.zzc():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzd() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfp r0 = r4.zzb
            r0.zzg()
            com.google.android.gms.measurement.internal.zzfp r0 = r4.zzb
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.common.util.Clock r0 = r0.zzav()
            long r0 = r0.currentTimeMillis()
            com.google.android.gms.measurement.internal.zzfp r2 = r4.zzb
            android.content.SharedPreferences r2 = r2.zza()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = r4.zzc
            r2.remove(r3)
            java.lang.String r3 = r4.zzd
            r2.remove(r3)
            java.lang.String r3 = r4.zza
            r2.putLong(r3, r0)
            r2.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfn.zzd():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final android.util.Pair zza() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfp r0 = r8.zzb
            r0.zzg()
            com.google.android.gms.measurement.internal.zzfp r0 = r8.zzb
            r0.zzg()
            long r0 = r8.zzc()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L1e
            r8.zzd()
            r0 = r2
            goto L2f
        L1e:
            com.google.android.gms.measurement.internal.zzfp r4 = r8.zzb
            com.google.android.gms.measurement.internal.zzgk r4 = r4.zzs
            com.google.android.gms.common.util.Clock r4 = r4.zzav()
            long r4 = r4.currentTimeMillis()
            long r0 = r0 - r4
            long r0 = java.lang.Math.abs(r0)
        L2f:
            long r4 = r8.zze
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r7 = 0
            if (r6 >= 0) goto L37
            return r7
        L37:
            long r4 = r4 + r4
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L40
            r8.zzd()
            return r7
        L40:
            com.google.android.gms.measurement.internal.zzfp r0 = r8.zzb
            android.content.SharedPreferences r0 = r0.zza()
            java.lang.String r1 = r8.zzd
            java.lang.String r0 = ucu082.iVZTT7.cO4yr1.getString(r0, r1, r7)
            com.google.android.gms.measurement.internal.zzfp r1 = r8.zzb
            android.content.SharedPreferences r1 = r1.zza()
            java.lang.String r4 = r8.zzc
            long r4 = r1.getLong(r4, r2)
            r8.zzd()
            if (r0 == 0) goto L6c
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 > 0) goto L62
            goto L6c
        L62:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            r1.<init>(r0, r2)
            return r1
        L6c:
            android.util.Pair r0 = com.google.android.gms.measurement.internal.zzfp.zza
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfn.zza():android.util.Pair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzb(java.lang.String r8, long r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfp r9 = r7.zzb
            r9.zzg()
            long r9 = r7.zzc()
            r0 = 0
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 != 0) goto L17
            r7.zzd()
        L17:
            if (r8 != 0) goto L1b
            java.lang.String r8 = ""
        L1b:
            com.google.android.gms.measurement.internal.zzfp r9 = r7.zzb
            android.content.SharedPreferences r9 = r9.zza()
            java.lang.String r10 = r7.zzc
            long r9 = r9.getLong(r10, r0)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r1 = 1
            if (r0 > 0) goto L45
            com.google.android.gms.measurement.internal.zzfp r9 = r7.zzb
            android.content.SharedPreferences r9 = r9.zza()
            android.content.SharedPreferences$Editor r9 = r9.edit()
            java.lang.String r10 = r7.zzd
            r9.putString(r10, r8)
            java.lang.String r8 = r7.zzc
            r9.putLong(r8, r1)
            r9.apply()
            return
        L45:
            com.google.android.gms.measurement.internal.zzfp r0 = r7.zzb
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzlt r0 = r0.zzv()
            java.security.SecureRandom r0 = r0.zzG()
            long r3 = r0.nextLong()
            long r9 = r9 + r1
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r5 = r0 / r9
            com.google.android.gms.measurement.internal.zzfp r2 = r7.zzb
            android.content.SharedPreferences r2 = r2.zza()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            long r0 = r0 & r3
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L71
            java.lang.String r0 = r7.zzd
            r2.putString(r0, r8)
        L71:
            java.lang.String r8 = r7.zzc
            r2.putLong(r8, r9)
            r2.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfn.zzb(java.lang.String, long):void");
    }
}
