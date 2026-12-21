package com.google.android.gms.measurement.internal;

import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzgg extends Thread {
    final /* synthetic */ zzgh zza;
    private final Object zzb;
    private final BlockingQueue zzc;
    private boolean zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzgg(com.google.android.gms.measurement.internal.zzgh r2, java.lang.String r3, java.util.concurrent.BlockingQueue r4) {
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
            r2 = 0
            r1.zzd = r2
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.zzb = r2
            r1.zzc = r4
            r1.setName(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgg.<init>(com.google.android.gms.measurement.internal.zzgh, java.lang.String, java.util.concurrent.BlockingQueue):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzb() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgh r0 = r4.zza
            java.lang.Object r0 = com.google.android.gms.measurement.internal.zzgh.zzc(r0)
            monitor-enter(r0)
            boolean r1 = r4.zzd     // Catch: java.lang.Throwable -> L4d
            if (r1 != 0) goto L4b
            com.google.android.gms.measurement.internal.zzgh r1 = r4.zza     // Catch: java.lang.Throwable -> L4d
            java.util.concurrent.Semaphore r1 = com.google.android.gms.measurement.internal.zzgh.zzj(r1)     // Catch: java.lang.Throwable -> L4d
            r1.release()     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.measurement.internal.zzgh r1 = r4.zza     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r1 = com.google.android.gms.measurement.internal.zzgh.zzc(r1)     // Catch: java.lang.Throwable -> L4d
            r1.notifyAll()     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.measurement.internal.zzgh r1 = r4.zza     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.measurement.internal.zzgg r2 = com.google.android.gms.measurement.internal.zzgh.zzb(r1)     // Catch: java.lang.Throwable -> L4d
            r3 = 0
            if (r4 != r2) goto L2f
            com.google.android.gms.measurement.internal.zzgh.zzm(r1, r3)     // Catch: java.lang.Throwable -> L4d
            goto L48
        L2f:
            com.google.android.gms.measurement.internal.zzgg r2 = com.google.android.gms.measurement.internal.zzgh.zza(r1)     // Catch: java.lang.Throwable -> L4d
            if (r4 != r2) goto L39
            com.google.android.gms.measurement.internal.zzgh.zzl(r1, r3)     // Catch: java.lang.Throwable -> L4d
            goto L48
        L39:
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Throwable -> L4d
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r2 = "Current scheduler thread is neither worker nor network"
            r1.zza(r2)     // Catch: java.lang.Throwable -> L4d
        L48:
            r1 = 1
            r4.zzd = r1     // Catch: java.lang.Throwable -> L4d
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            return
        L4d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgg.zzb():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzc(java.lang.InterruptedException r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgh r0 = r3.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzk()
            java.lang.String r1 = r3.getName()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = " was interrupted"
            java.lang.String r1 = r1.concat(r2)
            r0.zzb(r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgg.zzc(java.lang.InterruptedException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            r1 = 1
            if (r0 != 0) goto L19
            com.google.android.gms.measurement.internal.zzgh r2 = r6.zza     // Catch: java.lang.InterruptedException -> L14
            java.util.concurrent.Semaphore r2 = com.google.android.gms.measurement.internal.zzgh.zzj(r2)     // Catch: java.lang.InterruptedException -> L14
            r2.acquire()     // Catch: java.lang.InterruptedException -> L14
            r0 = r1
            goto L6
        L14:
            r1 = move-exception
            r6.zzc(r1)
            goto L6
        L19:
            int r0 = android.os.Process.myTid()     // Catch: java.lang.Throwable -> L87
            int r0 = android.os.Process.getThreadPriority(r0)     // Catch: java.lang.Throwable -> L87
        L21:
            java.util.concurrent.BlockingQueue r2 = r6.zzc     // Catch: java.lang.Throwable -> L87
            java.lang.Object r2 = r2.poll()     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.measurement.internal.zzgf r2 = (com.google.android.gms.measurement.internal.zzgf) r2     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L3a
            boolean r3 = r2.zza     // Catch: java.lang.Throwable -> L87
            if (r1 == r3) goto L32
            r3 = 10
            goto L33
        L32:
            r3 = r0
        L33:
            android.os.Process.setThreadPriority(r3)     // Catch: java.lang.Throwable -> L87
            r2.run()     // Catch: java.lang.Throwable -> L87
            goto L21
        L3a:
            java.lang.Object r2 = r6.zzb     // Catch: java.lang.Throwable -> L87
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L87
            java.util.concurrent.BlockingQueue r3 = r6.zzc     // Catch: java.lang.Throwable -> L84
            java.lang.Object r3 = r3.peek()     // Catch: java.lang.Throwable -> L84
            if (r3 != 0) goto L56
            com.google.android.gms.measurement.internal.zzgh r3 = r6.zza     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.measurement.internal.zzgh.zzr(r3)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r3 = r6.zzb     // Catch: java.lang.InterruptedException -> L52 java.lang.Throwable -> L84
            r4 = 30000(0x7530, double:1.4822E-319)
            r3.wait(r4)     // Catch: java.lang.InterruptedException -> L52 java.lang.Throwable -> L84
            goto L56
        L52:
            r3 = move-exception
            r6.zzc(r3)     // Catch: java.lang.Throwable -> L84
        L56:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.measurement.internal.zzgh r2 = r6.zza     // Catch: java.lang.Throwable -> L87
            java.lang.Object r2 = com.google.android.gms.measurement.internal.zzgh.zzc(r2)     // Catch: java.lang.Throwable -> L87
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L87
            java.util.concurrent.BlockingQueue r3 = r6.zzc     // Catch: java.lang.Throwable -> L81
            java.lang.Object r3 = r3.peek()     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L7f
            com.google.android.gms.measurement.internal.zzgh r0 = r6.zza     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.measurement.internal.zzag r0 = r0.zzf()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.measurement.internal.zzem r1 = com.google.android.gms.measurement.internal.zzen.zzaf     // Catch: java.lang.Throwable -> L81
            r3 = 0
            boolean r0 = r0.zzs(r3, r1)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L7a
            r6.zzb()     // Catch: java.lang.Throwable -> L81
        L7a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L81
            r6.zzb()
            return
        L7f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L81
            goto L21
        L81:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L81
            throw r0     // Catch: java.lang.Throwable -> L87
        L84:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L84
            throw r0     // Catch: java.lang.Throwable -> L87
        L87:
            r0 = move-exception
            r6.zzb()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgg.run():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zza() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.zzb
            monitor-enter(r0)
            java.lang.Object r1 = r2.zzb     // Catch: java.lang.Throwable -> Lf
            r1.notifyAll()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgg.zza():void");
    }
}
