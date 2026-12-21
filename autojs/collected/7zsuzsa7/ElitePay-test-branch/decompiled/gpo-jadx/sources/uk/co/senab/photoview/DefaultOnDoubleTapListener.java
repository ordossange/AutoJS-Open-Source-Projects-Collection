package uk.co.senab.photoview;

import android.view.GestureDetector;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultOnDoubleTapListener implements GestureDetector.OnDoubleTapListener {
    private PhotoViewAttacher photoViewAttacher;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.DefaultOnDoubleTapListener.onDoubleTapEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultOnDoubleTapListener(uk.co.senab.photoview.PhotoViewAttacher r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.setPhotoViewAttacher(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.DefaultOnDoubleTapListener.<init>(uk.co.senab.photoview.PhotoViewAttacher):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPhotoViewAttacher(uk.co.senab.photoview.PhotoViewAttacher r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.photoViewAttacher = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.DefaultOnDoubleTapListener.setPhotoViewAttacher(uk.co.senab.photoview.PhotoViewAttacher):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(android.view.MotionEvent r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            uk.co.senab.photoview.PhotoViewAttacher r0 = r6.photoViewAttacher
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            android.widget.ImageView r0 = r0.getImageView()
            uk.co.senab.photoview.PhotoViewAttacher r2 = r6.photoViewAttacher
            uk.co.senab.photoview.PhotoViewAttacher$OnPhotoTapListener r2 = r2.getOnPhotoTapListener()
            if (r2 == 0) goto L48
            uk.co.senab.photoview.PhotoViewAttacher r2 = r6.photoViewAttacher
            android.graphics.RectF r2 = r2.getDisplayRect()
            if (r2 == 0) goto L48
            float r3 = r7.getX()
            float r4 = r7.getY()
            boolean r5 = r2.contains(r3, r4)
            if (r5 == 0) goto L48
            float r7 = r2.left
            float r3 = r3 - r7
            float r7 = r2.width()
            float r3 = r3 / r7
            float r7 = r2.top
            float r4 = r4 - r7
            float r7 = r2.height()
            float r4 = r4 / r7
            uk.co.senab.photoview.PhotoViewAttacher r7 = r6.photoViewAttacher
            uk.co.senab.photoview.PhotoViewAttacher$OnPhotoTapListener r7 = r7.getOnPhotoTapListener()
            r7.onPhotoTap(r0, r3, r4)
            r7 = 1
            return r7
        L48:
            uk.co.senab.photoview.PhotoViewAttacher r2 = r6.photoViewAttacher
            uk.co.senab.photoview.PhotoViewAttacher$OnViewTapListener r2 = r2.getOnViewTapListener()
            if (r2 == 0) goto L61
            uk.co.senab.photoview.PhotoViewAttacher r2 = r6.photoViewAttacher
            uk.co.senab.photoview.PhotoViewAttacher$OnViewTapListener r2 = r2.getOnViewTapListener()
            float r3 = r7.getX()
            float r7 = r7.getY()
            r2.onViewTap(r0, r3, r7)
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.DefaultOnDoubleTapListener.onSingleTapConfirmed(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(android.view.MotionEvent r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            uk.co.senab.photoview.PhotoViewAttacher r0 = r4.photoViewAttacher
            if (r0 != 0) goto Lb
            r5 = 0
            return r5
        Lb:
            r1 = 1
            float r0 = r0.getScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r2 = r5.getX()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r5 = r5.getY()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            uk.co.senab.photoview.PhotoViewAttacher r3 = r4.photoViewAttacher     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r3 = r3.getMediumScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L2c
            uk.co.senab.photoview.PhotoViewAttacher r0 = r4.photoViewAttacher     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r3 = r0.getMediumScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            r0.setScale(r3, r2, r5, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            goto L53
        L2c:
            uk.co.senab.photoview.PhotoViewAttacher r3 = r4.photoViewAttacher     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r3 = r3.getMediumScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L4a
            uk.co.senab.photoview.PhotoViewAttacher r3 = r4.photoViewAttacher     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r3 = r3.getMaximumScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L4a
            uk.co.senab.photoview.PhotoViewAttacher r0 = r4.photoViewAttacher     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r3 = r0.getMaximumScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            r0.setScale(r3, r2, r5, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            goto L53
        L4a:
            uk.co.senab.photoview.PhotoViewAttacher r0 = r4.photoViewAttacher     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            float r3 = r0.getMinimumScale()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
            r0.setScale(r3, r2, r5, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.DefaultOnDoubleTapListener.onDoubleTap(android.view.MotionEvent):boolean");
    }
}
