package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zac implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final Uri zab;
    private final Bitmap zac;
    private final CountDownLatch zad;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zac(com.google.android.gms.common.images.ImageManager r2, android.net.Uri r3, android.graphics.Bitmap r4, boolean r5, java.util.concurrent.CountDownLatch r6) {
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
            r1.zad = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zac.<init>(com.google.android.gms.common.images.ImageManager, android.net.Uri, android.graphics.Bitmap, boolean, java.util.concurrent.CountDownLatch):void");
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
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "OnBitmapLoadedRunnable must be executed in the main thread"
            com.google.android.gms.common.internal.Asserts.checkMainThread(r0)
            android.graphics.Bitmap r0 = r10.zac
            com.google.android.gms.common.images.ImageManager r1 = r10.zaa
            java.util.Map r1 = com.google.android.gms.common.images.ImageManager.zah(r1)
            android.net.Uri r2 = r10.zab
            java.lang.Object r1 = r1.remove(r2)
            com.google.android.gms.common.images.ImageManager$ImageReceiver r1 = (com.google.android.gms.common.images.ImageManager.ImageReceiver) r1
            if (r1 == 0) goto L6e
            java.util.ArrayList r1 = com.google.android.gms.common.images.ImageManager.ImageReceiver.zaa(r1)
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L26:
            if (r4 >= r2) goto L6e
            java.lang.Object r5 = r1.get(r4)
            com.google.android.gms.common.images.zag r5 = (com.google.android.gms.common.images.zag) r5
            android.graphics.Bitmap r6 = r10.zac
            if (r6 == 0) goto L3e
            if (r0 == 0) goto L3e
            com.google.android.gms.common.images.ImageManager r7 = r10.zaa
            android.content.Context r7 = com.google.android.gms.common.images.ImageManager.zaa(r7)
            r5.zac(r7, r6, r3)
            goto L5e
        L3e:
            com.google.android.gms.common.images.ImageManager r6 = r10.zaa
            java.util.Map r6 = com.google.android.gms.common.images.ImageManager.zaf(r6)
            android.net.Uri r7 = r10.zab
            long r8 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r6.put(r7, r8)
            com.google.android.gms.common.images.ImageManager r6 = r10.zaa
            android.content.Context r7 = com.google.android.gms.common.images.ImageManager.zaa(r6)
            com.google.android.gms.internal.base.zak r6 = com.google.android.gms.common.images.ImageManager.zac(r6)
            r5.zab(r7, r6, r3)
        L5e:
            boolean r6 = r5 instanceof com.google.android.gms.common.images.zaf
            if (r6 != 0) goto L6b
            com.google.android.gms.common.images.ImageManager r6 = r10.zaa
            java.util.Map r6 = com.google.android.gms.common.images.ImageManager.zag(r6)
            r6.remove(r5)
        L6b:
            int r4 = r4 + 1
            goto L26
        L6e:
            java.util.concurrent.CountDownLatch r0 = r10.zad
            r0.countDown()
            java.lang.Object r0 = com.google.android.gms.common.images.ImageManager.zad()
            monitor-enter(r0)
            java.util.HashSet r1 = com.google.android.gms.common.images.ImageManager.zae()     // Catch: java.lang.Throwable -> L83
            android.net.Uri r2 = r10.zab     // Catch: java.lang.Throwable -> L83
            r1.remove(r2)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L83
            return
        L83:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L83
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zac.run():void");
    }
}
