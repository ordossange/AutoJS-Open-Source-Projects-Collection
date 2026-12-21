package uk.co.senab.photoview.gestures;

/* JADX INFO: loaded from: classes2.dex */
public class EclairGestureDetector extends CupcakeGestureDetector {
    private static final int INVALID_POINTER_ID = -1;
    private int mActivePointerId;
    private int mActivePointerIndex;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EclairGestureDetector(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r2 = -1
            r1.mActivePointerId = r2
            r2 = 0
            r1.mActivePointerIndex = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.gestures.EclairGestureDetector.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // uk.co.senab.photoview.gestures.CupcakeGestureDetector
    float getActiveX(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mActivePointerIndex     // Catch: java.lang.Exception -> Lc
            float r2 = r2.getX(r0)     // Catch: java.lang.Exception -> Lc
            return r2
        Lc:
            float r2 = r2.getX()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.gestures.EclairGestureDetector.getActiveX(android.view.MotionEvent):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // uk.co.senab.photoview.gestures.CupcakeGestureDetector
    float getActiveY(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mActivePointerIndex     // Catch: java.lang.Exception -> Lc
            float r2 = r2.getY(r0)     // Catch: java.lang.Exception -> Lc
            return r2
        Lc:
            float r2 = r2.getY()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.gestures.EclairGestureDetector.getActiveY(android.view.MotionEvent):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // uk.co.senab.photoview.gestures.CupcakeGestureDetector, uk.co.senab.photoview.gestures.GestureDetector
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L43
            r3 = 1
            if (r0 == r3) goto L40
            r4 = 3
            if (r0 == r4) goto L40
            r4 = 6
            if (r0 == r4) goto L19
            goto L49
        L19:
            int r0 = r7.getAction()
            int r0 = uk.co.senab.photoview.Compat.getPointerIndex(r0)
            int r4 = r7.getPointerId(r0)
            int r5 = r6.mActivePointerId
            if (r4 != r5) goto L49
            if (r0 != 0) goto L2c
            goto L2d
        L2c:
            r3 = r2
        L2d:
            int r0 = r7.getPointerId(r3)
            r6.mActivePointerId = r0
            float r0 = r7.getX(r3)
            r6.mLastTouchX = r0
            float r0 = r7.getY(r3)
            r6.mLastTouchY = r0
            goto L49
        L40:
            r6.mActivePointerId = r1
            goto L49
        L43:
            int r0 = r7.getPointerId(r2)
            r6.mActivePointerId = r0
        L49:
            int r0 = r6.mActivePointerId
            if (r0 == r1) goto L4e
            r2 = r0
        L4e:
            int r0 = r7.findPointerIndex(r2)
            r6.mActivePointerIndex = r0
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.gestures.EclairGestureDetector.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
