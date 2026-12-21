package com.google.android.gms.internal.ads_identifier;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zze extends zzb implements zzf {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.internal.ads_identifier.zzf zza(android.os.IBinder r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            r2 = 0
            return r2
        L9:
            java.lang.String r0 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"
            android.os.IInterface r0 = r2.queryLocalInterface(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads_identifier.zzf
            if (r1 == 0) goto L16
            com.google.android.gms.internal.ads_identifier.zzf r0 = (com.google.android.gms.internal.ads_identifier.zzf) r0
            return r0
        L16:
            com.google.android.gms.internal.ads_identifier.zzd r0 = new com.google.android.gms.internal.ads_identifier.zzd
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads_identifier.zze.zza(android.os.IBinder):com.google.android.gms.internal.ads_identifier.zzf");
    }
}
