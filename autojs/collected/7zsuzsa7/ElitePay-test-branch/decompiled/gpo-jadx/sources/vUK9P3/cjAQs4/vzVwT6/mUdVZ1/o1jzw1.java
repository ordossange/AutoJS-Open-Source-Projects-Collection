package vUK9P3.cjAQs4.vzVwT6.mUdVZ1;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.view.View;
import com.google.zxing.ResultPoint;
import java.util.List;
import vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2;

/* JADX INFO: loaded from: classes2.dex */
public final class o1jzw1 extends View {
    private static final long ANIMATION_DELAY = 80;
    private static final int CURRENT_POINT_OPACITY = 160;
    private static final int MAX_RESULT_POINTS = 20;
    private static final int POINT_SIZE = 6;
    private int SCAN_VELOCITY;
    private vQ7bd2 cameraManager;
    private List<ResultPoint> lastPossibleResultPoints;
    private final int maskColor;
    private final Paint paint;
    private List<ResultPoint> possibleResultPoints;
    private Bitmap resultBitmap;
    private final int resultColor;
    private final int resultPointColor;
    Bitmap scanLight;
    private int scanLightHeight;
    private int scanLineTop;
    private final int statusColor;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public o1jzw1(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r2 = 10
            r1.SCAN_VELOCITY = r2
            r3 = 20
            r1.scanLightHeight = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r0 = 1
            r3.<init>(r0)
            r1.paint = r3
            android.content.res.Resources r3 = r1.getResources()
            r0 = 2131034876(0x7f0502fc, float:1.7680282E38)
            int r0 = r3.getColor(r0)
            r1.maskColor = r0
            r0 = 2131034849(0x7f0502e1, float:1.7680227E38)
            int r0 = r3.getColor(r0)
            r1.resultColor = r0
            r0 = 2131034838(0x7f0502d6, float:1.7680205E38)
            int r0 = r3.getColor(r0)
            r1.resultPointColor = r0
            r0 = 2131034858(0x7f0502ea, float:1.7680245E38)
            int r0 = r3.getColor(r0)
            r1.statusColor = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.possibleResultPoints = r0
            r2 = 0
            r1.lastPossibleResultPoints = r2
            r2 = 2131165831(0x7f070287, float:1.794589E38)
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeResource(r3, r2)
            r1.scanLight = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sa2Q46(android.graphics.Canvas r6, android.graphics.Rect r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.scanLineTop
            if (r0 == 0) goto L2f
            int r1 = r5.SCAN_VELOCITY
            int r0 = r0 + r1
            int r1 = r7.bottom
            if (r0 < r1) goto L11
            goto L2f
        L11:
            int r0 = r7.bottom
            int r1 = r5.scanLineTop
            int r0 = r0 - r1
            int r0 = r0 / 12
            r5.SCAN_VELOCITY = r0
            r1 = 10
            if (r0 <= r1) goto L24
            double r0 = (double) r0
            double r0 = java.lang.Math.ceil(r0)
            goto L26
        L24:
            r0 = 4621819117588971520(0x4024000000000000, double:10.0)
        L26:
            int r0 = (int) r0
            r5.SCAN_VELOCITY = r0
            int r1 = r5.scanLineTop
            int r1 = r1 + r0
            r5.scanLineTop = r1
            goto L33
        L2f:
            int r0 = r7.top
            r5.scanLineTop = r0
        L33:
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r7.left
            int r2 = r5.scanLineTop
            int r7 = r7.right
            int r3 = r5.scanLineTop
            int r4 = r5.scanLightHeight
            int r3 = r3 + r4
            r0.<init>(r1, r2, r7, r3)
            android.graphics.Bitmap r7 = r5.scanLight
            r1 = 0
            android.graphics.Paint r2 = r5.paint
            r6.drawBitmap(r7, r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.sa2Q46(android.graphics.Canvas, android.graphics.Rect):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void u2pSR9(android.graphics.Canvas r10, android.graphics.Rect r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.u2pSR9(android.graphics.Canvas, android.graphics.Rect):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addPossibleResultPoint(com.google.zxing.ResultPoint r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.ResultPoint> r0 = r2.possibleResultPoints
            monitor-enter(r0)
            r0.add(r3)     // Catch: java.lang.Throwable -> L1f
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L1f
            r1 = 20
            if (r3 <= r1) goto L1d
            int r3 = r3 + (-10)
            r1 = 0
            java.util.List r3 = r0.subList(r1, r3)     // Catch: java.lang.Throwable -> L1f
            r3.clear()     // Catch: java.lang.Throwable -> L1f
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.addPossibleResultPoint(com.google.zxing.ResultPoint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void drawResultBitmap(android.graphics.Bitmap r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.resultBitmap = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.drawResultBitmap(android.graphics.Bitmap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void drawViewfinder() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Bitmap r0 = r2.resultBitmap
            r1 = 0
            r2.resultBitmap = r1
            if (r0 == 0) goto Lf
            r0.recycle()
        Lf:
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.drawViewfinder():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void onDraw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.onDraw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCameraManager(vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cameraManager = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1.setCameraManager(vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2):void");
    }
}
