package com.google.android.gms.common.stats;

import android.os.Parcelable;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR;
    final int zza;
    private final long zzb;
    private int zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final int zzg;

    @Nullable
    private final List zzh;
    private final String zzi;
    private final long zzj;
    private int zzk;
    private final String zzl;
    private final float zzm;
    private final long zzn;
    private final boolean zzo;
    private long zzp;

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
            com.google.android.gms.common.stats.zza r0 = new com.google.android.gms.common.stats.zza
            r0.<init>()
            com.google.android.gms.common.stats.WakeLockEvent.CREATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    WakeLockEvent(int r4, long r5, int r7, java.lang.String r8, int r9, @javax.annotation.Nullable java.util.List r10, java.lang.String r11, long r12, int r14, java.lang.String r15, java.lang.String r16, float r17, long r18, java.lang.String r20, boolean r21) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.zza = r1
            r1 = r5
            r0.zzb = r1
            r1 = r7
            r0.zzc = r1
            r1 = r8
            r0.zzd = r1
            r1 = r15
            r0.zze = r1
            r1 = r20
            r0.zzf = r1
            r1 = r9
            r0.zzg = r1
            r1 = -1
            r0.zzp = r1
            r1 = r10
            r0.zzh = r1
            r1 = r11
            r0.zzi = r1
            r1 = r12
            r0.zzj = r1
            r1 = r14
            r0.zzk = r1
            r1 = r16
            r0.zzl = r1
            r1 = r17
            r0.zzm = r1
            r1 = r18
            r0.zzn = r1
            r1 = r21
            r0.zzo = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.<init>(int, long, int, java.lang.String, int, java.util.List, java.lang.String, long, int, java.lang.String, java.lang.String, float, long, java.lang.String, boolean):void");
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
    public final void writeToParcel(android.os.Parcel r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r7 = com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.beginObjectHeader(r6)
            r0 = 1
            int r1 = r5.zza
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeInt(r6, r0, r1)
            r0 = 2
            long r1 = r5.zzb
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r6, r0, r1)
            java.lang.String r0 = r5.zzd
            r1 = 4
            r2 = 0
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r1, r0, r2)
            r0 = 5
            int r1 = r5.zzg
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeInt(r6, r0, r1)
            r0 = 6
            java.util.List r1 = r5.zzh
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeStringList(r6, r0, r1, r2)
            r0 = 8
            long r3 = r5.zzj
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r6, r0, r3)
            r0 = 10
            java.lang.String r1 = r5.zze
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r0, r1, r2)
            r0 = 11
            int r1 = r5.zzc
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeInt(r6, r0, r1)
            r0 = 12
            java.lang.String r1 = r5.zzi
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r0, r1, r2)
            r0 = 13
            java.lang.String r1 = r5.zzl
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r0, r1, r2)
            r0 = 14
            int r1 = r5.zzk
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeInt(r6, r0, r1)
            r0 = 15
            float r1 = r5.zzm
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeFloat(r6, r0, r1)
            r0 = 16
            long r3 = r5.zzn
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r6, r0, r3)
            r0 = 17
            java.lang.String r1 = r5.zzf
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r0, r1, r2)
            r0 = 18
            boolean r1 = r5.zzo
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeBoolean(r6, r0, r1)
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.finishObjectHeader(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.writeToParcel(android.os.Parcel, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zza() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.zzc
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.zza():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzb() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.zzp
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.zzb():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzc() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.zzb
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.zzc():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.stats.StatsEvent
    public final java.lang.String zzd() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r11.zzh
            java.lang.String r1 = r11.zzd
            int r2 = r11.zzg
            java.lang.String r3 = ""
            if (r0 != 0) goto L11
            r0 = r3
            goto L17
        L11:
            java.lang.String r4 = ","
            java.lang.String r0 = android.text.TextUtils.join(r4, r0)
        L17:
            int r4 = r11.zzk
            java.lang.String r5 = r11.zze
            if (r5 != 0) goto L1e
            r5 = r3
        L1e:
            java.lang.String r6 = r11.zzl
            if (r6 != 0) goto L23
            r6 = r3
        L23:
            float r7 = r11.zzm
            java.lang.String r8 = r11.zzf
            if (r8 != 0) goto L2a
            goto L2b
        L2a:
            r3 = r8
        L2b:
            boolean r8 = r11.zzo
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "\t"
            r9.<init>(r10)
            r9.append(r1)
            r9.append(r10)
            r9.append(r2)
            r9.append(r10)
            r9.append(r0)
            r9.append(r10)
            r9.append(r4)
            r9.append(r10)
            r9.append(r5)
            r9.append(r10)
            r9.append(r6)
            r9.append(r10)
            r9.append(r7)
            r9.append(r10)
            r9.append(r3)
            r9.append(r10)
            r9.append(r8)
            java.lang.String r0 = r9.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.WakeLockEvent.zzd():java.lang.String");
    }
}
