package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface zzap {
    public static final zzap zzf;
    public static final zzap zzg;
    public static final zzap zzh;
    public static final zzap zzi;
    public static final zzap zzj;
    public static final zzap zzk;
    public static final zzap zzl;
    public static final zzap zzm;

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
            com.google.android.gms.internal.measurement.zzau r0 = new com.google.android.gms.internal.measurement.zzau
            r0.<init>()
            com.google.android.gms.internal.measurement.zzap.zzf = r0
            com.google.android.gms.internal.measurement.zzan r0 = new com.google.android.gms.internal.measurement.zzan
            r0.<init>()
            com.google.android.gms.internal.measurement.zzap.zzg = r0
            com.google.android.gms.internal.measurement.zzag r0 = new com.google.android.gms.internal.measurement.zzag
            java.lang.String r1 = "continue"
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzap.zzh = r0
            com.google.android.gms.internal.measurement.zzag r0 = new com.google.android.gms.internal.measurement.zzag
            java.lang.String r1 = "break"
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzap.zzi = r0
            com.google.android.gms.internal.measurement.zzag r0 = new com.google.android.gms.internal.measurement.zzag
            java.lang.String r1 = "return"
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzap.zzj = r0
            com.google.android.gms.internal.measurement.zzaf r0 = new com.google.android.gms.internal.measurement.zzaf
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzap.zzk = r0
            com.google.android.gms.internal.measurement.zzaf r0 = new com.google.android.gms.internal.measurement.zzaf
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzap.zzl = r0
            com.google.android.gms.internal.measurement.zzat r0 = new com.google.android.gms.internal.measurement.zzat
            java.lang.String r1 = ""
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzap.zzm = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzap.<clinit>():void");
    }

    zzap zzbQ(String str, zzg zzgVar, List list);

    zzap zzd();

    Boolean zzg();

    Double zzh();

    String zzi();

    Iterator zzl();
}
