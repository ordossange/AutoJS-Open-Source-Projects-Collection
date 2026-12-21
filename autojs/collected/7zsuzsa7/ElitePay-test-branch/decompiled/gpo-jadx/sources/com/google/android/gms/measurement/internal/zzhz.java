package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzhz implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzip zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzhz(com.google.android.gms.measurement.internal.zzip r2, android.os.Bundle r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzb = r2
            r1.zza = r3
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhz.<init>(com.google.android.gms.measurement.internal.zzip, android.os.Bundle):void");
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
            r22 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r22
            java.lang.String r1 = "creation_timestamp"
            java.lang.String r2 = "app_id"
            com.google.android.gms.measurement.internal.zzip r3 = r0.zzb
            android.os.Bundle r4 = r0.zza
            r3.zzg()
            r3.zza()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            java.lang.String r5 = "name"
            java.lang.String r5 = r4.getString(r5)
            java.lang.String r7 = com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r5)
            com.google.android.gms.measurement.internal.zzgk r5 = r3.zzs
            boolean r5 = r5.zzJ()
            if (r5 != 0) goto L3a
            com.google.android.gms.measurement.internal.zzgk r1 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzj()
            java.lang.String r2 = "Conditional property not cleared since app measurement is disabled"
            r1.zza(r2)
            return
        L3a:
            com.google.android.gms.measurement.internal.zzlo r12 = new com.google.android.gms.measurement.internal.zzlo
            r10 = 0
            java.lang.String r11 = ""
            r8 = 0
            r6 = r12
            r6.<init>(r7, r8, r10, r11)
            com.google.android.gms.measurement.internal.zzgk r5 = r3.zzs     // Catch: java.lang.IllegalArgumentException -> La0
            com.google.android.gms.measurement.internal.zzlt r13 = r5.zzv()     // Catch: java.lang.IllegalArgumentException -> La0
            java.lang.String r14 = r4.getString(r2)     // Catch: java.lang.IllegalArgumentException -> La0
            java.lang.String r5 = "expired_event_name"
            java.lang.String r15 = r4.getString(r5)     // Catch: java.lang.IllegalArgumentException -> La0
            java.lang.String r5 = "expired_event_params"
            android.os.Bundle r16 = r4.getBundle(r5)     // Catch: java.lang.IllegalArgumentException -> La0
            java.lang.String r17 = ""
            long r18 = r4.getLong(r1)     // Catch: java.lang.IllegalArgumentException -> La0
            r20 = 1
            r21 = 1
            com.google.android.gms.measurement.internal.zzaw r18 = r13.zzz(r14, r15, r16, r17, r18, r20, r21)     // Catch: java.lang.IllegalArgumentException -> La0
            com.google.android.gms.measurement.internal.zzac r15 = new com.google.android.gms.measurement.internal.zzac
            java.lang.String r5 = r4.getString(r2)
            long r8 = r4.getLong(r1)
            java.lang.String r1 = "active"
            boolean r10 = r4.getBoolean(r1)
            java.lang.String r1 = "trigger_event_name"
            java.lang.String r11 = r4.getString(r1)
            java.lang.String r1 = "trigger_timeout"
            long r13 = r4.getLong(r1)
            java.lang.String r1 = "time_to_live"
            long r16 = r4.getLong(r1)
            java.lang.String r6 = ""
            r1 = 0
            r2 = 0
            r4 = r15
            r7 = r12
            r12 = r1
            r1 = r15
            r15 = r2
            r4.<init>(r5, r6, r7, r8, r10, r11, r12, r13, r15, r16, r18)
            com.google.android.gms.measurement.internal.zzgk r2 = r3.zzs
            com.google.android.gms.measurement.internal.zzke r2 = r2.zzt()
            r2.zzE(r1)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhz.run():void");
    }
}
