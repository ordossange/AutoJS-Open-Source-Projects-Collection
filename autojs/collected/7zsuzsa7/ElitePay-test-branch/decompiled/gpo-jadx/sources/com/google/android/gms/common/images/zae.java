package com.google.android.gms.common.images;

import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zae extends zag {
    private final WeakReference<ImageView> zac;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zae(android.widget.ImageView r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.net.Uri r0 = android.net.Uri.EMPTY
            r1.<init>(r0, r3)
            com.google.android.gms.common.internal.Asserts.checkNotNull(r2)
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r1.zac = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zae.<init>(android.widget.ImageView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r3 != r4) goto L9
            return r0
        L9:
            boolean r1 = r4 instanceof com.google.android.gms.common.images.zae
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            com.google.android.gms.common.images.zae r4 = (com.google.android.gms.common.images.zae) r4
            java.lang.ref.WeakReference<android.widget.ImageView> r1 = r3.zac
            java.lang.Object r1 = r1.get()
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            java.lang.ref.WeakReference<android.widget.ImageView> r4 = r4.zac
            java.lang.Object r4 = r4.get()
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r4 == 0) goto L2c
            if (r1 == 0) goto L2c
            boolean r4 = com.google.android.gms.common.internal.Objects.equal(r4, r1)
            if (r4 == 0) goto L2c
            return r0
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zae.equals(java.lang.Object):boolean");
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
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zae.hashCode():int");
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
    protected final void zaa(android.graphics.drawable.Drawable r3, boolean r4, boolean r5, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference<android.widget.ImageView> r0 = r2.zac
            java.lang.Object r0 = r0.get()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            if (r0 == 0) goto L53
            r1 = 0
            if (r5 != 0) goto L1c
            if (r6 != 0) goto L1c
            boolean r6 = r0 instanceof com.google.android.gms.internal.base.zaj
            if (r6 != 0) goto L19
            goto L1c
        L19:
            com.google.android.gms.internal.base.zaj r0 = (com.google.android.gms.internal.base.zaj) r0
            throw r1
        L1c:
            r6 = 0
            if (r5 != 0) goto L23
            if (r4 == 0) goto L22
            goto L23
        L22:
            r6 = 1
        L23:
            if (r6 == 0) goto L3d
            android.graphics.drawable.Drawable r4 = r0.getDrawable()
            if (r4 == 0) goto L36
            boolean r5 = r4 instanceof com.google.android.gms.internal.base.zai
            if (r5 == 0) goto L37
            com.google.android.gms.internal.base.zai r4 = (com.google.android.gms.internal.base.zai) r4
            android.graphics.drawable.Drawable r4 = r4.zaa()
            goto L37
        L36:
            r4 = r1
        L37:
            com.google.android.gms.internal.base.zai r5 = new com.google.android.gms.internal.base.zai
            r5.<init>(r4, r3)
            r3 = r5
        L3d:
            r0.setImageDrawable(r3)
            boolean r4 = r0 instanceof com.google.android.gms.internal.base.zaj
            if (r4 != 0) goto L50
            if (r3 == 0) goto L53
            if (r6 == 0) goto L53
            com.google.android.gms.internal.base.zai r3 = (com.google.android.gms.internal.base.zai) r3
            r4 = 250(0xfa, float:3.5E-43)
            r3.zab(r4)
            return
        L50:
            com.google.android.gms.internal.base.zaj r0 = (com.google.android.gms.internal.base.zaj) r0
            throw r1
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zae.zaa(android.graphics.drawable.Drawable, boolean, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zae(android.widget.ImageView r2, android.net.Uri r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.zae.<init>(android.widget.ImageView, android.net.Uri):void");
    }
}
