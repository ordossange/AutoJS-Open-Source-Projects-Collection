package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbt {
    private static final Method zza;
    private static final Method zzb;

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
            java.lang.String r0 = "JobSchedulerCompat"
            r1 = 4
            r2 = 6
            r3 = 0
            r4 = 0
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L29
            java.lang.Class<android.app.job.JobInfo> r5 = android.app.job.JobInfo.class
            r1[r3] = r5     // Catch: java.lang.NoSuchMethodException -> L29
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r6 = 1
            r1[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L29
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L29
            r6 = 2
            r1[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L29
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r6 = 3
            r1[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L29
            java.lang.Class<android.app.job.JobScheduler> r5 = android.app.job.JobScheduler.class
            java.lang.String r6 = "scheduleAsPackage"
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r5, r6, r1)     // Catch: java.lang.NoSuchMethodException -> L29
            goto L35
        L29:
            boolean r1 = android.util.Log.isLoggable(r0, r2)
            if (r1 == 0) goto L34
            java.lang.String r1 = "No scheduleAsPackage method available, falling back to schedule"
            android.util.Log.e(r0, r1)
        L34:
            r1 = r4
        L35:
            com.google.android.gms.internal.measurement.zzbt.zza = r1
            java.lang.Class<android.os.UserHandle> r1 = android.os.UserHandle.class
            java.lang.String r5 = "myUserId"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L42
            java.lang.reflect.Method r4 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r5, r3)     // Catch: java.lang.NoSuchMethodException -> L42
            goto L4d
        L42:
            boolean r1 = android.util.Log.isLoggable(r0, r2)
            if (r1 == 0) goto L4d
            java.lang.String r1 = "No myUserId method available"
            android.util.Log.e(r0, r1)
        L4d:
            com.google.android.gms.internal.measurement.zzbt.zzb = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzbt.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int zza(android.content.Context r3, android.app.job.JobInfo r4, java.lang.String r5, java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r5 = "jobscheduler"
            java.lang.Object r5 = r3.getSystemService(r5)
            android.app.job.JobScheduler r5 = (android.app.job.JobScheduler) r5
            r5.getClass()
            java.lang.reflect.Method r6 = com.google.android.gms.internal.measurement.zzbt.zza
            if (r6 == 0) goto L6f
            java.lang.String r6 = "android.permission.UPDATE_DEVICE_STATS"
            int r3 = r3.checkSelfPermission(r6)
            if (r3 == 0) goto L1d
            goto L6f
        L1d:
            java.lang.reflect.Method r3 = com.google.android.gms.internal.measurement.zzbt.zzb
            r6 = 0
            if (r3 == 0) goto L44
            java.lang.Class<android.os.UserHandle> r0 = android.os.UserHandle.class
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L35
            java.lang.Object r3 = r3.invoke(r0, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L35
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L35
            if (r3 == 0) goto L44
            int r3 = r3.intValue()     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L35
            goto L45
        L33:
            r3 = move-exception
            goto L36
        L35:
            r3 = move-exception
        L36:
            r0 = 6
            java.lang.String r1 = "JobSchedulerCompat"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L44
            java.lang.String r0 = "myUserId invocation illegal"
            android.util.Log.e(r1, r0, r3)
        L44:
            r3 = r6
        L45:
            java.lang.reflect.Method r0 = com.google.android.gms.internal.measurement.zzbt.zza
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r2 = "UploadAlarm"
            if (r0 == 0) goto L6a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L62 java.lang.IllegalAccessException -> L64
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r1, r3, r2}     // Catch: java.lang.reflect.InvocationTargetException -> L62 java.lang.IllegalAccessException -> L64
            java.lang.Object r3 = r0.invoke(r5, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L62 java.lang.IllegalAccessException -> L64
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.reflect.InvocationTargetException -> L62 java.lang.IllegalAccessException -> L64
            if (r3 == 0) goto L6e
            int r6 = r3.intValue()     // Catch: java.lang.reflect.InvocationTargetException -> L62 java.lang.IllegalAccessException -> L64
            goto L6e
        L62:
            r3 = move-exception
            goto L65
        L64:
            r3 = move-exception
        L65:
            java.lang.String r6 = "error calling scheduleAsPackage"
            android.util.Log.e(r2, r6, r3)
        L6a:
            int r6 = r5.schedule(r4)
        L6e:
            return r6
        L6f:
            int r3 = r5.schedule(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzbt.zza(android.content.Context, android.app.job.JobInfo, java.lang.String, java.lang.String):int");
    }
}
