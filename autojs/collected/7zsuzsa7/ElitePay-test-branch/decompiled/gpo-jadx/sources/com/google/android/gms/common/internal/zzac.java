package com.google.android.gms.common.internal;

import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzac implements IGmsServiceBroker {
    private final IBinder zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzac(android.os.IBinder r2) {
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzac.<init>(android.os.IBinder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.IBinder r0 = r1.zza
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzac.asBinder():android.os.IBinder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void getService(com.google.android.gms.common.internal.IGmsCallbacks r4, com.google.android.gms.common.internal.GetServiceRequest r5) throws android.os.RemoteException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.Parcel r1 = android.os.Parcel.obtain()
            java.lang.String r2 = "com.google.android.gms.common.internal.IGmsServiceBroker"
            r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L19
            android.os.IBinder r4 = r4.asBinder()     // Catch: java.lang.Throwable -> L3c
            goto L1a
        L19:
            r4 = 0
        L1a:
            r0.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r5 == 0) goto L28
            r2 = 1
            r0.writeInt(r2)     // Catch: java.lang.Throwable -> L3c
            com.google.android.gms.common.internal.zzm.zza(r5, r0, r4)     // Catch: java.lang.Throwable -> L3c
            goto L2b
        L28:
            r0.writeInt(r4)     // Catch: java.lang.Throwable -> L3c
        L2b:
            android.os.IBinder r5 = r3.zza     // Catch: java.lang.Throwable -> L3c
            r2 = 46
            r5.transact(r2, r0, r1, r4)     // Catch: java.lang.Throwable -> L3c
            r1.readException()     // Catch: java.lang.Throwable -> L3c
            r1.recycle()
            r0.recycle()
            return
        L3c:
            r4 = move-exception
            r1.recycle()
            r0.recycle()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzac.getService(com.google.android.gms.common.internal.IGmsCallbacks, com.google.android.gms.common.internal.GetServiceRequest):void");
    }
}
