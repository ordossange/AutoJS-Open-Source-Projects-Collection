package com.google.android.gms.measurement.internal;

import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlp implements Parcelable.Creator {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzlp() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlp.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void zza(com.google.android.gms.measurement.internal.zzlo r5, android.os.Parcel r6, int r7) {
        /*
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
            java.lang.String r0 = r5.zzb
            r1 = 2
            r2 = 0
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r1, r0, r2)
            r0 = 3
            long r3 = r5.zzc
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLong(r6, r0, r3)
            r0 = 4
            java.lang.Long r1 = r5.zzd
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeLongObject(r6, r0, r1, r2)
            r0 = 5
            r1 = 0
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeFloatObject(r6, r0, r1, r2)
            r0 = 6
            java.lang.String r1 = r5.zze
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r0, r1, r2)
            r0 = 7
            java.lang.String r1 = r5.zzf
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeString(r6, r0, r1, r2)
            r0 = 8
            java.lang.Double r5 = r5.zzg
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeDoubleObject(r6, r0, r5, r2)
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.finishObjectHeader(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlp.zza(com.google.android.gms.measurement.internal.zzlo, android.os.Parcel, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r17) {
        /*
            r16 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            int r1 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.validateObjectHeader(r17)
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = r2
            r8 = r3
            r11 = r8
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r9 = r4
        L17:
            int r2 = r17.dataPosition()
            if (r2 >= r1) goto L5c
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readHeader(r17)
            int r3 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.getFieldId(r2)
            switch(r3) {
                case 1: goto L56;
                case 2: goto L50;
                case 3: goto L4a;
                case 4: goto L44;
                case 5: goto L3e;
                case 6: goto L38;
                case 7: goto L32;
                case 8: goto L2c;
                default: goto L28;
            }
        L28:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader.skipUnknownField(r0, r2)
            goto L17
        L2c:
            java.lang.Double r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readDoubleObject(r0, r2)
            r15 = r2
            goto L17
        L32:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r0, r2)
            r14 = r2
            goto L17
        L38:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r0, r2)
            r13 = r2
            goto L17
        L3e:
            java.lang.Float r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloatObject(r0, r2)
            r12 = r2
            goto L17
        L44:
            java.lang.Long r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readLongObject(r0, r2)
            r11 = r2
            goto L17
        L4a:
            long r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readLong(r0, r2)
            r9 = r2
            goto L17
        L50:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r0, r2)
            r8 = r2
            goto L17
        L56:
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readInt(r0, r2)
            r7 = r2
            goto L17
        L5c:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader.ensureAtEnd(r0, r1)
            com.google.android.gms.measurement.internal.zzlo r0 = new com.google.android.gms.measurement.internal.zzlo
            r6 = r0
            r6.<init>(r7, r8, r9, r11, r12, r13, r14, r15)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlp.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzlo[] r2 = new com.google.android.gms.measurement.internal.zzlo[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlp.newArray(int):java.lang.Object[]");
    }
}
