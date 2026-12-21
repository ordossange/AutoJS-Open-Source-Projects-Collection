package com.google.android.gms.internal.common;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzw extends zzj {
    final CharSequence zzb;
    final zzo zzc;
    final boolean zzd;
    int zze;
    int zzf;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected zzw(com.google.android.gms.internal.common.zzx r2, java.lang.CharSequence r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.zze = r0
            com.google.android.gms.internal.common.zzo r0 = com.google.android.gms.internal.common.zzx.zza(r2)
            r1.zzc = r0
            boolean r2 = com.google.android.gms.internal.common.zzx.zzg(r2)
            r1.zzd = r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1.zzf = r2
            r1.zzb = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.common.zzw.<init>(com.google.android.gms.internal.common.zzx, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.common.zzj
    @javax.annotation.CheckForNull
    protected final /* bridge */ /* synthetic */ java.lang.Object zza() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.zze
        L7:
            int r1 = r5.zze
            r2 = -1
            if (r1 == r2) goto L71
            int r1 = r5.zzd(r1)
            if (r1 != r2) goto L1c
            java.lang.CharSequence r1 = r5.zzb
            int r1 = r1.length()
            r5.zze = r2
            r3 = r2
            goto L22
        L1c:
            int r3 = r5.zzc(r1)
            r5.zze = r3
        L22:
            if (r3 != r0) goto L33
            int r3 = r3 + 1
            r5.zze = r3
            java.lang.CharSequence r1 = r5.zzb
            int r1 = r1.length()
            if (r3 <= r1) goto L7
            r5.zze = r2
            goto L7
        L33:
            if (r0 >= r1) goto L3a
            java.lang.CharSequence r3 = r5.zzb
            r3.charAt(r0)
        L3a:
            if (r0 >= r1) goto L43
            java.lang.CharSequence r3 = r5.zzb
            int r4 = r1 + (-1)
            r3.charAt(r4)
        L43:
            boolean r3 = r5.zzd
            if (r3 == 0) goto L4c
            if (r0 != r1) goto L4c
            int r0 = r5.zze
            goto L7
        L4c:
            int r3 = r5.zzf
            r4 = 1
            if (r3 != r4) goto L63
            java.lang.CharSequence r1 = r5.zzb
            int r1 = r1.length()
            r5.zze = r2
            if (r1 <= r0) goto L66
            java.lang.CharSequence r2 = r5.zzb
            int r3 = r1 + (-1)
            r2.charAt(r3)
            goto L66
        L63:
            int r3 = r3 + r2
            r5.zzf = r3
        L66:
            java.lang.CharSequence r2 = r5.zzb
            java.lang.CharSequence r0 = r2.subSequence(r0, r1)
            java.lang.String r0 = r0.toString()
            goto L75
        L71:
            r5.zzb()
            r0 = 0
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.common.zzw.zza():java.lang.Object");
    }

    abstract int zzc(int i);

    abstract int zzd(int i);
}
