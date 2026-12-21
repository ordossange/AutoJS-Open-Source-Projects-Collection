package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgz {
    public static final Uri zza;
    public static final Uri zzb;
    public static final Pattern zzc;
    public static final Pattern zzd;
    static HashMap zze;
    static final HashMap zzf;
    static final HashMap zzg;
    static final HashMap zzh;
    static final HashMap zzi;
    static final String[] zzj;
    private static final AtomicBoolean zzk;
    private static Object zzl;
    private static boolean zzm;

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
            java.lang.String r0 = "content://com.google.android.gsf.gservices"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            com.google.android.gms.internal.measurement.zzgz.zza = r0
            java.lang.String r0 = "content://com.google.android.gsf.gservices/prefix"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            com.google.android.gms.internal.measurement.zzgz.zzb = r0
            java.lang.String r0 = "^(1|true|t|on|yes|y)$"
            r1 = 2
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            com.google.android.gms.internal.measurement.zzgz.zzc = r0
            java.lang.String r0 = "^(0|false|f|off|no|n)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            com.google.android.gms.internal.measurement.zzgz.zzd = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            com.google.android.gms.internal.measurement.zzgz.zzk = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.measurement.zzgz.zzf = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.measurement.zzgz.zzg = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.measurement.zzgz.zzh = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.measurement.zzgz.zzi = r0
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            com.google.android.gms.internal.measurement.zzgz.zzj = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzgz.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzgz() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzgz.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zza(android.content.ContentResolver r11, java.lang.String r12, java.lang.String r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.zzgz> r13 = com.google.android.gms.internal.measurement.zzgz.class
            monitor-enter(r13)
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.zzgz.zze     // Catch: java.lang.Throwable -> Lb0
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L2f
            java.util.concurrent.atomic.AtomicBoolean r0 = com.google.android.gms.internal.measurement.zzgz.zzk     // Catch: java.lang.Throwable -> Lb0
            r0.set(r2)     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lb0
            r0.<init>()     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.internal.measurement.zzgz.zze = r0     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r0 = new java.lang.Object     // Catch: java.lang.Throwable -> Lb0
            r0.<init>()     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.internal.measurement.zzgz.zzl = r0     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.internal.measurement.zzgz.zzm = r2     // Catch: java.lang.Throwable -> Lb0
            android.net.Uri r0 = com.google.android.gms.internal.measurement.zzgz.zza     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.internal.measurement.zzgy r4 = new com.google.android.gms.internal.measurement.zzgy     // Catch: java.lang.Throwable -> Lb0
            r4.<init>(r3)     // Catch: java.lang.Throwable -> Lb0
            r11.registerContentObserver(r0, r1, r4)     // Catch: java.lang.Throwable -> Lb0
            goto L59
        L2f:
            java.util.concurrent.atomic.AtomicBoolean r0 = com.google.android.gms.internal.measurement.zzgz.zzk     // Catch: java.lang.Throwable -> Lb0
            boolean r0 = r0.getAndSet(r2)     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L59
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.zzgz.zze     // Catch: java.lang.Throwable -> Lb0
            r0.clear()     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.zzgz.zzf     // Catch: java.lang.Throwable -> Lb0
            r0.clear()     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.zzgz.zzg     // Catch: java.lang.Throwable -> Lb0
            r0.clear()     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.zzgz.zzh     // Catch: java.lang.Throwable -> Lb0
            r0.clear()     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.zzgz.zzi     // Catch: java.lang.Throwable -> Lb0
            r0.clear()     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r0 = new java.lang.Object     // Catch: java.lang.Throwable -> Lb0
            r0.<init>()     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.internal.measurement.zzgz.zzl = r0     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.internal.measurement.zzgz.zzm = r2     // Catch: java.lang.Throwable -> Lb0
        L59:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.zzgz.zzl     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r4 = com.google.android.gms.internal.measurement.zzgz.zze     // Catch: java.lang.Throwable -> Lb0
            boolean r4 = r4.containsKey(r12)     // Catch: java.lang.Throwable -> Lb0
            if (r4 == 0) goto L71
            java.util.HashMap r11 = com.google.android.gms.internal.measurement.zzgz.zze     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r11 = r11.get(r12)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> Lb0
            if (r11 != 0) goto L6e
            goto L6f
        L6e:
            r3 = r11
        L6f:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb0
            return r3
        L71:
            java.lang.String[] r4 = com.google.android.gms.internal.measurement.zzgz.zzj     // Catch: java.lang.Throwable -> Lb0
            int r4 = r4.length     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb0
            android.net.Uri r6 = com.google.android.gms.internal.measurement.zzgz.zza
            java.lang.String[] r9 = new java.lang.String[r1]
            r9[r2] = r12
            r8 = 0
            r10 = 0
            r7 = 0
            r5 = r11
            android.database.Cursor r11 = r5.query(r6, r7, r8, r9, r10)
            if (r11 != 0) goto L86
            return r3
        L86:
            boolean r13 = r11.moveToFirst()     // Catch: java.lang.Throwable -> Lab
            if (r13 != 0) goto L93
            zzc(r0, r12, r3)     // Catch: java.lang.Throwable -> Lab
            r11.close()
            return r3
        L93:
            java.lang.String r13 = r11.getString(r1)     // Catch: java.lang.Throwable -> Lab
            if (r13 == 0) goto La0
            boolean r1 = r13.equals(r3)     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto La0
            r13 = r3
        La0:
            zzc(r0, r12, r13)     // Catch: java.lang.Throwable -> Lab
            if (r13 != 0) goto La6
            goto La7
        La6:
            r3 = r13
        La7:
            r11.close()
            return r3
        Lab:
            r12 = move-exception
            r11.close()
            throw r12
        Lb0:
            r11 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzgz.zza(android.content.ContentResolver, java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.concurrent.atomic.AtomicBoolean zzb() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicBoolean r0 = com.google.android.gms.internal.measurement.zzgz.zzk
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzgz.zzb():java.util.concurrent.atomic.AtomicBoolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void zzc(java.lang.Object r2, java.lang.String r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.zzgz> r0 = com.google.android.gms.internal.measurement.zzgz.class
            monitor-enter(r0)
            java.lang.Object r1 = com.google.android.gms.internal.measurement.zzgz.zzl     // Catch: java.lang.Throwable -> L13
            if (r2 != r1) goto L11
            java.util.HashMap r2 = com.google.android.gms.internal.measurement.zzgz.zze     // Catch: java.lang.Throwable -> L13
            r2.put(r3, r4)     // Catch: java.lang.Throwable -> L13
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzgz.zzc(java.lang.Object, java.lang.String, java.lang.String):void");
    }
}
