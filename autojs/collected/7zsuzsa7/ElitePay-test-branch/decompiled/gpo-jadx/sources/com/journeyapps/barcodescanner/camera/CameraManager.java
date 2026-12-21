package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import com.google.zxing.client.android.AmbientLightManager;
import com.journeyapps.barcodescanner.Size;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraManager {
    private static final String TAG = "CameraManager";
    private AmbientLightManager ambientLightManager;
    private AutoFocusManager autoFocusManager;
    private Camera camera;
    private Camera.CameraInfo cameraInfo;
    private final CameraPreviewCallback cameraPreviewCallback;
    private Context context;
    private String defaultParameters;
    private DisplayConfiguration displayConfiguration;
    private Size previewSize;
    private boolean previewing;
    private Size requestedPreviewSize;
    private int rotationDegrees;
    private CameraSettings settings;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.hardware.Camera.CameraInfo access$000(com.journeyapps.barcodescanner.camera.CameraManager r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera$CameraInfo r1 = r1.cameraInfo
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.access$000(com.journeyapps.barcodescanner.camera.CameraManager):android.hardware.Camera$CameraInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$100() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.access$100():java.lang.String");
    }

    private final class CameraPreviewCallback implements Camera.PreviewCallback {
        private PreviewCallback callback;
        private Size resolution;
        final /* synthetic */ CameraManager this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public CameraPreviewCallback(com.journeyapps.barcodescanner.camera.CameraManager r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.CameraPreviewCallback.<init>(com.journeyapps.barcodescanner.camera.CameraManager):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setResolution(com.journeyapps.barcodescanner.Size r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.resolution = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.CameraPreviewCallback.setResolution(com.journeyapps.barcodescanner.Size):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setCallback(com.journeyapps.barcodescanner.camera.PreviewCallback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.callback = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.CameraPreviewCallback.setCallback(com.journeyapps.barcodescanner.camera.PreviewCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] r9, android.hardware.Camera r10) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.journeyapps.barcodescanner.Size r0 = r8.resolution
                com.journeyapps.barcodescanner.camera.PreviewCallback r1 = r8.callback
                if (r0 == 0) goto L51
                if (r1 == 0) goto L51
                if (r9 == 0) goto L3c
                android.hardware.Camera$Parameters r10 = r10.getParameters()     // Catch: java.lang.RuntimeException -> L3a
                int r6 = r10.getPreviewFormat()     // Catch: java.lang.RuntimeException -> L3a
                com.journeyapps.barcodescanner.SourceData r10 = new com.journeyapps.barcodescanner.SourceData     // Catch: java.lang.RuntimeException -> L3a
                int r4 = r0.width     // Catch: java.lang.RuntimeException -> L3a
                int r5 = r0.height     // Catch: java.lang.RuntimeException -> L3a
                com.journeyapps.barcodescanner.camera.CameraManager r0 = r8.this$0     // Catch: java.lang.RuntimeException -> L3a
                int r7 = r0.getCameraRotation()     // Catch: java.lang.RuntimeException -> L3a
                r2 = r10
                r3 = r9
                r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.RuntimeException -> L3a
                com.journeyapps.barcodescanner.camera.CameraManager r9 = r8.this$0     // Catch: java.lang.RuntimeException -> L3a
                android.hardware.Camera$CameraInfo r9 = com.journeyapps.barcodescanner.camera.CameraManager.access$000(r9)     // Catch: java.lang.RuntimeException -> L3a
                int r9 = r9.facing     // Catch: java.lang.RuntimeException -> L3a
                r0 = 1
                if (r9 != r0) goto L36
                r10.setPreviewMirrored(r0)     // Catch: java.lang.RuntimeException -> L3a
            L36:
                r1.onPreview(r10)     // Catch: java.lang.RuntimeException -> L3a
                goto L66
            L3a:
                r9 = move-exception
                goto L44
            L3c:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch: java.lang.RuntimeException -> L3a
                java.lang.String r10 = "No preview data received"
                r9.<init>(r10)     // Catch: java.lang.RuntimeException -> L3a
                throw r9     // Catch: java.lang.RuntimeException -> L3a
            L44:
                java.lang.String r10 = com.journeyapps.barcodescanner.camera.CameraManager.access$100()
                java.lang.String r0 = "Camera preview failed"
                android.util.Log.e(r10, r0, r9)
                r1.onPreviewError(r9)
                goto L66
            L51:
                java.lang.String r9 = com.journeyapps.barcodescanner.camera.CameraManager.access$100()
                java.lang.String r10 = "Got preview callback, but no handler or resolution available"
                android.util.Log.d(r9, r10)
                if (r1 == 0) goto L66
                java.lang.Exception r9 = new java.lang.Exception
                java.lang.String r10 = "No resolution available"
                r9.<init>(r10)
                r1.onPreviewError(r9)
            L66:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.CameraPreviewCallback.onPreviewFrame(byte[], android.hardware.Camera):void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CameraManager(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = new com.journeyapps.barcodescanner.camera.CameraSettings
            r0.<init>()
            r1.settings = r0
            r0 = -1
            r1.rotationDegrees = r0
            r1.context = r2
            com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback r2 = new com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback
            r2.<init>(r1)
            r1.cameraPreviewCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void open() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = r2.settings
            int r0 = r0.getRequestedCameraId()
            android.hardware.Camera r0 = com.google.zxing.client.android.camera.open.OpenCameraInterface.open(r0)
            r2.camera = r0
            if (r0 == 0) goto L28
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = r2.settings
            int r0 = r0.getRequestedCameraId()
            int r0 = com.google.zxing.client.android.camera.open.OpenCameraInterface.getCameraId(r0)
            android.hardware.Camera$CameraInfo r1 = new android.hardware.Camera$CameraInfo
            r1.<init>()
            r2.cameraInfo = r1
            android.hardware.Camera.getCameraInfo(r0, r1)
            return
        L28:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Failed to open camera"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.open():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void configure() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r2.camera
            if (r0 == 0) goto Ld
            r2.setParameters()
            return
        Ld:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Camera not open"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.configure():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreviewDisplay(android.view.SurfaceHolder r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraSurface r0 = new com.journeyapps.barcodescanner.camera.CameraSurface
            r0.<init>(r2)
            r1.setPreviewDisplay(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setPreviewDisplay(android.view.SurfaceHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreviewDisplay(com.journeyapps.barcodescanner.camera.CameraSurface r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r1.camera
            r2.setPreview(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setPreviewDisplay(com.journeyapps.barcodescanner.camera.CameraSurface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void startPreview() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r3.camera
            if (r0 == 0) goto L2c
            boolean r1 = r3.previewing
            if (r1 != 0) goto L2c
            r0.startPreview()
            r0 = 1
            r3.previewing = r0
            com.journeyapps.barcodescanner.camera.AutoFocusManager r0 = new com.journeyapps.barcodescanner.camera.AutoFocusManager
            android.hardware.Camera r1 = r3.camera
            com.journeyapps.barcodescanner.camera.CameraSettings r2 = r3.settings
            r0.<init>(r1, r2)
            r3.autoFocusManager = r0
            com.google.zxing.client.android.AmbientLightManager r0 = new com.google.zxing.client.android.AmbientLightManager
            android.content.Context r1 = r3.context
            com.journeyapps.barcodescanner.camera.CameraSettings r2 = r3.settings
            r0.<init>(r1, r3, r2)
            r3.ambientLightManager = r0
            r0.start()
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.startPreview():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void stopPreview() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.AutoFocusManager r0 = r3.autoFocusManager
            r1 = 0
            if (r0 == 0) goto Lf
            r0.stop()
            r3.autoFocusManager = r1
        Lf:
            com.google.zxing.client.android.AmbientLightManager r0 = r3.ambientLightManager
            if (r0 == 0) goto L18
            r0.stop()
            r3.ambientLightManager = r1
        L18:
            android.hardware.Camera r0 = r3.camera
            if (r0 == 0) goto L2b
            boolean r2 = r3.previewing
            if (r2 == 0) goto L2b
            r0.stopPreview()
            com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback r0 = r3.cameraPreviewCallback
            r0.setCallback(r1)
            r0 = 0
            r3.previewing = r0
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.stopPreview():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void close() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r1.camera
            if (r0 == 0) goto Lf
            r0.release()
            r0 = 0
            r1.camera = r0
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCameraRotated() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.rotationDegrees
            r1 = -1
            if (r0 == r1) goto L12
            int r0 = r0 % 180
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Rotation not calculated yet. Call configure() first."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.isCameraRotated():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCameraRotation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.rotationDegrees
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getCameraRotation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.hardware.Camera.Parameters getDefaultCameraParameters() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r2.camera
            android.hardware.Camera$Parameters r0 = r0.getParameters()
            java.lang.String r1 = r2.defaultParameters
            if (r1 != 0) goto L16
            java.lang.String r1 = r0.flatten()
            r2.defaultParameters = r1
            goto L19
        L16:
            r0.unflatten(r1)
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getDefaultCameraParameters():android.hardware.Camera$Parameters");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setDesiredParameters(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera$Parameters r0 = r4.getDefaultCameraParameters()
            if (r0 != 0) goto L13
            java.lang.String r5 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.String r0 = "Device error: no camera parameters are available. Proceeding without configuration."
            android.util.Log.w(r5, r0)
            return
        L13:
            java.lang.String r1 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Initial camera parameters: "
            r2.<init>(r3)
            java.lang.String r3 = r0.flatten()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r1, r2)
            if (r5 == 0) goto L32
            java.lang.String r2 = "In camera config safe mode -- most settings will not be honored"
            android.util.Log.w(r1, r2)
        L32:
            com.journeyapps.barcodescanner.camera.CameraSettings r2 = r4.settings
            com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode r2 = r2.getFocusMode()
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setFocus(r0, r2, r5)
            if (r5 != 0) goto L68
            r5 = 0
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setTorch(r0, r5)
            com.journeyapps.barcodescanner.camera.CameraSettings r5 = r4.settings
            boolean r5 = r5.isScanInverted()
            if (r5 == 0) goto L4c
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setInvertColor(r0)
        L4c:
            com.journeyapps.barcodescanner.camera.CameraSettings r5 = r4.settings
            boolean r5 = r5.isBarcodeSceneModeEnabled()
            if (r5 == 0) goto L57
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBarcodeSceneMode(r0)
        L57:
            com.journeyapps.barcodescanner.camera.CameraSettings r5 = r4.settings
            boolean r5 = r5.isMeteringEnabled()
            if (r5 == 0) goto L68
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setVideoStabilization(r0)
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setFocusArea(r0)
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setMetering(r0)
        L68:
            java.util.List r5 = getPreviewSizes(r0)
            int r2 = r5.size()
            if (r2 != 0) goto L76
            r5 = 0
            r4.requestedPreviewSize = r5
            goto L8b
        L76:
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r2 = r4.displayConfiguration
            boolean r3 = r4.isCameraRotated()
            com.journeyapps.barcodescanner.Size r5 = r2.getBestPreviewSize(r5, r3)
            r4.requestedPreviewSize = r5
            int r5 = r5.width
            com.journeyapps.barcodescanner.Size r2 = r4.requestedPreviewSize
            int r2 = r2.height
            r0.setPreviewSize(r5, r2)
        L8b:
            java.lang.String r5 = android.os.Build.DEVICE
            java.lang.String r2 = "glass-1"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L98
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBestPreviewFPS(r0)
        L98:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r2 = "Final camera parameters: "
            r5.<init>(r2)
            java.lang.String r2 = r0.flatten()
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            android.util.Log.i(r1, r5)
            android.hardware.Camera r5 = r4.camera
            r5.setParameters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setDesiredParameters(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<com.journeyapps.barcodescanner.Size> getPreviewSizes(android.hardware.Camera.Parameters r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r4.getSupportedPreviewSizes()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r0 != 0) goto L2c
            android.hardware.Camera$Size r4 = r4.getPreviewSize()
            if (r4 == 0) goto L2b
            com.journeyapps.barcodescanner.Size r0 = new com.journeyapps.barcodescanner.Size
            int r2 = r4.width
            int r3 = r4.height
            r0.<init>(r2, r3)
            com.journeyapps.barcodescanner.Size r0 = new com.journeyapps.barcodescanner.Size
            int r2 = r4.width
            int r4 = r4.height
            r0.<init>(r2, r4)
            r1.add(r0)
        L2b:
            return r1
        L2c:
            java.util.Iterator r4 = r0.iterator()
        L30:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r4.next()
            android.hardware.Camera$Size r0 = (android.hardware.Camera.Size) r0
            com.journeyapps.barcodescanner.Size r2 = new com.journeyapps.barcodescanner.Size
            int r3 = r0.width
            int r0 = r0.height
            r2.<init>(r3, r0)
            r1.add(r2)
            goto L30
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getPreviewSizes(android.hardware.Camera$Parameters):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int calculateDisplayRotation() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r0 = r4.displayConfiguration
            int r0 = r0.getRotation()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L20
            if (r0 == r1) goto L1e
            r3 = 2
            if (r0 == r3) goto L1b
            r3 = 3
            if (r0 == r3) goto L18
            goto L20
        L18:
            r2 = 270(0x10e, float:3.78E-43)
            goto L20
        L1b:
            r2 = 180(0xb4, float:2.52E-43)
            goto L20
        L1e:
            r2 = 90
        L20:
            android.hardware.Camera$CameraInfo r0 = r4.cameraInfo
            int r0 = r0.facing
            if (r0 != r1) goto L32
            android.hardware.Camera$CameraInfo r0 = r4.cameraInfo
            int r0 = r0.orientation
            int r0 = r0 + r2
            int r0 = r0 % 360
            int r0 = 360 - r0
            int r0 = r0 % 360
            goto L3b
        L32:
            android.hardware.Camera$CameraInfo r0 = r4.cameraInfo
            int r0 = r0.orientation
            int r0 = r0 - r2
            int r0 = r0 + 360
            int r0 = r0 % 360
        L3b:
            java.lang.String r1 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Camera Display Orientation: "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.calculateDisplayRotation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setCameraDisplayOrientation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r1.camera
            r0.setDisplayOrientation(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setCameraDisplayOrientation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setParameters() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.calculateDisplayRotation()     // Catch: java.lang.Exception -> Lf
            r3.rotationDegrees = r0     // Catch: java.lang.Exception -> Lf
            r3.setCameraDisplayOrientation(r0)     // Catch: java.lang.Exception -> Lf
            goto L16
        Lf:
            java.lang.String r0 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.String r1 = "Failed to set rotation."
            android.util.Log.w(r0, r1)
        L16:
            r0 = 0
            r3.setDesiredParameters(r0)     // Catch: java.lang.Exception -> L1b
            goto L27
        L1b:
            r0 = 1
            r3.setDesiredParameters(r0)     // Catch: java.lang.Exception -> L20
            goto L27
        L20:
            java.lang.String r0 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.String r1 = "Camera rejected even safe-mode parameters! No configuration"
            android.util.Log.w(r0, r1)
        L27:
            android.hardware.Camera r0 = r3.camera
            android.hardware.Camera$Parameters r0 = r0.getParameters()
            android.hardware.Camera$Size r0 = r0.getPreviewSize()
            if (r0 != 0) goto L38
            com.journeyapps.barcodescanner.Size r0 = r3.requestedPreviewSize
            r3.previewSize = r0
            goto L43
        L38:
            com.journeyapps.barcodescanner.Size r1 = new com.journeyapps.barcodescanner.Size
            int r2 = r0.width
            int r0 = r0.height
            r1.<init>(r2, r0)
            r3.previewSize = r1
        L43:
            com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback r0 = r3.cameraPreviewCallback
            com.journeyapps.barcodescanner.Size r1 = r3.previewSize
            r0.setResolution(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setParameters():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isOpen() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r1.camera
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.isOpen():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.Size getNaturalPreviewSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r0 = r1.previewSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getNaturalPreviewSize():com.journeyapps.barcodescanner.Size");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.Size getPreviewSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r0 = r1.previewSize
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            boolean r0 = r1.isCameraRotated()
            if (r0 == 0) goto L18
            com.journeyapps.barcodescanner.Size r0 = r1.previewSize
            com.journeyapps.barcodescanner.Size r0 = r0.rotate()
            return r0
        L18:
            com.journeyapps.barcodescanner.Size r0 = r1.previewSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getPreviewSize():com.journeyapps.barcodescanner.Size");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void requestPreviewFrame(com.journeyapps.barcodescanner.camera.PreviewCallback r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r2.camera
            if (r0 == 0) goto L17
            boolean r1 = r2.previewing
            if (r1 == 0) goto L17
            com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback r1 = r2.cameraPreviewCallback
            r1.setCallback(r3)
            com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback r3 = r2.cameraPreviewCallback
            r0.setOneShotPreviewCallback(r3)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.requestPreviewFrame(com.journeyapps.barcodescanner.camera.PreviewCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.camera.CameraSettings getCameraSettings() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = r1.settings
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getCameraSettings():com.journeyapps.barcodescanner.camera.CameraSettings");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCameraSettings(com.journeyapps.barcodescanner.camera.CameraSettings r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.settings = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setCameraSettings(com.journeyapps.barcodescanner.camera.CameraSettings):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.camera.DisplayConfiguration getDisplayConfiguration() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r0 = r1.displayConfiguration
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getDisplayConfiguration():com.journeyapps.barcodescanner.camera.DisplayConfiguration");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDisplayConfiguration(com.journeyapps.barcodescanner.camera.DisplayConfiguration r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.displayConfiguration = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setDisplayConfiguration(com.journeyapps.barcodescanner.camera.DisplayConfiguration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTorch(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r2.camera
            if (r0 == 0) goto L3f
            boolean r0 = r2.isTorchOn()     // Catch: java.lang.RuntimeException -> L37
            if (r3 == r0) goto L3f
            com.journeyapps.barcodescanner.camera.AutoFocusManager r0 = r2.autoFocusManager     // Catch: java.lang.RuntimeException -> L37
            if (r0 == 0) goto L16
            r0.stop()     // Catch: java.lang.RuntimeException -> L37
        L16:
            android.hardware.Camera r0 = r2.camera     // Catch: java.lang.RuntimeException -> L37
            android.hardware.Camera$Parameters r0 = r0.getParameters()     // Catch: java.lang.RuntimeException -> L37
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setTorch(r0, r3)     // Catch: java.lang.RuntimeException -> L37
            com.journeyapps.barcodescanner.camera.CameraSettings r1 = r2.settings     // Catch: java.lang.RuntimeException -> L37
            boolean r1 = r1.isExposureEnabled()     // Catch: java.lang.RuntimeException -> L37
            if (r1 == 0) goto L2a
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBestExposure(r0, r3)     // Catch: java.lang.RuntimeException -> L37
        L2a:
            android.hardware.Camera r3 = r2.camera     // Catch: java.lang.RuntimeException -> L37
            r3.setParameters(r0)     // Catch: java.lang.RuntimeException -> L37
            com.journeyapps.barcodescanner.camera.AutoFocusManager r3 = r2.autoFocusManager     // Catch: java.lang.RuntimeException -> L37
            if (r3 == 0) goto L3f
            r3.start()     // Catch: java.lang.RuntimeException -> L37
            goto L3f
        L37:
            r3 = move-exception
            java.lang.String r0 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.String r1 = "Failed to set torch"
            android.util.Log.e(r0, r1, r3)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.setTorch(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void changeCameraParameters(com.journeyapps.barcodescanner.camera.CameraParametersCallback r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r2.camera
            if (r0 == 0) goto L1d
            android.hardware.Camera$Parameters r1 = r0.getParameters()     // Catch: java.lang.RuntimeException -> L15
            android.hardware.Camera$Parameters r3 = r3.changeCameraParameters(r1)     // Catch: java.lang.RuntimeException -> L15
            r0.setParameters(r3)     // Catch: java.lang.RuntimeException -> L15
            goto L1d
        L15:
            r3 = move-exception
            java.lang.String r0 = com.journeyapps.barcodescanner.camera.CameraManager.TAG
            java.lang.String r1 = "Failed to change camera parameters"
            android.util.Log.e(r0, r1, r3)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.changeCameraParameters(com.journeyapps.barcodescanner.camera.CameraParametersCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isTorchOn() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r3.camera
            android.hardware.Camera$Parameters r0 = r0.getParameters()
            r1 = 0
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getFlashMode()
            if (r0 == 0) goto L25
            java.lang.String r2 = "on"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L24
            java.lang.String r2 = "torch"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L25
        L24:
            r1 = 1
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.isTorchOn():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.hardware.Camera getCamera() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera r0 = r1.camera
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraManager.getCamera():android.hardware.Camera");
    }
}
