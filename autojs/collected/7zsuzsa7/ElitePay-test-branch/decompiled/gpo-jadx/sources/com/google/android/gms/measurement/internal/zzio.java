package com.google.android.gms.measurement.internal;

import android.app.Application;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzio implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ zzip zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzio(com.google.android.gms.measurement.internal.zzip r2, com.google.android.gms.measurement.internal.zzin r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.<init>(com.google.android.gms.measurement.internal.zzip, com.google.android.gms.measurement.internal.zzin):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity r9, android.os.Bundle r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzip r0 = r8.zza     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzj()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            java.lang.String r1 = "onActivityCreated"
            r0.zza(r1)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            android.content.Intent r0 = r9.getIntent()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r0 != 0) goto L28
            com.google.android.gms.measurement.internal.zzip r0 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
        L20:
            com.google.android.gms.measurement.internal.zzje r0 = r0.zzs()
            r0.zzr(r9, r10)
            return
        L28:
            android.net.Uri r4 = r0.getData()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r4 == 0) goto L84
            boolean r1 = r4.isHierarchical()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r1 != 0) goto L35
            goto L84
        L35:
            com.google.android.gms.measurement.internal.zzip r1 = r8.zza     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            r1.zzv()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            java.lang.String r1 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r0 = r0.getStringExtra(r1)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            java.lang.String r1 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com"
            boolean r1 = r1.equals(r0)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r1 != 0) goto L5e
            java.lang.String r1 = "https://www.google.com"
            boolean r1 = r1.equals(r0)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r1 != 0) goto L5e
            java.lang.String r1 = "android-app://com.google.appcrawler"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r0 == 0) goto L5b
            goto L5e
        L5b:
            java.lang.String r0 = "auto"
            goto L60
        L5e:
            java.lang.String r0 = "gs"
        L60:
            r5 = r0
            java.lang.String r0 = "referrer"
            java.lang.String r6 = r4.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            if (r10 != 0) goto L6b
            r0 = 1
            goto L6c
        L6b:
            r0 = 0
        L6c:
            r3 = r0
            com.google.android.gms.measurement.internal.zzip r0 = r8.zza     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzim r7 = new com.google.android.gms.measurement.internal.zzim     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            r1 = r7
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            r0.zzp(r7)     // Catch: java.lang.Throwable -> L89 java.lang.RuntimeException -> L8b
            com.google.android.gms.measurement.internal.zzip r0 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            goto L20
        L84:
            com.google.android.gms.measurement.internal.zzip r0 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            goto L20
        L89:
            r0 = move-exception
            goto La3
        L8b:
            r0 = move-exception
            com.google.android.gms.measurement.internal.zzip r1 = r8.zza     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()     // Catch: java.lang.Throwable -> L89
            java.lang.String r2 = "Throwable caught in onActivityCreated"
            r1.zzb(r2, r0)     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.measurement.internal.zzip r0 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            goto L20
        La3:
            com.google.android.gms.measurement.internal.zzip r1 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            com.google.android.gms.measurement.internal.zzje r1 = r1.zzs()
            r1.zzr(r9, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivityCreated(android.app.Activity, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzip r0 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzje r0 = r0.zzs()
            r0.zzs(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivityDestroyed(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzip r0 = r4.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzje r0 = r0.zzs()
            r0.zzt(r5)
            com.google.android.gms.measurement.internal.zzip r5 = r4.zza
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs
            com.google.android.gms.measurement.internal.zzku r5 = r5.zzu()
            com.google.android.gms.measurement.internal.zzgk r0 = r5.zzs
            com.google.android.gms.common.util.Clock r0 = r0.zzav()
            long r0 = r0.elapsedRealtime()
            com.google.android.gms.measurement.internal.zzgk r2 = r5.zzs
            com.google.android.gms.measurement.internal.zzgh r2 = r2.zzaz()
            com.google.android.gms.measurement.internal.zzkn r3 = new com.google.android.gms.measurement.internal.zzkn
            r3.<init>(r5, r0)
            r2.zzp(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivityPaused(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzip r0 = r5.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzku r0 = r0.zzu()
            com.google.android.gms.measurement.internal.zzgk r1 = r0.zzs
            com.google.android.gms.common.util.Clock r1 = r1.zzav()
            long r1 = r1.elapsedRealtime()
            com.google.android.gms.measurement.internal.zzgk r3 = r0.zzs
            com.google.android.gms.measurement.internal.zzgh r3 = r3.zzaz()
            com.google.android.gms.measurement.internal.zzkm r4 = new com.google.android.gms.measurement.internal.zzkm
            r4.<init>(r0, r1)
            r3.zzp(r4)
            com.google.android.gms.measurement.internal.zzip r0 = r5.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzje r0 = r0.zzs()
            r0.zzu(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivityResumed(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity r2, android.os.Bundle r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzip r0 = r1.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzje r0 = r0.zzs()
            r0.zzv(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivitySaveInstanceState(android.app.Activity, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivityStarted(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzio.onActivityStopped(android.app.Activity):void");
    }
}
