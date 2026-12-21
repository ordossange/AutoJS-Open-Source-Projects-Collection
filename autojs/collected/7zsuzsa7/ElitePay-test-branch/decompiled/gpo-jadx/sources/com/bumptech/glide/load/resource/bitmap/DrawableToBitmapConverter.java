package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* JADX INFO: loaded from: classes.dex */
final class DrawableToBitmapConverter {
    private static final BitmapPool NO_RECYCLE_BITMAP_POOL;
    private static final String TAG = "DrawableToBitmap";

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
            com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter$1 r0 = new com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter$1
            r0.<init>()
            com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.NO_RECYCLE_BITMAP_POOL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DrawableToBitmapConverter() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.load.engine.Resource<android.graphics.Bitmap> convert(com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r2, android.graphics.drawable.Drawable r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r3 = r3.getCurrent()
            boolean r0 = r3 instanceof android.graphics.drawable.BitmapDrawable
            r1 = 0
            if (r0 == 0) goto L15
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            android.graphics.Bitmap r3 = r3.getBitmap()
            goto L20
        L15:
            boolean r0 = r3 instanceof android.graphics.drawable.Animatable
            if (r0 != 0) goto L1f
            android.graphics.Bitmap r3 = drawToBitmap(r2, r3, r4, r5)
            r1 = 1
            goto L20
        L1f:
            r3 = 0
        L20:
            if (r1 == 0) goto L23
            goto L25
        L23:
            com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r2 = com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.NO_RECYCLE_BITMAP_POOL
        L25:
            com.bumptech.glide.load.resource.bitmap.BitmapResource r2 = com.bumptech.glide.load.resource.bitmap.BitmapResource.obtain(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.convert(com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool, android.graphics.drawable.Drawable, int, int):com.bumptech.glide.load.engine.Resource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Bitmap drawToBitmap(com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r6, android.graphics.drawable.Drawable r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Unable to draw "
            r1 = 5
            r2 = 0
            java.lang.String r3 = "DrawableToBitmap"
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 != r4) goto L32
            int r5 = r7.getIntrinsicWidth()
            if (r5 > 0) goto L32
            boolean r6 = android.util.Log.isLoggable(r3, r1)
            if (r6 == 0) goto L31
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r3, r6)
        L31:
            return r2
        L32:
            if (r9 != r4) goto L57
            int r4 = r7.getIntrinsicHeight()
            if (r4 > 0) goto L57
            boolean r6 = android.util.Log.isLoggable(r3, r1)
            if (r6 == 0) goto L56
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r3, r6)
        L56:
            return r2
        L57:
            int r0 = r7.getIntrinsicWidth()
            if (r0 <= 0) goto L61
            int r8 = r7.getIntrinsicWidth()
        L61:
            int r0 = r7.getIntrinsicHeight()
            if (r0 <= 0) goto L6b
            int r9 = r7.getIntrinsicHeight()
        L6b:
            java.util.concurrent.locks.Lock r0 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.getBitmapDrawableLock()
            r0.lock()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = r6.get(r8, r9, r1)
            android.graphics.Canvas r1 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L8b
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L8b
            r3 = 0
            r7.setBounds(r3, r3, r8, r9)     // Catch: java.lang.Throwable -> L8b
            r7.draw(r1)     // Catch: java.lang.Throwable -> L8b
            r1.setBitmap(r2)     // Catch: java.lang.Throwable -> L8b
            r0.unlock()
            return r6
        L8b:
            r6 = move-exception
            r0.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.drawToBitmap(com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool, android.graphics.drawable.Drawable, int, int):android.graphics.Bitmap");
    }
}
