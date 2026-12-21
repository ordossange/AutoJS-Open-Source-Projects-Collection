package com.google.android.gms.common.images;

import com.google.android.gms.common.images.ImageManager;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zaf extends zag {
    private final WeakReference<ImageManager.OnImageLoadedListener> zac;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zaf(com.google.android.gms.common.images.ImageManager.OnImageLoadedListener r2, android.net.Uri r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r3, r0)
            com.google.android.gms.common.internal.Asserts.checkNotNull(r2)
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r1.zac = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zaf.<init>(com.google.android.gms.common.images.ImageManager$OnImageLoadedListener, android.net.Uri):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != r5) goto L9
            return r0
        L9:
            boolean r1 = r5 instanceof com.google.android.gms.common.images.zaf
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            com.google.android.gms.common.images.zaf r5 = (com.google.android.gms.common.images.zaf) r5
            java.lang.ref.WeakReference<com.google.android.gms.common.images.ImageManager$OnImageLoadedListener> r1 = r4.zac
            java.lang.Object r1 = r1.get()
            com.google.android.gms.common.images.ImageManager$OnImageLoadedListener r1 = (com.google.android.gms.common.images.ImageManager.OnImageLoadedListener) r1
            java.lang.ref.WeakReference<com.google.android.gms.common.images.ImageManager$OnImageLoadedListener> r3 = r5.zac
            java.lang.Object r3 = r3.get()
            com.google.android.gms.common.images.ImageManager$OnImageLoadedListener r3 = (com.google.android.gms.common.images.ImageManager.OnImageLoadedListener) r3
            if (r3 == 0) goto L36
            if (r1 == 0) goto L36
            boolean r1 = com.google.android.gms.common.internal.Objects.equal(r3, r1)
            if (r1 == 0) goto L36
            com.google.android.gms.common.images.zad r5 = r5.zaa
            com.google.android.gms.common.images.zad r1 = r4.zaa
            boolean r5 = com.google.android.gms.common.internal.Objects.equal(r5, r1)
            if (r5 == 0) goto L36
            return r0
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zaf.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int hashCode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.images.zad r0 = r1.zaa
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = com.google.android.gms.common.internal.Objects.hashCode(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zaf.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.images.zag
    protected final void zaa(android.graphics.drawable.Drawable r2, boolean r3, boolean r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L18
            java.lang.ref.WeakReference<com.google.android.gms.common.images.ImageManager$OnImageLoadedListener> r3 = r1.zac
            java.lang.Object r3 = r3.get()
            com.google.android.gms.common.images.ImageManager$OnImageLoadedListener r3 = (com.google.android.gms.common.images.ImageManager.OnImageLoadedListener) r3
            if (r3 == 0) goto L18
            com.google.android.gms.common.images.zad r4 = r1.zaa
            android.net.Uri r4 = r4.zaa
            r3.onImageLoaded(r4, r2, r5)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zaf.zaa(android.graphics.drawable.Drawable, boolean, boolean, boolean):void");
    }
}
