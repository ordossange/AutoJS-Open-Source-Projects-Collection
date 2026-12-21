package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zza implements Runnable {
    final /* synthetic */ LifecycleCallback zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzb zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zza(com.google.android.gms.common.api.internal.zzb r2, com.google.android.gms.common.api.internal.LifecycleCallback r3, java.lang.String r4) {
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
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zza.<init>(com.google.android.gms.common.api.internal.zzb, com.google.android.gms.common.api.internal.LifecycleCallback, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zzb r0 = r3.zzc
            int r1 = com.google.android.gms.common.api.internal.zzb.zza(r0)
            if (r1 <= 0) goto L24
            com.google.android.gms.common.api.internal.LifecycleCallback r1 = r3.zza
            android.os.Bundle r2 = com.google.android.gms.common.api.internal.zzb.zzb(r0)
            if (r2 == 0) goto L20
            android.os.Bundle r0 = com.google.android.gms.common.api.internal.zzb.zzb(r0)
            java.lang.String r2 = r3.zzb
            android.os.Bundle r0 = r0.getBundle(r2)
            goto L21
        L20:
            r0 = 0
        L21:
            r1.onCreate(r0)
        L24:
            com.google.android.gms.common.api.internal.zzb r0 = r3.zzc
            int r0 = com.google.android.gms.common.api.internal.zzb.zza(r0)
            r1 = 2
            if (r0 < r1) goto L32
            com.google.android.gms.common.api.internal.LifecycleCallback r0 = r3.zza
            r0.onStart()
        L32:
            com.google.android.gms.common.api.internal.zzb r0 = r3.zzc
            int r0 = com.google.android.gms.common.api.internal.zzb.zza(r0)
            r1 = 3
            if (r0 < r1) goto L40
            com.google.android.gms.common.api.internal.LifecycleCallback r0 = r3.zza
            r0.onResume()
        L40:
            com.google.android.gms.common.api.internal.zzb r0 = r3.zzc
            int r0 = com.google.android.gms.common.api.internal.zzb.zza(r0)
            r1 = 4
            if (r0 < r1) goto L4e
            com.google.android.gms.common.api.internal.LifecycleCallback r0 = r3.zza
            r0.onStop()
        L4e:
            com.google.android.gms.common.api.internal.zzb r0 = r3.zzc
            int r0 = com.google.android.gms.common.api.internal.zzb.zza(r0)
            r1 = 5
            if (r0 < r1) goto L5c
            com.google.android.gms.common.api.internal.LifecycleCallback r0 = r3.zza
            r0.onDestroy()
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zza.run():void");
    }
}
