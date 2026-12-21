package vUK9P3.tDV4l9;

import vUK9P3.tDV4l9.dYbz07.tK9bD1;
import vUK9P3.tDV4l9.dYbz07.thAGC1;
import vUK9P3.ygTih4.w0Wq83;

/* JADX INFO: loaded from: classes.dex */
public class i8V8F0 extends sPMD51 {
    public static final int PERMISSION_CAMERA = 1;
    public static final int PERMISSION_LOCATION = 8;
    public static final int PERMISSION_MICROPHONE = 2;
    private static final int PERMISSION_REQUEST_CODE = 99107;
    public static final int PERMISSION_STORAGE = 4;
    private static thAGC1 cameraFacing;
    private static tK9bD1 cameraFlash;
    private boolean mAdjustViewBounds;
    private float mAspectRatio;
    private bnQGp5 mCameraListener;
    private qlA5F8 mCameraPreview;
    private izgON0 mErrorListener;
    private int mFacing;
    private int mFlash;
    private int mFocus;
    private h6IC99 mGestureListener;
    private int mImageJpegQuality;
    private float mImageMegaPixels;
    private int mPermissions;
    private stci03 mPermissionsListener;
    private int mPreviewEffect;
    private xdSGO1 mPreviewListener;
    private int mSensorPreset;
    private float mZoomFactor;

    /* JADX INFO: renamed from: vUK9P3.tDV4l9.i8V8F0$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$camerakit$CameraPreview$LifecycleState;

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
                vUK9P3.tDV4l9.qlA5F8$whkJe1[] r0 = vUK9P3.tDV4l9.qlA5F8.whkJe1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.i8V8F0.AnonymousClass3.$SwitchMap$com$camerakit$CameraPreview$LifecycleState = r0
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r1 = vUK9P3.tDV4l9.qlA5F8.whkJe1.PAUSED     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.tDV4l9.i8V8F0.AnonymousClass3.$SwitchMap$com$camerakit$CameraPreview$LifecycleState     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r1 = vUK9P3.tDV4l9.qlA5F8.whkJe1.STARTED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.tDV4l9.i8V8F0.AnonymousClass3.$SwitchMap$com$camerakit$CameraPreview$LifecycleState     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r1 = vUK9P3.tDV4l9.qlA5F8.whkJe1.RESUMED     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.AnonymousClass3.<clinit>():void");
        }
    }

    public interface bnQGp5 {
        void onClosed();

        void onOpened();
    }

    public interface esl5T9 {
        void onJpeg(w0Wq83 w0wq83);
    }

    public static class gbg7L8 implements Comparable<gbg7L8> {
        private final int mHeight;
        private final int mWidth;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public gbg7L8(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mWidth = r2
                r1.mHeight = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.<init>(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(vUK9P3.tDV4l9.i8V8F0.gbg7L8 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.i8V8F0$gbg7L8 r2 = (vUK9P3.tDV4l9.i8V8F0.gbg7L8) r2
                int r2 = r1.compareTo2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.compareTo(java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(vUK9P3.tDV4l9.i8V8F0.gbg7L8 r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mWidth
                int r1 = r2.mHeight
                int r0 = r0 * r1
                int r1 = r3.mWidth
                int r3 = r3.mHeight
                int r1 = r1 * r3
                int r0 = r0 - r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.compareTo2(vUK9P3.tDV4l9.i8V8F0$gbg7L8):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                if (r5 != 0) goto L9
                return r0
            L9:
                r1 = 1
                if (r4 != r5) goto Ld
                return r1
            Ld:
                boolean r2 = r5 instanceof vUK9P3.tDV4l9.i8V8F0.gbg7L8
                if (r2 == 0) goto L20
                vUK9P3.tDV4l9.i8V8F0$gbg7L8 r5 = (vUK9P3.tDV4l9.i8V8F0.gbg7L8) r5
                int r2 = r4.mWidth
                int r3 = r5.mWidth
                if (r2 != r3) goto L20
                int r2 = r4.mHeight
                int r5 = r5.mHeight
                if (r2 != r5) goto L20
                r0 = r1
            L20:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getHeight() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mHeight
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.getHeight():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getWidth() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mWidth
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.getWidth():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.mHeight
                int r1 = r3.mWidth
                int r2 = r1 << 16
                int r1 = r1 >>> 16
                r1 = r1 | r2
                r0 = r0 ^ r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.hashCode():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                int r1 = r2.mWidth
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "nLH"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.mHeight
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.gbg7L8.toString():java.lang.String");
        }
    }

    public interface h6IC99 {
        void onDoubleTap(i8V8F0 i8v8f0, float f, float f2);

        void onLongTap(i8V8F0 i8v8f0, float f, float f2);

        void onPinch(i8V8F0 i8v8f0, float f, float f2, float f3);

        void onTap(i8V8F0 i8v8f0, float f, float f2);
    }

    public static class hN6OG0 extends RuntimeException {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public hN6OG0() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.hN6OG0.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public hN6OG0(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.hN6OG0.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public hN6OG0(java.lang.String r2, java.lang.Throwable r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.hN6OG0.<init>(java.lang.String, java.lang.Throwable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isFatal() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.hN6OG0.isFatal():boolean");
        }
    }

    public interface ieQya7 {
        void onVideo(i8V8F0 i8v8f0, Object obj);
    }

    public interface izgON0 {
        void onError(i8V8F0 i8v8f0, hN6OG0 hn6og0);
    }

    public static class oYbfR0 implements h6IC99 {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public oYbfR0() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.oYbfR0.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.i8V8F0.h6IC99
        public void onDoubleTap(vUK9P3.tDV4l9.i8V8F0 r2, float r3, float r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.oYbfR0.onDoubleTap(vUK9P3.tDV4l9.i8V8F0, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.i8V8F0.h6IC99
        public void onLongTap(vUK9P3.tDV4l9.i8V8F0 r2, float r3, float r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.oYbfR0.onLongTap(vUK9P3.tDV4l9.i8V8F0, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.i8V8F0.h6IC99
        public void onPinch(vUK9P3.tDV4l9.i8V8F0 r2, float r3, float r4, float r5) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.oYbfR0.onPinch(vUK9P3.tDV4l9.i8V8F0, float, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.i8V8F0.h6IC99
        public void onTap(vUK9P3.tDV4l9.i8V8F0 r2, float r3, float r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.oYbfR0.onTap(vUK9P3.tDV4l9.i8V8F0, float, float):void");
        }
    }

    public interface rQBta5 {
        void onImage(i8V8F0 i8v8f0, byte[] bArr);
    }

    public interface rmY0i8 {
        void onFrame(i8V8F0 i8v8f0, byte[] bArr);
    }

    public interface stci03 {
        void onPermissionsFailure();

        void onPermissionsSuccess();
    }

    public interface xdSGO1 {
        void onStart();

        void onStop();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i8V8F0(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r0 = 0
            r1.obtainAttributes(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i8V8F0(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.obtainAttributes(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i8V8F0(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            r1.obtainAttributes(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.tDV4l9.i8V8F0.bnQGp5 access$000(vUK9P3.tDV4l9.i8V8F0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$bnQGp5 r1 = r1.mCameraListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.access$000(vUK9P3.tDV4l9.i8V8F0):vUK9P3.tDV4l9.i8V8F0$bnQGp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.tDV4l9.i8V8F0.xdSGO1 access$100(vUK9P3.tDV4l9.i8V8F0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$xdSGO1 r1 = r1.mPreviewListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.access$100(vUK9P3.tDV4l9.i8V8F0):vUK9P3.tDV4l9.i8V8F0$xdSGO1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void obtainAttributes(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.tDV4l9.R.styleable.CameraKitView
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_android_adjustViewBounds
            r0 = 0
            boolean r5 = r4.getBoolean(r5, r0)
            r3.mAdjustViewBounds = r5
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_aspectRatio
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r4.getFloat(r5, r1)
            r3.mAspectRatio = r5
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_facing
            int r5 = r4.getInteger(r5, r0)
            r3.mFacing = r5
            vUK9P3.tDV4l9.dYbz07.thAGC1 r5 = vUK9P3.tDV4l9.i8V8F0.cameraFacing
            vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.FRONT
            r2 = 1
            if (r5 != r1) goto L2f
            r3.mFacing = r2
        L2f:
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_flash
            int r5 = r4.getInteger(r5, r0)
            r3.mFlash = r5
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r5 = vUK9P3.tDV4l9.i8V8F0.cameraFlash
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r0 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON
            if (r5 != r0) goto L3f
            r3.mFlash = r2
        L3f:
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_focus
            int r5 = r4.getInteger(r5, r2)
            r3.mFocus = r5
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_zoomFactor
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = r4.getFloat(r5, r0)
            r3.mZoomFactor = r5
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_permissions
            int r5 = r4.getInteger(r5, r2)
            r3.mPermissions = r5
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_imageMegaPixels
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r4.getFloat(r5, r0)
            r3.mImageMegaPixels = r5
            int r5 = vUK9P3.tDV4l9.R.styleable.CameraKitView_camera_imageJpegQuality
            r0 = 100
            int r5 = r4.getInteger(r5, r0)
            r3.mImageJpegQuality = r5
            r4.recycle()
            vUK9P3.tDV4l9.qlA5F8 r4 = new vUK9P3.tDV4l9.qlA5F8
            android.content.Context r5 = r3.getContext()
            r4.<init>(r5)
            r3.mCameraPreview = r4
            r3.addView(r4)
            vUK9P3.tDV4l9.qlA5F8 r4 = r3.mCameraPreview
            vUK9P3.tDV4l9.i8V8F0$1 r5 = new vUK9P3.tDV4l9.i8V8F0$1
            r5.<init>(r3)
            r4.setListener(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.obtainAttributes(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<java.lang.String> ujrai3() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r4.mPermissions
            r2 = r1 | 1
            r3 = -1
            if (r2 != r1) goto L24
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "nLR"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r1 = r1.checkSelfPermission(r2)
            if (r1 != r3) goto L24
            r0.add(r2)
        L24:
            int r1 = r4.mPermissions
            r2 = r1 | 2
            if (r2 != r1) goto L3d
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "nLW"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r1 = r1.checkSelfPermission(r2)
            if (r1 != r3) goto L3d
            r0.add(r2)
        L3d:
            int r1 = r4.mPermissions
            r2 = r1 | 4
            if (r2 != r1) goto L56
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "nLU"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r1 = r1.checkSelfPermission(r2)
            if (r1 != r3) goto L56
            r0.add(r2)
        L56:
            int r1 = r4.mPermissions
            r2 = r1 | 8
            if (r2 != r1) goto L6f
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "nLf"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r1 = r1.checkSelfPermission(r2)
            if (r1 != r3) goto L6f
            r0.add(r2)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.ujrai3():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void captureFrame(vUK9P3.tDV4l9.i8V8F0.rmY0i8 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.captureFrame(vUK9P3.tDV4l9.i8V8F0$rmY0i8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void captureImage(vUK9P3.tDV4l9.i8V8F0.rQBta5 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8 r0 = r2.mCameraPreview
            vUK9P3.tDV4l9.i8V8F0$2 r1 = new vUK9P3.tDV4l9.i8V8F0$2
            r1.<init>(r2, r3)
            r0.capturePhoto(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.captureImage(vUK9P3.tDV4l9.i8V8F0$rQBta5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void captureVideo(vUK9P3.tDV4l9.i8V8F0.ieQya7 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.captureVideo(vUK9P3.tDV4l9.i8V8F0$ieQya7):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean getAdjustViewBounds() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mAdjustViewBounds
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getAdjustViewBounds():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getAspectRatio() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mAspectRatio
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getAspectRatio():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tDV4l9.i8V8F0.bnQGp5 getCameraListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$bnQGp5 r0 = r1.mCameraListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getCameraListener():vUK9P3.tDV4l9.i8V8F0$bnQGp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tDV4l9.i8V8F0.izgON0 getErrorListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$izgON0 r0 = r1.mErrorListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getErrorListener():vUK9P3.tDV4l9.i8V8F0$izgON0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getFacing() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mFacing
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getFacing():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getFlash() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mFlash
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getFlash():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getFocus() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mFocus
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getFocus():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tDV4l9.i8V8F0.h6IC99 getGestureListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$h6IC99 r0 = r1.mGestureListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getGestureListener():vUK9P3.tDV4l9.i8V8F0$h6IC99");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getImageMegaPixels() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mImageMegaPixels
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getImageMegaPixels():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getPermissions() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mPermissions
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getPermissions():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tDV4l9.dYbz07.ukEOb0 getPhotoResolution() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r0.getPhotoSize()
            int r0 = r0.area()
            if (r0 != 0) goto L13
            r0 = 0
            return r0
        L13:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r0.getPhotoSize()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getPhotoResolution():vUK9P3.tDV4l9.dYbz07.ukEOb0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getPreviewEffect() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mPreviewEffect
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getPreviewEffect():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tDV4l9.i8V8F0.xdSGO1 getPreviewListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$xdSGO1 r0 = r1.mPreviewListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getPreviewListener():vUK9P3.tDV4l9.i8V8F0$xdSGO1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tDV4l9.dYbz07.ukEOb0 getPreviewResolution() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r0.getPreviewSize()
            int r0 = r0.area()
            if (r0 != 0) goto L13
            r0 = 0
            return r0
        L13:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r0.getPreviewSize()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getPreviewResolution():vUK9P3.tDV4l9.dYbz07.ukEOb0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSensorPreset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSensorPreset
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getSensorPreset():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getZoomFactor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mZoomFactor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.getZoomFactor():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.sPMD51
    protected void onDoubleTap(float r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$h6IC99 r0 = r1.mGestureListener
            if (r0 == 0) goto Lc
            r0.onDoubleTap(r1, r2, r3)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onDoubleTap(float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.sPMD51
    protected void onLongTap(float r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$h6IC99 r0 = r1.mGestureListener
            if (r0 == 0) goto Lc
            r0.onLongTap(r1, r2, r3)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onLongTap(float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.mAdjustViewBounds
            if (r0 == 0) goto L9f
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            int r1 = r0.width
            r2 = -2
            if (r1 != r2) goto L23
            int r1 = r0.height
            if (r1 == r2) goto L17
            goto L23
        L17:
            vUK9P3.tDV4l9.i8V8F0$hN6OG0 r6 = new vUK9P3.tDV4l9.i8V8F0$hN6OG0
            java.lang.String r7 = "nLG"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L23:
            int r1 = r0.width
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            if (r1 != r2) goto L63
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            float r1 = r5.mAspectRatio
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 <= 0) goto L3c
            float r6 = (float) r0
            float r6 = r6 * r1
            int r6 = (int) r6
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            goto L9f
        L3c:
            vUK9P3.tDV4l9.qlA5F8 r1 = r5.mCameraPreview
            if (r1 == 0) goto L9f
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r1 = r1.getSurfaceSize()
            int r1 = r1.area()
            if (r1 <= 0) goto L9f
            vUK9P3.tDV4l9.qlA5F8 r6 = r5.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r6 = r6.getSurfaceSize()
            float r0 = (float) r0
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            int r6 = r6.getWidth()
            float r6 = (float) r6
            float r0 = r0 * r6
            int r6 = (int) r0
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            goto L9f
        L63:
            int r0 = r0.height
            if (r0 != r2) goto L9f
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            float r1 = r5.mAspectRatio
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 <= 0) goto L79
            float r7 = (float) r0
            float r7 = r7 * r1
            int r7 = (int) r7
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            goto L9f
        L79:
            vUK9P3.tDV4l9.qlA5F8 r1 = r5.mCameraPreview
            if (r1 == 0) goto L9f
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r1 = r1.getSurfaceSize()
            int r1 = r1.area()
            if (r1 <= 0) goto L9f
            vUK9P3.tDV4l9.qlA5F8 r7 = r5.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r7 = r7.getSurfaceSize()
            float r0 = (float) r0
            int r1 = r7.getWidth()
            float r1 = (float) r1
            float r0 = r0 / r1
            int r7 = r7.getHeight()
            float r7 = (float) r7
            float r0 = r0 * r7
            int r7 = (int) r0
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
        L9f:
            super.onMeasure(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onPause() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isInEditMode()
            if (r0 == 0) goto Lc
            return
        Lc:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            r0.pause()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onPause():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.sPMD51
    protected void onPinch(float r2, float r3, float r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$h6IC99 r0 = r1.mGestureListener
            if (r0 == 0) goto Lc
            r0.onPinch(r1, r2, r3, r4)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onPinch(float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onRequestPermissionsResult(int r5, java.lang.String[] r6, int[] r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 99107(0x18323, float:1.38878E-40)
            if (r5 != r0) goto L54
            r5 = 0
            r0 = r5
        Lc:
            int r1 = r6.length
            if (r0 >= r1) goto L51
            r1 = r6[r0]
            r1.hashCode()
            int r2 = r1.hashCode()
            r3 = -1
            switch(r2) {
                case 463403621: goto L3b;
                case 1365911975: goto L2c;
                case 1831139720: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L49
        L1d:
            java.lang.String r2 = "nLZ"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2a
            goto L49
        L2a:
            r3 = 2
            goto L49
        L2c:
            java.lang.String r2 = "nLz"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L39
            goto L49
        L39:
            r3 = 1
            goto L49
        L3b:
            java.lang.String r2 = "nLh"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            goto L49
        L48:
            r3 = r5
        L49:
            switch(r3) {
                case 0: goto L4c;
                case 1: goto L4c;
                case 2: goto L4c;
                default: goto L4c;
            }
        L4c:
            r1 = r7[r0]
            int r0 = r0 + 1
            goto Lc
        L51:
            r4.onStart()
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onResume() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isInEditMode()
            if (r0 == 0) goto Lc
            return
        Lc:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            r0.resume()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onResume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onStart() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isInEditMode()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.util.List r0 = r6.ujrai3()
            int r1 = r0.size()
            if (r1 <= 0) goto L7d
            android.content.Context r1 = r6.getContext()
            r2 = 0
        L1b:
            boolean r3 = r1 instanceof android.content.ContextWrapper
            if (r3 == 0) goto L2d
            boolean r3 = r1 instanceof android.app.Activity
            if (r3 == 0) goto L26
            r2 = r1
            android.app.Activity r2 = (android.app.Activity) r2
        L26:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L1b
        L2d:
            if (r2 == 0) goto L7c
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L3d:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = r2.shouldShowRequestPermissionRationale(r4)
            if (r5 != 0) goto L53
            r1.add(r4)
            goto L3d
        L53:
            r3.add(r4)
            goto L3d
        L57:
            int r0 = r1.size()
            if (r0 <= 0) goto L6f
            int r0 = r1.size()
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r1 = 99107(0x18323, float:1.38878E-40)
            r2.requestPermissions(r0, r1)
        L6f:
            int r0 = r3.size()
            if (r0 <= 0) goto L7c
            vUK9P3.tDV4l9.i8V8F0$stci03 r0 = r6.mPermissionsListener
            if (r0 == 0) goto L7c
            r0.onPermissionsFailure()
        L7c:
            return
        L7d:
            vUK9P3.tDV4l9.i8V8F0$stci03 r0 = r6.mPermissionsListener
            if (r0 == 0) goto L84
            r0.onPermissionsSuccess()
        L84:
            int r0 = r6.mFlash
            r6.setFlash(r0)
            float r0 = r6.mImageMegaPixels
            r6.setImageMegaPixels(r0)
            int r0 = r6.getFacing()
            if (r0 != 0) goto L97
            vUK9P3.tDV4l9.dYbz07.thAGC1 r0 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
            goto L99
        L97:
            vUK9P3.tDV4l9.dYbz07.thAGC1 r0 = vUK9P3.tDV4l9.dYbz07.thAGC1.FRONT
        L99:
            vUK9P3.tDV4l9.i8V8F0.cameraFacing = r0
            vUK9P3.tDV4l9.qlA5F8 r1 = r6.mCameraPreview
            r1.start(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onStart():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onStop() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isInEditMode()
            if (r0 == 0) goto Lc
            return
        Lc:
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            r0.stop()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onStop():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.sPMD51
    protected void onTap(float r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.i8V8F0$h6IC99 r0 = r1.mGestureListener
            if (r0 == 0) goto Lc
            r0.onTap(r1, r2, r3)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.onTap(float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeCameraListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mCameraListener = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.removeCameraListener():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeErrorListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mErrorListener = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.removeErrorListener():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removePreviewListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mPreviewListener = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.removePreviewListener():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void requestPermissions(android.app.Activity r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r2.ujrai3()
            int r1 = r0.size()
            if (r1 <= 0) goto L21
            int r1 = r0.size()
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r1 = 99107(0x18323, float:1.38878E-40)
            r3.requestPermissions(r0, r1)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.requestPermissions(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAdjustViewBounds(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mAdjustViewBounds = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setAdjustViewBounds(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAspectRatio(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mAspectRatio = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setAspectRatio(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCameraListener(vUK9P3.tDV4l9.i8V8F0.bnQGp5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mCameraListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setCameraListener(vUK9P3.tDV4l9.i8V8F0$bnQGp5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setErrorListener(vUK9P3.tDV4l9.i8V8F0.izgON0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mErrorListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setErrorListener(vUK9P3.tDV4l9.i8V8F0$izgON0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFacing(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFacing = r2
            int[] r2 = vUK9P3.tDV4l9.i8V8F0.AnonymousClass3.$SwitchMap$com$camerakit$CameraPreview$LifecycleState
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            vUK9P3.tDV4l9.qlA5F8$whkJe1 r0 = r0.getLifecycleState()
            int r0 = r0.ordinal()
            r2 = r2[r0]
            r0 = 1
            if (r2 == r0) goto L29
            r0 = 2
            if (r2 == r0) goto L29
            r0 = 3
            if (r2 == r0) goto L1f
            goto L2f
        L1f:
            r1.onStop()
            r1.onStart()
            r1.onResume()
            goto L2f
        L29:
            r1.onStop()
            r1.onStart()
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setFacing(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFlash(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFlash = r2
            if (r2 == 0) goto L28
            r0 = 1
            if (r2 == r0) goto L23
            r0 = 2
            if (r2 == r0) goto L1b
            r0 = 3
            if (r2 == r0) goto L13
            goto L2c
        L13:
            vUK9P3.tDV4l9.i8V8F0$hN6OG0 r2 = new vUK9P3.tDV4l9.i8V8F0$hN6OG0     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            java.lang.String r0 = "FLASH_TORCH is not supported in this version of CameraKit."
            r2.<init>(r0)     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            throw r2     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
        L1b:
            vUK9P3.tDV4l9.i8V8F0$hN6OG0 r2 = new vUK9P3.tDV4l9.i8V8F0$hN6OG0     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            java.lang.String r0 = "FLASH_AUTO is not supported in this version of CameraKit."
            r2.<init>(r0)     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            throw r2     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
        L23:
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r2 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            vUK9P3.tDV4l9.i8V8F0.cameraFlash = r2     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            goto L2c
        L28:
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r2 = vUK9P3.tDV4l9.dYbz07.tK9bD1.OFF     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
            vUK9P3.tDV4l9.i8V8F0.cameraFlash = r2     // Catch: vUK9P3.tDV4l9.i8V8F0.hN6OG0 -> L34
        L2c:
            vUK9P3.tDV4l9.qlA5F8 r2 = r1.mCameraPreview
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r0 = vUK9P3.tDV4l9.i8V8F0.cameraFlash
            r2.setFlash(r0)
            return
        L34:
            r2 = move-exception
            java.lang.String r0 = "nLp"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r2 = r2.getMessage()
            android.util.Log.e(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setFlash(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFocus(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFocus = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setFocus(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFrameCallback(vUK9P3.tDV4l9.i8V8F0.rmY0i8 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setFrameCallback(vUK9P3.tDV4l9.i8V8F0$rmY0i8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGestureListener(vUK9P3.tDV4l9.i8V8F0.h6IC99 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mGestureListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setGestureListener(vUK9P3.tDV4l9.i8V8F0$h6IC99):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setImageMegaPixels(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mImageMegaPixels = r2
            vUK9P3.tDV4l9.qlA5F8 r0 = r1.mCameraPreview
            r0.setImageMegaPixels(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setImageMegaPixels(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPermissions(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPermissions = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setPermissions(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPermissionsListener(vUK9P3.tDV4l9.i8V8F0.stci03 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPermissionsListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setPermissionsListener(vUK9P3.tDV4l9.i8V8F0$stci03):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreviewEffect(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPreviewEffect = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setPreviewEffect(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreviewListener(vUK9P3.tDV4l9.i8V8F0.xdSGO1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPreviewListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setPreviewListener(vUK9P3.tDV4l9.i8V8F0$xdSGO1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSensorPreset(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSensorPreset = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setSensorPreset(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setZoomFactor(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mZoomFactor = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.setZoomFactor(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void startVideo() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.startVideo():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void stopVideo() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.stopVideo():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void toggleFacing() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getFacing()
            if (r0 != 0) goto L10
            r0 = 1
            r1.setFacing(r0)
            goto L14
        L10:
            r0 = 0
            r1.setFacing(r0)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.i8V8F0.toggleFacing():void");
    }
}
