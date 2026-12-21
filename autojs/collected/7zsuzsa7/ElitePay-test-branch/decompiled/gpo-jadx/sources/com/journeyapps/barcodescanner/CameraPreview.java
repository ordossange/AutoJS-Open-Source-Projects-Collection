package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import android.os.Handler;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.journeyapps.barcodescanner.camera.DisplayConfiguration;
import com.journeyapps.barcodescanner.camera.PreviewScalingStrategy;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CameraPreview extends ViewGroup {
    private static final int ROTATION_LISTENER_DELAY_MS = 250;
    private static final String TAG = "CameraPreview";
    private CameraInstance cameraInstance;
    private CameraSettings cameraSettings;
    private Size containerSize;
    private Size currentSurfaceSize;
    private DisplayConfiguration displayConfiguration;
    private final StateListener fireState;
    private Rect framingRect;
    private Size framingRectSize;
    private double marginFraction;
    private int openedOrientation;
    private boolean previewActive;
    private Rect previewFramingRect;
    private PreviewScalingStrategy previewScalingStrategy;
    private Size previewSize;
    private RotationCallback rotationCallback;
    private RotationListener rotationListener;
    private final Handler.Callback stateCallback;
    private Handler stateHandler;
    private List<StateListener> stateListeners;
    private final SurfaceHolder.Callback surfaceCallback;
    private Rect surfaceRect;
    private SurfaceView surfaceView;
    private TextureView textureView;
    private boolean torchOn;
    private boolean useTextureView;
    private WindowManager windowManager;

    public interface StateListener {
        void cameraClosed();

        void cameraError(Exception exc);

        void previewSized();

        void previewStarted();

        void previewStopped();
    }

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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void previewStarted() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.previewStarted():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.journeyapps.barcodescanner.Size access$002(com.journeyapps.barcodescanner.CameraPreview r1, com.journeyapps.barcodescanner.Size r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.currentSurfaceSize = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$002(com.journeyapps.barcodescanner.CameraPreview, com.journeyapps.barcodescanner.Size):com.journeyapps.barcodescanner.Size");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(com.journeyapps.barcodescanner.CameraPreview r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.startPreviewIfReady()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$100(com.journeyapps.barcodescanner.CameraPreview):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$200() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = com.journeyapps.barcodescanner.CameraPreview.TAG
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$200():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$300(com.journeyapps.barcodescanner.CameraPreview r1, com.journeyapps.barcodescanner.Size r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewSized(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$300(com.journeyapps.barcodescanner.CameraPreview, com.journeyapps.barcodescanner.Size):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.journeyapps.barcodescanner.CameraPreview.StateListener access$400(com.journeyapps.barcodescanner.CameraPreview r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.CameraPreview$StateListener r1 = r1.fireState
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$400(com.journeyapps.barcodescanner.CameraPreview):com.journeyapps.barcodescanner.CameraPreview$StateListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.os.Handler access$500(com.journeyapps.barcodescanner.CameraPreview r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r1 = r1.stateHandler
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$500(com.journeyapps.barcodescanner.CameraPreview):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$600(com.journeyapps.barcodescanner.CameraPreview r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rotationChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$600(com.journeyapps.barcodescanner.CameraPreview):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$700(com.journeyapps.barcodescanner.CameraPreview r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.journeyapps.barcodescanner.CameraPreview$StateListener> r1 = r1.stateListeners
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.access$700(com.journeyapps.barcodescanner.CameraPreview):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.view.TextureView.SurfaceTextureListener surfaceTextureListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.CameraPreview$1 r0 = new com.journeyapps.barcodescanner.CameraPreview$1
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.surfaceTextureListener():android.view.TextureView$SurfaceTextureListener");
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.CameraPreview$4, reason: invalid class name */
    class AnonymousClass4 implements RotationCallback {
        final /* synthetic */ CameraPreview this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AnonymousClass4(com.journeyapps.barcodescanner.CameraPreview r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.AnonymousClass4.<init>(com.journeyapps.barcodescanner.CameraPreview):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onRotationChanged$0$com-journeyapps-barcodescanner-CameraPreview$4, reason: not valid java name */
        /* synthetic */ void m106xa84c9589() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.journeyapps.barcodescanner.CameraPreview r0 = r1.this$0
                com.journeyapps.barcodescanner.CameraPreview.access$600(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.AnonymousClass4.m106xa84c9589():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.journeyapps.barcodescanner.RotationCallback
        public void onRotationChanged(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.journeyapps.barcodescanner.CameraPreview r4 = r3.this$0
                android.os.Handler r4 = com.journeyapps.barcodescanner.CameraPreview.access$500(r4)
                com.journeyapps.barcodescanner.CameraPreview$4$$ExternalSyntheticLambda0 r0 = new com.journeyapps.barcodescanner.CameraPreview$4$$ExternalSyntheticLambda0
                r0.<init>(r3)
                r1 = 250(0xfa, double:1.235E-321)
                r4.postDelayed(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.AnonymousClass4.onRotationChanged(int):void");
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
    public CameraPreview(android.content.Context r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5)
            r0 = 0
            r4.useTextureView = r0
            r4.previewActive = r0
            r1 = -1
            r4.openedOrientation = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.stateListeners = r1
            com.journeyapps.barcodescanner.camera.CameraSettings r1 = new com.journeyapps.barcodescanner.camera.CameraSettings
            r1.<init>()
            r4.cameraSettings = r1
            r1 = 0
            r4.framingRect = r1
            r4.previewFramingRect = r1
            r4.framingRectSize = r1
            r2 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r4.marginFraction = r2
            r4.previewScalingStrategy = r1
            r4.torchOn = r0
            com.journeyapps.barcodescanner.CameraPreview$2 r2 = new com.journeyapps.barcodescanner.CameraPreview$2
            r2.<init>(r4)
            r4.surfaceCallback = r2
            com.journeyapps.barcodescanner.CameraPreview$3 r2 = new com.journeyapps.barcodescanner.CameraPreview$3
            r2.<init>(r4)
            r4.stateCallback = r2
            com.journeyapps.barcodescanner.CameraPreview$4 r2 = new com.journeyapps.barcodescanner.CameraPreview$4
            r2.<init>(r4)
            r4.rotationCallback = r2
            com.journeyapps.barcodescanner.CameraPreview$5 r2 = new com.journeyapps.barcodescanner.CameraPreview$5
            r2.<init>(r4)
            r4.fireState = r2
            r4.initialize(r5, r1, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CameraPreview(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5, r6)
            r0 = 0
            r4.useTextureView = r0
            r4.previewActive = r0
            r1 = -1
            r4.openedOrientation = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.stateListeners = r1
            com.journeyapps.barcodescanner.camera.CameraSettings r1 = new com.journeyapps.barcodescanner.camera.CameraSettings
            r1.<init>()
            r4.cameraSettings = r1
            r1 = 0
            r4.framingRect = r1
            r4.previewFramingRect = r1
            r4.framingRectSize = r1
            r2 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r4.marginFraction = r2
            r4.previewScalingStrategy = r1
            r4.torchOn = r0
            com.journeyapps.barcodescanner.CameraPreview$2 r1 = new com.journeyapps.barcodescanner.CameraPreview$2
            r1.<init>(r4)
            r4.surfaceCallback = r1
            com.journeyapps.barcodescanner.CameraPreview$3 r1 = new com.journeyapps.barcodescanner.CameraPreview$3
            r1.<init>(r4)
            r4.stateCallback = r1
            com.journeyapps.barcodescanner.CameraPreview$4 r1 = new com.journeyapps.barcodescanner.CameraPreview$4
            r1.<init>(r4)
            r4.rotationCallback = r1
            com.journeyapps.barcodescanner.CameraPreview$5 r1 = new com.journeyapps.barcodescanner.CameraPreview$5
            r1.<init>(r4)
            r4.fireState = r1
            r4.initialize(r5, r6, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CameraPreview(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5, r6, r7)
            r0 = 0
            r4.useTextureView = r0
            r4.previewActive = r0
            r1 = -1
            r4.openedOrientation = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.stateListeners = r1
            com.journeyapps.barcodescanner.camera.CameraSettings r1 = new com.journeyapps.barcodescanner.camera.CameraSettings
            r1.<init>()
            r4.cameraSettings = r1
            r1 = 0
            r4.framingRect = r1
            r4.previewFramingRect = r1
            r4.framingRectSize = r1
            r2 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r4.marginFraction = r2
            r4.previewScalingStrategy = r1
            r4.torchOn = r0
            com.journeyapps.barcodescanner.CameraPreview$2 r1 = new com.journeyapps.barcodescanner.CameraPreview$2
            r1.<init>(r4)
            r4.surfaceCallback = r1
            com.journeyapps.barcodescanner.CameraPreview$3 r1 = new com.journeyapps.barcodescanner.CameraPreview$3
            r1.<init>(r4)
            r4.stateCallback = r1
            com.journeyapps.barcodescanner.CameraPreview$4 r1 = new com.journeyapps.barcodescanner.CameraPreview$4
            r1.<init>(r4)
            r4.rotationCallback = r1
            com.journeyapps.barcodescanner.CameraPreview$5 r1 = new com.journeyapps.barcodescanner.CameraPreview$5
            r1.<init>(r4)
            r4.fireState = r1
            r4.initialize(r5, r6, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initialize(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r4 = r1.getBackground()
            if (r4 != 0) goto L10
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1.setBackgroundColor(r4)
        L10:
            r1.initializeAttributes(r3)
            java.lang.String r3 = "window"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.view.WindowManager r2 = (android.view.WindowManager) r2
            r1.windowManager = r2
            android.os.Handler r2 = new android.os.Handler
            android.os.Handler$Callback r3 = r1.stateCallback
            r2.<init>(r3)
            r1.stateHandler = r2
            com.journeyapps.barcodescanner.RotationListener r2 = new com.journeyapps.barcodescanner.RotationListener
            r2.<init>()
            r1.rotationListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.initialize(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            r1.setupSurfaceView()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.onAttachedToWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void initializeAttributes(android.util.AttributeSet r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.getContext()
            int[] r1 = com.google.zxing.client.android.R.styleable.zxing_camera_preview
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r4, r1)
            int r0 = com.google.zxing.client.android.R.styleable.zxing_camera_preview_zxing_framing_rect_width
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r0 = r4.getDimension(r0, r1)
            int r0 = (int) r0
            int r2 = com.google.zxing.client.android.R.styleable.zxing_camera_preview_zxing_framing_rect_height
            float r1 = r4.getDimension(r2, r1)
            int r1 = (int) r1
            if (r0 <= 0) goto L2a
            if (r1 <= 0) goto L2a
            com.journeyapps.barcodescanner.Size r2 = new com.journeyapps.barcodescanner.Size
            r2.<init>(r0, r1)
            r3.framingRectSize = r2
        L2a:
            int r0 = com.google.zxing.client.android.R.styleable.zxing_camera_preview_zxing_use_texture_view
            r1 = 1
            boolean r0 = r4.getBoolean(r0, r1)
            r3.useTextureView = r0
            int r0 = com.google.zxing.client.android.R.styleable.zxing_camera_preview_zxing_preview_scaling_strategy
            r2 = -1
            int r0 = r4.getInteger(r0, r2)
            if (r0 != r1) goto L44
            com.journeyapps.barcodescanner.camera.CenterCropStrategy r0 = new com.journeyapps.barcodescanner.camera.CenterCropStrategy
            r0.<init>()
            r3.previewScalingStrategy = r0
            goto L59
        L44:
            r1 = 2
            if (r0 != r1) goto L4f
            com.journeyapps.barcodescanner.camera.FitCenterStrategy r0 = new com.journeyapps.barcodescanner.camera.FitCenterStrategy
            r0.<init>()
            r3.previewScalingStrategy = r0
            goto L59
        L4f:
            r1 = 3
            if (r0 != r1) goto L59
            com.journeyapps.barcodescanner.camera.FitXYStrategy r0 = new com.journeyapps.barcodescanner.camera.FitXYStrategy
            r0.<init>()
            r3.previewScalingStrategy = r0
        L59:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.initializeAttributes(android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rotationChanged() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isActive()
            if (r0 == 0) goto L19
            int r0 = r2.getDisplayRotation()
            int r1 = r2.openedOrientation
            if (r0 == r1) goto L19
            r2.pause()
            r2.resume()
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.rotationChanged():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setupSurfaceView() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.useTextureView
            if (r0 == 0) goto L21
            android.view.TextureView r0 = new android.view.TextureView
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.textureView = r0
            android.view.TextureView$SurfaceTextureListener r1 = r2.surfaceTextureListener()
            r0.setSurfaceTextureListener(r1)
            android.view.TextureView r0 = r2.textureView
            r2.addView(r0)
            goto L3a
        L21:
            android.view.SurfaceView r0 = new android.view.SurfaceView
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.surfaceView = r0
            android.view.SurfaceHolder r0 = r0.getHolder()
            android.view.SurfaceHolder$Callback r1 = r2.surfaceCallback
            r0.addCallback(r1)
            android.view.SurfaceView r0 = r2.surfaceView
            r2.addView(r0)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setupSurfaceView():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addStateListener(com.journeyapps.barcodescanner.CameraPreview.StateListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.journeyapps.barcodescanner.CameraPreview$StateListener> r0 = r1.stateListeners
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.addStateListener(com.journeyapps.barcodescanner.CameraPreview$StateListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void calculateFrames() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r0 = r8.containerSize
            r1 = 0
            if (r0 == 0) goto La9
            com.journeyapps.barcodescanner.Size r0 = r8.previewSize
            if (r0 == 0) goto La9
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r2 = r8.displayConfiguration
            if (r2 == 0) goto La9
            int r0 = r0.width
            com.journeyapps.barcodescanner.Size r2 = r8.previewSize
            int r2 = r2.height
            com.journeyapps.barcodescanner.Size r3 = r8.containerSize
            int r3 = r3.width
            com.journeyapps.barcodescanner.Size r4 = r8.containerSize
            int r4 = r4.height
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r5 = r8.displayConfiguration
            com.journeyapps.barcodescanner.Size r6 = r8.previewSize
            android.graphics.Rect r5 = r5.scalePreview(r6)
            int r6 = r5.width()
            if (r6 <= 0) goto La8
            int r6 = r5.height()
            if (r6 > 0) goto L35
            goto La8
        L35:
            r8.surfaceRect = r5
            android.graphics.Rect r5 = new android.graphics.Rect
            r6 = 0
            r5.<init>(r6, r6, r3, r4)
            android.graphics.Rect r3 = r8.surfaceRect
            android.graphics.Rect r3 = r8.calculateFramingRect(r5, r3)
            r8.framingRect = r3
            android.graphics.Rect r3 = new android.graphics.Rect
            android.graphics.Rect r4 = r8.framingRect
            r3.<init>(r4)
            android.graphics.Rect r4 = r8.surfaceRect
            int r4 = r4.left
            int r4 = -r4
            android.graphics.Rect r5 = r8.surfaceRect
            int r5 = r5.top
            int r5 = -r5
            r3.offset(r4, r5)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r5 = r3.left
            int r5 = r5 * r0
            android.graphics.Rect r6 = r8.surfaceRect
            int r6 = r6.width()
            int r5 = r5 / r6
            int r6 = r3.top
            int r6 = r6 * r2
            android.graphics.Rect r7 = r8.surfaceRect
            int r7 = r7.height()
            int r6 = r6 / r7
            int r7 = r3.right
            int r7 = r7 * r0
            android.graphics.Rect r0 = r8.surfaceRect
            int r0 = r0.width()
            int r7 = r7 / r0
            int r0 = r3.bottom
            int r0 = r0 * r2
            android.graphics.Rect r2 = r8.surfaceRect
            int r2 = r2.height()
            int r0 = r0 / r2
            r4.<init>(r5, r6, r7, r0)
            r8.previewFramingRect = r4
            int r0 = r4.width()
            if (r0 <= 0) goto L9d
            android.graphics.Rect r0 = r8.previewFramingRect
            int r0 = r0.height()
            if (r0 > 0) goto L97
            goto L9d
        L97:
            com.journeyapps.barcodescanner.CameraPreview$StateListener r0 = r8.fireState
            r0.previewSized()
            goto La8
        L9d:
            r8.previewFramingRect = r1
            r8.framingRect = r1
            java.lang.String r0 = com.journeyapps.barcodescanner.CameraPreview.TAG
            java.lang.String r1 = "Preview frame is too small"
            android.util.Log.w(r0, r1)
        La8:
            return
        La9:
            r8.previewFramingRect = r1
            r8.framingRect = r1
            r8.surfaceRect = r1
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "containerSize or previewSize is not set yet"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.calculateFrames():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTorch(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.torchOn = r2
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r1.cameraInstance
            if (r0 == 0) goto Le
            r0.setTorch(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setTorch(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void changeCameraParameters(com.journeyapps.barcodescanner.camera.CameraParametersCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r1.cameraInstance
            if (r0 == 0) goto Lc
            r0.changeCameraParameters(r2)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.changeCameraParameters(com.journeyapps.barcodescanner.camera.CameraParametersCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void containerSized(com.journeyapps.barcodescanner.Size r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.containerSize = r3
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.cameraInstance
            if (r0 == 0) goto L38
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r0 = r0.getDisplayConfiguration()
            if (r0 != 0) goto L38
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r0 = new com.journeyapps.barcodescanner.camera.DisplayConfiguration
            int r1 = r2.getDisplayRotation()
            r0.<init>(r1, r3)
            r2.displayConfiguration = r0
            com.journeyapps.barcodescanner.camera.PreviewScalingStrategy r3 = r2.getPreviewScalingStrategy()
            r0.setPreviewScalingStrategy(r3)
            com.journeyapps.barcodescanner.camera.CameraInstance r3 = r2.cameraInstance
            com.journeyapps.barcodescanner.camera.DisplayConfiguration r0 = r2.displayConfiguration
            r3.setDisplayConfiguration(r0)
            com.journeyapps.barcodescanner.camera.CameraInstance r3 = r2.cameraInstance
            r3.configureCamera()
            boolean r3 = r2.torchOn
            if (r3 == 0) goto L38
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.cameraInstance
            r0.setTorch(r3)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.containerSized(com.journeyapps.barcodescanner.Size):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreviewScalingStrategy(com.journeyapps.barcodescanner.camera.PreviewScalingStrategy r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewScalingStrategy = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setPreviewScalingStrategy(com.journeyapps.barcodescanner.camera.PreviewScalingStrategy):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.camera.PreviewScalingStrategy getPreviewScalingStrategy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.PreviewScalingStrategy r0 = r1.previewScalingStrategy
            if (r0 == 0) goto La
            return r0
        La:
            android.view.TextureView r0 = r1.textureView
            if (r0 == 0) goto L14
            com.journeyapps.barcodescanner.camera.CenterCropStrategy r0 = new com.journeyapps.barcodescanner.camera.CenterCropStrategy
            r0.<init>()
            return r0
        L14:
            com.journeyapps.barcodescanner.camera.FitCenterStrategy r0 = new com.journeyapps.barcodescanner.camera.FitCenterStrategy
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getPreviewScalingStrategy():com.journeyapps.barcodescanner.camera.PreviewScalingStrategy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void previewSized(com.journeyapps.barcodescanner.Size r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewSize = r2
            com.journeyapps.barcodescanner.Size r2 = r1.containerSize
            if (r2 == 0) goto L14
            r1.calculateFrames()
            r1.requestLayout()
            r1.startPreviewIfReady()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.previewSized(com.journeyapps.barcodescanner.Size):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.graphics.Matrix calculateTextureTransform(com.journeyapps.barcodescanner.Size r4, com.journeyapps.barcodescanner.Size r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.width
            float r0 = (float) r0
            int r1 = r4.height
            float r1 = (float) r1
            float r0 = r0 / r1
            int r1 = r5.width
            float r1 = (float) r1
            int r5 = r5.height
            float r5 = (float) r5
            float r1 = r1 / r5
            int r5 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r5 >= 0) goto L1d
            float r1 = r1 / r0
            r0 = r2
            r2 = r1
            goto L1e
        L1d:
            float r0 = r0 / r1
        L1e:
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            r5.setScale(r2, r0)
            int r1 = r4.width
            float r1 = (float) r1
            float r1 = r1 * r2
            int r2 = r4.height
            float r2 = (float) r2
            float r2 = r2 * r0
            int r0 = r4.width
            float r0 = (float) r0
            float r0 = r0 - r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            int r4 = r4.height
            float r4 = (float) r4
            float r4 = r4 - r2
            float r4 = r4 / r1
            r5.postTranslate(r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.calculateTextureTransform(com.journeyapps.barcodescanner.Size, com.journeyapps.barcodescanner.Size):android.graphics.Matrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void startPreviewIfReady() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r0 = r4.currentSurfaceSize
            if (r0 == 0) goto L73
            com.journeyapps.barcodescanner.Size r1 = r4.previewSize
            if (r1 == 0) goto L73
            android.graphics.Rect r1 = r4.surfaceRect
            if (r1 == 0) goto L73
            android.view.SurfaceView r1 = r4.surfaceView
            if (r1 == 0) goto L3b
            com.journeyapps.barcodescanner.Size r1 = new com.journeyapps.barcodescanner.Size
            android.graphics.Rect r2 = r4.surfaceRect
            int r2 = r2.width()
            android.graphics.Rect r3 = r4.surfaceRect
            int r3 = r3.height()
            r1.<init>(r2, r3)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3b
            com.journeyapps.barcodescanner.camera.CameraSurface r0 = new com.journeyapps.barcodescanner.camera.CameraSurface
            android.view.SurfaceView r1 = r4.surfaceView
            android.view.SurfaceHolder r1 = r1.getHolder()
            r0.<init>(r1)
            r4.startCameraPreview(r0)
            goto L73
        L3b:
            android.view.TextureView r0 = r4.textureView
            if (r0 == 0) goto L73
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            if (r0 == 0) goto L73
            com.journeyapps.barcodescanner.Size r0 = r4.previewSize
            if (r0 == 0) goto L65
            com.journeyapps.barcodescanner.Size r0 = new com.journeyapps.barcodescanner.Size
            android.view.TextureView r1 = r4.textureView
            int r1 = r1.getWidth()
            android.view.TextureView r2 = r4.textureView
            int r2 = r2.getHeight()
            r0.<init>(r1, r2)
            com.journeyapps.barcodescanner.Size r1 = r4.previewSize
            android.graphics.Matrix r0 = r4.calculateTextureTransform(r0, r1)
            android.view.TextureView r1 = r4.textureView
            r1.setTransform(r0)
        L65:
            com.journeyapps.barcodescanner.camera.CameraSurface r0 = new com.journeyapps.barcodescanner.camera.CameraSurface
            android.view.TextureView r1 = r4.textureView
            android.graphics.SurfaceTexture r1 = r1.getSurfaceTexture()
            r0.<init>(r1)
            r4.startCameraPreview(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.startPreviewIfReady():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r2 = new com.journeyapps.barcodescanner.Size
            int r5 = r5 - r3
            int r6 = r6 - r4
            r2.<init>(r5, r6)
            r1.containerSized(r2)
            android.view.SurfaceView r2 = r1.surfaceView
            r3 = 0
            if (r2 == 0) goto L36
            android.graphics.Rect r4 = r1.surfaceRect
            if (r4 != 0) goto L24
            int r4 = r1.getWidth()
            int r5 = r1.getHeight()
            r2.layout(r3, r3, r4, r5)
            goto L45
        L24:
            int r3 = r4.left
            android.graphics.Rect r4 = r1.surfaceRect
            int r4 = r4.top
            android.graphics.Rect r5 = r1.surfaceRect
            int r5 = r5.right
            android.graphics.Rect r6 = r1.surfaceRect
            int r6 = r6.bottom
            r2.layout(r3, r4, r5, r6)
            goto L45
        L36:
            android.view.TextureView r2 = r1.textureView
            if (r2 == 0) goto L45
            int r4 = r1.getWidth()
            int r5 = r1.getHeight()
            r2.layout(r3, r3, r4, r5)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Rect getFramingRect() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r1.framingRect
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getFramingRect():android.graphics.Rect");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Rect getPreviewFramingRect() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r1.previewFramingRect
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getPreviewFramingRect():android.graphics.Rect");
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
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getPreviewSize():com.journeyapps.barcodescanner.Size");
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
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = r1.cameraSettings
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getCameraSettings():com.journeyapps.barcodescanner.camera.CameraSettings");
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
            r1.cameraSettings = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setCameraSettings(com.journeyapps.barcodescanner.camera.CameraSettings):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void resume() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Util.validateMainThread()
            java.lang.String r0 = com.journeyapps.barcodescanner.CameraPreview.TAG
            java.lang.String r1 = "resume()"
            android.util.Log.d(r0, r1)
            r4.initCamera()
            com.journeyapps.barcodescanner.Size r0 = r4.currentSurfaceSize
            if (r0 == 0) goto L1a
            r4.startPreviewIfReady()
            goto L55
        L1a:
            android.view.SurfaceView r0 = r4.surfaceView
            if (r0 == 0) goto L28
            android.view.SurfaceHolder r0 = r0.getHolder()
            android.view.SurfaceHolder$Callback r1 = r4.surfaceCallback
            r0.addCallback(r1)
            goto L55
        L28:
            android.view.TextureView r0 = r4.textureView
            if (r0 == 0) goto L55
            boolean r0 = r0.isAvailable()
            if (r0 == 0) goto L4c
            android.view.TextureView$SurfaceTextureListener r0 = r4.surfaceTextureListener()
            android.view.TextureView r1 = r4.textureView
            android.graphics.SurfaceTexture r1 = r1.getSurfaceTexture()
            android.view.TextureView r2 = r4.textureView
            int r2 = r2.getWidth()
            android.view.TextureView r3 = r4.textureView
            int r3 = r3.getHeight()
            r0.onSurfaceTextureAvailable(r1, r2, r3)
            goto L55
        L4c:
            android.view.TextureView r0 = r4.textureView
            android.view.TextureView$SurfaceTextureListener r1 = r4.surfaceTextureListener()
            r0.setSurfaceTextureListener(r1)
        L55:
            r4.requestLayout()
            com.journeyapps.barcodescanner.RotationListener r0 = r4.rotationListener
            android.content.Context r1 = r4.getContext()
            com.journeyapps.barcodescanner.RotationCallback r2 = r4.rotationCallback
            r0.listen(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.resume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void pause() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Util.validateMainThread()
            java.lang.String r0 = com.journeyapps.barcodescanner.CameraPreview.TAG
            java.lang.String r1 = "pause()"
            android.util.Log.d(r0, r1)
            r0 = -1
            r3.openedOrientation = r0
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r3.cameraInstance
            r1 = 0
            if (r0 == 0) goto L20
            r0.close()
            r3.cameraInstance = r1
            r0 = 0
            r3.previewActive = r0
            goto L27
        L20:
            android.os.Handler r0 = r3.stateHandler
            int r2 = com.google.zxing.client.android.R.id.zxing_camera_closed
            r0.sendEmptyMessage(r2)
        L27:
            com.journeyapps.barcodescanner.Size r0 = r3.currentSurfaceSize
            if (r0 != 0) goto L38
            android.view.SurfaceView r0 = r3.surfaceView
            if (r0 == 0) goto L38
            android.view.SurfaceHolder r0 = r0.getHolder()
            android.view.SurfaceHolder$Callback r2 = r3.surfaceCallback
            r0.removeCallback(r2)
        L38:
            com.journeyapps.barcodescanner.Size r0 = r3.currentSurfaceSize
            if (r0 != 0) goto L43
            android.view.TextureView r0 = r3.textureView
            if (r0 == 0) goto L43
            r0.setSurfaceTextureListener(r1)
        L43:
            r3.containerSize = r1
            r3.previewSize = r1
            r3.previewFramingRect = r1
            com.journeyapps.barcodescanner.RotationListener r0 = r3.rotationListener
            r0.stop()
            com.journeyapps.barcodescanner.CameraPreview$StateListener r0 = r3.fireState
            r0.previewStopped()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.pause():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void pauseAndWait() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r7.getCameraInstance()
            r7.pause()
            long r1 = java.lang.System.nanoTime()
        L10:
            if (r0 == 0) goto L2b
            boolean r3 = r0.isCameraClosed()
            if (r3 != 0) goto L2b
            long r3 = java.lang.System.nanoTime()
            long r3 = r3 - r1
            r5 = 2000000000(0x77359400, double:9.881312917E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L25
            goto L2b
        L25:
            r3 = 1
            java.lang.Thread.sleep(r3)     // Catch: java.lang.InterruptedException -> L2b
            goto L10
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.pauseAndWait():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.Size getFramingRectSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Size r0 = r1.framingRectSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getFramingRectSize():com.journeyapps.barcodescanner.Size");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFramingRectSize(com.journeyapps.barcodescanner.Size r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.framingRectSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setFramingRectSize(com.journeyapps.barcodescanner.Size):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public double getMarginFraction() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r2.marginFraction
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getMarginFraction():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMarginFraction(double r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto Le
            r2.marginFraction = r3
            return
        Le:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "The margin fraction must be less than 0.5"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setMarginFraction(double):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isUseTextureView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.useTextureView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.isUseTextureView():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setUseTextureView(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.useTextureView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.setUseTextureView(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean isActive() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r1.cameraInstance
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.isActive():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getDisplayRotation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.WindowManager r0 = r1.windowManager
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getRotation()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getDisplayRotation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initCamera() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.cameraInstance
            if (r0 == 0) goto L11
            java.lang.String r0 = com.journeyapps.barcodescanner.CameraPreview.TAG
            java.lang.String r1 = "initCamera called twice"
            android.util.Log.w(r0, r1)
            return
        L11:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.createCameraInstance()
            r2.cameraInstance = r0
            android.os.Handler r1 = r2.stateHandler
            r0.setReadyHandler(r1)
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.cameraInstance
            r0.open()
            int r0 = r2.getDisplayRotation()
            r2.openedOrientation = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.initCamera():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected com.journeyapps.barcodescanner.camera.CameraInstance createCameraInstance() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = new com.journeyapps.barcodescanner.camera.CameraInstance
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            com.journeyapps.barcodescanner.camera.CameraSettings r1 = r2.cameraSettings
            r0.setCameraSettings(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.createCameraInstance():com.journeyapps.barcodescanner.camera.CameraInstance");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void startCameraPreview(com.journeyapps.barcodescanner.camera.CameraSurface r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.previewActive
            if (r0 != 0) goto L29
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.cameraInstance
            if (r0 == 0) goto L29
            java.lang.String r0 = com.journeyapps.barcodescanner.CameraPreview.TAG
            java.lang.String r1 = "Starting preview"
            android.util.Log.i(r0, r1)
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r2.cameraInstance
            r0.setSurface(r3)
            com.journeyapps.barcodescanner.camera.CameraInstance r3 = r2.cameraInstance
            r3.startPreview()
            r3 = 1
            r2.previewActive = r3
            r2.previewStarted()
            com.journeyapps.barcodescanner.CameraPreview$StateListener r3 = r2.fireState
            r3.previewStarted()
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.startCameraPreview(com.journeyapps.barcodescanner.camera.CameraSurface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.camera.CameraInstance getCameraInstance() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r1.cameraInstance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.getCameraInstance():com.journeyapps.barcodescanner.camera.CameraInstance");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isPreviewActive() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.previewActive
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.isPreviewActive():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.graphics.Rect calculateFramingRect(android.graphics.Rect r8, android.graphics.Rect r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r8)
            r0.intersect(r9)
            com.journeyapps.barcodescanner.Size r8 = r7.framingRectSize
            r9 = 0
            if (r8 == 0) goto L34
            int r8 = r0.width()
            com.journeyapps.barcodescanner.Size r1 = r7.framingRectSize
            int r1 = r1.width
            int r8 = r8 - r1
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r9, r8)
            int r1 = r0.height()
            com.journeyapps.barcodescanner.Size r2 = r7.framingRectSize
            int r2 = r2.height
            int r1 = r1 - r2
            int r1 = r1 / 2
            int r9 = java.lang.Math.max(r9, r1)
            r0.inset(r8, r9)
            return r0
        L34:
            int r8 = r0.width()
            double r1 = (double) r8
            double r3 = r7.marginFraction
            double r1 = r1 * r3
            int r8 = r0.height()
            double r3 = (double) r8
            double r5 = r7.marginFraction
            double r3 = r3 * r5
            double r1 = java.lang.Math.min(r1, r3)
            int r8 = (int) r1
            r0.inset(r8, r8)
            int r8 = r0.height()
            int r1 = r0.width()
            if (r8 <= r1) goto L64
            int r8 = r0.height()
            int r1 = r0.width()
            int r8 = r8 - r1
            int r8 = r8 / 2
            r0.inset(r9, r8)
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.calculateFramingRect(android.graphics.Rect, android.graphics.Rect):android.graphics.Rect");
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
    protected android.os.Parcelable onSaveInstanceState() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Parcelable r0 = super.onSaveInstanceState()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "super"
            r1.putParcelable(r2, r0)
            java.lang.String r0 = "torch"
            boolean r2 = r3.torchOn
            r1.putBoolean(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.onSaveInstanceState():android.os.Parcelable");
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
    protected void onRestoreInstanceState(android.os.Parcelable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof android.os.Bundle
            if (r0 != 0) goto Ld
            super.onRestoreInstanceState(r2)
            return
        Ld:
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r0 = "super"
            android.os.Parcelable r0 = r2.getParcelable(r0)
            super.onRestoreInstanceState(r0)
            java.lang.String r0 = "torch"
            boolean r2 = r2.getBoolean(r0)
            r1.setTorch(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.onRestoreInstanceState(android.os.Parcelable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCameraClosed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.camera.CameraInstance r0 = r1.cameraInstance
            if (r0 == 0) goto L12
            boolean r0 = r0.isCameraClosed()
            if (r0 == 0) goto L10
            goto L12
        L10:
            r0 = 0
            goto L13
        L12:
            r0 = 1
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CameraPreview.isCameraClosed():boolean");
    }
}
