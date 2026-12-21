package com.google.android.gms.common.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzab extends com.google.android.gms.internal.common.zzb implements IGmsCallbacks {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzab() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.google.android.gms.common.internal.IGmsCallbacks"
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzab.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean zza(int r3, android.os.Parcel r4, android.os.Parcel r5, int r6) throws android.os.RemoteException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = 1
            if (r3 == r6) goto L3a
            r0 = 2
            if (r3 == r0) goto L27
            r0 = 3
            if (r3 == r0) goto L10
            r3 = 0
            return r3
        L10:
            int r3 = r4.readInt()
            android.os.IBinder r0 = r4.readStrongBinder()
            android.os.Parcelable$Creator<com.google.android.gms.common.internal.zzj> r1 = com.google.android.gms.common.internal.zzj.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.common.zzc.zza(r4, r1)
            com.google.android.gms.common.internal.zzj r1 = (com.google.android.gms.common.internal.zzj) r1
            com.google.android.gms.internal.common.zzc.zzb(r4)
            r2.zzc(r3, r0, r1)
            goto L50
        L27:
            int r3 = r4.readInt()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.common.zzc.zza(r4, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            com.google.android.gms.internal.common.zzc.zzb(r4)
            r2.zzb(r3, r0)
            goto L50
        L3a:
            int r3 = r4.readInt()
            android.os.IBinder r0 = r4.readStrongBinder()
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.common.zzc.zza(r4, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            com.google.android.gms.internal.common.zzc.zzb(r4)
            r2.onPostInitComplete(r3, r0, r1)
        L50:
            r5.writeNoException()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzab.zza(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }
}
