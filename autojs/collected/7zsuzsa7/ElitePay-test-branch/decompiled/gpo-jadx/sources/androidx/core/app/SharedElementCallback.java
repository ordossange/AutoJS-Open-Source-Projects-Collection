package androidx.core.app;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public abstract class SharedElementCallback {
    private static final String BUNDLE_SNAPSHOT_BITMAP = "sharedElement:snapshot:bitmap";
    private static final String BUNDLE_SNAPSHOT_IMAGE_MATRIX = "sharedElement:snapshot:imageMatrix";
    private static final String BUNDLE_SNAPSHOT_IMAGE_SCALETYPE = "sharedElement:snapshot:imageScaleType";
    private static final int MAX_IMAGE_SIZE = 1048576;
    private Matrix mTempMatrix;

    public interface OnSharedElementsReadyListener {
        void onSharedElementsReady();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onMapSharedElements(java.util.List<java.lang.String> r2, java.util.Map<java.lang.String, android.view.View> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onMapSharedElements(java.util.List, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onRejectSharedElements(java.util.List<android.view.View> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onRejectSharedElements(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onSharedElementEnd(java.util.List<java.lang.String> r2, java.util.List<android.view.View> r3, java.util.List<android.view.View> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onSharedElementEnd(java.util.List, java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onSharedElementStart(java.util.List<java.lang.String> r2, java.util.List<android.view.View> r3, java.util.List<android.view.View> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onSharedElementStart(java.util.List, java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SharedElementCallback() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.os.Parcelable onCaptureSharedElementSnapshot(android.view.View r5, android.graphics.Matrix r6, android.graphics.RectF r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof android.widget.ImageView
            if (r0 == 0) goto L4e
            r0 = r5
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            android.graphics.drawable.Drawable r2 = r0.getBackground()
            if (r1 == 0) goto L4e
            if (r2 != 0) goto L4e
            android.graphics.Bitmap r1 = createDrawableBitmap(r1)
            if (r1 == 0) goto L4e
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "sharedElement:snapshot:bitmap"
            r5.putParcelable(r6, r1)
            android.widget.ImageView$ScaleType r6 = r0.getScaleType()
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "sharedElement:snapshot:imageScaleType"
            r5.putString(r7, r6)
            android.widget.ImageView$ScaleType r6 = r0.getScaleType()
            android.widget.ImageView$ScaleType r7 = android.widget.ImageView.ScaleType.MATRIX
            if (r6 != r7) goto L4d
            android.graphics.Matrix r6 = r0.getImageMatrix()
            r7 = 9
            float[] r7 = new float[r7]
            r6.getValues(r7)
            java.lang.String r6 = "sharedElement:snapshot:imageMatrix"
            r5.putFloatArray(r6, r7)
        L4d:
            return r5
        L4e:
            float r0 = r7.width()
            int r0 = java.lang.Math.round(r0)
            float r1 = r7.height()
            int r1 = java.lang.Math.round(r1)
            if (r0 <= 0) goto La8
            if (r1 <= 0) goto La8
            int r2 = r0 * r1
            float r2 = (float) r2
            r3 = 1233125376(0x49800000, float:1048576.0)
            float r3 = r3 / r2
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r2, r3)
            float r0 = (float) r0
            float r0 = r0 * r2
            int r0 = (int) r0
            float r1 = (float) r1
            float r1 = r1 * r2
            int r1 = (int) r1
            android.graphics.Matrix r3 = r4.mTempMatrix
            if (r3 != 0) goto L7f
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r4.mTempMatrix = r3
        L7f:
            android.graphics.Matrix r3 = r4.mTempMatrix
            r3.set(r6)
            android.graphics.Matrix r6 = r4.mTempMatrix
            float r3 = r7.left
            float r3 = -r3
            float r7 = r7.top
            float r7 = -r7
            r6.postTranslate(r3, r7)
            android.graphics.Matrix r6 = r4.mTempMatrix
            r6.postScale(r2, r2)
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r0, r1, r6)
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            android.graphics.Matrix r0 = r4.mTempMatrix
            r7.concat(r0)
            r5.draw(r7)
            goto La9
        La8:
            r6 = 0
        La9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onCaptureSharedElementSnapshot(android.view.View, android.graphics.Matrix, android.graphics.RectF):android.os.Parcelable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Bitmap createDrawableBitmap(android.graphics.drawable.Drawable r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.getIntrinsicWidth()
            int r1 = r9.getIntrinsicHeight()
            if (r0 <= 0) goto L55
            if (r1 > 0) goto L12
            goto L55
        L12:
            int r2 = r0 * r1
            float r2 = (float) r2
            r3 = 1233125376(0x49800000, float:1048576.0)
            float r3 = r3 / r2
            r2 = 1065353216(0x3f800000, float:1.0)
            float r3 = java.lang.Math.min(r2, r3)
            boolean r4 = r9 instanceof android.graphics.drawable.BitmapDrawable
            if (r4 == 0) goto L2d
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L2d
            android.graphics.drawable.BitmapDrawable r9 = (android.graphics.drawable.BitmapDrawable) r9
            android.graphics.Bitmap r9 = r9.getBitmap()
            return r9
        L2d:
            float r0 = (float) r0
            float r0 = r0 * r3
            int r0 = (int) r0
            float r1 = (float) r1
            float r1 = r1 * r3
            int r1 = (int) r1
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r2)
            android.graphics.Rect r4 = r9.getBounds()
            int r5 = r4.left
            int r6 = r4.top
            int r7 = r4.right
            int r4 = r4.bottom
            r8 = 0
            r9.setBounds(r8, r8, r0, r1)
            r9.draw(r3)
            r9.setBounds(r5, r6, r7, r4)
            return r2
        L55:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.createDrawableBitmap(android.graphics.drawable.Drawable):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View onCreateSnapshotView(android.content.Context r3, android.os.Parcelable r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof android.os.Bundle
            r1 = 0
            if (r0 == 0) goto L46
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r0 = "sharedElement:snapshot:bitmap"
            android.os.Parcelable r0 = r4.getParcelable(r0)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 != 0) goto L17
            return r1
        L17:
            android.widget.ImageView r1 = new android.widget.ImageView
            r1.<init>(r3)
            r1.setImageBitmap(r0)
            java.lang.String r3 = "sharedElement:snapshot:imageScaleType"
            java.lang.String r3 = r4.getString(r3)
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.valueOf(r3)
            r1.setScaleType(r3)
            android.widget.ImageView$ScaleType r3 = r1.getScaleType()
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.MATRIX
            if (r3 != r0) goto L54
            java.lang.String r3 = "sharedElement:snapshot:imageMatrix"
            float[] r3 = r4.getFloatArray(r3)
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            r4.setValues(r3)
            r1.setImageMatrix(r4)
            goto L54
        L46:
            boolean r0 = r4 instanceof android.graphics.Bitmap
            if (r0 == 0) goto L54
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            android.widget.ImageView r1 = new android.widget.ImageView
            r1.<init>(r3)
            r1.setImageBitmap(r4)
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onCreateSnapshotView(android.content.Context, android.os.Parcelable):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onSharedElementsArrived(java.util.List<java.lang.String> r2, java.util.List<android.view.View> r3, androidx.core.app.SharedElementCallback.OnSharedElementsReadyListener r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.onSharedElementsReady()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.SharedElementCallback.onSharedElementsArrived(java.util.List, java.util.List, androidx.core.app.SharedElementCallback$OnSharedElementsReadyListener):void");
    }
}
