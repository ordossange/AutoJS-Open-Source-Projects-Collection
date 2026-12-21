package com.google.android.gms.security;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.security.ProviderInstaller;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zza extends AsyncTask {
    final /* synthetic */ Context zza;
    final /* synthetic */ ProviderInstaller.ProviderInstallListener zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zza(android.content.Context r2, com.google.android.gms.security.ProviderInstaller.ProviderInstallListener r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.zzb = r3
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.zza.<init>(android.content.Context, com.google.android.gms.security.ProviderInstaller$ProviderInstallListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ java.lang.Object doInBackground(java.lang.Object[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Void[] r2 = (java.lang.Void[]) r2
            android.content.Context r2 = r1.zza     // Catch: com.google.android.gms.common.GooglePlayServicesNotAvailableException -> L12 com.google.android.gms.common.GooglePlayServicesRepairableException -> L1a
            com.google.android.gms.security.ProviderInstaller.installIfNeeded(r2)     // Catch: com.google.android.gms.common.GooglePlayServicesNotAvailableException -> L12 com.google.android.gms.common.GooglePlayServicesRepairableException -> L1a
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L23
        L12:
            r2 = move-exception
            int r2 = r2.errorCode
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L23
        L1a:
            r2 = move-exception
            int r2 = r2.getConnectionStatusCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.zza.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r0 = r5.intValue()
            if (r0 != 0) goto L13
            com.google.android.gms.security.ProviderInstaller$ProviderInstallListener r5 = r4.zzb
            r5.onProviderInstalled()
            return
        L13:
            com.google.android.gms.common.GoogleApiAvailabilityLight r0 = com.google.android.gms.security.ProviderInstaller.zza()
            android.content.Context r1 = r4.zza
            int r2 = r5.intValue()
            java.lang.String r3 = "pi"
            android.content.Intent r0 = r0.getErrorResolutionIntent(r1, r2, r3)
            com.google.android.gms.security.ProviderInstaller$ProviderInstallListener r1 = r4.zzb
            int r5 = r5.intValue()
            r1.onProviderInstallFailed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.zza.onPostExecute(java.lang.Object):void");
    }
}
