package vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4;
import vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4;
import vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9;

/* JADX INFO: loaded from: classes2.dex */
public class meAOB4 extends RelativeLayout implements tBaOJ1 {
    public static String REFRESH_FOOTER_ALLLOADED;
    public static String REFRESH_FOOTER_FAILED;
    public static String REFRESH_FOOTER_FINISH;
    public static String REFRESH_FOOTER_LOADING;
    public static String REFRESH_FOOTER_PULLUP;
    public static String REFRESH_FOOTER_REFRESHING;
    public static String REFRESH_FOOTER_RELEASE;
    protected Integer mAccentColor;
    protected eQxOM4 mArrowDrawable;
    protected ImageView mArrowView;
    protected int mBackgroundColor;
    protected int mFinishDuration;
    protected boolean mNoMoreData;
    protected int mPaddingBottom;
    protected int mPaddingTop;
    protected Integer mPrimaryColor;
    protected zDOJN4 mProgressDrawable;
    protected ImageView mProgressView;
    protected tbT9E9 mRefreshKernel;
    protected uUkK05 mSpinnerStyle;
    protected TextView mTitleText;

    /* JADX INFO: renamed from: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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
                vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = r0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpToLoad     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L38
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.LoadReleased     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L43
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.ReleaseToLoad     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L4e
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.<clinit>():void");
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
    static {
        /*
            r1 = 0
            java.lang.String r0 = "Dnyn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_ALLLOADED = r0
            java.lang.String r0 = "DnyD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_FAILED = r0
            java.lang.String r0 = "Dny7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_FINISH = r0
            java.lang.String r0 = "Dny8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_LOADING = r0
            java.lang.String r0 = "Dnye"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_PULLUP = r0
            java.lang.String r0 = "Dnym"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_REFRESHING = r0
            java.lang.String r0 = "DnyI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_RELEASE = r0
            goto L3e
        L3a:
            r0 = 1
            if (r0 == 0) goto L3a
            goto L3e
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public meAOB4(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r2.mSpinnerStyle = r0
            r0 = 500(0x1f4, float:7.0E-43)
            r2.mFinishDuration = r0
            r0 = 20
            r2.mPaddingTop = r0
            r2.mPaddingBottom = r0
            r0 = 0
            r2.mNoMoreData = r0
            r1 = 0
            r2.dzBDh8(r3, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public meAOB4(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r1.mSpinnerStyle = r0
            r0 = 500(0x1f4, float:7.0E-43)
            r1.mFinishDuration = r0
            r0 = 20
            r1.mPaddingTop = r0
            r1.mPaddingBottom = r0
            r0 = 0
            r1.mNoMoreData = r0
            r1.dzBDh8(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public meAOB4(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r1.mSpinnerStyle = r0
            r0 = 500(0x1f4, float:7.0E-43)
            r1.mFinishDuration = r0
            r0 = 20
            r1.mPaddingTop = r0
            r1.mPaddingBottom = r0
            r0 = 0
            r1.mNoMoreData = r0
            r1.dzBDh8(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.dzBDh8(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.ImageView getArrowView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r1.mArrowView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.getArrowView():android.widget.ImageView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.ImageView getProgressView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r1.mProgressView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.getProgressView():android.widget.ImageView");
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
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = r1.mSpinnerStyle
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.getSpinnerStyle():vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.TextView getTitleText() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mTitleText
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.getTitleText():android.widget.TextView");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.getView():android.view.View");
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
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.isSupportHorizontalDrag():boolean");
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
    public int onFinish(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = r2.mNoMoreData
            if (r3 != 0) goto L3c
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r3 = r2.mProgressDrawable
            if (r3 == 0) goto L11
            r3.stop()
            goto L21
        L11:
            android.widget.ImageView r3 = r2.mProgressView
            android.view.ViewPropertyAnimator r3 = r3.animate()
            r0 = 0
            android.view.ViewPropertyAnimator r3 = r3.rotation(r0)
            r0 = 300(0x12c, double:1.48E-321)
            r3.setDuration(r0)
        L21:
            android.widget.ImageView r3 = r2.mProgressView
            r0 = 8
            r3.setVisibility(r0)
            if (r4 == 0) goto L32
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_FINISH
            r3.setText(r4)
            goto L39
        L32:
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_FAILED
            r3.setText(r4)
        L39:
            int r3 = r2.mFinishDuration
            return r3
        L3c:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onFinish(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, boolean):int");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onHorizontalDrag(float, int, int):void");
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
            r1.mRefreshKernel = r2
            int r3 = r1.mBackgroundColor
            r2.requestDrawBackgroundForFooter(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onInitialized(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L1a
            int r0 = r4.getPaddingLeft()
            int r1 = r4.getPaddingRight()
            r2 = 0
            r4.setPadding(r0, r2, r1, r2)
            goto L29
        L1a:
            int r0 = r4.getPaddingLeft()
            int r1 = r4.mPaddingTop
            int r2 = r4.getPaddingRight()
            int r3 = r4.mPaddingBottom
            r4.setPadding(r0, r1, r2, r3)
        L29:
            super.onMeasure(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onMeasure(int, int):void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onPulling(float, int, int, int):void");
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
    public void onReleased(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2, int r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onReleased(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, int, int):void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onReleasing(float, int, int, int):void");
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
            boolean r2 = r1.mNoMoreData
            if (r2 != 0) goto L3a
            android.widget.ImageView r2 = r1.mProgressView
            r3 = 0
            r2.setVisibility(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r2 = r1.mProgressDrawable
            if (r2 == 0) goto L17
            r2.start()
            goto L3a
        L17:
            android.widget.ImageView r2 = r1.mProgressView
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            boolean r3 = r2 instanceof android.graphics.drawable.Animatable
            if (r3 == 0) goto L27
            android.graphics.drawable.Animatable r2 = (android.graphics.drawable.Animatable) r2
            r2.start()
            goto L3a
        L27:
            android.widget.ImageView r2 = r1.mProgressView
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r3 = 1192009728(0x470ca000, float:36000.0)
            android.view.ViewPropertyAnimator r2 = r2.rotation(r3)
            r3 = 100000(0x186a0, double:4.94066E-319)
            r2.setDuration(r3)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onStartAnimator(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, int, int):void");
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
            boolean r2 = r1.mNoMoreData
            if (r2 != 0) goto L60
            int[] r2 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState
            int r3 = r4.ordinal()
            r2 = r2[r3]
            r3 = 8
            switch(r2) {
                case 1: goto L48;
                case 2: goto L4e;
                case 3: goto L3b;
                case 4: goto L3b;
                case 5: goto L29;
                case 6: goto L17;
                default: goto L16;
            }
        L16:
            goto L60
        L17:
            android.widget.TextView r2 = r1.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_REFRESHING
            r2.setText(r4)
            android.widget.ImageView r2 = r1.mProgressView
            r2.setVisibility(r3)
            android.widget.ImageView r2 = r1.mArrowView
            r2.setVisibility(r3)
            goto L60
        L29:
            android.widget.TextView r2 = r1.mTitleText
            java.lang.String r3 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_RELEASE
            r2.setText(r3)
            android.widget.ImageView r2 = r1.mArrowView
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r3 = 0
            r2.rotation(r3)
            goto L60
        L3b:
            android.widget.ImageView r2 = r1.mArrowView
            r2.setVisibility(r3)
            android.widget.TextView r2 = r1.mTitleText
            java.lang.String r3 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_LOADING
            r2.setText(r3)
            goto L60
        L48:
            android.widget.ImageView r2 = r1.mArrowView
            r3 = 0
            r2.setVisibility(r3)
        L4e:
            android.widget.TextView r2 = r1.mTitleText
            java.lang.String r3 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_PULLUP
            r2.setText(r3)
            android.widget.ImageView r2 = r1.mArrowView
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r3 = 1127481344(0x43340000, float:180.0)
            r2.rotation(r3)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.onStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setAccentColor(int r2) {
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
            android.widget.TextView r0 = r1.mTitleText
            r0.setTextColor(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r0 = r1.mProgressDrawable
            if (r0 == 0) goto L17
            r0.setColor(r2)
        L17:
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4 r0 = r1.mArrowDrawable
            if (r0 == 0) goto L22
            int[] r2 = new int[]{r2}
            r0.parserColors(r2)
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setAccentColor(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setAccentColorId(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setAccentColorId(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setArrowBitmap(android.graphics.Bitmap r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mArrowDrawable = r0
            android.widget.ImageView r0 = r1.mArrowView
            r0.setImageBitmap(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setArrowBitmap(android.graphics.Bitmap):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setArrowDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mArrowDrawable = r0
            android.widget.ImageView r0 = r1.mArrowView
            r0.setImageDrawable(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setArrowDrawable(android.graphics.drawable.Drawable):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setArrowResource(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mArrowDrawable = r0
            android.widget.ImageView r0 = r1.mArrowView
            r0.setImageResource(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setArrowResource(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableArrowSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r2 = r1.setDrawableArrowSizePx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableArrowSize(float):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableArrowSizePx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r1.mArrowView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r0.width = r2
            r0.height = r2
            android.widget.ImageView r2 = r1.mArrowView
            r2.setLayoutParams(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableArrowSizePx(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableMarginRight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r2 = r1.setDrawableMarginRightPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableMarginRight(float):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableMarginRightPx(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r2.mArrowView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            android.widget.ImageView r1 = r2.mProgressView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r1.rightMargin = r3
            r0.rightMargin = r3
            android.widget.ImageView r3 = r2.mArrowView
            r3.setLayoutParams(r0)
            android.widget.ImageView r3 = r2.mProgressView
            r3.setLayoutParams(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableMarginRightPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableProgressSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r2 = r1.setDrawableProgressSizePx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableProgressSize(float):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableProgressSizePx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r1.mProgressView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r0.width = r2
            r0.height = r2
            android.widget.ImageView r2 = r1.mProgressView
            r2.setLayoutParams(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableProgressSizePx(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r2 = r1.setDrawableSizePx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableSize(float):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setDrawableSizePx(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r2.mArrowView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.ImageView r1 = r2.mProgressView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            r1.width = r3
            r0.width = r3
            r1.height = r3
            r0.height = r3
            android.widget.ImageView r3 = r2.mArrowView
            r3.setLayoutParams(r0)
            android.widget.ImageView r3 = r2.mProgressView
            r3.setLayoutParams(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setDrawableSizePx(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setFinishDuration(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFinishDuration = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setFinishDuration(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1
    public boolean setNoMoreData(boolean r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.mNoMoreData
            if (r0 == r4) goto L46
            r3.mNoMoreData = r4
            r0 = 8
            if (r4 == 0) goto L1c
            android.widget.TextView r4 = r3.mTitleText
            java.lang.String r1 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_ALLLOADED
            r4.setText(r1)
            android.widget.ImageView r4 = r3.mArrowView
            r4.setVisibility(r0)
            goto L29
        L1c:
            android.widget.TextView r4 = r3.mTitleText
            java.lang.String r1 = vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.REFRESH_FOOTER_PULLUP
            r4.setText(r1)
            android.widget.ImageView r4 = r3.mArrowView
            r1 = 0
            r4.setVisibility(r1)
        L29:
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r4 = r3.mProgressDrawable
            if (r4 == 0) goto L31
            r4.stop()
            goto L41
        L31:
            android.widget.ImageView r4 = r3.mProgressView
            android.view.ViewPropertyAnimator r4 = r4.animate()
            r1 = 0
            android.view.ViewPropertyAnimator r4 = r4.rotation(r1)
            r1 = 300(0x12c, double:1.48E-321)
            r4.setDuration(r1)
        L41:
            android.widget.ImageView r4 = r3.mProgressView
            r4.setVisibility(r0)
        L46:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setNoMoreData(boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setPrimaryColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.mPrimaryColor = r2
            int r2 = r2.intValue()
            r1.mBackgroundColor = r2
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2 = r1.mRefreshKernel
            if (r2 == 0) goto L1e
            java.lang.Integer r0 = r1.mPrimaryColor
            int r0 = r0.intValue()
            r2.requestDrawBackgroundForFooter(r0)
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setPrimaryColor(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setPrimaryColorId(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setPrimaryColorId(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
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
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = r3.mSpinnerStyle
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r0 != r1) goto L31
            int r0 = r4.length
            if (r0 <= 0) goto L31
            android.graphics.drawable.Drawable r0 = r3.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.BitmapDrawable
            r1 = 0
            if (r0 != 0) goto L1c
            r0 = r4[r1]
            r3.setPrimaryColor(r0)
        L1c:
            int r0 = r4.length
            r2 = 1
            if (r0 <= r2) goto L26
            r4 = r4[r2]
            r3.setAccentColor(r4)
            goto L31
        L26:
            r4 = r4[r1]
            r0 = -1
            if (r4 != r0) goto L2e
            r0 = -10066330(0xffffffffff666666, float:-3.0625412E38)
        L2e:
            r3.setAccentColor(r0)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setPrimaryColors(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setProgressBitmap(android.graphics.Bitmap r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mProgressDrawable = r0
            android.widget.ImageView r0 = r1.mProgressView
            r0.setImageBitmap(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setProgressBitmap(android.graphics.Bitmap):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setProgressDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mProgressDrawable = r0
            android.widget.ImageView r0 = r1.mProgressView
            r0.setImageDrawable(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setProgressDrawable(android.graphics.drawable.Drawable):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setProgressResource(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mProgressDrawable = r0
            android.widget.ImageView r0 = r1.mProgressView
            r0.setImageResource(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setProgressResource(int):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setSpinnerStyle(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSpinnerStyle = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setSpinnerStyle(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setTextSizeTitle(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mTitleText
            r0.setTextSize(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2 = r1.mRefreshKernel
            if (r2 == 0) goto L11
            r2.requestRemeasureHeightForFooter()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setTextSizeTitle(float):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 setTextSizeTitle(int r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mTitleText
            r0.setTextSize(r2, r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2 = r1.mRefreshKernel
            if (r2 == 0) goto L11
            r2.requestRemeasureHeightForFooter()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4.setTextSizeTitle(int, float):vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4");
    }
}
