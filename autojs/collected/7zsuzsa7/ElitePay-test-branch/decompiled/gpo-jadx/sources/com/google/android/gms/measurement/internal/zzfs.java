package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfs {
    final zzgk zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzfs(com.google.android.gms.measurement.internal.zzll r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzq()
            r1.zza = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfs.<init>(com.google.android.gms.measurement.internal.zzll):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zza() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.measurement.internal.zzgk r1 = r4.zza     // Catch: java.lang.Exception -> L33
            android.content.Context r1 = r1.zzau()     // Catch: java.lang.Exception -> L33
            com.google.android.gms.common.wrappers.PackageManagerWrapper r1 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r1)     // Catch: java.lang.Exception -> L33
            if (r1 != 0) goto L22
            com.google.android.gms.measurement.internal.zzgk r1 = r4.zza     // Catch: java.lang.Exception -> L33
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Exception -> L33
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzj()     // Catch: java.lang.Exception -> L33
            java.lang.String r2 = "Failed to get PackageManager for Install Referrer Play Store compatibility check"
            r1.zza(r2)     // Catch: java.lang.Exception -> L33
            return r0
        L22:
            java.lang.String r2 = "com.android.vending"
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch: java.lang.Exception -> L33
            int r1 = r1.versionCode     // Catch: java.lang.Exception -> L33
            r2 = 80837300(0x4d17ab4, float:4.924835E-36)
            if (r1 < r2) goto L32
            r0 = 1
        L32:
            return r0
        L33:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzgk r2 = r4.zza
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzj()
            java.lang.String r3 = "Failed to retrieve Play Store version for Install Referrer"
            r2.zzb(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfs.zza():boolean");
    }
}
