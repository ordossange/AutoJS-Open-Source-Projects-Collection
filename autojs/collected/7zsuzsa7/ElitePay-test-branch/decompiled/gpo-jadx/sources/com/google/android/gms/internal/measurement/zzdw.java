package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzdw extends zzdt {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ Activity zzb;
    final /* synthetic */ zzed zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzdw(com.google.android.gms.internal.measurement.zzed r2, android.os.Bundle r3, android.app.Activity r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzc = r2
            r1.zza = r3
            r1.zzb = r4
            com.google.android.gms.internal.measurement.zzee r2 = r2.zza
            r3 = 1
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzdw.<init>(com.google.android.gms.internal.measurement.zzed, android.os.Bundle, android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws android.os.RemoteException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = r5.zza
            if (r0 == 0) goto L28
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Bundle r1 = r5.zza
            java.lang.String r2 = "com.google.app_measurement.screen_service"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L29
            android.os.Bundle r1 = r5.zza
            java.lang.Object r1 = r1.get(r2)
            boolean r3 = r1 instanceof android.os.Bundle
            if (r3 == 0) goto L29
            android.os.Bundle r1 = (android.os.Bundle) r1
            r0.putBundle(r2, r1)
            goto L29
        L28:
            r0 = 0
        L29:
            com.google.android.gms.internal.measurement.zzed r1 = r5.zzc
            com.google.android.gms.internal.measurement.zzee r1 = r1.zza
            com.google.android.gms.internal.measurement.zzcc r1 = com.google.android.gms.internal.measurement.zzee.zze(r1)
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            com.google.android.gms.internal.measurement.zzcc r1 = (com.google.android.gms.internal.measurement.zzcc) r1
            android.app.Activity r2 = r5.zzb
            com.google.android.gms.dynamic.IObjectWrapper r2 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r2)
            long r3 = r5.zzi
            r1.onActivityCreated(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzdw.zza():void");
    }
}
