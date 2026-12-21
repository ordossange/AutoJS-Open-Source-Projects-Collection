package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zaa implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final Uri zab;
    private final ParcelFileDescriptor zac;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zaa(com.google.android.gms.common.images.ImageManager r2, android.net.Uri r3, android.os.ParcelFileDescriptor r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaa = r2
            r1.<init>()
            r1.zab = r3
            r1.zac = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zaa.<init>(com.google.android.gms.common.images.ImageManager, android.net.Uri, android.os.ParcelFileDescriptor):void");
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
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "LoadBitmapFromDiskRunnable can't be executed in the main thread"
            com.google.android.gms.common.internal.Asserts.checkNotMainThread(r0)
            android.os.ParcelFileDescriptor r0 = r12.zac
            r1 = 1
            r2 = 0
            r3 = 0
            java.lang.String r4 = "ImageManager"
            if (r0 == 0) goto L45
            java.io.FileDescriptor r0 = r0.getFileDescriptor()     // Catch: java.lang.OutOfMemoryError -> L1d
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFileDescriptor(r0)     // Catch: java.lang.OutOfMemoryError -> L1d
            r2 = r0
            goto L39
        L1d:
            r0 = move-exception
            android.net.Uri r3 = r12.zab
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r5 = java.lang.String.valueOf(r3)
            r5.length()
            java.lang.String r5 = "OOM while loading bitmap for uri: "
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r5.concat(r3)
            android.util.Log.e(r4, r3, r0)
            r3 = r1
        L39:
            android.os.ParcelFileDescriptor r0 = r12.zac     // Catch: java.io.IOException -> L3f
            r0.close()     // Catch: java.io.IOException -> L3f
            goto L45
        L3f:
            r0 = move-exception
            java.lang.String r5 = "closed failed"
            android.util.Log.e(r4, r5, r0)
        L45:
            r9 = r2
            r10 = r3
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r0.<init>(r1)
            com.google.android.gms.common.images.ImageManager r7 = r12.zaa
            android.os.Handler r1 = com.google.android.gms.common.images.ImageManager.zab(r7)
            com.google.android.gms.common.images.zac r2 = new com.google.android.gms.common.images.zac
            android.net.Uri r8 = r12.zab
            r6 = r2
            r11 = r0
            r6.<init>(r7, r8, r9, r10, r11)
            r1.post(r2)
            r0.await()     // Catch: java.lang.InterruptedException -> L62
            return
        L62:
            android.net.Uri r0 = r12.zab
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r1.length()
            java.lang.String r1 = "Latch interrupted while posting "
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r1.concat(r0)
            android.util.Log.w(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zaa.run():void");
    }
}
