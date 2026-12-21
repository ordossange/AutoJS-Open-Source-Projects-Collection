package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfp extends zzhe {
    static final Pair zza;
    public zzfn zzb;
    public final zzfl zzc;
    public final zzfl zzd;
    public final zzfo zze;
    public final zzfl zzf;
    public final zzfj zzg;
    public final zzfo zzh;
    public final zzfj zzi;
    public final zzfl zzj;
    public boolean zzk;
    public final zzfj zzl;
    public final zzfj zzm;
    public final zzfl zzn;
    public final zzfo zzo;
    public final zzfo zzp;
    public final zzfl zzq;
    public final zzfk zzr;
    private SharedPreferences zzt;
    private String zzu;
    private boolean zzv;
    private long zzw;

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
            android.util.Pair r0 = new android.util.Pair
            r1 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = ""
            r0.<init>(r2, r1)
            com.google.android.gms.measurement.internal.zzfp.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzfp(com.google.android.gms.measurement.internal.zzgk r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>(r6)
            com.google.android.gms.measurement.internal.zzfl r6 = new com.google.android.gms.measurement.internal.zzfl
            java.lang.String r0 = "session_timeout"
            r1 = 1800000(0x1b7740, double:8.89318E-318)
            r6.<init>(r5, r0, r1)
            r5.zzf = r6
            com.google.android.gms.measurement.internal.zzfj r6 = new com.google.android.gms.measurement.internal.zzfj
            java.lang.String r0 = "start_new_session"
            r1 = 1
            r6.<init>(r5, r0, r1)
            r5.zzg = r6
            com.google.android.gms.measurement.internal.zzfl r6 = new com.google.android.gms.measurement.internal.zzfl
            java.lang.String r0 = "last_pause_time"
            r1 = 0
            r6.<init>(r5, r0, r1)
            r5.zzj = r6
            com.google.android.gms.measurement.internal.zzfo r6 = new com.google.android.gms.measurement.internal.zzfo
            java.lang.String r0 = "non_personalized_ads"
            r3 = 0
            r6.<init>(r5, r0, r3)
            r5.zzh = r6
            com.google.android.gms.measurement.internal.zzfj r6 = new com.google.android.gms.measurement.internal.zzfj
            java.lang.String r0 = "allow_remote_dynamite"
            r4 = 0
            r6.<init>(r5, r0, r4)
            r5.zzi = r6
            com.google.android.gms.measurement.internal.zzfl r6 = new com.google.android.gms.measurement.internal.zzfl
            java.lang.String r0 = "first_open_time"
            r6.<init>(r5, r0, r1)
            r5.zzc = r6
            com.google.android.gms.measurement.internal.zzfl r6 = new com.google.android.gms.measurement.internal.zzfl
            java.lang.String r0 = "app_install_time"
            r6.<init>(r5, r0, r1)
            r5.zzd = r6
            com.google.android.gms.measurement.internal.zzfo r6 = new com.google.android.gms.measurement.internal.zzfo
            java.lang.String r0 = "app_instance_id"
            r6.<init>(r5, r0, r3)
            r5.zze = r6
            com.google.android.gms.measurement.internal.zzfj r6 = new com.google.android.gms.measurement.internal.zzfj
            java.lang.String r0 = "app_backgrounded"
            r6.<init>(r5, r0, r4)
            r5.zzl = r6
            com.google.android.gms.measurement.internal.zzfj r6 = new com.google.android.gms.measurement.internal.zzfj
            java.lang.String r0 = "deep_link_retrieval_complete"
            r6.<init>(r5, r0, r4)
            r5.zzm = r6
            com.google.android.gms.measurement.internal.zzfl r6 = new com.google.android.gms.measurement.internal.zzfl
            java.lang.String r0 = "deep_link_retrieval_attempts"
            r6.<init>(r5, r0, r1)
            r5.zzn = r6
            com.google.android.gms.measurement.internal.zzfo r6 = new com.google.android.gms.measurement.internal.zzfo
            java.lang.String r0 = "firebase_feature_rollouts"
            r6.<init>(r5, r0, r3)
            r5.zzo = r6
            com.google.android.gms.measurement.internal.zzfo r6 = new com.google.android.gms.measurement.internal.zzfo
            java.lang.String r0 = "deferred_attribution_cache"
            r6.<init>(r5, r0, r3)
            r5.zzp = r6
            com.google.android.gms.measurement.internal.zzfl r6 = new com.google.android.gms.measurement.internal.zzfl
            java.lang.String r0 = "deferred_attribution_cache_timestamp"
            r6.<init>(r5, r0, r1)
            r5.zzq = r6
            com.google.android.gms.measurement.internal.zzfk r6 = new com.google.android.gms.measurement.internal.zzfk
            java.lang.String r0 = "default_event_parameters"
            r6.<init>(r5, r0, r3)
            r5.zzr = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.<init>(com.google.android.gms.measurement.internal.zzgk):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final android.content.SharedPreferences zza() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzg()
            r1.zzu()
            android.content.SharedPreferences r0 = r1.zzt
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            android.content.SharedPreferences r0 = r1.zzt
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zza():android.content.SharedPreferences");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.measurement.internal.zzhe
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull.List({@org.checkerframework.checker.nullness.qual.EnsuresNonNull({"this.preferences"}), @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"this.monitoringSample"})})
    protected final void zzaA() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgk r0 = r9.zzs
            android.content.Context r0 = r0.zzau()
            java.lang.String r1 = "com.google.android.gms.measurement.prefs"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            r9.zzt = r0
            java.lang.String r1 = "has_been_opened"
            boolean r0 = r0.getBoolean(r1, r2)
            r9.zzk = r0
            if (r0 != 0) goto L2b
            android.content.SharedPreferences r0 = r9.zzt
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r2 = 1
            r0.putBoolean(r1, r2)
            r0.apply()
        L2b:
            com.google.android.gms.measurement.internal.zzfn r0 = new com.google.android.gms.measurement.internal.zzfn
            com.google.android.gms.measurement.internal.zzgk r1 = r9.zzs
            r1.zzf()
            com.google.android.gms.measurement.internal.zzem r1 = com.google.android.gms.measurement.internal.zzen.zzb
            r2 = 0
            java.lang.Object r1 = r1.zza(r2)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r3 = 0
            long r6 = java.lang.Math.max(r3, r1)
            r8 = 0
            java.lang.String r5 = "health_monitor"
            r3 = r0
            r4 = r9
            r3.<init>(r4, r5, r6, r8)
            r9.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzaA():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final android.util.Pair zzb(java.lang.String r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ""
            r6.zzg()
            com.google.android.gms.measurement.internal.zzgk r1 = r6.zzs
            com.google.android.gms.common.util.Clock r1 = r1.zzav()
            long r1 = r1.elapsedRealtime()
            java.lang.String r3 = r6.zzu
            if (r3 == 0) goto L2b
            long r4 = r6.zzw
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 < 0) goto L1f
            goto L2b
        L1f:
            android.util.Pair r7 = new android.util.Pair
            boolean r0 = r6.zzv
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.<init>(r3, r0)
            return r7
        L2b:
            com.google.android.gms.measurement.internal.zzgk r3 = r6.zzs
            com.google.android.gms.measurement.internal.zzag r3 = r3.zzf()
            com.google.android.gms.measurement.internal.zzem r4 = com.google.android.gms.measurement.internal.zzen.zza
            long r3 = r3.zzi(r7, r4)
            long r1 = r1 + r3
            r6.zzw = r1
            r7 = 1
            com.google.android.gms.ads.identifier.AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(r7)
            com.google.android.gms.measurement.internal.zzgk r7 = r6.zzs     // Catch: java.lang.Exception -> L59
            android.content.Context r7 = r7.zzau()     // Catch: java.lang.Exception -> L59
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r7 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r7)     // Catch: java.lang.Exception -> L59
            r6.zzu = r0     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = r7.getId()     // Catch: java.lang.Exception -> L59
            if (r1 == 0) goto L52
            r6.zzu = r1     // Catch: java.lang.Exception -> L59
        L52:
            boolean r7 = r7.isLimitAdTrackingEnabled()     // Catch: java.lang.Exception -> L59
            r6.zzv = r7     // Catch: java.lang.Exception -> L59
            goto L6b
        L59:
            r7 = move-exception
            com.google.android.gms.measurement.internal.zzgk r1 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzc()
            java.lang.String r2 = "Unable to get advertising id"
            r1.zzb(r2, r7)
            r6.zzu = r0
        L6b:
            r7 = 0
            com.google.android.gms.ads.identifier.AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(r7)
            android.util.Pair r7 = new android.util.Pair
            java.lang.String r0 = r6.zzu
            boolean r1 = r6.zzv
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r7.<init>(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzb(java.lang.String):android.util.Pair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final com.google.android.gms.measurement.internal.zzai zzc() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.zzg()
            android.content.SharedPreferences r0 = r3.zza()
            java.lang.String r1 = "consent_settings"
            java.lang.String r2 = "G1"
            java.lang.String r0 = ucu082.iVZTT7.cO4yr1.getString(r0, r1, r2)
            com.google.android.gms.measurement.internal.zzai r0 = com.google.android.gms.measurement.internal.zzai.zzb(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzc():com.google.android.gms.measurement.internal.zzai");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final java.lang.Boolean zzd() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.zzg()
            android.content.SharedPreferences r0 = r3.zza()
            java.lang.String r1 = "measurement_enabled"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L22
            android.content.SharedPreferences r0 = r3.zza()
            r2 = 1
            boolean r0 = r0.getBoolean(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L22:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzd():java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.measurement.internal.zzhe
    protected final boolean zzf() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzf():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzh(java.lang.Boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.zzg()
            android.content.SharedPreferences r0 = r2.zza()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "measurement_enabled"
            if (r3 == 0) goto L1c
            boolean r3 = r3.booleanValue()
            r0.putBoolean(r1, r3)
            goto L1f
        L1c:
            r0.remove(r1)
        L1f:
            r0.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzh(java.lang.Boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzi(boolean r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.zzg()
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()
            java.lang.String r1 = "App measurement setting deferred collection"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            r0.zzb(r1, r2)
            android.content.SharedPreferences r0 = r3.zza()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "deferred_analytics_collection"
            r0.putBoolean(r1, r4)
            r0.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzi(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzj() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = r2.zzt
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.String r1 = "deferred_analytics_collection"
            boolean r0 = r0.contains(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzj():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzk(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzfl r0 = r2.zzf
            long r0 = r0.zza()
            long r3 = r3 - r0
            com.google.android.gms.measurement.internal.zzfl r0 = r2.zzj
            long r0 = r0.zza()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L18
            r3 = 1
            return r3
        L18:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzk(long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzl(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = r3.zza()
            java.lang.String r1 = "consent_source"
            r2 = 100
            int r0 = r0.getInt(r1, r2)
            boolean r4 = com.google.android.gms.measurement.internal.zzai.zzj(r4, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfp.zzl(int):boolean");
    }
}
