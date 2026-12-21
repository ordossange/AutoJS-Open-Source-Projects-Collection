package com.google.android.gms.common;

import android.content.Context;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zac extends zaq {
    final /* synthetic */ GoogleApiAvailability zaa;
    private final Context zab;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zac(com.google.android.gms.common.GoogleApiAvailability r2, android.content.Context r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaa = r2
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L12
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            goto L16
        L12:
            android.os.Looper r2 = android.os.Looper.myLooper()
        L16:
            r1.<init>(r2)
            android.content.Context r2 = r3.getApplicationContext()
            r1.zab = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.zac.<init>(com.google.android.gms.common.GoogleApiAvailability, android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.what
            r1 = 1
            if (r0 == r1) goto L25
            int r3 = r3.what
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 50
            r0.<init>(r1)
            java.lang.String r1 = "Don't know how to handle this message: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = "GoogleApiAvailability"
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r3, r0)
            return
        L25:
            com.google.android.gms.common.GoogleApiAvailability r3 = r2.zaa
            android.content.Context r0 = r2.zab
            int r3 = r3.isGooglePlayServicesAvailable(r0)
            com.google.android.gms.common.GoogleApiAvailability r0 = r2.zaa
            boolean r0 = r0.isUserResolvableError(r3)
            if (r0 == 0) goto L3c
            com.google.android.gms.common.GoogleApiAvailability r0 = r2.zaa
            android.content.Context r1 = r2.zab
            r0.showErrorNotification(r1, r3)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.zac.handleMessage(android.os.Message):void");
    }
}
