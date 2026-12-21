package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzd extends zze {
    private final Map zza;
    private final Map zzb;
    private long zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzd(com.google.android.gms.measurement.internal.zzgk r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            androidx.collection.ArrayMap r2 = new androidx.collection.ArrayMap
            r2.<init>()
            r1.zzb = r2
            androidx.collection.ArrayMap r2 = new androidx.collection.ArrayMap
            r2.<init>()
            r1.zza = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.<init>(com.google.android.gms.measurement.internal.zzgk):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void zza(com.google.android.gms.measurement.internal.zzd r3, java.lang.String r4, long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.zzg()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r4)
            java.util.Map r0 = r3.zzb
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            r3.zzc = r5
        L15:
            java.util.Map r0 = r3.zzb
            java.lang.Object r0 = r0.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 1
            if (r0 == 0) goto L2f
            java.util.Map r3 = r3.zzb
            int r5 = r0.intValue()
            int r5 = r5 + r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.put(r4, r5)
            return
        L2f:
            java.util.Map r0 = r3.zzb
            int r0 = r0.size()
            r2 = 100
            if (r0 < r2) goto L49
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.String r4 = "Too many ads visible"
            r3.zza(r4)
            return
        L49:
            java.util.Map r0 = r3.zzb
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r4, r1)
            java.util.Map r3 = r3.zza
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r3.put(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zza(com.google.android.gms.measurement.internal.zzd, java.lang.String, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void zzb(com.google.android.gms.measurement.internal.zzd r6, java.lang.String r7, long r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.zzg()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r7)
            java.util.Map r0 = r6.zzb
            java.lang.Object r0 = r0.get(r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L86
            com.google.android.gms.measurement.internal.zzgk r1 = r6.zzs
            com.google.android.gms.measurement.internal.zzje r1 = r1.zzs()
            r2 = 0
            com.google.android.gms.measurement.internal.zziw r1 = r1.zzj(r2)
            int r0 = r0.intValue()
            int r0 = r0 + (-1)
            if (r0 != 0) goto L7c
            java.util.Map r0 = r6.zzb
            r0.remove(r7)
            java.util.Map r0 = r6.zza
            java.lang.Object r0 = r0.get(r7)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 != 0) goto L47
            com.google.android.gms.measurement.internal.zzgk r7 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r7 = r7.zzay()
            com.google.android.gms.measurement.internal.zzey r7 = r7.zzd()
            java.lang.String r0 = "First ad unit exposure time was never set"
            r7.zza(r0)
            goto L55
        L47:
            long r2 = r0.longValue()
            java.util.Map r0 = r6.zza
            r0.remove(r7)
            long r2 = r8 - r2
            r6.zzi(r7, r2, r1)
        L55:
            java.util.Map r7 = r6.zzb
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L7b
            long r2 = r6.zzc
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L75
            com.google.android.gms.measurement.internal.zzgk r6 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r6 = r6.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zzd()
            java.lang.String r7 = "First ad exposure time was never set"
            r6.zza(r7)
            return
        L75:
            long r8 = r8 - r2
            r6.zzh(r8, r1)
            r6.zzc = r4
        L7b:
            return
        L7c:
            java.util.Map r6 = r6.zzb
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r6.put(r7, r8)
            return
        L86:
            com.google.android.gms.measurement.internal.zzgk r6 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r6 = r6.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zzd()
            java.lang.String r8 = "Call to endAdUnitExposure for unknown ad unit id"
            r6.zzb(r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzb(com.google.android.gms.measurement.internal.zzd, java.lang.String, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zzc(com.google.android.gms.measurement.internal.zzd r1, long r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzj(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzc(com.google.android.gms.measurement.internal.zzd, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzh(long r3, com.google.android.gms.measurement.internal.zziw r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto L17
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzj()
            java.lang.String r4 = "Not logging ad exposure. No active activity"
            r3.zza(r4)
            return
        L17:
            r0 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L31
            com.google.android.gms.measurement.internal.zzgk r5 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzj()
            java.lang.String r0 = "Not logging ad exposure. Less than 1000 ms. exposure"
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r5.zzb(r0, r3)
            return
        L31:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "_xt"
            r0.putLong(r1, r3)
            r3 = 1
            com.google.android.gms.measurement.internal.zzlt.zzK(r5, r0, r3)
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzip r3 = r3.zzq()
            java.lang.String r4 = "am"
            java.lang.String r5 = "_xa"
            r3.zzH(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzh(long, com.google.android.gms.measurement.internal.zziw):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzi(java.lang.String r3, long r4, com.google.android.gms.measurement.internal.zziw r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto L17
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzj()
            java.lang.String r4 = "Not logging ad unit exposure. No active activity"
            r3.zza(r4)
            return
        L17:
            r0 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L31
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzj()
            java.lang.String r6 = "Not logging ad unit exposure. Less than 1000 ms. exposure"
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r3.zzb(r6, r4)
            return
        L31:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "_ai"
            r0.putString(r1, r3)
            java.lang.String r3 = "_xt"
            r0.putLong(r3, r4)
            r3 = 1
            com.google.android.gms.measurement.internal.zzlt.zzK(r6, r0, r3)
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzip r3 = r3.zzq()
            java.lang.String r4 = "am"
            java.lang.String r5 = "_xu"
            r3.zzH(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzi(java.lang.String, long, com.google.android.gms.measurement.internal.zziw):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzj(long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = r4.zza
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Map r2 = r4.zza
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r2.put(r1, r3)
            goto Lf
        L25:
            java.util.Map r0 = r4.zza
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2f
            r4.zzc = r5
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzj(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzd(java.lang.String r3, long r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto Le
            goto L1d
        Le:
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            com.google.android.gms.measurement.internal.zza r1 = new com.google.android.gms.measurement.internal.zza
            r1.<init>(r2, r3, r4)
            r0.zzp(r1)
            return
        L1d:
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()
            java.lang.String r4 = "Ad unit id must be a non-empty string"
            r3.zza(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzd(java.lang.String, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zze(java.lang.String r3, long r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto Le
            goto L1d
        Le:
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            com.google.android.gms.measurement.internal.zzb r1 = new com.google.android.gms.measurement.internal.zzb
            r1.<init>(r2, r3, r4)
            r0.zzp(r1)
            return
        L1d:
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()
            java.lang.String r4 = "Ad unit id must be a non-empty string"
            r3.zza(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zze(java.lang.String, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzf(long r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgk r0 = r5.zzs
            com.google.android.gms.measurement.internal.zzje r0 = r0.zzs()
            r1 = 0
            com.google.android.gms.measurement.internal.zziw r0 = r0.zzj(r1)
            java.util.Map r1 = r5.zza
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L1a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.Map r3 = r5.zza
            java.lang.Object r3 = r3.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r3 = r6 - r3
            r5.zzi(r2, r3, r0)
            goto L1a
        L38:
            java.util.Map r1 = r5.zza
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L47
            long r1 = r5.zzc
            long r1 = r6 - r1
            r5.zzh(r1, r0)
        L47:
            r5.zzj(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzd.zzf(long):void");
    }
}
