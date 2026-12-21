package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzft {
    private final zza zza;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
    public interface zza {
        void doStartService(Context context, Intent intent);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzft(com.google.android.gms.measurement.internal.zzft.zza r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            r1.zza = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzft.<init>(com.google.android.gms.measurement.internal.zzft$zza):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zza(android.content.Context r4, android.content.Intent r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.measurement.internal.zzgk r0 = com.google.android.gms.measurement.internal.zzgk.zzp(r4, r0, r0)
            com.google.android.gms.measurement.internal.zzfa r1 = r0.zzay()
            if (r5 != 0) goto L1a
            com.google.android.gms.measurement.internal.zzey r4 = r1.zzk()
            java.lang.String r5 = "Receiver called with null intent"
            r4.zza(r5)
            return
        L1a:
            r0.zzaw()
            java.lang.String r5 = r5.getAction()
            com.google.android.gms.measurement.internal.zzey r0 = r1.zzj()
            java.lang.String r2 = "Local receiver got"
            r0.zzb(r2, r5)
            java.lang.String r0 = "com.google.android.gms.measurement.UPLOAD"
            boolean r2 = r0.equals(r5)
            if (r2 == 0) goto L4f
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.String r2 = "com.google.android.gms.measurement.AppMeasurementService"
            android.content.Intent r5 = r5.setClassName(r4, r2)
            r5.setAction(r0)
            com.google.android.gms.measurement.internal.zzey r0 = r1.zzj()
            java.lang.String r1 = "Starting wakeful intent."
            r0.zza(r1)
            com.google.android.gms.measurement.internal.zzft$zza r0 = r3.zza
            r0.doStartService(r4, r5)
            return
        L4f:
            java.lang.String r4 = "com.android.vending.INSTALL_REFERRER"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L60
            com.google.android.gms.measurement.internal.zzey r4 = r1.zzk()
            java.lang.String r5 = "Install Referrer Broadcasts are deprecated"
            r4.zza(r5)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzft.zza(android.content.Context, android.content.Intent):void");
    }
}
