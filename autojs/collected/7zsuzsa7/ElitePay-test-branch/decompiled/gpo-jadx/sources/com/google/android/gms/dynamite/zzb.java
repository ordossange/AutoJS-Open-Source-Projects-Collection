package com.google.android.gms.dynamite;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzb {
    private static volatile ClassLoader zza;
    private static volatile Thread zzb;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.zzb.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static synchronized java.lang.ClassLoader zza() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.dynamite.zzb> r0 = com.google.android.gms.dynamite.zzb.class
            monitor-enter(r0)
            java.lang.ClassLoader r1 = com.google.android.gms.dynamite.zzb.zza     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L12
            java.lang.ClassLoader r1 = zzb()     // Catch: java.lang.Throwable -> L16
            com.google.android.gms.dynamite.zzb.zza = r1     // Catch: java.lang.Throwable -> L16
        L12:
            java.lang.ClassLoader r1 = com.google.android.gms.dynamite.zzb.zza     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.zzb.zza():java.lang.ClassLoader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized java.lang.ClassLoader zzb() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Failed to get thread context classloader "
            java.lang.Class<com.google.android.gms.dynamite.zzb> r1 = com.google.android.gms.dynamite.zzb.class
            monitor-enter(r1)
            java.lang.Thread r2 = com.google.android.gms.dynamite.zzb.zzb     // Catch: java.lang.Throwable -> L43
            r3 = 0
            if (r2 != 0) goto L1c
            java.lang.Thread r2 = zzc()     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.dynamite.zzb.zzb = r2     // Catch: java.lang.Throwable -> L43
            java.lang.Thread r2 = com.google.android.gms.dynamite.zzb.zzb     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L1a
            goto L1c
        L1a:
            monitor-exit(r1)
            return r3
        L1c:
            java.lang.Thread r2 = com.google.android.gms.dynamite.zzb.zzb     // Catch: java.lang.Throwable -> L43
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.Thread r4 = com.google.android.gms.dynamite.zzb.zzb     // Catch: java.lang.Throwable -> L26 java.lang.SecurityException -> L28
            java.lang.ClassLoader r3 = r4.getContextClassLoader()     // Catch: java.lang.Throwable -> L26 java.lang.SecurityException -> L28
            goto L3e
        L26:
            r0 = move-exception
            goto L41
        L28:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L26
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L26
            r5.append(r4)     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = "DynamiteLoaderV2CL"
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L26
            android.util.Log.w(r0, r4)     // Catch: java.lang.Throwable -> L26
        L3e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r1)
            return r3
        L41:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            throw r0     // Catch: java.lang.Throwable -> L43
        L43:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.zzb.zzb():java.lang.ClassLoader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized java.lang.Thread zzc() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.dynamite.zzb> r0 = com.google.android.gms.dynamite.zzb.class
            monitor-enter(r0)
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L9f
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> L9f
            java.lang.ThreadGroup r1 = r1.getThreadGroup()     // Catch: java.lang.Throwable -> L9f
            r2 = 0
            if (r1 != 0) goto L19
            monitor-exit(r0)
            return r2
        L19:
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L9f
            int r4 = r1.activeGroupCount()     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            java.lang.ThreadGroup[] r5 = new java.lang.ThreadGroup[r4]     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            r1.enumerate(r5)     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            r6 = 0
            r7 = r6
        L27:
            if (r7 >= r4) goto L3b
            r8 = r5[r7]     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            java.lang.String r9 = "dynamiteLoader"
            java.lang.String r10 = r8.getName()     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            if (r9 == 0) goto L38
            goto L3c
        L38:
            int r7 = r7 + 1
            goto L27
        L3b:
            r8 = r2
        L3c:
            if (r8 != 0) goto L45
            java.lang.ThreadGroup r8 = new java.lang.ThreadGroup     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            java.lang.String r4 = "dynamiteLoader"
            r8.<init>(r1, r4)     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
        L45:
            int r1 = r8.activeCount()     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            java.lang.Thread[] r4 = new java.lang.Thread[r1]     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            r8.enumerate(r4)     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
        L4e:
            if (r6 >= r1) goto L62
            r5 = r4[r6]     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            java.lang.String r7 = "GmsDynamite"
            java.lang.String r9 = r5.getName()     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            boolean r7 = r7.equals(r9)     // Catch: java.lang.Throwable -> L79 java.lang.SecurityException -> L7b
            if (r7 == 0) goto L5f
            goto L63
        L5f:
            int r6 = r6 + 1
            goto L4e
        L62:
            r5 = r2
        L63:
            if (r5 != 0) goto L9a
            com.google.android.gms.dynamite.zza r1 = new com.google.android.gms.dynamite.zza     // Catch: java.lang.SecurityException -> L75 java.lang.Throwable -> L79
            java.lang.String r4 = "GmsDynamite"
            r1.<init>(r8, r4)     // Catch: java.lang.SecurityException -> L75 java.lang.Throwable -> L79
            r1.setContextClassLoader(r2)     // Catch: java.lang.SecurityException -> L73 java.lang.Throwable -> L79
            r1.start()     // Catch: java.lang.SecurityException -> L73 java.lang.Throwable -> L79
            goto L99
        L73:
            r2 = move-exception
            goto L7f
        L75:
            r1 = move-exception
            r2 = r1
            r1 = r5
            goto L7f
        L79:
            r1 = move-exception
            goto L9d
        L7b:
            r1 = move-exception
            r11 = r2
            r2 = r1
            r1 = r11
        L7f:
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L79
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            r4.<init>()     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = "Failed to enumerate thread/threadgroup "
            r4.append(r5)     // Catch: java.lang.Throwable -> L79
            r4.append(r2)     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = "DynamiteLoaderV2CL"
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L79
            android.util.Log.w(r2, r4)     // Catch: java.lang.Throwable -> L79
        L99:
            r5 = r1
        L9a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r0)
            return r5
        L9d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            throw r1     // Catch: java.lang.Throwable -> L9f
        L9f:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9f
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.zzb.zzc():java.lang.Thread");
    }
}
