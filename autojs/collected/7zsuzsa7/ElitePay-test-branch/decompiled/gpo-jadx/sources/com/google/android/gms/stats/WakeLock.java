package com.google.android.gms.stats;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import com.google.android.gms.common.util.Clock;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class WakeLock {
    private static final long zzb;
    private static volatile ScheduledExecutorService zzc;
    private static final Object zzd;
    private static volatile zzd zze;
    com.google.android.gms.internal.stats.zzb zza;
    private final Object zzf;
    private final PowerManager.WakeLock zzg;
    private int zzh;
    private Future<?> zzi;
    private long zzj;
    private final Set<zze> zzk;
    private boolean zzl;
    private int zzm;
    private Clock zzn;
    private WorkSource zzo;
    private final String zzp;
    private final String zzq;
    private final Context zzr;
    private final Map<String, zzc> zzs;
    private AtomicInteger zzt;
    private final ScheduledExecutorService zzu;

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
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            r1 = 366(0x16e, double:1.81E-321)
            long r0 = r0.toMillis(r1)
            com.google.android.gms.stats.WakeLock.zzb = r0
            r0 = 0
            com.google.android.gms.stats.WakeLock.zzc = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.stats.WakeLock.zzd = r0
            com.google.android.gms.stats.zzb r0 = new com.google.android.gms.stats.zzb
            r0.<init>()
            com.google.android.gms.stats.WakeLock.zze = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WakeLock(android.content.Context r7, int r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.<init>(android.content.Context, int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void zza(com.google.android.gms.stats.WakeLock r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.zzf
            monitor-enter(r0)
            boolean r1 = r4.isHeld()     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            return
        L10:
            java.lang.String r1 = "WakeLock"
            java.lang.String r2 = r4.zzp     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = " ** IS FORCE-RELEASED ON TIMEOUT **"
            java.lang.String r2 = r2.concat(r3)     // Catch: java.lang.Throwable -> L35
            android.util.Log.e(r1, r2)     // Catch: java.lang.Throwable -> L35
            r4.zzc()     // Catch: java.lang.Throwable -> L35
            boolean r1 = r4.isHeld()     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            return
        L2c:
            r1 = 1
            r4.zzh = r1     // Catch: java.lang.Throwable -> L35
            r1 = 0
            r4.zzd(r1)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            return
        L35:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zza(com.google.android.gms.stats.WakeLock):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.String zzb(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.zzl
            r0 = 0
            if (r2 == 0) goto Ld
            android.text.TextUtils.isEmpty(r0)
        Ld:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zzb(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzc() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<com.google.android.gms.stats.zze> r0 = r2.zzk
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            return
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Set<com.google.android.gms.stats.zze> r1 = r2.zzk
            r0.<init>(r1)
            java.util.Set<com.google.android.gms.stats.zze> r1 = r2.zzk
            r1.clear()
            int r1 = r0.size()
            if (r1 > 0) goto L21
            return
        L21:
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.stats.zze r0 = (com.google.android.gms.stats.zze) r0
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zzc():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzd(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r6 = r5.zzf
            monitor-enter(r6)
            boolean r0 = r5.isHeld()     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L10
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            return
        L10:
            boolean r0 = r5.zzl     // Catch: java.lang.Throwable -> La9
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r5.zzh     // Catch: java.lang.Throwable -> La9
            int r0 = r0 + (-1)
            r5.zzh = r0     // Catch: java.lang.Throwable -> La9
            if (r0 > 0) goto L1e
            goto L22
        L1e:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            return
        L20:
            r5.zzh = r1     // Catch: java.lang.Throwable -> La9
        L22:
            r5.zzc()     // Catch: java.lang.Throwable -> La9
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r0 = r5.zzs     // Catch: java.lang.Throwable -> La9
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> La9
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> La9
        L2f:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> La9
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> La9
            com.google.android.gms.stats.zzc r2 = (com.google.android.gms.stats.zzc) r2     // Catch: java.lang.Throwable -> La9
            r2.zza = r1     // Catch: java.lang.Throwable -> La9
            goto L2f
        L3e:
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r0 = r5.zzs     // Catch: java.lang.Throwable -> La9
            r0.clear()     // Catch: java.lang.Throwable -> La9
            java.util.concurrent.Future<?> r0 = r5.zzi     // Catch: java.lang.Throwable -> La9
            r2 = 0
            if (r0 == 0) goto L51
            r0.cancel(r1)     // Catch: java.lang.Throwable -> La9
            r5.zzi = r2     // Catch: java.lang.Throwable -> La9
            r3 = 0
            r5.zzj = r3     // Catch: java.lang.Throwable -> La9
        L51:
            r5.zzm = r1     // Catch: java.lang.Throwable -> La9
            android.os.PowerManager$WakeLock r0 = r5.zzg     // Catch: java.lang.Throwable -> La9
            boolean r0 = r0.isHeld()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            android.os.PowerManager$WakeLock r0 = r5.zzg     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L69
            r0.release()     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L69
            com.google.android.gms.internal.stats.zzb r0 = r5.zza     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto La7
            r5.zza = r2     // Catch: java.lang.Throwable -> La9
            goto La7
        L67:
            r0 = move-exception
            goto L8f
        L69:
            r0 = move-exception
            java.lang.Class r1 = r0.getClass()     // Catch: java.lang.Throwable -> L67
            java.lang.Class<java.lang.RuntimeException> r3 = java.lang.RuntimeException.class
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L67
            if (r1 == 0) goto L8e
            java.lang.String r1 = "WakeLock"
            java.lang.String r3 = r5.zzp     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L67
            java.lang.String r4 = " failed to release!"
            java.lang.String r3 = r3.concat(r4)     // Catch: java.lang.Throwable -> L67
            android.util.Log.e(r1, r3, r0)     // Catch: java.lang.Throwable -> L67
            com.google.android.gms.internal.stats.zzb r0 = r5.zza     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto La7
            r5.zza = r2     // Catch: java.lang.Throwable -> La9
            goto La7
        L8e:
            throw r0     // Catch: java.lang.Throwable -> L67
        L8f:
            com.google.android.gms.internal.stats.zzb r1 = r5.zza     // Catch: java.lang.Throwable -> La9
            if (r1 == 0) goto L95
            r5.zza = r2     // Catch: java.lang.Throwable -> La9
        L95:
            throw r0     // Catch: java.lang.Throwable -> La9
        L96:
            java.lang.String r0 = "WakeLock"
            java.lang.String r1 = r5.zzp     // Catch: java.lang.Throwable -> La9
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> La9
            java.lang.String r2 = " should be held!"
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> La9
            android.util.Log.e(r0, r1)     // Catch: java.lang.Throwable -> La9
        La7:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            return
        La9:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zzd(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void zze(android.os.PowerManager.WakeLock r1, android.os.WorkSource r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setWorkSource(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9 java.lang.IllegalArgumentException -> Lb
            return
        L9:
            r1 = move-exception
            goto Lc
        Lb:
            r1 = move-exception
        Lc:
            java.lang.String r2 = "WakeLock"
            java.lang.String r1 = r1.toString()
            android.util.Log.wtf(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zze(android.os.PowerManager$WakeLock, android.os.WorkSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void acquire(long r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicInteger r0 = r9.zzt
            r0.incrementAndGet()
            long r0 = com.google.android.gms.stats.WakeLock.zzb
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r0 = java.lang.Math.min(r2, r0)
            r4 = 1
            long r0 = java.lang.Math.max(r0, r4)
            r4 = 0
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 <= 0) goto L25
            long r0 = java.lang.Math.min(r10, r0)
        L25:
            java.lang.Object r10 = r9.zzf
            monitor-enter(r10)
            boolean r11 = r9.isHeld()     // Catch: java.lang.Throwable -> L97
            r4 = 0
            r5 = 0
            if (r11 != 0) goto L40
            com.google.android.gms.internal.stats.zzb r11 = com.google.android.gms.internal.stats.zzb.zza(r4, r5)     // Catch: java.lang.Throwable -> L97
            r9.zza = r11     // Catch: java.lang.Throwable -> L97
            android.os.PowerManager$WakeLock r11 = r9.zzg     // Catch: java.lang.Throwable -> L97
            r11.acquire()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.common.util.Clock r11 = r9.zzn     // Catch: java.lang.Throwable -> L97
            r11.elapsedRealtime()     // Catch: java.lang.Throwable -> L97
        L40:
            int r11 = r9.zzh     // Catch: java.lang.Throwable -> L97
            int r11 = r11 + 1
            r9.zzh = r11     // Catch: java.lang.Throwable -> L97
            int r11 = r9.zzm     // Catch: java.lang.Throwable -> L97
            int r11 = r11 + 1
            r9.zzm = r11     // Catch: java.lang.Throwable -> L97
            r9.zzb(r5)     // Catch: java.lang.Throwable -> L97
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r11 = r9.zzs     // Catch: java.lang.Throwable -> L97
            java.lang.Object r11 = r11.get(r5)     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.stats.zzc r11 = (com.google.android.gms.stats.zzc) r11     // Catch: java.lang.Throwable -> L97
            if (r11 != 0) goto L63
            com.google.android.gms.stats.zzc r11 = new com.google.android.gms.stats.zzc     // Catch: java.lang.Throwable -> L97
            r11.<init>(r5)     // Catch: java.lang.Throwable -> L97
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r6 = r9.zzs     // Catch: java.lang.Throwable -> L97
            r6.put(r5, r11)     // Catch: java.lang.Throwable -> L97
        L63:
            int r5 = r11.zza     // Catch: java.lang.Throwable -> L97
            int r5 = r5 + 1
            r11.zza = r5     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.common.util.Clock r11 = r9.zzn     // Catch: java.lang.Throwable -> L97
            long r5 = r11.elapsedRealtime()     // Catch: java.lang.Throwable -> L97
            long r7 = r2 - r5
            int r11 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r11 <= 0) goto L77
            long r2 = r5 + r0
        L77:
            long r5 = r9.zzj     // Catch: java.lang.Throwable -> L97
            int r11 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r11 <= 0) goto L95
            r9.zzj = r2     // Catch: java.lang.Throwable -> L97
            java.util.concurrent.Future<?> r11 = r9.zzi     // Catch: java.lang.Throwable -> L97
            if (r11 == 0) goto L86
            r11.cancel(r4)     // Catch: java.lang.Throwable -> L97
        L86:
            java.util.concurrent.ScheduledExecutorService r11 = r9.zzu     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.stats.zza r2 = new com.google.android.gms.stats.zza     // Catch: java.lang.Throwable -> L97
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L97
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L97
            java.util.concurrent.ScheduledFuture r11 = r11.schedule(r2, r0, r3)     // Catch: java.lang.Throwable -> L97
            r9.zzi = r11     // Catch: java.lang.Throwable -> L97
        L95:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L97
            return
        L97:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L97
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.acquire(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isHeld() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.zzf
            monitor-enter(r0)
            int r1 = r2.zzh     // Catch: java.lang.Throwable -> L11
            if (r1 <= 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r1
        L11:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.isHeld():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void release() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicInteger r0 = r4.zzt
            int r0 = r0.decrementAndGet()
            if (r0 >= 0) goto L1e
            java.lang.String r0 = "WakeLock"
            java.lang.String r1 = r4.zzp
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = " release without a matched acquire!"
            java.lang.String r1 = r1.concat(r2)
            android.util.Log.e(r0, r1)
        L1e:
            java.lang.Object r0 = r4.zzf
            monitor-enter(r0)
            r1 = 0
            r4.zzb(r1)     // Catch: java.lang.Throwable -> L5c
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r2 = r4.zzs     // Catch: java.lang.Throwable -> L5c
            boolean r2 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L45
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r2 = r4.zzs     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L5c
            com.google.android.gms.stats.zzc r2 = (com.google.android.gms.stats.zzc) r2     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L56
            int r3 = r2.zza     // Catch: java.lang.Throwable -> L5c
            int r3 = r3 + (-1)
            r2.zza = r3     // Catch: java.lang.Throwable -> L5c
            if (r3 != 0) goto L56
            java.util.Map<java.lang.String, com.google.android.gms.stats.zzc> r2 = r4.zzs     // Catch: java.lang.Throwable -> L5c
            r2.remove(r1)     // Catch: java.lang.Throwable -> L5c
            goto L56
        L45:
            java.lang.String r1 = "WakeLock"
            java.lang.String r2 = r4.zzp     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = " counter does not exist"
            java.lang.String r2 = r2.concat(r3)     // Catch: java.lang.Throwable -> L5c
            android.util.Log.w(r1, r2)     // Catch: java.lang.Throwable -> L5c
        L56:
            r1 = 0
            r4.zzd(r1)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            return
        L5c:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.release():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setReferenceCounted(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.zzf
            monitor-enter(r0)
            r1.zzl = r2     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.setReferenceCounted(boolean):void");
    }
}
