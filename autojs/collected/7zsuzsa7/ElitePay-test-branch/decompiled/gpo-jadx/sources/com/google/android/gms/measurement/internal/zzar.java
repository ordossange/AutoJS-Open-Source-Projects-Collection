package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzar {
    final String zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final zzau zzf;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzar(com.google.android.gms.measurement.internal.zzgk r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, long r7, long r9, android.os.Bundle r11) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r5)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r6)
            r2.zza = r5
            r2.zzb = r6
            r6 = 1
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r6 != r0) goto L1a
            r4 = 0
        L1a:
            r2.zzc = r4
            r2.zzd = r7
            r2.zze = r9
            r0 = 0
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 == 0) goto L3b
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 <= 0) goto L3b
            com.google.android.gms.measurement.internal.zzfa r4 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r6 = "Event created with reverse previous/current timestamps. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzfa.zzn(r5)
            r4.zzb(r6, r5)
        L3b:
            if (r11 == 0) goto La4
            boolean r4 = r11.isEmpty()
            if (r4 != 0) goto La4
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>(r11)
            java.util.Set r5 = r4.keySet()
            java.util.Iterator r5 = r5.iterator()
        L50:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L9e
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L6f
            com.google.android.gms.measurement.internal.zzfa r6 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zzd()
            java.lang.String r7 = "Param name can't be null"
            r6.zza(r7)
            r5.remove()
            goto L50
        L6f:
            com.google.android.gms.measurement.internal.zzlt r7 = r3.zzv()
            java.lang.Object r8 = r4.get(r6)
            java.lang.Object r7 = r7.zzA(r6, r8)
            if (r7 != 0) goto L96
            com.google.android.gms.measurement.internal.zzfa r7 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r7 = r7.zzk()
            com.google.android.gms.measurement.internal.zzev r8 = r3.zzj()
            java.lang.String r6 = r8.zze(r6)
            java.lang.String r8 = "Param value can't be null"
            r7.zzb(r8, r6)
            r5.remove()
            goto L50
        L96:
            com.google.android.gms.measurement.internal.zzlt r8 = r3.zzv()
            r8.zzO(r4, r6, r7)
            goto L50
        L9e:
            com.google.android.gms.measurement.internal.zzau r3 = new com.google.android.gms.measurement.internal.zzau
            r3.<init>(r4)
            goto Lae
        La4:
            com.google.android.gms.measurement.internal.zzau r3 = new com.google.android.gms.measurement.internal.zzau
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r3.<init>(r4)
        Lae:
            r2.zzf = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.<init>(com.google.android.gms.measurement.internal.zzgk, java.lang.String, java.lang.String, java.lang.String, long, long, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String toString() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r5.zza
            java.lang.String r1 = r5.zzb
            com.google.android.gms.measurement.internal.zzau r2 = r5.zzf
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Event{appId='"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = "', name='"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = "', params="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = "}"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final com.google.android.gms.measurement.internal.zzar zza(com.google.android.gms.measurement.internal.zzgk r12, long r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzar r10 = new com.google.android.gms.measurement.internal.zzar
            java.lang.String r2 = r11.zzc
            java.lang.String r3 = r11.zza
            java.lang.String r4 = r11.zzb
            long r5 = r11.zzd
            com.google.android.gms.measurement.internal.zzau r9 = r11.zzf
            r0 = r10
            r1 = r12
            r7 = r13
            r0.<init>(r1, r2, r3, r4, r5, r7, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zza(com.google.android.gms.measurement.internal.zzgk, long):com.google.android.gms.measurement.internal.zzar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private zzar(com.google.android.gms.measurement.internal.zzgk r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, long r7, long r9, com.google.android.gms.measurement.internal.zzau r11) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r5)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r6)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r11)
            r2.zza = r5
            r2.zzb = r6
            r0 = 1
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r0 != r1) goto L1d
            r4 = 0
        L1d:
            r2.zzc = r4
            r2.zzd = r7
            r2.zze = r9
            r0 = 0
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 == 0) goto L42
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 <= 0) goto L42
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzfa.zzn(r5)
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzfa.zzn(r6)
            java.lang.String r6 = "Event created with reverse previous/current timestamps. appId, name"
            r3.zzc(r6, r4, r5)
        L42:
            r2.zzf = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.<init>(com.google.android.gms.measurement.internal.zzgk, java.lang.String, java.lang.String, java.lang.String, long, long, com.google.android.gms.measurement.internal.zzau):void");
    }
}
