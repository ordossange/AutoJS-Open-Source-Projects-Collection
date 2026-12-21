package vUK9P3.cjAQs4.vzVwT6.xB64a0;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;

/* JADX INFO: loaded from: classes2.dex */
public final class vQ7bd2 {
    private static final String TAG;
    private static vQ7bd2 cameraManager;
    private j5y0D8 autoFocusManager;
    private Camera camera;
    private final b48gz4 configManager;
    private final Context context;
    private Rect framingRect;
    private Rect framingRectInPreview;
    private boolean initialized;
    private final qCftL2 previewCallback;
    private boolean previewing;
    private int requestedCameraId;
    private int requestedFramingRectHeight;
    private int requestedFramingRectWidth;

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
            r1 = 0
            java.lang.String r0 = "DDT1"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vQ7bd2(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = -1
            r1.requestedCameraId = r0
            r1.context = r2
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r0 = new vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4
            r0.<init>(r2)
            r1.configManager = r0
            vUK9P3.cjAQs4.vzVwT6.xB64a0.qCftL2 r2 = new vUK9P3.cjAQs4.vzVwT6.xB64a0.qCftL2
            r2.<init>(r0)
            r1.previewCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 get() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.cameraManager
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.get():vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void init(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.cameraManager
            if (r0 != 0) goto L10
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = new vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2
            r0.<init>(r1)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.cameraManager = r0
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.init(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.PlanarYUVLuminanceSource buildLuminanceSource(byte[] r11, int r12, int r13) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r10.getFramingRectInPreview()
            if (r0 != 0) goto Ld
            r11 = 0
            return r11
        Ld:
            com.google.zxing.PlanarYUVLuminanceSource r9 = new com.google.zxing.PlanarYUVLuminanceSource
            r5 = 0
            r8 = 0
            r4 = 0
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r6 = r12
            r7 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.buildLuminanceSource(byte[], int, int):com.google.zxing.PlanarYUVLuminanceSource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void closeDriver() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            android.hardware.Camera r0 = r1.camera     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L14
            r0.release()     // Catch: java.lang.Throwable -> L16
            r0 = 0
            r1.camera = r0     // Catch: java.lang.Throwable -> L16
            r1.framingRect = r0     // Catch: java.lang.Throwable -> L16
            r1.framingRectInPreview = r0     // Catch: java.lang.Throwable -> L16
        L14:
            monitor-exit(r1)
            return
        L16:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.closeDriver():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized android.graphics.Rect getFramingRect() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDTR"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            monitor-enter(r6)
            android.graphics.Rect r1 = r6.framingRect     // Catch: java.lang.Throwable -> L57
            if (r1 != 0) goto L53
            android.hardware.Camera r1 = r6.camera     // Catch: java.lang.Throwable -> L57
            r2 = 0
            if (r1 != 0) goto L17
            monitor-exit(r6)
            return r2
        L17:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r1 = r6.configManager     // Catch: java.lang.Throwable -> L57
            android.graphics.Point r1 = r1.getScreenResolution()     // Catch: java.lang.Throwable -> L57
            if (r1 != 0) goto L21
            monitor-exit(r6)
            return r2
        L21:
            int r2 = r1.x     // Catch: java.lang.Throwable -> L57
            double r2 = (double) r2     // Catch: java.lang.Throwable -> L57
            r4 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            double r2 = r2 * r4
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L57
            int r3 = r1.x     // Catch: java.lang.Throwable -> L57
            int r3 = r3 - r2
            int r3 = r3 / 2
            int r1 = r1.y     // Catch: java.lang.Throwable -> L57
            int r1 = r1 - r2
            int r1 = r1 / 5
            android.graphics.Rect r4 = new android.graphics.Rect     // Catch: java.lang.Throwable -> L57
            int r5 = r3 + r2
            int r2 = r2 + r1
            r4.<init>(r3, r1, r5, r2)     // Catch: java.lang.Throwable -> L57
            r6.framingRect = r4     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.TAG     // Catch: java.lang.Throwable -> L57
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L57
            android.graphics.Rect r0 = r6.framingRect     // Catch: java.lang.Throwable -> L57
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L57
            android.util.Log.d(r1, r0)     // Catch: java.lang.Throwable -> L57
        L53:
            android.graphics.Rect r0 = r6.framingRect     // Catch: java.lang.Throwable -> L57
            monitor-exit(r6)
            return r0
        L57:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L57
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.getFramingRect():android.graphics.Rect");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized android.graphics.Rect getFramingRectInPreview() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            android.graphics.Rect r0 = r5.framingRectInPreview     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L56
            android.graphics.Rect r0 = r5.getFramingRect()     // Catch: java.lang.Throwable -> L5a
            r1 = 0
            if (r0 != 0) goto L13
            monitor-exit(r5)
            return r1
        L13:
            android.graphics.Rect r2 = new android.graphics.Rect     // Catch: java.lang.Throwable -> L5a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L5a
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r0 = r5.configManager     // Catch: java.lang.Throwable -> L5a
            android.graphics.Point r0 = r0.eYxzo5()     // Catch: java.lang.Throwable -> L5a
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r3 = r5.configManager     // Catch: java.lang.Throwable -> L5a
            android.graphics.Point r3 = r3.getScreenResolution()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L54
            if (r3 != 0) goto L29
            goto L54
        L29:
            int r1 = r2.left     // Catch: java.lang.Throwable -> L5a
            int r4 = r0.y     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 * r4
            int r4 = r3.x     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 / r4
            r2.left = r1     // Catch: java.lang.Throwable -> L5a
            int r1 = r2.right     // Catch: java.lang.Throwable -> L5a
            int r4 = r0.y     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 * r4
            int r4 = r3.x     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 / r4
            r2.right = r1     // Catch: java.lang.Throwable -> L5a
            int r1 = r2.top     // Catch: java.lang.Throwable -> L5a
            int r4 = r0.x     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 * r4
            int r4 = r3.y     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 / r4
            r2.top = r1     // Catch: java.lang.Throwable -> L5a
            int r1 = r2.bottom     // Catch: java.lang.Throwable -> L5a
            int r0 = r0.x     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 * r0
            int r0 = r3.y     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 / r0
            r2.bottom = r1     // Catch: java.lang.Throwable -> L5a
            r5.framingRectInPreview = r2     // Catch: java.lang.Throwable -> L5a
            goto L56
        L54:
            monitor-exit(r5)
            return r1
        L56:
            android.graphics.Rect r0 = r5.framingRectInPreview     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r5)
            return r0
        L5a:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.getFramingRectInPreview():android.graphics.Rect");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean isOpen() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            android.hardware.Camera r0 = r1.camera     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            monitor-exit(r1)
            return r0
        Lf:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.isOpen():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void openDriver(android.view.SurfaceHolder r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDTW"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            monitor-enter(r4)
            android.hardware.Camera r1 = r4.camera     // Catch: java.lang.Throwable -> L8b
            if (r1 != 0) goto L28
            int r1 = r4.requestedCameraId     // Catch: java.lang.Throwable -> L8b
            if (r1 < 0) goto L19
            android.hardware.Camera r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.n34h20.open(r1)     // Catch: java.lang.Throwable -> L8b
            goto L1d
        L19:
            android.hardware.Camera r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.n34h20.open()     // Catch: java.lang.Throwable -> L8b
        L1d:
            if (r1 == 0) goto L22
            r4.camera = r1     // Catch: java.lang.Throwable -> L8b
            goto L28
        L22:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L8b
            r5.<init>()     // Catch: java.lang.Throwable -> L8b
            throw r5     // Catch: java.lang.Throwable -> L8b
        L28:
            r1.setPreviewDisplay(r5)     // Catch: java.lang.Throwable -> L8b
            boolean r5 = r4.initialized     // Catch: java.lang.Throwable -> L8b
            if (r5 != 0) goto L47
            r5 = 1
            r4.initialized = r5     // Catch: java.lang.Throwable -> L8b
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r5 = r4.configManager     // Catch: java.lang.Throwable -> L8b
            r5.initFromCameraParameters(r1)     // Catch: java.lang.Throwable -> L8b
            int r5 = r4.requestedFramingRectWidth     // Catch: java.lang.Throwable -> L8b
            if (r5 <= 0) goto L47
            int r2 = r4.requestedFramingRectHeight     // Catch: java.lang.Throwable -> L8b
            if (r2 <= 0) goto L47
            r4.setManualFramingRect(r5, r2)     // Catch: java.lang.Throwable -> L8b
            r5 = 0
            r4.requestedFramingRectWidth = r5     // Catch: java.lang.Throwable -> L8b
            r4.requestedFramingRectHeight = r5     // Catch: java.lang.Throwable -> L8b
        L47:
            android.hardware.Camera$Parameters r5 = r1.getParameters()     // Catch: java.lang.Throwable -> L8b
            if (r5 != 0) goto L4f
            r5 = 0
            goto L53
        L4f:
            java.lang.String r5 = r5.flatten()     // Catch: java.lang.Throwable -> L8b
        L53:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r2 = r4.configManager     // Catch: java.lang.RuntimeException -> L59 java.lang.Throwable -> L8b
            r2.setDesiredCameraParameters(r1)     // Catch: java.lang.RuntimeException -> L59 java.lang.Throwable -> L8b
            goto L89
        L59:
            java.lang.String r2 = vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.TAG     // Catch: java.lang.Throwable -> L8b
            java.lang.String r3 = "Camera rejected parameters. Setting only minimal safe-mode parameters"
            android.util.Log.w(r2, r3)     // Catch: java.lang.Throwable -> L8b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8b
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.StringBuilder r0 = r3.append(r5)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L8b
            android.util.Log.i(r2, r0)     // Catch: java.lang.Throwable -> L8b
            if (r5 == 0) goto L89
            android.hardware.Camera$Parameters r0 = r1.getParameters()     // Catch: java.lang.Throwable -> L8b
            r0.unflatten(r5)     // Catch: java.lang.Throwable -> L8b
            r1.setParameters(r0)     // Catch: java.lang.RuntimeException -> L82 java.lang.Throwable -> L8b
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r5 = r4.configManager     // Catch: java.lang.RuntimeException -> L82 java.lang.Throwable -> L8b
            r5.setDesiredCameraParameters(r1)     // Catch: java.lang.RuntimeException -> L82 java.lang.Throwable -> L8b
            goto L89
        L82:
            java.lang.String r5 = vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.TAG     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = "Camera rejected even safe-mode parameters! No configuration"
            android.util.Log.w(r5, r0)     // Catch: java.lang.Throwable -> L8b
        L89:
            monitor-exit(r4)
            return
        L8b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8b
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.openDriver(android.view.SurfaceHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void requestPreviewFrame(android.os.Handler r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            android.hardware.Camera r0 = r2.camera     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L18
            boolean r1 = r2.previewing     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L18
            vUK9P3.cjAQs4.vzVwT6.xB64a0.qCftL2 r1 = r2.previewCallback     // Catch: java.lang.Throwable -> L1a
            r1.setHandler(r3, r4)     // Catch: java.lang.Throwable -> L1a
            vUK9P3.cjAQs4.vzVwT6.xB64a0.qCftL2 r3 = r2.previewCallback     // Catch: java.lang.Throwable -> L1a
            r0.setOneShotPreviewCallback(r3)     // Catch: java.lang.Throwable -> L1a
        L18:
            monitor-exit(r2)
            return
        L1a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.requestPreviewFrame(android.os.Handler, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setManualCameraId(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.requestedCameraId = r2     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return
        La:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.setManualCameraId(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setManualFramingRect(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDTU"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            monitor-enter(r4)
            boolean r1 = r4.initialized     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L4d
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4 r1 = r4.configManager     // Catch: java.lang.Throwable -> L53
            android.graphics.Point r1 = r1.getScreenResolution()     // Catch: java.lang.Throwable -> L53
            int r2 = r1.x     // Catch: java.lang.Throwable -> L53
            if (r5 <= r2) goto L1c
            int r5 = r1.x     // Catch: java.lang.Throwable -> L53
        L1c:
            int r2 = r1.y     // Catch: java.lang.Throwable -> L53
            if (r6 <= r2) goto L22
            int r6 = r1.y     // Catch: java.lang.Throwable -> L53
        L22:
            int r2 = r1.x     // Catch: java.lang.Throwable -> L53
            int r2 = r2 - r5
            int r2 = r2 / 2
            int r1 = r1.y     // Catch: java.lang.Throwable -> L53
            int r1 = r1 - r6
            int r1 = r1 / 2
            android.graphics.Rect r3 = new android.graphics.Rect     // Catch: java.lang.Throwable -> L53
            int r5 = r5 + r2
            int r6 = r6 + r1
            r3.<init>(r2, r1, r5, r6)     // Catch: java.lang.Throwable -> L53
            r4.framingRect = r3     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.TAG     // Catch: java.lang.Throwable -> L53
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L53
            android.graphics.Rect r0 = r4.framingRect     // Catch: java.lang.Throwable -> L53
            java.lang.StringBuilder r6 = r6.append(r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L53
            android.util.Log.d(r5, r6)     // Catch: java.lang.Throwable -> L53
            r5 = 0
            r4.framingRectInPreview = r5     // Catch: java.lang.Throwable -> L53
            goto L51
        L4d:
            r4.requestedFramingRectWidth = r5     // Catch: java.lang.Throwable -> L53
            r4.requestedFramingRectHeight = r6     // Catch: java.lang.Throwable -> L53
        L51:
            monitor-exit(r4)
            return
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.setManualFramingRect(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void startPreview() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            android.hardware.Camera r0 = r2.camera     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L1d
            boolean r1 = r2.previewing     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L1d
            r0.startPreview()     // Catch: java.lang.Throwable -> L1f
            r0 = 1
            r2.previewing = r0     // Catch: java.lang.Throwable -> L1f
            vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8 r0 = new vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8     // Catch: java.lang.Throwable -> L1f
            android.hardware.Camera r1 = r2.camera     // Catch: java.lang.Throwable -> L1f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1f
            r2.autoFocusManager = r0     // Catch: java.lang.Throwable -> L1f
        L1d:
            monitor-exit(r2)
            return
        L1f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.startPreview():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void stopPreview() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8 r0 = r3.autoFocusManager     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 == 0) goto L10
            r0.stop()     // Catch: java.lang.Throwable -> L25
            r3.autoFocusManager = r1     // Catch: java.lang.Throwable -> L25
        L10:
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L23
            boolean r2 = r3.previewing     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L23
            r0.stopPreview()     // Catch: java.lang.Throwable -> L25
            vUK9P3.cjAQs4.vzVwT6.xB64a0.qCftL2 r0 = r3.previewCallback     // Catch: java.lang.Throwable -> L25
            r2 = 0
            r0.setHandler(r1, r2)     // Catch: java.lang.Throwable -> L25
            r3.previewing = r2     // Catch: java.lang.Throwable -> L25
        L23:
            monitor-exit(r3)
            return
        L25:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.stopPreview():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void switchFlashLight(vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r4.camera
            android.hardware.Camera$Parameters r0 = r0.getParameters()
            android.os.Message r1 = new android.os.Message
            r1.<init>()
            java.lang.String r2 = r0.getFlashMode()
            java.lang.String r3 = "DDTf"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2e
            java.lang.String r2 = "DDTG"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.setFlashMode(r2)
            r2 = 9
            r1.what = r2
            goto L35
        L2e:
            r0.setFlashMode(r3)
            r2 = 8
            r1.what = r2
        L35:
            android.hardware.Camera r2 = r4.camera
            r2.setParameters(r0)
            r5.sendMessage(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2.switchFlashLight(vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5):void");
    }
}
