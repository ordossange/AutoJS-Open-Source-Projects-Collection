package com.google.android.gms.measurement.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzkl {
    private final Context zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzkl(android.content.Context r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final com.google.android.gms.measurement.internal.zzfa zzk() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.zza
            r1 = 0
            com.google.android.gms.measurement.internal.zzgk r0 = com.google.android.gms.measurement.internal.zzgk.zzp(r0, r1, r1)
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzk():com.google.android.gms.measurement.internal.zzfa");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int zza(android.content.Intent r6, int r7, int r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r7 = r5.zza
            r0 = 0
            com.google.android.gms.measurement.internal.zzgk r7 = com.google.android.gms.measurement.internal.zzgk.zzp(r7, r0, r0)
            com.google.android.gms.measurement.internal.zzfa r0 = r7.zzay()
            r1 = 2
            if (r6 != 0) goto L1d
            com.google.android.gms.measurement.internal.zzey r6 = r0.zzk()
            java.lang.String r7 = "AppMeasurementService started with null intent"
            r6.zza(r7)
            return r1
        L1d:
            java.lang.String r2 = r6.getAction()
            r7.zzaw()
            com.google.android.gms.measurement.internal.zzey r7 = r0.zzj()
            java.lang.String r3 = "Local AppMeasurementService called. startId, action"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            r7.zzc(r3, r4, r2)
            java.lang.String r7 = "com.google.android.gms.measurement.UPLOAD"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L41
            com.google.android.gms.measurement.internal.zzki r7 = new com.google.android.gms.measurement.internal.zzki
            r7.<init>(r5, r8, r0, r6)
            r5.zzh(r7)
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zza(android.content.Intent, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final android.os.IBinder zzb(android.content.Intent r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L16
            com.google.android.gms.measurement.internal.zzfa r4 = r3.zzk()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzd()
            java.lang.String r1 = "onBind called with null intent"
            r4.zza(r1)
            return r0
        L16:
            java.lang.String r4 = r4.getAction()
            java.lang.String r1 = "com.google.android.gms.measurement.START"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L2e
            com.google.android.gms.measurement.internal.zzhc r4 = new com.google.android.gms.measurement.internal.zzhc
            android.content.Context r1 = r3.zza
            com.google.android.gms.measurement.internal.zzll r1 = com.google.android.gms.measurement.internal.zzll.zzt(r1)
            r4.<init>(r1, r0)
            return r4
        L2e:
            com.google.android.gms.measurement.internal.zzfa r1 = r3.zzk()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzk()
            java.lang.String r2 = "onBind received unknown action"
            r1.zzb(r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzb(android.content.Intent):android.os.IBinder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ void zzc(int r2, com.google.android.gms.measurement.internal.zzfa r3, android.content.Intent r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.zza
            com.google.android.gms.measurement.internal.zzkk r0 = (com.google.android.gms.measurement.internal.zzkk) r0
            boolean r0 = r0.zzc(r2)
            if (r0 == 0) goto L30
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzj()
            java.lang.String r0 = "Local AppMeasurementService processed last upload request. StartId"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.zzb(r0, r2)
            com.google.android.gms.measurement.internal.zzfa r2 = r1.zzk()
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzj()
            java.lang.String r3 = "Completed wakeful intent."
            r2.zza(r3)
            android.content.Context r2 = r1.zza
            com.google.android.gms.measurement.internal.zzkk r2 = (com.google.android.gms.measurement.internal.zzkk) r2
            r2.zza(r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzc(int, com.google.android.gms.measurement.internal.zzfa, android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ void zzd(com.google.android.gms.measurement.internal.zzfa r2, android.app.job.JobParameters r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzj()
            java.lang.String r0 = "AppMeasurementJobService processed last upload request."
            r2.zza(r0)
            android.content.Context r2 = r1.zza
            com.google.android.gms.measurement.internal.zzkk r2 = (com.google.android.gms.measurement.internal.zzkk) r2
            r0 = 0
            r2.zzb(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzd(com.google.android.gms.measurement.internal.zzfa, android.app.job.JobParameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zze() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.zza
            r1 = 0
            com.google.android.gms.measurement.internal.zzgk r0 = com.google.android.gms.measurement.internal.zzgk.zzp(r0, r1, r1)
            com.google.android.gms.measurement.internal.zzfa r1 = r0.zzay()
            r0.zzaw()
            com.google.android.gms.measurement.internal.zzey r0 = r1.zzj()
            java.lang.String r1 = "Local AppMeasurementService is starting up"
            r0.zza(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zze():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzf() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.zza
            r1 = 0
            com.google.android.gms.measurement.internal.zzgk r0 = com.google.android.gms.measurement.internal.zzgk.zzp(r0, r1, r1)
            com.google.android.gms.measurement.internal.zzfa r1 = r0.zzay()
            r0.zzaw()
            com.google.android.gms.measurement.internal.zzey r0 = r1.zzj()
            java.lang.String r1 = "Local AppMeasurementService is shutting down"
            r0.zza(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzf():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzg(android.content.Intent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L15
            com.google.android.gms.measurement.internal.zzfa r3 = r2.zzk()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()
            java.lang.String r0 = "onRebind called with null intent"
            r3.zza(r0)
            return
        L15:
            java.lang.String r3 = r3.getAction()
            com.google.android.gms.measurement.internal.zzfa r0 = r2.zzk()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()
            java.lang.String r1 = "onRebind called. action"
            r0.zzb(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzg(android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzh(java.lang.Runnable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.zza
            com.google.android.gms.measurement.internal.zzll r0 = com.google.android.gms.measurement.internal.zzll.zzt(r0)
            com.google.android.gms.measurement.internal.zzgh r1 = r0.zzaz()
            com.google.android.gms.measurement.internal.zzkj r2 = new com.google.android.gms.measurement.internal.zzkj
            r2.<init>(r3, r0, r4)
            r1.zzp(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzh(java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zzi(android.app.job.JobParameters r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.zza
            r1 = 0
            com.google.android.gms.measurement.internal.zzgk r0 = com.google.android.gms.measurement.internal.zzgk.zzp(r0, r1, r1)
            com.google.android.gms.measurement.internal.zzfa r1 = r0.zzay()
            android.os.PersistableBundle r2 = r5.getExtras()
            java.lang.String r3 = "action"
            java.lang.String r2 = r2.getString(r3)
            r0.zzaw()
            com.google.android.gms.measurement.internal.zzey r0 = r1.zzj()
            java.lang.String r3 = "Local AppMeasurementJobService called. action"
            r0.zzb(r3, r2)
            java.lang.String r0 = "com.google.android.gms.measurement.UPLOAD"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L36
            com.google.android.gms.measurement.internal.zzkh r0 = new com.google.android.gms.measurement.internal.zzkh
            r0.<init>(r4, r1, r5)
            r4.zzh(r0)
        L36:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzi(android.app.job.JobParameters):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zzj(android.content.Intent r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != 0) goto L16
            com.google.android.gms.measurement.internal.zzfa r4 = r3.zzk()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzd()
            java.lang.String r1 = "onUnbind called with null intent"
            r4.zza(r1)
            return r0
        L16:
            java.lang.String r4 = r4.getAction()
            com.google.android.gms.measurement.internal.zzfa r1 = r3.zzk()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzj()
            java.lang.String r2 = "onUnbind called for intent. action"
            r1.zzb(r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkl.zzj(android.content.Intent):boolean");
    }
}
