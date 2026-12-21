package vUK9P3.cjAQs4.vzVwT6.wIPNN9;

import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1;
import vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3;
import vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2;

/* JADX INFO: compiled from: CaptureActivity.java */
/* JADX INFO: loaded from: classes2.dex */
public class cYIow0 extends AppCompatActivity implements SurfaceHolder.Callback, View.OnClickListener {
    private static final String TAG;
    private ImageView backIv;
    private oY1ZW9 beepManager;
    private vQ7bd2 cameraManager;
    private iLSOY3 config;
    private yoJEK5 handler;
    private boolean hasSurface;
    private o1dg59 inactivityTimer;
    private SurfaceView previewView;
    private SurfaceHolder surfaceHolder;
    private ViewStub viewStub;
    private o1jzw1 viewfinderView;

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
            java.lang.String r0 = "DDxv"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.<clinit>():void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zWJ8xt1 = jcUT21.wJ8xt1(motionEvent);
        return !zWJ8xt1 ? super.dispatchTouchEvent(motionEvent) : zWJ8xt1;
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(android.view.SurfaceHolder r2, int r3, int r4, int r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.surfaceChanged(android.view.SurfaceHolder, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public cYIow0() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 access$000(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r1 = r1.cameraManager
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$000(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0):vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 access$002(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1, vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cameraManager = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$002(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2):vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 access$100(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 r1 = r1.viewfinderView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$100(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0):vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 access$202(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1, vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.handler = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$202(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5):vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.SurfaceHolder access$300(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.SurfaceHolder r1 = r1.surfaceHolder
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$300(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0):android.view.SurfaceHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.SurfaceHolder access$302(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1, android.view.SurfaceHolder r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.surfaceHolder = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$302(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, android.view.SurfaceHolder):android.view.SurfaceHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.SurfaceView access$400(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.SurfaceView r1 = r1.previewView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$400(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0):android.view.SurfaceView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$500(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.hasSurface
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$500(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$600(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1, android.view.SurfaceHolder r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.initCamera(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$600(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, android.view.SurfaceHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 access$700(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r1 = r1.inactivityTimer
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.access$700(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0):vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 getViewfinderView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 r0 = r1.viewfinderView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.getViewfinderView():vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.os.Handler getHandler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 r0 = r1.handler
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.getHandler():android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 getCameraManager() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r1.cameraManager
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.getCameraManager():vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 r0 = r1.viewfinderView
            r0.drawViewfinder()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.drawViewfinder():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r2, r3)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onCreate(r3)
            r3 = 2131492944(0x7f0c0050, float:1.8609354E38)
            r2.setContentView(r3)
            r3 = 0
            r0 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.bZWZm8(r2, r3, r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r3, r2)
            android.view.Window r3 = r2.getWindow()
            r1 = 128(0x80, float:1.8E-43)
            r3.addFlags(r1)
            android.content.Intent r3 = r2.getIntent()     // Catch: java.lang.Exception -> L35
            android.os.Bundle r3 = r3.getExtras()     // Catch: java.lang.Exception -> L35
            java.lang.String r1 = "zxingConfig"
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Exception -> L35
            vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3 r3 = (vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3) r3     // Catch: java.lang.Exception -> L35
            r2.config = r3     // Catch: java.lang.Exception -> L35
            goto L43
        L35:
            r3 = move-exception
            java.lang.String r1 = "DDxa"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r3 = r3.toString()
            android.util.Log.i(r1, r3)
        L43:
            vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3 r3 = r2.config
            if (r3 != 0) goto L4e
            vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3 r3 = new vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3
            r3.<init>()
            r2.config = r3
        L4e:
            r2.dzBDh8()
            r2.hasSurface = r0
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r3 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59
            r3.<init>(r2)
            r2.inactivityTimer = r3
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.oY1ZW9 r3 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.oY1ZW9
            r3.<init>(r2)
            r2.beepManager = r3
            vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3 r0 = r2.config
            boolean r0 = r0.isShake()
            r3.setVibrate(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.onCreate(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131297238(0x7f0903d6, float:1.8212415E38)
            android.view.View r0 = r1.findViewById(r0)
            android.view.SurfaceView r0 = (android.view.SurfaceView) r0
            r1.previewView = r0
            r0.setOnClickListener(r1)
            r0 = 2131297915(0x7f09067b, float:1.8213788E38)
            android.view.View r0 = r1.findViewById(r0)
            vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 r0 = (vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1) r0
            r1.viewfinderView = r0
            r0 = 2131296384(0x7f090080, float:1.8210683E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1.backIv = r0
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean iBV059(android.content.pm.PackageManager r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 == 0) goto L29
            android.content.pm.FeatureInfo[] r5 = r5.getSystemAvailableFeatures()
            if (r5 == 0) goto L29
            int r1 = r5.length
            r2 = r0
        L10:
            if (r2 >= r1) goto L29
            r3 = r5[r2]
            if (r3 == 0) goto L26
            java.lang.String r4 = "DDxg"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r3 = r3.name
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L26
            r5 = 1
            return r5
        L26:
            int r2 = r2 + 1
            goto L10
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.iBV059(android.content.pm.PackageManager):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void handleDecode(com.google.zxing.Result r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r0 = r2.inactivityTimer
            r0.onActivity()
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.oY1ZW9 r0 = r2.beepManager
            r0.playBeepSoundAndVibrate()
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDxd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r3 = r3.getText()
            r0.putExtra(r1, r3)
            r3 = -1
            r2.setResult(r3, r0)
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.handleDecode(com.google.zxing.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iJn7O4(android.view.View r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Lc
            r3 = 0
            r2.setVisibility(r3)
            goto L11
        Lc:
            r3 = 8
            r2.setVisibility(r3)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.iJn7O4(android.view.View, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        /*
            r4 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.cCriL3(r4)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onResume()
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0$1 r1 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0$1
            r1.<init>(r4)
            r2 = 10
            r0.postDelayed(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.onResume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initCamera(android.view.SurfaceHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L37
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r2.cameraManager
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L10
            return
        L10:
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r2.cameraManager     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            r0.openDriver(r3)     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 r3 = r2.handler     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            if (r3 != 0) goto L36
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 r3 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r2.cameraManager     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            r3.<init>(r2, r0)     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            r2.handler = r3     // Catch: java.lang.RuntimeException -> L23 java.io.IOException -> L30
            goto L36
        L23:
            r3 = move-exception
            java.lang.String r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.TAG
            java.lang.String r1 = "DDxM"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.w(r0, r1, r3)
            goto L36
        L30:
            r3 = move-exception
            java.lang.String r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.TAG
            android.util.Log.w(r0, r3)
        L36:
            return
        L37:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "DDxk"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.initCamera(android.view.SurfaceHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.sOWpc8(r1)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5 r0 = r1.handler
            if (r0 == 0) goto L12
            r0.quitSynchronously()
            r0 = 0
            r1.handler = r0
        L12:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r0 = r1.inactivityTimer
            r0.onPause()
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.oY1ZW9 r0 = r1.beepManager
            r0.close()
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r1.cameraManager
            r0.closeDriver()
            boolean r0 = r1.hasSurface
            if (r0 != 0) goto L2a
            android.view.SurfaceHolder r0 = r1.surfaceHolder
            r0.removeCallback(r1)
        L2a:
            super.onPause()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.onPause():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.bOR6l3(r1)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onDestroy()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.onDestroy():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(android.view.SurfaceHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasSurface
            if (r0 != 0) goto Lf
            r0 = 1
            r1.hasSurface = r0
            r1.initCamera(r2)
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.surfaceCreated(android.view.SurfaceHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(android.view.SurfaceHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            r1.hasSurface = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.surfaceDestroyed(android.view.SurfaceHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296384(0x7f090080, float:1.8210683E38)
            if (r2 != r0) goto L11
            r1.finish()
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onActivityResult(r2, r3, r4)
            r0 = 10
            if (r2 != r0) goto L24
            r2 = -1
            if (r3 != r2) goto L24
            android.net.Uri r2 = r4.getData()
            java.lang.String r2 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.pNDzw8.lk4dv1(r1, r2)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.v0Ggm4 r3 = new vUK9P3.cjAQs4.vzVwT6.h8Q1z0.v0Ggm4
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0$2 r4 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0$2
            r4.<init>(r1)
            r3.<init>(r2, r4)
            r3.run()
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.onActivityResult(int, int, android.content.Intent):void");
    }
}
