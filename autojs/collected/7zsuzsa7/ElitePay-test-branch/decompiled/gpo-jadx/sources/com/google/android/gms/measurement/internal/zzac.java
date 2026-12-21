package com.google.android.gms.measurement.internal;

import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR;
    public String zza;
    public String zzb;
    public zzlo zzc;
    public long zzd;
    public boolean zze;
    public String zzf;
    public final zzaw zzg;
    public long zzh;
    public zzaw zzi;
    public final long zzj;
    public final zzaw zzk;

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
            com.google.android.gms.measurement.internal.zzad r0 = new com.google.android.gms.measurement.internal.zzad
            r0.<init>()
            com.google.android.gms.measurement.internal.zzac.CREATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzac(com.google.android.gms.measurement.internal.zzac r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)
            java.lang.String r0 = r3.zza
            r2.zza = r0
            java.lang.String r0 = r3.zzb
            r2.zzb = r0
            com.google.android.gms.measurement.internal.zzlo r0 = r3.zzc
            r2.zzc = r0
            long r0 = r3.zzd
            r2.zzd = r0
            boolean r0 = r3.zze
            r2.zze = r0
            java.lang.String r0 = r3.zzf
            r2.zzf = r0
            com.google.android.gms.measurement.internal.zzaw r0 = r3.zzg
            r2.zzg = r0
            long r0 = r3.zzh
            r2.zzh = r0
            com.google.android.gms.measurement.internal.zzaw r0 = r3.zzi
            r2.zzi = r0
            long r0 = r3.zzj
            r2.zzj = r0
            com.google.android.gms.measurement.internal.zzaw r3 = r3.zzk
            r2.zzk = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.<init>(com.google.android.gms.measurement.internal.zzac):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.beginObjectHeader(r7)
            java.lang.String r1 = r6.zza
            r2 = 2
            r3 = 0
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r7, r2, r1, r3)
            r1 = 3
            java.lang.String r2 = r6.zzb
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r7, r1, r2, r3)
            r1 = 4
            com.google.android.gms.measurement.internal.zzlo r2 = r6.zzc
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeParcelable(r7, r1, r2, r8, r3)
            r1 = 5
            long r4 = r6.zzd
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r7, r1, r4)
            r1 = 6
            boolean r2 = r6.zze
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeBoolean(r7, r1, r2)
            r1 = 7
            java.lang.String r2 = r6.zzf
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r7, r1, r2, r3)
            r1 = 8
            com.google.android.gms.measurement.internal.zzaw r2 = r6.zzg
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeParcelable(r7, r1, r2, r8, r3)
            r1 = 9
            long r4 = r6.zzh
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r7, r1, r4)
            r1 = 10
            com.google.android.gms.measurement.internal.zzaw r2 = r6.zzi
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeParcelable(r7, r1, r2, r8, r3)
            r1 = 11
            long r4 = r6.zzj
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r7, r1, r4)
            r1 = 12
            com.google.android.gms.measurement.internal.zzaw r2 = r6.zzk
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeParcelable(r7, r1, r2, r8, r3)
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.finishObjectHeader(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.writeToParcel(android.os.Parcel, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzac(java.lang.String r2, java.lang.String r3, com.google.android.gms.measurement.internal.zzlo r4, long r5, boolean r7, java.lang.String r8, com.google.android.gms.measurement.internal.zzaw r9, long r10, com.google.android.gms.measurement.internal.zzaw r12, long r13, com.google.android.gms.measurement.internal.zzaw r15) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zza = r2
            r1.zzb = r3
            r1.zzc = r4
            r1.zzd = r5
            r1.zze = r7
            r1.zzf = r8
            r1.zzg = r9
            r1.zzh = r10
            r1.zzi = r12
            r1.zzj = r13
            r1.zzk = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.<init>(java.lang.String, java.lang.String, com.google.android.gms.measurement.internal.zzlo, long, boolean, java.lang.String, com.google.android.gms.measurement.internal.zzaw, long, com.google.android.gms.measurement.internal.zzaw, long, com.google.android.gms.measurement.internal.zzaw):void");
    }
}
