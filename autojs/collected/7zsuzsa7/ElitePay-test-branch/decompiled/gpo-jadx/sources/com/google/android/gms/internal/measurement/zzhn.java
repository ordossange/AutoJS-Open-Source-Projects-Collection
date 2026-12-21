package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhn {
    static volatile zzid zza;
    private static final Object zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzid.zzc()
            com.google.android.gms.internal.measurement.zzhn.zza = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.internal.measurement.zzhn.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhn.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zza(android.content.Context r5, android.net.Uri r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r6 = r6.getAuthority()
            java.lang.String r0 = "com.google.android.gms.phenotype"
            boolean r0 = r0.equals(r6)
            r1 = 0
            if (r0 != 0) goto L22
            java.lang.String r5 = "PhenotypeClientHelper"
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r0 = " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."
            java.lang.String r6 = r6.concat(r0)
            android.util.Log.e(r5, r6)
            return r1
        L22:
            com.google.android.gms.internal.measurement.zzid r6 = com.google.android.gms.internal.measurement.zzhn.zza
            boolean r6 = r6.zzb()
            if (r6 == 0) goto L37
            com.google.android.gms.internal.measurement.zzid r5 = com.google.android.gms.internal.measurement.zzhn.zza
            java.lang.Object r5 = r5.zza()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        L37:
            java.lang.Object r6 = com.google.android.gms.internal.measurement.zzhn.zzb
            monitor-enter(r6)
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzhn.zza     // Catch: java.lang.Throwable -> La7
            boolean r0 = r0.zzb()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L50
            com.google.android.gms.internal.measurement.zzid r5 = com.google.android.gms.internal.measurement.zzhn.zza     // Catch: java.lang.Throwable -> La7
            java.lang.Object r5 = r5.zza()     // Catch: java.lang.Throwable -> La7
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> La7
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> La7
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La7
            return r5
        L50:
            java.lang.String r0 = "com.google.android.gms"
            java.lang.String r2 = r5.getPackageName()     // Catch: java.lang.Throwable -> La7
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L5d
            goto L7e
        L5d:
            android.content.pm.PackageManager r0 = r5.getPackageManager()     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "com.google.android.gms.phenotype"
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> La7
            r4 = 29
            if (r3 >= r4) goto L6b
            r3 = r1
            goto L6d
        L6b:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        L6d:
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r2, r3)     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L8f
            java.lang.String r2 = "com.google.android.gms"
            java.lang.String r0 = r0.packageName     // Catch: java.lang.Throwable -> La7
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> La7
            if (r0 != 0) goto L7e
            goto L8f
        L7e:
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8f java.lang.Throwable -> La7
            int r5 = r5.flags     // Catch: java.lang.Throwable -> La7
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L8f
            r1 = 1
        L8f:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.internal.measurement.zzid r5 = com.google.android.gms.internal.measurement.zzid.zzd(r5)     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.internal.measurement.zzhn.zza = r5     // Catch: java.lang.Throwable -> La7
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.internal.measurement.zzid r5 = com.google.android.gms.internal.measurement.zzhn.zza
            java.lang.Object r5 = r5.zza()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        La7:
            r5 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La7
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhn.zza(android.content.Context, android.net.Uri):boolean");
    }
}
