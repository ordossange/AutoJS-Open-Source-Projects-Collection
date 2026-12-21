package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzle implements Callable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ zzll zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzle(com.google.android.gms.measurement.internal.zzll r2, com.google.android.gms.measurement.internal.zzq r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzle.<init>(com.google.android.gms.measurement.internal.zzll, com.google.android.gms.measurement.internal.zzq):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ java.lang.Object call() throws java.lang.Exception {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzll r0 = r2.zzb
            com.google.android.gms.measurement.internal.zzq r1 = r2.zza
            java.lang.String r1 = r1.zza
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.gms.measurement.internal.zzai r0 = r0.zzh(r1)
            com.google.android.gms.measurement.internal.zzah r1 = com.google.android.gms.measurement.internal.zzah.zzb
            boolean r0 = r0.zzi(r1)
            if (r0 == 0) goto L3b
            com.google.android.gms.measurement.internal.zzq r0 = r2.zza
            java.lang.String r0 = r0.zzv
            com.google.android.gms.measurement.internal.zzai r0 = com.google.android.gms.measurement.internal.zzai.zzb(r0)
            com.google.android.gms.measurement.internal.zzah r1 = com.google.android.gms.measurement.internal.zzah.zzb
            boolean r0 = r0.zzi(r1)
            if (r0 != 0) goto L2e
            goto L3b
        L2e:
            com.google.android.gms.measurement.internal.zzll r0 = r2.zzb
            com.google.android.gms.measurement.internal.zzq r1 = r2.zza
            com.google.android.gms.measurement.internal.zzh r0 = r0.zzd(r1)
            java.lang.String r0 = r0.zzu()
            goto L4b
        L3b:
            com.google.android.gms.measurement.internal.zzll r0 = r2.zzb
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()
            java.lang.String r1 = "Analytics storage consent denied. Returning null app instance id"
            r0.zza(r1)
            r0 = 0
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzle.call():java.lang.Object");
    }
}
