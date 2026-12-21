package vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4;

import android.widget.FrameLayout;
import vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4;
import vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2;
import vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81;
import vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7;

/* JADX INFO: loaded from: classes2.dex */
public class gnYc91 extends FrameLayout implements fsk3U7 {
    private Integer mAccentColor;
    private z57wQ4 mDotView;
    private boolean mEnableHorizontalDrag;
    private boolean mIsRunning;
    private Integer mPrimaryColor;
    private s3Qk81 mProgressView;
    private envFk4 mRippleView;
    private j6Uvv2 mWaveView;

    /* JADX INFO: renamed from: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState;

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
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = r0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownToRefresh     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpToLoad     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L38
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L43
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.<clinit>():void");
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
    public gnYc91(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gnYc91(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gnYc91(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            r0 = 0
            r1.mEnableHorizontalDrag = r0
            r1.dzBDh8(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 access$000(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r1 = r1.mWaveView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.access$000(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 access$100(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r1 = r1.mDotView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.access$100(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 access$200(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r1 = r1.mProgressView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.access$200(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 1120403456(0x42c80000, float:100.0)
            int r4 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r4)
            r1.setMinimumHeight(r4)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r4 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2
            android.content.Context r0 = r1.getContext()
            r4.<init>(r0)
            r1.mWaveView = r4
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4 r4 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4
            android.content.Context r0 = r1.getContext()
            r4.<init>(r0)
            r1.mRippleView = r4
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r4 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4
            android.content.Context r0 = r1.getContext()
            r4.<init>(r0)
            r1.mDotView = r4
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r4 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81
            android.content.Context r0 = r1.getContext()
            r4.<init>(r0)
            r1.mProgressView = r4
            boolean r4 = r1.isInEditMode()
            r0 = -1
            if (r4 == 0) goto L53
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r4 = r1.mWaveView
            r1.addView(r4, r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r4 = r1.mProgressView
            r1.addView(r4, r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r4 = r1.mWaveView
            r0 = 1000(0x3e8, float:1.401E-42)
            r4.setHeadHeight(r0)
            goto L72
        L53:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r4 = r1.mWaveView
            r1.addView(r4, r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r4 = r1.mDotView
            r1.addView(r4, r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r4 = r1.mProgressView
            r1.addView(r4, r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4 r4 = r1.mRippleView
            r1.addView(r4, r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r4 = r1.mProgressView
            r0 = 0
            r4.setScaleX(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r4 = r1.mProgressView
            r4.setScaleY(r0)
        L72:
            int[] r4 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.BezierRadarHeader
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r4)
            int r3 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.BezierRadarHeader_srlEnableHorizontalDrag
            boolean r4 = r1.mEnableHorizontalDrag
            boolean r3 = r2.getBoolean(r3, r4)
            r1.mEnableHorizontalDrag = r3
            int r3 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.BezierRadarHeader_srlPrimaryColor
            boolean r3 = r2.hasValue(r3)
            r4 = 0
            if (r3 == 0) goto L94
            int r3 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.BezierRadarHeader_srlPrimaryColor
            int r3 = r2.getColor(r3, r4)
            r1.setPrimaryColor(r3)
        L94:
            int r3 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.BezierRadarHeader_srlAccentColor
            boolean r3 = r2.hasValue(r3)
            if (r3 == 0) goto La5
            int r3 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.BezierRadarHeader_srlAccentColor
            int r3 = r2.getColor(r3, r4)
            r1.setAccentColor(r3)
        La5:
            r2.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.dzBDh8(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 getSpinnerStyle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Scale
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.getSpinnerStyle():vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public android.view.View getView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.getView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public boolean isSupportHorizontalDrag() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnableHorizontalDrag
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.isSupportHorizontalDrag():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public int onFinish(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r2 = r1.mProgressView
            r2.stopAnim()
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r2 = r1.mProgressView
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r3 = 0
            r2.scaleX(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r2 = r1.mProgressView
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r2.scaleY(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4 r2 = r1.mRippleView
            r3 = 0
            r2.setVisibility(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4 r2 = r1.mRippleView
            r2.startReveal()
            r2 = 400(0x190, float:5.6E-43)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onFinish(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onHorizontalDrag(float r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r2 = r1.mWaveView
            r2.setWaveOffsetX(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r2 = r1.mWaveView
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onHorizontalDrag(float, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onInitialized(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2, int r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onInitialized(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onPulling(float r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r5 = r1.mWaveView
            int r0 = java.lang.Math.min(r4, r3)
            r5.setHeadHeight(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r5 = r1.mWaveView
            r0 = 0
            int r3 = r3 - r4
            int r3 = java.lang.Math.max(r0, r3)
            float r3 = (float) r3
            r4 = 1072902963(0x3ff33333, float:1.9)
            float r3 = r3 * r4
            int r3 = (int) r3
            r5.setWaveHeight(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r3 = r1.mDotView
            r3.setFraction(r2)
            boolean r2 = r1.mIsRunning
            if (r2 == 0) goto L2d
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r2 = r1.mWaveView
            r2.invalidate()
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onPulling(float, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onReleased(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r7, int r8, int r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9 = 1
            r6.mIsRunning = r9
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r9 = r6.mWaveView
            r9.setHeadHeight(r8)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r8 = r6.mWaveView
            int r0 = r8.getWaveHeight()
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r8 = r6.mWaveView
            int r8 = r8.getWaveHeight()
            double r8 = (double) r8
            r1 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r8 = r8 * r1
            int r8 = (int) r8
            int r2 = -r8
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r8 = r6.mWaveView
            int r8 = r8.getWaveHeight()
            float r8 = (float) r8
            r9 = 1053609165(0x3ecccccd, float:0.4)
            float r8 = r8 * r9
            int r8 = (int) r8
            int r4 = -r8
            r5 = 0
            r1 = 0
            r3 = 0
            int[] r8 = new int[]{r0, r1, r2, r3, r4, r5}
            android.animation.ValueAnimator r8 = android.animation.ValueAnimator.ofInt(r8)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$1 r9 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$1
            r9.<init>(r6)
            r8.addUpdateListener(r9)
            android.view.animation.DecelerateInterpolator r9 = new android.view.animation.DecelerateInterpolator
            r9.<init>()
            r8.setInterpolator(r9)
            r0 = 800(0x320, double:3.953E-321)
            r8.setDuration(r0)
            r8.start()
            r8 = 2
            float[] r8 = new float[r8]
            r8 = {x007e: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ValueAnimator r8 = android.animation.ValueAnimator.ofFloat(r8)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$2 r9 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$2
            r9.<init>(r6, r7)
            r8.addListener(r9)
            android.view.animation.DecelerateInterpolator r7 = new android.view.animation.DecelerateInterpolator
            r7.<init>()
            r8.setInterpolator(r7)
            r0 = 300(0x12c, double:1.48E-321)
            r8.setDuration(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$3 r7 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91$3
            r7.<init>(r6)
            r8.addUpdateListener(r7)
            r8.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onReleased(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onReleasing(float r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onPulling(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onReleasing(float, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onStartAnimator(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2, int r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onStartAnimator(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.h9TAv3
    public void onStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r2 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.AnonymousClass4.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState
            int r3 = r4.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L20
            r3 = 2
            if (r2 == r3) goto L14
            goto L34
        L14:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r2 = r1.mProgressView
            r3 = 0
            r2.setScaleX(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r2 = r1.mProgressView
            r2.setScaleY(r3)
            goto L34
        L20:
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4 r2 = r1.mRippleView
            r3 = 8
            r2.setVisibility(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r2 = r1.mDotView
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.setAlpha(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r2 = r1.mDotView
            r3 = 0
            r2.setVisibility(r3)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.onStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 setAccentColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.mAccentColor = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4 r0 = r1.mDotView
            r0.setDotColor(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.envFk4 r0 = r1.mRippleView
            r0.setFrontColor(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r0 = r1.mProgressView
            r0.setFrontColor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.setAccentColor(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 setAccentColorId(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.getContext()
            int r2 = androidx.core.content.ContextCompat.getColor(r0, r2)
            r1.setAccentColor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.setAccentColorId(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 setEnableHorizontalDrag(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableHorizontalDrag = r2
            if (r2 != 0) goto Lf
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r2 = r1.mWaveView
            r0 = -1
            r2.setWaveOffsetX(r0)
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.setEnableHorizontalDrag(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 setPrimaryColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.mPrimaryColor = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.j6Uvv2 r0 = r1.mWaveView
            r0.setWaveColor(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r0 = r1.mProgressView
            r0.setBackColor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.setPrimaryColor(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91 setPrimaryColorId(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.getContext()
            int r2 = androidx.core.content.ContextCompat.getColor(r0, r2)
            r1.setPrimaryColor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.setPrimaryColorId(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    @java.lang.Deprecated
    public void setPrimaryColors(int... r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            r1 = 0
            if (r0 <= 0) goto L15
            java.lang.Integer r0 = r3.mPrimaryColor
            if (r0 != 0) goto L15
            r0 = 0
            r0 = r4[r0]
            r3.setPrimaryColor(r0)
            r3.mPrimaryColor = r1
        L15:
            int r0 = r4.length
            r2 = 1
            if (r0 <= r2) goto L24
            java.lang.Integer r0 = r3.mAccentColor
            if (r0 != 0) goto L24
            r4 = r4[r2]
            r3.setAccentColor(r4)
            r3.mAccentColor = r1
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.gnYc91.setPrimaryColors(int[]):void");
    }
}
