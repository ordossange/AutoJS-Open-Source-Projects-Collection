package vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4;

import android.content.SharedPreferences;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.DateFormat;
import java.util.Date;
import vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4;
import vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4;
import vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9;

/* JADX INFO: loaded from: classes2.dex */
public class nDqhy3 extends RelativeLayout implements fsk3U7 {
    public static String REFRESH_HEADER_FAILED;
    public static String REFRESH_HEADER_FINISH;
    public static String REFRESH_HEADER_LASTTIME;
    public static String REFRESH_HEADER_LOADING;
    public static String REFRESH_HEADER_PULLDOWN;
    public static String REFRESH_HEADER_REFRESHING;
    public static String REFRESH_HEADER_RELEASE;
    public static String REFRESH_HEADER_SECOND_FLOOR;
    protected String KEY_LAST_UPDATE_TIME;
    protected Integer mAccentColor;
    protected eQxOM4 mArrowDrawable;
    protected ImageView mArrowView;
    protected int mBackgroundColor;
    protected boolean mEnableLastTime;
    protected int mFinishDuration;
    protected DateFormat mFormat;
    protected Date mLastTime;
    protected TextView mLastUpdateText;
    protected int mPaddingBottom;
    protected int mPaddingTop;
    protected Integer mPrimaryColor;
    protected zDOJN4 mProgressDrawable;
    protected ImageView mProgressView;
    protected tbT9E9 mRefreshKernel;
    protected SharedPreferences mShared;
    protected uUkK05 mSpinnerStyle;
    protected TextView mTitleText;

    /* JADX INFO: renamed from: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3$1, reason: invalid class name */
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
                vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = r0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownToRefresh     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L38
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.RefreshReleased     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L43
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.ReleaseToRefresh     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L4e
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.ReleaseToTwoLevel     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState     // Catch: java.lang.NoSuchFieldError -> L59
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading     // Catch: java.lang.NoSuchFieldError -> L59
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.<clinit>():void");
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
            java.lang.String r0 = "Dnqn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_FAILED = r0
            java.lang.String r0 = "DnqD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_FINISH = r0
            java.lang.String r0 = "Dnq7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LASTTIME = r0
            java.lang.String r0 = "Dnq8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LOADING = r0
            java.lang.String r0 = "Dnqe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_PULLDOWN = r0
            java.lang.String r0 = "Dnqm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_REFRESHING = r0
            java.lang.String r0 = "DnqI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_RELEASE = r0
            java.lang.String r0 = "Dnq0"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_SECOND_FLOOR = r0
            goto L46
        L42:
            r0 = 1
            if (r0 == 0) goto L42
            goto L46
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nDqhy3(android.content.Context r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4)
            java.lang.String r0 = "DnqL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.KEY_LAST_UPDATE_TIME = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r3.mSpinnerStyle = r0
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LASTTIME
            java.util.Locale r2 = java.util.Locale.getDefault()
            r0.<init>(r1, r2)
            r3.mFormat = r0
            r0 = 500(0x1f4, float:7.0E-43)
            r3.mFinishDuration = r0
            r0 = 20
            r3.mPaddingTop = r0
            r3.mPaddingBottom = r0
            r0 = 1
            r3.mEnableLastTime = r0
            r0 = 0
            r3.dzBDh8(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nDqhy3(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5)
            java.lang.String r0 = "Dnqt"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.KEY_LAST_UPDATE_TIME = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r3.mSpinnerStyle = r0
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LASTTIME
            java.util.Locale r2 = java.util.Locale.getDefault()
            r0.<init>(r1, r2)
            r3.mFormat = r0
            r0 = 500(0x1f4, float:7.0E-43)
            r3.mFinishDuration = r0
            r0 = 20
            r3.mPaddingTop = r0
            r3.mPaddingBottom = r0
            r0 = 1
            r3.mEnableLastTime = r0
            r3.dzBDh8(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nDqhy3(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3, r4, r5)
            java.lang.String r5 = "Dnqx"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r2.KEY_LAST_UPDATE_TIME = r5
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r5 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r2.mSpinnerStyle = r5
            java.text.SimpleDateFormat r5 = new java.text.SimpleDateFormat
            java.lang.String r0 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LASTTIME
            java.util.Locale r1 = java.util.Locale.getDefault()
            r5.<init>(r0, r1)
            r2.mFormat = r5
            r5 = 500(0x1f4, float:7.0E-43)
            r2.mFinishDuration = r5
            r5 = 20
            r2.mPaddingTop = r5
            r2.mPaddingBottom = r5
            r5 = 1
            r2.mEnableLastTime = r5
            r2.dzBDh8(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nDqhy3(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4, r5)
            java.lang.String r4 = "Dnq2"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r1.KEY_LAST_UPDATE_TIME = r4
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r4 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
            r1.mSpinnerStyle = r4
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.lang.String r5 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LASTTIME
            java.util.Locale r0 = java.util.Locale.getDefault()
            r4.<init>(r5, r0)
            r1.mFormat = r4
            r4 = 500(0x1f4, float:7.0E-43)
            r1.mFinishDuration = r4
            r4 = 20
            r1.mPaddingTop = r4
            r1.mPaddingBottom = r4
            r4 = 1
            r1.mEnableLastTime = r4
            r1.dzBDh8(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.content.Context r12, android.util.AttributeSet r13) {
        /*
            Method dump skipped, instruction units count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.dzBDh8(android.content.Context, android.util.AttributeSet):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.getArrowView():android.widget.ImageView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.TextView getLastUpdateText() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mLastUpdateText
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.getLastUpdateText():android.widget.TextView");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.getProgressView():android.widget.ImageView");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.getSpinnerStyle():vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.getTitleText():android.widget.TextView");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.getView():android.view.View");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.isSupportHorizontalDrag():boolean");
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
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r3 = r2.mProgressDrawable
            if (r3 == 0) goto Ld
            r3.stop()
            goto L2d
        Ld:
            android.widget.ImageView r3 = r2.mProgressView
            android.graphics.drawable.Drawable r3 = r3.getDrawable()
            boolean r0 = r3 instanceof android.graphics.drawable.Animatable
            if (r0 == 0) goto L1d
            android.graphics.drawable.Animatable r3 = (android.graphics.drawable.Animatable) r3
            r3.stop()
            goto L2d
        L1d:
            android.widget.ImageView r3 = r2.mProgressView
            android.view.ViewPropertyAnimator r3 = r3.animate()
            r0 = 0
            android.view.ViewPropertyAnimator r3 = r3.rotation(r0)
            r0 = 300(0x12c, double:1.48E-321)
            r3.setDuration(r0)
        L2d:
            android.widget.ImageView r3 = r2.mProgressView
            r0 = 8
            r3.setVisibility(r0)
            if (r4 == 0) goto L4a
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_FINISH
            r3.setText(r4)
            java.util.Date r3 = r2.mLastTime
            if (r3 == 0) goto L51
            java.util.Date r3 = new java.util.Date
            r3.<init>()
            r2.setLastUpdateTime(r3)
            goto L51
        L4a:
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_FAILED
            r3.setText(r4)
        L51:
            int r3 = r2.mFinishDuration
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onFinish(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, boolean):int");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onHorizontalDrag(float, int, int):void");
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
            r2.requestDrawBackgroundForHeader(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onInitialized(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9, int, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onMeasure(int, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onPulling(float, int, int, int):void");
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
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r2 = r1.mProgressDrawable
            if (r2 == 0) goto Ld
            r2.start()
            goto L30
        Ld:
            android.widget.ImageView r2 = r1.mProgressView
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            boolean r3 = r2 instanceof android.graphics.drawable.Animatable
            if (r3 == 0) goto L1d
            android.graphics.drawable.Animatable r2 = (android.graphics.drawable.Animatable) r2
            r2.start()
            goto L30
        L1d:
            android.widget.ImageView r2 = r1.mProgressView
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r3 = 1192009728(0x470ca000, float:36000.0)
            android.view.ViewPropertyAnimator r2 = r2.rotation(r3)
            r3 = 100000(0x186a0, double:4.94066E-319)
            r2.setDuration(r3)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onReleased(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, int, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onReleasing(float, int, int, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onStartAnimator(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, int, int):void");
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
    public void onStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r3, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r4, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r3 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState
            int r4 = r5.ordinal()
            r3 = r3[r4]
            r4 = 0
            r5 = 0
            r0 = 8
            switch(r3) {
                case 1: goto L68;
                case 2: goto L74;
                case 3: goto L56;
                case 4: goto L56;
                case 5: goto L43;
                case 6: goto L32;
                case 7: goto L16;
                default: goto L14;
            }
        L14:
            goto L8e
        L16:
            android.widget.ImageView r3 = r2.mArrowView
            r3.setVisibility(r0)
            android.widget.ImageView r3 = r2.mProgressView
            r3.setVisibility(r0)
            android.widget.TextView r3 = r2.mLastUpdateText
            boolean r4 = r2.mEnableLastTime
            if (r4 == 0) goto L27
            r0 = 4
        L27:
            r3.setVisibility(r0)
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_LOADING
            r3.setText(r4)
            goto L8e
        L32:
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r5 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_SECOND_FLOOR
            r3.setText(r5)
            android.widget.ImageView r3 = r2.mArrowView
            android.view.ViewPropertyAnimator r3 = r3.animate()
            r3.rotation(r4)
            goto L8e
        L43:
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_RELEASE
            r3.setText(r4)
            android.widget.ImageView r3 = r2.mArrowView
            android.view.ViewPropertyAnimator r3 = r3.animate()
            r4 = 1127481344(0x43340000, float:180.0)
            r3.rotation(r4)
            goto L8e
        L56:
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r4 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_REFRESHING
            r3.setText(r4)
            android.widget.ImageView r3 = r2.mProgressView
            r3.setVisibility(r5)
            android.widget.ImageView r3 = r2.mArrowView
            r3.setVisibility(r0)
            goto L8e
        L68:
            android.widget.TextView r3 = r2.mLastUpdateText
            boolean r1 = r2.mEnableLastTime
            if (r1 == 0) goto L70
            r1 = r5
            goto L71
        L70:
            r1 = r0
        L71:
            r3.setVisibility(r1)
        L74:
            android.widget.TextView r3 = r2.mTitleText
            java.lang.String r1 = vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.REFRESH_HEADER_PULLDOWN
            r3.setText(r1)
            android.widget.ImageView r3 = r2.mArrowView
            r3.setVisibility(r5)
            android.widget.ImageView r3 = r2.mProgressView
            r3.setVisibility(r0)
            android.widget.ImageView r3 = r2.mArrowView
            android.view.ViewPropertyAnimator r3 = r3.animate()
            r3.rotation(r4)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.onStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1, vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setAccentColor(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.mAccentColor = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4 r0 = r2.mArrowDrawable
            if (r0 == 0) goto L16
            int[] r1 = new int[]{r3}
            r0.parserColors(r1)
        L16:
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.zDOJN4 r0 = r2.mProgressDrawable
            if (r0 == 0) goto L1d
            r0.setColor(r3)
        L1d:
            android.widget.TextView r0 = r2.mTitleText
            r0.setTextColor(r3)
            android.widget.TextView r0 = r2.mLastUpdateText
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r1
            r1 = -872415232(0xffffffffcc000000, float:-3.3554432E7)
            r3 = r3 | r1
            r0.setTextColor(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setAccentColor(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setAccentColorId(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setAccentColorId(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setArrowBitmap(android.graphics.Bitmap r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setArrowBitmap(android.graphics.Bitmap):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setArrowDrawable(android.graphics.drawable.Drawable r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setArrowDrawable(android.graphics.drawable.Drawable):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setArrowResource(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setArrowResource(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableArrowSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 r2 = r1.setDrawableArrowSizePx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableArrowSize(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableArrowSizePx(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableArrowSizePx(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableMarginRight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 r2 = r1.setDrawableMarginRightPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableMarginRight(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableMarginRightPx(int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableMarginRightPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableProgressSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 r2 = r1.setDrawableProgressSizePx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableProgressSize(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableProgressSizePx(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableProgressSizePx(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 r2 = r1.setDrawableSizePx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableSize(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setDrawableSizePx(int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setDrawableSizePx(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setEnableLastTime(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableLastTime = r2
            android.widget.TextView r0 = r1.mLastUpdateText
            if (r2 == 0) goto Ld
            r2 = 0
            goto Lf
        Ld:
            r2 = 8
        Lf:
            r0.setVisibility(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2 = r1.mRefreshKernel
            if (r2 == 0) goto L19
            r2.requestRemeasureHeightForHeader()
        L19:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setEnableLastTime(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setFinishDuration(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setFinishDuration(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setLastUpdateText(java.lang.CharSequence r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mLastTime = r0
            android.widget.TextView r0 = r1.mLastUpdateText
            r0.setText(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setLastUpdateText(java.lang.CharSequence):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setLastUpdateTime(java.util.Date r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.mLastTime = r5
            android.widget.TextView r0 = r4.mLastUpdateText
            java.text.DateFormat r1 = r4.mFormat
            java.lang.String r1 = r1.format(r5)
            r0.setText(r1)
            android.content.SharedPreferences r0 = r4.mShared
            if (r0 == 0) goto L2f
            boolean r0 = r4.isInEditMode()
            if (r0 != 0) goto L2f
            android.content.SharedPreferences r0 = r4.mShared
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r4.KEY_LAST_UPDATE_TIME
            long r2 = r5.getTime()
            android.content.SharedPreferences$Editor r5 = r0.putLong(r1, r2)
            r5.apply()
        L2f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setLastUpdateTime(java.util.Date):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setPrimaryColor(int r2) {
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
            r2.requestDrawBackgroundForHeader(r0)
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setPrimaryColor(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setPrimaryColorId(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setPrimaryColorId(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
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
    public void setPrimaryColors(int... r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            if (r0 <= 0) goto L38
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.BitmapDrawable
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L1d
            java.lang.Integer r0 = r4.mPrimaryColor
            if (r0 != 0) goto L1d
            r0 = r5[r2]
            r4.setPrimaryColor(r0)
            r4.mPrimaryColor = r1
        L1d:
            java.lang.Integer r0 = r4.mAccentColor
            if (r0 != 0) goto L38
            int r0 = r5.length
            r3 = 1
            if (r0 <= r3) goto L2b
            r5 = r5[r3]
            r4.setAccentColor(r5)
            goto L36
        L2b:
            r5 = r5[r2]
            r0 = -1
            if (r5 != r0) goto L33
            r0 = -10066330(0xffffffffff666666, float:-3.0625412E38)
        L33:
            r4.setAccentColor(r0)
        L36:
            r4.mAccentColor = r1
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setPrimaryColors(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setProgressBitmap(android.graphics.Bitmap r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setProgressBitmap(android.graphics.Bitmap):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setProgressDrawable(android.graphics.drawable.Drawable r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setProgressDrawable(android.graphics.drawable.Drawable):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setProgressResource(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setProgressResource(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setSpinnerStyle(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setSpinnerStyle(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTextSizeTime(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mLastUpdateText
            r0.setTextSize(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2 = r1.mRefreshKernel
            if (r2 == 0) goto L11
            r2.requestRemeasureHeightForHeader()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTextSizeTime(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTextSizeTime(int r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mLastUpdateText
            r0.setTextSize(r2, r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r2 = r1.mRefreshKernel
            if (r2 == 0) goto L11
            r2.requestRemeasureHeightForHeader()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTextSizeTime(int, float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTextSizeTitle(float r2) {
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
            r2.requestRemeasureHeightForHeader()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTextSizeTitle(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTextSizeTitle(int r2, float r3) {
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
            r2.requestRemeasureHeightForHeader()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTextSizeTitle(int, float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTextTimeMarginTop(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 r2 = r1.setTextTimeMarginTopPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTextTimeMarginTop(float):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTextTimeMarginTopPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mLastUpdateText
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            r0.topMargin = r2
            android.widget.TextView r2 = r1.mLastUpdateText
            r2.setLayoutParams(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTextTimeMarginTopPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3 setTimeFormat(java.text.DateFormat r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.mFormat = r3
            java.util.Date r0 = r2.mLastTime
            if (r0 == 0) goto L14
            android.widget.TextView r1 = r2.mLastUpdateText
            java.lang.String r3 = r3.format(r0)
            r1.setText(r3)
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3.setTimeFormat(java.text.DateFormat):vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.nDqhy3");
    }
}
